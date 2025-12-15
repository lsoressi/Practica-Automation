package com.egg;

//import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
// import org.openqa.selenium.chrome.ChromeOptions;
// import org.openqa.selenium.edge.EdgeDriver;
// import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertNotEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

class ApplicationTest {

    public static void main(String[] args) throws Exception {
    }



    @Test
    void implicit_Wait() throws InterruptedException {
        // Configura la propiedad del sistema para el driver de Chrome
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        driver.navigate().to("https://www.linkedin.com/");
        WebElement inicio_Sesion = driver
                .findElement(By.cssSelector("a[class='nav__button-secondary btn-secondary-emphasis btn-md']"));
        inicio_Sesion.click();
        driver.quit();

    }

    @Test
    void search_Google_Implicit() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://es.wikipedia.org");
        WebElement buscador = driver.findElement(By.cssSelector("#searchInput"));
        buscador.sendKeys("Rosario, Argentina");
        // el metodo submit es como dar enter
        buscador.submit();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        assertEquals("Rosario (Argentina) - Wikipedia, la enciclopedia libre", driver.getTitle());
        driver.quit();

    }

    @Test
    void implicit_Wait_2() throws InterruptedException {
        // Configura la propiedad del sistema para el driver de Chrome
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        driver.navigate().to("https://www.github.com");
        WebElement mailField = driver.findElement(By.cssSelector("#hero_user_email"));
        mailField.sendKeys("mailPrueba");
        Thread.sleep(3000);

        // Cerrar el navegador
        driver.quit();
    }

    @Test
    void explicita_Wait() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        // Inicializar el navegador, maximizar la pantalla y abrir Google
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");

        // Esperar a que el cuadro de busqueda de Google sea visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement busqueda = driver.findElement(By.id("APjFqb"));
        wait.until(ExpectedConditions.visibilityOf(busqueda));
        busqueda.sendKeys("Rosario3");
        busqueda.click();
        Thread.sleep(3000);
        WebElement buscadorGoogle = driver.findElement(By.cssSelector("input.gNO89b"));
        buscadorGoogle.click();
        Thread.sleep(5000);
        // Cerrar el navegador
        driver.quit();
    }

    
    @Test
    void explicita_Wait_2() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");

        // Inicializar el navegador, maximizar la pantalla, espera implicita para la
        // carga de la pag y luego abrir saucedemo
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/v1/");

        // Hacemos una espera explicita para que los campos user y password carguen
        // correctamente
        WebDriverWait explicit_Wait = new WebDriverWait(driver, Duration.ofSeconds(1));
        WebElement usurario = explicit_Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        WebElement clave = explicit_Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        WebElement login = explicit_Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
        String remove = ".btn_secondary.cart_button";
        String carrito = ".fa-layers-counter.shopping_cart_badge";
        String producto = "a[id='item_4_title_link'] div[class='inventory_item_name']";
        String agregar = ".btn_primary.btn_inventory";

        usurario.sendKeys("standard_user");
        clave.sendKeys("secret_sauce");
        login.click();

        WebElement elegir_producto = driver.findElement(By.cssSelector(producto));
        elegir_producto.click();
        WebElement boton_agregar = driver.findElement(By.cssSelector(agregar));
        boton_agregar.click();

        WebElement boton_carrito = driver.findElement(By.cssSelector(carrito));
        boton_carrito.click();

        
        

        if (driver.findElement(By.cssSelector(remove)).isDisplayed()) {
            WebElement boton_remove = driver.findElement(By.cssSelector(remove));
            System.out.println("Remove visible");
            boton_remove.click();

        } else {
            System.out.println("Remove no visble");
        }

    }

    
//  @BeforeEach
//     public void setUp() {
//         System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
//         ChromeOptions options = new ChromeOptions();
//         //WebDriver driver = new ChromeDriver(options);
//         // Maximiza la ventana del navegador
//     }


   
}



