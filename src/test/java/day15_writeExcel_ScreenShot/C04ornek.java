package day15_writeExcel_ScreenShot;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import utilities.TestBase;

public class C04ornek extends TestBase {
    @Test
    public void name() throws InterruptedException {
        driver.get("https://www.amazon.com");
WebElement alttakiSignini=driver.findElement(By.xpath("//span[@class='action-inner']"));
JavascriptExecutor jse= (JavascriptExecutor) driver;
jse.executeScript("arguments[0].scrollIntoView(true); ", alttakiSignini);
Thread.sleep(5000);
jse.executeScript("arguments[0].click();",alttakiSignini);
    }
}