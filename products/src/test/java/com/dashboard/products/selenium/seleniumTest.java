package com.dashboard.products.selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class seleniumTest {
    public static void main(String args[]) {
        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:8081/selenium.html");
        System.out.println(driver.getTitle());

        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("admin");
        System.out.println(driver.findElement(By.id("username")).getAttribute("value"));

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("1234");
        System.out.println(driver.findElement(By.id("password")).getAttribute("value"));

        WebElement clickBtn = driver.findElement(By.id("loginBtn"));
        clickBtn.click();

        WebElement dropdown = driver.findElement(By.id("country"));
        Select country = new Select(dropdown);
        country.selectByVisibleText("Germany");
        System.out.println(country.getFirstSelectedOption().getText());

        WebElement radioBtn = driver.findElement(By.id("male"));
        radioBtn.click();
        System.out.println(radioBtn.isSelected());

        WebElement checkbox = driver.findElement(By.id("selenium"));
        checkbox.click();
        System.out.println(checkbox.isSelected());

        WebElement feedback = driver.findElement(By.id("feedback"));
        feedback.sendKeys("this is for the test be carefull and this is writing is only for the testing perpose and it not intend to harm any kind on animal and any other type of creature and think first and if you hhave any complane then i not do any thing do by your self so sumimasen");

        WebElement alertBtn = driver.findElement(By.id("alertBtn"));
        alertBtn.click();
        Alert alert = driver.switchTo().alert();
        alert.accept();

        WebElement hiddenElement = driver.findElement(By.id("showBtn"));
        hiddenElement.click();
        System.out.println(hiddenElement.getText());
        System.out.println(driver.findElement(By.id("hiddenText")).getText());

        String table = driver.findElement(By.id("employeeTable")).getText();
        System.out.println(table);

        Actions action = new Actions(driver);
        WebElement hover = driver.findElement(By.id("hoverBox"));
        action.moveToElement(hover).perform();

        WebElement link = driver.findElement(By.id("googleLink"));
        link.click();


        System.out.println("Login Successful");

        driver.quit();
    }
}
