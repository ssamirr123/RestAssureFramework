package spotify.outh2.api;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static spotify.outh2.api.Route.BASE_PATH;

public class SpecBuilder {
    static public RequestSpecification getRequestSpecBuilder(){
        return new RequestSpecBuilder().
                setBaseUri(System.getProperty("BASE_URI")).
                //setBaseUri("https://api.spotify.com").
                setBasePath(BASE_PATH).
                setContentType(ContentType.JSON).addFilter(new AllureRestAssured()).log(LogDetail.ALL).build();
    }
    static public RequestSpecification getAccountRequestSpecBuilder(){
        return new RequestSpecBuilder().
                setBaseUri(System.getProperty("ACCOUNT_BASE_URI")).
                //setBaseUri("https://accounts.spotify.com").
                setContentType(ContentType.URLENC).addFilter(new AllureRestAssured()).log(LogDetail.ALL).build();
    }

    static public ResponseSpecification getResponseSpecBuilder(){
        return new ResponseSpecBuilder().expectContentType(ContentType.JSON).log(LogDetail.ALL).build();
    }
}
