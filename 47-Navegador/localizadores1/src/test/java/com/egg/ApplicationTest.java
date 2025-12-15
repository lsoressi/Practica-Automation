package com.egg;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ApplicationTest {

   
    
        @Test
        void shouldAnswerWithTrue() {
            assertTrue(true);
        }
    
        @Test
            void localizadorPorLinkTest1() {
            System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
            WebDriver driver = new ChromeDriver();
            driver.get("https://es.wikipedia.org/wiki/Selenio");
            driver.findElement(By.linkText("elemento químico")).click();
            driver.quit();
            }
    
        @Test
            void localizadorPorLinkTest2() {
            System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
            WebDriver driver = new ChromeDriver();   
            driver.get("https://es.wikipedia.org/wiki/Selenio");
            driver.findElement(By.linkText("tabla periódica")).click();
            driver.quit();
    
            
        }
    
        @Test
            void personalizadosEtiquetaId() throws InterruptedException {
            System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
            WebDriver driver = new ChromeDriver();   
            driver.get("https://www.google.com");
            driver.manage().window().maximize();
            WebElement buscador = driver.findElement(By.cssSelector("textarea#APjFqb"));
            
            buscador.sendKeys("Rosario3");
            buscador.click();
            Thread.sleep(3000);
            WebElement buscadorGoogle = driver.findElement(By.cssSelector("input.gNO89b"));
            buscadorGoogle.click();
            Thread.sleep(5000);
            
            driver.quit(); 
            }
    
    
        @Test
        void personalizables() throws InterruptedException {
            

            System.setProperty("webdriver.chrome.driver", "C:\\webdriver/chromedriver.exe");
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-notifications"); // Deshabilita notificaciones
            options.addArguments("start-maximized");
            Thread.sleep(1000);
            WebDriver driver_1 = new ChromeDriver(options);
            
            driver_1.get("https://tiendamia.com/ar/");
            //driver_1.manage().window().maximize();
            Thread.sleep(3000);
            String selectorTodasLasCategorias = "dropdown";
            WebElement todasLasCategorias = driver_1.findElement(By.className(selectorTodasLasCategorias));
            todasLasCategorias.click();
            Thread.sleep(5000);

            String selectorOfertasSemana = "Ofertas de la semana";
            WebElement ofertasSemana = driver_1.findElement(By.linkText(selectorOfertasSemana));
            ofertasSemana.click();
            Thread.sleep(5000);
            driver_1.navigate().back();

            String selectorTodasLasCategoriasUno = "dropdown";
            WebElement masVendidas = driver_1.findElement(By.className(selectorTodasLasCategoriasUno));
            masVendidas.click();
            String selectorOfertasMasVendidas = "Más vendidos";
            WebElement ofertasMasVendidas = driver_1.findElement(By.linkText(selectorOfertasMasVendidas));
            ofertasMasVendidas.click();
            Thread.sleep(5000);
            driver_1.navigate().back();

            String miCuenta = "login-div";
            WebElement accesoMiCuenta = driver_1.findElement(By.className(miCuenta));
            accesoMiCuenta.click();
            Thread.sleep(5000);
            String botonEntrar = "lg_button";
            WebElement entrar = driver_1.findElement(By.className(botonEntrar));
            entrar.click();
            Thread.sleep(5000);

            WebElement usuario = driver_1.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > div:nth-child(20) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(3) > div:nth-child(1) > form:nth-child(1) > div:nth-child(2) > div:nth-child(2) > ul:nth-child(1) > li:nth-child(1) > div:nth-child(1) > div:nth-child(2) > input:nth-child(1)"));
            usuario.click();
            usuario.sendKeys("lsoressi@gmail.com");
            
            WebElement clave = driver_1.findElement(By.cssSelector("#password-log" ));
            clave.click();
            clave.sendKeys("123454321");
            clave.click();

            WebElement boton_Ingresar = driver_1.findElement(By.cssSelector("#login-button"));
            boton_Ingresar.click();
            Thread.sleep(5000);

            WebElement boton_Registro = driver_1.findElement(By.cssSelector("button[title='Regístrate']"));
            boton_Registro.click();
            Thread.sleep(5000);

            driver_1.quit();
            
        
        }
    } 

        
    // ChromeOptions options = new ChromeOptions();
    // options.addArguments("--disable-notifications"); // Deshabilita notificaciones
    // WebDriver driver = new ChromeDriver(options);
    // WebElement cerrar = otroTab.findElement(By.cssSelector("div#registration-home-popup3_div_button.close"));



