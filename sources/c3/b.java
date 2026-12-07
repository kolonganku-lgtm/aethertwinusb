package c3;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class b extends f<String, String> implements k {
    static {
        Pattern.compile("(?<!\\\\)\\$\\{(([^\\[\\}]+)(\\[([0-9]+)\\])?)\\}");
    }

    @Override // c3.k
    public String d(String str, Object obj) {
        return put(str, (obj == null || (obj instanceof String)) ? (String) obj : String.valueOf(obj));
    }
}
