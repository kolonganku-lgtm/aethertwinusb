package k;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f4208b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f4209a;

    public a() {
        super(0);
        this.f4209a = new b();
    }

    public static a e() {
        if (f4208b != null) {
            return f4208b;
        }
        synchronized (a.class) {
            if (f4208b == null) {
                f4208b = new a();
            }
        }
        return f4208b;
    }

    @Override // k.c
    public boolean b() {
        return this.f4209a.b();
    }
}
