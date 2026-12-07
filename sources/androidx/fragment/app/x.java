package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o.h<ClassLoader, o.h<String, Class<?>>> f1535a = new o.h<>();

    public static Class<?> b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        o.h<ClassLoader, o.h<String, Class<?>>> hVar = f1535a;
        o.h<String, Class<?>> orDefault = hVar.getOrDefault(classLoader, null);
        if (orDefault == null) {
            orDefault = new o.h<>();
            hVar.put(classLoader, orDefault);
        }
        Class<?> orDefault2 = orDefault.getOrDefault(str, null);
        if (orDefault2 != null) {
            return orDefault2;
        }
        Class<?> cls = Class.forName(str, false, classLoader);
        orDefault.put(str, cls);
        return cls;
    }

    public static Class<? extends n> c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e4) {
            throw new n.c(b0.c.a("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e4);
        } catch (ClassNotFoundException e5) {
            throw new n.c(b0.c.a("Unable to instantiate fragment ", str, ": make sure class name exists"), e5);
        }
    }

    public n a(ClassLoader classLoader, String str) {
        throw null;
    }
}
