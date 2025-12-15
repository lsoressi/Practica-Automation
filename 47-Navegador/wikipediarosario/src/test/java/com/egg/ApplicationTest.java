package com.egg;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//import static org.junit.jupiter.api.Assertions.assertTrue;

class ApplicationTest {

    @Test
    void localizadorPorLinkTest1() throws InterruptedException {
            System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.wikipedia.org");
            WebElement idioma = driver.findElement(By.cssSelector("a[id='js-link-box-es'] strong"));
            idioma.click();
            WebElement buscador = driver.findElement(By.cssSelector("#searchInput"));
            buscador.sendKeys("Rosario, Argentina");
            //buscador.click();
            Thread.sleep(3000);
            
            WebElement buscado = driver.findElement(By.cssSelector("form[id='searchform'] button[class='cdx-button cdx-button--action-default cdx-button--weight-normal cdx-button--size-medium cdx-button--framed cdx-search-input__end-button']"));
            buscado.click();
            //Thread.sleep(3000);

            WebElement rio = driver.findElement(By.linkText("río Paraná"));
            rio.click();
            //Thread.sleep(3000);
            driver.navigate().back();

            WebElement departamento = driver.findElement(By.linkText("departamento Rosario"));
            departamento.click();
            //Thread.sleep(3000);
            driver.navigate().back();

            WebElement cunaBandera = driver.findElement(By.linkText("Cuna de la Bandera Argentina"));
            cunaBandera.click();
            //Thread.sleep(3000);
            driver.navigate().back();
            
            driver.quit();
            
    }
}
