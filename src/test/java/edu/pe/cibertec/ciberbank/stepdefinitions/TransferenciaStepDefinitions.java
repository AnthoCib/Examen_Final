package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.CambiarDeUsuario;
import edu.pe.cibertec.ciberbank.tasks.ConfirmarTransferencia;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.tasks.IrATransferencias;
import edu.pe.cibertec.ciberbank.tasks.Transferir;
import edu.pe.cibertec.ciberbank.userinterface.ConstanciaScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class TransferenciaStepDefinitions {


    private static final String CLAVE = "Cibertec123";

    private static final String FORMATO_OPERACION = "OP-\\d+";

    @Before("@transferencia")
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }


    @After("@transferencia")
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} inició sesión con el usuario {string}")
    public void que_inicio_sesion_con_el_usuario(String actor, String usuario) {
        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, CLAVE)
        );
    }

    @Dado("que cambia de sesión al usuario {string}")
    public void que_cambia_de_sesion_al_usuario(String usuario) {
        theActorInTheSpotlight().attemptsTo(
                CambiarDeUsuario.a(usuario, CLAVE)
        );
    }


    @Cuando("transfiere {word} al beneficiario {string}")
    public void transfiere_al_beneficiario(String monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                IrATransferencias.desdeElDashboard(),
                Transferir.elMonto(monto, beneficiario)
        );
    }

    @Cuando("intenta transferir {word} al beneficiario {string}")
    public void intenta_transferir_al_beneficiario(String monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                IrATransferencias.desdeElDashboard(),
                Transferir.elMonto(monto, beneficiario)
        );
    }

    @Y("acepta el diálogo de confirmación")
    public void acepta_el_dialogo_de_confirmacion() {
        theActorInTheSpotlight().attemptsTo(
                ConfirmarTransferencia.aceptandoElDialogo()
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberia_ver_un_numero_de_operacion_generado() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.thatTheAnswerTo("el número de operación",
                        TextoDe.el(ConstanciaScreen.NUMERO_OPERACION)).matches(FORMATO_OPERACION)
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void el_saldo_deberia_quedar_en(String saldo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.thatTheAnswerTo("el saldo actualizado en la constancia",
                        TextoDe.el(ConstanciaScreen.SALDO_ACTUALIZADO)).isEqualTo(saldo)
        );
    }
}
