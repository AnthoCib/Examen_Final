package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Completa el formulario de transferencia y pulsa Continuar. No decide si la operacion
 * es valida: cuando el monto respeta las reglas la app avanza a la confirmacion, y
 * cuando no, se queda en esta pantalla mostrando err_transferencia. Por eso el mismo
 * Task sirve para el escenario exitoso y para los de validacion.
 */
public class Transferir implements Task {

    private static final int SEGUNDOS_MAXIMO = 20;

    private final String monto;
    private final String beneficiario;

    public Transferir(String monto, String beneficiario) {
        this.monto = monto;
        this.beneficiario = beneficiario;
    }

    public static Transferir elMonto(String monto, String beneficiario) {
        return new Transferir(monto, beneficiario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TransferenciaScreen.SPINNER_BENEFICIARIO),
                WaitUntil.the(TransferenciaScreen.opcionDeBeneficiario().of(beneficiario), isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds(),
                Click.on(TransferenciaScreen.opcionDeBeneficiario().of(beneficiario)),
                // El campo trae "0.00" por defecto; Enter.theValue limpia antes de escribir.
                Enter.theValue(monto).into(TransferenciaScreen.CAMPO_MONTO),
                OcultarTeclado.siEstaAbierto(),
                Click.on(TransferenciaScreen.BOTON_CONTINUAR)
        );
    }
}
