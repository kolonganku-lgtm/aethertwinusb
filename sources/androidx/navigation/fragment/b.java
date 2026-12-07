package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.b0;
import androidx.fragment.app.n;
import androidx.lifecycle.s;
import androidx.navigation.e;
import androidx.navigation.f;
import androidx.navigation.g;
import androidx.navigation.i;
import androidx.navigation.l;
import androidx.navigation.p;
import androidx.navigation.q;
import androidx.navigation.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends n {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f1682c0 = 0;
    public l X;
    public Boolean Y = null;
    public View Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f1683a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1684b0;

    @Override // androidx.fragment.app.n
    public void L(Context context) {
        super.L(context);
        if (this.f1684b0) {
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(u());
            aVar.q(this);
            aVar.d();
        }
    }

    @Override // androidx.fragment.app.n
    public void M(n nVar) {
        r rVar = this.X.f1643k;
        Objects.requireNonNull(rVar);
        DialogFragmentNavigator dialogFragmentNavigator = (DialogFragmentNavigator) rVar.c(r.b(DialogFragmentNavigator.class));
        if (dialogFragmentNavigator.f1674d.remove(nVar.A)) {
            nVar.Q.a(dialogFragmentNavigator.f1675e);
        }
    }

    @Override // androidx.fragment.app.n
    public void N(Bundle bundle) {
        Bundle bundle2;
        l lVar = new l(f0());
        this.X = lVar;
        if (this != lVar.f1641i) {
            lVar.f1641i = this;
            this.Q.a(lVar.f1645m);
        }
        l lVar2 = this.X;
        OnBackPressedDispatcher onBackPressedDispatcher = e0().f83i;
        if (lVar2.f1641i == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
        }
        lVar2.f1646n.b();
        onBackPressedDispatcher.a(lVar2.f1641i, lVar2.f1646n);
        lVar2.f1641i.a().b(lVar2.f1645m);
        lVar2.f1641i.a().a(lVar2.f1645m);
        l lVar3 = this.X;
        Boolean bool = this.Y;
        lVar3.f1647o = bool != null && bool.booleanValue();
        lVar3.h();
        this.Y = null;
        l lVar4 = this.X;
        s sVarF = f();
        if (lVar4.f1642j != g.b(sVarF)) {
            if (!lVar4.f1640h.isEmpty()) {
                throw new IllegalStateException("ViewModelStore should be set before setGraph call");
            }
            lVar4.f1642j = g.b(sVarF);
        }
        l lVar5 = this.X;
        lVar5.f1643k.a(new DialogFragmentNavigator(f0(), l()));
        r rVar = lVar5.f1643k;
        Context contextF0 = f0();
        b0 b0VarL = l();
        int i3 = this.f1425y;
        if (i3 == 0 || i3 == -1) {
            i3 = R.id.nav_host_fragment_container;
        }
        rVar.a(new a(contextF0, b0VarL, i3));
        if (bundle != null) {
            bundle2 = bundle.getBundle("android-support-nav:fragment:navControllerState");
            if (bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
                this.f1684b0 = true;
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(u());
                aVar.q(this);
                aVar.d();
            }
            this.f1683a0 = bundle.getInt("android-support-nav:fragment:graphId");
        } else {
            bundle2 = null;
        }
        if (bundle2 != null) {
            l lVar6 = this.X;
            Objects.requireNonNull(lVar6);
            bundle2.setClassLoader(lVar6.f1633a.getClassLoader());
            lVar6.f1637e = bundle2.getBundle("android-support-nav:controller:navigatorState");
            lVar6.f1638f = bundle2.getParcelableArray("android-support-nav:controller:backStack");
            lVar6.f1639g = bundle2.getBoolean("android-support-nav:controller:deepLinkHandled");
        }
        int i4 = this.f1683a0;
        if (i4 != 0) {
            this.X.g(i4, null);
        } else {
            Bundle bundle3 = this.f1409i;
            int i5 = bundle3 != null ? bundle3.getInt("android-support-nav:fragment:graphId") : 0;
            Bundle bundle4 = bundle3 != null ? bundle3.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
            if (i5 != 0) {
                this.X.g(i5, bundle4);
            }
        }
        super.N(bundle);
    }

    @Override // androidx.fragment.app.n
    public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentContainerView fragmentContainerView = new FragmentContainerView(layoutInflater.getContext());
        int i3 = this.f1425y;
        if (i3 == 0 || i3 == -1) {
            i3 = R.id.nav_host_fragment_container;
        }
        fragmentContainerView.setId(i3);
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.n
    public void P() {
        this.F = true;
        View view = this.Z;
        if (view != null && p.a(view) == this.X) {
            this.Z.setTag(R.id.nav_controller_view_tag, null);
        }
        this.Z = null;
    }

    @Override // androidx.fragment.app.n
    public void S(Context context, AttributeSet attributeSet, Bundle bundle) {
        super.S(context, attributeSet, bundle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.navigation.s.f1753b);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.f1683a0 = resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, c.f1687c);
        if (typedArrayObtainStyledAttributes2.getBoolean(0, false)) {
            this.f1684b0 = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.n
    public void T(boolean z3) {
        l lVar = this.X;
        if (lVar == null) {
            this.Y = Boolean.valueOf(z3);
        } else {
            lVar.f1647o = z3;
            lVar.h();
        }
    }

    @Override // androidx.fragment.app.n
    public void U(Bundle bundle) {
        Bundle bundle2;
        l lVar = this.X;
        Objects.requireNonNull(lVar);
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle3 = new Bundle();
        for (Map.Entry<String, q<? extends i>> entry : lVar.f1643k.f1751a.entrySet()) {
            String key = entry.getKey();
            Bundle bundleD = entry.getValue().d();
            if (bundleD != null) {
                arrayList.add(key);
                bundle3.putBundle(key, bundleD);
            }
        }
        if (arrayList.isEmpty()) {
            bundle2 = null;
        } else {
            bundle2 = new Bundle();
            bundle3.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle2.putBundle("android-support-nav:controller:navigatorState", bundle3);
        }
        if (!lVar.f1640h.isEmpty()) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[lVar.f1640h.size()];
            int i3 = 0;
            Iterator<e> it = lVar.f1640h.iterator();
            while (it.hasNext()) {
                parcelableArr[i3] = new f(it.next());
                i3++;
            }
            bundle2.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (lVar.f1639g) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android-support-nav:controller:deepLinkHandled", lVar.f1639g);
        }
        if (bundle2 != null) {
            bundle.putBundle("android-support-nav:fragment:navControllerState", bundle2);
        }
        if (this.f1684b0) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
        int i4 = this.f1683a0;
        if (i4 != 0) {
            bundle.putInt("android-support-nav:fragment:graphId", i4);
        }
    }

    @Override // androidx.fragment.app.n
    public void X(View view, Bundle bundle) {
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException("created host view " + view + " is not a ViewGroup");
        }
        view.setTag(R.id.nav_controller_view_tag, this.X);
        if (view.getParent() != null) {
            View view2 = (View) view.getParent();
            this.Z = view2;
            if (view2.getId() == this.f1425y) {
                this.Z.setTag(R.id.nav_controller_view_tag, this.X);
            }
        }
    }
}
