package day11_faker_file;

import org.junit.Assert;
import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Paths;

public class C03_FileExist {
    @Test
    public void test01(){
        System.out.println(System.getProperty("user.dir"));
        //bana içinde oldugum projenin dosya yolunu (PATH) verir
        ///Users/apple/IdeaProjects/com.Batch59CUnit

        System.out.println(System.getProperty("user.home"));
        ///Users/apple yani benim blgisayarın bana özel kısmını verdi
   //Masa üstündeki dosyayı bulalım
String dosyaYolu=System.getProperty("user.home")+"/Desktop";
        System.out.println(dosyaYolu);
        //masaüstündeki dosyaya ulaşmamız için yolunu bulmamız gerekir
        //her bilgisayarın kullanıcı adı farklı olacağından masaüstü
        // dosya yolu da birbirinden farklı olacaktır.
        //Testlerimizin tüm bilgisayarlarda çalışması için
        //dosya yollarını dinamik yapmak zorndayız.
        //Bunun için her bilgsayarın birbirinden farklı yolunu bulmak için
        String farklikisim= System.getProperty("user.home");
       // herkesin bilgisyarindaki ortak kisim ise
        String ortakKisim="/Desktop/SDLC.pdf";
                String dosyaYoluSon=farklikisim+ortakKisim;
        System.out.println(dosyaYoluSon);
///Users/apple/Desktop
//:///Users/apple/Downloads/IVD-Alindi-bG0EJTFAGY9.pdf
       // Windows icin=
        System.out.println(Files.exists(Paths.get(dosyaYoluSon)));
        Assert.assertTrue(Files.exists(Paths.get(dosyaYoluSon)));
    }
///Users/apple/Downloads

}
