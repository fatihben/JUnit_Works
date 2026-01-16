package day07_assertions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class C05_DropDownOptions {
    WebDriver driver;
    /*
        Amazon anasayfaya gidip
        dropdown menuden books'u secelim
        sonra sectigimiz option'i yazdiralim

        dropdown'daki opsiyonlarin toplam sayisinin
        23 oldugunu test edin
         */
    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    }
    @After
    public void tearDown(){
        driver.quit();
    }
    @Test
    public void test01(){
        driver.get("https://www.amazon.com");
        WebElement  dropdownMEnu=driver.findElement(By.xpath("//*[@id=\"searchDropdownBox\"]"));
    Select select=new Select(dropdownMEnu);
    select.selectByVisibleText("Books");
    //bir dropdown ile çalışıyorken son seçilen optiona ulaşmak isterseniz
    //select.getFirstSelectedOption() metodunu kullanmalıyız. Bu metho webelement donduru, uzerindeki
      //  yazıyı yazdırmak için getText kullanılır
    System.out.println(select.getFirstSelectedOption().getText());

    List<WebElement> opsiyonList= select.getOptions();
    int actualoptionSayisi=opsiyonList.size();
    int expectedOptionsayisi=28;
    Assert.assertEquals(actualoptionSayisi, expectedOptionsayisi);
    }
}
