package hexlet.code;

import java.util.Map;
import java.util.TreeSet;

public class Formatter {
    public static String getStringOrNUll(String key, Map<String, Object> map) {
        var val = map.get(key);

        if (val == null) {
            return "null";
        } else {
            return val.toString();
        }
    }

    public static String formatStylish(TreeSet<String> keys, Map<String, Object> fileA, Map<String, Object> fileB) {
        String out = "{\n";

        for(String key : keys) {
            var valA = getStringOrNUll(key, fileA);
            var valB = getStringOrNUll(key, fileB);

            if (fileA.containsKey(key) && valA.equals(valB) ) {
                out += "  " + key + " : " + valA + "\n";
            } else {
                if (fileA.containsKey(key)) {
                    out += "- " + key + " : " + valA + "\n";
                }

                if (fileB.containsKey(key)) {
                    out += "+ " + key + " : " + valB + "\n";
                }
            }
        }

        out += "}";

        return out;
    }

    public static String formatPlain(TreeSet<String> keys, Map<String, Object> fileA, Map<String, Object> fileB) {
        return "";
    }
}
