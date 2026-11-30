package CS193Project;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NutritionParser {

    public static Double getNutrient(String json, String nutrientName) {

        // Using a pattern to find the specified nutrients in the JSON string
        // All macros follow this pattern in the JSON string: "Name":"<nutrientName>","Value":<value> 
        // Constructing the regex pattern based on the nutrient name and the expected JSON structure
        String regex =
                "\"Name\"\\s*:\\s*\""
                + Pattern.quote(nutrientName)
                + "\"\\s*,\\s*\"Value\"\\s*:\\s*"
                + "(-?\\d+(?:\\.\\d+)?(?:[eE][+-]?\\d+)?)"
                + "(?=\\s*[,}])";

        Matcher matcher = Pattern.compile(regex).matcher(json);
        // Simple matcher will match the nutrient name in the JSON string and return it as a Double
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }

        // Missing information for the specified nutrient
        return null;
    }
}
