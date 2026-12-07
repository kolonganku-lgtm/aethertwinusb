package w2;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<b<T>> f4922a;

    public a(b<? extends T> bVar) {
        this.f4922a = new AtomicReference<>(bVar);
    }

    @Override // w2.b
    public Iterator<T> iterator() {
        b<T> andSet = this.f4922a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
