package day09_handleWindows_TestBase;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.w3c.dom.Text;

import java.time.Duration;
import java.util.Set;

public class C03_windowHandles {

    WebDriver driver;

    @Before
    public void setUp() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @After
    public void tearDown() {

        driver.close();
    }

    @Test
    public void test01() {
         /*

    ● Tests package’inda yeni bir class olusturun: WindowHandle2
● https://the-internet.herokuapp.com/windows adresine gidin.
            ● Sayfadaki textin “Opening a new window” olduğunu doğrulayın.
            ● Sayfa başlığının(title) “The Internet” olduğunu doğrulayın.
            ● Click Here butonuna basın.
            ● Acilan yeni pencerenin sayfa başlığının (title) “New Window” oldugunu dogrulayin.
            ● Sayfadaki textin “New Window” olduğunu doğrulayın.
            ● Bir önceki pencereye geri döndükten sonra sayfa başlığının “The Internet” olduğunu doğrulayın.
            */
        driver.get("https://the-internet.herokuapp.com/windows");
        WebElement sayfadakiYazi = driver.findElement(By.xpath("//*[@id=\"content\"]/div/h3"));
        String expectedYazi = "Opening a new window";
        String actualYazi = sayfadakiYazi.getText();
        Assert.assertEquals(expectedYazi, actualYazi);

        String expectedTitle = "The Internet";
        String actualTitle = driver.getTitle();
        Assert.assertEquals(expectedTitle, actualTitle);
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/a")).click();
/*
switchTo().newWindow( demeden link tıkayarak yeni tab veya window
olustugunda biz driver'a yeni sayfaya gec demedikce driver eski sayfada
kaır ve yeni sayfa ile ilgili hicbir işem yapamaz. Yeni sayfada driveri
calıstırmak istersek nce driveri yeni sayfaya yollamalıyız

Eger kontrsuz acilan bir tab veya windws varsa o zaman sayfaların wındow
handle degerlerini elde etmem gerekir

oncelikle 2.sayfa acılmadan once ılk sayfanın wındow handle degerini
bir stringe atayalım

 */

        driver.findElements(By.linkText("Click Here"));
/*
yeni sayfaya gecebilmek icin oncelikle ikincisayfawindowhandle degerini
bulmamız gerek bunun icin driver.getWindowHandles(); metdunu kullanarak acık olan
tum sayfaların window handle degerlerini alıp bir sete assingn ederiz

ilk sayfanın window handle degerini zaten biliyoruz.
Set içindeki tüm handle degerlerini kontrol ederiz.
rahatlıkla sayfalar arası geçş yaparız

 */
        String expectedIkinciTitle = "New Window";
        String actualIkinciTitle = driver.getTitle();
        Assert.assertEquals(expectedIkinciTitle, actualIkinciTitle);

        String ilkSayfaWindowHandleDegeri = driver.getWindowHandle();
        Set<String> windwHandeSeti = driver.getWindowHandles();
        String ikinciSayfahandledeger="";
        for (String each : windwHandeSeti
        ) {
            if (!each.equals(ilkSayfaWindowHandleDegeri)) {
                ikinciSayfahandledeger = each;
            }
        }

    /*
    artık ikinci sayfanin window handle degerini biliyoruz
    rahatlıkla sayfa aralarında gecis yapabilriz

     */

        driver.switchTo().window(ikinciSayfahandledeger);

        WebElement sonSayfa= driver.findElement(By.xpath("//h3"));
    String sonSayfaYazi=sonSayfa.getText();
    String expecteYazi="New Window";
    Assert.assertEquals(expecteYazi, sonSayfaYazi);
driver.switchTo().window(ilkSayfaWindowHandleDegeri);
expectedTitle="The Internet";
actualTitle=driver.getTitle();
Assert.assertEquals(expectedTitle, actualTitle);

    }


}