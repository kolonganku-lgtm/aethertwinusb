package p2;

/* JADX INFO: loaded from: classes.dex */
public interface f {

    public interface a extends f {

        /* JADX INFO: renamed from: p2.f$a$a, reason: collision with other inner class name */
        public static final class C0072a {
            public static f a(a aVar, f fVar) {
                g2.e.d(fVar, "context");
                g2.e.d(fVar, "context");
                return fVar == h.f4591d ? aVar : (f) fVar.fold(aVar, g.f4590d);
            }
        }

        @Override // p2.f
        <E extends a> E get(b<E> bVar);

        b<?> getKey();
    }

    public interface b<E extends a> {
    }

    <R> R fold(R r3, r2.b<? super R, ? super a, ? extends R> bVar);

    <E extends a> E get(b<E> bVar);

    f minusKey(b<?> bVar);
}
