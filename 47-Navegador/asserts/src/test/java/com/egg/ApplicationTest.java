package com.egg;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;


class ApplicationTest {
    WebDriver driver;

    // Configuración inicial antes de cada prueba
    @BeforeEach
    public void setUp() {
        // Establece la ubicación del driver de Chrome
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        // Inicializa el driver de Chrome con las opciones configuradas
        driver = new ChromeDriver(options);
    }

    // Prueba para verificar que el título de la página sea "Google"
    @Test
    void assertEquals_test() {
        // Maximiza la ventana del navegador
        driver.manage().window().maximize();
        // Navega a la página de Google
        driver.get("https://www.google.com");
        // Obtiene el título de la página
        String title = driver.getTitle();
        // Verifica que el título sea "Google"
        assertEquals("Google", title, "El titulo no coincide");
    }

    // Prueba para verificar que el atributo de clase del logo no sea incorrecto
    @Test
    void assertNotEquals_verificar_logo() {
        // Inicializa un nuevo driver de Chrome
        WebDriver driver = new ChromeDriver();
        // Maximiza la ventana del navegador
        driver.manage().window().maximize();
        // Navega a la página de Google
        driver.get("https://www.google.com");
        // Encuentra el elemento del logo por su clase
        WebElement logo = driver.findElement(By.className("lnXdpd"));
        // Obtiene el atributo de clase del logo
        String logo_class = logo.getDomAttribute("class");
        // Verifica que el atributo de clase no sea "logo equivocado"
        assertNotEquals("logo equivocado", logo_class, "El clase si coincide");
        // Cierra el navegador
        driver.quit();
    }

    @Test
    void test_Assert_True() {
        // Creamos una instancia de espera explícita de 10 segundos
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Navegamos a la pagina de Google
        driver.get("https://www.google.com");
        // Encuentra el elemento del cuadro de búsqueda usando su selector CSS y escribe
        // el texto "hotmail"
        WebElement searchBox = driver.findElement(By.cssSelector("textarea.gLFyf"));
        searchBox.sendKeys("Hotmail");

        // Espera hasta que el primer elemento de sugerencia sea visible y guárdalo en
        // un WebElement
        WebElement primer_Elemento = wait
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.wM6W7d")));
        // Verifica que el texto de la primera sugerencia contenga la palabra "hotmail"
        assertTrue(primer_Elemento.getText().contains("hotmail"));

    }

    @Test
    void test_Assert_False() {
        

        // Navegamos a la página del Banco Nación
        driver.get("https://www.bna.com.ar");

        // Encuentra el botón de Home Banking en el encabezado usando su selector CSS
        WebElement boton_HomeBanking = driver.findElement(By.className("btn-Homebanking-Header"));

        // Obtiene el atributo de clase del botón de Home Banking
        String homeBanking_Class = boton_HomeBanking.getDomAttribute("class");

        // Verifica que el atributo de clase no sea nulo, lo que indica que el botón
        // existe
        assertFalse(null == homeBanking_Class, "El botón no existe");
    }

    @Test
    void assert_False_2(){
        String prueba = "comparando";
        String prueb2 = "comparando";
        assertFalse(prueba != prueb2);
        System.out.println("Los textos son iguales");

        
    }

    // Limpieza después de cada prueba
    @AfterEach
    public void tearDown() {
        // Cierra el navegador
        driver.quit();
    }
}
