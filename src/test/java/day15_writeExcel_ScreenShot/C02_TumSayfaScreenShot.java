package day15_writeExcel_ScreenShot;

import org.apache.commons.io.FileUtils;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utilities.TestBase;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class C02_TumSayfaScreenShot extends TestBase {

    @Test
    public void tumSayfa() throws IOException {
       //Amazon sayfasına gidip tum sayfanın fotosunu cekelim
driver.get("https://www.amazon.com");
        TakesScreenshot ts= (TakesScreenshot) driver;
        LocalDateTime date=LocalDateTime.now();
        System.out.println(date);
        DateTimeFormatter dtf=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        date.format(dtf);
        File tumSayfaResim=new File("target/ekranGoruntuleri/tumSayfa"+date+".jpeg");
    File geciciDosya=ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(geciciDosya,tumSayfaResim);
    }
}
