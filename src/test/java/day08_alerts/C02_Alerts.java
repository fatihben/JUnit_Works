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

public class C02_Alerts {
    /*
    ● Bir class olusturun: Alerts
● https://the-internet.herokuapp.com/javascript_alerts adresine gidin.
● Bir metod olusturun: acceptAlert
        ○ 1. butona tıklayın, uyarıdaki OK butonuna tıklayın ve result mesajının
              “You successfully clicked an alert” oldugunu test edin.
● Bir metod olusturun: dismissAlert
        ○ 2. butona tıklayın, uyarıdaki Cancel butonuna tıklayın ve result mesajının
              “successfuly” icermedigini test edin.
● Bir metod olusturun: sendKeysAlert
        ○ 3. butona tıklayın, uyarıdaki metin kutusuna isminizi yazin, OK butonuna
         tıklayın ve result mesajında isminizin görüntülendiğini doğrulayın.
     */
static WebDriver driver;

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

    @Test
    public void test02(){

    driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
    driver.switchTo().alert().dismiss();
    WebElement mesaj=driver.findElement(By.xpath("//*[@id=\"result\"]"));
    String actualMesaj=mesaj.getText();
    String notExpectedMesaj="succesfuly";

    Assert.assertFalse(actualMesaj.contains(notExpectedMesaj));

}
    @Test
    public void test03(){
     driver.get("https://the-internet.herokuapp.com/javascript_alerts");
driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();
driver.switchTo().alert().sendKeys("Fatih Sahin");
driver.switchTo().alert().accept();
WebElement isimYazisi=driver.findElement(By.xpath("//*[@id=\"result\"]"));
String actualIsim=isimYazisi.getText();
String expectedIsimYazisi= "Fatih Sahin";
Assert.assertTrue(actualIsim.contains(expectedIsimYazisi));
 }

@After

    public void tearDown(){

    driver.quit();
}

}
