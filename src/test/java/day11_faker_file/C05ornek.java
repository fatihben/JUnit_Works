package day11_faker_file;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.TestBase;

public class C05ornek extends TestBase {
    @Test
    public void name() {
        driver.get("https://the-internet.herokuapp.com/upload");
WebElement dosya=driver.findElement(By.id("file-upload"));
String ayniKisim=System.getProperty("user.home");
String farkliKisim="/Desktop/Resim 2.jpg";
String dosyaYolu=ayniKisim+farkliKisim;
        dosya.sendKeys(dosyaYolu);

driver.findElement(By.id("file-submit")).click();
WebElement yaziElementi=driver.findElement(By.tagName("//h3"));
Assert.assertTrue(yaziElementi.isDisplayed());


    }
}
