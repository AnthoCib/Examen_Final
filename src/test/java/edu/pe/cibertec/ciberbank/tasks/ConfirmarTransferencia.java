package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import edu.pe.cibertec.ciberbank.userinterface.ConstanciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Cierra el flujo de la transferencia. Son dos confirmaciones encadenadas: primero el
 * boton Confirmar de la pantalla de resumen y, recien despues, el AlertDialog nativo
 * "¿Confirmar transferencia?" cuyo Aceptar es android:id/button1. Al aceptar, la app
 * navega a la constancia.
 */
public class ConfirmarTransferencia implements Task {

    private static final int SEGUNDOS_MAXIMO = 20;

    public static ConfirmarTransferencia aceptandoElDialogo() {
        return new ConfirmarTransferencia();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ConfirmacionScreen.BOTON_CONFIRMAR, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds(),
                Click.on(ConfirmacionScreen.BOTON_CONFIRMAR),
                WaitUntil.the(ConfirmacionScreen.BOTON_ACEPTAR_DIALOGO, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds(),
                Click.on(ConfirmacionScreen.BOTON_ACEPTAR_DIALOGO),
                WaitUntil.the(ConstanciaScreen.NUMERO_OPERACION, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds()
        );
    }
}
