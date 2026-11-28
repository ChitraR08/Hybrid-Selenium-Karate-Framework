
package data;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import util.ExcelUtils;

public class ExcelDataProvider {

    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() throws IOException {

        int rowCount = ExcelUtils.getRowCount("Sheet1");

        Object[][] data = new Object[rowCount][3];

        for (int i = 1; i <= rowCount; i++) {

            data[i - 1][0] =
                    ExcelUtils.getCellData("Sheet1", i, 0);

            data[i - 1][1] =
                    ExcelUtils.getCellData("Sheet1", i, 1);

            data[i - 1][2] =
                    ExcelUtils.getCellData("Sheet1", i, 2);
        }

        return data;
    }
}
