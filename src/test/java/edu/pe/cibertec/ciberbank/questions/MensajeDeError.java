package edu.pe.cibertec.ciberbank.questions;

import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

/**
 * CiberBank no muestra todos los errores en el mismo sitio:
 *   err_usuario       -> validacion de campos obligatorios del login
 *   err_login         -> credenciales invalidas o cuenta bloqueada
 *   err_transferencia -> monto invalido, saldo insuficiente o limite excedido
 *
 * Esta Question devuelve el que este visible. Gracias a eso un unico paso de Gherkin
 * ("deberia ver el mensaje de error ...") sirve para el feature de login y para el de
 * transferencia. Es ademas una necesidad tecnica: en Cucumber las definiciones de paso
 * son globales al glue, de modo que repetir ese texto en dos clases distintas provoca
 * DuplicateStepDefinitionException.
 */
public class MensajeDeError implements Question<String> {

    /** El rotulo aparece recien despues de que la app valida, nunca es instantaneo. */
    private static final Duration ESPERA_MAXIMA = Duration.ofSeconds(10);
    private static final Duration INTERVALO = Duration.ofMillis(250);

    /**
     * Timeout corto para cada sondeo: sin esto, preguntar por el rotulo que NO esta
     * presente consumiria el timeout implicito de Serenity (20s) en cada intento.
     */
    private static final Duration SONDEO = Duration.ofMillis(300);

    public static MensajeDeError visible() {
        return new MensajeDeError();
    }

    @Override
    public String answeredBy(Actor actor) {
        Instant limite = Instant.now().plus(ESPERA_MAXIMA);
        String mensaje = primerMensajeVisible(actor);
        while (mensaje.isEmpty() && Instant.now().isBefore(limite)) {
            esperarIntervalo();
            mensaje = primerMensajeVisible(actor);
        }
        return mensaje;
    }

    /** Se consultan en orden; gana el primero que este visible. */
    private static final List<Target> ROTULOS = List.of(
            LoginScreen.ERROR_USUARIO,
            LoginScreen.ERROR_LOGIN,
            TransferenciaScreen.ERROR_TRANSFERENCIA
    );

    private String primerMensajeVisible(Actor actor) {
        for (Target rotulo : ROTULOS) {
            String mensaje = textoSiEstaVisible(actor, rotulo);
            if (!mensaje.isEmpty()) {
                return mensaje;
            }
        }
        return "";
    }

    private String textoSiEstaVisible(Actor actor, Target rotulo) {
        WebElementFacade elemento = rotulo.resolveFor(actor).withTimeoutOf(SONDEO);
        return elemento.isCurrentlyVisible() ? elemento.getText().trim() : "";
    }

    private void esperarIntervalo() {
        try {
            Thread.sleep(INTERVALO.toMillis());
        } catch (InterruptedException interrumpido) {
            Thread.currentThread().interrupt();
        }
    }
}
