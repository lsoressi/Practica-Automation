package com.egg;

import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//import static org.junit.jupiter.api.Assertions.assertTrue;

//Localización por Id
//El ID es el localizador más específico y confiable en Selenium, ya que su valor debe ser único en toda la página. 
//Usarlo permite encontrar elementos de forma rápida y eficiente.
//Explora Wikipedia e identifica tres elementos con el atributo id.
//Navegue a Wikipedia.
//Realice clic en los elementos identificados.
//(Opcional) Utiliza la función de retroceso en el navegador.
//Ejecuta el programa y verifica que:
//Se abre el navegador automáticamente.
//Se realicen correctamente las operaciones programadas.

class ApplicationTest {

    public static void main(String[] args) throws Exception {
    }

    @Test
    void wikipedia() throws InterruptedException {

        // Configura la propiedad del sistema para el driver de Chrome
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.wikipedia.org");
        driver.manage().window().maximize();
        WebElement elemento1 = driver.findElement(By.id("js-link-box-fr"));
        elemento1.click();
        driver.navigate().back();
        driver.manage().window().maximize();
        WebElement element2 = driver.findElement(By.id("js-link-box-de"));
        element2.click();
        driver.quit();
    }


    @Test
    void localizadorPorNombreWikipedia() {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.wikipedia.org");
        driver.findElement(By.name("search")).click();
        driver.quit();
    }

    @Test

    void localizadorPorNombreGitHub() {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.github.com");
        WebElement entrada = driver.findElement(By.name("user_email"));
        entrada.click();
        entrada.sendKeys("lss@gmail.com");
        driver.quit();
    }

    @Test
    void porIdGitHub() {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.github.com");
        WebElement entrada = driver.findElement(By.id("hero_user_email"));
        entrada.click();
        entrada.sendKeys("lss@gmail.com");
        WebElement botonSingUp = driver.findElement(By.xpath("//*[@id=\"FormControl--:Rjahb:\"]/div/button"));
        botonSingUp.click();
        driver.quit();

    }
}