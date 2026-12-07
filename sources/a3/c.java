package a3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class c<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f28a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_cur");
    public volatile Object _cur;

    public c(boolean z3) {
        this._cur = new d(8, z3);
    }

    public final boolean a(E e4) {
        while (true) {
            d dVar = (d) this._cur;
            int iA = dVar.a(e4);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                f28a.compareAndSet(this, dVar, dVar.d());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            d dVar = (d) this._cur;
            if (dVar.b()) {
                return;
            } else {
                f28a.compareAndSet(this, dVar, dVar.d());
            }
        }
    }

    public final int c() {
        long j3 = ((d) this._cur)._state;
        return (((int) ((j3 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j3) >> 0))) & 1073741823;
    }

    public final E d() {
        while (true) {
            d dVar = (d) this._cur;
            E e4 = (E) dVar.e();
            if (e4 != d.f31g) {
                return e4;
            }
            f28a.compareAndSet(this, dVar, dVar.d());
        }
    }
}
