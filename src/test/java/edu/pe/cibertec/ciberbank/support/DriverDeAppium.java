package edu.pe.cibertec.ciberbank.support;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;

/**
 * Devuelve el driver real de Appium que hay detras de la habilidad del actor.
 *
 * Serenity no entrega el AndroidDriver directamente: lo envuelve en un WebDriverFacade
 * para poder crearlo de forma perezosa y capturar las pantallas del reporte. Las
 * interfaces propias de Appium (PressesKey, StartsActivity) y los gestos W3C viven en el
 * driver envuelto, asi que hay que desenvolverlo antes de hacer el cast.
 */
public class DriverDeAppium {

    private DriverDeAppium() {
    }

    public static WebDriver de(Actor actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver instanceof WebDriverFacade) {
            return ((WebDriverFacade) driver).getProxiedDriver();
        }
        return driver;
    }
}
