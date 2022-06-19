package Exercise2;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import utilities.TestBase;

public class Q4 extends TestBase {
   /* https://www.teknosa.com/ adresine gidiniz
    arama cubuguna oppo yazip enter deyiniz
    sonuc sayisini yazdiriniz
    cikan ilk urune tiklayiniz
    sepete ekleyiniz
    sepetime git e tiklayiniz
    consol da "Sipariş Özeti" webelementinin text ini yazidiriniz
    Alisverisi tamamlayiniz
    son alarak da "Teknosa'ya hoş geldiniz"  webelementinin text ini yazidiriniz
    driver i kapatiniz
*/
    //Not : https://www.guru99.com/chrome-options-desiredcapabilities.html
    /*
    note :
    JavaScriptExecutor nedir?
    JavaScriptExecutor, JavaScript'i Selenium Web sürücüsü aracılığıyla çalıştırmaya yardımcı olan bir Arayüzdür.
    JavaScriptExecutor, javascript'i seçilen pencerede veya geçerli sayfada çalıştırmak için "executescript" ve "executeAsyncScript"
    olmak üzere iki yöntem sunar.
    JavaScriptExecutor'a neden ihtiyacımız var?
    Selenium Webdriver'da, bir web sayfasındaki işlemleri tanımlamak ve gerçekleştirmek için
    XPath, CSS vb. gibi konum belirleyiciler kullanılır.
    Bu konum belirleyicilerin çalışmaması durumunda JavaScriptExecutor'ı kullanabilirsiniz.
    Bir web öğesinde istenen bir işlemi gerçekleştirmek için JavaScriptExecutor'ı kullanabilirsiniz.
    Selenium, javaScriptExecutor'ı destekler. Ekstra bir eklenti veya eklentiye gerek yoktur.
    JavaScriptExecutor kullanmak için komut dosyasında (org.openqa.selenium.JavascriptExecutor) içe aktarmanız yeterlidir.
            executeScript aracılığıyla sayfayı 1000 piksel kaydırın.
            Javascript yöntemi ScrollBy(), web sayfasını belirli piksel sayısına kaydırır.
            ScrollBy() yöntemlerinin sözdizimi şöyledir:
            executeScript("window.scrollBy(x-piksel,y-piksel)");  ya da js.executeScript("scroll(x,y);");
            x-piksel x eksenindeki sayıdır, sayı pozitifse sola, sayı negatifse sağa hareket eder.
            y-piksel y eksenindeki sayıdır, sayı pozitifse ise aşağı doğru,sayı negatif ise yukarı doğru hareket eder.
            Örnek:
            js.executeScript("window.scrollBy(0,1000)"); // Dikey olarak 1000 piksel aşağı kaydır

     */
    @Test
    public void test (){
        driver.get("https://www.teknosa.com/");
ChromeOptions op=new ChromeOptions();
op.addArguments("disable-popup-blocking");

        driver.findElement(By.xpath("(//input[@type=\"text\"])[1]")).sendKeys("oppo"+ Keys.ENTER);

WebElement sonucYazisi=driver.findElement(By.xpath("//*[@id=\"site-main\"]/div/div[1]/div[1]/div/div[1]/div[1]/div[1]"));
    String sonucYazisistr=sonucYazisi.getText();
        System.out.println(sonucYazisistr);
        driver.findElement(By.xpath("(//a[@class=\"prd-link\"])[1]")).click();
        driver.findElement(By.xpath("//button[@id=\"addToCartButton\"]")).click();

       driver.findElement(By.xpath("//*[@id=\"modal\"]/div/div[3]/a[2]/span")).click();
        System.out.println(driver.findElement(By.xpath("//div[@class=\"cart-sum-title\"]")).getText());
      driver.findElement(By.xpath("//*[@id=\"site-main\"]/div/div[1]/div[1]/div[1]/div[2]/div/div[1]/div[2]/div/div[2]/a/span")).click();
        System.out.println(driver.findElement(By.xpath("//div[@class=\"lrl-title\"]")).getText());
    }

}
