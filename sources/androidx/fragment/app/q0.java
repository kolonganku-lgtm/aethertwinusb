package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f1481a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s0 f1482b = new r0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s0 f1483c;

    public interface a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f1484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f1486c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n f1487d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1488e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f1489f;
    }

    static {
        s0 s0Var;
        try {
            s0Var = (s0) b1.d.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            s0Var = null;
        }
        f1483c = s0Var;
    }

    public static void a(ArrayList<View> arrayList, o.a<String, View> aVar, Collection<String> collection) {
        for (int i3 = aVar.f4451f - 1; i3 >= 0; i3--) {
            View viewS = aVar.s(i3);
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            if (collection.contains(viewS.getTransitionName())) {
                arrayList.add(viewS);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0057  */
    /* JADX WARN: Code duplicated, block: B:60:0x0077  */
    /* JADX WARN: Code duplicated, block: B:61:0x0079  */
    /* JADX WARN: Code duplicated, block: B:63:0x007f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0081  */
    /* JADX WARN: Code duplicated, block: B:69:0x008b  */
    public static void b(androidx.fragment.app.a aVar, j0.a aVar2, SparseArray<b> sparseArray, boolean z3, boolean z4) {
        int i3;
        boolean z5;
        boolean z6;
        View view;
        boolean z7;
        n nVar = aVar2.f1370b;
        if (nVar == null || (i3 = nVar.f1426z) == 0) {
            return;
        }
        int i4 = z3 ? f1481a[aVar2.f1369a] : aVar2.f1369a;
        boolean z8 = true;
        boolean z9 = false;
        if (i4 == 1) {
            if (z4 || nVar.f1414n || nVar.B) {
                z5 = false;
            } else {
                z5 = true;
            }
            z6 = false;
        } else if (i4 == 3) {
            if (z4 ? !nVar.f1414n || nVar.B : nVar.f1414n || (view = nVar.H) == null || view.getVisibility() != 0 || nVar.M < 0.0f) {
                z7 = false;
            } else {
                z7 = true;
            }
            z6 = z7;
            z5 = false;
            z9 = true;
            z8 = false;
        } else if (i4 == 4) {
            if (!z4 ? !(!nVar.f1414n || nVar.B) : nVar.L && nVar.f1414n && nVar.B) {
                z7 = false;
            } else {
                z7 = true;
            }
            z6 = z7;
            z5 = false;
            z9 = true;
            z8 = false;
        } else if (i4 == 5) {
            if (!z4) {
                z5 = nVar.B;
            } else if (nVar.L && !nVar.B && nVar.f1414n) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = false;
        } else if (i4 == 6) {
            if (z4) {
                z7 = false;
            } else {
                z7 = false;
            }
            z6 = z7;
            z5 = false;
            z9 = true;
            z8 = false;
        } else if (i4 != 7) {
            z5 = false;
            z8 = false;
            z6 = false;
        } else {
            if (z4) {
                z5 = true;
                z6 = false;
            }
            z5 = false;
            z6 = false;
        }
        b bVar = sparseArray.get(i3);
        if (z5) {
            if (bVar == null) {
                b bVar2 = new b();
                sparseArray.put(i3, bVar2);
                bVar = bVar2;
            }
            bVar.f1484a = nVar;
            bVar.f1485b = z3;
            bVar.f1486c = aVar;
        }
        if (!z4 && z8) {
            if (bVar != null && bVar.f1487d == nVar) {
                bVar.f1487d = null;
            }
            if (!aVar.f1368p) {
                b0 b0Var = aVar.f1219q;
                b0Var.f1242c.j(b0Var.h(nVar));
                b0Var.T(nVar, b0Var.f1255p);
            }
        }
        if (z6 && (bVar == null || bVar.f1487d == null)) {
            if (bVar == null) {
                b bVar3 = new b();
                sparseArray.put(i3, bVar3);
                bVar = bVar3;
            }
            bVar.f1487d = nVar;
            bVar.f1488e = z3;
            bVar.f1489f = aVar;
        }
        if (z4 || !z9 || bVar == null || bVar.f1484a != nVar) {
            return;
        }
        bVar.f1484a = null;
    }

    public static void c(n nVar, n nVar2, boolean z3, o.a<String, View> aVar, boolean z4) {
        if (z3) {
            nVar2.p();
        } else {
            nVar.p();
        }
    }

    public static boolean d(s0 s0Var, List<Object> list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!s0Var.e(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public static o.a<String, View> e(s0 s0Var, o.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        n nVar = bVar.f1484a;
        View view = nVar.H;
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        o.a<String, View> aVar2 = new o.a<>();
        s0Var.i(aVar2, view);
        androidx.fragment.app.a aVar3 = bVar.f1486c;
        if (bVar.f1485b) {
            nVar.s();
            arrayList = aVar3.f1366n;
        } else {
            nVar.p();
            arrayList = aVar3.f1367o;
        }
        if (arrayList != null) {
            o.g.k(aVar2, arrayList);
            o.g.k(aVar2, aVar.values());
        }
        m(aVar, aVar2);
        return aVar2;
    }

    public static o.a<String, View> f(s0 s0Var, o.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        n nVar = bVar.f1487d;
        o.a<String, View> aVar2 = new o.a<>();
        s0Var.i(aVar2, nVar.g0());
        androidx.fragment.app.a aVar3 = bVar.f1489f;
        if (bVar.f1488e) {
            nVar.p();
            arrayList = aVar3.f1367o;
        } else {
            nVar.s();
            arrayList = aVar3.f1366n;
        }
        if (arrayList != null) {
            o.g.k(aVar2, arrayList);
        }
        o.g.k(aVar, aVar2.keySet());
        return aVar2;
    }

    public static s0 g(n nVar, n nVar2) {
        ArrayList arrayList = new ArrayList();
        if (nVar != null) {
            nVar.r();
            Object objA = nVar.A();
            if (objA != null) {
                arrayList.add(objA);
            }
            Object objC = nVar.C();
            if (objC != null) {
                arrayList.add(objC);
            }
        }
        if (nVar2 != null) {
            nVar2.o();
            Object objY = nVar2.y();
            if (objY != null) {
                arrayList.add(objY);
            }
            nVar2.B();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        s0 s0Var = f1482b;
        if (d(s0Var, arrayList)) {
            return s0Var;
        }
        s0 s0Var2 = f1483c;
        if (s0Var2 == null || !d(s0Var2, arrayList)) {
            throw new IllegalArgumentException("Invalid Transition types");
        }
        return s0Var2;
    }

    public static ArrayList<View> h(s0 s0Var, Object obj, n nVar, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = nVar.H;
        if (view2 != null) {
            s0Var.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        s0Var.b(obj, arrayList2);
        return arrayList2;
    }

    public static Object i(s0 s0Var, n nVar, boolean z3) {
        Object objY = null;
        if (nVar == null) {
            return null;
        }
        if (z3) {
            objY = nVar.y();
        } else {
            nVar.o();
        }
        return s0Var.g(objY);
    }

    public static Object j(s0 s0Var, n nVar, boolean z3) {
        Object objA = null;
        if (nVar == null) {
            return null;
        }
        if (z3) {
            objA = nVar.A();
        } else {
            nVar.r();
        }
        return s0Var.g(objA);
    }

    public static View k(o.a<String, View> aVar, b bVar, Object obj, boolean z3) {
        ArrayList<String> arrayList;
        androidx.fragment.app.a aVar2 = bVar.f1486c;
        if (obj == null || aVar == null || (arrayList = aVar2.f1366n) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get(z3 ? aVar2.f1366n.get(0) : aVar2.f1367o.get(0));
    }

    public static Object l(s0 s0Var, n nVar, n nVar2, boolean z3) {
        Object objC;
        if (z3) {
            objC = nVar2.C();
        } else {
            nVar.B();
            objC = null;
        }
        return s0Var.y(s0Var.g(objC));
    }

    public static void m(o.a<String, String> aVar, o.a<String, View> aVar2) {
        int i3 = aVar.f4451f;
        while (true) {
            i3--;
            if (i3 < 0) {
                return;
            }
            if (!aVar2.containsKey(aVar.s(i3))) {
                aVar.q(i3);
            }
        }
    }

    public static void n(s0 s0Var, Object obj, Object obj2, o.a<String, View> aVar, boolean z3, androidx.fragment.app.a aVar2) {
        ArrayList<String> arrayList = aVar2.f1366n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = aVar.get(z3 ? aVar2.f1367o.get(0) : aVar2.f1366n.get(0));
        s0Var.t(obj, view);
        if (obj2 != null) {
            s0Var.t(obj2, view);
        }
    }

    public static void o(ArrayList<View> arrayList, int i3) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0373  */
    /* JADX WARN: Code duplicated, block: B:140:0x037d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0383  */
    /* JADX WARN: Code duplicated, block: B:145:0x038d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:163:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x020c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0230  */
    /* JADX WARN: Code duplicated, block: B:96:0x0232 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void p(Context context, v vVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i3, int i4, boolean z3, a aVar) {
        int i5;
        SparseArray sparseArray;
        ViewGroup viewGroup;
        ArrayList<View> arrayList3;
        ArrayList<View> arrayList4;
        Object obj;
        n nVar;
        ArrayList<View> arrayListH;
        Object objM;
        Object obj2;
        Object obj3;
        o.a aVar2;
        boolean z4;
        n nVar2;
        n nVar3;
        Rect rect;
        n nVar4;
        Object obj4;
        ArrayList<View> arrayListH2;
        ArrayList<View> arrayListH3;
        Object objM2;
        Object obj5;
        View view;
        Rect rect2;
        ArrayList<String> arrayList5;
        ArrayList<String> arrayList6;
        ArrayList<androidx.fragment.app.a> arrayList7 = arrayList;
        ArrayList<Boolean> arrayList8 = arrayList2;
        int i6 = i4;
        boolean z5 = z3;
        SparseArray sparseArray2 = new SparseArray();
        int i7 = i3;
        while (true) {
            i5 = 0;
            if (i7 >= i6) {
                break;
            }
            androidx.fragment.app.a aVar3 = arrayList7.get(i7);
            if (!arrayList8.get(i7).booleanValue()) {
                int size = aVar3.f1353a.size();
                for (int i8 = 0; i8 < size; i8++) {
                    b(aVar3, aVar3.f1353a.get(i8), sparseArray2, false, z5);
                }
            } else if (aVar3.f1219q.f1257r.g()) {
                for (int size2 = aVar3.f1353a.size() - 1; size2 >= 0; size2--) {
                    b(aVar3, aVar3.f1353a.get(size2), sparseArray2, true, z5);
                }
            }
            i7++;
        }
        if (sparseArray2.size() != 0) {
            View view2 = new View(context);
            int size3 = sparseArray2.size();
            int i9 = 0;
            while (i9 < size3) {
                int iKeyAt = sparseArray2.keyAt(i9);
                o.a aVar4 = new o.a();
                int i10 = i6 - 1;
                while (i10 >= i3) {
                    androidx.fragment.app.a aVar5 = arrayList7.get(i10);
                    if (aVar5.m(iKeyAt)) {
                        boolean zBooleanValue = arrayList8.get(i10).booleanValue();
                        ArrayList<String> arrayList9 = aVar5.f1366n;
                        if (arrayList9 != null) {
                            int size4 = arrayList9.size();
                            if (zBooleanValue) {
                                arrayList5 = aVar5.f1366n;
                                arrayList6 = aVar5.f1367o;
                            } else {
                                ArrayList<String> arrayList10 = aVar5.f1366n;
                                arrayList5 = aVar5.f1367o;
                                arrayList6 = arrayList10;
                            }
                            while (i5 < size4) {
                                String str = arrayList6.get(i5);
                                String str2 = arrayList5.get(i5);
                                String str3 = (String) aVar4.remove(str2);
                                if (str3 != null) {
                                    aVar4.put(str, str3);
                                } else {
                                    aVar4.put(str, str2);
                                }
                                i5++;
                            }
                        }
                    }
                    i10--;
                    arrayList7 = arrayList;
                    arrayList8 = arrayList2;
                    i5 = 0;
                }
                b bVar = (b) sparseArray2.valueAt(i9);
                if (!vVar.g() || (viewGroup = (ViewGroup) vVar.c(iKeyAt)) == null) {
                    sparseArray = sparseArray2;
                    i9 = i9;
                    size3 = size3;
                } else {
                    if (z5) {
                        n nVar5 = bVar.f1484a;
                        n nVar6 = bVar.f1487d;
                        s0 s0VarG = g(nVar6, nVar5);
                        if (s0VarG == null) {
                            sparseArray = sparseArray2;
                            i9 = i9;
                            size3 = size3;
                        } else {
                            boolean z6 = bVar.f1485b;
                            boolean z7 = bVar.f1488e;
                            ArrayList<View> arrayList11 = new ArrayList<>();
                            ArrayList<View> arrayList12 = new ArrayList<>();
                            Object objI = i(s0VarG, nVar5, z6);
                            Object objJ = j(s0VarG, nVar6, z7);
                            n nVar7 = bVar.f1484a;
                            sparseArray = sparseArray2;
                            n nVar8 = bVar.f1487d;
                            if (nVar7 != null) {
                                nVar7.g0().setVisibility(0);
                            }
                            if (nVar7 == null || nVar8 == null) {
                                nVar4 = nVar5;
                                size3 = size3;
                            } else {
                                boolean z8 = bVar.f1485b;
                                Object objL = aVar4.isEmpty() ? null : l(s0VarG, nVar7, nVar8, z8);
                                o.a<String, View> aVarF = f(s0VarG, aVar4, objL, bVar);
                                nVar4 = nVar5;
                                o.a<String, View> aVarE = e(s0VarG, aVar4, objL, bVar);
                                if (aVar4.isEmpty()) {
                                    if (aVarF != null) {
                                        aVarF.clear();
                                    }
                                    if (aVarE != null) {
                                        aVarE.clear();
                                    }
                                    obj5 = null;
                                } else {
                                    a(arrayList12, aVarF, aVar4.keySet());
                                    a(arrayList11, aVarE, aVar4.values());
                                    obj5 = objL;
                                }
                                if (objI != null || objJ != null || obj5 != null) {
                                    aVar4 = aVar4;
                                    c(nVar7, nVar8, z8, aVarF, true);
                                    if (obj5 != null) {
                                        arrayList11.add(view2);
                                        s0VarG.w(obj5, view2, arrayList12);
                                        n(s0VarG, obj5, objJ, aVarF, bVar.f1488e, bVar.f1489f);
                                        Rect rect3 = new Rect();
                                        View viewK = k(aVarE, bVar, objI, z8);
                                        if (viewK != null) {
                                            s0VarG.s(objI, rect3);
                                        }
                                        view = viewK;
                                        rect2 = rect3;
                                    } else {
                                        view = null;
                                        rect2 = null;
                                    }
                                    i0.n.a(viewGroup, new o0(nVar7, nVar8, z8, aVarE, view, s0VarG, rect2));
                                    obj4 = obj5;
                                }
                                if (objI == null || obj4 != null || objJ != null) {
                                    arrayListH2 = h(s0VarG, objJ, nVar6, arrayList12, view2);
                                    arrayListH3 = h(s0VarG, objI, nVar4, arrayList11, view2);
                                    o(arrayListH3, 4);
                                    objM2 = s0VarG.m(objJ, objI, obj4);
                                    if (nVar6 != null && arrayListH2 != null && (arrayListH2.size() > 0 || arrayList12.size() > 0)) {
                                        e0.a aVar6 = new e0.a();
                                        b0.d dVar = (b0.d) aVar;
                                        dVar.b(nVar6, aVar6);
                                        s0VarG.u(nVar6, objM2, aVar6, new k0(dVar, nVar6, aVar6));
                                    }
                                    if (objM2 != null) {
                                        if (nVar6 != null && objJ != null && nVar6.f1414n && nVar6.B && nVar6.L) {
                                            nVar6.m0(true);
                                            s0VarG.q(objJ, nVar6.H, arrayListH2);
                                            i0.n.a(nVar6.G, new l0(arrayListH2));
                                        }
                                        ArrayList<String> arrayListN = s0VarG.n(arrayList11);
                                        s0VarG.r(objM2, objI, arrayListH3, objJ, arrayListH2, obj4, arrayList11);
                                        s0VarG.c(viewGroup, objM2);
                                        s0VarG.v(viewGroup, arrayList12, arrayList11, arrayListN, aVar4);
                                        o(arrayListH3, 0);
                                        s0VarG.x(obj4, arrayList12, arrayList11);
                                    }
                                }
                            }
                            obj4 = null;
                            if (objI == null) {
                                arrayListH2 = h(s0VarG, objJ, nVar6, arrayList12, view2);
                                arrayListH3 = h(s0VarG, objI, nVar4, arrayList11, view2);
                                o(arrayListH3, 4);
                                objM2 = s0VarG.m(objJ, objI, obj4);
                                if (nVar6 != null) {
                                    e0.a aVar7 = new e0.a();
                                    b0.d dVar2 = (b0.d) aVar;
                                    dVar2.b(nVar6, aVar7);
                                    s0VarG.u(nVar6, objM2, aVar7, new k0(dVar2, nVar6, aVar7));
                                }
                                if (objM2 != null) {
                                    if (nVar6 != null) {
                                        nVar6.m0(true);
                                        s0VarG.q(objJ, nVar6.H, arrayListH2);
                                        i0.n.a(nVar6.G, new l0(arrayListH2));
                                    }
                                    ArrayList<String> arrayListN2 = s0VarG.n(arrayList11);
                                    s0VarG.r(objM2, objI, arrayListH3, objJ, arrayListH2, obj4, arrayList11);
                                    s0VarG.c(viewGroup, objM2);
                                    s0VarG.v(viewGroup, arrayList12, arrayList11, arrayListN2, aVar4);
                                    o(arrayListH3, 0);
                                    s0VarG.x(obj4, arrayList12, arrayList11);
                                }
                            } else {
                                arrayListH2 = h(s0VarG, objJ, nVar6, arrayList12, view2);
                                arrayListH3 = h(s0VarG, objI, nVar4, arrayList11, view2);
                                o(arrayListH3, 4);
                                objM2 = s0VarG.m(objJ, objI, obj4);
                                if (nVar6 != null) {
                                    e0.a aVar8 = new e0.a();
                                    b0.d dVar3 = (b0.d) aVar;
                                    dVar3.b(nVar6, aVar8);
                                    s0VarG.u(nVar6, objM2, aVar8, new k0(dVar3, nVar6, aVar8));
                                }
                                if (objM2 != null) {
                                    if (nVar6 != null) {
                                        nVar6.m0(true);
                                        s0VarG.q(objJ, nVar6.H, arrayListH2);
                                        i0.n.a(nVar6.G, new l0(arrayListH2));
                                    }
                                    ArrayList<String> arrayListN3 = s0VarG.n(arrayList11);
                                    s0VarG.r(objM2, objI, arrayListH3, objJ, arrayListH2, obj4, arrayList11);
                                    s0VarG.c(viewGroup, objM2);
                                    s0VarG.v(viewGroup, arrayList12, arrayList11, arrayListN3, aVar4);
                                    o(arrayListH3, 0);
                                    s0VarG.x(obj4, arrayList12, arrayList11);
                                }
                            }
                        }
                    } else {
                        sparseArray = sparseArray2;
                        o.a aVar9 = aVar4;
                        i9 = i9;
                        size3 = size3;
                        n nVar9 = bVar.f1484a;
                        n nVar10 = bVar.f1487d;
                        s0 s0VarG2 = g(nVar10, nVar9);
                        if (s0VarG2 != null) {
                            boolean z9 = bVar.f1485b;
                            boolean z10 = bVar.f1488e;
                            Object objI2 = i(s0VarG2, nVar9, z9);
                            Object objJ2 = j(s0VarG2, nVar10, z10);
                            ArrayList<View> arrayList13 = new ArrayList<>();
                            ArrayList<View> arrayList14 = new ArrayList<>();
                            n nVar11 = bVar.f1484a;
                            n nVar12 = bVar.f1487d;
                            if (nVar11 != null && nVar12 != null) {
                                boolean z11 = bVar.f1485b;
                                Object objL2 = aVar9.isEmpty() ? null : l(s0VarG2, nVar11, nVar12, z11);
                                o.a<String, View> aVarF2 = f(s0VarG2, aVar9, objL2, bVar);
                                if (aVar9.isEmpty()) {
                                    obj2 = null;
                                } else {
                                    arrayList13.addAll(aVarF2.values());
                                    obj2 = objL2;
                                }
                                if (objI2 == null && objJ2 == null && obj2 == null) {
                                    aVar9 = aVar9;
                                } else {
                                    nVar9 = nVar9;
                                    c(nVar11, nVar12, z11, aVarF2, true);
                                    if (obj2 != null) {
                                        rect = new Rect();
                                        s0VarG2.w(obj2, view2, arrayList13);
                                        obj3 = obj2;
                                        aVar2 = aVar9;
                                        z4 = z11;
                                        nVar2 = nVar12;
                                        nVar3 = nVar11;
                                        arrayList4 = arrayList14;
                                        n(s0VarG2, obj3, objJ2, aVarF2, bVar.f1488e, bVar.f1489f);
                                        if (objI2 != null) {
                                            s0VarG2.s(objI2, rect);
                                        }
                                    } else {
                                        obj3 = obj2;
                                        aVar2 = aVar9;
                                        z4 = z11;
                                        nVar2 = nVar12;
                                        nVar3 = nVar11;
                                        arrayList4 = arrayList14;
                                        rect = null;
                                    }
                                    aVar9 = aVar2;
                                    arrayList3 = arrayList13;
                                    nVar10 = nVar10;
                                    i0.n.a(viewGroup, new p0(s0VarG2, aVar2, obj3, bVar, arrayList4, view2, nVar3, nVar2, z4, arrayList3, objI2, rect));
                                    obj = obj3;
                                }
                                if (objI2 == null || obj != null || objJ2 != null) {
                                    ArrayList<View> arrayList15 = arrayList3;
                                    nVar = nVar10;
                                    arrayListH = h(s0VarG2, objJ2, nVar, arrayList15, view2);
                                    if (arrayListH != null || arrayListH.isEmpty()) {
                                        objJ2 = null;
                                    }
                                    s0VarG2.a(objI2, view2);
                                    objM = s0VarG2.m(objJ2, objI2, obj);
                                    if (nVar != null && arrayListH != null && (arrayListH.size() > 0 || arrayList15.size() > 0)) {
                                        e0.a aVar10 = new e0.a();
                                        b0.d dVar4 = (b0.d) aVar;
                                        dVar4.b(nVar, aVar10);
                                        s0VarG2.u(nVar, objM, aVar10, new m0(dVar4, nVar, aVar10));
                                    }
                                    if (objM != null) {
                                        ArrayList<View> arrayList16 = new ArrayList<>();
                                        s0VarG2.r(objM, objI2, arrayList16, objJ2, arrayListH, obj, arrayList4);
                                        i0.n.a(viewGroup, new n0(objI2, s0VarG2, view2, nVar9, arrayList4, arrayList16, arrayListH, objJ2));
                                        ArrayList<View> arrayList17 = arrayList4;
                                        o.a aVar11 = aVar9;
                                        i0.n.a(viewGroup, new t0(s0VarG2, arrayList17, aVar11));
                                        s0VarG2.c(viewGroup, objM);
                                        i0.n.a(viewGroup, new u0(s0VarG2, arrayList17, aVar11));
                                    }
                                }
                            }
                            arrayList4 = arrayList14;
                            arrayList3 = arrayList13;
                            obj = null;
                            if (objI2 == null) {
                                ArrayList<View> arrayList18 = arrayList3;
                                nVar = nVar10;
                                arrayListH = h(s0VarG2, objJ2, nVar, arrayList18, view2);
                                if (arrayListH != null) {
                                    objJ2 = null;
                                } else {
                                    objJ2 = null;
                                }
                                s0VarG2.a(objI2, view2);
                                objM = s0VarG2.m(objJ2, objI2, obj);
                                if (nVar != null) {
                                    e0.a aVar12 = new e0.a();
                                    b0.d dVar5 = (b0.d) aVar;
                                    dVar5.b(nVar, aVar12);
                                    s0VarG2.u(nVar, objM, aVar12, new m0(dVar5, nVar, aVar12));
                                }
                                if (objM != null) {
                                    ArrayList<View> arrayList19 = new ArrayList<>();
                                    s0VarG2.r(objM, objI2, arrayList19, objJ2, arrayListH, obj, arrayList4);
                                    i0.n.a(viewGroup, new n0(objI2, s0VarG2, view2, nVar9, arrayList4, arrayList19, arrayListH, objJ2));
                                    ArrayList<View> arrayList110 = arrayList4;
                                    o.a aVar13 = aVar9;
                                    i0.n.a(viewGroup, new t0(s0VarG2, arrayList110, aVar13));
                                    s0VarG2.c(viewGroup, objM);
                                    i0.n.a(viewGroup, new u0(s0VarG2, arrayList110, aVar13));
                                }
                            } else {
                                ArrayList<View> arrayList111 = arrayList3;
                                nVar = nVar10;
                                arrayListH = h(s0VarG2, objJ2, nVar, arrayList111, view2);
                                if (arrayListH != null) {
                                    objJ2 = null;
                                } else {
                                    objJ2 = null;
                                }
                                s0VarG2.a(objI2, view2);
                                objM = s0VarG2.m(objJ2, objI2, obj);
                                if (nVar != null) {
                                    e0.a aVar14 = new e0.a();
                                    b0.d dVar6 = (b0.d) aVar;
                                    dVar6.b(nVar, aVar14);
                                    s0VarG2.u(nVar, objM, aVar14, new m0(dVar6, nVar, aVar14));
                                }
                                if (objM != null) {
                                    ArrayList<View> arrayList112 = new ArrayList<>();
                                    s0VarG2.r(objM, objI2, arrayList112, objJ2, arrayListH, obj, arrayList4);
                                    i0.n.a(viewGroup, new n0(objI2, s0VarG2, view2, nVar9, arrayList4, arrayList112, arrayListH, objJ2));
                                    ArrayList<View> arrayList113 = arrayList4;
                                    o.a aVar15 = aVar9;
                                    i0.n.a(viewGroup, new t0(s0VarG2, arrayList113, aVar15));
                                    s0VarG2.c(viewGroup, objM);
                                    i0.n.a(viewGroup, new u0(s0VarG2, arrayList113, aVar15));
                                }
                            }
                        }
                    }
                    i9 = i9;
                    size3 = size3;
                }
                i9++;
                arrayList7 = arrayList;
                arrayList8 = arrayList2;
                i6 = i4;
                z5 = z3;
                size3 = size3;
                sparseArray2 = sparseArray;
                i5 = 0;
            }
        }
    }
}
