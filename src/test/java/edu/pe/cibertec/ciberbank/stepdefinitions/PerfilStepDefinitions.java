package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.PantallaActual;
import edu.pe.cibertec.ciberbank.tasks.CerrarSesion;
import edu.pe.cibertec.ciberbank.tasks.IrAlPerfil;
import edu.pe.cibertec.ciberbank.tasks.PresionarAtras;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;


public class PerfilStepDefinitions {

    private static final String ACTIVITY_DASHBOARD = "DashboardActivity";


    @Before("@perfil")
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After("@perfil")
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Cuando("abre la pantalla de perfil")
    public void abre_la_pantalla_de_perfil() {
        theActorInTheSpotlight().attemptsTo(
                IrAlPerfil.desdeElMenuLateral()
        );
    }

    @Y("pulsa el botón Cerrar sesión")
    public void pulsa_el_boton_cerrar_sesion() {
        theActorInTheSpotlight().attemptsTo(
                CerrarSesion.desdeElPerfil()
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberia_regresar_a_la_pantalla_de_login() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginScreen.CAMPO_USUARIO).isDisplayed(),
                Ensure.that(LoginScreen.BOTON_INGRESAR).isDisplayed()
        );
    }

    @Cuando("presiona el botón atrás del sistema")
    public void presiona_el_boton_atras_del_sistema() {
        theActorInTheSpotlight().attemptsTo(
                PresionarAtras.conElBotonDelSistema()
        );
    }


    @Entonces("no debería reingresar al dashboard")
    public void no_deberia_reingresar_al_dashboard() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.thatTheAnswerTo("la pantalla en foco",
                        PantallaActual.enFoco()).not().contains(ACTIVITY_DASHBOARD)
        );
    }
}
