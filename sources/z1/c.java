package z1;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public Bitmap A;
    public float B;
    public float C;
    public int[] D;
    public boolean E;
    public final TextPaint F;
    public final TextPaint G;
    public TimeInterpolator H;
    public TimeInterpolator I;
    public float J;
    public float K;
    public float L;
    public ColorStateList M;
    public float N;
    public StaticLayout O;
    public float P;
    public float Q;
    public CharSequence R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f5327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f5328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f5329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f5330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5331h = 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5332i = 16;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5333j = 15.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5334k = 15.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f5335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f5336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f5337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f5338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f5339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f5340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f5341r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f5342s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Typeface f5343t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f5344u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Typeface f5345v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d2.a f5346w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f5347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f5348y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5349z;

    public c(View view) {
        this.f5324a = view;
        TextPaint textPaint = new TextPaint(129);
        this.F = textPaint;
        this.G = new TextPaint(textPaint);
        this.f5329f = new Rect();
        this.f5328e = new Rect();
        this.f5330g = new RectF();
        this.f5327d = 0.5f;
    }

    public static int a(int i3, int i4, float f4) {
        float f5 = 1.0f - f4;
        return Color.argb((int) ((Color.alpha(i4) * f4) + (Color.alpha(i3) * f5)), (int) ((Color.red(i4) * f4) + (Color.red(i3) * f5)), (int) ((Color.green(i4) * f4) + (Color.green(i3) * f5)), (int) ((Color.blue(i4) * f4) + (Color.blue(i3) * f5)));
    }

    public static float i(float f4, float f5, float f6, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f6 = timeInterpolator.getInterpolation(f6);
        }
        return i1.a.a(f4, f5, f6);
    }

    public static boolean l(Rect rect, int i3, int i4, int i5, int i6) {
        return rect.left == i3 && rect.top == i4 && rect.right == i5 && rect.bottom == i6;
    }

    public float b() {
        if (this.f5347x == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.G;
        textPaint.setTextSize(this.f5334k);
        textPaint.setTypeface(this.f5343t);
        textPaint.setLetterSpacing(this.N);
        TextPaint textPaint2 = this.G;
        CharSequence charSequence = this.f5347x;
        return textPaint2.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(CharSequence charSequence) {
        View view = this.f5324a;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        return ((g0.d.c) (view.getLayoutDirection() == 1 ? g0.d.f3808d : g0.d.f3807c)).b(charSequence, 0, charSequence.length());
    }

    public final void d(float f4) {
        this.f5330g.left = i(this.f5328e.left, this.f5329f.left, f4, this.H);
        this.f5330g.top = i(this.f5337n, this.f5338o, f4, this.H);
        this.f5330g.right = i(this.f5328e.right, this.f5329f.right, f4, this.H);
        this.f5330g.bottom = i(this.f5328e.bottom, this.f5329f.bottom, f4, this.H);
        this.f5341r = i(this.f5339p, this.f5340q, f4, this.H);
        this.f5342s = i(this.f5337n, this.f5338o, f4, this.H);
        p(i(this.f5333j, this.f5334k, f4, this.I));
        TimeInterpolator timeInterpolator = i1.a.f4109b;
        this.P = 1.0f - i(0.0f, 1.0f, 1.0f - f4, timeInterpolator);
        View view = this.f5324a;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        view.postInvalidateOnAnimation();
        this.Q = i(1.0f, 0.0f, f4, timeInterpolator);
        this.f5324a.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f5336m;
        ColorStateList colorStateList2 = this.f5335l;
        if (colorStateList != colorStateList2) {
            this.F.setColor(a(h(colorStateList2), g(), f4));
        } else {
            this.F.setColor(g());
        }
        float f5 = this.N;
        if (f5 != 0.0f) {
            this.F.setLetterSpacing(i(0.0f, f5, f4, timeInterpolator));
        } else {
            this.F.setLetterSpacing(f5);
        }
        this.F.setShadowLayer(i(0.0f, this.J, f4, null), i(0.0f, this.K, f4, null), i(0.0f, this.L, f4, null), a(h(null), h(this.M), f4));
        this.f5324a.postInvalidateOnAnimation();
    }

    public final void e(float f4, boolean z3) {
        boolean z4;
        float f5;
        StaticLayout staticLayoutBuild;
        if (this.f5347x == null) {
            return;
        }
        float fWidth = this.f5329f.width();
        float fWidth2 = this.f5328e.width();
        if (Math.abs(f4 - this.f5334k) < 0.001f) {
            f5 = this.f5334k;
            this.B = 1.0f;
            Typeface typeface = this.f5345v;
            Typeface typeface2 = this.f5343t;
            if (typeface != typeface2) {
                this.f5345v = typeface2;
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            float f6 = this.f5333j;
            Typeface typeface3 = this.f5345v;
            Typeface typeface4 = this.f5344u;
            if (typeface3 != typeface4) {
                this.f5345v = typeface4;
                z4 = true;
            } else {
                z4 = false;
            }
            if (Math.abs(f4 - f6) < 0.001f) {
                this.B = 1.0f;
            } else {
                this.B = f4 / this.f5333j;
            }
            float f7 = this.f5334k / this.f5333j;
            fWidth = (!z3 && fWidth2 * f7 > fWidth) ? Math.min(fWidth / f7, fWidth2) : fWidth2;
            f5 = f6;
        }
        if (fWidth > 0.0f) {
            z4 = this.C != f5 || this.E || z4;
            this.C = f5;
            this.E = false;
        }
        if (this.f5348y == null || z4) {
            this.F.setTextSize(this.C);
            this.F.setTypeface(this.f5345v);
            this.F.setLinearText(this.B != 1.0f);
            boolean zC = c(this.f5347x);
            this.f5349z = zC;
            try {
                CharSequence charSequence = this.f5347x;
                TextPaint textPaint = this.F;
                int length = charSequence.length();
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                int iMax = Math.max(0, (int) fWidth);
                CharSequence charSequenceEllipsize = TextUtils.ellipsize(charSequence, textPaint, iMax, truncateAt);
                int iMin = Math.min(charSequenceEllipsize.length(), length);
                if (zC) {
                    alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
                }
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
                builderObtain.setAlignment(alignment2);
                builderObtain.setIncludePad(false);
                builderObtain.setTextDirection(zC ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
                if (truncateAt != null) {
                    builderObtain.setEllipsize(truncateAt);
                }
                builderObtain.setMaxLines(1);
                staticLayoutBuild = builderObtain.build();
            } catch (m e4) {
                Log.e("CollapsingTextHelper", e4.getCause().getMessage(), e4);
                staticLayoutBuild = null;
            }
            Objects.requireNonNull(staticLayoutBuild);
            this.O = staticLayoutBuild;
            this.f5348y = staticLayoutBuild.getText();
        }
    }

    public float f() {
        TextPaint textPaint = this.G;
        textPaint.setTextSize(this.f5334k);
        textPaint.setTypeface(this.f5343t);
        textPaint.setLetterSpacing(this.N);
        return -this.G.ascent();
    }

    public int g() {
        return h(this.f5336m);
    }

    public final int h(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.D;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public void j() {
        this.f5325b = this.f5329f.width() > 0 && this.f5329f.height() > 0 && this.f5328e.width() > 0 && this.f5328e.height() > 0;
    }

    public void k() {
        StaticLayout staticLayout;
        if (this.f5324a.getHeight() <= 0 || this.f5324a.getWidth() <= 0) {
            return;
        }
        float f4 = this.C;
        e(this.f5334k, false);
        CharSequence charSequence = this.f5348y;
        if (charSequence != null && (staticLayout = this.O) != null) {
            this.R = TextUtils.ellipsize(charSequence, this.F, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.R;
        float fMeasureText = charSequence2 != null ? this.F.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f5332i, this.f5349z ? 1 : 0);
        int i3 = absoluteGravity & 112;
        if (i3 == 48) {
            this.f5338o = this.f5329f.top;
        } else if (i3 != 80) {
            this.f5338o = this.f5329f.centerY() - ((this.F.descent() - this.F.ascent()) / 2.0f);
        } else {
            this.f5338o = this.F.ascent() + this.f5329f.bottom;
        }
        int i4 = absoluteGravity & 8388615;
        if (i4 == 1) {
            this.f5340q = this.f5329f.centerX() - (fMeasureText / 2.0f);
        } else if (i4 != 5) {
            this.f5340q = this.f5329f.left;
        } else {
            this.f5340q = this.f5329f.right - fMeasureText;
        }
        e(this.f5333j, false);
        StaticLayout staticLayout2 = this.O;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        CharSequence charSequence3 = this.f5348y;
        float fMeasureText2 = charSequence3 != null ? this.F.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        StaticLayout staticLayout3 = this.O;
        if (staticLayout3 != null) {
            staticLayout3.getLineLeft(0);
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f5331h, this.f5349z ? 1 : 0);
        int i5 = absoluteGravity2 & 112;
        if (i5 == 48) {
            this.f5337n = this.f5328e.top;
        } else if (i5 != 80) {
            this.f5337n = this.f5328e.centerY() - (height / 2.0f);
        } else {
            this.f5337n = this.F.descent() + (this.f5328e.bottom - height);
        }
        int i6 = absoluteGravity2 & 8388615;
        if (i6 == 1) {
            this.f5339p = this.f5328e.centerX() - (fMeasureText2 / 2.0f);
        } else if (i6 != 5) {
            this.f5339p = this.f5328e.left;
        } else {
            this.f5339p = this.f5328e.right - fMeasureText2;
        }
        Bitmap bitmap = this.A;
        if (bitmap != null) {
            bitmap.recycle();
            this.A = null;
        }
        p(f4);
        d(this.f5326c);
    }

    public void m(ColorStateList colorStateList) {
        if (this.f5336m != colorStateList) {
            this.f5336m = colorStateList;
            k();
        }
    }

    public void n(int i3) {
        if (this.f5332i != i3) {
            this.f5332i = i3;
            k();
        }
    }

    public void o(float f4) {
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        if (f4 != this.f5326c) {
            this.f5326c = f4;
            d(f4);
        }
    }

    public final void p(float f4) {
        e(f4, false);
        View view = this.f5324a;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        view.postInvalidateOnAnimation();
    }

    public void q(Typeface typeface) {
        boolean z3;
        d2.a aVar = this.f5346w;
        boolean z4 = true;
        if (aVar != null) {
            aVar.f3321c = true;
        }
        if (this.f5343t != typeface) {
            this.f5343t = typeface;
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f5344u != typeface) {
            this.f5344u = typeface;
        } else {
            z4 = false;
        }
        if (z3 || z4) {
            k();
        }
    }
}
