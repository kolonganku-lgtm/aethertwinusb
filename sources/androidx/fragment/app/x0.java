package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<d> f1537b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<d> f1538c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1539d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1540e = false;

    public class a implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c f1541d;

        public a(c cVar) {
            this.f1541d = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (x0.this.f1537b.contains(this.f1541d)) {
                c cVar = this.f1541d;
                cVar.f1546a.a(cVar.f1548c.H);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c f1543d;

        public b(c cVar) {
            this.f1543d = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            x0.this.f1537b.remove(this.f1543d);
            x0.this.f1538c.remove(this.f1543d);
        }
    }

    public static class c extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final h0 f1545h;

        public c(d.c cVar, d.b bVar, h0 h0Var, e0.a aVar) {
            super(cVar, bVar, h0Var.f1341c, aVar);
            this.f1545h = h0Var;
        }

        @Override // androidx.fragment.app.x0.d
        public void b() {
            super.b();
            this.f1545h.k();
        }

        @Override // androidx.fragment.app.x0.d
        public void d() {
            if (this.f1547b == d.b.ADDING) {
                n nVar = this.f1545h.f1341c;
                View viewFindFocus = nVar.H.findFocus();
                if (viewFindFocus != null) {
                    nVar.i().f1442o = viewFindFocus;
                    if (b0.N(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + nVar);
                    }
                }
                View viewG0 = this.f1548c.g0();
                if (viewG0.getParent() == null) {
                    this.f1545h.b();
                    viewG0.setAlpha(0.0f);
                }
                if (viewG0.getAlpha() == 0.0f && viewG0.getVisibility() == 0) {
                    viewG0.setVisibility(4);
                }
                n.b bVar = nVar.K;
                viewG0.setAlpha(bVar == null ? 1.0f : bVar.f1441n);
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f1546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f1547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final n f1548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<Runnable> f1549d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final HashSet<e0.a> f1550e = new HashSet<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1551f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1552g = false;

        public class a implements e0.a.InterfaceC0048a {
            public a() {
            }

            @Override // e0.a.InterfaceC0048a
            public void a() {
                d.this.a();
            }
        }

        public enum b {
            NONE,
            ADDING,
            REMOVING
        }

        public enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            public static c b(int i3) {
                if (i3 == 0) {
                    return VISIBLE;
                }
                if (i3 == 4) {
                    return INVISIBLE;
                }
                if (i3 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i3);
            }

            public static c c(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : b(view.getVisibility());
            }

            public void a(View view) {
                int iOrdinal = ordinal();
                if (iOrdinal == 0) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (b0.N(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (iOrdinal == 1) {
                    if (b0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (iOrdinal == 2) {
                    if (b0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (iOrdinal != 3) {
                    return;
                }
                if (b0.N(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        public d(c cVar, b bVar, n nVar, e0.a aVar) {
            this.f1546a = cVar;
            this.f1547b = bVar;
            this.f1548c = nVar;
            aVar.b(new a());
        }

        public final void a() {
            if (this.f1551f) {
                return;
            }
            this.f1551f = true;
            if (this.f1550e.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(this.f1550e).iterator();
            while (it.hasNext()) {
                ((e0.a) it.next()).a();
            }
        }

        public void b() {
            if (this.f1552g) {
                return;
            }
            if (b0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1552g = true;
            Iterator<Runnable> it = this.f1549d.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        public final void c(c cVar, b bVar) {
            c cVar2 = c.REMOVED;
            int iOrdinal = bVar.ordinal();
            if (iOrdinal == 0) {
                if (this.f1546a != cVar2) {
                    if (b0.N(2)) {
                        StringBuilder sbA = android.support.v4.media.b.a("SpecialEffectsController: For fragment ");
                        sbA.append(this.f1548c);
                        sbA.append(" mFinalState = ");
                        sbA.append(this.f1546a);
                        sbA.append(" -> ");
                        sbA.append(cVar);
                        sbA.append(". ");
                        Log.v("FragmentManager", sbA.toString());
                    }
                    this.f1546a = cVar;
                    return;
                }
                return;
            }
            if (iOrdinal == 1) {
                if (this.f1546a == cVar2) {
                    if (b0.N(2)) {
                        StringBuilder sbA2 = android.support.v4.media.b.a("SpecialEffectsController: For fragment ");
                        sbA2.append(this.f1548c);
                        sbA2.append(" mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = ");
                        sbA2.append(this.f1547b);
                        sbA2.append(" to ADDING.");
                        Log.v("FragmentManager", sbA2.toString());
                    }
                    this.f1546a = c.VISIBLE;
                    this.f1547b = b.ADDING;
                    return;
                }
                return;
            }
            if (iOrdinal != 2) {
                return;
            }
            if (b0.N(2)) {
                StringBuilder sbA3 = android.support.v4.media.b.a("SpecialEffectsController: For fragment ");
                sbA3.append(this.f1548c);
                sbA3.append(" mFinalState = ");
                sbA3.append(this.f1546a);
                sbA3.append(" -> REMOVED. mLifecycleImpact  = ");
                sbA3.append(this.f1547b);
                sbA3.append(" to REMOVING.");
                Log.v("FragmentManager", sbA3.toString());
            }
            this.f1546a = cVar2;
            this.f1547b = b.REMOVING;
        }

        public void d() {
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f1546a + "} {mLifecycleImpact = " + this.f1547b + "} {mFragment = " + this.f1548c + "}";
        }
    }

    public x0(ViewGroup viewGroup) {
        this.f1536a = viewGroup;
    }

    public static x0 f(ViewGroup viewGroup, b0 b0Var) {
        return g(viewGroup, b0Var.L());
    }

    public static x0 g(ViewGroup viewGroup, y0 y0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof x0) {
            return (x0) tag;
        }
        Objects.requireNonNull((b0.f) y0Var);
        androidx.fragment.app.c cVar = new androidx.fragment.app.c(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, cVar);
        return cVar;
    }

    public final void a(d.c cVar, d.b bVar, h0 h0Var) {
        synchronized (this.f1537b) {
            e0.a aVar = new e0.a();
            d dVarD = d(h0Var.f1341c);
            if (dVarD != null) {
                dVarD.c(cVar, bVar);
                return;
            }
            c cVar2 = new c(cVar, bVar, h0Var, aVar);
            this.f1537b.add(cVar2);
            cVar2.f1549d.add(new a(cVar2));
            cVar2.f1549d.add(new b(cVar2));
        }
    }

    public abstract void b(List<d> list, boolean z3);

    public void c() {
        if (this.f1540e) {
            return;
        }
        ViewGroup viewGroup = this.f1536a;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.f1539d = false;
            return;
        }
        synchronized (this.f1537b) {
            if (!this.f1537b.isEmpty()) {
                ArrayList<d> arrayList = new ArrayList(this.f1538c);
                this.f1538c.clear();
                for (d dVar : arrayList) {
                    if (b0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + dVar);
                    }
                    dVar.a();
                    if (!dVar.f1552g) {
                        this.f1538c.add(dVar);
                    }
                }
                i();
                ArrayList arrayList2 = new ArrayList(this.f1537b);
                this.f1537b.clear();
                this.f1538c.addAll(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).d();
                }
                b(arrayList2, this.f1539d);
                this.f1539d = false;
            }
        }
    }

    public final d d(n nVar) {
        for (d dVar : this.f1537b) {
            if (dVar.f1548c.equals(nVar) && !dVar.f1551f) {
                return dVar;
            }
        }
        return null;
    }

    public void e() {
        ViewGroup viewGroup = this.f1536a;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f1537b) {
            i();
            Iterator<d> it = this.f1537b.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            for (d dVar : new ArrayList(this.f1538c)) {
                if (b0.N(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    sb.append(zIsAttachedToWindow ? "" : "Container " + this.f1536a + " is not attached to window. ");
                    sb.append("Cancelling running operation ");
                    sb.append(dVar);
                    Log.v("FragmentManager", sb.toString());
                }
                dVar.a();
            }
            for (d dVar2 : new ArrayList(this.f1537b)) {
                if (b0.N(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    sb2.append(zIsAttachedToWindow ? "" : "Container " + this.f1536a + " is not attached to window. ");
                    sb2.append("Cancelling pending operation ");
                    sb2.append(dVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                dVar2.a();
            }
        }
    }

    public void h() {
        synchronized (this.f1537b) {
            i();
            this.f1540e = false;
            for (int size = this.f1537b.size() - 1; size >= 0; size--) {
                d dVar = this.f1537b.get(size);
                d.c cVarC = d.c.c(dVar.f1548c.H);
                d.c cVar = dVar.f1546a;
                d.c cVar2 = d.c.VISIBLE;
                if (cVar == cVar2 && cVarC != cVar2) {
                    this.f1540e = dVar.f1548c.I();
                    break;
                }
            }
        }
    }

    public final void i() {
        for (d dVar : this.f1537b) {
            if (dVar.f1547b == d.b.ADDING) {
                dVar.c(d.c.b(dVar.f1548c.g0().getVisibility()), d.b.NONE);
            }
        }
    }
}
