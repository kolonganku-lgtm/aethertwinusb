package s2;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f4828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v2.a[] f4829b;

    static {
        d dVar = null;
        try {
            dVar = (d) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (dVar == null) {
            dVar = new d();
        }
        f4828a = dVar;
        f4829b = new v2.a[0];
    }
}
