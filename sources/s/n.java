package s;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f4796c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f4797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<q> f4798b = new ArrayList<>();

    public n(q qVar, int i3) {
        this.f4797a = null;
        f4796c++;
        this.f4797a = qVar;
    }

    public final long a(g gVar, long j3) {
        q qVar = gVar.f4773d;
        if (qVar instanceof l) {
            return j3;
        }
        int size = gVar.f4780k.size();
        long jMin = j3;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = gVar.f4780k.get(i3);
            if (dVar instanceof g) {
                g gVar2 = (g) dVar;
                if (gVar2.f4773d != qVar) {
                    jMin = Math.min(jMin, a(gVar2, ((long) gVar2.f4775f) + j3));
                }
            }
        }
        if (gVar != qVar.f4815i) {
            return jMin;
        }
        long j4 = j3 - qVar.j();
        return Math.min(Math.min(jMin, a(qVar.f4814h, j4)), j4 - ((long) qVar.f4814h.f4775f));
    }

    public final long b(g gVar, long j3) {
        q qVar = gVar.f4773d;
        if (qVar instanceof l) {
            return j3;
        }
        int size = gVar.f4780k.size();
        long jMax = j3;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = gVar.f4780k.get(i3);
            if (dVar instanceof g) {
                g gVar2 = (g) dVar;
                if (gVar2.f4773d != qVar) {
                    jMax = Math.max(jMax, b(gVar2, ((long) gVar2.f4775f) + j3));
                }
            }
        }
        if (gVar != qVar.f4814h) {
            return jMax;
        }
        long j4 = j3 + qVar.j();
        return Math.max(Math.max(jMax, b(qVar.f4815i, j4)), j4 - ((long) qVar.f4815i.f4775f));
    }
}
