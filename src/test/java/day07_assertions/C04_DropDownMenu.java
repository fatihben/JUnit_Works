package day07_assertions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class C04_DropDownMenu {
    //amazona gidipdropdowndan books secenegini
    //secip Java aratalım ve arama sonuçlarınınJA va
    //içerdiğini test edin
   WebDriver driver;

    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    }
    @After
    public void rearDown(){
      driver.quit();
    }
    @Test
    public void test02() throws InterruptedException {
        driver.get("https://www.amazon.com");
        //dropdownu locate edelim
        WebElement dropdownMEnu=driver.findElement(By.xpath("//*[@id=\"searchDropdownBox\"]"));
        Select select=new Select(dropdownMEnu);
        //3-dropdown da var olan optionlardan istediğimiz bir taneyi seçelim
        //select.selectByIndex(5);
        select.selectByVisibleText("Books");
        //select.selectByValue("search-alias=stripbooks-intl-ship");
    WebElement aramaKutusu=driver.findElement(By.id("twotabsearchtextbox"));
    aramaKutusu.sendKeys("Java"+ Keys.ENTER);
    Thread.sleep(5000);

    WebElement sonuçYazisiElementi=driver.findElement(By.xpath("//*[@id=\"search\"]/span/div/h1/div/div[1]/div/div/span[1]"));
  String sonucYazisi=sonuçYazisiElementi.getText();
  String arananKelime="Java";
        Assert.assertTrue(sonucYazisi.contains(arananKelime));
    }
}
