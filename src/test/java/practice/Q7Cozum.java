package practice;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import utilities.TestBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q7Cozum extends TestBase {
    // go to url : https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/
    //-->Task1 Find Dropdown on Multi Selection
    //-->Task2 Find  all Dropdown Elements on page
    //-->Task3 printout DropDown Elements' number
    //-->Task4 choose dropdown elements and printout dropdown elements' name  until choise 6

    @Test
    public void name() throws InterruptedException {
        driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");

WebElement ddm=driver.findElement(By.xpath("//input[@id='justAnInputBox']"));
Select options=new Select(ddm);
List<WebElement> list=options.getOptions();
int elementSayisi=list.size();
        System.out.println(elementSayisi);
        for (WebElement each:list
             ) {
            System.out.println(each.getText());
        }

Thread.sleep(5000);
        driver.switchTo().parentFrame();
        List<WebElement> textList=driver.findElements(By.xpath("//input[@class=!mdl-text"));
 List<String> text= new ArrayList<>(Arrays.asList("iframe", "sorusu","ancak","bu","kadar", "eglenceli", "olabilir","oyle","değil mi","",""));
        for (int i = 0; i < textList.size(); i++) {
         textList.get(i).sendKeys(text.get(i));
        }
        Thread.sleep(5000);
driver.findElement(By.xpath("//button[@id='sent']")).click();
    }
}
