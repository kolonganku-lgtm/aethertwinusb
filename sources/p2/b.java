package p2;

import p2.f.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<B extends f.a, E extends B> implements f.b<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.b<?> f4583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r2.a<f.a, E> f4584b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [p2.f$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [r2.a<? super p2.f$a, ? extends E extends B>, r2.a<p2.f$a, E extends B>] */
    public b(f.b<B> bVar, r2.a<? super f.a, ? extends E> aVar) {
        g2.e.d(bVar, "baseKey");
        this.f4584b = aVar;
        this.f4583a = bVar instanceof b ? (f.b<B>) ((b) bVar).f4583a : bVar;
    }
}
