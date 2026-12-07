package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import i0.o;
import i0.r;
import i0.v;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] G = {R.attr.colorPrimaryDark};
    public static final int[] H = {R.attr.layout_gravity};
    public static final boolean I;
    public static final boolean J;
    public static boolean K;
    public Object A;
    public boolean B;
    public final ArrayList<View> C;
    public Rect D;
    public Matrix E;
    public final j0.d F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f1174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f1179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o0.c f1180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o0.c f1181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f1182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f1183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1184n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1186p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1187q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1188r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1189s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1190t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1191u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f1192v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public List<d> f1193w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f1194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f1195y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Drawable f1196z;

    public class a implements j0.d {
        public a() {
        }

        @Override // j0.d
        public boolean a(View view, j0.d.a aVar) {
            if (!DrawerLayout.this.n(view) || DrawerLayout.this.h(view) == 2) {
                return false;
            }
            DrawerLayout.this.c(view, true);
            return true;
        }
    }

    public class b extends i0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rect f1198d = new Rect();

        public b() {
        }

        @Override // i0.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return this.f4033a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText();
            View viewG = DrawerLayout.this.g();
            if (viewG == null) {
                return true;
            }
            int i3 = DrawerLayout.this.i(viewG);
            DrawerLayout drawerLayout = DrawerLayout.this;
            Objects.requireNonNull(drawerLayout);
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            Gravity.getAbsoluteGravity(i3, drawerLayout.getLayoutDirection());
            return true;
        }

        @Override // i0.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            this.f4033a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // i0.a
        public void d(View view, j0.b bVar) {
            if (DrawerLayout.I) {
                this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
            } else {
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(bVar.f4163a);
                this.f4033a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoObtain);
                bVar.f4165c = -1;
                bVar.f4163a.setSource(view);
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                Object parentForAccessibility = view.getParentForAccessibility();
                if (parentForAccessibility instanceof View) {
                    bVar.o((View) parentForAccessibility);
                }
                Rect rect = this.f1198d;
                accessibilityNodeInfoObtain.getBoundsInScreen(rect);
                bVar.f4163a.setBoundsInScreen(rect);
                bVar.f4163a.setVisibleToUser(accessibilityNodeInfoObtain.isVisibleToUser());
                bVar.f4163a.setPackageName(accessibilityNodeInfoObtain.getPackageName());
                bVar.f4163a.setClassName(accessibilityNodeInfoObtain.getClassName());
                bVar.f4163a.setContentDescription(accessibilityNodeInfoObtain.getContentDescription());
                bVar.f4163a.setEnabled(accessibilityNodeInfoObtain.isEnabled());
                bVar.f4163a.setFocused(accessibilityNodeInfoObtain.isFocused());
                bVar.f4163a.setAccessibilityFocused(accessibilityNodeInfoObtain.isAccessibilityFocused());
                bVar.f4163a.setSelected(accessibilityNodeInfoObtain.isSelected());
                bVar.f4163a.addAction(accessibilityNodeInfoObtain.getActions());
                accessibilityNodeInfoObtain.recycle();
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if (DrawerLayout.k(childAt)) {
                        bVar.f4163a.addChild(childAt);
                    }
                }
            }
            bVar.f4163a.setClassName("androidx.drawerlayout.widget.DrawerLayout");
            bVar.f4163a.setFocusable(false);
            bVar.f4163a.setFocused(false);
            bVar.k(j0.b.a.f4166e);
            bVar.k(j0.b.a.f4167f);
        }

        @Override // i0.a
        public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.I || DrawerLayout.k(view)) {
                return this.f4033a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    public static final class c extends i0.a {
        @Override // i0.a
        public void d(View view, j0.b bVar) {
            this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
            if (DrawerLayout.k(view)) {
                return;
            }
            bVar.o(null);
        }
    }

    public interface d {
        void a(View view, float f4);

        void b(int i3);

        void c(View view);

        void d(View view);
    }

    public class g extends o0.c.AbstractC0070c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o0.c f1210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Runnable f1211c = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                View viewE;
                int width;
                g gVar = g.this;
                int i3 = gVar.f1210b.f4490o;
                boolean z3 = gVar.f1209a == 3;
                if (z3) {
                    viewE = DrawerLayout.this.e(3);
                    width = (viewE != null ? -viewE.getWidth() : 0) + i3;
                } else {
                    viewE = DrawerLayout.this.e(5);
                    width = DrawerLayout.this.getWidth() - i3;
                }
                if (viewE != null) {
                    if (((!z3 || viewE.getLeft() >= width) && (z3 || viewE.getLeft() <= width)) || DrawerLayout.this.h(viewE) != 0) {
                        return;
                    }
                    e eVar = (e) viewE.getLayoutParams();
                    gVar.f1210b.x(viewE, width, viewE.getTop());
                    eVar.f1202c = true;
                    DrawerLayout.this.invalidate();
                    gVar.l();
                    DrawerLayout drawerLayout = DrawerLayout.this;
                    if (drawerLayout.f1191u) {
                        return;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        drawerLayout.getChildAt(i4).dispatchTouchEvent(motionEventObtain);
                    }
                    motionEventObtain.recycle();
                    drawerLayout.f1191u = true;
                }
            }
        }

        public g(int i3) {
            this.f1209a = i3;
        }

        @Override // o0.c.AbstractC0070c
        public int a(View view, int i3, int i4) {
            if (DrawerLayout.this.a(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i3, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i3, width));
        }

        @Override // o0.c.AbstractC0070c
        public int b(View view, int i3, int i4) {
            return view.getTop();
        }

        @Override // o0.c.AbstractC0070c
        public int c(View view) {
            if (DrawerLayout.this.o(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // o0.c.AbstractC0070c
        public void e(int i3, int i4) {
            View viewE = (i3 & 1) == 1 ? DrawerLayout.this.e(3) : DrawerLayout.this.e(5);
            if (viewE == null || DrawerLayout.this.h(viewE) != 0) {
                return;
            }
            this.f1210b.b(viewE, i4);
        }

        @Override // o0.c.AbstractC0070c
        public void f(int i3, int i4) {
            DrawerLayout.this.postDelayed(this.f1211c, 160L);
        }

        @Override // o0.c.AbstractC0070c
        public void g(View view, int i3) {
            ((e) view.getLayoutParams()).f1202c = false;
            l();
        }

        @Override // o0.c.AbstractC0070c
        public void h(int i3) {
            DrawerLayout.this.v(i3, this.f1210b.f4495t);
        }

        @Override // o0.c.AbstractC0070c
        public void i(View view, int i3, int i4, int i5, int i6) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.a(view, 3) ? i3 + width : DrawerLayout.this.getWidth() - i3) / width;
            DrawerLayout.this.s(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // o0.c.AbstractC0070c
        public void j(View view, float f4, float f5) {
            int i3;
            Objects.requireNonNull(DrawerLayout.this);
            float f6 = ((e) view.getLayoutParams()).f1201b;
            int width = view.getWidth();
            if (DrawerLayout.this.a(view, 3)) {
                i3 = (f4 > 0.0f || (f4 == 0.0f && f6 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f4 < 0.0f || (f4 == 0.0f && f6 > 0.5f)) {
                    width2 -= width;
                }
                i3 = width2;
            }
            this.f1210b.v(i3, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // o0.c.AbstractC0070c
        public boolean k(View view, int i3) {
            return DrawerLayout.this.o(view) && DrawerLayout.this.a(view, this.f1209a) && DrawerLayout.this.h(view) == 0;
        }

        public final void l() {
            View viewE = DrawerLayout.this.e(this.f1209a == 3 ? 5 : 3);
            if (viewE != null) {
                DrawerLayout.this.c(viewE, true);
            }
        }

        public void m() {
            DrawerLayout.this.removeCallbacks(this.f1211c);
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        I = true;
        J = true;
        K = i3 >= 29;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, xyz.aethersx2.custom.R.attr.drawerLayoutStyle);
        this.f1174d = new c();
        this.f1177g = -1728053248;
        this.f1179i = new Paint();
        this.f1186p = true;
        this.f1187q = 3;
        this.f1188r = 3;
        this.f1189s = 3;
        this.f1190t = 3;
        this.F = new a();
        setDescendantFocusability(262144);
        float f4 = getResources().getDisplayMetrics().density;
        this.f1176f = (int) ((64.0f * f4) + 0.5f);
        float f5 = f4 * 400.0f;
        g gVar = new g(3);
        this.f1182l = gVar;
        g gVar2 = new g(5);
        this.f1183m = gVar2;
        o0.c cVarJ = o0.c.j(this, 1.0f, gVar);
        this.f1180j = cVarJ;
        cVarJ.f4492q = 1;
        cVarJ.f4489n = f5;
        gVar.f1210b = cVarJ;
        o0.c cVarJ2 = o0.c.j(this, 1.0f, gVar2);
        this.f1181k = cVarJ2;
        cVarJ2.f4492q = 2;
        cVarJ2.f4489n = f5;
        gVar2.f1210b = cVarJ2;
        setFocusableInTouchMode(true);
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        setImportantForAccessibility(1);
        o.p(this, new b());
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new q0.a(this));
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(G);
            try {
                this.f1196z = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p0.a.f4580a, xyz.aethersx2.custom.R.attr.drawerLayoutStyle, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.f1175e = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.f1175e = getResources().getDimension(xyz.aethersx2.custom.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.C = new ArrayList<>();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public static String j(int i3) {
        if ((i3 & 3) == 3) {
            return "LEFT";
        }
        return (i3 & 5) == 5 ? "RIGHT" : Integer.toHexString(i3);
    }

    public static boolean k(View view) {
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        return (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    public boolean a(View view, int i3) {
        return (i(view) & i3) == i3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i3, int i4) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (!o(childAt)) {
                this.C.add(childAt);
            } else if (n(childAt)) {
                childAt.addFocusables(arrayList, i3, i4);
                z3 = true;
            }
        }
        if (!z3) {
            int size = this.C.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = this.C.get(i6);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i3, i4);
                }
            }
        }
        this.C.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
        if (f() != null || o(view)) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap<View, r> weakHashMap2 = o.f4062a;
            view.setImportantForAccessibility(1);
        }
        if (I) {
            return;
        }
        o.p(view, this.f1174d);
    }

    public void b(int i3) {
        View viewE = e(i3);
        if (viewE != null) {
            c(viewE, true);
        } else {
            StringBuilder sbA = android.support.v4.media.b.a("No drawer view found with gravity ");
            sbA.append(j(i3));
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    public void c(View view, boolean z3) {
        if (!o(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.f1186p) {
            eVar.f1201b = 0.0f;
            eVar.f1203d = 0;
        } else if (z3) {
            eVar.f1203d |= 4;
            if (a(view, 3)) {
                this.f1180j.x(view, -view.getWidth(), view.getTop());
            } else {
                this.f1181k.x(view, getWidth(), view.getTop());
            }
        } else {
            p(view, 0.0f);
            v(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            fMax = Math.max(fMax, ((e) getChildAt(i3).getLayoutParams()).f1201b);
        }
        this.f1178h = fMax;
        boolean zI = this.f1180j.i(true);
        boolean zI2 = this.f1181k.i(true);
        if (zI || zI2) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            postInvalidateOnAnimation();
        }
    }

    public void d(boolean z3) {
        int childCount = getChildCount();
        boolean zX = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            e eVar = (e) childAt.getLayoutParams();
            if (o(childAt) && (!z3 || eVar.f1202c)) {
                zX |= a(childAt, 3) ? this.f1180j.x(childAt, -childAt.getWidth(), childAt.getTop()) : this.f1181k.x(childAt, getWidth(), childAt.getTop());
                eVar.f1202c = false;
            }
        }
        this.f1182l.m();
        this.f1183m.m();
        if (zX) {
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f1178h <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt = getChildAt(i3);
            if (this.D == null) {
                this.D = new Rect();
            }
            childAt.getHitRect(this.D);
            if (this.D.contains((int) x3, (int) y3) && !l(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.E == null) {
                            this.E = new Matrix();
                        }
                        matrix.invert(this.E);
                        motionEventObtain.transform(this.E);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j3) {
        int height = getHeight();
        boolean zL = l(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i3 = 0;
        if (zL) {
            int childCount = getChildCount();
            int i4 = 0;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != view && childAt.getVisibility() == 0) {
                    Drawable background = childAt.getBackground();
                    if ((background != null && background.getOpacity() == -1) && o(childAt) && childAt.getHeight() >= height) {
                        if (a(childAt, 3)) {
                            int right = childAt.getRight();
                            if (right > i4) {
                                i4 = right;
                            }
                        } else {
                            int left = childAt.getLeft();
                            if (left < width) {
                                width = left;
                            }
                        }
                    }
                }
            }
            canvas.clipRect(i4, 0, width, getHeight());
            i3 = i4;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j3);
        canvas.restoreToCount(iSave);
        float f4 = this.f1178h;
        if (f4 > 0.0f && zL) {
            int i6 = this.f1177g;
            this.f1179i.setColor((((int) ((((-16777216) & i6) >>> 24) * f4)) << 24) | (i6 & 16777215));
            canvas.drawRect(i3, 0.0f, width, getHeight(), this.f1179i);
        }
        return zDrawChild;
    }

    public View e(int i3) {
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if ((i(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public View f() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((((e) childAt.getLayoutParams()).f1203d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View g() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (o(childAt)) {
                if (!o(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((e) childAt.getLayoutParams()).f1201b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public float getDrawerElevation() {
        if (J) {
            return this.f1175e;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f1196z;
    }

    public int h(View view) {
        if (!o(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i3 = ((e) view.getLayoutParams()).f1200a;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int layoutDirection = getLayoutDirection();
        if (i3 == 3) {
            int i4 = this.f1187q;
            if (i4 != 3) {
                return i4;
            }
            int i5 = layoutDirection == 0 ? this.f1189s : this.f1190t;
            if (i5 != 3) {
                return i5;
            }
        } else if (i3 == 5) {
            int i6 = this.f1188r;
            if (i6 != 3) {
                return i6;
            }
            int i7 = layoutDirection == 0 ? this.f1190t : this.f1189s;
            if (i7 != 3) {
                return i7;
            }
        } else if (i3 == 8388611) {
            int i8 = this.f1189s;
            if (i8 != 3) {
                return i8;
            }
            int i9 = layoutDirection == 0 ? this.f1187q : this.f1188r;
            if (i9 != 3) {
                return i9;
            }
        } else if (i3 == 8388613) {
            int i10 = this.f1190t;
            if (i10 != 3) {
                return i10;
            }
            int i11 = layoutDirection == 0 ? this.f1188r : this.f1187q;
            if (i11 != 3) {
                return i11;
            }
        }
        return 0;
    }

    public int i(View view) {
        int i3 = ((e) view.getLayoutParams()).f1200a;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        return Gravity.getAbsoluteGravity(i3, getLayoutDirection());
    }

    public boolean l(View view) {
        return ((e) view.getLayoutParams()).f1200a == 0;
    }

    public boolean m(int i3) {
        View viewE = e(i3);
        if (viewE != null) {
            return n(viewE);
        }
        return false;
    }

    public boolean n(View view) {
        if (o(view)) {
            return (((e) view.getLayoutParams()).f1203d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean o(View view) {
        int i3 = ((e) view.getLayoutParams()).f1200a;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1186p = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1186p = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.B || this.f1196z == null) {
            return;
        }
        Object obj = this.A;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f1196z.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f1196z.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        View viewL;
        boolean z4;
        boolean z5;
        boolean z6;
        int actionMasked = motionEvent.getActionMasked();
        boolean zW = this.f1180j.w(motionEvent) | this.f1181k.w(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d(true);
                this.f1191u = false;
            } else if (actionMasked == 2) {
                o0.c cVar = this.f1180j;
                int length = cVar.f4479d.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z5 = false;
                        break;
                    }
                    if (cVar.n(i3)) {
                        float f4 = cVar.f4481f[i3] - cVar.f4479d[i3];
                        float f5 = cVar.f4482g[i3] - cVar.f4480e[i3];
                        float f6 = (f5 * f5) + (f4 * f4);
                        int i4 = cVar.f4477b;
                        if (f6 > i4 * i4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z5 = true;
                        break;
                    }
                    i3++;
                }
                if (z5) {
                    this.f1182l.m();
                    this.f1183m.m();
                }
            } else if (actionMasked == 3) {
                d(true);
                this.f1191u = false;
            }
            z3 = false;
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            this.f1194x = x3;
            this.f1195y = y3;
            z3 = this.f1178h > 0.0f && (viewL = this.f1180j.l((int) x3, (int) y3)) != null && l(viewL);
            this.f1191u = false;
        }
        if (!zW && !z3) {
            int childCount = getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    z4 = false;
                    break;
                }
                if (((e) getChildAt(i5).getLayoutParams()).f1202c) {
                    z4 = true;
                    break;
                }
                i5++;
            }
            if (!z4 && !this.f1191u) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 == 4) {
            if (g() != null) {
                keyEvent.startTracking();
                return true;
            }
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        if (i3 != 4) {
            return super.onKeyUp(i3, keyEvent);
        }
        View viewG = g();
        if (viewG != null && h(viewG) == 0) {
            d(false);
        }
        return viewG != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        WindowInsets rootWindowInsets;
        float f4;
        int i7;
        boolean z4 = true;
        this.f1185o = true;
        int i8 = i5 - i3;
        int childCount = getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (l(childAt)) {
                    int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    childAt.layout(i10, ((ViewGroup.MarginLayoutParams) eVar).topMargin, childAt.getMeasuredWidth() + i10, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f5 = measuredWidth;
                        i7 = (-measuredWidth) + ((int) (eVar.f1201b * f5));
                        f4 = (measuredWidth + i7) / f5;
                    } else {
                        float f6 = measuredWidth;
                        int i11 = i8 - ((int) (eVar.f1201b * f6));
                        f4 = (i8 - i11) / f6;
                        i7 = i11;
                    }
                    boolean z5 = f4 != eVar.f1201b ? z4 : false;
                    int i12 = eVar.f1200a & 112;
                    if (i12 == 16) {
                        int i13 = i6 - i4;
                        int i14 = (i13 - measuredHeight) / 2;
                        int i15 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        if (i14 < i15) {
                            i14 = i15;
                        } else {
                            int i16 = i14 + measuredHeight;
                            int i17 = i13 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                            if (i16 > i17) {
                                i14 = i17 - measuredHeight;
                            }
                        }
                        childAt.layout(i7, i14, measuredWidth + i7, measuredHeight + i14);
                    } else if (i12 != 80) {
                        int i18 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        childAt.layout(i7, i18, measuredWidth + i7, measuredHeight + i18);
                    } else {
                        int i19 = i6 - i4;
                        childAt.layout(i7, (i19 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i7, i19 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    }
                    if (z5) {
                        s(childAt, f4);
                    }
                    int i20 = eVar.f1201b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i20) {
                        childAt.setVisibility(i20);
                    }
                }
            }
            i9++;
            z4 = true;
        }
        if (K && (rootWindowInsets = getRootWindowInsets()) != null) {
            b0.b bVarH = v.j(rootWindowInsets, null).f4083a.h();
            o0.c cVar = this.f1180j;
            cVar.f4490o = Math.max(cVar.f4491p, bVarH.f2372a);
            o0.c cVar2 = this.f1181k;
            cVar2.f4490o = Math.max(cVar2.f4491p, bVarH.f2374c);
        }
        this.f1185o = false;
        this.f1186p = false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i3, int i4) {
        boolean z3;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        int i5 = 0;
        if (this.A != null) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if (getFitsSystemWindows()) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        WeakHashMap<View, r> weakHashMap2 = o.f4062a;
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        int i6 = 0;
        boolean z4 = false;
        boolean z5 = false;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (z3) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar.f1200a, layoutDirection);
                    if (childAt.getFitsSystemWindows()) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.A;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), i6, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(i6, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.A;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), i6, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(i6, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (l(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) eVar).leftMargin) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) eVar).topMargin) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, 1073741824));
                } else {
                    if (!o(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i5 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (J) {
                        float elevation = childAt.getElevation();
                        float f4 = this.f1175e;
                        if (elevation != f4) {
                            childAt.setElevation(f4);
                        }
                    }
                    int i7 = i(childAt) & 7;
                    if (i7 == 3) {
                        i6 = 1;
                    }
                    if ((i6 != 0 && z4) || (i6 == 0 && z5)) {
                        StringBuilder sbA = android.support.v4.media.b.a("Child drawer has absolute gravity ");
                        sbA.append(j(i7));
                        sbA.append(" but this ");
                        sbA.append("DrawerLayout");
                        sbA.append(" already has a drawer view along that edge");
                        throw new IllegalStateException(sbA.toString());
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i3, this.f1176f + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((ViewGroup.MarginLayoutParams) eVar).width), ViewGroup.getChildMeasureSpec(i4, ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, ((ViewGroup.MarginLayoutParams) eVar).height));
                }
            }
            i5++;
            i6 = 0;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewE;
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.f4394d);
        int i3 = fVar.f1204f;
        if (i3 != 0 && (viewE = e(i3)) != null) {
            q(viewE, true);
        }
        int i4 = fVar.f1205g;
        if (i4 != 3) {
            r(i4, 3);
        }
        int i5 = fVar.f1206h;
        if (i5 != 3) {
            r(i5, 5);
        }
        int i6 = fVar.f1207i;
        if (i6 != 3) {
            r(i6, 8388611);
        }
        int i7 = fVar.f1208j;
        if (i7 != 3) {
            r(i7, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        if (J) {
            return;
        }
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        getLayoutDirection();
        getLayoutDirection();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            e eVar = (e) getChildAt(i3).getLayoutParams();
            int i4 = eVar.f1203d;
            boolean z3 = i4 == 1;
            boolean z4 = i4 == 2;
            if (z3 || z4) {
                fVar.f1204f = eVar.f1200a;
                break;
            }
        }
        fVar.f1205g = this.f1187q;
        fVar.f1206h = this.f1188r;
        fVar.f1207i = this.f1189s;
        fVar.f1208j = this.f1190t;
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        View viewF;
        this.f1180j.p(motionEvent);
        this.f1181k.p(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            this.f1194x = x3;
            this.f1195y = y3;
            this.f1191u = false;
        } else if (action == 1) {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            View viewL = this.f1180j.l((int) x4, (int) y4);
            if (viewL != null && l(viewL)) {
                float f4 = x4 - this.f1194x;
                float f5 = y4 - this.f1195y;
                int i3 = this.f1180j.f4477b;
                z3 = (f5 * f5) + (f4 * f4) >= ((float) (i3 * i3)) || (viewF = f()) == null || h(viewF) == 2;
            }
            d(z3);
        } else if (action == 3) {
            d(true);
            this.f1191u = false;
        }
        return true;
    }

    public void p(View view, float f4) {
        float f5 = ((e) view.getLayoutParams()).f1201b;
        float width = view.getWidth();
        int i3 = ((int) (width * f4)) - ((int) (f5 * width));
        if (!a(view, 3)) {
            i3 = -i3;
        }
        view.offsetLeftAndRight(i3);
        s(view, f4);
    }

    public void q(View view, boolean z3) {
        if (!o(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.f1186p) {
            eVar.f1201b = 1.0f;
            eVar.f1203d = 1;
            u(view, true);
            t(view);
        } else if (z3) {
            eVar.f1203d |= 2;
            if (a(view, 3)) {
                this.f1180j.x(view, 0, view.getTop());
            } else {
                this.f1181k.x(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            p(view, 1.0f);
            v(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void r(int i3, int i4) {
        View viewE;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, getLayoutDirection());
        if (i4 == 3) {
            this.f1187q = i3;
        } else if (i4 == 5) {
            this.f1188r = i3;
        } else if (i4 == 8388611) {
            this.f1189s = i3;
        } else if (i4 == 8388613) {
            this.f1190t = i3;
        }
        if (i3 != 0) {
            (absoluteGravity == 3 ? this.f1180j : this.f1181k).a();
        }
        if (i3 != 1) {
            if (i3 == 2 && (viewE = e(absoluteGravity)) != null) {
                q(viewE, true);
                return;
            }
            return;
        }
        View viewE2 = e(absoluteGravity);
        if (viewE2 != null) {
            c(viewE2, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z3) {
        super.requestDisallowInterceptTouchEvent(z3);
        if (z3) {
            d(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f1185o) {
            return;
        }
        super.requestLayout();
    }

    public void s(View view, float f4) {
        e eVar = (e) view.getLayoutParams();
        if (f4 == eVar.f1201b) {
            return;
        }
        eVar.f1201b = f4;
        List<d> list = this.f1193w;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                this.f1193w.get(size).a(view, f4);
            }
        }
    }

    public void setDrawerElevation(float f4) {
        this.f1175e = f4;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (o(childAt)) {
                float f5 = this.f1175e;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                childAt.setElevation(f5);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        List<d> list;
        d dVar2 = this.f1192v;
        if (dVar2 != null && dVar2 != null && (list = this.f1193w) != null) {
            list.remove(dVar2);
        }
        if (dVar != null) {
            if (this.f1193w == null) {
                this.f1193w = new ArrayList();
            }
            this.f1193w.add(dVar);
        }
        this.f1192v = dVar;
    }

    public void setDrawerLockMode(int i3) {
        r(i3, 3);
        r(i3, 5);
    }

    public void setScrimColor(int i3) {
        this.f1177g = i3;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f1196z = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i3) {
        this.f1196z = new ColorDrawable(i3);
        invalidate();
    }

    public final void t(View view) {
        j0.b.a aVar = j0.b.a.f4173l;
        o.m(aVar.a(), view);
        o.i(view, 0);
        if (!n(view) || h(view) == 2) {
            return;
        }
        o.n(view, aVar, null, this.F);
    }

    public final void u(View view, boolean z3) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((z3 || o(childAt)) && !(z3 && childAt == view)) {
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap<View, r> weakHashMap2 = o.f4062a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    public void v(int i3, View view) {
        View rootView;
        int i4 = this.f1180j.f4476a;
        int i5 = this.f1181k.f4476a;
        int i6 = 2;
        if (i4 == 1 || i5 == 1) {
            i6 = 1;
        } else if (i4 != 2 && i5 != 2) {
            i6 = 0;
        }
        if (view != null && i3 == 0) {
            float f4 = ((e) view.getLayoutParams()).f1201b;
            if (f4 == 0.0f) {
                e eVar = (e) view.getLayoutParams();
                if ((eVar.f1203d & 1) == 1) {
                    eVar.f1203d = 0;
                    List<d> list = this.f1193w;
                    if (list != null) {
                        for (int size = list.size() - 1; size >= 0; size--) {
                            this.f1193w.get(size).d(view);
                        }
                    }
                    u(view, false);
                    t(view);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f4 == 1.0f) {
                e eVar2 = (e) view.getLayoutParams();
                if ((eVar2.f1203d & 1) == 0) {
                    eVar2.f1203d = 1;
                    List<d> list2 = this.f1193w;
                    if (list2 != null) {
                        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                            this.f1193w.get(size2).c(view);
                        }
                    }
                    u(view, true);
                    t(view);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i6 != this.f1184n) {
            this.f1184n = i6;
            List<d> list3 = this.f1193w;
            if (list3 != null) {
                for (int size3 = list3.size() - 1; size3 >= 0; size3--) {
                    this.f1193w.get(size3).b(i6);
                }
            }
        }
    }

    public void setStatusBarBackground(int i3) {
        Drawable drawable;
        if (i3 != 0) {
            Context context = getContext();
            Object obj = z.a.f5284a;
            drawable = context.getDrawable(i3);
        } else {
            drawable = null;
        }
        this.f1196z = drawable;
        invalidate();
    }

    public static class e extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1202c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1203d;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1200a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.H);
            this.f1200a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public e(int i3, int i4) {
            super(i3, i4);
            this.f1200a = 0;
        }

        public e(e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f1200a = 0;
            this.f1200a = eVar.f1200a;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1200a = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1200a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public static class f extends n0.a {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1204f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1205g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1206h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1207i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1208j;

        public class a implements Parcelable.ClassLoaderCreator<f> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new f[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new f(parcel, null);
            }
        }

        public f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1204f = 0;
            this.f1204f = parcel.readInt();
            this.f1205g = parcel.readInt();
            this.f1206h = parcel.readInt();
            this.f1207i = parcel.readInt();
            this.f1208j = parcel.readInt();
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeInt(this.f1204f);
            parcel.writeInt(this.f1205g);
            parcel.writeInt(this.f1206h);
            parcel.writeInt(this.f1207i);
            parcel.writeInt(this.f1208j);
        }

        public f(Parcelable parcelable) {
            super(parcelable);
            this.f1204f = 0;
        }
    }
}
