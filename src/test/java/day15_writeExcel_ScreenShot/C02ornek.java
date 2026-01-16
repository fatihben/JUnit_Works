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

public class C02ornek extends TestBase {
     //amazon sayfasına gidip tüm sayfanın fotosunu cekelim,

    @Test
    public void name() throws IOException {

driver.get("https://www.amazon.com");
        LocalDateTime date = LocalDateTime.now();
        System.out.println(date);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        date.format(dtf);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File tumSayfaResim = new File("target/ekranGoruntuleri/sayfa"+date+".jpeg");
        File resimGecisi = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(resimGecisi, tumSayfaResim);


    }
}
