package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f595c;

    public b1(Context context, TypedArray typedArray) {
        this.f593a = context;
        this.f594b = typedArray;
    }

    public static b1 p(Context context, AttributeSet attributeSet, int[] iArr) {
        return new b1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static b1 q(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i4) {
        return new b1(context, context.obtainStyledAttributes(attributeSet, iArr, i3, i4));
    }

    public boolean a(int i3, boolean z3) {
        return this.f594b.getBoolean(i3, z3);
    }

    public int b(int i3, int i4) {
        return this.f594b.getColor(i3, i4);
    }

    public ColorStateList c(int i3) {
        int resourceId;
        if (this.f594b.hasValue(i3) && (resourceId = this.f594b.getResourceId(i3, 0)) != 0) {
            Context context = this.f593a;
            ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return this.f594b.getColorStateList(i3);
    }

    public float d(int i3, float f4) {
        return this.f594b.getDimension(i3, f4);
    }

    public int e(int i3, int i4) {
        return this.f594b.getDimensionPixelOffset(i3, i4);
    }

    public int f(int i3, int i4) {
        return this.f594b.getDimensionPixelSize(i3, i4);
    }

    public Drawable g(int i3) {
        int resourceId;
        return (!this.f594b.hasValue(i3) || (resourceId = this.f594b.getResourceId(i3, 0)) == 0) ? this.f594b.getDrawable(i3) : f.a.a(this.f593a, resourceId);
    }

    public Drawable h(int i3) {
        int resourceId;
        Drawable drawableF;
        if (!this.f594b.hasValue(i3) || (resourceId = this.f594b.getResourceId(i3, 0)) == 0) {
            return null;
        }
        j jVarA = j.a();
        Context context = this.f593a;
        synchronized (jVarA) {
            drawableF = jVarA.f698a.f(context, resourceId, true);
        }
        return drawableF;
    }

    public Typeface i(int i3, int i4, a0.b.a aVar) {
        int resourceId = this.f594b.getResourceId(i3, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f595c == null) {
            this.f595c = new TypedValue();
        }
        Context context = this.f593a;
        TypedValue typedValue = this.f595c;
        if (context.isRestricted()) {
            return null;
        }
        return a0.b.a(context, resourceId, typedValue, i4, aVar, null, true, false);
    }

    public int j(int i3, int i4) {
        return this.f594b.getInt(i3, i4);
    }

    public int k(int i3, int i4) {
        return this.f594b.getLayoutDimension(i3, i4);
    }

    public int l(int i3, int i4) {
        return this.f594b.getResourceId(i3, i4);
    }

    public String m(int i3) {
        return this.f594b.getString(i3);
    }

    public CharSequence n(int i3) {
        return this.f594b.getText(i3);
    }

    public boolean o(int i3) {
        return this.f594b.hasValue(i3);
    }
}
