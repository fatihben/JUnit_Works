package day08_alerts;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C01_Alerts {
    WebDriver driver;

    @Before
            public void setUp() {

        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    }
    @Test
    public void test01(){
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button")).click();
driver.switchTo().alert().accept();

WebElement alert = driver.findElement(By.xpath("//p[@id='result']"));
String actualResultYazisi=alert.getText();
String expectedResultYazisi="You successfully clicked an alert";
        Assert.assertEquals(actualResultYazisi,expectedResultYazisi);
    }
}
