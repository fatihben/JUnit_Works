package Exercise3;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.TestBase;

import java.time.Duration;

public class Q8 extends TestBase {
    //go to web site : https://www.jqueryscript.net/demo/bootstrap-alert-box/
    //maximize the window
    //click on action dialog button
    //if need use explicitly wait
    //click on the ok button
    //accept the alert message
    @Test
    public void name() {
        driver.get("https://www.jqueryscript.net/demo/bootstrap-alert-box/");

driver.findElement(By.id("action")).click();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("dialog-mycodemyway-action"))));
//yazının gorunur olmasını beklerken yazının locate'ini kullanmak sorun olusturur.
        //cunku henuz gorunmeyen yazının locate edilmesi de mumkun olmayabilir
        //   (HTML kodları yazan developer farklı uygulamalar yazabilir)
        //Bu durumda bekleme işlemi ve locate'i birlikte yapmalıyız


       WebElement mesaj= driver.findElement(By.id("dialog-mycodemyway-action"));
        String actualyazi=mesaj.getText();
        Assert.assertTrue(mesaj.isDisplayed());
    mesaj.click();

    driver.switchTo().alert().accept();
    }
}
