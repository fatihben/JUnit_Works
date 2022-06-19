package day09_handleWindows_TestBase;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C01_HandleWindows {

      WebDriver driver;

       @Before
        public void setUp(){

        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }
@After
    public void tearDown (){
          driver.quit();
}
@Test
    public void test01(){
           driver.get("https://amazon.com");
    String ilkSayfaHandleDegeri=driver.getWindowHandle();
    //CDwindow-3B131084FD43E25D163A738DD7E6EC0C
    //bu kod acılan sayfanın unit kodudur
//selenyum sayfalar arası gçişte bu windowhandle değerini kullnır
    //eğer sayfalar arasında driver'ımızı gezdiriyorsak ve herhangi bir sayfadan
///su an bulundugumuz sayfaya gecmek istersek windows handle değeri ile geçiş yapabilir '


    //// 1- amazon ana sayfaya gidin
    //// 2- nutella icin arama yaptirin
// 3- ilk urunun resmini tiklayarak farkli bir tab olarak acin
// 4- yeni tab'da acilan urunun fiyatini yazdirin

    WebElement aramaKutusu= driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]"));
aramaKutusu.sendKeys("nutella"+ Keys.ENTER);


WebElement ilkResim=driver.findElement(By.xpath("//*[@id=\"search\"]/div[1]/div[1]/div/span[3]/div[2]/div[2]/div/div/div/div/div[2]/span/a/div/img"));
      driver.switchTo().newWindow(WindowType.TAB);

    driver.get("https://amazon.com");
    driver.findElement(By.id("twotabsearchtextbox")).sendKeys("nutella"+Keys.ENTER);


    driver.findElement(By.xpath("//*[@id=\"search\"]/div[1]/div[1]/div/span[3]/div[2]/div[2]/div/div/div/div/div[2]/span/a/div/img")).click();
    System.out.println(driver.findElement(By.id("productTitle")).getText());

    /*
Bu komutu kullandığımızda driver otomatik olarak olusturulan
new tab'a gecer. yeni tab'da görevi gerçekleştirmek için adımları bastan almamız gerekir
 */

driver.switchTo().window(ilkSayfaHandleDegeri);
    System.out.println(driver.getCurrentUrl());
       }
}
