package com.egg;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;


class ApplicationTest {

    @Test
    public void verifyStatusCode() {
        given()
                .when()
                .get(" https://jsonplaceholder.typicode.com/posts/1")
                .then()
                .statusCode(200);

    }

    @Test
    public void verifyStatusCode_Error() {
        given()
                .when()
                .get("https://jsonplaceholder.typicode.com/posts/99999")
                .then()
                .statusCode(200);

    }

    @Test
    public void verifyUserId_() {
            given()
            .when()
                .get("https://jsonplaceholder.typicode.com/posts/1")
            .then()
                .statusCode(200)
                .body("userId", equalTo(1));

    }

    @Test
    public void verifyUserId_Error() {
            given()
            .when()
                .get("https://jsonplaceholder.typicode.com/posts/99999999")
            .then()
                .statusCode(404);
                //.body("userId", equalTo(1));

    }



    @Test
    public void verifyContentTypeHeader() {
        given()
        .when()
            .get("https://jsonplaceholder.typicode.com/posts/")
        .then()
            .header("Content-Type","application/json; charset=utf-8")
            .statusCode(200);          
    }

    @Test
    public void postRequest() {
        String requestBody = "{\"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}";
            given()
                .contentType("application/json")
                .body(requestBody)
            .when()

                .post("https://jsonplaceholder.typicode.com/posts")
            .then()
                .statusCode(201)
                .body("title", equalTo("foo"))
                .body("body", equalTo("bar"))
                .body("userId", equalTo(1));
                

                
    }
}
