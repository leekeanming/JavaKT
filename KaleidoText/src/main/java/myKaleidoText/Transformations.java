package myKaleidoText;

import java.util.Map;
import java.util.LinkedHashMap;

public class Transformations {
    // Map of transformation names to implementations
    public static final Map<String, TextTransformer> AVAILABLE;
    static {
        AVAILABLE = new LinkedHashMap<>();
        AVAILABLE.put("Reverse", input -> new StringBuilder(input).reverse().toString());
        AVAILABLE.put("Mirror",  input -> input + new StringBuilder(input).reverse().toString());
        AVAILABLE.put("Rotate",  input -> {
            if (input.isEmpty()) return input;
            return input.charAt(input.length()-1) + input.substring(0, input.length()-1);
        });
        AVAILABLE.put("Uppercase", String:: toUpperCase);
        AVAILABLE.put("Lowercase", String:: toLowerCase);
    }
}
