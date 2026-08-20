package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Locators de la constancia (activity_constancia). Es la tercera pantalla del flujo:
 * transferencia -> confirmacion -> constancia. Aqui viven el numero de operacion y el
 * saldo ya actualizado, que son los datos que verifican los escenarios.
 */
public class ConstanciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ConstanciaScreen() {
    }

    public static final Target OPERACION_EXITOSA =
            Target.the("rótulo Operación exitosa").located(By.id(PAQUETE + "lbl_operacion_exitosa"));

    /** Formato observado en la app: "OP-100001". */
    public static final Target NUMERO_OPERACION =
            Target.the("número de operación").located(By.id(PAQUETE + "lbl_numero_operacion"));

    public static final Target CONSTANCIA_DESTINO =
            Target.the("beneficiario de la constancia").located(By.id(PAQUETE + "lbl_constancia_destino"));

    public static final Target CONSTANCIA_MONTO =
            Target.the("monto de la constancia").located(By.id(PAQUETE + "lbl_constancia_monto"));

    public static final Target CONSTANCIA_FECHA =
            Target.the("fecha de la constancia").located(By.id(PAQUETE + "lbl_constancia_fecha"));

    public static final Target SALDO_ACTUALIZADO =
            Target.the("saldo actualizado").located(By.id(PAQUETE + "lbl_saldo_actualizado"));

    public static final Target BOTON_IR_INICIO =
            Target.the("botón Ir al inicio").located(By.id(PAQUETE + "btn_ir_inicio"));
}
