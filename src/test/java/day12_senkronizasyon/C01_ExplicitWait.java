package day12_senkronizasyon;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.TestBase;

import java.time.Duration;

public class C01_ExplicitWait extends TestBase {
    @Test
    public void test01(){

        // 1. Bir class olusturun : WaitTest
        //2. Iki tane metod olusturun :
        //   Iki metod icin de asagidaki adimlari test edin.
        //3. https://the-internet.herokuapp.com/dynamic_controls adresine gidin.
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        //4. Remove butonuna basin.
     driver.findElement(By.xpath("//*[@id=\"checkbox-example\"]/button")).click();
     WebElement itsgoneYazi=driver.findElement(By.id("message"));
        Assert.assertTrue(itsgoneYazi.isDisplayed());

        WebElement itbackElementi=driver.findElement(By.xpath("//*[@id=\"message\"]"));
    Assert.assertTrue(itbackElementi.isDisplayed());
    }
@Test
    public void explicitylyWaitTesti(){
    // 1. Bir class olusturun : WaitTest
    //2. Iki tane metod olusturun :
    //   Iki metod icin de asagidaki adimlari test edin.
    //3. https://the-internet.herokuapp.com/dynamic_controls adresine gidin.
    driver.get("https://the-internet.herokuapp.com/dynamic_controls");
    driver.findElement(By.xpath("//*[@id=\"checkbox-example\"]/button")).click();

    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
//yazının gorunur olmasını beklerken yazının locate'ini kullanmak sorun olusturur.
    //cunku henuz gorunmeyen yazının locate edilmesi de mumkun olmayabilir
 //   (HTML kodları yazan developer farklı uygulamalar yazabilir)
    //Bu durumda bekleme işlemi ve locate'i birlikte yapmalıyız
    WebElement itsgoneYazi=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));

    //WebElement itsgoneYazi=driver.findElement(By.id("message"));
   //wait.until(ExpectedConditions.visibilityOf(itsgoneYazi));

    Assert.assertTrue(itsgoneYazi.isDisplayed());
//add butonuna basın
    driver.findElement(By.xpath("//*[@id=\"checkbox-example\"]/button")).click();

    WebElement itbackElementi=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"message\"]")));
    Assert.assertTrue(itbackElementi.isDisplayed());

}
}
