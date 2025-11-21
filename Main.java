import java.io.FileReader;
import java.math.BigInteger;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Main {

    public static void main(String[] args) {
        try {
            JsonObject inputData = JsonParser
                    .parseReader(new FileReader("input.json"))
                    .getAsJsonObject();

            JsonObject meta = inputData.getAsJsonObject("keys");
            int totalRoots = meta.get("n").getAsInt();
            int required = meta.get("k").getAsInt();

            BigInteger[] decodedRoots = new BigInteger[required];
            int count = 0;

            for (int i = 1; i <= totalRoots && count < required; i++) {
                String key = String.valueOf(i);
                if (!inputData.has(key)) continue;

                JsonObject node = inputData.getAsJsonObject(key);
                int base = Integer.parseInt(node.get("base").getAsString());
                String rawValue = node.get("value").getAsString();

                BigInteger converted = new BigInteger(rawValue, base);
                decodedRoots[count] = converted;
                count++;
            }

            BigInteger constantTerm = BigInteger.ONE;

            for (BigInteger root : decodedRoots) {
                constantTerm = constantTerm.multiply(root.negate());
            }

            System.out.println("C = " + constantTerm);

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
