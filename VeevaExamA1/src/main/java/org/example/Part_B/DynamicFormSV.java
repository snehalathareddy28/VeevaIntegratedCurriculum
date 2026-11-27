package org.example.Part_B;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

import static java.awt.SystemColor.menu;

/* Dynamic form submission and validation
here iam using one of the automation practice website link(https://automationexercise.com/),
 that has all the things which i need to write script as given in question */
/*Here iam add extra code because to submit there are some mandatary felids
 */
public class DynamicFormSV {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();

        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.findElement(By.xpath("//a[@href='/login']")).click();
        driver.findElement(By.xpath("//input[@name='name']")).sendKeys("snehareddy2828");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("snehaareddy911@gmail.com");
        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();

        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("snehareddy28");

        driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys("sneha");
        driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("reddy");

        driver.findElement(By.xpath("//input[@data-qa='address2']")).sendKeys("nallacheruvu");
        driver.findElement(By.xpath("//input[@data-qa='address']")).sendKeys("pallevandlapalli");
        driver.findElement(By.xpath("//input[@name='name']")).sendKeys("snehareddy");

        driver.findElement(By.xpath("//input[@data-qa='state']")).sendKeys("anantapur");
        driver.findElement(By.xpath("//input[@data-qa='city']")).sendKeys("kadiri");
        driver.findElement(By.xpath("//input[@data-qa='zipcode']")).sendKeys("515551");
        driver.findElement(By.xpath("//input[@data-qa='mobile_number']")).sendKeys("9014346804");


        //selecting country(Australia) from select box
        WebElement country = driver.findElement(By.xpath("//select[@data-qa='country']"));
        Select selectCountry = new Select(country);
        selectCountry.selectByVisibleText("Australia");

        //accepting terms and condition with checking the condition
        WebElement conditionalterms = driver.findElement(By.id("newsletter"));
        if(!conditionalterms.isSelected()){
            conditionalterms.click();
        }

        driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();

        WebElement successHeading = driver.findElement(By.xpath("//h2[@data-qa='account-created']"));
        if(successHeading.isDisplayed() && successHeading.getText().equals("ACCOUNT CREATED!")){
            System.out.println("Passed : registration"+successHeading.getText());
        }
        else{
            System.out.println("failed : not registration"+successHeading.getText());

        }

        driver.quit();
    }
}

