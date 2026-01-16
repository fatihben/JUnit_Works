package day14_excel;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.junit.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;


public class C03ornek {
    @Test
    public void name() throws IOException {

        int satirNo=4;
        int sutunNo=4;

        String expectedData="Cezayir";
        String actualData=banaDataGetirMethod(satirNo-1,sutunNo-1);
    }

    public static String banaDataGetirMethod(int satirIndex, int sutunIndex) throws IOException {
        String istenenData="";
String dosyaYolu="src/resources/ulkeler.xlsx";
        FileInputStream fis=new FileInputStream(dosyaYolu);
        Workbook workbook= WorkbookFactory.create(fis);
        istenenData=workbook.getSheet("Sayfa1").getRow(satirIndex).getCell(sutunIndex).toString();



        return istenenData;
    }
}
