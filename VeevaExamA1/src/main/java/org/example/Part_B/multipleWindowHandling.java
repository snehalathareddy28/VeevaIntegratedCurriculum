package org.example.Part_B;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*multipleWindowHandling
here iam using one of the automation practice website link(https://the-internet.herokuapp.com/javascript_alerts),
 that has all the things which i need to write script as given in question */

public class multipleWindowHandling {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/windows");

        // Step 1: Capture parent window ID
        String parentWindow = driver.getWindowHandle();

        System.out.println("Parent Window ID: " + parentWindow);

        // Step 2: Click the link to open a new tab
        driver.findElement(By.linkText("Click Here")).click();

        // Step 3: Get all window IDs
        Set<String> allWindows = driver.getWindowHandles();

        // Step 4: Switch to child window
        for (String window : allWindows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                // Print child window title
                System.out.println("Child Window Title: "
                        + driver.getTitle());

                // Close only the child tab
                driver.close();
            }
        }

        // Step 5: Switch back to parent window
        driver.switchTo().window(parentWindow);

        System.out.println("Parent Window Title: "
                + driver.getTitle());

        driver.quit();
    }
}
