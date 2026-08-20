package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Pulsa Cerrar sesion en el perfil y sincroniza contra el cambio de Activity.
 *
 * La espera es sincronizacion, no validacion: sin ella la asercion posterior correria
 * mientras Android todavia esta rotando de PerfilActivity a LoginActivity y la prueba
 * seria intermitente. Que el escenario haya vuelto de verdad al login lo verifica el
 * paso Entonces con Ensure, y el estado de la pila de actividades lo verifica el
 * escenario del boton atras con PantallaActual.
 */
public class CerrarSesion implements Task {

    private static final int SEGUNDOS_MAXIMO = 20;

    public static CerrarSesion desdeElPerfil() {
        return new CerrarSesion();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PerfilScreen.BOTON_CERRAR_SESION),
                WaitUntil.the(LoginScreen.CAMPO_USUARIO, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds()
        );
    }
}
