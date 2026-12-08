package hexlet.code;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class Diff {
    public String getKey() {
        return key;
    }

    private String key;

    public Object getOldVal() {
        return oldVal;
    }

    private final Object oldVal;

    public Object getNewVal() {
        return newVal;
    }

    private final Object newVal;

    public int getState() {
        return state;
    }

    private final int state;

    public static final int unchanged = 0;
    public static final int modified = 1;
    public static final int added = 2;
    public static final int removed = 3;

    public Diff(String Key, Map<String, Object> fileA, Map<String, Object> fileB) {
        key = Key;
        oldVal = fileA.get(key);
        newVal = fileB.get(key);

        var hasOldVal = fileA.containsKey(key);
        var hasNewVal = fileB.containsKey(key);

        if (((oldVal != null && oldVal.equals(newVal)) || oldVal == newVal)) {
            state = unchanged;
        } else if (hasOldVal && hasNewVal){
            state = modified;
        } else if (!hasNewVal) {
            state = removed;
        } else {
            state = added;
        }
    }

    public static List<Diff> prepare(Map<String, Object> fileA, Map<String, Object> fileB) {
        var result = new ArrayList<Diff>();

        TreeSet<String> keys = new TreeSet<String>();
        keys.addAll(fileA.keySet());
        keys.addAll(fileB.keySet());

        for(String key : keys) {
            result.add(new Diff(key, fileA, fileB));
        }

        return result;
    }
}
