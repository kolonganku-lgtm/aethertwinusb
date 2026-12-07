package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import b2.b;
import b2.d;
import b2.i;
import b2.j;
import b2.l;
import b2.n;
import b2.o;
import i0.r;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class LinearProgressIndicator extends b<o> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f3036p = 0;

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        Context context2 = getContext();
        o oVar = (o) this.f2489d;
        setIndeterminateDrawable(new i(context2, oVar, new j(oVar), oVar.f2557g == 0 ? new l(oVar) : new n(context2, oVar)));
        Context context3 = getContext();
        o oVar2 = (o) this.f2489d;
        setProgressDrawable(new d(context3, oVar2, new j(oVar2)));
    }

    @Override // b2.b
    public void b(int i3, boolean z3) {
        S s3 = this.f2489d;
        if (s3 != 0 && ((o) s3).f2557g == 0 && isIndeterminate()) {
            return;
        }
        super.b(i3, z3);
    }

    public int getIndeterminateAnimationType() {
        return ((o) this.f2489d).f2557g;
    }

    public int getIndicatorDirection() {
        return ((o) this.f2489d).f2558h;
    }

    @Override // android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        S s3 = this.f2489d;
        o oVar = (o) s3;
        boolean z4 = true;
        if (((o) s3).f2558h != 1) {
            WeakHashMap<View, r> weakHashMap = i0.o.f4062a;
            if ((getLayoutDirection() != 1 || ((o) this.f2489d).f2558h != 2) && (getLayoutDirection() != 0 || ((o) this.f2489d).f2558h != 3)) {
                z4 = false;
            }
        }
        oVar.f2559i = z4;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        int paddingRight = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i4 - (getPaddingBottom() + getPaddingTop());
        i<o> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        d<o> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i3) {
        if (((o) this.f2489d).f2557g == i3) {
            return;
        }
        if (c() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        o oVar = (o) this.f2489d;
        oVar.f2557g = i3;
        oVar.a();
        if (i3 == 0) {
            i<o> indeterminateDrawable = getIndeterminateDrawable();
            l lVar = new l((o) this.f2489d);
            indeterminateDrawable.f2533p = lVar;
            lVar.f4144a = indeterminateDrawable;
        } else {
            i<o> indeterminateDrawable2 = getIndeterminateDrawable();
            n nVar = new n(getContext(), (o) this.f2489d);
            indeterminateDrawable2.f2533p = nVar;
            nVar.f4144a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // b2.b
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((o) this.f2489d).a();
    }

    public void setIndicatorDirection(int i3) {
        S s3 = this.f2489d;
        ((o) s3).f2558h = i3;
        o oVar = (o) s3;
        boolean z3 = true;
        if (i3 != 1) {
            WeakHashMap<View, r> weakHashMap = i0.o.f4062a;
            if ((getLayoutDirection() != 1 || ((o) this.f2489d).f2558h != 2) && (getLayoutDirection() != 0 || i3 != 3)) {
                z3 = false;
            }
        }
        oVar.f2559i = z3;
        invalidate();
    }

    @Override // b2.b
    public void setTrackCornerRadius(int i3) {
        super.setTrackCornerRadius(i3);
        ((o) this.f2489d).a();
        invalidate();
    }
}
