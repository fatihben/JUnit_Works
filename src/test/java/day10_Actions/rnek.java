package day10_Actions;

import net.bytebuddy.dynamic.TypeResolutionStrategy;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.TestBase;

import java.util.List;
import java.util.Set;

public class rnek extends TestBase {

    @Test
    public void name() {
        driver.get("https://the-internet.herokuapp.com/context_menu");
        String ilkSayfaWindowHandleDegeri=driver.getWindowHandle();
Actions actions =new Actions(driver);
WebElement element= driver.findElement(By.id("hot-spot"));
actions.contextClick(element).perform();
String actualYazi=driver.switchTo().alert().getText();
String expectedYazi="You selected a context menu";
Assert.assertEquals(expectedYazi,actualYazi);

driver.switchTo().alert().accept();

driver.findElement(By.xpath("//a[@target='_blank']")).click();

Set<String> windowHD=driver.getWindowHandles();
        System.out.println(windowHD);
String ikinciSayfahandledeger="";

        for (String each:windowHD
             ) {
            if(!each.equals(ilkSayfaWindowHandleDegeri)){
                ikinciSayfahandledeger=each;
            }
        }
        System.out.println(ilkSayfaWindowHandleDegeri);
        System.out.println(ikinciSayfahandledeger);
driver.switchTo().window(ikinciSayfahandledeger);
WebElement yaziElementi = driver.findElement(By.tagName("h1"));
String actualtext=yaziElementi.getText();
String expected="Elemental Selenium";
Assert.assertEquals(actualtext, expected);
    }
}
