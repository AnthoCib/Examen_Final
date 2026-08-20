package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Locators de la pantalla de confirmacion (activity_confirmacion) y del AlertDialog
 * nativo que se abre al pulsar Confirmar. Los botones del dialogo no pertenecen a la
 * app sino al framework de Android, por eso su prefijo es "android:id/".
 */
public class ConfirmacionScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";
    private static final String ANDROID = "android:id/";

    private ConfirmacionScreen() {
    }

    public static final Target RESUMEN_ORIGEN =
            Target.the("resumen de la cuenta de origen").located(By.id(PAQUETE + "lbl_resumen_origen"));

    public static final Target RESUMEN_DESTINO =
            Target.the("resumen del beneficiario").located(By.id(PAQUETE + "lbl_resumen_destino"));

    public static final Target RESUMEN_CUENTA_DESTINO =
            Target.the("resumen de la cuenta destino").located(By.id(PAQUETE + "lbl_resumen_cuenta_destino"));

    public static final Target RESUMEN_FECHA =
            Target.the("resumen de la fecha").located(By.id(PAQUETE + "lbl_resumen_fecha"));

    public static final Target RESUMEN_CONCEPTO =
            Target.the("resumen del concepto").located(By.id(PAQUETE + "lbl_resumen_concepto"));

    public static final Target RESUMEN_MONTO =
            Target.the("resumen del monto").located(By.id(PAQUETE + "lbl_resumen_monto"));

    public static final Target BOTON_CONFIRMAR =
            Target.the("botón Confirmar").located(By.id(PAQUETE + "btn_confirmar"));

    public static final Target BOTON_VOLVER =
            Target.the("botón Volver").located(By.id(PAQUETE + "btn_volver"));

    /** Titulo del dialogo nativo: "¿Confirmar transferencia?". */
    public static final Target TITULO_DIALOGO =
            Target.the("título del diálogo de confirmación").located(By.id(ANDROID + "alertTitle"));

    public static final Target BOTON_ACEPTAR_DIALOGO =
            Target.the("botón Aceptar del diálogo").located(By.id(ANDROID + "button1"));

    public static final Target BOTON_CANCELAR_DIALOGO =
            Target.the("botón Cancelar del diálogo").located(By.id(ANDROID + "button2"));
}
