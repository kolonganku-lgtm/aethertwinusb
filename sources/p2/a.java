package p2;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements f.a {
    private final f.b<?> key;

    public a(f.b<?> bVar) {
        g2.e.d(bVar, "key");
        this.key = bVar;
    }

    @Override // p2.f
    public <R> R fold(R r3, r2.b<? super R, ? super f.a, ? extends R> bVar) {
        g2.e.d(bVar, "operation");
        return bVar.a(r3, this);
    }

    @Override // p2.f.a, p2.f
    public <E extends f.a> E get(f.b<E> bVar) {
        g2.e.d(bVar, "key");
        if (g2.e.a(getKey(), bVar)) {
            return this;
        }
        return null;
    }

    @Override // p2.f.a
    public f.b<?> getKey() {
        return this.key;
    }

    @Override // p2.f
    public f minusKey(f.b<?> bVar) {
        g2.e.d(bVar, "key");
        return g2.e.a(getKey(), bVar) ? h.f4591d : this;
    }

    public f plus(f fVar) {
        g2.e.d(fVar, "context");
        return f.a.C0072a.a(this, fVar);
    }
}
