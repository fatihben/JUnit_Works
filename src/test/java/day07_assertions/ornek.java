package day07_assertions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class ornek {
    WebDriver driver;
    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    }
    @Test
    public void name() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
       WebElement ddm= driver.findElement(By.id("dropdown"));
       Select select=new Select(ddm);
       select.selectByValue("2");
        System.out.println(select.getFirstSelectedOption().getText());
       select.selectByIndex(1);
        System.out.println(select.getFirstSelectedOption().getText());
       select.selectByVisibleText("Option 1");
        System.out.println(select.getFirstSelectedOption().getText());
       List<WebElement> ddmListe=select.getOptions();

        for (WebElement each:ddmListe
             ) {
            System.out.println(each.getText());
        }
    }
}
