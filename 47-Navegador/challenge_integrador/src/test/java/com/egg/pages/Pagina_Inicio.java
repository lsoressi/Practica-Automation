package com.egg.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pagina_Inicio extends Driver {

    //Constructor de la clase Pagina_Inicio
    public Pagina_Inicio(WebDriver driver, String url) {
            super(driver, url);
            PageFactory.initElements(driver, this);
            }
    
        

    //Localizador del username
    @FindBy(css="#user-name")
    private WebElement username;
    
    //Localizador del password
    @FindBy(css="#password")
    private WebElement password;

    //Localizador del boton de Login
    @FindBy(id=("login-button"))
    private WebElement boton_login;

            
    //Localizador de la lista de usuarios
    @FindBy(css = "login_credentials")
    private List<WebElement> user_list;        
    
    //Localizador de las contraseñas de los usuarios
    @FindBy(css = "//input[@id='password']")
    private List<WebElement> password_list;  

    @FindBy(css = "#shopping_cart_container")
    private WebElement carrito_compras;



    //Método para cargar el usuario y la contraseña, y luego iniciar sesión
    public void iniciarSesion(String usuario, String clave){
        username.sendKeys(usuario);
        password.sendKeys(clave);
        boton_login.click();
    }

   
    //Metodo carrito de compras
    public WebElement getCarrito_Compras(){
        return carrito_compras;
    }

    //Metodo verificar boton de login
    public WebElement getBoton_Login(){
        return boton_login;
    }


    
    



}
