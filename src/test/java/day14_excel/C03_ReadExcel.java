package day14_excel;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.junit.Assert;
import org.junit.Test;

import java.io.FileInputStream;
import java.io.IOException;

public class C03_ReadExcel {
    @Test
    public void readExcelTesti() throws IOException {
        //input larak verilen satır no sutun no
        //degerlerini parametre larak alıp oo celldeki
        //datayı string olarak bana döndüren bir method ousturun
   int satirNo=12;
           int sutunNo=2;
           //dönen stringin cezayir odugunu test edin
        String expectedData="Baku";
        String actualData =  banaDataGetirMethod(satirNo-1,sutunNo-1);//cunku  excel index ile çalışır
   Assert.assertEquals(expectedData, actualData);
    }

    public static String banaDataGetirMethod(int satirIndex, int sutunIndex) throws IOException {
    String istenenData="";
    String dosyaYolu="src/resources/ulkeler.xlsx";
    FileInputStream fis=new FileInputStream(dosyaYolu);
    Workbook workbook= WorkbookFactory.create(fis);
    istenenData = workbook.getSheet("Sayfa1").getRow(satirIndex).getCell(sutunIndex).toString();

    return istenenData;
    }
}
