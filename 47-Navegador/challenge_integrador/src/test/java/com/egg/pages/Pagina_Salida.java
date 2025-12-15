package com.egg.pages;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pagina_Salida{
    private WebDriver driver;

    //Constructor de la clase Pagina_Inicio
    public Pagina_Salida(WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this);
            }

    @FindBy(id = "first-name")
    private WebElement primer_nombre;
    
    @FindBy(id = "last-name")
    private WebElement apellido;

    @FindBy(id = "postal-code")
    private WebElement codigo_postal;

    @FindBy(xpath  = "//input[@value='CONTINUE']")
    private WebElement boton_continuar;

    @FindBy(css = ".btn_action.cart_button")
    private WebElement boton_finalizar;

    @FindBy(id = "checkout_complete_container")
    private WebElement compra_finalizada;


    public WebElement get_Compra_Finalizada(){
        return compra_finalizada;
    } 

    //Metodo para rellenar formulario de compra     
    public void rellenar_formulario(String primer_nombre, String apellido, String codigo_postal){
        this.primer_nombre.sendKeys(primer_nombre);
        this.apellido.sendKeys(apellido);
        this.codigo_postal.sendKeys(codigo_postal);
        boton_continuar.click();
    }

    //Metodo para finalizar compra  
    public void terminar_compra(){
        boton_finalizar.click();
    }

    public void verificar_compra_finalizada(){
        assertTrue(compra_finalizada.isDisplayed());
    }

    
}

