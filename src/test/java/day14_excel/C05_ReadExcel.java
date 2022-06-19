package day14_excel;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.junit.Assert;
import org.junit.Test;

import java.io.FileInputStream;
import java.io.IOException;

public class C05_ReadExcel {
    @Test
    public void readExcelTesi() throws IOException {
        String dosyaYolu="src/resources/ulkeler.xlsx";
        FileInputStream fis=new FileInputStream(dosyaYolu);
        Workbook workbook= WorkbookFactory.create(fis);

        //sayfa2 ye gidip satir sayisinin 24 kulanilan satir sayisinin
        //12 oldugunu test edin

        int sonSatirIndex=workbook.getSheet("Sayfa2").getLastRowNum();
        int expectedSatieSayisi=28;
        Assert.assertEquals(expectedSatieSayisi,sonSatirIndex+1);

        int kullanilanSatirSayisi=workbook.getSheet("Sayfa2").getPhysicalNumberOfRows();
        int expectedSatirSayisi=12;
        Assert.assertEquals(expectedSatirSayisi,kullanilanSatirSayisi);
    }
}
