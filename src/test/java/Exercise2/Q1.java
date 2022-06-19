package Exercise2;
//5 kez TEST, 1 AfterClass, 1 BeforeClass, hertestte 1 After 1 Before olmak üzere.
//toplam 17 kez test çalışır.
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Q1 {
    /*
   ...Exercise1...
   BeforeClass ile driver ı olusturun ve class icinde static yapin
   Maximize edin, 15 sn bekletin
   http://www.google.com adresine gidin
   arama kutusuna "Green Mile" yazip, cikan sonuc sayisini yazdirin
   arama kutusuna  "Premonition" yazip, cikan sonuc sayisini yazdirin
   arama kutusuna  "The Curious Case of Benjamin Button" yazip, cikan sonuc sayisini yazdirin
   AfterClass ile kapatın

*/
   static WebDriver driver;

    @BeforeClass
    public static void setUp(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
}
@AfterClass
public static void tearDown(){
  driver.close();
    }
    @Before
    public void testtenOnce(){
        driver.get("https://www.google.com");
    }
    @After
    public void testtenSonra(){
        WebElement sonucYazisiElementi=driver.findElement(By.id("result-stats"));
        String sonucYazisi=sonucYazisiElementi.getText();
        System.out.println(sonucYazisi);
    }
    @Test
    public void test(){

        driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div/div[2]/input")).sendKeys("Green Mile"+ Keys.ENTER);
WebElement sonucYazisiElementi=driver.findElement(By.id("result-stats"));


       /*
        int bosluk=sonucYazisi.indexOf(" ");

        System.out.println(bosluk);
        int ikinciBosluk=sonucYazisi.indexOf(" ",bosluk+1);
        System.out.println(ikinciBosluk);
        String rakam=sonucYazisi.substring(bosluk+1,ikinciBosluk);
        System.out.println(rakam);
       double sonuc=Double.valueOf(rakam);
        System.out.println(sonuc);
   */
        }
@Test
    public void test02(){
    driver.get("https://www.google.com");
    driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div/div[2]/input")).sendKeys("Premonition"+ Keys.ENTER);
    WebElement sonucYazisiElementi2=driver.findElement(By.id("result-stats"));
    String sonucYazisi2=sonucYazisiElementi2.getText();
    System.out.println(sonucYazisi2);
    int boslukDiger=sonucYazisi2.indexOf(" ");
    System.out.println(boslukDiger);
    int ikinciBoslukDiger=sonucYazisi2.indexOf(" ",boslukDiger+1);
    System.out.println(ikinciBoslukDiger);
    String rakamDiger=sonucYazisi2.substring(boslukDiger+1,ikinciBoslukDiger);
    System.out.println(rakamDiger);
}

   @Test
    public void test03() {
       driver.get("https://www.google.com");
       driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div/div[2]/input")).sendKeys("The Curious Case of Benjamin Button "+ Keys.ENTER);
       WebElement sonucYazisiElementi3=driver.findElement(By.id("result-stats"));
       String sonucYazisi3=sonucYazisiElementi3.getText();
       System.out.println(sonucYazisi3);
       int bosluk3=sonucYazisi3.indexOf(" ");
       System.out.println(bosluk3);
       int ucuncuBosluk=sonucYazisi3.indexOf(" ",bosluk3+1);
       System.out.println(ucuncuBosluk);
       String rakamUcuncu=sonucYazisi3.substring(bosluk3+1,ucuncuBosluk);
       System.out.println(rakamUcuncu);
   }
    }

