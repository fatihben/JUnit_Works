package day14_excel;

import org.apache.poi.ss.usermodel.*;
import org.junit.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class C01ornek {
    @Test
    public void name() throws IOException {
           /*1. apache poi dependency’i pom file’a ekleyelim
        2. Java klasoru altinda
        resources klasoru olusturalim
        3. Excel dosyamizi resources klasorune ekleyelim
        4. excelAutomation
        isminde bir package olusturalim
        5. ReadExcel isminde bir class olusturalim
        6. readExcel() method olusturalim
        7. Dosya yolunu bir String degiskene atayalim
        8. FileInputStream objesi olusturup,parametre olarak dosya yolunu girelim
        9. Workbook objesi olusturalim,parameter olarak fileInputStream objesini girelim
        10.
        WorkbookFactory.create(fileInputStream)
        11. sheet objesi olusturun
        workbook.getSheetAt(index)
        12. Row objesi olusturun
        sheet.getRow(index)
        13. Cell objesi olusturun
        row.getCell(index)

         */
        String dosyYolu="src/resources/ulkeler.xlsx";
        FileInputStream fis=new FileInputStream(dosyYolu);
        Workbook workbook= WorkbookFactory.create(fis);
        Sheet sheet= workbook.getSheet("Sayfa1");
        Row row=sheet.getRow(3); //3.satırı getirsin
        Cell cell=row.getCell(3);
        System.out.println(cell);
        String celll=cell.toString();

    }
}
