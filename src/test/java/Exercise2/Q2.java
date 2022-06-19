package Exercise2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import java.time.Duration;

public class Q2 {
/*
  /*
   ...Exercise2...
   http://www.bestbuy.com 'a gidin,
   Sayfa basliginin "Best" icerdigini(contains) dogrulayin
   Ayrica Relative Locator kullanarak;
       logoTest => BestBuy logosunun gorunutulenip goruntulenmedigini dogrulayin
       mexicoLinkTest => Linkin gorunutulenip goruntulenmedigini dogrulayin
 */
    static WebDriver driver;
@Before
    public void testtenOnce() {
    WebDriverManager.chromedriver().setup();
    driver=new ChromeDriver();

    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    driver.get("http://www.bestbuy.com");

}
@After
    public void testtenSonra(){
    driver.quit();

}
@Test
    public void test01 (){
    String title=driver.getTitle();
    Assert.assertTrue(title.contains("Best"));




}
    @Test
    public void test02 (){
        WebElement hello=driver.findElement(By.xpath("//div[@class=\"heading\"][1]"));
WebElement logo=driver.findElement(RelativeLocator.with(By.tagName("img")).above(hello));
        Assert.assertTrue(logo.isDisplayed());
    }

    @Test
    public void mexicoLinkTest (){
    WebElement linkUsa=driver.findElement(By.xpath("(//img[@alt='United States'])[1]"));
    WebElement mexicoLink=driver.findElement(RelativeLocator.with(By.tagName("img")).toRightOf(linkUsa));
Assert.assertTrue(mexicoLink.isDisplayed());
}
}
