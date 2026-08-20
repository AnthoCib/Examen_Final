package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Abre el perfil. No hay acceso directo en el dashboard: se llega por el menu lateral,
 * y es la unica pantalla desde donde se puede cerrar sesion.
 */
public class IrAlPerfil implements Task {

    private static final int SEGUNDOS_MAXIMO = 20;

    public static IrAlPerfil desdeElMenuLateral() {
        return new IrAlPerfil();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DashboardScreen.BOTON_MENU, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds(),
                Click.on(DashboardScreen.BOTON_MENU),
                WaitUntil.the(DashboardScreen.BOTON_NAV_PERFIL, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds(),
                Click.on(DashboardScreen.BOTON_NAV_PERFIL),
                WaitUntil.the(PerfilScreen.BOTON_CERRAR_SESION, isVisible())
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds()
        );
    }
}
