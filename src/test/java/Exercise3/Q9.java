package Exercise3;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import utilities.TestBase;

public class Q9 extends TestBase {
//    go to url :http://demo.automationtesting.in/Alerts.html
    //    click  "Alert with OK" and click 'click the button to display an alert box:'
    //    accept Alert(I am an alert box!) and print alert on console
    //    click "Alert with OK & Cancel" and click 'click the button to display a confirm box'
    //    cancel Alert  (Press a Button !)
    //    click "Alert with Textbox" and click 'click the button to demonstrate the prompt box'
    //    and then sendKeys 'TechProEducation' (Please enter your name)
    //    finally print on console this message "Hello TechproEducation How are you today"
    //    aseertion these message

    @Test
    public void name() throws InterruptedException {
     driver.get("http://demo.automationtesting.in/Alerts.html");
driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a")).click();
driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();

    String alertYazisi=driver.switchTo().alert().getText();
        System.out.println(alertYazisi);
        driver.switchTo().alert().accept();
driver.findElement(By.xpath("//a[@class='analystic'][1]")).click();
Thread.sleep(5000);
WebElement button= driver.findElement(By.xpath("//button[@class='btn btn-primary']"));
        button.click();
System.out.println(driver.switchTo().alert().getText());
    driver.switchTo().alert().dismiss();
driver.findElement(By.xpath("//a[@href='#Textbox']")).click();
driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
driver.switchTo().alert().sendKeys("TechProEducation");
driver.switchTo().alert().accept();
        System.out.println(driver.findElement(By.xpath("//p[@id='demo1']")).getText());
        Assert.assertTrue(driver.findElement(By.xpath("//p[@id='demo1']")).isDisplayed());
    }
}
