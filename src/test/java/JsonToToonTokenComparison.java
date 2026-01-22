
import dev.toonformat.jtoon.JToon;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonToToonTokenComparison {

    static long estimateTokensByChars(String text) {
        // OpenAI or any LLM rule of thumb: ~1 token ≈ 4 chars (rough estimate)
        int characterCount = text.length();
        double estimatedTokens = characterCount / 4.0;
        long roundedTokens = Math.round(estimatedTokens);
        return roundedTokens;
    }


    public static void main(String[] args) throws Exception {
        Path jsonPath = Path.of("Response.json");
        String json = Files.readString(jsonPath, StandardCharsets.UTF_8);

        // 2) Convert JSON -> TOON
        String toon = JToon.encodeJson(json);


        int jsonChars = json.length();
        int toonChars = toon.length();
        long jsonEstTokens = estimateTokensByChars(json);
        long toonEstTokens = estimateTokensByChars(toon);

        System.out.println("JSON chars: "+ jsonChars +  " estTokens: "+ jsonEstTokens);
        System.out.println("TOON chars: " + toonChars + " estTokens: " +  toonEstTokens);

        double estReduction = 100.0 * (jsonEstTokens - toonEstTokens) / (jsonEstTokens);
        System.out.println("Estimated token reduction: "+ estReduction +" %");
    }
}

