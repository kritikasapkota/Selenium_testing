package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckboxRadioTest {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/checkbox");

        driver.findElement(By.xpath("//button[@title='Toggle']")).click();

        driver.findElement(By.xpath("//span[text()='Desktop']")).click();

        System.out.println("Checkbox selected successfully");

//        driver.quit();
    }
}