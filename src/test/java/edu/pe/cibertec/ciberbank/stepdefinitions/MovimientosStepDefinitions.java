package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.DesplazarLista;
import edu.pe.cibertec.ciberbank.tasks.IrAMovimientos;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;


public class MovimientosStepDefinitions {


    @Before("@movimientos")
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After("@movimientos")
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Cuando("abre la pantalla de movimientos")
    public void abre_la_pantalla_de_movimientos() {
        theActorInTheSpotlight().attemptsTo(
                IrAMovimientos.desdeElDashboard()
        );
    }

    @Cuando("desplaza la lista hasta el final")
    public void desplaza_la_lista_hasta_el_final() {
        theActorInTheSpotlight().attemptsTo(
                DesplazarLista.hastaElFinal()
        );
    }

    /** Sirve tanto para el contador inicial como para el que queda despues de paginar. */
    @Entonces("debería ver el contador {string}")
    public void deberia_ver_el_contador(String contador) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.thatTheAnswerTo("el contador de movimientos",
                        TextoDe.el(MovimientosScreen.CONTADOR)).isEqualTo(contador)
        );
    }
}
