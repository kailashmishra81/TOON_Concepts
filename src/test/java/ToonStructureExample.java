import dev.toonformat.jtoon.JToon;

public class ToonStructureExample {

    static String json = """
{
  "user": {
    "id": 123,
    "name": "Ada",
    "tags": ["reading", "gaming"]
  }
}
""";


public static void main(String[] args) {
    // Encode and print
    String encoded = JToon.encodeJson(json);
    System.out.println(encoded);

}
}

