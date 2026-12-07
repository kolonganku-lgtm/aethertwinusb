package d2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f3327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f3328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f3336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3337k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3338l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3339m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f3340n;

    public f(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, h1.a.H);
        this.f3337k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f3327a = c.a(context, typedArrayObtainStyledAttributes, 3);
        c.a(context, typedArrayObtainStyledAttributes, 4);
        c.a(context, typedArrayObtainStyledAttributes, 5);
        this.f3330d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f3331e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i4 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f3338l = typedArrayObtainStyledAttributes.getResourceId(i4, 0);
        this.f3329c = typedArrayObtainStyledAttributes.getString(i4);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f3328b = c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f3332f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f3333g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f3334h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i3, h1.a.f3953x);
        this.f3335i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f3336j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        if (this.f3340n == null && (str = this.f3329c) != null) {
            this.f3340n = Typeface.create(str, this.f3330d);
        }
        if (this.f3340n == null) {
            int i3 = this.f3331e;
            if (i3 == 1) {
                this.f3340n = Typeface.SANS_SERIF;
            } else if (i3 == 2) {
                this.f3340n = Typeface.SERIF;
            } else if (i3 != 3) {
                this.f3340n = Typeface.DEFAULT;
            } else {
                this.f3340n = Typeface.MONOSPACE;
            }
            this.f3340n = Typeface.create(this.f3340n, this.f3330d);
        }
    }

    public Typeface b(Context context) {
        if (this.f3339m) {
            return this.f3340n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = context.isRestricted() ? null : a0.b.a(context, this.f3338l, new TypedValue(), 0, null, null, false, false);
                this.f3340n = typefaceA;
                if (typefaceA != null) {
                    this.f3340n = Typeface.create(typefaceA, this.f3330d);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e4) {
                StringBuilder sbA = android.support.v4.media.b.a("Error loading font ");
                sbA.append(this.f3329c);
                Log.d("TextAppearance", sbA.toString(), e4);
            }
        }
        a();
        this.f3339m = true;
        return this.f3340n;
    }

    public void c(Context context, k.c cVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i3 = this.f3338l;
        if (i3 == 0) {
            this.f3339m = true;
        }
        if (this.f3339m) {
            cVar.d(this.f3340n, true);
            return;
        }
        try {
            d dVar = new d(this, cVar);
            if (context.isRestricted()) {
                dVar.a(-4, null);
            } else {
                a0.b.a(context, i3, new TypedValue(), 0, dVar, null, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f3339m = true;
            cVar.c(1);
        } catch (Exception e4) {
            StringBuilder sbA = android.support.v4.media.b.a("Error loading font ");
            sbA.append(this.f3329c);
            Log.d("TextAppearance", sbA.toString(), e4);
            this.f3339m = true;
            cVar.c(-3);
        }
    }

    public final boolean d(Context context) {
        int i3 = this.f3338l;
        Typeface typefaceA = null;
        if (i3 != 0 && !context.isRestricted()) {
            typefaceA = a0.b.a(context, i3, new TypedValue(), 0, null, null, false, true);
        }
        return typefaceA != null;
    }

    public void e(Context context, TextPaint textPaint, k.c cVar) {
        f(context, textPaint, cVar);
        ColorStateList colorStateList = this.f3327a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f4 = this.f3334h;
        float f5 = this.f3332f;
        float f6 = this.f3333g;
        ColorStateList colorStateList2 = this.f3328b;
        textPaint.setShadowLayer(f4, f5, f6, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void f(Context context, TextPaint textPaint, k.c cVar) {
        if (d(context)) {
            g(textPaint, b(context));
            return;
        }
        a();
        g(textPaint, this.f3340n);
        c(context, new e(this, textPaint, cVar));
    }

    public void g(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i3 = (~typeface.getStyle()) & this.f3330d;
        textPaint.setFakeBoldText((i3 & 1) != 0);
        textPaint.setTextSkewX((i3 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f3337k);
        if (this.f3335i) {
            textPaint.setLetterSpacing(this.f3336j);
        }
    }
}
