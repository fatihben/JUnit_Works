package day13_cookieswebTables;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.TestBase;

import java.util.List;

public class webtables extends TestBase {

    //● login( ) metodun oluşturun ve oturum açın.
    //● https://www.hotelmycamp.com admin/HotelRoomAdmin adresine gidin
    //          ○ Username : manager
    //          ○ Password : Manager1!
    //● table( ) metodu oluşturun
    //          ○ Tüm table body’sinin boyutunu(sutun sayisi) bulun. /tbody

    @Test
    public void name() {
        driver.get("https://www.hotelmycamp.com/admin/HotelRoomAdmin");
        driver.findElement(By.xpath("//input[@name='UserName']")).sendKeys("manager");
        driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("Manager1!");
driver.findElement(By.xpath("//button[@type='submit']")).click();
List<WebElement> sutunBasliklariListesi= driver.findElements(By.xpath("//thead//tr[1]//th"));
        System.out.println("sutun sayısı = "+sutunBasliklariListesi.size());
        WebElement tumBody=driver.findElement(By.xpath("//tbody"));
        System.out.println(tumBody.getText());
        List<WebElement> satirlarListesi= driver.findElements(By.xpath("//tbody//tr"));
        System.out.println(satirlarListesi.size());
        for (WebElement each:satirlarListesi
             ) {
            System.out.println(each.getText());
        }

        List<WebElement> cellListesi= driver.findElements(By.xpath("//tbody/td"));
        System.out.println(cellListesi.size());
        for (WebElement each:cellListesi
        ) {
            System.out.println(each.getText());
        }

        List<WebElement> basliklarListesi= driver.findElements(By.xpath("//tbody//td[3]"));
        int emailSutunNo = 0;
        for (int i = 0; i < basliklarListesi.size(); i++) {
            if(basliklarListesi.get(i).getText().equals("Email")){
emailSutunNo=i;
            }
            List<WebElement> emailSutunListesi= driver.findElements(By.xpath("//tbody//td["+(emailSutunNo+1)+"]"));
            for (WebElement each:emailSutunListesi
                 ) {
                System.out.println(each.getText());

            }

        }System.out.println(cellListesi.size());
        for (WebElement each:cellListesi
        ) {
            System.out.println(each.getText());
        }

    }
}
