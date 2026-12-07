package b1;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.s0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class d extends s0 {

    public class a extends g.c {
        public a(d dVar, Rect rect) {
        }
    }

    public class b implements g.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2406b;

        public b(d dVar, View view, ArrayList arrayList) {
            this.f2405a = view;
            this.f2406b = arrayList;
        }

        @Override // b1.g.d
        public void a(g gVar) {
        }

        @Override // b1.g.d
        public void b(g gVar) {
            gVar.w(this);
            gVar.a(this);
        }

        @Override // b1.g.d
        public void c(g gVar) {
        }

        @Override // b1.g.d
        public void d(g gVar) {
            gVar.w(this);
            this.f2405a.setVisibility(8);
            int size = this.f2406b.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((View) this.f2406b.get(i3)).setVisibility(0);
            }
        }

        @Override // b1.g.d
        public void e(g gVar) {
        }
    }

    public class c extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f2407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f2409c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2410d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f2411e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2412f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f2407a = obj;
            this.f2408b = arrayList;
            this.f2409c = obj2;
            this.f2410d = arrayList2;
            this.f2411e = obj3;
            this.f2412f = arrayList3;
        }

        @Override // b1.j, b1.g.d
        public void b(g gVar) {
            Object obj = this.f2407a;
            if (obj != null) {
                d.this.p(obj, this.f2408b, null);
            }
            Object obj2 = this.f2409c;
            if (obj2 != null) {
                d.this.p(obj2, this.f2410d, null);
            }
            Object obj3 = this.f2411e;
            if (obj3 != null) {
                d.this.p(obj3, this.f2412f, null);
            }
        }

        @Override // b1.g.d
        public void d(g gVar) {
            gVar.w(this);
        }
    }

    /* JADX INFO: renamed from: b1.d$d, reason: collision with other inner class name */
    public class C0027d implements e0.a.InterfaceC0048a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f2414a;

        public C0027d(d dVar, g gVar) {
            this.f2414a = gVar;
        }

        @Override // e0.a.InterfaceC0048a
        public void a() {
            this.f2414a.d();
        }
    }

    public class e implements g.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f2415a;

        public e(d dVar, Runnable runnable) {
            this.f2415a = runnable;
        }

        @Override // b1.g.d
        public void a(g gVar) {
        }

        @Override // b1.g.d
        public void b(g gVar) {
        }

        @Override // b1.g.d
        public void c(g gVar) {
        }

        @Override // b1.g.d
        public void d(g gVar) {
            this.f2415a.run();
        }

        @Override // b1.g.d
        public void e(g gVar) {
        }
    }

    public class f extends g.c {
        public f(d dVar, Rect rect) {
        }
    }

    public static boolean z(g gVar) {
        return (s0.k(gVar.f2423h) && s0.k(null) && s0.k(null)) ? false : true;
    }

    @Override // androidx.fragment.app.s0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((g) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.s0
    public void b(Object obj, ArrayList<View> arrayList) {
        g gVar = (g) obj;
        if (gVar == null) {
            return;
        }
        int i3 = 0;
        if (gVar instanceof l) {
            l lVar = (l) gVar;
            int size = lVar.A.size();
            while (i3 < size) {
                b(lVar.J(i3), arrayList);
                i3++;
            }
            return;
        }
        if (z(gVar) || !s0.k(gVar.f2424i)) {
            return;
        }
        int size2 = arrayList.size();
        while (i3 < size2) {
            gVar.b(arrayList.get(i3));
            i3++;
        }
    }

    @Override // androidx.fragment.app.s0
    public void c(ViewGroup viewGroup, Object obj) {
        g gVar = (g) obj;
        if (k.f2449c.contains(viewGroup)) {
            return;
        }
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        if (viewGroup.isLaidOut()) {
            k.f2449c.add(viewGroup);
            if (gVar == null) {
                gVar = k.f2447a;
            }
            g gVarClone = gVar.clone();
            ArrayList<g> orDefault = k.a().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<g> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().v(viewGroup);
                }
            }
            if (gVarClone != null) {
                gVarClone.i(viewGroup, true);
            }
            if (((b1.f) viewGroup.getTag(R.id.transition_current_scene)) != null) {
                throw null;
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (gVarClone != null) {
                k.a aVar = new k.a(gVarClone, viewGroup);
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }

    @Override // androidx.fragment.app.s0
    public boolean e(Object obj) {
        return obj instanceof g;
    }

    @Override // androidx.fragment.app.s0
    public Object g(Object obj) {
        if (obj != null) {
            return ((g) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.s0
    public Object l(Object obj, Object obj2, Object obj3) {
        g gVar = (g) obj;
        g gVar2 = (g) obj2;
        g gVar3 = (g) obj3;
        if (gVar != null && gVar2 != null) {
            l lVar = new l();
            lVar.I(gVar);
            lVar.I(gVar2);
            lVar.K(1);
            gVar = lVar;
        } else if (gVar == null) {
            gVar = gVar2 != null ? gVar2 : null;
        }
        if (gVar3 == null) {
            return gVar;
        }
        l lVar2 = new l();
        if (gVar != null) {
            lVar2.I(gVar);
        }
        lVar2.I(gVar3);
        return lVar2;
    }

    @Override // androidx.fragment.app.s0
    public Object m(Object obj, Object obj2, Object obj3) {
        l lVar = new l();
        if (obj != null) {
            lVar.I((g) obj);
        }
        if (obj2 != null) {
            lVar.I((g) obj2);
        }
        if (obj3 != null) {
            lVar.I((g) obj3);
        }
        return lVar;
    }

    @Override // androidx.fragment.app.s0
    public void o(Object obj, View view) {
        if (obj != null) {
            ((g) obj).x(view);
        }
    }

    @Override // androidx.fragment.app.s0
    public void p(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        g gVar = (g) obj;
        int i3 = 0;
        if (gVar instanceof l) {
            l lVar = (l) gVar;
            int size = lVar.A.size();
            while (i3 < size) {
                p(lVar.J(i3), arrayList, arrayList2);
                i3++;
            }
            return;
        }
        if (z(gVar)) {
            return;
        }
        ArrayList<View> arrayList3 = gVar.f2424i;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i3 < size2) {
            gVar.b(arrayList2.get(i3));
            i3++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                gVar.x(arrayList.get(size3));
            }
        }
    }

    @Override // androidx.fragment.app.s0
    public void q(Object obj, View view, ArrayList<View> arrayList) {
        ((g) obj).a(new b(this, view, arrayList));
    }

    @Override // androidx.fragment.app.s0
    public void r(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((g) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.s0
    public void s(Object obj, Rect rect) {
        if (obj != null) {
            ((g) obj).B(new f(this, rect));
        }
    }

    @Override // androidx.fragment.app.s0
    public void t(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            j(view, rect);
            ((g) obj).B(new a(this, rect));
        }
    }

    @Override // androidx.fragment.app.s0
    public void u(androidx.fragment.app.n nVar, Object obj, e0.a aVar, Runnable runnable) {
        g gVar = (g) obj;
        aVar.b(new C0027d(this, gVar));
        gVar.a(new e(this, runnable));
    }

    @Override // androidx.fragment.app.s0
    public void w(Object obj, View view, ArrayList<View> arrayList) {
        l lVar = (l) obj;
        ArrayList<View> arrayList2 = lVar.f2424i;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            s0.d(arrayList2, arrayList.get(i3));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(lVar, arrayList);
    }

    @Override // androidx.fragment.app.s0
    public void x(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        l lVar = (l) obj;
        if (lVar != null) {
            lVar.f2424i.clear();
            lVar.f2424i.addAll(arrayList2);
            p(lVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.s0
    public Object y(Object obj) {
        if (obj == null) {
            return null;
        }
        l lVar = new l();
        lVar.I((g) obj);
        return lVar;
    }
}
