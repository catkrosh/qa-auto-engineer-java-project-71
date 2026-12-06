package hexlet.code;

import java.awt.*;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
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

    public static boolean sameVal(Object a, Object b) {
        if (a == null || b == null) {
            return a == b;
        } else {
            return a.equals(b);
        }
    }

    public static String formatVal(Object val) {
        if(val == null) {
            return "null";
        } else if (val instanceof String) {
            return "'" + val + "'";
        } else if (val instanceof Collection<?> || val instanceof Map<?,?>) {
            return "[complex value]";
        } else {
            return val.toString();
        }
    }

    public static String formatPlain(TreeSet<String> keys, Map<String, Object> fileA, Map<String, Object> fileB) {
        String out = "";

        for(String key : keys) {
            var valA = fileA.get(key);
            var valB = fileB.get(key);

            if(fileA.containsKey(key) && fileB.containsKey(key)) {
                if(!sameVal(valA, valB)) {
                    out += "Property '"+key+"' ";
                    out += "was updated. ";
                    out += "From " +formatVal(valA)+" to " + formatVal(valB);
                    out += "\n";
                }
            } else if(fileA.containsKey(key)) {
                out += "Property '"+key+"' ";
                out += "was removed";
                out += "\n";
            } else if(fileB.containsKey(key)) {
                out += "Property '"+key+"' ";
                out += "was added with value: " + formatVal(valB);
                out += "\n";
            }
        }

        return out;
    }
}
