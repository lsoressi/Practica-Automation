package com.egg.pages;

//import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class Login extends Driver{
    //private WebDriver driver;
    
    //Localiza el campo de usuario
    @FindBy(css = "#user-name")
    private WebElement user_name;

    //Localiza el campo de contraseña
    @FindBy(css = "#password")
    private WebElement password;

    //Localizamos el boton de login
    @FindBy(css = "#login-button")
    private WebElement login_boton;

    //Carrito de comprar        
    @FindBy(css = "#shopping_cart_container")
    public WebElement carrito_compras;

    //Constructor de la clase Login
    public Login(WebDriver driver, String url) {
        super(driver, url);
        }

    //Metodo para ingresar el usuario
    public void ingresar_Usuario(String text) {
        user_name.sendKeys(text);
        }

    //Metodo para ingresar la contraseña
    public void ingresar_Clave(String text) {
        password.sendKeys(text);
        }

    //Metodo para hacer click en el boton de login
    public void click_boton_login() {
        login_boton.click();
        }

    //Metodo de logueo
    public void logueo(String ingresar_usuario, String ingresar_Clave){
        ingresar_Usuario(ingresar_usuario);
        ingresar_Clave(ingresar_Clave);
        click_boton_login();

    }

    
    //Metodo mostrar carrito de compras
    public void logueo_correcto() {
        carrito_compras.click();
        }

    

    




} 
    

