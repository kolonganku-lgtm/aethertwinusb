package b1;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static g f2447a = new b1.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ThreadLocal<WeakReference<o.a<ViewGroup, ArrayList<g>>>> f2448b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ArrayList<ViewGroup> f2449c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public g f2450d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f2451e;

        /* JADX INFO: renamed from: b1.k$a$a, reason: collision with other inner class name */
        public class C0028a extends j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ o.a f2452a;

            public C0028a(o.a aVar) {
                this.f2452a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // b1.g.d
            public void d(g gVar) {
                ((ArrayList) this.f2452a.get(a.this.f2451e)).remove(gVar);
                gVar.w(this);
            }
        }

        public a(g gVar, ViewGroup viewGroup) {
            this.f2450d = gVar;
            this.f2451e = viewGroup;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0225  */
        /* JADX WARN: Code duplicated, block: B:102:0x0233  */
        /* JADX WARN: Code duplicated, block: B:106:0x0251  */
        /* JADX WARN: Code duplicated, block: B:141:0x01ff A[EDGE_INSN: B:141:0x01ff->B:90:0x01ff BREAK  A[LOOP:1: B:19:0x009e->B:89:0x01f5], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x005c  */
        /* JADX WARN: Code duplicated, block: B:179:0x021d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:17:0x0066 A[LOOP:0: B:15:0x0060->B:17:0x0066, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:182:0x023e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:21:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:44:0x0107  */
        /* JADX WARN: Code duplicated, block: B:47:0x0115  */
        /* JADX WARN: Code duplicated, block: B:49:0x0125  */
        /* JADX WARN: Code duplicated, block: B:62:0x016d  */
        /* JADX WARN: Code duplicated, block: B:64:0x017b  */
        /* JADX WARN: Code duplicated, block: B:77:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:80:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:93:0x0204  */
        /* JADX WARN: Code duplicated, block: B:95:0x0212  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ArrayList arrayList;
            int i3;
            g gVar;
            p.c cVar;
            p.c cVar2;
            o.a aVar;
            o.a aVar2;
            int i4;
            int[] iArr;
            int i5;
            int i6;
            o.a<Animator, g.b> aVarP;
            int i7;
            Animator animatorP;
            g.b orDefault;
            n nVar;
            n nVar2;
            int i8;
            p.c cVar3;
            int i9;
            View view;
            n nVar3;
            o.a aVar3;
            int i10;
            int i11;
            View view2;
            View view3;
            SparseArray sparseArray;
            int size;
            int i12;
            View view4;
            View view5;
            o.e eVar;
            int iK;
            int i13;
            View view6;
            p.c cVar4;
            Iterator it;
            this.f2451e.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f2451e.removeOnAttachStateChangeListener(this);
            int i14 = 1;
            if (!k.f2449c.remove(this.f2451e)) {
                return true;
            }
            o.a<ViewGroup, ArrayList<g>> aVarA = k.a();
            ArrayList<g> arrayList2 = aVarA.get(this.f2451e);
            boolean z3 = false;
            if (arrayList2 != null) {
                arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
                arrayList2.add(this.f2450d);
                this.f2450d.a(new C0028a(aVarA));
                i3 = 0;
                this.f2450d.i(this.f2451e, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((g) it.next()).y(this.f2451e);
                    }
                }
                gVar = this.f2450d;
                ViewGroup viewGroup = this.f2451e;
                Objects.requireNonNull(gVar);
                gVar.f2429n = new ArrayList<>();
                gVar.f2430o = new ArrayList<>();
                cVar = gVar.f2425j;
                cVar2 = gVar.f2426k;
                aVar = new o.a((o.a) cVar.f4536a);
                aVar2 = new o.a((o.a) cVar2.f4536a);
                i4 = 0;
                while (true) {
                    iArr = gVar.f2428m;
                    if (i4 < iArr.length) {
                        break;
                    }
                    i8 = iArr[i4];
                    if (i8 != i14) {
                        cVar3 = cVar;
                        i9 = aVar.f4451f;
                        while (true) {
                            i9--;
                            if (i9 >= 0) {
                                view = (View) aVar.p(i9);
                                if (view == null && gVar.t(view) && (nVar3 = (n) aVar2.remove(view)) != null && gVar.t(nVar3.f2460b)) {
                                    gVar.f2429n.add((n) aVar.q(i9));
                                    gVar.f2430o.add(nVar3);
                                }
                            }
                        }
                    } else if (i8 != 2) {
                        cVar3 = cVar;
                        aVar3 = (o.a) cVar3.f4539d;
                        o.a aVar4 = (o.a) cVar2.f4539d;
                        i10 = aVar3.f4451f;
                        for (i11 = 0; i11 < i10; i11++) {
                            view2 = (View) aVar3.s(i11);
                            if (view2 == null && gVar.t(view2) && (view3 = (View) aVar4.get(aVar3.p(i11))) != null && gVar.t(view3)) {
                                n nVar4 = (n) aVar.getOrDefault(view2, null);
                                n nVar5 = (n) aVar2.getOrDefault(view3, null);
                                if (nVar4 != null && nVar5 != null) {
                                    gVar.f2429n.add(nVar4);
                                    gVar.f2430o.add(nVar5);
                                    aVar.remove(view2);
                                    aVar2.remove(view3);
                                }
                            }
                        }
                    } else if (i8 != 3) {
                        if (i8 == 4) {
                            eVar = (o.e) cVar.f4538c;
                            o.e eVar2 = (o.e) cVar2.f4538c;
                            iK = eVar.k();
                            i13 = i3;
                            while (i13 < iK) {
                                view6 = (View) eVar.l(i13);
                                if (view6 == null && gVar.t(view6)) {
                                    cVar4 = cVar;
                                    View view7 = (View) eVar2.e(eVar.h(i13));
                                    if (view7 != null && gVar.t(view7)) {
                                        n nVar6 = (n) aVar.getOrDefault(view6, z3);
                                        n nVar7 = (n) aVar2.getOrDefault(view7, z3);
                                        if (nVar6 != null && nVar7 != null) {
                                            gVar.f2429n.add(nVar6);
                                            gVar.f2430o.add(nVar7);
                                            aVar.remove(view6);
                                            aVar2.remove(view7);
                                        }
                                    }
                                } else {
                                    cVar4 = cVar;
                                }
                                i13++;
                                cVar = cVar4;
                                z3 = false;
                            }
                        }
                        cVar3 = cVar;
                    } else {
                        cVar3 = cVar;
                        sparseArray = (SparseArray) cVar3.f4537b;
                        SparseArray sparseArray2 = (SparseArray) cVar2.f4537b;
                        size = sparseArray.size();
                        for (i12 = 0; i12 < size; i12++) {
                            view4 = (View) sparseArray.valueAt(i12);
                            if (view4 == null && gVar.t(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i12))) != null && gVar.t(view5)) {
                                n nVar8 = (n) aVar.getOrDefault(view4, null);
                                n nVar9 = (n) aVar2.getOrDefault(view5, null);
                                if (nVar8 != null && nVar9 != null) {
                                    gVar.f2429n.add(nVar8);
                                    gVar.f2430o.add(nVar9);
                                    aVar.remove(view4);
                                    aVar2.remove(view5);
                                }
                            }
                        }
                    }
                    i4++;
                    cVar = cVar3;
                    i14 = 1;
                    z3 = false;
                    i3 = 0;
                }
                for (i5 = 0; i5 < aVar.f4451f; i5++) {
                    nVar2 = (n) aVar.s(i5);
                    if (gVar.t(nVar2.f2460b)) {
                        gVar.f2429n.add(nVar2);
                        gVar.f2430o.add(null);
                    }
                }
                for (i6 = 0; i6 < aVar2.f4451f; i6++) {
                    nVar = (n) aVar2.s(i6);
                    if (gVar.t(nVar.f2460b)) {
                        gVar.f2430o.add(nVar);
                        gVar.f2429n.add(null);
                    }
                }
                aVarP = g.p();
                int i15 = aVarP.f4451f;
                v vVar = p.f2463a;
                WindowId windowId = viewGroup.getWindowId();
                for (i7 = i15 - 1; i7 >= 0; i7--) {
                    animatorP = aVarP.p(i7);
                    if (animatorP == null && (orDefault = aVarP.getOrDefault(animatorP, null)) != null && orDefault.f2439a != null) {
                        z zVar = orDefault.f2442d;
                        if ((zVar instanceof y) && ((y) zVar).f2488a.equals(windowId)) {
                            n nVar10 = orDefault.f2441c;
                            View view8 = orDefault.f2439a;
                            n nVarR = gVar.r(view8, true);
                            n nVarO = gVar.o(view8, true);
                            if (nVarR == null && nVarO == null) {
                                nVarO = (n) ((o.a) gVar.f2426k.f4536a).get(view8);
                            }
                            if (!(nVarR == null && nVarO == null) && orDefault.f2443e.s(nVar10, nVarO)) {
                                if (animatorP.isRunning() || animatorP.isStarted()) {
                                    animatorP.cancel();
                                } else {
                                    aVarP.remove(animatorP);
                                }
                            }
                        }
                    }
                }
                gVar.m(viewGroup, gVar.f2425j, gVar.f2426k, gVar.f2429n, gVar.f2430o);
                gVar.z();
                return true;
            }
            arrayList2 = new ArrayList<>();
            aVarA.put(this.f2451e, arrayList2);
            arrayList2.add(this.f2450d);
            this.f2450d.a(new C0028a(aVarA));
            i3 = 0;
            this.f2450d.i(this.f2451e, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((g) it.next()).y(this.f2451e);
                }
            }
            gVar = this.f2450d;
            ViewGroup viewGroup2 = this.f2451e;
            Objects.requireNonNull(gVar);
            gVar.f2429n = new ArrayList<>();
            gVar.f2430o = new ArrayList<>();
            cVar = gVar.f2425j;
            cVar2 = gVar.f2426k;
            aVar = new o.a((o.a) cVar.f4536a);
            aVar2 = new o.a((o.a) cVar2.f4536a);
            i4 = 0;
            while (true) {
                iArr = gVar.f2428m;
                if (i4 < iArr.length) {
                    break;
                    break;
                }
                i8 = iArr[i4];
                if (i8 != i14) {
                    cVar3 = cVar;
                    i9 = aVar.f4451f;
                    while (true) {
                        i9--;
                        if (i9 >= 0) {
                            view = (View) aVar.p(i9);
                            if (view == null) {
                            }
                        }
                    }
                } else if (i8 != 2) {
                    cVar3 = cVar;
                    aVar3 = (o.a) cVar3.f4539d;
                    o.a aVar5 = (o.a) cVar2.f4539d;
                    i10 = aVar3.f4451f;
                    while (i11 < i10) {
                        view2 = (View) aVar3.s(i11);
                        if (view2 == null) {
                        }
                    }
                } else if (i8 != 3) {
                    if (i8 == 4) {
                        eVar = (o.e) cVar.f4538c;
                        o.e eVar3 = (o.e) cVar2.f4538c;
                        iK = eVar.k();
                        i13 = i3;
                        while (i13 < iK) {
                            view6 = (View) eVar.l(i13);
                            if (view6 == null) {
                                cVar4 = cVar;
                            } else {
                                cVar4 = cVar;
                            }
                            i13++;
                            cVar = cVar4;
                            z3 = false;
                        }
                    }
                    cVar3 = cVar;
                } else {
                    cVar3 = cVar;
                    sparseArray = (SparseArray) cVar3.f4537b;
                    SparseArray sparseArray3 = (SparseArray) cVar2.f4537b;
                    size = sparseArray.size();
                    while (i12 < size) {
                        view4 = (View) sparseArray.valueAt(i12);
                        if (view4 == null) {
                        }
                    }
                }
                i4++;
                cVar = cVar3;
                i14 = 1;
                z3 = false;
                i3 = 0;
            }
            while (i5 < aVar.f4451f) {
                nVar2 = (n) aVar.s(i5);
                if (gVar.t(nVar2.f2460b)) {
                    gVar.f2429n.add(nVar2);
                    gVar.f2430o.add(null);
                }
            }
            while (i6 < aVar2.f4451f) {
                nVar = (n) aVar2.s(i6);
                if (gVar.t(nVar.f2460b)) {
                    gVar.f2430o.add(nVar);
                    gVar.f2429n.add(null);
                }
            }
            aVarP = g.p();
            int i16 = aVarP.f4451f;
            v vVar2 = p.f2463a;
            WindowId windowId2 = viewGroup2.getWindowId();
            while (i7 >= 0) {
                animatorP = aVarP.p(i7);
                if (animatorP == null) {
                }
            }
            gVar.m(viewGroup2, gVar.f2425j, gVar.f2426k, gVar.f2429n, gVar.f2430o);
            gVar.z();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f2451e.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f2451e.removeOnAttachStateChangeListener(this);
            k.f2449c.remove(this.f2451e);
            ArrayList<g> arrayList = k.a().get(this.f2451e);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<g> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().y(this.f2451e);
                }
            }
            this.f2450d.j(true);
        }
    }

    public static o.a<ViewGroup, ArrayList<g>> a() {
        o.a<ViewGroup, ArrayList<g>> aVar;
        WeakReference<o.a<ViewGroup, ArrayList<g>>> weakReference = f2448b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        o.a<ViewGroup, ArrayList<g>> aVar2 = new o.a<>();
        f2448b.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}
