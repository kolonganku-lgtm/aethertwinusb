package j1;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import i0.o;
import i0.r;
import i0.v;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends e<View> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f4196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4199f;

    public d() {
        this.f4196c = new Rect();
        this.f4197d = new Rect();
        this.f4198e = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean i(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5, int i6) {
        v lastWindowInsets;
        int i7 = view.getLayoutParams().height;
        if (i7 != -1 && i7 != -2) {
            return false;
        }
        AppBarLayout appBarLayoutW = ((AppBarLayout.ScrollingViewBehavior) this).w(coordinatorLayout.e(view));
        if (appBarLayoutW == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i5);
        if (size > 0) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if (appBarLayoutW.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.b() + lastWindowInsets.e();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.t(view, i3, i4, View.MeasureSpec.makeMeasureSpec((size + appBarLayoutW.getTotalScrollRange()) - appBarLayoutW.getMeasuredHeight(), i7 == -1 ? 1073741824 : Integer.MIN_VALUE), i6);
        return true;
    }

    @Override // j1.e
    public void t(CoordinatorLayout coordinatorLayout, View view, int i3) {
        AppBarLayout appBarLayoutW = ((AppBarLayout.ScrollingViewBehavior) this).w(coordinatorLayout.e(view));
        if (appBarLayoutW == null) {
            coordinatorLayout.s(view, i3);
            this.f4198e = 0;
            return;
        }
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        Rect rect = this.f4196c;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, appBarLayoutW.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((appBarLayoutW.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        v lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.c() + rect.left;
                rect.right -= lastWindowInsets.d();
            }
        }
        Rect rect2 = this.f4197d;
        int i4 = fVar.f1116c;
        if (i4 == 0) {
            i4 = 8388659;
        }
        Gravity.apply(i4, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i3);
        int iV = v(appBarLayoutW);
        view.layout(rect2.left, rect2.top - iV, rect2.right, rect2.bottom - iV);
        this.f4198e = rect2.top - appBarLayoutW.getBottom();
    }

    public final int v(View view) {
        int i3;
        if (this.f4199f == 0) {
            return 0;
        }
        float f4 = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f1114a;
            int iV = cVar instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) cVar).v() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + iV > downNestedPreScrollRange) && (i3 = totalScrollRange - downNestedPreScrollRange) != 0) {
                f4 = 1.0f + (iV / i3);
            }
        }
        int i4 = this.f4199f;
        return d.a.e((int) (f4 * i4), 0, i4);
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4196c = new Rect();
        this.f4197d = new Rect();
        this.f4198e = 0;
    }
}
