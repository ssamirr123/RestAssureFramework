package spotify.outh2.api.PlaylistApi;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import spotify.outh2.api.RestResource;
import spotify.outh2.pojo.Playlist;

import static spotify.outh2.api.Route.ME;
import static spotify.outh2.api.Route.PLAYLISTS;
import static spotify.outh2.api.TokenManager.get_Token;

public class PlaylistApi {
    @Step
    static public Response post(Playlist requestPlaylist) {
        return RestResource.post(ME+PLAYLISTS, get_Token(), requestPlaylist);
    }

    static public Response post(String token, Playlist requestPlaylist) {
        return RestResource.post(ME+PLAYLISTS, token, requestPlaylist);

    }

    static public Response get(String playlistId) {
        return RestResource.get(PLAYLISTS+"/" + playlistId, get_Token());
    }

    static public Response put(Playlist requestPlaylist, String playlistId) {
        return RestResource.put(PLAYLISTS+"/" + playlistId, get_Token(), requestPlaylist);
    }
}
