package day13_cookieswebTables;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.Cookie;
import utilities.TestBase;

import java.util.Set;

public class C01_Cookies extends TestBase {
    @Test
    public void cookiesTesti(){
        /*
        1- Amazon anasayfaya gidin
        2- tum cookie’leri listeleyin
        3- Sayfadaki cookies sayisinin 5’den buyuk oldugunu test edin
        4- ismi i18n-prefs olan cookie degerinin USD oldugunu test edin
        5- ismi “en sevdigim cookie” ve degeri “cikolatali” olan bir cookie olusturun ve sayfaya ekleyin
        6- eklediginiz cookie’nin sayfaya eklendigini test edin
        7- ismi skin olan cookie’yi silin ve silindigini test edin
        8- tum cookie’leri silin ve silindigini test edin
        Collapse

         */
driver.get("https://www.amazon.com");
Set<Cookie> cookiesList=driver.manage().getCookies();

        System.out.println(cookiesList);
       int sayac=1;
        for (Cookie each:cookiesList
             ) {
            System.out.println(sayac+".ci cookie "+each);
            System.out.println("name: "+each.getName());
            System.out.println("value: "+each.getValue());
            sayac++;
        }
int cookieSayisi=cookiesList.size();
        Assert.assertTrue(cookieSayisi>5);

        for (Cookie each:cookiesList
             ) {
            if(each.getName().equals("i18n-prefs")){
               Assert.assertEquals("USD",each.getValue());

            }
        }

Cookie cookie = new Cookie("en sevdigim cookies", "cikolalatali");
driver.manage().addCookie(cookie);
int sayac2=1;
Set<Cookie> cookiesSet=driver.manage().getCookies();

        for (Cookie each:cookiesList
        ) {
            System.out.println(sayac2+".ci cookie "+each);
            System.out.println("name: "+each.getName());
            System.out.println("value: "+each.getValue());
            sayac2++;
        }
Assert.assertTrue(cookiesSet.contains(cookie));
        Assert.assertFalse(cookiesSet.contains("skin"));


driver.manage().deleteCookieNamed("skin");

driver.manage().deleteAllCookies();
cookiesSet=driver.manage().getCookies();
Assert.assertTrue(cookiesSet.isEmpty());

    }

}
