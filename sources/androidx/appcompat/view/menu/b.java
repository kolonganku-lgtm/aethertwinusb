package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.m0;
import androidx.appcompat.widget.n0;
import i0.o;
import i0.r;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j.d implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public i.a A;
    public ViewTreeObserver B;
    public PopupWindow.OnDismissListener C;
    public boolean D;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f243j;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f251r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f252s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f253t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f254u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f255v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f256w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f257x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f259z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<e> f244k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List<d> f245l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ViewTreeObserver.OnGlobalLayoutListener f246m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f247n = new ViewOnAttachStateChangeListenerC0007b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final m0 f248o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f249p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f250q = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f258y = false;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.a() || b.this.f245l.size() <= 0 || b.this.f245l.get(0).f267a.A) {
                return;
            }
            View view = b.this.f252s;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator<d> it = b.this.f245l.iterator();
            while (it.hasNext()) {
                it.next().f267a.i();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    public class ViewOnAttachStateChangeListenerC0007b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0007b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.B;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.B = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.B.removeGlobalOnLayoutListener(bVar.f246m);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements m0 {

        public class a implements Runnable {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ d f263d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ MenuItem f264e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ e f265f;

            public a(d dVar, MenuItem menuItem, e eVar) {
                this.f263d = dVar;
                this.f264e = menuItem;
                this.f265f = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f263d;
                if (dVar != null) {
                    b.this.D = true;
                    dVar.f268b.c(false);
                    b.this.D = false;
                }
                if (this.f264e.isEnabled() && this.f264e.hasSubMenu()) {
                    this.f265f.q(this.f264e, 4);
                }
            }
        }

        public c() {
        }

        @Override // androidx.appcompat.widget.m0
        public void g(e eVar, MenuItem menuItem) {
            b.this.f243j.removeCallbacksAndMessages(null);
            int size = b.this.f245l.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    i3 = -1;
                    break;
                } else if (eVar == b.this.f245l.get(i3).f268b) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 == -1) {
                return;
            }
            int i4 = i3 + 1;
            b.this.f243j.postAtTime(new a(i4 < b.this.f245l.size() ? b.this.f245l.get(i4) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.m0
        public void k(e eVar, MenuItem menuItem) {
            b.this.f243j.removeCallbacksAndMessages(eVar);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n0 f267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f269c;

        public d(n0 n0Var, e eVar, int i3) {
            this.f267a = n0Var;
            this.f268b = eVar;
            this.f269c = i3;
        }
    }

    public b(Context context, View view, int i3, int i4, boolean z3) {
        this.f238e = context;
        this.f251r = view;
        this.f240g = i3;
        this.f241h = i4;
        this.f242i = z3;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        this.f253t = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f239f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f243j = new Handler();
    }

    @Override // j.f
    public boolean a() {
        return this.f245l.size() > 0 && this.f245l.get(0).f267a.a();
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z3) {
        int size = this.f245l.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (eVar == this.f245l.get(i3).f268b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            return;
        }
        int i4 = i3 + 1;
        if (i4 < this.f245l.size()) {
            this.f245l.get(i4).f268b.c(false);
        }
        d dVarRemove = this.f245l.remove(i3);
        dVarRemove.f268b.t(this);
        if (this.D) {
            dVarRemove.f267a.B.setExitTransition(null);
            dVarRemove.f267a.B.setAnimationStyle(0);
        }
        dVarRemove.f267a.dismiss();
        int size2 = this.f245l.size();
        if (size2 > 0) {
            this.f253t = this.f245l.get(size2 - 1).f269c;
        } else {
            View view = this.f251r;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            this.f253t = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z3) {
                this.f245l.get(0).f268b.c(false);
                return;
            }
            return;
        }
        dismiss();
        i.a aVar = this.A;
        if (aVar != null) {
            aVar.b(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.B;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.B.removeGlobalOnLayoutListener(this.f246m);
            }
            this.B = null;
        }
        this.f252s.removeOnAttachStateChangeListener(this.f247n);
        this.C.onDismiss();
    }

    @Override // j.f
    public void dismiss() {
        int size = this.f245l.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f245l.toArray(new d[size]);
            for (int i3 = size - 1; i3 >= 0; i3--) {
                d dVar = dVarArr[i3];
                if (dVar.f267a.a()) {
                    dVar.f267a.dismiss();
                }
            }
        }
    }

    @Override // j.f
    public ListView e() {
        if (this.f245l.isEmpty()) {
            return null;
        }
        List<d> list = this.f245l;
        return list.get(list.size() - 1).f267a.f729f;
    }

    @Override // androidx.appcompat.view.menu.i
    public void f(i.a aVar) {
        this.A = aVar;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g(l lVar) {
        for (d dVar : this.f245l) {
            if (lVar == dVar.f268b) {
                dVar.f267a.f729f.requestFocus();
                return true;
            }
        }
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        lVar.b(this, this.f238e);
        if (a()) {
            y(lVar);
        } else {
            this.f244k.add(lVar);
        }
        i.a aVar = this.A;
        if (aVar != null) {
            aVar.c(lVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean h() {
        return false;
    }

    @Override // j.f
    public void i() {
        if (a()) {
            return;
        }
        Iterator<e> it = this.f244k.iterator();
        while (it.hasNext()) {
            y(it.next());
        }
        this.f244k.clear();
        View view = this.f251r;
        this.f252s = view;
        if (view != null) {
            boolean z3 = this.B == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.B = viewTreeObserver;
            if (z3) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f246m);
            }
            this.f252s.addOnAttachStateChangeListener(this.f247n);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public Parcelable j() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(boolean z3) {
        Iterator<d> it = this.f245l.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = it.next().f267a.f729f.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((androidx.appcompat.view.menu.d) adapter).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void m(Parcelable parcelable) {
    }

    @Override // j.d
    public void o(e eVar) {
        eVar.b(this, this.f238e);
        if (a()) {
            y(eVar);
        } else {
            this.f244k.add(eVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f245l.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f245l.get(i3);
            if (!dVar.f267a.a()) {
                break;
            } else {
                i3++;
            }
        }
        if (dVar != null) {
            dVar.f268b.c(false);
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
        if (this.f251r != view) {
            this.f251r = view;
            int i3 = this.f249p;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            this.f250q = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        }
    }

    @Override // j.d
    public void r(boolean z3) {
        this.f258y = z3;
    }

    @Override // j.d
    public void s(int i3) {
        if (this.f249p != i3) {
            this.f249p = i3;
            View view = this.f251r;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            this.f250q = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        }
    }

    @Override // j.d
    public void t(int i3) {
        this.f254u = true;
        this.f256w = i3;
    }

    @Override // j.d
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.C = onDismissListener;
    }

    @Override // j.d
    public void v(boolean z3) {
        this.f259z = z3;
    }

    @Override // j.d
    public void w(int i3) {
        this.f255v = true;
        this.f257x = i3;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:64:0x014f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0151  */
    /* JADX WARN: Code duplicated, block: B:68:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x015f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
    /* JADX WARN: Code duplicated, block: B:73:0x016a A[PHI: r4
      0x016a: PHI (r4v14 int) = (r4v13 int), (r4v5 int) binds: [B:72:0x0166, B:68:0x015c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x016c A[PHI: r4
      0x016c: PHI (r4v17 int) = (r4v5 int), (r4v19 int) binds: [B:71:0x0164, B:70:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0178  */
    /* JADX WARN: Code duplicated, block: B:78:0x017c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0184  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0193  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void y(e eVar) {
        d dVar;
        Rect rect;
        Rect rect2;
        int i3;
        boolean z3;
        int i4;
        Method method;
        MenuItem item;
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f238e);
        androidx.appcompat.view.menu.d dVar3 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f242i, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.f258y) {
            dVar3.f280f = true;
        } else if (a()) {
            dVar3.f280f = j.d.x(eVar);
        }
        View childAt = null;
        int iP = j.d.p(dVar3, null, this.f238e, this.f239f);
        n0 n0Var = new n0(this.f238e, null, this.f240g, this.f241h);
        n0Var.E = this.f248o;
        n0Var.f742s = this;
        n0Var.B.setOnDismissListener(this);
        n0Var.f741r = this.f251r;
        n0Var.f738o = this.f250q;
        n0Var.s(true);
        n0Var.B.setInputMethodMode(2);
        n0Var.o(dVar3);
        n0Var.r(iP);
        n0Var.f738o = this.f250q;
        if (this.f245l.size() > 0) {
            List<d> list = this.f245l;
            dVar = list.get(list.size() - 1);
            e eVar2 = dVar.f268b;
            int size = eVar2.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    item = null;
                    break;
                }
                item = eVar2.getItem(i5);
                if (item.hasSubMenu() && eVar == item.getSubMenu()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (item != null) {
                g0 g0Var = dVar.f267a.f729f;
                ListAdapter adapter = g0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    dVar2 = (androidx.appcompat.view.menu.d) adapter;
                    headersCount = 0;
                }
                int count = dVar2.getCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (item == dVar2.getItem(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1 && (firstVisiblePosition = (i6 + headersCount) - g0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < g0Var.getChildCount()) {
                    childAt = g0Var.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                if (Build.VERSION.SDK_INT <= 28) {
                    method = n0.F;
                    if (method != null) {
                        try {
                            method.invoke(n0Var.B, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    n0Var.B.setTouchModal(false);
                }
                n0Var.B.setEnterTransition(null);
                List<d> list2 = this.f245l;
                g0 g0Var2 = list2.get(list2.size() - 1).f267a.f729f;
                int[] iArr = new int[2];
                g0Var2.getLocationOnScreen(iArr);
                Rect rect3 = new Rect();
                this.f252s.getWindowVisibleDisplayFrame(rect3);
                i3 = (this.f253t == 1 ? iArr[0] - iP >= 0 : (g0Var2.getWidth() + iArr[0]) + iP > rect3.right) ? 0 : 1;
                if (i3 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f253t = i3;
                n0Var.f741r = childAt;
                if ((this.f250q & 5) == 5) {
                    if (z3) {
                        i4 = iP + 0;
                    } else {
                        iP = childAt.getWidth();
                        i4 = 0 - iP;
                    }
                } else if (z3) {
                    iP = childAt.getWidth();
                    i4 = iP + 0;
                } else {
                    i4 = 0 - iP;
                }
                n0Var.f732i = i4;
                n0Var.f737n = true;
                n0Var.f736m = true;
                n0Var.m(0);
            } else {
                if (this.f254u) {
                    n0Var.f732i = this.f256w;
                }
                if (this.f255v) {
                    n0Var.m(this.f257x);
                }
                rect = this.f4157d;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                n0Var.f749z = rect2;
            }
            this.f245l.add(new d(n0Var, eVar, this.f253t));
            n0Var.i();
            g0 g0Var3 = n0Var.f729f;
            g0Var3.setOnKeyListener(this);
            if (dVar == null || !this.f259z || eVar.f297m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) g0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.f297m);
            g0Var3.addHeaderView(frameLayout, null, false);
            n0Var.i();
            return;
        }
        dVar = null;
        childAt = null;
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                method = n0.F;
                if (method != null) {
                    method.invoke(n0Var.B, Boolean.FALSE);
                }
            } else {
                n0Var.B.setTouchModal(false);
            }
            n0Var.B.setEnterTransition(null);
            List<d> list3 = this.f245l;
            g0 g0Var4 = list3.get(list3.size() - 1).f267a.f729f;
            int[] iArr2 = new int[2];
            g0Var4.getLocationOnScreen(iArr2);
            Rect rect4 = new Rect();
            this.f252s.getWindowVisibleDisplayFrame(rect4);
            if (this.f253t == 1) {
            }
            if (i3 == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f253t = i3;
            n0Var.f741r = childAt;
            if ((this.f250q & 5) == 5) {
                if (z3) {
                    i4 = iP + 0;
                } else {
                    iP = childAt.getWidth();
                    i4 = 0 - iP;
                }
            } else if (z3) {
                iP = childAt.getWidth();
                i4 = iP + 0;
            } else {
                i4 = 0 - iP;
            }
            n0Var.f732i = i4;
            n0Var.f737n = true;
            n0Var.f736m = true;
            n0Var.m(0);
        } else {
            if (this.f254u) {
                n0Var.f732i = this.f256w;
            }
            if (this.f255v) {
                n0Var.m(this.f257x);
            }
            rect = this.f4157d;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            n0Var.f749z = rect2;
        }
        this.f245l.add(new d(n0Var, eVar, this.f253t));
        n0Var.i();
        g0 g0Var5 = n0Var.f729f;
        g0Var5.setOnKeyListener(this);
        if (dVar == null) {
        }
    }
}
