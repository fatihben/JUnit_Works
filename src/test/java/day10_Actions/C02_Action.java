package day10_Actions;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.TestBase;

public class C02_Action extends TestBase {

    @Test
    public void test01() {
        driver.get("http://www.amazon.com");
        Actions actions=new Actions(driver);
        WebElement accountLinki=driver.findElement(By.xpath("//*[text()='Account & Lists']"));
        actions.moveToElement(accountLinki).perform();
driver.findElement(By.xpath("//*[text()='Create a List']")).click();
    }
}
