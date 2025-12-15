package com.egg;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;

import com.egg.pages.GoogleHomePage;
//import com.egg.pages.googleHomePage;

import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

class ApplicationTest {

   protected WebDriver driver;
   private GoogleHomePage home;

   @BeforeEach
   public void setUp() {
       System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
       driver = new ChromeDriver();
       home = new GoogleHomePage(driver, "https://www.google.com");

   }

   @Test
   void testGoogleLogoClass() throws InterruptedException{
        // Obtiene la clase del logo de Google
        String logoClass = home.getLogoClass();

        // Verifica que la clase del logo sea "lnXdpd"
        assertEquals("lnXdpd", logoClass, "Los logos no tienen la misma clase");

        //Realiza una  busqueda de la palabra "hotmail"
        String busqueda = "hotmail";
        home.search(busqueda);
        Thread.sleep(2000);

        // Obtiene el texto del primer elemento de los resultados de búsqueda
        String firstElementText = home.getFirstElementText();

        // Verifica que el primer elemento contenga la palabra "hotmail"
        assertEquals("hotmail", firstElementText, "El primer elemento no contiene la palabra 'hotmail'");
    }

    @AfterEach
    public void tearDown() {
        // Cierra el navegador
        driver.quit();
    }


}
