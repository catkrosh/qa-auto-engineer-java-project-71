package hexlet.code;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class Diff {
    private final String key;
    private final Object oldVal;
    private final Object newVal;
    private final DiffState state;

    public String getKey() {
        return key;
    }

    public Object getOldVal() {
        return oldVal;
    }

    public Object getNewVal() {
        return newVal;
    }

    public DiffState getState() {
        return state;
    }

    public Diff(String Key, Map<String, Object> fileA, Map<String, Object> fileB) {
        key = Key;
        oldVal = fileA.get(key);
        newVal = fileB.get(key);

        var hasOldVal = fileA.containsKey(key);
        var hasNewVal = fileB.containsKey(key);

        if (((oldVal != null && oldVal.equals(newVal)) || oldVal == newVal)) {
            state = DiffState.UNCHANGED;
        } else if (hasOldVal && hasNewVal) {
            state = DiffState.MODIFIED;
        } else if (!hasNewVal) {
            state = DiffState.REMOVED;
        } else {
            state = DiffState.ADDED;
        }
    }

    public static List<Diff> prepare(Map<String, Object> fileA, Map<String, Object> fileB) {
        var result = new ArrayList<Diff>();

        TreeSet<String> keys = new TreeSet<String>();
        keys.addAll(fileA.keySet());
        keys.addAll(fileB.keySet());

        for (String key : keys) {
            result.add(new Diff(key, fileA, fileB));
        }

        return result;
    }
}
