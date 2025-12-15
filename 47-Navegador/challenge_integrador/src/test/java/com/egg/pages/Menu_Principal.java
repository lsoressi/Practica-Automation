package com.egg.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Menu_Principal {
    private WebDriver driver;

    //Constructor de la clase Pagina_Inicio
    public Menu_Principal(WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this);
            }

    //Localizador del menu
    @FindBy(css="div[class='bm-burger-button'] button")
    private WebElement menu;

    //Localizador del boton de Logout
    @FindBy(id =("logout_sidebar_link"))
    private WebElement logout;



    //Metodo abrir_Menu
    public void abrir_Menu() {
        menu.click();
    }

    //Metodo cerrar_Sesion
    public void cerrar_Sesion() {
        logout.click();
    }

}



