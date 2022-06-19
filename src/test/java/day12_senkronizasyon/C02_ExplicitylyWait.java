package day12_senkronizasyon;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.TestBase;

import java.time.Duration;

public class C02_ExplicitylyWait extends TestBase {
    @Test
    public void enableTest() {
        // 1. Bir class olusturun : EnableTest
        //2. Bir metod olusturun : isEnabled()
        //3. https://the-internet.herokuapp.com/dynamic_controls adresine gidin.
        //4. Textbox’in etkin olmadigini(enabled) dogrulayın
driver.get("https://the-internet.herokuapp.com/dynamic_controls");
WebElement enableKutusu=driver.findElement(By.xpath("//input[@type='text']"));
        Assert.assertFalse(enableKutusu.isEnabled());
        //5. Enable butonuna tıklayın ve textbox etkinoluncaya kadar bekleyin
        driver.findElement(By.xpath("//*[@id=\"input-example\"]/button")).click();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(enableKutusu));

//6. “It’s enabled!” mesajinin goruntulendigini dogrulayın.
WebElement itsenabledYazisi=driver.findElement(By.xpath("//*[@id=\"message\"]"));
Assert.assertTrue(itsenabledYazisi.isDisplayed());
        //7. Textbox’in etkin oldugunu(enabled) dogrulayın.
Assert.assertTrue(enableKutusu.isEnabled());
    }
}
