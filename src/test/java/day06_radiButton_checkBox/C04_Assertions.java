package day06_radiButton_checkBox;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C04_Assertions {
    WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }
    @After
            public void tearDown(){

        driver.close();
    }
@Test
    public void test01(){
        /*
        Eger Test methodumuzda hicbir test yoksa, test calistiktan sonra
        hicbir problemle karşılaşılmadığındnı raporlamak için
        "test passed" yazısı cıkar
         */
        driver.get("https://www.amazon.com");
/*
        //url'in https://www.facebook.com oldugunu test edin
    if (driver.getCurrentUrl().equals("https://www.facebook.com ")){
        System.out.println("url testi passed");
    }else System.out.println("url testi failed");

 */
    //url'in https://www.facebook.com oldugunu test edin,
    String expectedUrl="https://www.facebook.com";
    String actualUrl=driver.getCurrentUrl();

    Assert.assertEquals("URL beklenenden farklı",expectedUrl,actualUrl);
    /*
    Assert ile yaptığımız testlerde Assertion failed olursa Java kodların calışmasını
    durdurur ve assert classı bizi hata konusunda bilgilendirir
    org.junit.ComparisonFailure: URL beklenenden farklı
Expected :https://www.facebook.com
Actual   :https://www.amazon.com/
<Click to see difference>
Boylece hatanın ne oldugunu arastırmamıza gerek kalmadan  J Unit
bize raporlamış olacak
     */
}
}
