
package api;

import com.intuit.karate.junit5.Karate;

public class ApiTest {

    @Karate.Test
    public Karate testProducts() {

        return Karate.run(
            "classpath:Product_Feature/product.feature"
        );
    }
}
