package day11_faker_file;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import utilities.TestBase;

import java.nio.file.Files;
import java.nio.file.Paths;

public class C04ornek extends TestBase {
    @Test
    public void name() throws InterruptedException {

        driver.get("https://the-internet.herokuapp.com/download");
    driver.findElement(By.xpath("//a[@href='download/LambdaTest.txt']")).click();
   Thread.sleep(5000);
   String farkliKisim=System.getProperty("user.dir");
   String ortakKisim="/Downloads/LambdaText.txt";
   String arananDosyaYolu=farkliKisim+ortakKisim;
        System.out.println(System.getProperty("user.dir"));
   System.out.println(arananDosyaYolu);
   Assert.assertTrue(Files.exists(Paths.get(arananDosyaYolu)));
    }
}
