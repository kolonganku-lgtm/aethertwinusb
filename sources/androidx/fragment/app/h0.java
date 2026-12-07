package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import xyz.aethersx2.android.MemoryCardInfo;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f1339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f1340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f1341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1342d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1343e = -1;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f1344d;

        public a(h0 h0Var, View view) {
            this.f1344d = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f1344d.removeOnAttachStateChangeListener(this);
            View view2 = this.f1344d;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            view2.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public h0(a0 a0Var, i0 i0Var, n nVar) {
        this.f1339a = a0Var;
        this.f1340b = i0Var;
        this.f1341c = nVar;
    }

    public void a() {
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("moveto ACTIVITY_CREATED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        Bundle bundle = nVar.f1405e;
        nVar.f1423w.U();
        nVar.f1404d = 3;
        nVar.F = false;
        nVar.F = true;
        if (b0.N(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + nVar);
        }
        View view = nVar.H;
        if (view != null) {
            Bundle bundle2 = nVar.f1405e;
            SparseArray<Parcelable> sparseArray = nVar.f1406f;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                nVar.f1406f = null;
            }
            if (nVar.H != null) {
                nVar.R.f1531f.a(nVar.f1407g);
                nVar.f1407g = null;
            }
            nVar.F = false;
            nVar.Y(bundle2);
            if (!nVar.F) {
                throw new z0(m.a("Fragment ", nVar, " did not call through to super.onViewStateRestored()"));
            }
            if (nVar.H != null) {
                nVar.R.b(androidx.lifecycle.d.b.ON_CREATE);
            }
        }
        nVar.f1405e = null;
        b0 b0Var = nVar.f1423w;
        b0Var.B = false;
        b0Var.C = false;
        b0Var.J.f1314g = false;
        b0Var.w(4);
        a0 a0Var = this.f1339a;
        n nVar2 = this.f1341c;
        a0Var.a(nVar2, nVar2.f1405e, false);
    }

    public void b() {
        View view;
        View view2;
        i0 i0Var = this.f1340b;
        n nVar = this.f1341c;
        Objects.requireNonNull(i0Var);
        ViewGroup viewGroup = nVar.G;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = i0Var.f1349b.indexOf(nVar);
            int i3 = iIndexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= i0Var.f1349b.size()) {
                            break;
                        }
                        n nVar2 = i0Var.f1349b.get(iIndexOf);
                        if (nVar2.G == viewGroup && (view = nVar2.H) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    n nVar3 = i0Var.f1349b.get(i3);
                    if (nVar3.G == viewGroup && (view2 = nVar3.H) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        n nVar4 = this.f1341c;
        nVar4.G.addView(nVar4.H, iIndexOfChild);
    }

    public void c() {
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("moveto ATTACHED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        n nVar2 = nVar.f1410j;
        h0 h0VarH = null;
        if (nVar2 != null) {
            h0 h0VarH2 = this.f1340b.h(nVar2.f1408h);
            if (h0VarH2 == null) {
                StringBuilder sbA2 = android.support.v4.media.b.a("Fragment ");
                sbA2.append(this.f1341c);
                sbA2.append(" declared target fragment ");
                sbA2.append(this.f1341c.f1410j);
                sbA2.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sbA2.toString());
            }
            n nVar3 = this.f1341c;
            nVar3.f1411k = nVar3.f1410j.f1408h;
            nVar3.f1410j = null;
            h0VarH = h0VarH2;
        } else {
            String str = nVar.f1411k;
            if (str != null && (h0VarH = this.f1340b.h(str)) == null) {
                StringBuilder sbA3 = android.support.v4.media.b.a("Fragment ");
                sbA3.append(this.f1341c);
                sbA3.append(" declared target fragment ");
                throw new IllegalStateException(androidx.activity.b.a(sbA3, this.f1341c.f1411k, " that does not belong to this FragmentManager!"));
            }
        }
        if (h0VarH != null) {
            h0VarH.k();
        }
        n nVar4 = this.f1341c;
        b0 b0Var = nVar4.f1421u;
        nVar4.f1422v = b0Var.f1256q;
        nVar4.f1424x = b0Var.f1258s;
        this.f1339a.g(nVar4, false);
        n nVar5 = this.f1341c;
        Iterator<n.d> it = nVar5.V.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        nVar5.V.clear();
        nVar5.f1423w.b(nVar5.f1422v, nVar5.h(), nVar5);
        nVar5.f1404d = 0;
        nVar5.F = false;
        nVar5.L(nVar5.f1422v.f1564e);
        if (!nVar5.F) {
            throw new z0(m.a("Fragment ", nVar5, " did not call through to super.onAttach()"));
        }
        b0 b0Var2 = nVar5.f1421u;
        Iterator<f0> it2 = b0Var2.f1254o.iterator();
        while (it2.hasNext()) {
            it2.next().b(b0Var2, nVar5);
        }
        b0 b0Var3 = nVar5.f1423w;
        b0Var3.B = false;
        b0Var3.C = false;
        b0Var3.J.f1314g = false;
        b0Var3.w(0);
        this.f1339a.b(this.f1341c, false);
    }

    public int d() {
        n nVar = this.f1341c;
        if (nVar.f1421u == null) {
            return nVar.f1404d;
        }
        int iMin = this.f1343e;
        int iOrdinal = nVar.P.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        n nVar2 = this.f1341c;
        if (nVar2.f1416p) {
            if (nVar2.f1417q) {
                iMin = Math.max(this.f1343e, 2);
                View view = this.f1341c.H;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1343e < 4 ? Math.min(iMin, nVar2.f1404d) : Math.min(iMin, 1);
            }
        }
        if (!this.f1341c.f1414n) {
            iMin = Math.min(iMin, 1);
        }
        n nVar3 = this.f1341c;
        ViewGroup viewGroup = nVar3.G;
        x0.d.b bVar = null;
        x0.d dVar = null;
        if (viewGroup != null) {
            x0 x0VarG = x0.g(viewGroup, nVar3.u().L());
            Objects.requireNonNull(x0VarG);
            x0.d dVarD = x0VarG.d(this.f1341c);
            x0.d.b bVar2 = dVarD != null ? dVarD.f1547b : null;
            n nVar4 = this.f1341c;
            for (x0.d dVar2 : x0VarG.f1538c) {
                if (dVar2.f1548c.equals(nVar4) && !dVar2.f1551f) {
                    dVar = dVar2;
                    break;
                }
            }
            bVar = (dVar == null || !(bVar2 == null || bVar2 == x0.d.b.NONE)) ? bVar2 : dVar.f1547b;
        }
        if (bVar == x0.d.b.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (bVar == x0.d.b.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            n nVar5 = this.f1341c;
            if (nVar5.f1415o) {
                iMin = nVar5.H() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        n nVar6 = this.f1341c;
        if (nVar6.I && nVar6.f1404d < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (b0.N(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f1341c);
        }
        return iMin;
    }

    public void e() {
        Parcelable parcelable;
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("moveto CREATED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        if (nVar.O) {
            Bundle bundle = nVar.f1405e;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                nVar.f1423w.Z(parcelable);
                nVar.f1423w.m();
            }
            this.f1341c.f1404d = 1;
            return;
        }
        this.f1339a.h(nVar, nVar.f1405e, false);
        final n nVar2 = this.f1341c;
        Bundle bundle2 = nVar2.f1405e;
        nVar2.f1423w.U();
        nVar2.f1404d = 1;
        nVar2.F = false;
        nVar2.Q.a(new androidx.lifecycle.e() { // from class: androidx.fragment.app.Fragment$5
            @Override // androidx.lifecycle.e
            public void g(androidx.lifecycle.g gVar, androidx.lifecycle.d.b bVar) {
                View view;
                if (bVar != androidx.lifecycle.d.b.ON_STOP || (view = nVar2.H) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        nVar2.T.a(bundle2);
        nVar2.N(bundle2);
        nVar2.O = true;
        if (!nVar2.F) {
            throw new z0(m.a("Fragment ", nVar2, " did not call through to super.onCreate()"));
        }
        nVar2.Q.e(androidx.lifecycle.d.b.ON_CREATE);
        a0 a0Var = this.f1339a;
        n nVar3 = this.f1341c;
        a0Var.c(nVar3, nVar3.f1405e, false);
    }

    public void f() {
        String resourceName;
        if (this.f1341c.f1416p) {
            return;
        }
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("moveto CREATE_VIEW: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        LayoutInflater layoutInflaterB0 = nVar.b0(nVar.f1405e);
        ViewGroup viewGroup = null;
        n nVar2 = this.f1341c;
        ViewGroup viewGroup2 = nVar2.G;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i3 = nVar2.f1426z;
            if (i3 != 0) {
                if (i3 == -1) {
                    StringBuilder sbA2 = android.support.v4.media.b.a("Cannot create fragment ");
                    sbA2.append(this.f1341c);
                    sbA2.append(" for a container view with no id");
                    throw new IllegalArgumentException(sbA2.toString());
                }
                viewGroup = (ViewGroup) nVar2.f1421u.f1257r.c(i3);
                if (viewGroup == null) {
                    n nVar3 = this.f1341c;
                    if (!nVar3.f1418r) {
                        try {
                            resourceName = nVar3.z().getResourceName(this.f1341c.f1426z);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        StringBuilder sbA3 = android.support.v4.media.b.a("No view found for id 0x");
                        sbA3.append(Integer.toHexString(this.f1341c.f1426z));
                        sbA3.append(" (");
                        sbA3.append(resourceName);
                        sbA3.append(") for fragment ");
                        sbA3.append(this.f1341c);
                        throw new IllegalArgumentException(sbA3.toString());
                    }
                }
            }
        }
        n nVar4 = this.f1341c;
        nVar4.G = viewGroup;
        nVar4.Z(layoutInflaterB0, viewGroup, nVar4.f1405e);
        View view = this.f1341c.H;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            n nVar5 = this.f1341c;
            nVar5.H.setTag(R.id.fragment_container_view_tag, nVar5);
            if (viewGroup != null) {
                b();
            }
            n nVar6 = this.f1341c;
            if (nVar6.B) {
                nVar6.H.setVisibility(8);
            }
            View view2 = this.f1341c.H;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            if (view2.isAttachedToWindow()) {
                this.f1341c.H.requestApplyInsets();
            } else {
                View view3 = this.f1341c.H;
                view3.addOnAttachStateChangeListener(new a(this, view3));
            }
            n nVar7 = this.f1341c;
            nVar7.X(nVar7.H, nVar7.f1405e);
            nVar7.f1423w.w(2);
            a0 a0Var = this.f1339a;
            n nVar8 = this.f1341c;
            a0Var.m(nVar8, nVar8.H, nVar8.f1405e, false);
            int visibility = this.f1341c.H.getVisibility();
            this.f1341c.i().f1441n = this.f1341c.H.getAlpha();
            n nVar9 = this.f1341c;
            if (nVar9.G != null && visibility == 0) {
                View viewFindFocus = nVar9.H.findFocus();
                if (viewFindFocus != null) {
                    this.f1341c.i().f1442o = viewFindFocus;
                    if (b0.N(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f1341c);
                    }
                }
                this.f1341c.H.setAlpha(0.0f);
            }
        }
        this.f1341c.f1404d = 2;
    }

    public void g() {
        n nVarD;
        boolean z3;
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("movefrom CREATED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        boolean z4 = nVar.f1415o && !nVar.H();
        if (!(z4 || ((e0) this.f1340b.f1351d).c(this.f1341c))) {
            String str = this.f1341c.f1411k;
            if (str != null && (nVarD = this.f1340b.d(str)) != null && nVarD.D) {
                this.f1341c.f1410j = nVarD;
            }
            this.f1341c.f1404d = 0;
            return;
        }
        y<?> yVar = this.f1341c.f1422v;
        if (yVar instanceof androidx.lifecycle.t) {
            z3 = ((e0) this.f1340b.f1351d).f1313f;
        } else {
            Context context = yVar.f1564e;
            z3 = context instanceof Activity ? !((Activity) context).isChangingConfigurations() : true;
        }
        if (z4 || z3) {
            e0 e0Var = (e0) this.f1340b.f1351d;
            n nVar2 = this.f1341c;
            Objects.requireNonNull(e0Var);
            if (b0.N(3)) {
                Log.d("FragmentManager", "Clearing non-config state for " + nVar2);
            }
            e0 e0Var2 = e0Var.f1310c.get(nVar2.f1408h);
            if (e0Var2 != null) {
                e0Var2.a();
                e0Var.f1310c.remove(nVar2.f1408h);
            }
            androidx.lifecycle.s sVar = e0Var.f1311d.get(nVar2.f1408h);
            if (sVar != null) {
                sVar.a();
                e0Var.f1311d.remove(nVar2.f1408h);
            }
        }
        n nVar3 = this.f1341c;
        nVar3.f1423w.o();
        nVar3.Q.e(androidx.lifecycle.d.b.ON_DESTROY);
        nVar3.f1404d = 0;
        nVar3.F = false;
        nVar3.O = false;
        nVar3.F = true;
        this.f1339a.d(this.f1341c, false);
        for (h0 h0Var : (ArrayList) this.f1340b.f()) {
            if (h0Var != null) {
                n nVar4 = h0Var.f1341c;
                if (this.f1341c.f1408h.equals(nVar4.f1411k)) {
                    nVar4.f1410j = this.f1341c;
                    nVar4.f1411k = null;
                }
            }
        }
        n nVar5 = this.f1341c;
        String str2 = nVar5.f1411k;
        if (str2 != null) {
            nVar5.f1410j = this.f1340b.d(str2);
        }
        this.f1340b.k(this);
    }

    public void h() {
        View view;
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("movefrom CREATE_VIEW: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        ViewGroup viewGroup = nVar.G;
        if (viewGroup != null && (view = nVar.H) != null) {
            viewGroup.removeView(view);
        }
        this.f1341c.a0();
        this.f1339a.n(this.f1341c, false);
        n nVar2 = this.f1341c;
        nVar2.G = null;
        nVar2.H = null;
        nVar2.R = null;
        nVar2.S.h(null);
        this.f1341c.f1417q = false;
    }

    public void i() {
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("movefrom ATTACHED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        nVar.f1404d = -1;
        nVar.F = false;
        nVar.Q();
        nVar.N = null;
        if (!nVar.F) {
            throw new z0(m.a("Fragment ", nVar, " did not call through to super.onDetach()"));
        }
        b0 b0Var = nVar.f1423w;
        if (!b0Var.D) {
            b0Var.o();
            nVar.f1423w = new c0();
        }
        this.f1339a.e(this.f1341c, false);
        n nVar2 = this.f1341c;
        nVar2.f1404d = -1;
        nVar2.f1422v = null;
        nVar2.f1424x = null;
        nVar2.f1421u = null;
        if ((nVar2.f1415o && !nVar2.H()) || ((e0) this.f1340b.f1351d).c(this.f1341c)) {
            if (b0.N(3)) {
                StringBuilder sbA2 = android.support.v4.media.b.a("initState called for fragment: ");
                sbA2.append(this.f1341c);
                Log.d("FragmentManager", sbA2.toString());
            }
            n nVar3 = this.f1341c;
            Objects.requireNonNull(nVar3);
            nVar3.Q = new androidx.lifecycle.h(nVar3);
            nVar3.T = new androidx.savedstate.b(nVar3);
            nVar3.f1408h = UUID.randomUUID().toString();
            nVar3.f1414n = false;
            nVar3.f1415o = false;
            nVar3.f1416p = false;
            nVar3.f1417q = false;
            nVar3.f1418r = false;
            nVar3.f1420t = 0;
            nVar3.f1421u = null;
            nVar3.f1423w = new c0();
            nVar3.f1422v = null;
            nVar3.f1425y = 0;
            nVar3.f1426z = 0;
            nVar3.A = null;
            nVar3.B = false;
            nVar3.C = false;
        }
    }

    public void j() {
        n nVar = this.f1341c;
        if (nVar.f1416p && nVar.f1417q && !nVar.f1419s) {
            if (b0.N(3)) {
                StringBuilder sbA = android.support.v4.media.b.a("moveto CREATE_VIEW: ");
                sbA.append(this.f1341c);
                Log.d("FragmentManager", sbA.toString());
            }
            n nVar2 = this.f1341c;
            nVar2.Z(nVar2.b0(nVar2.f1405e), null, this.f1341c.f1405e);
            View view = this.f1341c.H;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                n nVar3 = this.f1341c;
                nVar3.H.setTag(R.id.fragment_container_view_tag, nVar3);
                n nVar4 = this.f1341c;
                if (nVar4.B) {
                    nVar4.H.setVisibility(8);
                }
                n nVar5 = this.f1341c;
                nVar5.X(nVar5.H, nVar5.f1405e);
                nVar5.f1423w.w(2);
                a0 a0Var = this.f1339a;
                n nVar6 = this.f1341c;
                a0Var.m(nVar6, nVar6.H, nVar6.f1405e, false);
                this.f1341c.f1404d = 2;
            }
        }
    }

    public void k() {
        n nVar;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        x0.d.b bVar = x0.d.b.NONE;
        if (this.f1342d) {
            if (b0.N(2)) {
                StringBuilder sbA = android.support.v4.media.b.a("Ignoring re-entrant call to moveToExpectedState() for ");
                sbA.append(this.f1341c);
                Log.v("FragmentManager", sbA.toString());
                return;
            }
            return;
        }
        try {
            this.f1342d = true;
            while (true) {
                int iD = d();
                nVar = this.f1341c;
                int i3 = nVar.f1404d;
                if (iD == i3) {
                    break;
                }
                if (iD <= i3) {
                    switch (i3 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            this.f1341c.f1404d = 1;
                            break;
                        case 2:
                            nVar.f1417q = false;
                            nVar.f1404d = 2;
                            break;
                        case 3:
                            if (b0.N(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f1341c);
                            }
                            n nVar2 = this.f1341c;
                            if (nVar2.H != null && nVar2.f1406f == null) {
                                p();
                            }
                            n nVar3 = this.f1341c;
                            if (nVar3.H != null && (viewGroup3 = nVar3.G) != null) {
                                x0 x0VarG = x0.g(viewGroup3, nVar3.u().L());
                                Objects.requireNonNull(x0VarG);
                                if (b0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + this.f1341c);
                                }
                                x0VarG.a(x0.d.c.REMOVED, x0.d.b.REMOVING, this);
                            }
                            this.f1341c.f1404d = 3;
                            break;
                        case 4:
                            r();
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            nVar.f1404d = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i3 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (nVar.H != null && (viewGroup2 = nVar.G) != null) {
                                x0 x0VarG2 = x0.g(viewGroup2, nVar.u().L());
                                x0.d.c cVarB = x0.d.c.b(this.f1341c.H.getVisibility());
                                Objects.requireNonNull(x0VarG2);
                                if (b0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + this.f1341c);
                                }
                                x0VarG2.a(cVarB, x0.d.b.ADDING, this);
                            }
                            this.f1341c.f1404d = 4;
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            q();
                            break;
                        case 6:
                            nVar.f1404d = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
            }
            if (nVar.L) {
                if (nVar.H != null && (viewGroup = nVar.G) != null) {
                    x0 x0VarG3 = x0.g(viewGroup, nVar.u().L());
                    if (this.f1341c.B) {
                        Objects.requireNonNull(x0VarG3);
                        if (b0.N(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + this.f1341c);
                        }
                        x0VarG3.a(x0.d.c.GONE, bVar, this);
                    } else {
                        Objects.requireNonNull(x0VarG3);
                        if (b0.N(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + this.f1341c);
                        }
                        x0VarG3.a(x0.d.c.VISIBLE, bVar, this);
                    }
                }
                n nVar4 = this.f1341c;
                b0 b0Var = nVar4.f1421u;
                if (b0Var != null && nVar4.f1414n && b0Var.O(nVar4)) {
                    b0Var.A = true;
                }
                this.f1341c.L = false;
            }
        } finally {
            this.f1342d = false;
        }
    }

    public void l() {
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("movefrom RESUMED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        nVar.f1423w.w(5);
        if (nVar.H != null) {
            nVar.R.b(androidx.lifecycle.d.b.ON_PAUSE);
        }
        nVar.Q.e(androidx.lifecycle.d.b.ON_PAUSE);
        nVar.f1404d = 6;
        nVar.F = false;
        nVar.F = true;
        this.f1339a.f(this.f1341c, false);
    }

    public void m(ClassLoader classLoader) {
        Bundle bundle = this.f1341c.f1405e;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        n nVar = this.f1341c;
        nVar.f1406f = nVar.f1405e.getSparseParcelableArray("android:view_state");
        n nVar2 = this.f1341c;
        nVar2.f1407g = nVar2.f1405e.getBundle("android:view_registry_state");
        n nVar3 = this.f1341c;
        nVar3.f1411k = nVar3.f1405e.getString("android:target_state");
        n nVar4 = this.f1341c;
        if (nVar4.f1411k != null) {
            nVar4.f1412l = nVar4.f1405e.getInt("android:target_req_state", 0);
        }
        n nVar5 = this.f1341c;
        Objects.requireNonNull(nVar5);
        nVar5.J = nVar5.f1405e.getBoolean("android:user_visible_hint", true);
        n nVar6 = this.f1341c;
        if (nVar6.J) {
            return;
        }
        nVar6.I = true;
    }

    public void n() {
        boolean z3;
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("moveto RESUMED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        n.b bVar = nVar.K;
        View view = bVar == null ? null : bVar.f1442o;
        if (view != null) {
            if (view != nVar.H) {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent == null) {
                        z3 = false;
                        break;
                    } else {
                        if (parent == this.f1341c.H) {
                            z3 = true;
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
            } else {
                z3 = true;
                break;
            }
            if (z3) {
                boolean zRequestFocus = view.requestFocus();
                if (b0.N(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("requestFocus: Restoring focused view ");
                    sb.append(view);
                    sb.append(" ");
                    sb.append(zRequestFocus ? "succeeded" : "failed");
                    sb.append(" on Fragment ");
                    sb.append(this.f1341c);
                    sb.append(" resulting in focused view ");
                    sb.append(this.f1341c.H.findFocus());
                    Log.v("FragmentManager", sb.toString());
                }
            }
        }
        this.f1341c.l0(null);
        n nVar2 = this.f1341c;
        nVar2.f1423w.U();
        nVar2.f1423w.C(true);
        nVar2.f1404d = 7;
        nVar2.F = false;
        nVar2.F = true;
        androidx.lifecycle.h hVar = nVar2.Q;
        androidx.lifecycle.d.b bVar2 = androidx.lifecycle.d.b.ON_RESUME;
        hVar.e(bVar2);
        if (nVar2.H != null) {
            nVar2.R.b(bVar2);
        }
        b0 b0Var = nVar2.f1423w;
        b0Var.B = false;
        b0Var.C = false;
        b0Var.J.f1314g = false;
        b0Var.w(7);
        this.f1339a.i(this.f1341c, false);
        n nVar3 = this.f1341c;
        nVar3.f1405e = null;
        nVar3.f1406f = null;
        nVar3.f1407g = null;
    }

    public final Bundle o() {
        Bundle bundle = new Bundle();
        n nVar = this.f1341c;
        nVar.U(bundle);
        nVar.T.b(bundle);
        Parcelable parcelableA0 = nVar.f1423w.a0();
        if (parcelableA0 != null) {
            bundle.putParcelable("android:support:fragments", parcelableA0);
        }
        this.f1339a.j(this.f1341c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f1341c.H != null) {
            p();
        }
        if (this.f1341c.f1406f != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f1341c.f1406f);
        }
        if (this.f1341c.f1407g != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f1341c.f1407g);
        }
        if (!this.f1341c.J) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f1341c.J);
        }
        return bundle;
    }

    public void p() {
        if (this.f1341c.H == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f1341c.H.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f1341c.f1406f = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f1341c.R.f1531f.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f1341c.f1407g = bundle;
    }

    public void q() {
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("moveto STARTED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        nVar.f1423w.U();
        nVar.f1423w.C(true);
        nVar.f1404d = 5;
        nVar.F = false;
        nVar.V();
        if (!nVar.F) {
            throw new z0(m.a("Fragment ", nVar, " did not call through to super.onStart()"));
        }
        androidx.lifecycle.h hVar = nVar.Q;
        androidx.lifecycle.d.b bVar = androidx.lifecycle.d.b.ON_START;
        hVar.e(bVar);
        if (nVar.H != null) {
            nVar.R.b(bVar);
        }
        b0 b0Var = nVar.f1423w;
        b0Var.B = false;
        b0Var.C = false;
        b0Var.J.f1314g = false;
        b0Var.w(5);
        this.f1339a.k(this.f1341c, false);
    }

    public void r() {
        if (b0.N(3)) {
            StringBuilder sbA = android.support.v4.media.b.a("movefrom STARTED: ");
            sbA.append(this.f1341c);
            Log.d("FragmentManager", sbA.toString());
        }
        n nVar = this.f1341c;
        b0 b0Var = nVar.f1423w;
        b0Var.C = true;
        b0Var.J.f1314g = true;
        b0Var.w(4);
        if (nVar.H != null) {
            nVar.R.b(androidx.lifecycle.d.b.ON_STOP);
        }
        nVar.Q.e(androidx.lifecycle.d.b.ON_STOP);
        nVar.f1404d = 4;
        nVar.F = false;
        nVar.W();
        if (!nVar.F) {
            throw new z0(m.a("Fragment ", nVar, " did not call through to super.onStop()"));
        }
        this.f1339a.l(this.f1341c, false);
    }

    public h0(a0 a0Var, i0 i0Var, ClassLoader classLoader, x xVar, g0 g0Var) {
        this.f1339a = a0Var;
        this.f1340b = i0Var;
        n nVarA = xVar.a(classLoader, g0Var.f1322d);
        this.f1341c = nVarA;
        Bundle bundle = g0Var.f1331m;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        nVarA.k0(g0Var.f1331m);
        nVarA.f1408h = g0Var.f1323e;
        nVarA.f1416p = g0Var.f1324f;
        nVarA.f1418r = true;
        nVarA.f1425y = g0Var.f1325g;
        nVarA.f1426z = g0Var.f1326h;
        nVarA.A = g0Var.f1327i;
        nVarA.D = g0Var.f1328j;
        nVarA.f1415o = g0Var.f1329k;
        nVarA.C = g0Var.f1330l;
        nVarA.B = g0Var.f1332n;
        nVarA.P = androidx.lifecycle.d.c.values()[g0Var.f1333o];
        Bundle bundle2 = g0Var.f1334p;
        if (bundle2 != null) {
            nVarA.f1405e = bundle2;
        } else {
            nVarA.f1405e = new Bundle();
        }
        if (b0.N(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + nVarA);
        }
    }

    public h0(a0 a0Var, i0 i0Var, n nVar, g0 g0Var) {
        this.f1339a = a0Var;
        this.f1340b = i0Var;
        this.f1341c = nVar;
        nVar.f1406f = null;
        nVar.f1407g = null;
        nVar.f1420t = 0;
        nVar.f1417q = false;
        nVar.f1414n = false;
        n nVar2 = nVar.f1410j;
        nVar.f1411k = nVar2 != null ? nVar2.f1408h : null;
        nVar.f1410j = null;
        Bundle bundle = g0Var.f1334p;
        if (bundle != null) {
            nVar.f1405e = bundle;
        } else {
            nVar.f1405e = new Bundle();
        }
    }
}
