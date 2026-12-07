package p2;

/* JADX INFO: loaded from: classes.dex */
public final class g extends s2.b implements r2.b<f, f.a, f> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f4590d = new g();

    public g() {
        super(2);
    }

    @Override // r2.b
    public f a(f fVar, f.a aVar) {
        c cVar;
        f fVar2 = fVar;
        f.a aVar2 = aVar;
        g2.e.d(fVar2, "acc");
        g2.e.d(aVar2, "element");
        f fVarMinusKey = fVar2.minusKey(aVar2.getKey());
        h hVar = h.f4591d;
        if (fVarMinusKey == hVar) {
            return aVar2;
        }
        int i3 = e.f4588c;
        e.a aVar3 = e.a.f4589a;
        e eVar = (e) fVarMinusKey.get(aVar3);
        if (eVar == null) {
            cVar = new c(fVarMinusKey, aVar2);
        } else {
            f fVarMinusKey2 = fVarMinusKey.minusKey(aVar3);
            if (fVarMinusKey2 == hVar) {
                return new c(aVar2, eVar);
            }
            cVar = new c(new c(fVarMinusKey2, aVar2), eVar);
        }
        return cVar;
    }
}
