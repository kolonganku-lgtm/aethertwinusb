package e;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.e0;
import i0.t;
import i0.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class s extends e.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f3475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f3476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f3477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f3478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f3479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f3480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f3482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i.a f3483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i.a.InterfaceC0053a f3484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<e.a.b> f3486m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3487n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3488o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3489p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3490q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3491r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3492s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i.h f3493t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3494u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3495v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final i0.s f3496w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i0.s f3497x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u f3498y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Interpolator f3473z = new AccelerateInterpolator();
    public static final Interpolator A = new DecelerateInterpolator();

    public class a extends t {
        public a() {
        }

        @Override // i0.s
        public void a(View view) {
            View view2;
            s sVar = s.this;
            if (sVar.f3489p && (view2 = sVar.f3480g) != null) {
                view2.setTranslationY(0.0f);
                s.this.f3477d.setTranslationY(0.0f);
            }
            s.this.f3477d.setVisibility(8);
            s.this.f3477d.setTransitioning(false);
            s sVar2 = s.this;
            sVar2.f3493t = null;
            i.a.InterfaceC0053a interfaceC0053a = sVar2.f3484k;
            if (interfaceC0053a != null) {
                interfaceC0053a.c(sVar2.f3483j);
                sVar2.f3483j = null;
                sVar2.f3484k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = s.this.f3476c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                actionBarOverlayLayout.requestApplyInsets();
            }
        }
    }

    public class b extends t {
        public b() {
        }

        @Override // i0.s
        public void a(View view) {
            s sVar = s.this;
            sVar.f3493t = null;
            sVar.f3477d.requestLayout();
        }
    }

    public class c implements u {
        public c() {
        }
    }

    public class d extends i.a implements androidx.appcompat.view.menu.e.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Context f3502f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final androidx.appcompat.view.menu.e f3503g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public i.a.InterfaceC0053a f3504h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public WeakReference<View> f3505i;

        public d(Context context, i.a.InterfaceC0053a interfaceC0053a) {
            this.f3502f = context;
            this.f3504h = interfaceC0053a;
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            eVar.f296l = 1;
            this.f3503g = eVar;
            eVar.f289e = this;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void a(androidx.appcompat.view.menu.e eVar) {
            if (this.f3504h == null) {
                return;
            }
            i();
            androidx.appcompat.widget.c cVar = s.this.f3479f.f565g;
            if (cVar != null) {
                cVar.q();
            }
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean b(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            i.a.InterfaceC0053a interfaceC0053a = this.f3504h;
            if (interfaceC0053a != null) {
                return interfaceC0053a.b(this, menuItem);
            }
            return false;
        }

        @Override // i.a
        public void c() {
            s sVar = s.this;
            if (sVar.f3482i != this) {
                return;
            }
            if (!sVar.f3490q) {
                this.f3504h.c(this);
            } else {
                sVar.f3483j = this;
                sVar.f3484k = this.f3504h;
            }
            this.f3504h = null;
            s.this.r(false);
            ActionBarContextView actionBarContextView = s.this.f3479f;
            if (actionBarContextView.f387n == null) {
                actionBarContextView.h();
            }
            s.this.f3478e.s().sendAccessibilityEvent(32);
            s sVar2 = s.this;
            sVar2.f3476c.setHideOnContentScrollEnabled(sVar2.f3495v);
            s.this.f3482i = null;
        }

        @Override // i.a
        public View d() {
            WeakReference<View> weakReference = this.f3505i;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // i.a
        public Menu e() {
            return this.f3503g;
        }

        @Override // i.a
        public MenuInflater f() {
            return new i.g(this.f3502f);
        }

        @Override // i.a
        public CharSequence g() {
            return s.this.f3479f.getSubtitle();
        }

        @Override // i.a
        public CharSequence h() {
            return s.this.f3479f.getTitle();
        }

        @Override // i.a
        public void i() {
            if (s.this.f3482i != this) {
                return;
            }
            this.f3503g.y();
            try {
                this.f3504h.a(this, this.f3503g);
            } finally {
                this.f3503g.x();
            }
        }

        @Override // i.a
        public boolean j() {
            return s.this.f3479f.f395v;
        }

        @Override // i.a
        public void k(View view) {
            s.this.f3479f.setCustomView(view);
            this.f3505i = new WeakReference<>(view);
        }

        @Override // i.a
        public void l(int i3) {
            s.this.f3479f.setSubtitle(s.this.f3474a.getResources().getString(i3));
        }

        @Override // i.a
        public void m(CharSequence charSequence) {
            s.this.f3479f.setSubtitle(charSequence);
        }

        @Override // i.a
        public void n(int i3) {
            s.this.f3479f.setTitle(s.this.f3474a.getResources().getString(i3));
        }

        @Override // i.a
        public void o(CharSequence charSequence) {
            s.this.f3479f.setTitle(charSequence);
        }

        @Override // i.a
        public void p(boolean z3) {
            this.f3969e = z3;
            s.this.f3479f.setTitleOptional(z3);
        }
    }

    public s(Activity activity, boolean z3) {
        new ArrayList();
        this.f3486m = new ArrayList<>();
        this.f3488o = 0;
        this.f3489p = true;
        this.f3492s = true;
        this.f3496w = new a();
        this.f3497x = new b();
        this.f3498y = new c();
        View decorView = activity.getWindow().getDecorView();
        s(decorView);
        if (z3) {
            return;
        }
        this.f3480g = decorView.findViewById(R.id.content);
    }

    @Override // e.a
    public boolean b() {
        e0 e0Var = this.f3478e;
        if (e0Var == null || !e0Var.p()) {
            return false;
        }
        this.f3478e.collapseActionView();
        return true;
    }

    @Override // e.a
    public void c(boolean z3) {
        if (z3 == this.f3485l) {
            return;
        }
        this.f3485l = z3;
        int size = this.f3486m.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3486m.get(i3).a(z3);
        }
    }

    @Override // e.a
    public int d() {
        return this.f3478e.l();
    }

    @Override // e.a
    public Context e() {
        if (this.f3475b == null) {
            TypedValue typedValue = new TypedValue();
            this.f3474a.getTheme().resolveAttribute(xyz.aethersx2.custom.R.attr.actionBarWidgetTheme, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                this.f3475b = new ContextThemeWrapper(this.f3474a, i3);
            } else {
                this.f3475b = this.f3474a;
            }
        }
        return this.f3475b;
    }

    @Override // e.a
    public void g(Configuration configuration) {
        t(this.f3474a.getResources().getBoolean(xyz.aethersx2.custom.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // e.a
    public boolean i(int i3, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.e eVar;
        d dVar = this.f3482i;
        if (dVar == null || (eVar = dVar.f3503g) == null) {
            return false;
        }
        eVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return eVar.performShortcut(i3, keyEvent, 0);
    }

    @Override // e.a
    public void l(boolean z3) {
        if (this.f3481h) {
            return;
        }
        m(z3);
    }

    @Override // e.a
    public void m(boolean z3) {
        int i3 = z3 ? 4 : 0;
        int iL = this.f3478e.l();
        this.f3481h = true;
        this.f3478e.w((i3 & 4) | ((-5) & iL));
    }

    @Override // e.a
    public void n(boolean z3) {
        i.h hVar;
        this.f3494u = z3;
        if (z3 || (hVar = this.f3493t) == null) {
            return;
        }
        hVar.a();
    }

    @Override // e.a
    public void o(int i3) {
        this.f3478e.setTitle(this.f3474a.getString(i3));
    }

    @Override // e.a
    public void p(CharSequence charSequence) {
        this.f3478e.setWindowTitle(charSequence);
    }

    @Override // e.a
    public i.a q(i.a.InterfaceC0053a interfaceC0053a) {
        d dVar = this.f3482i;
        if (dVar != null) {
            dVar.c();
        }
        this.f3476c.setHideOnContentScrollEnabled(false);
        this.f3479f.h();
        d dVar2 = new d(this.f3479f.getContext(), interfaceC0053a);
        dVar2.f3503g.y();
        try {
            boolean zD = dVar2.f3504h.d(dVar2, dVar2.f3503g);
            dVar2.f3503g.x();
            if (!zD) {
                return null;
            }
            this.f3482i = dVar2;
            dVar2.i();
            this.f3479f.f(dVar2);
            r(true);
            this.f3479f.sendAccessibilityEvent(32);
            return dVar2;
        } catch (Throwable th) {
            dVar2.f3503g.x();
            throw th;
        }
    }

    public void r(boolean z3) {
        i0.r rVarK;
        i0.r rVarE;
        if (z3) {
            if (!this.f3491r) {
                this.f3491r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f3476c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                u(false);
            }
        } else if (this.f3491r) {
            this.f3491r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f3476c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            u(false);
        }
        ActionBarContainer actionBarContainer = this.f3477d;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        if (!actionBarContainer.isLaidOut()) {
            if (z3) {
                this.f3478e.m(4);
                this.f3479f.setVisibility(0);
                return;
            } else {
                this.f3478e.m(0);
                this.f3479f.setVisibility(8);
                return;
            }
        }
        if (z3) {
            rVarE = this.f3478e.k(4, 100L);
            rVarK = this.f3479f.e(0, 200L);
        } else {
            rVarK = this.f3478e.k(0, 200L);
            rVarE = this.f3479f.e(8, 100L);
        }
        i.h hVar = new i.h();
        hVar.f4022a.add(rVarE);
        View view = rVarE.f4078a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = rVarK.f4078a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        hVar.f4022a.add(rVarK);
        hVar.b();
    }

    public final void s(View view) {
        e0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(xyz.aethersx2.custom.R.id.decor_content_parent);
        this.f3476c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(xyz.aethersx2.custom.R.id.action_bar);
        if (callbackFindViewById instanceof e0) {
            wrapper = (e0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                StringBuilder sbA = android.support.v4.media.b.a("Can't make a decor toolbar out of ");
                sbA.append(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null");
                throw new IllegalStateException(sbA.toString());
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f3478e = wrapper;
        this.f3479f = (ActionBarContextView) view.findViewById(xyz.aethersx2.custom.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(xyz.aethersx2.custom.R.id.action_bar_container);
        this.f3477d = actionBarContainer;
        e0 e0Var = this.f3478e;
        if (e0Var == null || this.f3479f == null || actionBarContainer == null) {
            throw new IllegalStateException(s.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f3474a = e0Var.g();
        boolean z3 = (this.f3478e.l() & 4) != 0;
        if (z3) {
            this.f3481h = true;
        }
        Context context = this.f3474a;
        this.f3478e.t((context.getApplicationInfo().targetSdkVersion < 14) || z3);
        t(context.getResources().getBoolean(xyz.aethersx2.custom.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f3474a.obtainStyledAttributes(null, d.b.f3282a, xyz.aethersx2.custom.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f3476c;
            if (!actionBarOverlayLayout2.f405k) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f3495v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f3477d;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void t(boolean z3) {
        this.f3487n = z3;
        if (z3) {
            this.f3477d.setTabContainer(null);
            this.f3478e.r(null);
        } else {
            this.f3478e.r(null);
            this.f3477d.setTabContainer(null);
        }
        boolean z4 = this.f3478e.x() == 2;
        this.f3478e.v(!this.f3487n && z4);
        this.f3476c.setHasNonEmbeddedTabs(!this.f3487n && z4);
    }

    public final void u(boolean z3) {
        View view;
        View view2;
        View view3;
        if (!(this.f3491r || !this.f3490q)) {
            if (this.f3492s) {
                this.f3492s = false;
                i.h hVar = this.f3493t;
                if (hVar != null) {
                    hVar.a();
                }
                if (this.f3488o != 0 || (!this.f3494u && !z3)) {
                    this.f3496w.a(null);
                    return;
                }
                this.f3477d.setAlpha(1.0f);
                this.f3477d.setTransitioning(true);
                i.h hVar2 = new i.h();
                float f4 = -this.f3477d.getHeight();
                if (z3) {
                    int[] iArr = {0, 0};
                    this.f3477d.getLocationInWindow(iArr);
                    f4 -= iArr[1];
                }
                i0.r rVarB = i0.o.b(this.f3477d);
                rVarB.g(f4);
                rVarB.f(this.f3498y);
                if (!hVar2.f4026e) {
                    hVar2.f4022a.add(rVarB);
                }
                if (this.f3489p && (view = this.f3480g) != null) {
                    i0.r rVarB2 = i0.o.b(view);
                    rVarB2.g(f4);
                    if (!hVar2.f4026e) {
                        hVar2.f4022a.add(rVarB2);
                    }
                }
                Interpolator interpolator = f3473z;
                boolean z4 = hVar2.f4026e;
                if (!z4) {
                    hVar2.f4024c = interpolator;
                }
                if (!z4) {
                    hVar2.f4023b = 250L;
                }
                i0.s sVar = this.f3496w;
                if (!z4) {
                    hVar2.f4025d = sVar;
                }
                this.f3493t = hVar2;
                hVar2.b();
                return;
            }
            return;
        }
        if (this.f3492s) {
            return;
        }
        this.f3492s = true;
        i.h hVar3 = this.f3493t;
        if (hVar3 != null) {
            hVar3.a();
        }
        this.f3477d.setVisibility(0);
        if (this.f3488o == 0 && (this.f3494u || z3)) {
            this.f3477d.setTranslationY(0.0f);
            float f5 = -this.f3477d.getHeight();
            if (z3) {
                int[] iArr2 = {0, 0};
                this.f3477d.getLocationInWindow(iArr2);
                f5 -= iArr2[1];
            }
            this.f3477d.setTranslationY(f5);
            i.h hVar4 = new i.h();
            i0.r rVarB3 = i0.o.b(this.f3477d);
            rVarB3.g(0.0f);
            rVarB3.f(this.f3498y);
            if (!hVar4.f4026e) {
                hVar4.f4022a.add(rVarB3);
            }
            if (this.f3489p && (view3 = this.f3480g) != null) {
                view3.setTranslationY(f5);
                i0.r rVarB4 = i0.o.b(this.f3480g);
                rVarB4.g(0.0f);
                if (!hVar4.f4026e) {
                    hVar4.f4022a.add(rVarB4);
                }
            }
            Interpolator interpolator2 = A;
            boolean z5 = hVar4.f4026e;
            if (!z5) {
                hVar4.f4024c = interpolator2;
            }
            if (!z5) {
                hVar4.f4023b = 250L;
            }
            i0.s sVar2 = this.f3497x;
            if (!z5) {
                hVar4.f4025d = sVar2;
            }
            this.f3493t = hVar4;
            hVar4.b();
        } else {
            this.f3477d.setAlpha(1.0f);
            this.f3477d.setTranslationY(0.0f);
            if (this.f3489p && (view2 = this.f3480g) != null) {
                view2.setTranslationY(0.0f);
            }
            this.f3497x.a(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f3476c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public s(Dialog dialog) {
        new ArrayList();
        this.f3486m = new ArrayList<>();
        this.f3488o = 0;
        this.f3489p = true;
        this.f3492s = true;
        this.f3496w = new a();
        this.f3497x = new b();
        this.f3498y = new c();
        s(dialog.getWindow().getDecorView());
    }
}
