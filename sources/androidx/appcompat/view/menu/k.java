package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.n0;
import i0.o;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class k extends j.d implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n0 f359l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PopupWindow.OnDismissListener f362o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f363p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f364q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i.a f365r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ViewTreeObserver f366s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f367t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f368u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f369v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f371x;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ViewTreeObserver.OnGlobalLayoutListener f360m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f361n = new b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f370w = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (k.this.a()) {
                k kVar = k.this;
                if (kVar.f359l.A) {
                    return;
                }
                View view = kVar.f364q;
                if (view == null || !view.isShown()) {
                    k.this.dismiss();
                } else {
                    k.this.f359l.i();
                }
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = k.this.f366s;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    k.this.f366s = view.getViewTreeObserver();
                }
                k kVar = k.this;
                kVar.f366s.removeGlobalOnLayoutListener(kVar.f360m);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public k(Context context, e eVar, View view, int i3, int i4, boolean z3) {
        this.f352e = context;
        this.f353f = eVar;
        this.f355h = z3;
        this.f354g = new d(eVar, LayoutInflater.from(context), z3, R.layout.abc_popup_menu_item_layout);
        this.f357j = i3;
        this.f358k = i4;
        Resources resources = context.getResources();
        this.f356i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f363p = view;
        this.f359l = new n0(context, null, i3, i4);
        eVar.b(this, context);
    }

    @Override // j.f
    public boolean a() {
        return !this.f367t && this.f359l.a();
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z3) {
        if (eVar != this.f353f) {
            return;
        }
        dismiss();
        i.a aVar = this.f365r;
        if (aVar != null) {
            aVar.b(eVar, z3);
        }
    }

    @Override // j.f
    public void dismiss() {
        if (a()) {
            this.f359l.dismiss();
        }
    }

    @Override // j.f
    public ListView e() {
        return this.f359l.f729f;
    }

    @Override // androidx.appcompat.view.menu.i
    public void f(i.a aVar) {
        this.f365r = aVar;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g(l lVar) {
        boolean z3;
        if (lVar.hasVisibleItems()) {
            h hVar = new h(this.f352e, lVar, this.f364q, this.f355h, this.f357j, this.f358k);
            hVar.d(this.f365r);
            boolean zX = j.d.x(lVar);
            hVar.f346h = zX;
            j.d dVar = hVar.f348j;
            if (dVar != null) {
                dVar.r(zX);
            }
            hVar.f349k = this.f362o;
            this.f362o = null;
            this.f353f.c(false);
            n0 n0Var = this.f359l;
            int width = n0Var.f732i;
            int i3 = !n0Var.f735l ? 0 : n0Var.f733j;
            int i4 = this.f370w;
            View view = this.f363p;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if ((Gravity.getAbsoluteGravity(i4, view.getLayoutDirection()) & 7) == 5) {
                width += this.f363p.getWidth();
            }
            if (hVar.b()) {
                z3 = true;
            } else if (hVar.f344f == null) {
                z3 = false;
            } else {
                hVar.e(width, i3, true, true);
                z3 = true;
            }
            if (z3) {
                i.a aVar = this.f365r;
                if (aVar != null) {
                    aVar.c(lVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean h() {
        return false;
    }

    @Override // j.f
    public void i() {
        View view;
        boolean z3 = true;
        if (!a()) {
            if (this.f367t || (view = this.f363p) == null) {
                z3 = false;
            } else {
                this.f364q = view;
                this.f359l.B.setOnDismissListener(this);
                n0 n0Var = this.f359l;
                n0Var.f742s = this;
                n0Var.s(true);
                View view2 = this.f364q;
                boolean z4 = this.f366s == null;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                this.f366s = viewTreeObserver;
                if (z4) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f360m);
                }
                view2.addOnAttachStateChangeListener(this.f361n);
                n0 n0Var2 = this.f359l;
                n0Var2.f741r = view2;
                n0Var2.f738o = this.f370w;
                if (!this.f368u) {
                    this.f369v = j.d.p(this.f354g, null, this.f352e, this.f356i);
                    this.f368u = true;
                }
                this.f359l.r(this.f369v);
                this.f359l.B.setInputMethodMode(2);
                n0 n0Var3 = this.f359l;
                Rect rect = this.f4157d;
                Objects.requireNonNull(n0Var3);
                n0Var3.f749z = rect != null ? new Rect(rect) : null;
                this.f359l.i();
                g0 g0Var = this.f359l.f729f;
                g0Var.setOnKeyListener(this);
                if (this.f371x && this.f353f.f297m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f352e).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) g0Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                    if (textView != null) {
                        textView.setText(this.f353f.f297m);
                    }
                    frameLayout.setEnabled(false);
                    g0Var.addHeaderView(frameLayout, null, false);
                }
                this.f359l.o(this.f354g);
                this.f359l.i();
            }
        }
        if (!z3) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public Parcelable j() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(boolean z3) {
        this.f368u = false;
        d dVar = this.f354g;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void m(Parcelable parcelable) {
    }

    @Override // j.d
    public void o(e eVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f367t = true;
        this.f353f.c(true);
        ViewTreeObserver viewTreeObserver = this.f366s;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f366s = this.f364q.getViewTreeObserver();
            }
            this.f366s.removeGlobalOnLayoutListener(this.f360m);
            this.f366s = null;
        }
        this.f364q.removeOnAttachStateChangeListener(this.f361n);
        PopupWindow.OnDismissListener onDismissListener = this.f362o;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i3 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // j.d
    public void q(View view) {
        this.f363p = view;
    }

    @Override // j.d
    public void r(boolean z3) {
        this.f354g.f280f = z3;
    }

    @Override // j.d
    public void s(int i3) {
        this.f370w = i3;
    }

    @Override // j.d
    public void t(int i3) {
        this.f359l.f732i = i3;
    }

    @Override // j.d
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f362o = onDismissListener;
    }

    @Override // j.d
    public void v(boolean z3) {
        this.f371x = z3;
    }

    @Override // j.d
    public void w(int i3) {
        n0 n0Var = this.f359l;
        n0Var.f733j = i3;
        n0Var.f735l = true;
    }
}
