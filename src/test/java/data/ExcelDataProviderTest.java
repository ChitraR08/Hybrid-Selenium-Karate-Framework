
package data;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ExcelDataProviderTest {

    @Test(dataProvider = "loginData",
          dataProviderClass = ExcelDataProvider.class)

    public void verifyExcelData(
            String testCase,
            String email,
            String password) {

        System.out.println("----------------------------");

        System.out.println("Test Case: " + testCase);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);

        System.out.println("----------------------------");

        Assert.assertNotNull(testCase);
        Assert.assertNotNull(email);
    }
}
