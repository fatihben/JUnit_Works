package day08_alerts;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C04_iFrame {

  static WebDriver driver;

    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    }
    @After
    public void tearDown(){
        driver.close();
    }
    @Test
    public void test01() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/iframe");
        WebElement baslik=driver.findElement(By.xpath("//h3"));
        String baslikName=baslik.getText();
        Assert.assertTrue(baslik.isEnabled());
        System.out.println(baslikName);
//Textboxı doğru olarak locate etmemize ragmen driver bulamadı
     //   bunun uzerine HTML kodlarını inceleyince
      //          textBox ın aslında bir iframe içerisinde oldugunu farkettik
        //bu druumda ilk önce i frame i locate edip switch to ile geçmeliyiz
       WebElement iframeElement=driver.findElement(By.id("mce_0_ifr"));
       driver.switchTo().frame(iframeElement);

        WebElement textKutusu=driver.findElement(By.xpath("//body[@id='tinymce']"));
        textKutusu.clear();
        textKutusu.sendKeys("Merhaba Dünya");

//Link yazı elementini dogru locate etmemize ragmen yazdıramadı,
        //cunku frame de kaldı ordan çıkartmamız lazım

        driver.switchTo().defaultContent();
        WebElement sonTask=driver.findElement(By.xpath("//*[@id=\"page-footer\"]/div/div/a"));
        String istenenYazi=sonTask.getText();
        Assert.assertTrue(sonTask.isDisplayed());
    }
}
