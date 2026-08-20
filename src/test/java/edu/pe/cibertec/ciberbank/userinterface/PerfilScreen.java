package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Locators del perfil (activity_perfil). Solo se usa para cerrar sesion: el boton no
 * esta en el menu lateral sino aqui dentro.
 */
public class PerfilScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private PerfilScreen() {
    }

    public static final Target USUARIO =
            Target.the("usuario del perfil").located(By.id(PAQUETE + "lbl_perfil_usuario"));

    public static final Target BOTON_CERRAR_SESION =
            Target.the("botón Cerrar sesión").located(By.id(PAQUETE + "btn_cerrar_sesion"));
}
