package day11_faker_file;

import org.apache.commons.lang3.SystemUtils;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.TestBase;

public class C05_FileUpload extends TestBase {
   /*
   1.Tests packagenin altina bir class oluşturun : C05_UploadFile
2.https://the-internet.herokuapp.com/upload adresine gidelim
3.chooseFile butonuna basalim
4.Yuklemek istediginiz dosyayi secelim.
Bunu selenyum ile yapma şansımız yok web tabanlı bi ruygulama cunki
sendKeys metodu imdadımıza yetişir.
Eğer chooseFile butonuna var olan bir dosyanın dosya yonun
yollarsanız seçme işlemi otomatik olarak yapılmış olacaktır.

1.adım choosefile butonun locate edelim

5.Upload butonuna basalim.
6.“File Uploaded!” textinin goruntulendigini test edelim.
    */
@Test
    public void test01() throws InterruptedException {
    driver.get("https://the-internet.herokuapp.com/upload");
WebElement dosyaSecButonu=driver.findElement(By.id("file-upload"));
String farkliKisim= System.getProperty("user.home");
String ortakKisim="/Desktop/Resim 2.jpg";
String yuklenecekDosya=farkliKisim+ortakKisim;

//sendKeys ile dosya yolunu, seçme butonuna yollayalım
    dosyaSecButonu.sendKeys(yuklenecekDosya);
Thread.sleep(5000);
        //Biz masaüstündeki ..dosyasını yukelyelim
    driver.findElement(By.xpath("//*[@id=\"file-submit\"]")).click();
    WebElement yaziElementi=driver.findElement(By.tagName("h3"));
    Assert.assertTrue(yaziElementi.isDisplayed());
    Thread.sleep(5000);

}
}