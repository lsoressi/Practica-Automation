package com.egg.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Driver {
    protected WebDriver driver;
 /**
     * La clase Driver es responsable de inicializar la instancia de WebDriver y navegar a una URL especificada.
     * También inicializa los elementos de la página utilizando PageFactory.
     */

    public Driver(WebDriver driver, String url){
        this.driver = driver;
        this.driver.get(url);
        PageFactory.initElements(driver, this);
    }
    
}
