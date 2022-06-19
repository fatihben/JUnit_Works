package day10_Actions;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.TestBase;

public class ornek2 extends TestBase {
    @Test
    public void name() {
        driver.get("https://www.amazon.com/ ");
        Actions actions=new Actions(driver);
        WebElement kutu=driver.findElement(By.id("nav-link-accountList-nav-line-1"));
        actions.moveToElement(kutu).perform();
        driver.findElement(By.xpath("//*[text()='Create a List']")).click();


    }
}
