package s;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public static p a(r.e eVar, int i3, ArrayList<p> arrayList, p pVar) {
        int i4;
        int i5 = i3 == 0 ? eVar.f4671o0 : eVar.f4673p0;
        if (i5 != -1 && (pVar == null || i5 != pVar.f4803b)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                p pVar2 = arrayList.get(i6);
                if (pVar2.f4803b == i5) {
                    if (pVar != null) {
                        pVar.d(i3, pVar2);
                        arrayList.remove(pVar);
                    }
                    pVar = pVar2;
                    break;
                }
            }
        } else if (i5 != -1) {
            return pVar;
        }
        if (pVar == null) {
            if (eVar instanceof r.i) {
                r.i iVar = (r.i) eVar;
                int i7 = 0;
                while (true) {
                    if (i7 >= iVar.f4700r0) {
                        i4 = -1;
                        break;
                    }
                    r.e eVar2 = iVar.f4699q0[i7];
                    if ((i3 == 0 && (i4 = eVar2.f4671o0) != -1) || (i3 == 1 && (i4 = eVar2.f4673p0) != -1)) {
                        break;
                    }
                    i7++;
                }
                if (i4 != -1) {
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        p pVar3 = arrayList.get(i8);
                        if (pVar3.f4803b == i4) {
                            pVar = pVar3;
                            break;
                        }
                    }
                }
            }
            if (pVar == null) {
                pVar = new p(i3);
            }
            arrayList.add(pVar);
        }
        if (pVar.a(eVar)) {
            if (eVar instanceof r.g) {
                r.g gVar = (r.g) eVar;
                gVar.f4696t0.b(gVar.f4697u0 == 0 ? 1 : 0, arrayList, pVar);
            }
            if (i3 == 0) {
                eVar.f4671o0 = pVar.f4803b;
                eVar.I.b(i3, arrayList, pVar);
                eVar.K.b(i3, arrayList, pVar);
            } else {
                eVar.f4673p0 = pVar.f4803b;
                eVar.J.b(i3, arrayList, pVar);
                eVar.M.b(i3, arrayList, pVar);
                eVar.L.b(i3, arrayList, pVar);
            }
            eVar.P.b(i3, arrayList, pVar);
        }
        return pVar;
    }

    public static p b(ArrayList<p> arrayList, int i3) {
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            p pVar = arrayList.get(i4);
            if (i3 == pVar.f4803b) {
                return pVar;
            }
        }
        return null;
    }

    public static boolean c(int i3, int i4, int i5, int i6) {
        return (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2)) || (i6 == 1 || i6 == 2 || (i6 == 4 && i4 != 2));
    }
}
