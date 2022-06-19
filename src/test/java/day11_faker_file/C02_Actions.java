package day11_faker_file;

import org.junit.Test;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import utilities.TestBase;

public class C02_Actions extends TestBase {
    @Test
    public void test01(){
driver.get("https://html.com/tags/iframe/");
Actions actions=new Actions(driver);
actions.sendKeys(Keys.PAGE_DOWN)
        .sendKeys(Keys.PAGE_DOWN)
        .perform();

    }

}
