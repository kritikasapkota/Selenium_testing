package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FormTest {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys("Kritika");

        driver.findElement(By.id("userEmail")).sendKeys("kritika@email.com");

        driver.findElement(By.id("currentAddress")).sendKeys("India");

        driver.findElement(By.id("permanentAddress")).sendKeys("Tamil Nadu");

        driver.findElement(By.id("submit")).click();

        System.out.println("Form Submitted Successfully");

//        driver.quit();
    }
}