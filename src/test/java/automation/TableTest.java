package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TableTest {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/tables");

        String firstName = driver.findElement(By.xpath("//table[@id='table1']/tbody/tr[1]/td[2]")).getText();
        String lastName = driver.findElement(By.xpath("//table[@id='table1']/tbody/tr[1]/td[1]")).getText();
        String email = driver.findElement(By.xpath("//table[@id='table1']/tbody/tr[1]/td[3]")).getText();

        System.out.println("Row Data:");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Email: " + email);

//        driver.quit();
    }
}