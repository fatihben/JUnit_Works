package day12_senkronizasyon;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.TestBase;

import java.time.Duration;

public class ornek extends TestBase {
    // 1. Bir class olusturun : WaitTest
    //2. Iki tane metod olusturun :
    //   Iki metod icin de asagidaki adimlari test edin.
    //3. https://the-internet.herokuapp.com/dynamic_controls adresine gidin.
    //4. Remove butonuna basin.

    @Test
    public void name() {
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        driver.findElement(By.xpath("//*[@id=\"checkbox-example\"]/button")).click();
                driver.findElement(By.xpath("//p[@id='message']"));

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement yazi=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@id='message']")));


        Assert.assertTrue(yazi.isDisplayed());


    }
}
