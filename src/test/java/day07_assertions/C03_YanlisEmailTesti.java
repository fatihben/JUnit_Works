package day07_assertions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C03_YanlisEmailTesti {
    /*
    Bir Class olusturalim YanlisEmailTesti
http://automationpractice.com/index.php sayfasina gidelim
Sign in butonuna basalim
Email kutusuna @isareti olmayan bir mail yazip enter’a bastigimizda
“Invalid email address” uyarisi ciktigini test edelim

     */
    static WebDriver driver;
    @Before
    public static void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("http://automationpractice.com/index.php");
    }

@After
    public void tearDown(){
        driver.close();
    }
@Test
    //http://automationpractice.com/index.php sayfasina gidelim
    public void test01(){
        driver.get("http://automationpractice.com/index.php");
        //Sign in butonuna basalim
    driver.findElement(By.xpath("//*[@id=\"header\"]/div[2]/div/div/nav/div[1]/a"));
WebElement mailKutusu=driver.findElement(By.xpath("//*[@id=\"email_create\"]"));
mailKutusu.sendKeys("mehmetgmail.com"+ Keys.ENTER);
//WebElement uyariyazisi=driver.findE*lement(By.xpath(""));
    }


}
