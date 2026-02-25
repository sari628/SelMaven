package Testing;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSVLoginTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        BufferedReader br = new BufferedReader(
                new FileReader("C:\\Users\\Administrator\\eclipse-workspace\\SelMaven\\login.csv"));

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.replace("\"","").trim().split(",");

            String username = data[0].trim();
            String password = data[1].trim();

            System.out.println("Testing: " + username);
            System.out.println("Testing: " + password);
            // Open page inside loop
            driver.get("https://practicetestautomation.com/practice-test-login/");

            driver.findElement(By.id("username")).clear();
            driver.findElement(By.id("username")).sendKeys(username);

            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys(password);

            driver.findElement(By.id("submit")).click();
        }

        br.close();
        driver.quit();
    }
}



