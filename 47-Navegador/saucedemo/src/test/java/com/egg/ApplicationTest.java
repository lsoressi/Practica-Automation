package com.egg;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.egg.pages.Login;

//import io.cucumber.java.BeforeAll;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;


class ApplicationTest {
    protected WebDriver driver;
    private Login home;

    @BeforeEach
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        home = new Login(driver, "https://www.saucedemo.com/v1");

    }

    @Test
    void test_Login_Correcto() throws InterruptedException{
        home.logueo("standard_user",  "secret_sauce");
        Thread.sleep(3000);
    
        //Verificar que se haya logueado correctamente
        String carrito_compras = home.carrito_compras.getDomAttribute("class");;
        assertEquals("shopping_cart_container", carrito_compras, "El usuario no se logueo correctamente");
        }

        @Test
        void test_Login_Incorrecto() throws InterruptedException {
            home.logueo("standard_user", "secret_sauceee");
            Thread.sleep(3000);

            // Verificar la presencia del mensaje de error
            // Espera explícita para que el mensaje de error sea visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement error = wait
                    .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']")));
            // Comprobamos que el mensaje de error se muestra
            assertTrue(error.isDisplayed());
            assertTrue(error.getText().contains("Epic sadface"), "No aparaece el mensaje de error");

        }

@AfterEach
public void tearDown(){
    driver.quit();

}
}