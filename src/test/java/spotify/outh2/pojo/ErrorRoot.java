package spotify.outh2.pojo;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.annotation.processing.Generated;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Generated("jsonschema2pojo")
public class ErrorRoot {
        @JsonProperty("error")
        private Error error;

        @JsonProperty("error")
        public Error getError() {
            return error;
        }

        @JsonProperty("error")
        public void setError(Error error) {
            this.error = error;
        }

}
