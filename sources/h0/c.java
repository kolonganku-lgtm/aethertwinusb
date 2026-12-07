package h0;

import p.e;

/* JADX INFO: loaded from: classes.dex */
public class c<T> extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3929d;

    public c(int i3) {
        super(i3, 1);
        this.f3929d = new Object();
    }

    @Override // p.e
    public T a() {
        T t3;
        synchronized (this.f3929d) {
            t3 = (T) super.a();
        }
        return t3;
    }

    @Override // p.e
    public boolean c(T t3) {
        boolean zC;
        synchronized (this.f3929d) {
            zC = super.c(t3);
        }
        return zC;
    }
}
