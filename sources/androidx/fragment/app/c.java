package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c extends x0 {

    public class a implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ List f1283d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ x0.d f1284e;

        public a(List list, x0.d dVar) {
            this.f1283d = list;
            this.f1284e = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1283d.contains(this.f1284e)) {
                this.f1283d.remove(this.f1284e);
                c cVar = c.this;
                x0.d dVar = this.f1284e;
                Objects.requireNonNull(cVar);
                dVar.f1546a.a(dVar.f1548c.H);
            }
        }
    }

    public static class b extends C0013c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public u.a f1288e;

        public b(x0.d dVar, e0.a aVar, boolean z3) {
            super(dVar, aVar);
            this.f1287d = false;
            this.f1286c = z3;
        }

        public u.a c(Context context) {
            if (this.f1287d) {
                return this.f1288e;
            }
            x0.d dVar = this.f1289a;
            u.a aVarA = u.a(context, dVar.f1548c, dVar.f1546a == x0.d.c.VISIBLE, this.f1286c);
            this.f1288e = aVarA;
            this.f1287d = true;
            return aVarA;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    public static class C0013c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x0.d f1289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e0.a f1290b;

        public C0013c(x0.d dVar, e0.a aVar) {
            this.f1289a = dVar;
            this.f1290b = aVar;
        }

        public void a() {
            x0.d dVar = this.f1289a;
            if (dVar.f1550e.remove(this.f1290b) && dVar.f1550e.isEmpty()) {
                dVar.b();
            }
        }

        public boolean b() {
            x0.d.c cVar;
            x0.d.c cVarC = x0.d.c.c(this.f1289a.f1548c.H);
            x0.d.c cVar2 = this.f1289a.f1546a;
            return cVarC == cVar2 || !(cVarC == (cVar = x0.d.c.VISIBLE) || cVar2 == cVar);
        }
    }

    public static class d extends C0013c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f1291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f1292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f1293e;

        public d(x0.d dVar, e0.a aVar, boolean z3, boolean z4) {
            Object objA;
            Object objY;
            super(dVar, aVar);
            if (dVar.f1546a == x0.d.c.VISIBLE) {
                if (z3) {
                    objY = dVar.f1548c.y();
                } else {
                    dVar.f1548c.o();
                    objY = null;
                }
                this.f1291c = objY;
                if (z3) {
                    n.b bVar = dVar.f1548c.K;
                } else {
                    n.b bVar2 = dVar.f1548c.K;
                }
                this.f1292d = true;
            } else {
                if (z3) {
                    objA = dVar.f1548c.A();
                } else {
                    dVar.f1548c.r();
                    objA = null;
                }
                this.f1291c = objA;
                this.f1292d = true;
            }
            if (!z4) {
                this.f1293e = null;
            } else if (z3) {
                this.f1293e = dVar.f1548c.C();
            } else {
                dVar.f1548c.B();
                this.f1293e = null;
            }
        }

        public final s0 c(Object obj) {
            if (obj == null) {
                return null;
            }
            s0 s0Var = q0.f1482b;
            if (obj instanceof Transition) {
                return s0Var;
            }
            s0 s0Var2 = q0.f1483c;
            if (s0Var2 != null && s0Var2.e(obj)) {
                return s0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f1289a.f1548c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    public c(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.x0
    public void b(List<x0.d> list, boolean z3) {
        ArrayList arrayList;
        HashMap map;
        x0.d.c cVar;
        String str;
        boolean z4;
        boolean z5;
        String str2;
        x0.d dVar;
        Object obj;
        x0.d.c cVar2;
        x0.d.c cVar3;
        View view;
        Object objM;
        Object obj2;
        x0.d dVar2;
        ArrayList<View> arrayList2;
        x0.d.c cVar4;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashMap map2;
        View view2;
        ArrayList<View> arrayList5;
        s0 s0Var;
        Rect rect;
        ArrayList<String> arrayList6;
        ArrayList<String> arrayList7;
        ArrayList<String> arrayList8;
        ArrayList<String> arrayList9;
        int i3;
        View view3;
        boolean z6;
        boolean z7 = z3;
        x0.d.c cVar5 = x0.d.c.GONE;
        x0.d.c cVar6 = x0.d.c.VISIBLE;
        x0.d dVar3 = null;
        x0.d dVar4 = null;
        for (x0.d dVar5 : list) {
            x0.d.c cVarC = x0.d.c.c(dVar5.f1548c.H);
            int iOrdinal = dVar5.f1546a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 || iOrdinal == 3) {
                    }
                } else if (cVarC != cVar6) {
                    dVar4 = dVar5;
                }
            }
            if (cVarC == cVar6 && dVar3 == null) {
                dVar3 = dVar5;
            }
        }
        ArrayList<b> arrayList10 = new ArrayList();
        ArrayList<d> arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList(list);
        Iterator<x0.d> it = list.iterator();
        while (it.hasNext()) {
            x0.d next = it.next();
            e0.a aVar = new e0.a();
            next.d();
            next.f1550e.add(aVar);
            arrayList10.add(new b(next, aVar, z7));
            e0.a aVar2 = new e0.a();
            next.d();
            next.f1550e.add(aVar2);
            arrayList11.add(new d(next, aVar2, z7, !z7 ? next != dVar4 : next != dVar3));
            next.f1549d.add(new a(arrayList12, next));
        }
        HashMap map3 = new HashMap();
        s0 s0Var2 = null;
        for (d dVar6 : arrayList11) {
            if (!dVar6.b()) {
                s0 s0VarC = dVar6.c(dVar6.f1291c);
                s0 s0VarC2 = dVar6.c(dVar6.f1293e);
                if (s0VarC != null && s0VarC2 != null && s0VarC != s0VarC2) {
                    StringBuilder sbA = android.support.v4.media.b.a("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    sbA.append(dVar6.f1289a.f1548c);
                    sbA.append(" returned Transition ");
                    sbA.append(dVar6.f1291c);
                    sbA.append(" which uses a different Transition  type than its shared element transition ");
                    sbA.append(dVar6.f1293e);
                    throw new IllegalArgumentException(sbA.toString());
                }
                if (s0VarC == null) {
                    s0VarC = s0VarC2;
                }
                if (s0Var2 == null) {
                    s0Var2 = s0VarC;
                } else if (s0VarC != null && s0Var2 != s0VarC) {
                    StringBuilder sbA2 = android.support.v4.media.b.a("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    sbA2.append(dVar6.f1289a.f1548c);
                    sbA2.append(" returned Transition ");
                    sbA2.append(dVar6.f1291c);
                    sbA2.append(" which uses a different Transition  type than other Fragments.");
                    throw new IllegalArgumentException(sbA2.toString());
                }
            }
        }
        if (s0Var2 == null) {
            for (d dVar7 : arrayList11) {
                map3.put(dVar7.f1289a, Boolean.FALSE);
                dVar7.a();
            }
            z4 = false;
            z5 = true;
            str = "FragmentManager";
            cVar = cVar5;
            arrayList = arrayList12;
            map = map3;
        } else {
            View view4 = new View(this.f1536a.getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList13 = new ArrayList<>();
            ArrayList<View> arrayList14 = new ArrayList<>();
            o.a aVar3 = new o.a();
            Iterator it2 = arrayList11.iterator();
            Rect rect3 = rect2;
            Object obj3 = null;
            View view5 = null;
            boolean z8 = false;
            View view6 = view4;
            String str3 = "FragmentManager";
            x0.d dVar8 = dVar3;
            x0.d dVar9 = dVar4;
            while (it2.hasNext()) {
                x0.d.c cVar7 = cVar6;
                Object obj4 = ((d) it2.next()).f1293e;
                if (!(obj4 != null) || dVar8 == null || dVar9 == null) {
                    arrayList2 = arrayList14;
                    cVar4 = cVar5;
                    arrayList3 = arrayList11;
                    arrayList4 = arrayList12;
                    map2 = map3;
                    view2 = view6;
                    arrayList5 = arrayList13;
                    s0Var = s0Var2;
                    rect = rect3;
                } else {
                    Object objY = s0Var2.y(s0Var2.g(obj4));
                    n.b bVar = dVar9.f1548c.K;
                    if (bVar == null || (arrayList6 = bVar.f1436i) == null) {
                        arrayList6 = new ArrayList<>();
                    }
                    s0 s0Var3 = s0Var2;
                    n.b bVar2 = dVar8.f1548c.K;
                    if (bVar2 == null || (arrayList7 = bVar2.f1436i) == null) {
                        arrayList7 = new ArrayList<>();
                    }
                    arrayList4 = arrayList12;
                    n.b bVar3 = dVar8.f1548c.K;
                    if (bVar3 == null || (arrayList8 = bVar3.f1437j) == null) {
                        arrayList8 = new ArrayList<>();
                    }
                    cVar4 = cVar5;
                    arrayList3 = arrayList11;
                    int i4 = 0;
                    while (i4 < arrayList8.size()) {
                        int iIndexOf = arrayList6.indexOf(arrayList8.get(i4));
                        ArrayList<String> arrayList15 = arrayList8;
                        if (iIndexOf != -1) {
                            arrayList6.set(iIndexOf, arrayList7.get(i4));
                        }
                        i4++;
                        arrayList8 = arrayList15;
                    }
                    n.b bVar4 = dVar9.f1548c.K;
                    if (bVar4 == null || (arrayList9 = bVar4.f1437j) == null) {
                        arrayList9 = new ArrayList<>();
                    }
                    ArrayList<String> arrayList16 = arrayList9;
                    if (z7) {
                        dVar8.f1548c.p();
                        dVar9.f1548c.s();
                    } else {
                        dVar8.f1548c.s();
                        dVar9.f1548c.p();
                    }
                    int i5 = 0;
                    for (int size = arrayList6.size(); i5 < size; size = size) {
                        aVar3.put(arrayList6.get(i5), arrayList16.get(i5));
                        i5++;
                    }
                    o.a<String, View> aVar4 = new o.a<>();
                    k(aVar4, dVar8.f1548c.H);
                    o.g.k(aVar4, arrayList6);
                    o.g.k(aVar3, aVar4.keySet());
                    o.a<String, View> aVar5 = new o.a<>();
                    k(aVar5, dVar9.f1548c.H);
                    o.g.k(aVar5, arrayList16);
                    o.g.k(aVar5, aVar3.values());
                    q0.m(aVar3, aVar5);
                    l(aVar4, aVar3.keySet());
                    l(aVar5, aVar3.values());
                    if (aVar3.isEmpty()) {
                        arrayList13.clear();
                        arrayList14.clear();
                        obj3 = null;
                        rect = rect3;
                        arrayList2 = arrayList14;
                        map2 = map3;
                        view2 = view6;
                        s0Var = s0Var3;
                        arrayList5 = arrayList13;
                    } else {
                        q0.c(dVar9.f1548c, dVar8.f1548c, z7, aVar4, true);
                        arrayList2 = arrayList14;
                        arrayList5 = arrayList13;
                        HashMap map4 = map3;
                        Rect rect4 = rect3;
                        ArrayList<String> arrayList17 = arrayList6;
                        x0.d dVar10 = dVar4;
                        View view7 = view6;
                        x0.d dVar11 = dVar3;
                        s0Var = s0Var3;
                        i0.n.a(this.f1536a, new h(this, dVar4, dVar3, z3, aVar5));
                        arrayList5.addAll(aVar4.values());
                        if (arrayList17.isEmpty()) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            View view8 = (View) aVar4.get(arrayList17.get(0));
                            s0Var.t(objY, view8);
                            view5 = view8;
                        }
                        arrayList2.addAll(aVar5.values());
                        if (arrayList16.isEmpty() || (view3 = (View) aVar5.get(arrayList16.get(i3))) == null) {
                            rect = rect4;
                        } else {
                            rect = rect4;
                            i0.n.a(this.f1536a, new i(this, s0Var, view3, rect));
                            z8 = true;
                        }
                        view2 = view7;
                        s0Var.w(objY, view2, arrayList5);
                        s0Var.r(objY, null, null, null, null, objY, arrayList2);
                        Boolean bool = Boolean.TRUE;
                        map2 = map4;
                        dVar3 = dVar11;
                        map2.put(dVar3, bool);
                        dVar4 = dVar10;
                        map2.put(dVar4, bool);
                        obj3 = objY;
                        dVar8 = dVar3;
                        dVar9 = dVar4;
                    }
                }
                view6 = view2;
                rect3 = rect;
                arrayList14 = arrayList2;
                arrayList13 = arrayList5;
                s0Var2 = s0Var;
                cVar6 = cVar7;
                arrayList12 = arrayList4;
                arrayList11 = arrayList3;
                aVar3 = aVar3;
                str3 = str3;
                z7 = z3;
                map3 = map2;
                cVar5 = cVar4;
            }
            ArrayList<View> arrayList18 = arrayList14;
            x0.d.c cVar8 = cVar5;
            x0.d.c cVar9 = cVar6;
            o.a aVar6 = aVar3;
            ArrayList arrayList19 = arrayList11;
            arrayList = arrayList12;
            map = map3;
            View view9 = view6;
            String str4 = str3;
            ArrayList<View> arrayList20 = arrayList13;
            s0 s0Var4 = s0Var2;
            Rect rect5 = rect3;
            ArrayList arrayList21 = new ArrayList();
            Iterator it3 = arrayList19.iterator();
            Object obj5 = null;
            Object objM2 = null;
            while (it3.hasNext()) {
                d dVar12 = (d) it3.next();
                if (dVar12.b()) {
                    dVar = dVar4;
                    map.put(dVar12.f1289a, Boolean.FALSE);
                    dVar12.a();
                    view9 = view9;
                    obj = obj3;
                    dVar2 = dVar9;
                    obj2 = obj5;
                    view = view5;
                    cVar3 = cVar9;
                    cVar2 = cVar8;
                } else {
                    dVar = dVar4;
                    Object objG = s0Var4.g(dVar12.f1291c);
                    x0.d dVar13 = dVar12.f1289a;
                    boolean z9 = obj3 != null && (dVar13 == dVar8 || dVar13 == dVar9);
                    if (objG == null) {
                        if (!z9) {
                            map.put(dVar13, Boolean.FALSE);
                            dVar12.a();
                        }
                        view9 = view9;
                        obj = obj3;
                        objM = obj5;
                        view = view5;
                        cVar3 = cVar9;
                        cVar2 = cVar8;
                    } else {
                        obj = obj3;
                        ArrayList<View> arrayList22 = new ArrayList<>();
                        Object obj6 = obj5;
                        j(arrayList22, dVar13.f1548c.H);
                        if (z9) {
                            if (dVar13 == dVar8) {
                                arrayList22.removeAll(arrayList20);
                            } else {
                                arrayList22.removeAll(arrayList18);
                            }
                        }
                        if (arrayList22.isEmpty()) {
                            s0Var4.a(objG, view9);
                            cVar2 = cVar8;
                        } else {
                            s0Var4.b(objG, arrayList22);
                            s0Var4.r(objG, objG, arrayList22, null, null, null, null);
                            cVar2 = cVar8;
                            if (dVar13.f1546a == cVar2) {
                                arrayList.remove(dVar13);
                                ArrayList<View> arrayList23 = new ArrayList<>(arrayList22);
                                arrayList23.remove(dVar13.f1548c.H);
                                s0Var4.q(objG, dVar13.f1548c.H, arrayList23);
                                i0.n.a(this.f1536a, new j(this, arrayList22));
                            }
                        }
                        cVar3 = cVar9;
                        if (dVar13.f1546a == cVar3) {
                            arrayList21.addAll(arrayList22);
                            if (z8) {
                                s0Var4.s(objG, rect5);
                            }
                            view = view5;
                        } else {
                            view = view5;
                            s0Var4.t(objG, view);
                        }
                        map.put(dVar13, Boolean.TRUE);
                        if (dVar12.f1292d) {
                            objM2 = s0Var4.m(objM2, objG, null);
                            objM = obj6;
                        } else {
                            objM = s0Var4.m(obj6, objG, null);
                        }
                    }
                    obj2 = objM;
                    dVar2 = dVar;
                }
                it3 = it3;
                view5 = view;
                cVar9 = cVar3;
                cVar8 = cVar2;
                dVar4 = dVar;
                view9 = view9;
                dVar9 = dVar2;
                obj5 = obj2;
                obj3 = obj;
            }
            Object obj7 = obj3;
            x0.d dVar14 = dVar4;
            Object obj8 = obj5;
            cVar = cVar8;
            Object objL = s0Var4.l(objM2, obj8, obj7);
            Iterator it4 = arrayList19.iterator();
            while (it4.hasNext()) {
                d dVar15 = (d) it4.next();
                if (!dVar15.b()) {
                    Object obj9 = dVar15.f1291c;
                    x0.d dVar16 = dVar15.f1289a;
                    x0.d dVar17 = dVar14;
                    boolean z10 = obj7 != null && (dVar16 == dVar8 || dVar16 == dVar17);
                    if (obj9 != null || z10) {
                        ViewGroup viewGroup = this.f1536a;
                        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                        if (viewGroup.isLaidOut()) {
                            s0Var4.u(dVar15.f1289a.f1548c, objL, dVar15.f1290b, new k(this, dVar15));
                            it4 = it4;
                        } else {
                            if (b0.N(2)) {
                                StringBuilder sbA3 = android.support.v4.media.b.a("SpecialEffectsController: Container ");
                                sbA3.append(this.f1536a);
                                sbA3.append(" has not been laid out. Completing operation ");
                                sbA3.append(dVar16);
                                str2 = str4;
                                Log.v(str2, sbA3.toString());
                            } else {
                                str2 = str4;
                            }
                            dVar15.a();
                        }
                        dVar14 = dVar17;
                    } else {
                        str2 = str4;
                    }
                    str4 = str2;
                    dVar14 = dVar17;
                }
            }
            str = str4;
            ViewGroup viewGroup2 = this.f1536a;
            WeakHashMap<View, i0.r> weakHashMap2 = i0.o.f4062a;
            if (viewGroup2.isLaidOut()) {
                q0.o(arrayList21, 4);
                ArrayList<String> arrayListN = s0Var4.n(arrayList18);
                s0Var4.c(this.f1536a, objL);
                s0Var4.v(this.f1536a, arrayList20, arrayList18, arrayListN, aVar6);
                z4 = false;
                q0.o(arrayList21, 0);
                s0Var4.x(obj7, arrayList20, arrayList18);
            } else {
                z4 = false;
            }
            z5 = true;
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        ViewGroup viewGroup3 = this.f1536a;
        Context context = viewGroup3.getContext();
        ArrayList<b> arrayList24 = new ArrayList();
        boolean z11 = z4;
        for (b bVar5 : arrayList10) {
            if (bVar5.b()) {
                bVar5.a();
            } else {
                u.a aVarC = bVar5.c(context);
                if (aVarC == null) {
                    bVar5.a();
                } else {
                    Animator animator = aVarC.f1521b;
                    if (animator == null) {
                        arrayList24.add(bVar5);
                    } else {
                        x0.d dVar18 = bVar5.f1289a;
                        n nVar = dVar18.f1548c;
                        z6 = z4;
                        if (Boolean.TRUE.equals(map.get(dVar18))) {
                            if (b0.N(2)) {
                                Log.v(str, "Ignoring Animator set on " + nVar + " as this Fragment was involved in a Transition.");
                            }
                            bVar5.a();
                            z4 = z6;
                        } else {
                            boolean z12 = dVar18.f1546a == cVar ? z5 : z6;
                            ArrayList arrayList25 = arrayList;
                            if (z12) {
                                arrayList25.remove(dVar18);
                            }
                            View view10 = nVar.H;
                            viewGroup3.startViewTransition(view10);
                            animator.addListener(new androidx.fragment.app.d(this, viewGroup3, view10, z12, dVar18, bVar5));
                            animator.setTarget(view10);
                            animator.start();
                            bVar5.f1290b.b(new e(this, animator));
                            z4 = false;
                            z11 = z5;
                            z5 = z11;
                            arrayList = arrayList25;
                            map = map;
                        }
                    }
                }
            }
            z6 = z4;
            z4 = z6;
        }
        ArrayList<x0.d> arrayList26 = arrayList;
        for (b bVar6 : arrayList24) {
            x0.d dVar19 = bVar6.f1289a;
            n nVar2 = dVar19.f1548c;
            if (zContainsValue) {
                if (b0.N(2)) {
                    Log.v(str, "Ignoring Animation set on " + nVar2 + " as Animations cannot run alongside Transitions.");
                }
                bVar6.a();
            } else if (z11) {
                if (b0.N(2)) {
                    Log.v(str, "Ignoring Animation set on " + nVar2 + " as Animations cannot run alongside Animators.");
                }
                bVar6.a();
            } else {
                View view11 = nVar2.H;
                u.a aVarC2 = bVar6.c(context);
                Objects.requireNonNull(aVarC2);
                Animation animation = aVarC2.f1520a;
                Objects.requireNonNull(animation);
                if (dVar19.f1546a != x0.d.c.REMOVED) {
                    view11.startAnimation(animation);
                    bVar6.a();
                } else {
                    viewGroup3.startViewTransition(view11);
                    u.b bVar7 = new u.b(animation, viewGroup3, view11);
                    bVar7.setAnimationListener(new f(this, viewGroup3, view11, bVar6));
                    view11.startAnimation(bVar7);
                }
                bVar6.f1290b.b(new g(this, view11, viewGroup3, bVar6));
            }
        }
        for (x0.d dVar20 : arrayList26) {
            dVar20.f1546a.a(dVar20.f1548c.H);
        }
        arrayList26.clear();
    }

    public void j(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt.getVisibility() == 0) {
                j(arrayList, childAt);
            }
        }
    }

    public void k(Map<String, View> map, View view) {
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            map.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    k(map, childAt);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l(o.a<String, View> aVar, Collection<String> collection) {
        Iterator it = ((o.g.b) aVar.entrySet()).iterator();
        while (true) {
            o.g.d dVar = (o.g.d) it;
            if (!dVar.hasNext()) {
                return;
            }
            dVar.next();
            View view = (View) dVar.getValue();
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            if (!collection.contains(view.getTransitionName())) {
                dVar.remove();
            }
        }
    }
}
