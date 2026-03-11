package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SearchTest {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.amazon.in");

        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");

        driver.findElement(By.id("nav-search-submit-button")).click();

        if(driver.getTitle().contains("laptop"))
        {
            System.out.println("Search Successful");
        }

//        driver.quit();
    }
}