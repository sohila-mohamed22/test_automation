package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestDynamicWebImplicitWait {
    @Test
    public void testAuto(){
        // open chrome and navigate
        WebDriver driver = new ChromeDriver();

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");

        // locate first element
        By adderElement = By.xpath("//*[@id=\"adder\"]");

        WebElement webpAdderElement = driver.findElement(adderElement);

        webpAdderElement.click();

        // locate second element
        By revealElement = By.xpath("//*[@id=\"reveal\"]");

        // implicit wait
        WebElement webRevealElement = driver.findElement(revealElement);

        webRevealElement.click();


        // locate text area element
        By textAreaElement = By.xpath("//*[@id=\"revealed\"]");

        // implicit wait
        WebElement webpTextAreaElement = driver.findElement(textAreaElement);

        webpTextAreaElement.sendKeys("First Assignment");




    }
}
