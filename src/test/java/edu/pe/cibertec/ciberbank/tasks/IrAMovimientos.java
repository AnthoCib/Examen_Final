package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Abre el modulo de movimientos desde los accesos directos del dashboard. */
public class IrAMovimientos implements Task {

    private static final int SEGUNDOS_MAXIMO = 20;

    public static IrAMovimientos desdeElDashboard() {
        return new IrAMovimientos();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DashboardScreen.BOTON_MOVIMIENTOS, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds(),
                Click.on(DashboardScreen.BOTON_MOVIMIENTOS),
                // Se espera al contador y no a la lista: es lo ultimo que la app pinta
                // cuando ya resolvio cuantos registros hay.
                WaitUntil.the(MovimientosScreen.CONTADOR, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds()
        );
    }
}
