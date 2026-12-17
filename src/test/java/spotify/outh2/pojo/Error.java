package spotify.outh2.pojo;

import com.fasterxml.jackson.annotation.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import javax.annotation.processing.Generated;

@Getter
@Setter
@Jacksonized
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)@Generated("jsonschema2pojo")
public class Error {


    @JsonProperty("status")
    private Integer status;
    @JsonProperty("message")
    private String message;
}
