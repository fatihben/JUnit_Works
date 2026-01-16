package day15_writeExcel_ScreenShot;

import org.apache.commons.io.FileUtils;
import org.junit.Test;
import org.openqa.selenium.*;
import utilities.TestBase;

import java.io.File;
import java.io.IOException;

public class C03ornek extends TestBase {
    @Test
    public void name() throws IOException, InterruptedException {
        //AMAZONA GİDİP NUTELLA ARATALIM VE
        //SONUC SAYISININ OLLDUGU WEB ELEMENTIN FOTOSUNU CEKEIM
        driver.get("http://www.amazon.com");
        WebElement aramaKutusu= driver.findElement(By.id("twotabsearchtextbox"));
        aramaKutusu.sendKeys("Nutella"+ Keys.ENTER);
        WebElement sonuYaziEllementi=driver.findElement(By.xpath("//div[@class='a-section a-spacing-small a-spacing-top-small']"));
        File sonucyaziElement=new File("target/ekranGoruntuleri/sonucyazısı.jpeg");
File temp=sonuYaziEllementi.getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(temp,sonucyaziElement);

        //TakesScreenshot ts = (TakesScreenshot) driver;
     //   File tumSayfaResim = new File("target/ekranGoruntuleri/sayfa"+date+".jpeg");
      //  File resimGecisi = ts.getScreenshotAs(OutputType.FILE);
      //  FileUtils.copyFile(resimGecisi, tumSayfaResim);
    }
}
