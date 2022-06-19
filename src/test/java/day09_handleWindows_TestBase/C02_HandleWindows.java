package day09_handleWindows_TestBase;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C02_HandleWindows {
    WebDriver driver;

    @Before
    public void setUp() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @After
    public void tearDown() {
       driver.quit();
    }

    @Test
    public void test01() {
//1-amazon anasayfaya gideim
        //2-url'in amazon içerdiğini test edin
        //3.yeni pencere açıp ,bestbuy anasayfaya gideim
        //4-title in bestbuy icerdigini test edelim
       // 5_İlk sayfaya donup, sayfada Java aratalım
        //6-arama sonuclarının Java icerdigini test edelim
        //7-yeniden bestbuy in acık oldugu sayfaya gidelim
        //8-Logonun gorundugunu test edelim
        driver.get("https://www.amazon.com");
        String istenenKElime="amazon";
        String ilkSayfahandledeger=driver.getWindowHandle();
        String actualURL=driver.getCurrentUrl();
        Assert.assertTrue(actualURL.contains(istenenKElime));

        driver.switchTo().newWindow(WindowType.WINDOW);
driver.get("https://www.bestbuy.com");
        String ikinciSayfahandledeger=driver.getWindowHandle();

String actualTitle= driver.getTitle();
String expectedTitle="Best Buy";
        Assert.assertTrue(actualTitle.contains(expectedTitle));

        driver.switchTo().window(ilkSayfahandledeger);
driver.findElement(By.id("twotabsearchtextbox")).sendKeys("java"+ Keys.ENTER);
WebElement snucYazisi=driver.findElement(By.xpath("//div[@class='a-section a-spacing-small a-spacing-top-small']"));
   String sonucYazisistr=snucYazisi.getText();
   String aradigimizKeime="java";
   Assert.assertTrue(sonucYazisistr.contains(aradigimizKeime));
   driver.switchTo().window(ikinciSayfahandledeger);
   WebElement logoElementi=driver.findElement(By.xpath("(//img[@class='logo'])[1]"));
   Assert.assertTrue(logoElementi.isDisplayed());
    }
}