package androidx.navigation;

import android.annotation.SuppressLint;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"TypeParameterUnusedInFormals"})
public class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<Class<?>, String> f1750b = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, q<? extends i>> f1751a = new HashMap<>();

    public static String b(Class<? extends q> cls) {
        HashMap<Class<?>, String> map = f1750b;
        String strValue = map.get(cls);
        if (strValue == null) {
            q.b bVar = (q.b) cls.getAnnotation(q.b.class);
            strValue = bVar != null ? bVar.value() : null;
            if (!d(strValue)) {
                StringBuilder sbA = android.support.v4.media.b.a("No @Navigator.Name annotation found for ");
                sbA.append(cls.getSimpleName());
                throw new IllegalArgumentException(sbA.toString());
            }
            map.put(cls, strValue);
        }
        return strValue;
    }

    public static boolean d(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    public final q<? extends i> a(q<? extends i> qVar) {
        String strB = b(qVar.getClass());
        if (d(strB)) {
            return this.f1751a.put(strB, qVar);
        }
        throw new IllegalArgumentException("navigator name cannot be an empty string");
    }

    public <T extends q<?>> T c(String str) {
        if (!d(str)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        q<? extends i> qVar = this.f1751a.get(str);
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException(b0.c.a("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
