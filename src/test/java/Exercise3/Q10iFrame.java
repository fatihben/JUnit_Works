package Exercise3;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.TestBase;

import java.util.List;

public class Q10iFrame extends TestBase {

    @Test
    public void name() throws InterruptedException {



        driver.get("https://www.jqueryscript.net/demo/Easy-iFrame-based-Twitter-Emoji-Picker-Plugin-jQuery-Emoojis/");
          /*
    // https://www.jqueryscript.net/demo/Easy-iFrame-based-Twitter-Emoji-Picker-Plugin-jQuery-Emoojis/ sitesine gidin
    // web sitesini maximize yapin
    // ikinci emojiye tıklayın
    // tüm ikinci emoji öğelerini tıklayın
    // parent iframe e geri donun
    // formu doldurun,(Formu istediğiniz metinlerle doldurun)
    //  apply button a basin
 */
WebElement iframe=driver.findElement(By.xpath("//iframe[@id='emoojis']"));
driver.switchTo().frame(iframe);

WebElement secondEmoji=driver.findElement(By.xpath("//img[@src='https://twemoji.maxcdn.com/v/14.0.2/72x72/1f601.png']"));
secondEmoji.click();

List<WebElement> emojiObjects = driver.findElements(By.xpath("//div[@id='nature']//div//img"));

//emojiObjects.stream().forEach(x-> x.click());
       // for (WebElement each :emojiObjects
        //       ) {
        //    each.click();
       // }
    Thread.sleep(5000);
        driver.switchTo().parentFrame();


    }
}
