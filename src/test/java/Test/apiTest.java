package Test;

import Base.BaseTest;
import io.restassured.path.json.JsonPath;
import io.restassured.path.json.JsonPath.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.Assert.*;
import org.testng.annotations.Test;
import utilities.RetryAnalyzer;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;


public class apiTest  extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void getRecipes() {
        Response r = productservice.getProduct();
       System.out.println(r.toString());
       Assert.assertEquals(r.getStatusCode(),200);

       JsonPath manju = r.jsonPath();
       //System.out.println(manju.getString("recipes[0]"));

     //  List<Map<String,Object>> raj = manju.getList("recipes.findAll{it.cuisine=='Italian'}");

      //average rating

        List<Map<String,Object>> cat = manju.getList("products.findAll{it.category='beauty'}");

        System.out.println(manju.getString("recipes[0]"));
        List<List<Integer>> rating =manju.getList("products.reviews.rating");
        int totalrating =0;
        int rat=0;
        for(List<Integer> p: rating)
        {
            for(Integer r1 :p)
            {
                totalrating+=r1;
                rat++;
            }
        }
        System.out.println(totalrating);
        System.out.println(rat);
        System.out.println(totalrating/rat);

    }
}
