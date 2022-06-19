package day10_Actions;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.TestBase;

public class ornek3 extends TestBase {
    @Test
    public void name() {
        driver.get("https://www.facebook.com");
       Actions actions=new Actions(driver);

        driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();
WebElement adKutusu=driver.findElement(By.xpath("//*[@id=\"u_2_b_eO\"]"));
actions.click(adKutusu).keyDown(Keys.SHIFT).sendKeys("f").keyUp(Keys.SHIFT)
        .sendKeys("a").sendKeys("t").sendKeys("i").sendKeys("h").perform();

WebElement soyadKutusu=driver.findElement(By.xpath("(//input[@type='text'])[3]"));
        actions.click(adKutusu).keyDown(Keys.SHIFT).sendKeys("fs").keyUp(Keys.SHIFT)
                .sendKeys("a").sendKeys("h").sendKeys("i").sendKeys("n").perform();
    }
}
