package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0008a f562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionMenuView f564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i0.r f567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f569k;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    public class C0008a implements i0.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f570a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f571b;

        public C0008a() {
        }

        @Override // i0.s
        public void a(View view) {
            if (this.f570a) {
                return;
            }
            a aVar = a.this;
            aVar.f567i = null;
            a.super.setVisibility(this.f571b);
        }

        @Override // i0.s
        public void b(View view) {
            a.super.setVisibility(0);
            this.f570a = false;
        }

        @Override // i0.s
        public void c(View view) {
            this.f570a = true;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int c(View view, int i3, int i4, int i5) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), i4);
        return Math.max(0, (i3 - view.getMeasuredWidth()) - i5);
    }

    public int d(View view, int i3, int i4, int i5, boolean z3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i6 = ((i5 - measuredHeight) / 2) + i4;
        if (z3) {
            view.layout(i3 - measuredWidth, i6, i3, measuredHeight + i6);
        } else {
            view.layout(i3, i6, i3 + measuredWidth, measuredHeight + i6);
        }
        return z3 ? -measuredWidth : measuredWidth;
    }

    public i0.r e(int i3, long j3) {
        i0.r rVar = this.f567i;
        if (rVar != null) {
            rVar.b();
        }
        if (i3 != 0) {
            i0.r rVarB = i0.o.b(this);
            rVarB.a(0.0f);
            rVarB.c(j3);
            C0008a c0008a = this.f562d;
            a.this.f567i = rVarB;
            c0008a.f571b = i3;
            View view = rVarB.f4078a.get();
            if (view != null) {
                rVarB.e(view, c0008a);
            }
            return rVarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        i0.r rVarB2 = i0.o.b(this);
        rVarB2.a(1.0f);
        rVarB2.c(j3);
        C0008a c0008a2 = this.f562d;
        a.this.f567i = rVarB2;
        c0008a2.f571b = i3;
        View view2 = rVarB2.f4078a.get();
        if (view2 != null) {
            rVarB2.e(view2, c0008a2);
        }
        return rVarB2;
    }

    public int getAnimatedVisibility() {
        return this.f567i != null ? this.f562d.f571b : getVisibility();
    }

    public int getContentHeight() {
        return this.f566h;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i3;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, d.b.f3282a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f565g;
        if (cVar != null) {
            Configuration configuration2 = cVar.f230e.getResources().getConfiguration();
            int i4 = configuration2.screenWidthDp;
            int i5 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i4 > 600 || ((i4 > 960 && i5 > 720) || (i4 > 720 && i5 > 960))) {
                i3 = 5;
            } else if (i4 >= 500 || ((i4 > 640 && i5 > 480) || (i4 > 480 && i5 > 640))) {
                i3 = 4;
            } else {
                i3 = i4 >= 360 ? 3 : 2;
            }
            cVar.f603t = i3;
            androidx.appcompat.view.menu.e eVar = cVar.f231f;
            if (eVar != null) {
                eVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f569k = false;
        }
        if (!this.f569k) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f569k = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f569k = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f568j = false;
        }
        if (!this.f568j) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f568j = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f568j = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i3);

    @Override // android.view.View
    public void setVisibility(int i3) {
        if (i3 != getVisibility()) {
            i0.r rVar = this.f567i;
            if (rVar != null) {
                rVar.b();
            }
            super.setVisibility(i3);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f562d = new C0008a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f563e = context;
        } else {
            this.f563e = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
