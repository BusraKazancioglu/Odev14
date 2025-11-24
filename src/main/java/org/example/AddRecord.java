package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;


public class AddRecord {
    public static void main(String[] args)throws InterruptedException{

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/webtables");
        driver.manage().window().maximize();


        WebElement addNewRecordButton = driver.findElement(By.cssSelector("#addNewRecordButton"));
        addNewRecordButton.click();

        Thread.sleep(1000);

        WebElement formTitle = driver.findElement(By.cssSelector("#registration-form-modal"));
        formTitle.getText();

        Thread.sleep(1000);

        WebElement firstNameInput = driver.findElement(By.cssSelector("#firstName"));
        firstNameInput.sendKeys("Büşra");

        WebElement lastNameInput = driver.findElement(By.cssSelector("#lastName"));
        lastNameInput.sendKeys("Kazancıoğlu");

        WebElement emailInput = driver.findElement(By.cssSelector("#userEmail"));
        emailInput.sendKeys("bk@gmail.com");

        WebElement ageInput = driver.findElement(By.cssSelector("#age"));
        ageInput.sendKeys("33");

        WebElement salaryInput = driver.findElement(By.cssSelector("#salary"));
        salaryInput.sendKeys("1000");

        WebElement departmentInput = driver.findElement(By.cssSelector("#department"));
        departmentInput.sendKeys("QA");

        Thread.sleep(1000);

        WebElement submitButton = driver.findElement(By.cssSelector("#submit"));
        submitButton.click();

        Thread.sleep(1000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> edits = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector("span[id^='edit-record']")
                )
        );

        WebElement lastEdit = edits.get(edits.size() - 1);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", lastEdit
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", lastEdit);

        Thread.sleep(1000);

        WebElement editEmailInput = driver.findElement(By.cssSelector("#userEmail"));

        editEmailInput.clear();
        editEmailInput.sendKeys("bbkazancioglu@gmail.com");

        WebElement editSubmit = driver.findElement(By.cssSelector("#submit"));
        editSubmit.click();

        List<WebElement> rows = driver.findElements(By.cssSelector("div.rt-tr-group"));
        WebElement lastRow = rows.get(rows.size() - 7);

        List<WebElement> cells = lastRow.findElements(By.cssSelector("div.rt-td"));
        String email = cells.get(3).getText();   // Email = index 3

        System.out.println("Email: " + email);

        //Assert.assertEquals(email,"bbkazancioglu@gmail.com");
    }
}
