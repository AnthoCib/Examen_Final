package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators de la pantalla de transferencia (activity_transferencia). */
public class TransferenciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    public static final Target SPINNER_CUENTA_ORIGEN =
            Target.the("spinner Cuenta de origen").located(By.id(PAQUETE + "spn_cuenta_origen"));

    public static final Target SPINNER_BENEFICIARIO =
            Target.the("spinner Beneficiario").located(By.id(PAQUETE + "spn_beneficiario"));

    public static final Target SALDO_DISPONIBLE =
            Target.the("saldo disponible").located(By.id(PAQUETE + "lbl_saldo_disponible"));

    public static final Target CUENTA_DESTINO =
            Target.the("cuenta destino").located(By.id(PAQUETE + "lbl_cuenta_destino"));

    public static final Target CAMPO_MONTO =
            Target.the("campo Monto").located(By.id(PAQUETE + "inp_monto"));

    public static final Target CAMPO_CONCEPTO =
            Target.the("campo Concepto").located(By.id(PAQUETE + "inp_concepto"));

    public static final Target ERROR_TRANSFERENCIA =
            Target.the("mensaje de error de la transferencia").located(By.id(PAQUETE + "err_transferencia"));

    public static final Target BOTON_CONTINUAR =
            Target.the("botón Continuar").located(By.id(PAQUETE + "btn_continuar"));

    /**
     * El Spinner despliega cada beneficiario como "Nombre - Banco" (por ejemplo
     * "Luis Ramos - Interbank"), pero el escenario solo nombra a la persona. Por eso
     * el locator compara por prefijo y no por igualdad exacta.
     */
    public static Target opcionDeBeneficiario() {
        return Target.the("opción '{0}' del spinner de beneficiarios")
                .locatedBy("//*[@resource-id='" + PAQUETE + "lbl_spinner_opcion'"
                        + " and starts-with(@text,'{0}')]");
    }
}
