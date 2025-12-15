package com.egg;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.egg.pages.Carrito_Compras;
import com.egg.pages.Menu_Principal;
import com.egg.pages.Pagina_Salida;
import com.egg.pages.Pagina_Compras;
import com.egg.pages.Pagina_Inicio;
import com.egg.pages.Pagina_Salida;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

class ApplicationTest {
    protected WebDriver driver;
    private Pagina_Inicio home;
    

    @BeforeEach
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-web-security");
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        driver = new ChromeDriver(options);
        home = new Pagina_Inicio(driver, "https://www.saucedemo.com/v1/index.html");
        //driver.manage().window().maximize();

    }
    
    @AfterEach  
    public void tearDown() {
        driver.quit();
    }


    @Test
    void inicio_sesion_nulos() throws InterruptedException {

        // Intenta iniciar sesión sin ingresar el usuario ni la contraseña (vacio)
        home.iniciarSesion("", "");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement error = wait
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']")));
        assertTrue(error.isDisplayed());
        assertTrue(error.getText().contains("Epic sadface"), "No aparaece el mensaje de error");
    }

     @Test
     void inicio_sesion_correctos() throws InterruptedException {
            home.iniciarSesion("standard_user",  "secret_sauce");
            //Verificar que se haya logueado correctamente
            String carrito_compras = home.getCarrito_Compras().getDomAttribute("class");;
            assertEquals("shopping_cart_container", carrito_compras, "El usuario no se logueo correctamente");
            
    }

    @Test
    void inicio_sesion_incorrectos() throws InterruptedException {
        home.iniciarSesion("standard_user",  "secret_sauceeee");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement error = wait
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']")));
        assertTrue(error.isDisplayed());
        assertTrue(error.getText().contains("Epic sadface"), "No aparaece el mensaje de error");

    }

    @Test
    void log_Out() throws InterruptedException {
        home.iniciarSesion("standard_user",  "secret_sauce");
        //Instancie un nuevo objeto de la clase Menu_Principal
        Menu_Principal menu = new Menu_Principal(driver);
        menu.abrir_Menu();
        //Verifico que el menu se haya abierto correctamente
        Thread.sleep(3000);
        menu.cerrar_Sesion();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(home.getBoton_Login()));
        assertTrue(home.getBoton_Login().isDisplayed());     
        
    }

    @Test 
    void comprar_productos() throws InterruptedException {
        home.iniciarSesion("standard_user",  "secret_sauce");
        Pagina_Compras compras = new Pagina_Compras(driver);
        compras.seleccionar_Producto1();
        compras.seleccionar_Producto2();
        //Thread.sleep(3000);
        compras.verificar_clase_boton_agregar();
        home.getCarrito_Compras().click();
        //Thread.sleep(3000);
        Carrito_Compras carrito = new Carrito_Compras(driver);
        carrito.eliminar_Producto();
        //Thread.sleep(3000);
        carrito.comprar();
        //Thread.sleep(3000);
        Pagina_Salida finalizar_compra = new Pagina_Salida(driver);
        finalizar_compra.rellenar_formulario("Luciana", "Gomezz","23455" );
        finalizar_compra.terminar_compra();
        Thread.sleep(3000);
        finalizar_compra.verificar_compra_finalizada();

}


}
