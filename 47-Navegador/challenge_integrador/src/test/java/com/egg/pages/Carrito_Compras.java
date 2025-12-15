package com.egg.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v131.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Carrito_Compras  {
    private WebDriver driver;

    //Constructor de la clase Pagina_Inicio
    public Carrito_Compras (WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this);
            }

    //Localizador del remove producto
    @FindBy(xpath = ("//div[@id='cart_contents_container']//div[3]//div[2]//div[2]//button[1]"))
    private WebElement borrar_producto;


    //Localizador boton de checkout
    @FindBy(css = ".btn_action.checkout_button")
    private WebElement boton_checkout;

    //Metodo eliminar_Producto
    public void eliminar_Producto(){
        borrar_producto.click();
    }

    //Metodo ir a checkout
    public void comprar(){
        boton_checkout.click();
    }
    
}
