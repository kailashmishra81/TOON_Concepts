
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import dev.toonformat.jtoon.JToon;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonReaderToToonConverter {
    public static void main(String[] args) throws IOException {

        Path path = Path.of("Response.json");
        String json = Files.readString(path, StandardCharsets.UTF_8);


        System.out.println("Original JSON:\n" + json);
        // JSON -> TOON
        String toon = JToon.encodeJson(json);
        System.out.println("TOON:\n" + toon);

        // TOON -> JSON
        String backToJson = JToon.decodeToJson(toon);


        ObjectMapper mapper = new ObjectMapper();
        Object parsed = mapper.readValue(backToJson, Object.class);
        ObjectWriter pretty = mapper.writerWithDefaultPrettyPrinter();
        String prettyJson = pretty.writeValueAsString(parsed);

        System.out.println("\nJSON again:\n" + prettyJson);
    }
}
