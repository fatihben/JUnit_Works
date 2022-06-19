package day10_Actions;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.TestBase;

public class Action extends TestBase {
    @Test
    public void name() {
        driver.get("https://demoqa.com/droppable");
        Actions actions=new Actions(driver);

       WebElement kutu= driver.findElement(By.id("draggable"));
       WebElement digerKutu=driver.findElement(By.id("droppable"));
       actions.dragAndDrop(kutu, digerKutu).perform();
       String actualYazi=driver.findElement(By.id("droppable")).getText();
       String expected="Dropped!";
       Assert.assertEquals(expected,actualYazi);

    }
}