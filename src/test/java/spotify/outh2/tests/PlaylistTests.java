package spotify.outh2.tests;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import spotify.outh2.api.StatusCode;
import spotify.outh2.pojo.ErrorRoot;
import spotify.outh2.pojo.Playlist;
import spotify.outh2.utils.FakerUtils;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static spotify.outh2.api.PlaylistApi.PlaylistApi.*;


@Epic("Spotify Oauth 2.0")
@Feature("Playlist API")
public class PlaylistTests extends BastTest{
    String playlistId = "3ASqhOtyBLMAGsgs3qDEbS";
    @Step
    public Playlist playlistBuilder(String name,String description,boolean flag){
        return Playlist.builder().name(name).
                description(description).
                _public(flag).build();
    }


    @Story("Create a Playlist")
    @Link("https://example.org")
    @Link("https://example.org")
    @Issue("3455")
    @Link(name="allure",type = "mylink")
    @TmsLink("12345")
    @Description("This is the description")
    @Test(description = "Should be able to create a playlist")
    public void ShouldBeAbleToCreateAPlaylist() {
        Playlist playlist =playlistBuilder("New Playlist pojo","This the new pojo playlist",false);

        Response playlistResponse = post(playlist);

        assertThat(playlistResponse.statusCode(), equalTo(StatusCode.CODE_201.getCode()));
        Playlist responsePlaylist = playlistResponse.as(Playlist.class);
        assertThat(responsePlaylist.getName(), equalTo(playlist.getName()));
        assertThat(responsePlaylist.getDescription(), equalTo(playlist.getDescription()));
        assertThat(responsePlaylist.get_public(), equalTo(playlist.get_public()));

        //playlistId = responsePlaylist.getId();
    }
    @Story("get a Playlist")
    @Test(description = "Should be able to get a playlist by playlistId")
    public void ShouldBeAbleToGetPlaylist() {
        Response playlistResponse = get("3ASqhOtyBLMAGsgs3qDEbS");
        assertThat(playlistResponse.statusCode(), equalTo(StatusCode.CODE_200.getCode()));
//        Playlist responsePlaylist = playlistResponse.as(Playlist.class);
//        assertThat(responsePlaylist.getName(), equalTo("New Playlist pojo"));
//        assertThat(responsePlaylist.getDescription(), equalTo("This the new pojo playlist"));
    }
    @Story("update a Playlist")
    @Test(description = "Should be able to update a playlist by playlistId")
    public void ShouldBeAbleToUpdateAPlaylist() {
        Playlist playlist =playlistBuilder("updated Playlist pojo","This the new updated playlist",false);

        Response playlistResponse = put(playlist, playlistId);
        assertThat(playlistResponse.statusCode(), equalTo(StatusCode.CODE_200.getCode()));
    }
    @Story("Create a Playlist")
    @Test(description = "Should not able create playlist without playlist name")
    public void ShouldNotBeAbleToCreateAPlaylistWithoutName() {
        Playlist playlist =playlistBuilder("","This the new updated playlist",false);

        Response playlistResponse = post(playlist);
        assertThat(playlistResponse.statusCode(), equalTo(StatusCode.CODE_400.getCode()));
        ErrorRoot errorRoot = playlistResponse.as(ErrorRoot.class);
        assertThat(errorRoot.getError().getStatus(), equalTo(StatusCode.CODE_400.getCode()));
        assertThat(errorRoot.getError().getMessage(), equalTo(StatusCode.CODE_400.getmsg()));
    }

    @Story("Create a Playlist")
    @Test(description = "Should not able create playlist with wrong token")
    public void ShouldNotBeAbleToCreateAPlaylistWithWrongToken() {
        String token = "12345";
        Playlist playlist =playlistBuilder("updated Playlist pojo","This the new updated playlist",false);

        Response playlistResponse = post(token, playlist);
        assertThat(playlistResponse.statusCode(), equalTo(StatusCode.CODE_401.getCode()));
        ErrorRoot errorRoot = playlistResponse.as(ErrorRoot.class);

        assertThat(errorRoot.getError().getStatus(), equalTo(StatusCode.CODE_401.getCode()));
        assertThat(errorRoot.getError().getMessage(), equalTo(StatusCode.CODE_401.getmsg()));
    }
}
