package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements j.f {
    public static Method C;
    public static Method D;
    public boolean A;
    public PopupWindow B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ListAdapter f728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g0 f729f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f733j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f736m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f737n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public DataSetObserver f740q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f741r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AdapterView.OnItemClickListener f742s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Handler f747x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Rect f749z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f730g = -2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f731h = -2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f734k = 1002;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f738o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f739p = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f743t = new e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d f744u = new d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final c f745v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f746w = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f748y = new Rect();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0 g0Var = l0.this.f729f;
            if (g0Var != null) {
                g0Var.setListSelectionHidden(true);
                g0Var.requestLayout();
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (l0.this.a()) {
                l0.this.i();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            l0.this.dismiss();
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i3, int i4, int i5) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i3) {
            if (i3 == 1) {
                if ((l0.this.B.getInputMethodMode() == 2) || l0.this.B.getContentView() == null) {
                    return;
                }
                l0 l0Var = l0.this;
                l0Var.f747x.removeCallbacks(l0Var.f743t);
                l0.this.f743t.run();
            }
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x3 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = l0.this.B) != null && popupWindow.isShowing() && x3 >= 0 && x3 < l0.this.B.getWidth() && y3 >= 0 && y3 < l0.this.B.getHeight()) {
                l0 l0Var = l0.this;
                l0Var.f747x.postDelayed(l0Var.f743t, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            l0 l0Var2 = l0.this;
            l0Var2.f747x.removeCallbacks(l0Var2.f743t);
            return false;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0 g0Var = l0.this.f729f;
            if (g0Var != null) {
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                if (!g0Var.isAttachedToWindow() || l0.this.f729f.getCount() <= l0.this.f729f.getChildCount()) {
                    return;
                }
                int childCount = l0.this.f729f.getChildCount();
                l0 l0Var = l0.this;
                if (childCount <= l0Var.f739p) {
                    l0Var.B.setInputMethodMode(2);
                    l0.this.i();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                C = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                D = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public l0(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f727d = context;
        this.f747x = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.f3295n, i3, i4);
        this.f732i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f733j = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f735l = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        p pVar = new p(context, attributeSet, i3, i4);
        this.B = pVar;
        pVar.setInputMethodMode(1);
    }

    @Override // j.f
    public boolean a() {
        return this.B.isShowing();
    }

    public void c(int i3) {
        this.f732i = i3;
    }

    public int d() {
        return this.f732i;
    }

    @Override // j.f
    public void dismiss() {
        this.B.dismiss();
        this.B.setContentView(null);
        this.f729f = null;
        this.f747x.removeCallbacks(this.f743t);
    }

    @Override // j.f
    public ListView e() {
        return this.f729f;
    }

    @Override // j.f
    public void i() {
        int i3;
        int iMakeMeasureSpec;
        int paddingBottom;
        g0 g0Var;
        if (this.f729f == null) {
            g0 g0VarQ = q(this.f727d, !this.A);
            this.f729f = g0VarQ;
            g0VarQ.setAdapter(this.f728e);
            this.f729f.setOnItemClickListener(this.f742s);
            this.f729f.setFocusable(true);
            this.f729f.setFocusableInTouchMode(true);
            this.f729f.setOnItemSelectedListener(new k0(this));
            this.f729f.setOnScrollListener(this.f745v);
            this.B.setContentView(this.f729f);
        }
        Drawable background = this.B.getBackground();
        if (background != null) {
            background.getPadding(this.f748y);
            Rect rect = this.f748y;
            int i4 = rect.top;
            i3 = rect.bottom + i4;
            if (!this.f735l) {
                this.f733j = -i4;
            }
        } else {
            this.f748y.setEmpty();
            i3 = 0;
        }
        int maxAvailableHeight = this.B.getMaxAvailableHeight(this.f741r, this.f733j, this.B.getInputMethodMode() == 2);
        if (this.f730g == -1) {
            paddingBottom = maxAvailableHeight + i3;
        } else {
            int i5 = this.f731h;
            if (i5 == -2) {
                int i6 = this.f727d.getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = this.f748y;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6 - (rect2.left + rect2.right), Integer.MIN_VALUE);
            } else if (i5 != -1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            } else {
                int i7 = this.f727d.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.f748y;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - (rect3.left + rect3.right), 1073741824);
            }
            int iA = this.f729f.a(iMakeMeasureSpec, maxAvailableHeight - 0, -1);
            paddingBottom = iA + (iA > 0 ? this.f729f.getPaddingBottom() + this.f729f.getPaddingTop() + i3 + 0 : 0);
        }
        boolean z3 = this.B.getInputMethodMode() == 2;
        this.B.setWindowLayoutType(this.f734k);
        if (this.B.isShowing()) {
            View view = this.f741r;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            if (view.isAttachedToWindow()) {
                int width = this.f731h;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f741r.getWidth();
                }
                int i8 = this.f730g;
                if (i8 == -1) {
                    if (!z3) {
                        paddingBottom = -1;
                    }
                    if (z3) {
                        this.B.setWidth(this.f731h == -1 ? -1 : 0);
                        this.B.setHeight(0);
                    } else {
                        this.B.setWidth(this.f731h == -1 ? -1 : 0);
                        this.B.setHeight(-1);
                    }
                } else if (i8 != -2) {
                    paddingBottom = i8;
                }
                this.B.setOutsideTouchable(true);
                this.B.update(this.f741r, this.f732i, this.f733j, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f731h;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f741r.getWidth();
        }
        int i9 = this.f730g;
        if (i9 == -1) {
            paddingBottom = -1;
        } else if (i9 != -2) {
            paddingBottom = i9;
        }
        this.B.setWidth(width2);
        this.B.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = C;
            if (method != null) {
                try {
                    method.invoke(this.B, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.B.setIsClippedToScreen(true);
        }
        this.B.setOutsideTouchable(true);
        this.B.setTouchInterceptor(this.f744u);
        if (this.f737n) {
            this.B.setOverlapAnchor(this.f736m);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = D;
            if (method2 != null) {
                try {
                    method2.invoke(this.B, this.f749z);
                } catch (Exception e4) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e4);
                }
            }
        } else {
            this.B.setEpicenterBounds(this.f749z);
        }
        this.B.showAsDropDown(this.f741r, this.f732i, this.f733j, this.f738o);
        this.f729f.setSelection(-1);
        if ((!this.A || this.f729f.isInTouchMode()) && (g0Var = this.f729f) != null) {
            g0Var.setListSelectionHidden(true);
            g0Var.requestLayout();
        }
        if (this.A) {
            return;
        }
        this.f747x.post(this.f746w);
    }

    public int j() {
        if (this.f735l) {
            return this.f733j;
        }
        return 0;
    }

    public void l(Drawable drawable) {
        this.B.setBackgroundDrawable(drawable);
    }

    public void m(int i3) {
        this.f733j = i3;
        this.f735l = true;
    }

    public Drawable n() {
        return this.B.getBackground();
    }

    public void o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f740q;
        if (dataSetObserver == null) {
            this.f740q = new b();
        } else {
            ListAdapter listAdapter2 = this.f728e;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f728e = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f740q);
        }
        g0 g0Var = this.f729f;
        if (g0Var != null) {
            g0Var.setAdapter(this.f728e);
        }
    }

    public g0 q(Context context, boolean z3) {
        return new g0(context, z3);
    }

    public void r(int i3) {
        Drawable background = this.B.getBackground();
        if (background == null) {
            this.f731h = i3;
            return;
        }
        background.getPadding(this.f748y);
        Rect rect = this.f748y;
        this.f731h = rect.left + rect.right + i3;
    }

    public void s(boolean z3) {
        this.A = z3;
        this.B.setFocusable(z3);
    }
}
