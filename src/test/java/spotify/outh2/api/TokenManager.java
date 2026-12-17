package spotify.outh2.api;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import spotify.outh2.utils.ConfigLoader;

import java.time.Instant;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static spotify.outh2.api.RestResource.postAccount;
import static spotify.outh2.api.SpecBuilder.getResponseSpecBuilder;

public class TokenManager {
    private static String access_token;
    private static Instant expiry_time;
    public synchronized static String get_Token(){
        try{
            if(access_token == null || Instant.now().isAfter(expiry_time)){
                System.out.println("Renewing Token.....");

                Response response =renewToken();
                access_token = response.path("access_token");
                int expiryDurationInSeconds = response.path("expires_in");
                expiry_time = Instant.now().plusSeconds(expiryDurationInSeconds-300);
            }else {
                System.out.println("Token is goo to use");
            }

        } catch (Exception e) {
            throw new RuntimeException("ABORT !!! Failed to get token");
        }
        return access_token;
    }

    static public Response renewToken(){
        HashMap<String,String> formParams = new HashMap<String,String>();
        formParams.put("grant_type",ConfigLoader.getInstance().getGrantType());
        formParams.put("refresh_token",ConfigLoader.getInstance().getRefreshToken());
        Response response = postAccount(ConfigLoader.getInstance().getClientId(), ConfigLoader.getInstance().getClientSecret(),formParams);
        if(response.statusCode() != 200){
            throw new RuntimeException("ABORT!!! Renew Token failed");
        }
    return response;
    }
}
