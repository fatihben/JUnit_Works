package day07_assertions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class ornek2 {
    WebDriver driver;
    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    }

    @Test
    public void name() {
        driver.get("https://www.amazon.com/");

        WebElement ddm=driver.findElement(By.id("searchDropdownBox"));
        Select select=new Select(ddm);

        List<WebElement> DdmList=select.getOptions();
        System.out.println(DdmList.size());
        int actualSize=DdmList.size();
        int expectedSize=45;
        Assert.assertEquals(actualSize,expectedSize);

    }

    @Test
    public void name2() {
        driver.get("https://www.amazon.com/");

        WebElement ddm=driver.findElement(By.id("searchDropdownBox"));
        Select select=new Select(ddm);

        select.selectByValue("search-alias=stripbooks-intl-ship");
driver.findElement(By.id("twotabsearchtextbox")).sendKeys("java"+ Keys.ENTER);
        System.out.println(driver.findElement(By.xpath("//*[@id=\"search\"]/span/div/h1/div/div[1]/div/div/span[1]")).getText());
   String actualSonuc=driver.findElement(By.xpath("//*[@id=\"search\"]/span/div/h1/div/div[1]/div/div/span[3]")).getText();
    String expectedSonuc="java";
    Assert.assertTrue(actualSonuc.contains(expectedSonuc));
    }
}
