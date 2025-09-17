package com.automation.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.interactions.Actions;

public class PianoPage extends PageObject {


    //Abre la página del piano virtual
    public void abrirPiano() {
        getDriver().get("https://www.musicca.com/es/piano");
    }

     //Toca una secuencia de teclas en el piano
    public void tocarTeclas(String[] teclas) {
        Actions acciones = new Actions(getDriver());
        for (String tecla : teclas) {
            acciones.sendKeys(mapearTecla(tecla))
                    .pause(100)
                    .perform();
        }
    }

     //Mapea la letra de la tecla a un CharSequence
    private CharSequence mapearTecla(String letra) {
        return letra.toLowerCase();
    }
}
