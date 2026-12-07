package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar.d;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class d1 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f636k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window.Callback f637l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f638m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f639n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f640o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f641p;

    public class a extends i0.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f642a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f643b;

        public a(int i3) {
            this.f643b = i3;
        }

        @Override // i0.s
        public void a(View view) {
            if (this.f642a) {
                return;
            }
            d1.this.f626a.setVisibility(this.f643b);
        }

        @Override // i0.t, i0.s
        public void b(View view) {
            d1.this.f626a.setVisibility(0);
        }

        @Override // i0.t, i0.s
        public void c(View view) {
            this.f642a = true;
        }
    }

    public d1(Toolbar toolbar, boolean z3) {
        Drawable drawable;
        this.f640o = 0;
        this.f626a = toolbar;
        this.f634i = toolbar.getTitle();
        this.f635j = toolbar.getSubtitle();
        this.f633h = this.f634i != null;
        this.f632g = toolbar.getNavigationIcon();
        b1 b1VarQ = b1.q(toolbar.getContext(), null, d.b.f3282a, R.attr.actionBarStyle, 0);
        int i3 = 15;
        this.f641p = b1VarQ.g(15);
        if (z3) {
            CharSequence charSequenceN = b1VarQ.n(27);
            if (!TextUtils.isEmpty(charSequenceN)) {
                setTitle(charSequenceN);
            }
            CharSequence charSequenceN2 = b1VarQ.n(25);
            if (!TextUtils.isEmpty(charSequenceN2)) {
                this.f635j = charSequenceN2;
                if ((this.f627b & 8) != 0) {
                    this.f626a.setSubtitle(charSequenceN2);
                }
            }
            Drawable drawableG = b1VarQ.g(20);
            if (drawableG != null) {
                this.f631f = drawableG;
                A();
            }
            Drawable drawableG2 = b1VarQ.g(17);
            if (drawableG2 != null) {
                this.f630e = drawableG2;
                A();
            }
            if (this.f632g == null && (drawable = this.f641p) != null) {
                this.f632g = drawable;
                z();
            }
            w(b1VarQ.j(10, 0));
            int iL = b1VarQ.l(9, 0);
            if (iL != 0) {
                View viewInflate = LayoutInflater.from(this.f626a.getContext()).inflate(iL, (ViewGroup) this.f626a, false);
                View view = this.f629d;
                if (view != null && (this.f627b & 16) != 0) {
                    this.f626a.removeView(view);
                }
                this.f629d = viewInflate;
                if (viewInflate != null && (this.f627b & 16) != 0) {
                    this.f626a.addView(viewInflate);
                }
                w(this.f627b | 16);
            }
            int iK = b1VarQ.k(13, 0);
            if (iK > 0) {
                ViewGroup.LayoutParams layoutParams = this.f626a.getLayoutParams();
                layoutParams.height = iK;
                this.f626a.setLayoutParams(layoutParams);
            }
            int iE = b1VarQ.e(7, -1);
            int iE2 = b1VarQ.e(3, -1);
            if (iE >= 0 || iE2 >= 0) {
                Toolbar toolbar2 = this.f626a;
                int iMax = Math.max(iE, 0);
                int iMax2 = Math.max(iE2, 0);
                toolbar2.d();
                toolbar2.f544w.a(iMax, iMax2);
            }
            int iL2 = b1VarQ.l(28, 0);
            if (iL2 != 0) {
                Toolbar toolbar3 = this.f626a;
                Context context = toolbar3.getContext();
                toolbar3.f536o = iL2;
                TextView textView = toolbar3.f526e;
                if (textView != null) {
                    textView.setTextAppearance(context, iL2);
                }
            }
            int iL3 = b1VarQ.l(26, 0);
            if (iL3 != 0) {
                Toolbar toolbar4 = this.f626a;
                Context context2 = toolbar4.getContext();
                toolbar4.f537p = iL3;
                TextView textView2 = toolbar4.f527f;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, iL3);
                }
            }
            int iL4 = b1VarQ.l(22, 0);
            if (iL4 != 0) {
                this.f626a.setPopupTheme(iL4);
            }
        } else {
            if (this.f626a.getNavigationIcon() != null) {
                this.f641p = this.f626a.getNavigationIcon();
            } else {
                i3 = 11;
            }
            this.f627b = i3;
        }
        b1VarQ.f594b.recycle();
        if (R.string.abc_action_bar_up_description != this.f640o) {
            this.f640o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(this.f626a.getNavigationContentDescription())) {
                int i4 = this.f640o;
                this.f636k = i4 != 0 ? g().getString(i4) : null;
                y();
            }
        }
        this.f636k = this.f626a.getNavigationContentDescription();
        this.f626a.setNavigationOnClickListener(new c1(this));
    }

    public final void A() {
        Drawable drawable;
        int i3 = this.f627b;
        if ((i3 & 2) == 0) {
            drawable = null;
        } else if ((i3 & 1) == 0 || (drawable = this.f631f) == null) {
            drawable = this.f630e;
        }
        this.f626a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.e0
    public boolean a() {
        return this.f626a.v();
    }

    @Override // androidx.appcompat.widget.e0
    public void b(Menu menu, androidx.appcompat.view.menu.i.a aVar) {
        androidx.appcompat.view.menu.g gVar;
        if (this.f639n == null) {
            c cVar = new c(this.f626a.getContext());
            this.f639n = cVar;
            cVar.f237l = R.id.action_menu_presenter;
        }
        c cVar2 = this.f639n;
        cVar2.f233h = aVar;
        Toolbar toolbar = this.f626a;
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
        if (eVar == null && toolbar.f525d == null) {
            return;
        }
        toolbar.f();
        androidx.appcompat.view.menu.e eVar2 = toolbar.f525d.f424s;
        if (eVar2 == eVar) {
            return;
        }
        if (eVar2 != null) {
            eVar2.t(toolbar.M);
            eVar2.t(toolbar.N);
        }
        if (toolbar.N == null) {
            toolbar.N = toolbar.new d();
        }
        cVar2.f604u = true;
        if (eVar != null) {
            eVar.b(cVar2, toolbar.f534m);
            eVar.b(toolbar.N, toolbar.f534m);
        } else {
            cVar2.l(toolbar.f534m, null);
            Toolbar.d dVar = toolbar.N;
            androidx.appcompat.view.menu.e eVar3 = dVar.f551d;
            if (eVar3 != null && (gVar = dVar.f552e) != null) {
                eVar3.d(gVar);
            }
            dVar.f551d = null;
            cVar2.k(true);
            toolbar.N.k(true);
        }
        toolbar.f525d.setPopupTheme(toolbar.f535n);
        toolbar.f525d.setPresenter(cVar2);
        toolbar.M = cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    @Override // androidx.appcompat.widget.e0
    public boolean c() {
        boolean z3;
        ActionMenuView actionMenuView = this.f626a.f525d;
        if (actionMenuView != null) {
            c cVar = actionMenuView.f428w;
            if (cVar == null) {
                z3 = false;
            } else {
                if (cVar.f608y != null || cVar.p()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.widget.e0
    public void collapseActionView() {
        Toolbar.d dVar = this.f626a.N;
        androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.f552e;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    @Override // androidx.appcompat.widget.e0
    public void d() {
        this.f638m = true;
    }

    @Override // androidx.appcompat.widget.e0
    public boolean e() {
        return this.f626a.p();
    }

    @Override // androidx.appcompat.widget.e0
    public boolean f() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f626a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f525d) != null && actionMenuView.f427v;
    }

    @Override // androidx.appcompat.widget.e0
    public Context g() {
        return this.f626a.getContext();
    }

    @Override // androidx.appcompat.widget.e0
    public CharSequence getTitle() {
        return this.f626a.getTitle();
    }

    @Override // androidx.appcompat.widget.e0
    public boolean h() {
        ActionMenuView actionMenuView = this.f626a.f525d;
        if (actionMenuView != null) {
            c cVar = actionMenuView.f428w;
            if (cVar != null && cVar.i()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.widget.e0
    public void i() {
        c cVar;
        ActionMenuView actionMenuView = this.f626a.f525d;
        if (actionMenuView == null || (cVar = actionMenuView.f428w) == null) {
            return;
        }
        cVar.a();
    }

    @Override // androidx.appcompat.widget.e0
    public void j(androidx.appcompat.view.menu.i.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        Toolbar toolbar = this.f626a;
        toolbar.O = aVar;
        toolbar.P = aVar2;
        ActionMenuView actionMenuView = toolbar.f525d;
        if (actionMenuView != null) {
            actionMenuView.f429x = aVar;
            actionMenuView.f430y = aVar2;
        }
    }

    @Override // androidx.appcompat.widget.e0
    public i0.r k(int i3, long j3) {
        i0.r rVarB = i0.o.b(this.f626a);
        rVarB.a(i3 == 0 ? 1.0f : 0.0f);
        rVarB.c(j3);
        a aVar = new a(i3);
        View view = rVarB.f4078a.get();
        if (view != null) {
            rVarB.e(view, aVar);
        }
        return rVarB;
    }

    @Override // androidx.appcompat.widget.e0
    public int l() {
        return this.f627b;
    }

    @Override // androidx.appcompat.widget.e0
    public void m(int i3) {
        this.f626a.setVisibility(i3);
    }

    @Override // androidx.appcompat.widget.e0
    public void n() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.e0
    public Menu o() {
        return this.f626a.getMenu();
    }

    @Override // androidx.appcompat.widget.e0
    public boolean p() {
        Toolbar.d dVar = this.f626a.N;
        return (dVar == null || dVar.f552e == null) ? false : true;
    }

    @Override // androidx.appcompat.widget.e0
    public void q(int i3) {
        this.f631f = i3 != 0 ? f.a.a(g(), i3) : null;
        A();
    }

    @Override // androidx.appcompat.widget.e0
    public void r(u0 u0Var) {
        View view = this.f628c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f626a;
            if (parent == toolbar) {
                toolbar.removeView(this.f628c);
            }
        }
        this.f628c = null;
    }

    @Override // androidx.appcompat.widget.e0
    public ViewGroup s() {
        return this.f626a;
    }

    @Override // androidx.appcompat.widget.e0
    public void setIcon(int i3) {
        this.f630e = i3 != 0 ? f.a.a(g(), i3) : null;
        A();
    }

    @Override // androidx.appcompat.widget.e0
    public void setTitle(CharSequence charSequence) {
        this.f633h = true;
        this.f634i = charSequence;
        if ((this.f627b & 8) != 0) {
            this.f626a.setTitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public void setWindowCallback(Window.Callback callback) {
        this.f637l = callback;
    }

    @Override // androidx.appcompat.widget.e0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f633h) {
            return;
        }
        this.f634i = charSequence;
        if ((this.f627b & 8) != 0) {
            this.f626a.setTitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public void t(boolean z3) {
    }

    @Override // androidx.appcompat.widget.e0
    public void u() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.e0
    public void v(boolean z3) {
        this.f626a.setCollapsible(z3);
    }

    @Override // androidx.appcompat.widget.e0
    public void w(int i3) {
        View view;
        int i4 = this.f627b ^ i3;
        this.f627b = i3;
        if (i4 != 0) {
            if ((i4 & 4) != 0) {
                if ((i3 & 4) != 0) {
                    y();
                }
                z();
            }
            if ((i4 & 3) != 0) {
                A();
            }
            if ((i4 & 8) != 0) {
                if ((i3 & 8) != 0) {
                    this.f626a.setTitle(this.f634i);
                    this.f626a.setSubtitle(this.f635j);
                } else {
                    this.f626a.setTitle((CharSequence) null);
                    this.f626a.setSubtitle((CharSequence) null);
                }
            }
            if ((i4 & 16) == 0 || (view = this.f629d) == null) {
                return;
            }
            if ((i3 & 16) != 0) {
                this.f626a.addView(view);
            } else {
                this.f626a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.e0
    public int x() {
        return 0;
    }

    public final void y() {
        if ((this.f627b & 4) != 0) {
            if (TextUtils.isEmpty(this.f636k)) {
                this.f626a.setNavigationContentDescription(this.f640o);
            } else {
                this.f626a.setNavigationContentDescription(this.f636k);
            }
        }
    }

    public final void z() {
        if ((this.f627b & 4) == 0) {
            this.f626a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f626a;
        Drawable drawable = this.f632g;
        if (drawable == null) {
            drawable = this.f641p;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.e0
    public void setIcon(Drawable drawable) {
        this.f630e = drawable;
        A();
    }
}
