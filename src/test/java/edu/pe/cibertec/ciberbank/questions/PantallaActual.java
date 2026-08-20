package edu.pe.cibertec.ciberbank.questions;

import edu.pe.cibertec.ciberbank.support.DriverDeAppium;
import io.appium.java_client.android.StartsActivity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.WebDriver;

/**
 * Devuelve el nombre de la Activity que tiene el foco en el dispositivo.
 *
 * Hace falta para validar el cierre de sesion. Al pulsar el boton atras del sistema
 * despues de salir, la app no vuelve al login: se va al escritorio del telefono, porque
 * CiberBank limpia la pila de actividades al cerrar sesion. Con la app en segundo plano
 * ningun Target resuelve, asi que preguntar "veo la pantalla de login?" fallaria aunque
 * el comportamiento sea el correcto.
 *
 * La pregunta honesta es otra: cual es la pantalla en foco. Si no es el dashboard, la
 * sesion quedo realmente cerrada.
 */
public class PantallaActual implements Question<String> {

    public static PantallaActual enFoco() {
        return new PantallaActual();
    }

    @Override
    public String answeredBy(Actor actor) {
        WebDriver driver = DriverDeAppium.de(actor);
        if (driver instanceof StartsActivity) {
            return ((StartsActivity) driver).currentActivity();
        }
        throw new IllegalStateException(
                "El driver no expone la Activity en foco: " + driver.getClass().getName());
    }
}
