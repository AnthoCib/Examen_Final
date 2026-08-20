package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Abre el modulo de transferencias desde los accesos directos del dashboard. */
public class IrATransferencias implements Task {

    private static final int SEGUNDOS_MAXIMO = 20;

    public static IrATransferencias desdeElDashboard() {
        return new IrATransferencias();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DashboardScreen.BOTON_TRANSFERIR, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds(),
                Click.on(DashboardScreen.BOTON_TRANSFERIR),
                WaitUntil.the(TransferenciaScreen.BOTON_CONTINUAR, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds()
        );
    }
}
