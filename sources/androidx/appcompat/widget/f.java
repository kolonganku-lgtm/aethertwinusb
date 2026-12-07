package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class f extends Button implements l0.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f653e;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f652d;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f653e;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (l0.b.f4334b) {
            return super.getAutoSizeMaxTextSize();
        }
        y yVar = this.f653e;
        if (yVar != null) {
            return Math.round(yVar.f865i.f586e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (l0.b.f4334b) {
            return super.getAutoSizeMinTextSize();
        }
        y yVar = this.f653e;
        if (yVar != null) {
            return Math.round(yVar.f865i.f585d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (l0.b.f4334b) {
            return super.getAutoSizeStepGranularity();
        }
        y yVar = this.f653e;
        if (yVar != null) {
            return Math.round(yVar.f865i.f584c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (l0.b.f4334b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        y yVar = this.f653e;
        return yVar != null ? yVar.f865i.f587f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (l0.b.f4334b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        y yVar = this.f653e;
        if (yVar != null) {
            return yVar.f865i.f582a;
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f652d;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f652d;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        z0 z0Var = this.f653e.f864h;
        if (z0Var != null) {
            return z0Var.f878a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        z0 z0Var = this.f653e.f864h;
        if (z0Var != null) {
            return z0Var.f879b;
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        y yVar = this.f653e;
        if (yVar == null || l0.b.f4334b) {
            return;
        }
        yVar.f865i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        super.onTextChanged(charSequence, i3, i4, i5);
        y yVar = this.f653e;
        if (yVar == null || l0.b.f4334b || !yVar.d()) {
            return;
        }
        this.f653e.f865i.a();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i4, int i5, int i6) {
        if (l0.b.f4334b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i3, i4, i5, i6);
            return;
        }
        y yVar = this.f653e;
        if (yVar != null) {
            yVar.h(i3, i4, i5, i6);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i3) {
        if (l0.b.f4334b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
            return;
        }
        y yVar = this.f653e;
        if (yVar != null) {
            yVar.i(iArr, i3);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i3) {
        if (l0.b.f4334b) {
            super.setAutoSizeTextTypeWithDefaults(i3);
            return;
        }
        y yVar = this.f653e;
        if (yVar != null) {
            yVar.j(i3);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f652d;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        e eVar = this.f652d;
        if (eVar != null) {
            eVar.f(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(l0.d.f(this, callback));
    }

    public void setSupportAllCaps(boolean z3) {
        y yVar = this.f653e;
        if (yVar != null) {
            yVar.f857a.setAllCaps(z3);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f652d;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f652d;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f653e.k(colorStateList);
        this.f653e.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f653e.l(mode);
        this.f653e.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        y yVar = this.f653e;
        if (yVar != null) {
            yVar.f(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i3, float f4) {
        boolean z3 = l0.b.f4334b;
        if (z3) {
            super.setTextSize(i3, f4);
            return;
        }
        y yVar = this.f653e;
        if (yVar == null || z3 || yVar.d()) {
            return;
        }
        yVar.f865i.f(i3, f4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        y0.a(context);
        w0.a(this, getContext());
        e eVar = new e(this);
        this.f652d = eVar;
        eVar.d(attributeSet, i3);
        y yVar = new y(this);
        this.f653e = yVar;
        yVar.e(attributeSet, i3);
        yVar.b();
    }
}
