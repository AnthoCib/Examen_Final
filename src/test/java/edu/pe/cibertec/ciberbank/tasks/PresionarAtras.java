package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.support.DriverDeAppium;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.PressesKey;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.WebDriver;

/**
 * Pulsa el boton atras del sistema operativo (KEYCODE_BACK), no un boton de la app.
 * Se usa PressesKey y no navigate().back() porque el requerimiento habla del boton
 * fisico del sistema y conviene que el codigo diga exactamente eso.
 */
public class PresionarAtras implements Task {

    public static PresionarAtras conElBotonDelSistema() {
        return new PresionarAtras();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = DriverDeAppium.de(actor);
        if (!(driver instanceof PressesKey)) {
            throw new IllegalStateException(
                    "El driver no acepta teclas de Android: " + driver.getClass().getName());
        }
        ((PressesKey) driver).pressKey(new KeyEvent(AndroidKey.BACK));
    }
}
