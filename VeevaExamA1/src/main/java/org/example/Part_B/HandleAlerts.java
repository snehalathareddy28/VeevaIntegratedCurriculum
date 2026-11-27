package org.example.Part_B;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* handling alerts
here iam using one of the automation practice website link(https://the-internet.herokuapp.com/javascript_alerts),
 that has all the things which i need to write script as given in question */

public class HandleAlerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // 1. Handle Confirmation Alert
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        Alert confirmAlert = driver.switchTo().alert();

        // Print alert message
        System.out.println("Confirmation Alert: " + confirmAlert.getText());

        // Accept the alert
        confirmAlert.accept();

        Thread.sleep(2000);

        // 2. Handle Prompt Alert
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert promptAlert = driver.switchTo().alert();

        // Enter text into prompt
        promptAlert.sendKeys("Automation Test");

        // Dismiss the alert
        promptAlert.dismiss();

        Thread.sleep(2000);

        driver.quit();
    }
}
