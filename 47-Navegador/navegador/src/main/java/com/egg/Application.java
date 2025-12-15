package com.egg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Application {

    public static void main(String[] args) {
        // Configura la propiedad del sistema para el driver de Chrome
        System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
        
        //entrarAGoogle();
        //entrarAGmail();
        //entrarAInfobae();
        haciaAtras();
        
    }

    public static void entrarAGoogle(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.quit();

    }
    public static void entrarAInfobae(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.infobae.com");
        driver.quit();

    }

    public static void entrarAGmail(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.gmail.com");
        driver.quit();

    }

    public static void haciaAtras(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.navigate().to("https://www.openai.com");
        driver.navigate().to("https://www.github.com");
        driver.navigate().back();
        driver.navigate().back();
        //driver.quit();


    }

}
