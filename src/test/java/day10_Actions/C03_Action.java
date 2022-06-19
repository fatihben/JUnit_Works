package day10_Actions;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.TestBase;

import java.util.Set;

public class C03_Action extends TestBase {
    @Test
    public void test01() {
        //  1- Yeni bir class olusturalim: MouseActions1
        //   2- https://the-internet.herokuapp.com/context_menu sitesine gidelim
        //   3- Cizili alan uzerinde sag click yapalim
        //   4- Alert’te cikan yazinin “You selected a context menu” oldugunu
        //  test edelim.
        //   5- Tamam diyerek alert’i kapatalim
        //   6- Elemental Selenium linkine tiklayalim
        //  7- Acilan sayfada h1 taginda “Elemental Selenium” yazdigini test edelim
        driver.get("https://the-internet.herokuapp.com/context_menu");
        Actions actions = new Actions(driver);
        WebElement cizgiliAlanElementi = driver.findElement(By.xpath("//*[@id=\"hot-spot\"]"));
        actions.contextClick(cizgiliAlanElementi).perform();
        String expectedYazi = "You selected a context menu";
        String actualYazi = driver.switchTo().alert().getText();
        Assert.assertEquals(expectedYazi, actualYazi);
        driver.switchTo().alert().accept();

        String ilkSayfaDegeri = driver.getWindowHandle();

        driver.findElement(By.xpath("//*[text()='Elemental Selenium']")).click();
        Set<String> handleSeti = driver.getWindowHandles();
        String ikinciSayfaWHDegeri = "";
        for (String each : handleSeti
        ) {
            if (!each.equals(ilkSayfaDegeri)) {
              ikinciSayfaWHDegeri=each;
            }
        }
        driver.switchTo().window(ikinciSayfaWHDegeri);
        WebElement yaziElementi = driver.findElement(By.tagName("h1"));
        String expectedikinicYazi = "Elemental Seleniun";
        String actualikinciYazi = yaziElementi.getText();
        Assert.assertEquals(expectedikinicYazi, actualikinciYazi);
    }

}