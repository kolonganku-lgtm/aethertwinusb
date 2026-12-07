package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LinearLayout f390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f394u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f395v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f396w;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i.a f397d;

        public a(ActionBarContextView actionBarContextView, i.a aVar) {
            this.f397d = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f397d.c();
        }
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.f3285d, R.attr.actionModeStyle, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : f.a.a(context, resourceId);
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        setBackground(drawable);
        this.f393t = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f394u = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f566h = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f396w = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void f(i.a aVar) {
        View view = this.f387n;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f396w, (ViewGroup) this, false);
            this.f387n = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f387n);
        }
        View viewFindViewById = this.f387n.findViewById(R.id.action_mode_close_button);
        this.f388o = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(this, aVar));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) aVar.e();
        c cVar = this.f565g;
        if (cVar != null) {
            cVar.a();
        }
        c cVar2 = new c(getContext());
        this.f565g = cVar2;
        cVar2.f599p = true;
        cVar2.f600q = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.b(this.f565g, this.f563e);
        c cVar3 = this.f565g;
        androidx.appcompat.view.menu.j jVar = cVar3.f236k;
        if (jVar == null) {
            androidx.appcompat.view.menu.j jVar2 = (androidx.appcompat.view.menu.j) cVar3.f232g.inflate(cVar3.f234i, (ViewGroup) this, false);
            cVar3.f236k = jVar2;
            jVar2.c(cVar3.f231f);
            cVar3.k(true);
        }
        androidx.appcompat.view.menu.j jVar3 = cVar3.f236k;
        if (jVar != jVar3) {
            ((ActionMenuView) jVar3).setPresenter(cVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) jVar3;
        this.f564f = actionMenuView;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        actionMenuView.setBackground(null);
        addView(this.f564f, layoutParams);
    }

    public final void g() {
        if (this.f390q == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f390q = linearLayout;
            this.f391r = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f392s = (TextView) this.f390q.findViewById(R.id.action_bar_subtitle);
            if (this.f393t != 0) {
                this.f391r.setTextAppearance(getContext(), this.f393t);
            }
            if (this.f394u != 0) {
                this.f392s.setTextAppearance(getContext(), this.f394u);
            }
        }
        this.f391r.setText(this.f385l);
        this.f392s.setText(this.f386m);
        boolean z3 = !TextUtils.isEmpty(this.f385l);
        boolean z4 = !TextUtils.isEmpty(this.f386m);
        int i3 = 0;
        this.f392s.setVisibility(z4 ? 0 : 8);
        LinearLayout linearLayout2 = this.f390q;
        if (!z3 && !z4) {
            i3 = 8;
        }
        linearLayout2.setVisibility(i3);
        if (this.f390q.getParent() == null) {
            addView(this.f390q);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f386m;
    }

    public CharSequence getTitle() {
        return this.f385l;
    }

    public void h() {
        removeAllViews();
        this.f389p = null;
        this.f564f = null;
        this.f565g = null;
        View view = this.f388o;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f565g;
        if (cVar != null) {
            cVar.i();
            this.f565g.o();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f385l);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        boolean zB = f1.b(this);
        int paddingRight = zB ? (i5 - i3) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i6 - i4) - getPaddingTop()) - getPaddingBottom();
        View view = this.f387n;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f387n.getLayoutParams();
            int i7 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i8 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i9 = zB ? paddingRight - i7 : paddingRight + i7;
            int iD = i9 + d(this.f387n, i9, paddingTop, paddingTop2, zB);
            paddingRight = zB ? iD - i8 : iD + i8;
        }
        int iD2 = paddingRight;
        LinearLayout linearLayout = this.f390q;
        if (linearLayout != null && this.f389p == null && linearLayout.getVisibility() != 8) {
            iD2 += d(this.f390q, iD2, paddingTop, paddingTop2, zB);
        }
        int i10 = iD2;
        View view2 = this.f389p;
        if (view2 != null) {
            d(view2, i10, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i5 - i3) - getPaddingRight();
        ActionMenuView actionMenuView = this.f564f;
        if (actionMenuView != null) {
            d(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i4) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i3);
        int size2 = this.f566h;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i4);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f387n;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f387n.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f564f;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f564f, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f390q;
        if (linearLayout != null && this.f389p == null) {
            if (this.f395v) {
                this.f390q.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f390q.getMeasuredWidth();
                boolean z3 = measuredWidth <= paddingLeft;
                if (z3) {
                    paddingLeft -= measuredWidth;
                }
                this.f390q.setVisibility(z3 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f389p;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i5 = layoutParams.width;
            int i6 = i5 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i5 >= 0) {
                paddingLeft = Math.min(i5, paddingLeft);
            }
            int i7 = layoutParams.height;
            int i8 = i7 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i7 >= 0) {
                iMin = Math.min(i7, iMin);
            }
            this.f389p.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i6), View.MeasureSpec.makeMeasureSpec(iMin, i8));
        }
        if (this.f566h > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i9) {
                i9 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i9);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i3) {
        this.f566h = i3;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f389p;
        if (view2 != null) {
            removeView(view2);
        }
        this.f389p = view;
        if (view != null && (linearLayout = this.f390q) != null) {
            removeView(linearLayout);
            this.f390q = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f386m = charSequence;
        g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f385l = charSequence;
        g();
    }

    public void setTitleOptional(boolean z3) {
        if (z3 != this.f395v) {
            requestLayout();
        }
        this.f395v = z3;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i3) {
        super.setVisibility(i3);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
