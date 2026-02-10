package tests;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestWebForm {
    @Test
    public void testAuto(){

        // open chrome and navigate
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.selenium.dev/selenium/web/web-form.html");

        // locate test element
        By textElement = By.xpath("/html/body/main/div/form/div/div[1]/label[1]");

        WebElement webTextElement = driver.findElement(textElement);

        webTextElement.sendKeys("sohila");

        // locate password element
        By passwdElement = By.xpath("/html/body/main/div/form/div/div[1]/label[2]");

        WebElement webpasswdElement = driver.findElement(passwdElement);

        webpasswdElement.sendKeys("sohila1234");

        // locate text area element
        By textAreaElement = By.xpath("/html/body/main/div/form/div/div[1]/label[3]");

        WebElement webpTextAreaElement = driver.findElement(textAreaElement);

        webpTextAreaElement.sendKeys("First Assignment");

        // locate check box element
        By checkBoxElement = By.xpath("//*[@id=\"my-check-1\"]");

        WebElement webCheckBoxElement = driver.findElement(checkBoxElement);

        Assert.assertTrue(webCheckBoxElement.isSelected());

        // locate drop down menu element
        By dropMenuElement = By.xpath("/html/body/main/div/form/div/div[2]/label[1]/select");

        WebElement webDropMenuElement = driver.findElement(dropMenuElement);
    }
}
