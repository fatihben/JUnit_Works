package day15_writeExcel_ScreenShot;

import org.apache.commons.io.FileUtils;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import utilities.TestBase;

import java.io.File;
import java.io.IOException;

public class C03_IstenenWebElementSS extends TestBase {
    @Test
    public void WebElementSS() throws IOException {
        //AMAZONA GİDİP NUTELLA ARATALIM VE
        //SONUC SAYISININ OLLDUGU WEB ELEMENTIN FOTOSUNU CEKEIM
   driver.get("http://www.amazon.com");
   WebElement aramaKutusu= driver.findElement(By.id("twotabsearchtextbox"));
   aramaKutusu.sendKeys("Nutella"+ Keys.ENTER);
   WebElement sonuYaziEllementi=driver.findElement(By.xpath("//div[@class='a-section a-spacing-small a-spacing-top-small']"));
   File sonucyazisiEemntSS=new File("target/ekrangoruntueri/sonucSS.jpeg");
   File temp=sonuYaziEllementi.getScreenshotAs(OutputType.FILE);
   FileUtils.copyFile(temp,sonucyazisiEemntSS);

    }
}
