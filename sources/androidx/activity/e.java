package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CopyOnWriteArrayList<a> f113b = new CopyOnWriteArrayList<>();

    public e(boolean z3) {
        this.f112a = z3;
    }

    public abstract void a();

    public final void b() {
        Iterator<a> it = this.f113b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }
}
