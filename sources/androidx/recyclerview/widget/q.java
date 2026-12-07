package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class q extends RecyclerView.x {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f2224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f2225l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2227n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f2222i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f2223j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2226m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2228o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2229p = 0;

    public q(Context context) {
        this.f2225l = context.getResources().getDisplayMetrics();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    @Override // androidx.recyclerview.widget.RecyclerView.x
    public void c(View view, RecyclerView.y yVar, RecyclerView.x.a aVar) {
        int i3;
        int iE;
        int i4;
        PointF pointF = this.f2224k;
        int iE2 = 0;
        if (pointF != null) {
            float f4 = pointF.x;
            if (f4 == 0.0f) {
                i3 = 0;
            } else {
                i3 = f4 > 0.0f ? 1 : -1;
            }
        } else {
            i3 = 0;
        }
        RecyclerView.m mVar = this.f2010c;
        if (mVar == null || !mVar.e()) {
            iE = 0;
        } else {
            RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
            iE = e(mVar.B(view) - ((ViewGroup.MarginLayoutParams) nVar).leftMargin, mVar.E(view) + ((ViewGroup.MarginLayoutParams) nVar).rightMargin, mVar.M(), mVar.f1980n - mVar.N(), i3);
        }
        PointF pointF2 = this.f2224k;
        if (pointF2 != null) {
            float f5 = pointF2.y;
            if (f5 == 0.0f) {
                i4 = 0;
            } else {
                i4 = f5 > 0.0f ? 1 : -1;
            }
        } else {
            i4 = 0;
        }
        RecyclerView.m mVar2 = this.f2010c;
        if (mVar2 != null && mVar2.f()) {
            RecyclerView.n nVar2 = (RecyclerView.n) view.getLayoutParams();
            iE2 = e(mVar2.F(view) - ((ViewGroup.MarginLayoutParams) nVar2).topMargin, mVar2.A(view) + ((ViewGroup.MarginLayoutParams) nVar2).bottomMargin, mVar2.O(), mVar2.f1981o - mVar2.L(), i4);
        }
        int iCeil = (int) Math.ceil(((double) g((int) Math.sqrt((iE2 * iE2) + (iE * iE)))) / 0.3356d);
        if (iCeil > 0) {
            aVar.b(-iE, -iE2, iCeil, this.f2223j);
        }
    }

    public int e(int i3, int i4, int i5, int i6, int i7) {
        if (i7 == -1) {
            return i5 - i3;
        }
        if (i7 != 0) {
            if (i7 == 1) {
                return i6 - i4;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i8 = i5 - i3;
        if (i8 > 0) {
            return i8;
        }
        int i9 = i6 - i4;
        if (i9 < 0) {
            return i9;
        }
        return 0;
    }

    public float f(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int g(int i3) {
        float fAbs = Math.abs(i3);
        if (!this.f2226m) {
            this.f2227n = f(this.f2225l);
            this.f2226m = true;
        }
        return (int) Math.ceil(fAbs * this.f2227n);
    }
}
