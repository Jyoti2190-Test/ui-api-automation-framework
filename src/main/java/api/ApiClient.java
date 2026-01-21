package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiClient {

    public static Response getProduct(){
        return RestAssured
                .given()
                .baseUri("https://fakestoreapi.com")
                .when()
                .get("/products/1");

    }

    public static Response getInvalidProduct(){
        return RestAssured
                .given()
                .baseUri("https://fakestoreapi.com")
                .when()
                .get("/produc");

    }
}
