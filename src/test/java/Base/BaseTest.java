package Base;

import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;
import services.ProductService;
import services.RecipesService;

public class BaseTest {
    protected RecipesService recipesService;
    protected ProductService productservice;

    @BeforeClass
    public void setup() {

        recipesService = new RecipesService();
        productservice = new ProductService();
    }
}
