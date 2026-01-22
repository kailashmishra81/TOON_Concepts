import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import dev.toonformat.jtoon.JToon;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class _Do_not_test {

    @Test
    void json_to_toon_and_back() throws JsonProcessingException {

        // Step 1: Normal JSON request
        String jsonRequest = """
                    {
                      "firstname": "Kailash",
                      "lastname": "Mishra",
                      "totalprice": 1500,
                      "depositpaid": true,
                      "bookingdates": {
                        "checkin": "2025-12-25",
                        "checkout": "2025-12-30"
                      },
                      "additionalneeds": "Breakfast"
                    }
                """;

        // Step 2: Convert JSON -> TOON
        String toonRequest = JToon.encodeJson(jsonRequest);
        System.out.println("TOON request:\n" + toonRequest);

        // Step 3: Send TOON (httpbin just echoes it back)
        Response response =
                given()
                        .contentType("text/plain")
                        .body(toonRequest)
                        .when()
                        .post("https://httpbin.org/post");


        // Step 4: Extract echoed TOON from the original request BODY
        String echoedToon = JsonPath.from(response.asString()).getString("data");
        System.out.println("Extracted the body request from the response:\n "+echoedToon);


        // Step 5: Convert TOON -> JSON
        String jsonResponse = JToon.decodeToJson(echoedToon);

        ObjectMapper mapper = new ObjectMapper();
        Object parsed = mapper.readValue(jsonResponse, Object.class);
        ObjectWriter ow = mapper.writerWithDefaultPrettyPrinter();
        String prettyJson = ow.writeValueAsString(parsed);

        System.out.println("\nJSON again:\n" + prettyJson);


        // Step 6: Assert like normal JSON
        JsonPath jp = new JsonPath(jsonResponse);
        assertEquals(1500, jp.getInt("totalprice"));
        assertEquals("Mishra", jp.getString("lastname"));
    }
}
