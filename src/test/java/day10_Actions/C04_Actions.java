package day10_Actions;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.TestBase;

public class C04_Actions extends TestBase {
    @Test

    public void test01(){
        //Yeni bir class olusturalim: MouseActions2
        //1- https://demoqa.com/droppable adresine gidelim
   driver.get("https://demoqa.com/droppable");
//2- “Drag me” butonunu tutup “Drop here” kutusunun ustune birakalim
    WebElement drag= driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
WebElement drop=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
    Actions actions= new Actions(driver);
actions.dragAndDrop(drag,drop).perform();

WebElement sonuc=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p"));
String sonucYazisi= sonuc.getText();
String istenenYAzi="Dropped";
        Assert.assertTrue(sonucYazisi.contains(istenenYAzi));


    }


}
