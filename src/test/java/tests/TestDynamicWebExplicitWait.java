package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestDynamicWebExplicitWait {
    @Test
    public void testAuto2(){
        // open chrome and navigate
        WebDriver driver = new ChromeDriver();

        // Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");

        // locate first element
        By adderElement = By.xpath("//*[@id=\"adder\"]");

        WebElement webpAdderElement = driver.findElement(adderElement);

        webpAdderElement.click();

        // locate second element
        By revealElement = By.xpath("//*[@id=\"reveal\"]");

        // explicit wait
        WebElement webRevealElement = wait.until(ExpectedConditions.presenceOfElementLocated(revealElement));

        webRevealElement.click();


        // locate text area element
        By textAreaElement = By.xpath("//*[@id=\"revealed\"]");

        // explicit wait
        WebElement webpTextAreaElement = wait.until(ExpectedConditions.visibilityOfElementLocated(textAreaElement));

        webpTextAreaElement.sendKeys("First Assignment");




    }
}
