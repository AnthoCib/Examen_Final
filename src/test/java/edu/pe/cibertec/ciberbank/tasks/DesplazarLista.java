package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.support.DriverDeAppium;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Interactive;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

/**
 * Desliza la lista de movimientos hasta el final de lo que hay cargado, lo que dispara
 * la carga de la siguiente pagina de 15 registros.
 *
 * POR QUE UN SWIPE W3C Y NO UiScrollable
 * --------------------------------------
 * La lista pagina de a 15 sobre un total de 32. Medido contra el dispositivo real:
 *
 *     1 deslizamiento -> "Mostrando 30 de 32 movimientos"
 *     2 deslizamientos -> "Mostrando 30 de 32 movimientos"
 *     3 deslizamientos -> "Mostrando 32 de 32 movimientos"
 *
 * UiScrollable.scrollToEnd() y flingToEnd() insisten hasta tocar el fondo real de la
 * lista, con lo que cargarian las dos paginas y dejarian el contador en 32. El escenario
 * espera 30, asi que esa herramienta rompe la prueba por diseno propio, no por un fallo
 * de la app. Lo mismo pasa con scrollIntoView() sobre un item que todavia no existe.
 *
 * Por eso se usa un gesto W3C (PointerInput) acotado: desliza y se detiene apenas el
 * contador cambia, garantizando UNA sola carga sin importar el alto de la pantalla.
 * Las coordenadas salen del rectangulo real del RecyclerView, no van fijas.
 */
public class DesplazarLista implements Task {

    private static final int DESLIZAMIENTOS_MAXIMO = 8;
    private static final int SONDEOS_POR_DESLIZAMIENTO = 10;
    private static final long MILIS_ENTRE_SONDEOS = 200L;

    private static final Duration DURACION_DEL_GESTO = Duration.ofMillis(300);
    private static final Duration PRESION_INICIAL = Duration.ofMillis(100);

    /** El dedo arranca cerca del borde inferior de la lista y sube hasta cerca del superior. */
    private static final double ALTURA_INICIO = 0.85;
    private static final double ALTURA_FIN = 0.15;

    public static DesplazarLista hastaElFinal() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String contadorInicial = contador(actor);

        for (int intento = 0; intento < DESLIZAMIENTOS_MAXIMO; intento++) {
            deslizarHaciaArriba(actor);
            if (elContadorCambio(actor, contadorInicial)) {
                return;
            }
        }

        throw new IllegalStateException(
                "La lista no cargo mas movimientos despues de " + DESLIZAMIENTOS_MAXIMO
                        + " deslizamientos. El contador sigue en: " + contadorInicial);
    }

    /** Gesto W3C de un solo dedo, de abajo hacia arriba, dentro del area de la lista. */
    private void deslizarHaciaArriba(Actor actor) {
        WebElement lista = MovimientosScreen.LISTA.resolveFor(actor);
        Point origen = lista.getLocation();
        Dimension tamano = lista.getSize();

        int x = origen.getX() + tamano.getWidth() / 2;
        int desde = origen.getY() + (int) (tamano.getHeight() * ALTURA_INICIO);
        int hasta = origen.getY() + (int) (tamano.getHeight() * ALTURA_FIN);

        PointerInput dedo = new PointerInput(PointerInput.Kind.TOUCH, "dedo");
        Sequence deslizamiento = new Sequence(dedo, 1);
        deslizamiento.addAction(dedo.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, desde));
        deslizamiento.addAction(dedo.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        // Android descarta el gesto si el dedo se mueve en el mismo instante en que baja.
        deslizamiento.addAction(new Pause(dedo, PRESION_INICIAL));
        deslizamiento.addAction(dedo.createPointerMove(DURACION_DEL_GESTO, PointerInput.Origin.viewport(), x, hasta));
        deslizamiento.addAction(dedo.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((Interactive) DriverDeAppium.de(actor)).perform(Collections.singletonList(deslizamiento));
    }

    /**
     * Sondea el contador durante un lapso acotado. No es una pausa fija: corta apenas
     * detecta el cambio, que es la senal de que la app termino de cargar la pagina.
     */
    private boolean elContadorCambio(Actor actor, String contadorInicial) {
        for (int sondeo = 0; sondeo < SONDEOS_POR_DESLIZAMIENTO; sondeo++) {
            if (!contador(actor).equals(contadorInicial)) {
                return true;
            }
            esperarUnMomento();
        }
        return false;
    }

    /*
     * Se lee la Question directamente en vez de pasarla por el actor para no ensuciar el
     * reporte de Serenity con una captura por cada sondeo (take.screenshots = FOR_EACH_ACTION).
     */
    private String contador(Actor actor) {
        return TextoDe.el(MovimientosScreen.CONTADOR).answeredBy(actor);
    }

    private void esperarUnMomento() {
        try {
            Thread.sleep(MILIS_ENTRE_SONDEOS);
        } catch (InterruptedException interrupcion) {
            Thread.currentThread().interrupt();
        }
    }
}
