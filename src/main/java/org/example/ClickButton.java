package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import static java.lang.Thread.sleep;

public class ClickButton {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/elements");

        WebElement buttonMenu = driver.findElement(By.cssSelector("#item-4"));
        buttonMenu.click();

        sleep(5000);

        WebElement clickMeButon = driver.findElements(By.cssSelector("button.btn.btn-primary")).get(2);
        clickMeButon.click();
        WebElement dynamicClickMessage = driver.findElement(By.id("dynamicClickMessage"));
        String message = dynamicClickMessage.getText();
        Assert.assertEquals(message, "You have done a dynamic click");

        sleep(5000);

        driver.close();
    }

}
