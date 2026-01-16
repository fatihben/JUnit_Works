package day13_cookieswebTables;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.Cookie;
import utilities.TestBase;

import java.util.List;
import java.util.Set;

public class cookies<Cookies> extends TestBase {

    @Test
    public void name() {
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
      Set<Cookie> cookie=driver.manage().getCookies();
     int sayac=1;
      for (Cookie each:cookie
             ) {
            System.out.println(sayac + ".cookie"+ each);
          System.out.println("name"+each.getName());
          System.out.println("value"+each.getValue());
            sayac++;
        }
int cookieSayisi= cookie.size();
        Assert.assertTrue(cookieSayisi>5);

        String cookiename=driver.manage().getCookieNamed("i18n-prefs").getName();
        System.out.println(cookiename);
        for (Cookie each:cookie
        ) {
            if (each.getName().equals("i18n-prefs")){
                Assert.assertEquals("USD",each.getValue());

            }
        }
        Cookie yeniCookie = new Cookie("en sevdigim cookies", "cikolalatali");

        driver.manage().addCookie(yeniCookie);
        Set<Cookie> cookie2=driver.manage().getCookies();
        int sayac2=1;
        for (Cookie each:cookie2
        ) {
            System.out.println(sayac2 + ".cookie"+ each);
            System.out.println("name"+each.getName());
            System.out.println("value"+each.getValue());
            sayac2++;
            if (each.getName().equals(yeniCookie)){
                Assert.assertEquals("cikolalatali",each.getValue());

            }
        }
driver.manage().deleteCookieNamed("skin");
        Set<Cookie> cookie3=driver.manage().getCookies();
        int sayac3=1;
        for (Cookie each:cookie3
        ) {
            if (!each.getName().equals("skin")){
           //     Assert.assertFalse(each.getName().equals("skin"));
            }Assert.assertFalse(cookie3.contains("skin"));
        }


    }
}
