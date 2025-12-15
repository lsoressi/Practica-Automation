package com.egg.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GoogleHomePage extends driver{
    private WebDriver driver;
    
     // Localiza el logo de Google en la página
    @FindBy(css = "img[alt='Google']")
    private WebElement googleLogo;

    // Localiza la caja de búsqueda en la página
    @FindBy(css = "textarea[title='Buscar']")
    private WebElement searchBox;

    // Localiza el primer elemento sugerido en la lista de sugerencias
    @FindBy(css = "div.wM6W7d")
    private WebElement firstElement;
    
   // Constructor de la clase GoogleHomePage
   public GoogleHomePage(WebDriver driver, String url) {
    super(driver, url);
    }

    // Obtiene la clase del logo de Google
    public String getLogoClass() {
        return googleLogo.getDomAttribute("class");
    }
    
    // Realiza una búsqueda en la caja de búsqueda
    public void search(String text) {
        searchBox.sendKeys(text);
    }

     // Obtiene el texto del primer elemento sugerido
    public String getFirstElementText() {
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   			WebElement firstElementVisible = wait.until(ExpectedConditions.visibilityOf(firstElement));
   			    return firstElementVisible.getText();
    }
}
