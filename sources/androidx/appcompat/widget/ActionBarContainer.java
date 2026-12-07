package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f384m;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        setBackground(bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.f3282a);
        boolean z3 = false;
        this.f379h = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f380i = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f384m = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f382k = true;
            this.f381j = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f382k ? !(this.f379h != null || this.f380i != null) : this.f381j == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    public final int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public final boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f379h;
        if (drawable != null && drawable.isStateful()) {
            this.f379h.setState(getDrawableState());
        }
        Drawable drawable2 = this.f380i;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f380i.setState(getDrawableState());
        }
        Drawable drawable3 = this.f381j;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f381j.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f376e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f379h;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f380i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f381j;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f377f = findViewById(R.id.action_bar);
        this.f378g = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f375d || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
      0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        Drawable drawable;
        super.onLayout(z3, i3, i4, i5, i6);
        View view = this.f376e;
        boolean z4 = true;
        boolean z5 = false;
        boolean z6 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i7 = layoutParams.bottomMargin;
            view.layout(i3, measuredHeight2 - i7, i5, measuredHeight - i7);
        }
        if (this.f382k) {
            Drawable drawable2 = this.f381j;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z4 = z5;
            }
        } else {
            if (this.f379h != null) {
                if (this.f377f.getVisibility() == 0) {
                    this.f379h.setBounds(this.f377f.getLeft(), this.f377f.getTop(), this.f377f.getRight(), this.f377f.getBottom());
                } else {
                    View view2 = this.f378g;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f379h.setBounds(0, 0, 0, 0);
                    } else {
                        this.f379h.setBounds(this.f378g.getLeft(), this.f378g.getTop(), this.f378g.getRight(), this.f378g.getBottom());
                    }
                }
                z5 = true;
            }
            this.f383l = z6;
            if (!z6 || (drawable = this.f380i) == null) {
                z4 = z5;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z4) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int iA;
        int i5;
        if (this.f377f == null && View.MeasureSpec.getMode(i4) == Integer.MIN_VALUE && (i5 = this.f384m) >= 0) {
            i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i5, View.MeasureSpec.getSize(i4)), Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i4);
        if (this.f377f == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        View view = this.f376e;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f377f)) {
            iA = !b(this.f378g) ? a(this.f378g) : 0;
        } else {
            iA = a(this.f377f);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f376e) + iA, mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i4) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f379h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f379h);
        }
        this.f379h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f377f;
            if (view != null) {
                this.f379h.setBounds(view.getLeft(), this.f377f.getTop(), this.f377f.getRight(), this.f377f.getBottom());
            }
        }
        boolean z3 = true;
        if (!this.f382k ? this.f379h != null || this.f380i != null : this.f381j != null) {
            z3 = false;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f381j;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f381j);
        }
        this.f381j = drawable;
        boolean z3 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f382k && (drawable2 = this.f381j) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f382k ? !(this.f379h != null || this.f380i != null) : this.f381j == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f380i;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f380i);
        }
        this.f380i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f383l && (drawable2 = this.f380i) != null) {
                drawable2.setBounds(this.f376e.getLeft(), this.f376e.getTop(), this.f376e.getRight(), this.f376e.getBottom());
            }
        }
        boolean z3 = true;
        if (!this.f382k ? this.f379h != null || this.f380i != null : this.f381j != null) {
            z3 = false;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(u0 u0Var) {
        View view = this.f376e;
        if (view != null) {
            removeView(view);
        }
        this.f376e = u0Var;
        if (u0Var != null) {
            addView(u0Var);
            ViewGroup.LayoutParams layoutParams = u0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            u0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z3) {
        this.f375d = z3;
        setDescendantFocusability(z3 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z3 = i3 == 0;
        Drawable drawable = this.f379h;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.f380i;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.f381j;
        if (drawable3 != null) {
            drawable3.setVisible(z3, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i3) {
        if (i3 != 0) {
            return super.startActionModeForChild(view, callback, i3);
        }
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f379h && !this.f382k) || (drawable == this.f380i && this.f383l) || ((drawable == this.f381j && this.f382k) || super.verifyDrawable(drawable));
    }
}
