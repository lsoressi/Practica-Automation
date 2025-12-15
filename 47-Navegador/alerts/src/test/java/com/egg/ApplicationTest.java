package com.egg;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;

// import org.junit.jupiter.api.AfterEach;
// import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;



   
class ApplicationTest {
    private WebDriver driver;
 
    @BeforeEach
        void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        driver = new ChromeDriver();
        
        }
    
       @Test
    void alert() throws InterruptedException {
        
        
        driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_prompt");
        driver.manage().window().maximize();

        // 2. Cambiar al iframe que contiene el botón 'Try it'
        driver.switchTo().frame("iframeResult");

        // 3. Dar clic en el botón "Try it"
        WebElement tryItButton = driver.findElement(By.xpath("//button[text()='Try it']"));
        tryItButton.click();
        // 4. Manejar la alerta emergente y escribir en el campo
        Alert alert = driver.switchTo().alert();
        Thread.sleep(2000, 0);
        alert.sendKeys("Luciana"); // Ingresa tu nombre aquí
        alert.accept(); // Da clic en "Aceptar"

        Thread.sleep(2000);
        driver.quit();
    }
            
        //Test del dropdown y los checkbox
             @Test
         void opciones() throws InterruptedException {
            //  System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
            //     WebDriver driver = new ChromeDriver();
             
                driver.get("https://trytestingthis.netlify.app/");
                driver.manage().window().maximize();
                //Comando select para los dropdaown
                Select opciones = new Select(driver.findElement(By.cssSelector("#option")));
                opciones.selectByContainsVisibleText("Option 1");
                Thread.sleep(2000); // Espera 2 segundos
                opciones.selectByVisibleText("Option 2");
                Thread.sleep(2000); // Espera 2 segundos
                opciones.selectByVisibleText("Option 3"); 
                Thread.sleep(2000); // Espera 2 segundos

                WebElement checkBox_1 = driver.findElement(By.name("option1"));
                checkBox_1.click();
                Thread.sleep(2000); // Espera 2 segundos 
                checkBox_1.click();
                Thread.sleep(2000); // Espera 2 segundos
                WebElement checkBox_2 = driver.findElement(By.name("option2"));
                checkBox_2.click();
                Thread.sleep(2000); // Espera 2 segundos 
                checkBox_2.click();
                WebElement checkBox_3 = driver.findElement(By.name("option3"));
                checkBox_3.click();
                Thread.sleep(2000); // Espera 2 segundos 
                checkBox_3.click();
                
                 driver.quit();  
            
        }
    }
                

            
            

     
        //     @Test
        //     public void alertTest() {
        //         System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        //     WebDriver driver = new ChromeDriver(); 
        //     driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_alert"); 
        //     // Cambiar al iframe que contiene el botón 
        //     driver.switchTo().frame("iframeResult"); 
        //     // Hacer clic en el botón para activar la alerta 
        //     driver.findElement(By.xpath("/html/body/button")).click(); 
        //     // Cambiar a la alerta 
        //     Alert alert = driver.switchTo().alert(); 
        //     // Testear 
        //     assertEquals("I am an alert box!", alert.getText()); 
        //     // Aceptar la alerta 
        //     alert.accept(); 
        //     // Cerrar el navegador 
        //     driver.quit();
        //     }
        // }