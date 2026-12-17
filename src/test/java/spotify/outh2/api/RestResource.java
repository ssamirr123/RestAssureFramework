package spotify.outh2.api;

import io.restassured.response.Response;
import spotify.outh2.pojo.Playlist;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static spotify.outh2.api.Route.API;
import static spotify.outh2.api.Route.TOKEN;
import static spotify.outh2.api.SpecBuilder.*;

public class RestResource {
    public static Response post(String path, String access_token, Object requestPlaylist){
        return given(getRequestSpecBuilder()).body(requestPlaylist).
                auth().oauth2(access_token).
                when().post(path).
                then().spec(getResponseSpecBuilder()).
                extract().response();
    }
    public static Response postAccount(String client_id, String client_secret, HashMap<String,String> formParams){
        return given(getAccountRequestSpecBuilder())
                .auth().preemptive().basic(client_id, client_secret)   // creates "Basic <base64>"
                .formParams(formParams)
                .when()
                .post(API+TOKEN)
                .then().spec(getResponseSpecBuilder())
                .extract().response();
    }

    static public Response get(String path,String access_token){
        return given(getRequestSpecBuilder()).
                auth().oauth2(access_token).
                when().get(path).
                then().log().all().
                extract().response();
    }

    static public Response put(String path, String access_token, Object requestPlaylist) {
        return given(getRequestSpecBuilder()).body(requestPlaylist).
                auth().oauth2(access_token).
                when().put(path).
                then().log().all().
                extract().response();
    }
}
