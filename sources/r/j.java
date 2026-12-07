package r;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean[] f4701a = new boolean[3];

    public static void a(f fVar, p.d dVar, e eVar) {
        eVar.f4668n = -1;
        eVar.f4670o = -1;
        if (fVar.T[0] != 2 && eVar.T[0] == 4) {
            int i3 = eVar.I.f4630g;
            int iR = fVar.r() - eVar.K.f4630g;
            d dVar2 = eVar.I;
            dVar2.f4632i = dVar.l(dVar2);
            d dVar3 = eVar.K;
            dVar3.f4632i = dVar.l(dVar3);
            dVar.e(eVar.I.f4632i, i3);
            dVar.e(eVar.K.f4632i, iR);
            eVar.f4668n = 2;
            eVar.Z = i3;
            int i4 = iR - i3;
            eVar.V = i4;
            int i5 = eVar.f4647c0;
            if (i4 < i5) {
                eVar.V = i5;
            }
        }
        if (fVar.T[1] == 2 || eVar.T[1] != 4) {
            return;
        }
        int i6 = eVar.J.f4630g;
        int iL = fVar.l() - eVar.L.f4630g;
        d dVar4 = eVar.J;
        dVar4.f4632i = dVar.l(dVar4);
        d dVar5 = eVar.L;
        dVar5.f4632i = dVar.l(dVar5);
        dVar.e(eVar.J.f4632i, i6);
        dVar.e(eVar.L.f4632i, iL);
        if (eVar.f4645b0 > 0 || eVar.f4657h0 == 8) {
            d dVar6 = eVar.M;
            dVar6.f4632i = dVar.l(dVar6);
            dVar.e(eVar.M.f4632i, eVar.f4645b0 + i6);
        }
        eVar.f4670o = 2;
        eVar.f4643a0 = i6;
        int i7 = iL - i6;
        eVar.W = i7;
        int i8 = eVar.f4649d0;
        if (i7 < i8) {
            eVar.W = i8;
        }
    }

    public static final boolean b(int i3, int i4) {
        return (i3 & i4) == i4;
    }
}
