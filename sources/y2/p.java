package y2;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends d {
    public abstract p c();

    public final String d() {
        p pVarC;
        int i3 = i.f5270a;
        p pVar = a3.e.f37a;
        if (this == pVar) {
            return "Dispatchers.Main";
        }
        try {
            pVarC = pVar.c();
        } catch (UnsupportedOperationException unused) {
            pVarC = null;
        }
        if (this == pVarC) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // y2.d
    public String toString() {
        String strD = d();
        if (strD != null) {
            return strD;
        }
        return getClass().getSimpleName() + '@' + z1.q.k(this);
    }
}
