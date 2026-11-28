
package util;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

    private static final String FILE_PATH =
            "src/test/resources/Testdata/LoginTestData.xlsx";

    // Get total data rows (excluding header)
    public static int getRowCount(String sheetName)
            throws IOException {

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName);
            }

            return sheet.getLastRowNum();
        }
    }

    // Read cell data
    public static String getCellData(
            String sheetName, int rowNum, int colNum)
            throws IOException {

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName);
            }

            Row row = sheet.getRow(rowNum);

            if (row == null || row.getCell(colNum) == null) {
                return "";
            }

            DataFormatter formatter = new DataFormatter();

            return formatter.formatCellValue(
                    row.getCell(colNum));
        }
    }
}
