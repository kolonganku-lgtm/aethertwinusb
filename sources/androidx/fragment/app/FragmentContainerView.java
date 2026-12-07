package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<View> f1215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<View> f1216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f1217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1218g;

    public FragmentContainerView(Context context) {
        super(context);
        this.f1218g = true;
    }

    public final void a(View view) {
        ArrayList<View> arrayList = this.f1216e;
        if (arrayList == null || !arrayList.contains(view)) {
            return;
        }
        if (this.f1215d == null) {
            this.f1215d = new ArrayList<>();
        }
        this.f1215d.add(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof n ? (n) tag : null) != null) {
            super.addView(view, i3, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z3) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof n ? (n) tag : null) != null) {
            return super.addViewInLayout(view, i3, layoutParams, z3);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        i0.v vVarJ = i0.v.j(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f1217f;
        i0.v vVarI = onApplyWindowInsetsListener != null ? i0.v.i(onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets)) : i0.o.j(this, vVarJ);
        if (!vVarI.g()) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                i0.o.c(getChildAt(i3), vVarI);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f1218g && this.f1215d != null) {
            for (int i3 = 0; i3 < this.f1215d.size(); i3++) {
                super.drawChild(canvas, this.f1215d.get(i3), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j3) {
        ArrayList<View> arrayList;
        if (!this.f1218g || (arrayList = this.f1215d) == null || arrayList.size() <= 0 || !this.f1215d.contains(view)) {
            return super.drawChild(canvas, view, j3);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        ArrayList<View> arrayList = this.f1216e;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList<View> arrayList2 = this.f1215d;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.f1218g = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            a(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z3) {
        if (z3) {
            a(view);
        }
        super.removeDetachedView(view, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i3) {
        a(getChildAt(i3));
        super.removeViewAt(i3);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            a(getChildAt(i5));
        }
        super.removeViews(i3, i4);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            a(getChildAt(i5));
        }
        super.removeViewsInLayout(i3, i4);
    }

    public void setDrawDisappearingViewsLast(boolean z3) {
        this.f1218g = z3;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f1217f = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.f1216e == null) {
                this.f1216e = new ArrayList<>();
            }
            this.f1216e.add(view);
        }
        super.startViewTransition(view);
    }

    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        this.f1218g = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s0.a.f4818b);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + "\"");
        }
    }

    public FragmentContainerView(Context context, AttributeSet attributeSet, b0 b0Var) {
        View view;
        super(context, attributeSet);
        this.f1218g = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s0.a.f4818b);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        n nVarH = b0Var.H(id);
        if (classAttribute != null && nVarH == null) {
            if (id <= 0) {
                throw new IllegalStateException(b0.c.a("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? i.f.a(" with tag ", string) : ""));
            }
            n nVarA = b0Var.K().a(context.getClassLoader(), classAttribute);
            nVarA.S(context, attributeSet, null);
            a aVar = new a(b0Var);
            aVar.f1368p = true;
            nVarA.G = this;
            aVar.f(getId(), nVarA, string, 1);
            if (!aVar.f1359g) {
                aVar.f1360h = false;
                aVar.f1219q.D(aVar, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        for (h0 h0Var : (ArrayList) b0Var.f1242c.f()) {
            n nVar = h0Var.f1341c;
            if (nVar.f1426z == getId() && (view = nVar.H) != null && view.getParent() == null) {
                nVar.G = this;
                h0Var.b();
            }
        }
    }
}
