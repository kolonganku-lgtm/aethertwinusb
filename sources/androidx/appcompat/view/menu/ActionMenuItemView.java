package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.i0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends a0 implements j.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e.b f201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i0 f202m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f203n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f204o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f205p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f206q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f207r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f208s;

    public class a extends i0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.i0
        public j.f b() {
            androidx.appcompat.widget.c.a aVar;
            b bVar = ActionMenuItemView.this.f203n;
            if (bVar == null || (aVar = androidx.appcompat.widget.c.this.f607x) == null) {
                return null;
            }
            return aVar.a();
        }

        @Override // androidx.appcompat.widget.i0
        public boolean c() {
            j.f fVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            e.b bVar = actionMenuItemView.f201l;
            return bVar != null && bVar.b(actionMenuItemView.f198i) && (fVarB = b()) != null && fVarB.a();
        }
    }

    public static abstract class b {
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f204o = e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.f3284c, 0, 0);
        this.f206q = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f208s = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f207r = -1;
        setSaveEnabled(false);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return c() && this.f198i.getIcon() == null;
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return c();
    }

    public boolean c() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void d(g gVar, int i3) {
        this.f198i = gVar;
        setIcon(gVar.getIcon());
        setTitle(gVar.getTitleCondensed());
        setId(gVar.f312a);
        setVisibility(gVar.isVisible() ? 0 : 8);
        setEnabled(gVar.isEnabled());
        if (gVar.hasSubMenu() && this.f202m == null) {
            this.f202m = new a();
        }
    }

    public final boolean e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        return i3 >= 480 || (i3 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void f() {
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(this.f199j);
        if (this.f200k != null) {
            if (!((this.f198i.f336y & 4) == 4) || (!this.f204o && !this.f205p)) {
                z3 = false;
            }
        }
        boolean z5 = z4 & z3;
        setText(z5 ? this.f199j : null);
        CharSequence charSequence = this.f198i.f328q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z5 ? null : this.f198i.f316e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f198i.f329r;
        if (TextUtils.isEmpty(charSequence2)) {
            setTooltipText(z5 ? null : this.f198i.f316e);
        } else {
            setTooltipText(charSequence2);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public g getItemData() {
        return this.f198i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.b bVar = this.f201l;
        if (bVar != null) {
            bVar.b(this.f198i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f204o = e();
        f();
    }

    @Override // androidx.appcompat.widget.a0, android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i4) {
        int i5;
        boolean zC = c();
        if (zC && (i5 = this.f207r) >= 0) {
            super.setPadding(i5, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f206q) : this.f206q;
        if (mode != 1073741824 && this.f206q > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i4);
        }
        if (zC || this.f200k == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f200k.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        i0 i0Var;
        if (this.f198i.hasSubMenu() && (i0Var = this.f202m) != null && i0Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }

    public void setExpandedFormat(boolean z3) {
        if (this.f205p != z3) {
            this.f205p = z3;
            g gVar = this.f198i;
            if (gVar != null) {
                e eVar = gVar.f325n;
                eVar.f295k = true;
                eVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f200k = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i3 = this.f208s;
            if (intrinsicWidth > i3) {
                intrinsicHeight = (int) (intrinsicHeight * (i3 / intrinsicWidth));
                intrinsicWidth = i3;
            }
            if (intrinsicHeight > i3) {
                intrinsicWidth = (int) (intrinsicWidth * (i3 / intrinsicHeight));
            } else {
                i3 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i3);
        }
        setCompoundDrawables(drawable, null, null, null);
        f();
    }

    public void setItemInvoker(e.b bVar) {
        this.f201l = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
        this.f207r = i3;
        super.setPadding(i3, i4, i5, i6);
    }

    public void setPopupCallback(b bVar) {
        this.f203n = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f199j = charSequence;
        f();
    }
}
