package a3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public final class b<T> extends y2.h<T> implements p2.d<T> {
    public volatile Object _reusableCancellableContinuation;

    static {
        AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_reusableCancellableContinuation");
    }

    @Override // y2.h
    public p2.d<T> a() {
        return this;
    }

    @Override // p2.d
    public p2.f g() {
        throw null;
    }

    public String toString() {
        Object objE;
        StringBuilder sb = new StringBuilder();
        sb.append("DispatchedContinuation[");
        sb.append((Object) null);
        sb.append(", ");
        try {
            objE = ((Object) null) + '@' + q.k(null);
        } catch (Throwable th) {
            objE = q.e(th);
        }
        if (n2.a.a(objE) != null) {
            throw null;
        }
        sb.append((String) objE);
        sb.append(']');
        return sb.toString();
    }
}
