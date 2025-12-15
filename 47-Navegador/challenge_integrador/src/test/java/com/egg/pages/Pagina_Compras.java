package com.egg.pages;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pagina_Compras {
     private WebDriver driver;

    //Constructor de la clase Pagina_Inicio
    public Pagina_Compras(WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this);
            }

    @FindBy(xpath = ("//div[@class='inventory_list']//div[1]//div[3]//button[1]"))
        private WebElement producto_1;
    
    
    @FindBy(xpath = ("//div[@class='inventory_list']//div[2]//div[3]//button[1]"))
        private WebElement producto_2;

   


//Metodo agregar_Producto
public void seleccionar_Producto1() {
    producto_1.click();
    
}

//Metodo agregar_Producto_2
public void seleccionar_Producto2() {
    producto_2.click();

}

//Metodo verificar clase del boton de agregar
public void verificar_clase_boton_agregar(){
    String clase = producto_1.getDomAttribute("class");
    System.out.println(clase);
    assertTrue(clase.contains("btn_secondary btn_inventory"), "El boton no tiene la clase correcta");
        
}


}
