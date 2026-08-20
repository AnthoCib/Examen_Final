package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators de la pantalla de movimientos (activity_movimientos). */
public class MovimientosScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private MovimientosScreen() {
    }

    /**
     * Rotulo con el texto "Mostrando N de M movimientos". Es la unica fuente confiable
     * para saber cuantos registros hay cargados: la lista es un RecyclerView y solo
     * mantiene en el arbol de vistas los items visibles, nunca los 30 de la pagina.
     */
    public static final Target CONTADOR =
            Target.the("contador de movimientos").located(By.id(PAQUETE + "lbl_total_movimientos"));

    /** RecyclerView paginado: carga de a 15 registros conforme se llega al final. */
    public static final Target LISTA =
            Target.the("lista de movimientos").located(By.id(PAQUETE + "lst_movimientos"));
}
