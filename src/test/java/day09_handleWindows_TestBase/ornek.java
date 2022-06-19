package day09_handleWindows_TestBase;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import utilities.TestBase;

import java.time.Duration;

public class ornek extends TestBase {
    WebDriver driver;


    @Before
    public void setUp() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @Test
    public void name() {
        driver.get("https://www.amazon.com");
        String whd=driver.getWindowHandle();
        String actualTitle="Amazon";
        String expectedTitle=driver.getTitle();
        Assert.assertTrue(expectedTitle.contains(actualTitle));
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.techproeducation.com");
        String expectedTitle2="Techpro";
        String actualTitle2=driver.getTitle();


        Assert.assertTrue(actualTitle2.contains(expectedTitle2));
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.wallmart.com");
        String expectedTitle3="Walmart";
        String actualTitle3=driver.getTitle();
        //Assert.assertTrue(actualTitle3.contains(expectedTitle3));
        driver.switchTo().window(whd);
        String expectedTitle4="Amazon";
        String actualTitle4=driver.getTitle();
        Assert.assertTrue(actualTitle4.contains(expectedTitle4));

    }
}
