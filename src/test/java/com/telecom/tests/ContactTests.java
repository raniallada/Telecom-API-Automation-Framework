package com.telecom.tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import com.telecom.base.BaseTest;
import com.telecom.utils.TestData;

public class ContactTests extends BaseTest {

	@Test(priority = 3)
    public void addContact() {

        String payload =
                "{"
                + "\"firstName\":\"John\","
                + "\"lastName\":\"Doe\","
                + "\"birthdate\":\"1970-01-01\","
                + "\"email\":\"jdoe@fake.com\","
                + "\"phone\":\"8005555555\","
                + "\"street1\":\"1 Main St.\","
                + "\"street2\":\"Apartment A\","
                + "\"city\":\"Anytown\","
                + "\"stateProvince\":\"KS\","
                + "\"postalCode\":\"12345\","
                + "\"country\":\"USA\""
                + "}";

        String contactId =

        given()
            .header("Authorization",
                    "Bearer " + TestData.token)
            .header("Content-Type","application/json")
            .body(payload)

        .when()
            .post("/contacts")

        .then()
            .statusCode(201)
            .extract()
            .path("_id");

        TestData.contactId = contactId;

        System.out.println("Contact ID = " + contactId);
    }
	
	@Test(priority = 4)
	public void getContactList() {

	    given()
	        .header("Authorization",
	                "Bearer " + TestData.token)

	    .when()
	        .get("/contacts")

	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	@Test(priority = 5)
	public void getContact() {

	    given()
	        .header("Authorization",
	                "Bearer " + TestData.token)

	    .when()
	        .get("/contacts/" + TestData.contactId)

	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	@Test(priority = 6)
	public void updateContact() {

	    String payload =
	            "{"
	            + "\"firstName\":\"Amy\","
	            + "\"lastName\":\"Miller\","
	            + "\"birthdate\":\"1992-02-02\","
	            + "\"email\":\"amiller@fake.com\","
	            + "\"phone\":\"8005554242\","
	            + "\"street1\":\"13 School St.\","
	            + "\"street2\":\"Apt. 5\","
	            + "\"city\":\"Washington\","
	            + "\"stateProvince\":\"QC\","
	            + "\"postalCode\":\"A1A1A1\","
	            + "\"country\":\"Canada\""
	            + "}";

	    given()
	        .header("Authorization",
	                "Bearer " + TestData.token)
	        .header("Content-Type", "application/json")
	        .body(payload)

	    .when()
	        .put("/contacts/" + TestData.contactId)

	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	@Test(priority = 7)
	public void partialUpdateContact() {

	    String payload =
	            "{"
	            + "\"firstName\":\"Anna\""
	            + "}";

	    given()
	        .header("Authorization",
	                "Bearer " + TestData.token)
	        .header("Content-Type", "application/json")
	        .body(payload)

	    .when()
	        .patch("/contacts/" + TestData.contactId)

	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	 @Test(priority = 8)
	    public void logoutUser() {

	        given()
	            .header("Authorization",
	                    "Bearer " + TestData.token)

	        .when()
	            .post("/users/logout")

	        .then()
	            .statusCode(200)
	            .log().all();
	    }
}