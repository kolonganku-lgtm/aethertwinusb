package w2;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f4923a;

    public d(Iterator it) {
        this.f4923a = it;
    }

    @Override // w2.b
    public Iterator<T> iterator() {
        return this.f4923a;
    }
}
