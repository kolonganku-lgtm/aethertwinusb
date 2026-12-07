package b1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b extends b1.g {
    public static final String[] A = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property<i, PointF> B;
    public static final Property<i, PointF> C;
    public static final Property<View, PointF> D;
    public static final Property<View, PointF> E;
    public static final Property<View, PointF> F;

    public static class a extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f2392a;

        public a(Class cls, String str) {
            super(cls, str);
            this.f2392a = new Rect();
        }

        @Override // android.util.Property
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f2392a);
            Rect rect = this.f2392a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            drawable2.copyBounds(this.f2392a);
            this.f2392a.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(this.f2392a);
        }
    }

    /* JADX INFO: renamed from: b1.b$b, reason: collision with other inner class name */
    public static class C0026b extends Property<i, PointF> {
        public C0026b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            Objects.requireNonNull(iVar2);
            iVar2.f2395a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f2396b = iRound;
            int i3 = iVar2.f2400f + 1;
            iVar2.f2400f = i3;
            if (i3 == iVar2.f2401g) {
                p.b(iVar2.f2399e, iVar2.f2395a, iRound, iVar2.f2397c, iVar2.f2398d);
                iVar2.f2400f = 0;
                iVar2.f2401g = 0;
            }
        }
    }

    public static class c extends Property<i, PointF> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            Objects.requireNonNull(iVar2);
            iVar2.f2397c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f2398d = iRound;
            int i3 = iVar2.f2401g + 1;
            iVar2.f2401g = i3;
            if (iVar2.f2400f == i3) {
                p.b(iVar2.f2399e, iVar2.f2395a, iVar2.f2396b, iVar2.f2397c, iRound);
                iVar2.f2400f = 0;
                iVar2.f2401g = 0;
            }
        }
    }

    public static class d extends Property<View, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            p.b(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    public static class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            p.b(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    public static class f extends Property<View, PointF> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            p.b(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    public class g extends AnimatorListenerAdapter {
        private i mViewBounds;

        public g(b bVar, i iVar) {
            this.mViewBounds = iVar;
        }
    }

    public class h extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2393a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f2394b;

        public h(b bVar, ViewGroup viewGroup) {
            this.f2394b = viewGroup;
        }

        @Override // b1.j, b1.g.d
        public void a(b1.g gVar) {
            o.a(this.f2394b, false);
            this.f2393a = true;
        }

        @Override // b1.j, b1.g.d
        public void c(b1.g gVar) {
            o.a(this.f2394b, true);
        }

        @Override // b1.g.d
        public void d(b1.g gVar) {
            if (!this.f2393a) {
                o.a(this.f2394b, false);
            }
            gVar.w(this);
        }

        @Override // b1.j, b1.g.d
        public void e(b1.g gVar) {
            o.a(this.f2394b, false);
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2398d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f2399e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2400f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2401g;

        public i(View view) {
            this.f2399e = view;
        }
    }

    static {
        new a(PointF.class, "boundsOrigin");
        B = new C0026b(PointF.class, "topLeft");
        C = new c(PointF.class, "bottomRight");
        D = new d(PointF.class, "bottomRight");
        E = new e(PointF.class, "topLeft");
        F = new f(PointF.class, "position");
    }

    public final void I(n nVar) {
        View view = nVar.f2460b;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        nVar.f2459a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        nVar.f2459a.put("android:changeBounds:parent", nVar.f2460b.getParent());
    }

    @Override // b1.g
    public void e(n nVar) {
        I(nVar);
    }

    @Override // b1.g
    public void h(n nVar) {
        I(nVar);
    }

    @Override // b1.g
    public Animator l(ViewGroup viewGroup, n nVar, n nVar2) {
        int i3;
        b bVar;
        Animator animatorA;
        if (nVar == null || nVar2 == null) {
            return null;
        }
        Map<String, Object> map = nVar.f2459a;
        Map<String, Object> map2 = nVar2.f2459a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = nVar2.f2460b;
        Rect rect = (Rect) nVar.f2459a.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) nVar2.f2459a.get("android:changeBounds:bounds");
        int i4 = rect.left;
        int i5 = rect2.left;
        int i6 = rect.top;
        int i7 = rect2.top;
        int i8 = rect.right;
        int i9 = rect2.right;
        int i10 = rect.bottom;
        int i11 = rect2.bottom;
        int i12 = i8 - i4;
        int i13 = i10 - i6;
        int i14 = i9 - i5;
        int i15 = i11 - i7;
        Rect rect3 = (Rect) nVar.f2459a.get("android:changeBounds:clip");
        Rect rect4 = (Rect) nVar2.f2459a.get("android:changeBounds:clip");
        if ((i12 == 0 || i13 == 0) && (i14 == 0 || i15 == 0)) {
            i3 = 0;
        } else {
            i3 = (i4 == i5 && i6 == i7) ? 0 : 1;
            if (i8 != i9 || i10 != i11) {
                i3++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i3++;
        }
        int i16 = i3;
        if (i16 <= 0) {
            return null;
        }
        p.b(view, i4, i6, i8, i10);
        if (i16 != 2) {
            bVar = this;
            animatorA = (i4 == i5 && i6 == i7) ? b1.e.a(view, D, bVar.f2438w.a(i8, i10, i9, i11)) : b1.e.a(view, E, bVar.f2438w.a(i4, i6, i5, i7));
        } else if (i12 == i14 && i13 == i15) {
            bVar = this;
            animatorA = b1.e.a(view, F, bVar.f2438w.a(i4, i6, i5, i7));
        } else {
            bVar = this;
            i iVar = new i(view);
            ObjectAnimator objectAnimatorA = b1.e.a(iVar, B, bVar.f2438w.a(i4, i6, i5, i7));
            ObjectAnimator objectAnimatorA2 = b1.e.a(iVar, C, bVar.f2438w.a(i8, i10, i9, i11));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
            animatorSet.addListener(new g(bVar, iVar));
            animatorA = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            o.a(viewGroup4, true);
            bVar.a(new h(bVar, viewGroup4));
        }
        return animatorA;
    }

    @Override // b1.g
    public String[] q() {
        return A;
    }
}
