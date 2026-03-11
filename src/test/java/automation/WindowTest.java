package automation;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowTest {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/windows");

        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        Set<String> windows = driver.getWindowHandles();

        for(String window : windows)
        {
            driver.switchTo().window(window);
        }

        System.out.println("New Page Title: " + driver.getTitle());

        driver.close();

        driver.switchTo().window(parentWindow);

//        driver.quit();
    }
}