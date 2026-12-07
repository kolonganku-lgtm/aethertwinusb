package c3;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class c extends f<String, l> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f2614f;

    static {
        Pattern.compile("(?<!\\\\)\\$\\{(([^\\[\\}]+)(\\[([0-9]+)\\])?/)?([^\\[^/\\}]+)(\\[(([0-9]+))\\])?\\}");
    }

    public l k(String str) {
        int iLastIndexOf;
        g gVar = ((h) this).f2641g;
        if (gVar.f2639v && (iLastIndexOf = str.lastIndexOf(gVar.f2637t)) > 0) {
            String strSubstring = str.substring(0, iLastIndexOf);
            if (!containsKey(strSubstring)) {
                k(strSubstring);
            }
        }
        d dVar = new d(this, str);
        i(str, true).add(dVar);
        return dVar;
    }

    public String l(Object obj, Object obj2) {
        l lVar = get(obj);
        if (lVar == null) {
            return null;
        }
        return lVar.get(obj2);
    }

    public String m(String str, String str2, Object obj) {
        l lVarK = get(str);
        if (lVarK == null) {
            lVarK = k(str);
        }
        return lVarK.d(str2, obj);
    }
}
