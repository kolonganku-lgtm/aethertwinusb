package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends TextView implements l0.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Future<g0.b> f577h;

    public a0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f573d;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (l0.b.f4334b) {
            return super.getAutoSizeMaxTextSize();
        }
        y yVar = this.f574e;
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
        y yVar = this.f574e;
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
        y yVar = this.f574e;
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
        y yVar = this.f574e;
        return yVar != null ? yVar.f865i.f587f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (l0.b.f4334b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        y yVar = this.f574e;
        if (yVar != null) {
            return yVar.f865i.f582a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f573d;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f573d;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        z0 z0Var = this.f574e.f864h;
        if (z0Var != null) {
            return z0Var.f878a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        z0 z0Var = this.f574e.f864h;
        if (z0Var != null) {
            return z0Var.f879b;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future<g0.b> future = this.f577h;
        if (future != null) {
            try {
                this.f577h = null;
                l0.d.e(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        x xVar;
        return (Build.VERSION.SDK_INT >= 28 || (xVar = this.f575f) == null) ? super.getTextClassifier() : xVar.a();
    }

    public g0.b.a getTextMetricsParamsCompat() {
        return l0.d.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f574e.g(this, inputConnectionOnCreateInputConnection, editorInfo);
        d.a.f(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        y yVar = this.f574e;
        if (yVar == null || l0.b.f4334b) {
            return;
        }
        yVar.f865i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i4) {
        Future<g0.b> future = this.f577h;
        if (future != null) {
            try {
                this.f577h = null;
                l0.d.e(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i3, i4);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        super.onTextChanged(charSequence, i3, i4, i5);
        y yVar = this.f574e;
        if (yVar == null || l0.b.f4334b || !yVar.d()) {
            return;
        }
        this.f574e.f865i.a();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i4, int i5, int i6) {
        if (l0.b.f4334b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i3, i4, i5, i6);
            return;
        }
        y yVar = this.f574e;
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
        y yVar = this.f574e;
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
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.j(i3);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f573d;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        e eVar = this.f573d;
        if (eVar != null) {
            eVar.f(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(l0.d.f(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i3);
        } else {
            l0.d.b(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i3);
        } else {
            l0.d.c(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i3) {
        l0.d.d(this, i3);
    }

    public void setPrecomputedText(g0.b bVar) {
        l0.d.e(this, bVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f573d;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f573d;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f574e.k(colorStateList);
        this.f574e.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f574e.l(mode);
        this.f574e.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.f(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        x xVar;
        if (Build.VERSION.SDK_INT >= 28 || (xVar = this.f575f) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            xVar.f856b = textClassifier;
        }
    }

    public void setTextFuture(Future<g0.b> future) {
        this.f577h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(g0.b.a aVar) {
        TextDirectionHeuristic textDirectionHeuristic = aVar.f3802b;
        int i3 = 1;
        if (textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_RTL && textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
                i3 = 2;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
                i3 = 3;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
                i3 = 4;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
                i3 = 5;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                i3 = 6;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL) {
                i3 = 7;
            }
        }
        setTextDirection(i3);
        getPaint().set(aVar.f3801a);
        setBreakStrategy(aVar.f3803c);
        setHyphenationFrequency(aVar.f3804d);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i3, float f4) {
        boolean z3 = l0.b.f4334b;
        if (z3) {
            super.setTextSize(i3, f4);
            return;
        }
        y yVar = this.f574e;
        if (yVar == null || z3 || yVar.d()) {
            return;
        }
        yVar.f865i.f(i3, f4);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i3) {
        if (this.f576g) {
            return;
        }
        Typeface typefaceCreate = null;
        if (typeface != null && i3 > 0) {
            Context context = getContext();
            b0.i iVar = b0.d.f2376a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i3);
        }
        this.f576g = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i3);
        } finally {
            this.f576g = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        y0.a(context);
        this.f576g = false;
        w0.a(this, getContext());
        e eVar = new e(this);
        this.f573d = eVar;
        eVar.d(attributeSet, i3);
        y yVar = new y(this);
        this.f574e = yVar;
        yVar.e(attributeSet, i3);
        yVar.b();
        this.f575f = new x(this);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i3 != 0 ? f.a.a(context, i3) : null, i4 != 0 ? f.a.a(context, i4) : null, i5 != 0 ? f.a.a(context, i5) : null, i6 != 0 ? f.a.a(context, i6) : null);
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i3 != 0 ? f.a.a(context, i3) : null, i4 != 0 ? f.a.a(context, i4) : null, i5 != 0 ? f.a.a(context, i5) : null, i6 != 0 ? f.a.a(context, i6) : null);
        y yVar = this.f574e;
        if (yVar != null) {
            yVar.b();
        }
    }
}
