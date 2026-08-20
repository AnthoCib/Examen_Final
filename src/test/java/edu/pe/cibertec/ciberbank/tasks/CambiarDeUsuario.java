package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Cierra la sesion activa y entra con otro usuario.
 *
 * Hace falta porque el Antecedentes del feature inicia sesion siempre como "jaime" y
 * Cucumber lo ejecuta antes de CADA escenario, incluido el de "sinsaldo". Cerrar sesion
 * no esta en el menu lateral: se llega por menu -> Perfil -> Cerrar sesion.
 */
public class CambiarDeUsuario implements Task {

    private static final int SEGUNDOS_MAXIMO = 20;

    private final String usuario;
    private final String clave;

    public CambiarDeUsuario(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static CambiarDeUsuario a(String usuario, String clave) {
        return new CambiarDeUsuario(usuario, clave);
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
                        .forNoMoreThan(SEGUNDOS_MAXIMO).seconds(),
                Click.on(PerfilScreen.BOTON_CERRAR_SESION),
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, clave)
        );
    }
}
