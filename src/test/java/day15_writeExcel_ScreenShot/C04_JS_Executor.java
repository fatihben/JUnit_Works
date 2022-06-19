package day15_writeExcel_ScreenShot;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import utilities.TestBase;

public class C04_JS_Executor extends TestBase {
    @Test
    public void JSExecutor() {

        //amazna gideim
        driver.get("https://www.amazon.com");
        //asagidaki sign in butonu gorununceye kadar
        JavascriptExecutor jse= (JavascriptExecutor) driver;

      WebElement signINButnu=driver.findElement(By.xpath("//span[@class='action-inner']"));
      jse.executeScript("arguments[0].scrollIntoView(true)",signINButnu);
        //js scroll yapaım
        //sign in butonuna js ile cick yapaım

    }
}
