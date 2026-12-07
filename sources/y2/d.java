package y2;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends p2.a implements p2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5266d = new a(null);

    public static final class a extends p2.b<p2.e, d> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(z1.q qVar) {
            super(p2.e.a.f4589a, c.f5265d);
            int i3 = p2.e.f4588c;
        }
    }

    public d() {
        super(p2.e.a.f4589a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p2.a, p2.f.a, p2.f
    public <E extends p2.f.a> E get(p2.f.b<E> bVar) {
        g2.e.d(bVar, "key");
        if (!(bVar instanceof p2.b)) {
            if (p2.e.a.f4589a == bVar) {
                return this;
            }
            return null;
        }
        p2.b bVar2 = (p2.b) bVar;
        p2.f.b<?> key = getKey();
        g2.e.d(key, "key");
        if (!(key == bVar2 || bVar2.f4583a == key)) {
            return null;
        }
        g2.e.d(this, "element");
        E e4 = (E) bVar2.f4584b.b((p2.f.a) this);
        if (e4 instanceof p2.f.a) {
            return e4;
        }
        return null;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p2.a, p2.f
    public p2.f minusKey(p2.f.b<?> bVar) {
        g2.e.d(bVar, "key");
        if (bVar instanceof p2.b) {
            p2.b bVar2 = (p2.b) bVar;
            p2.f.b<?> key = getKey();
            g2.e.d(key, "key");
            if (key == bVar2 || bVar2.f4583a == key) {
                g2.e.d(this, "element");
                if (((p2.f.a) bVar2.f4584b.b((p2.f.a) this)) != null) {
                    return p2.h.f4591d;
                }
            }
        } else if (p2.e.a.f4589a == bVar) {
            return p2.h.f4591d;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + z1.q.k(this);
    }
}
