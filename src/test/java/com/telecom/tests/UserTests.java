package com.telecom.tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import com.telecom.base.BaseTest;
import com.telecom.utils.TestData;

public class UserTests extends BaseTest {

    @Test(priority = 1)
    public void addUser() {

    	String email = "rani" + System.currentTimeMillis() + "@test.com";

    	String payload = "{"
    	        + "\"firstName\":\"Rani\","
    	        + "\"lastName\":\"Esther\","
    	        + "\"email\":\"" + email + "\","
    	        + "\"password\":\"Password123\""
    	        + "}";

        given()
            .header("Content-Type","application/json")
            .body(payload)

        .when()
            .post("/users")

            .then()
            .log().all();
    }
    
    @Test(priority = 2)
    public void loginUser() {

        String payload = "{\r\n"
                + "\"email\":\"raniupdate2026@test.com\",\r\n"
                + "\"password\":\"myNewPassword\"\r\n"
                + "}";
        
        System.out.println(payload);

        String token =

        given()
            .header("Content-Type","application/json")
            .body(payload)

        .when()
            .post("/users/login")

        .then()
            .statusCode(200)
            .extract()
            .path("token");

        com.telecom.utils.TestData.token = token;
    

        System.out.println("Token = " + token);
    }
    
   
}