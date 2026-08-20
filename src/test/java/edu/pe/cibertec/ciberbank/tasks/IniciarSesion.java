package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

/** Completa el formulario de login y pulsa Ingresar. */
public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    public IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IniciarSesion con(String usuario, String clave) {
        return new IniciarSesion(usuario, clave);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // El escenario de campos obligatorios envia cadenas vacias: en ese caso el campo
        // se deja intacto en lugar de escribir "" para reproducir lo que hace el usuario
        // real, que pulsa Ingresar sin haber tocado el formulario.
        if (!usuario.isEmpty()) {
            actor.attemptsTo(Enter.theValue(usuario).into(LoginScreen.CAMPO_USUARIO));
        }
        if (!clave.isEmpty()) {
            actor.attemptsTo(Enter.theValue(clave).into(LoginScreen.CAMPO_CLAVE));
        }
        actor.attemptsTo(
                OcultarTeclado.siEstaAbierto(),
                Click.on(LoginScreen.BOTON_INGRESAR)
        );
    }
}
