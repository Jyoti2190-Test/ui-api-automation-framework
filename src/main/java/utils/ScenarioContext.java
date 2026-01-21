package utils;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    private static Map<String, String> context = new HashMap<>();

    public static void set(String key, String value) {
        context.put(key, value);
    }

    public static String get(String key) {
        return context.get(key);
    }

    public static void clear() {
        context.clear();
    }


}
