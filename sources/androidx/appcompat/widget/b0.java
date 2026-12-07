package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f579l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public static ConcurrentHashMap<String, Method> f580m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public static ConcurrentHashMap<String, Field> f581n = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f582a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f583b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f584c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f585d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f586e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f587f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f588g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f591j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f592k;

    public static class a extends c {
        @Override // androidx.appcompat.widget.b0.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) b0.e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    public static class b extends a {
        @Override // androidx.appcompat.widget.b0.a, androidx.appcompat.widget.b0.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.b0.c
        public boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    public static class c {
        public void a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        public boolean b(TextView textView) {
            return ((Boolean) b0.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    public b0(TextView textView) {
        this.f590i = textView;
        this.f591j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f592k = new b();
        } else {
            this.f592k = new a();
        }
    }

    public static Method d(String str) {
        try {
            Method declaredMethod = f580m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                f580m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e4);
            return null;
        }
    }

    public static <T> T e(Object obj, String str, T t3) {
        try {
            return (T) d(str).invoke(obj, new Object[0]);
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e4);
            return t3;
        }
    }

    public void a() {
        if (i() && this.f582a != 0) {
            if (this.f583b) {
                if (this.f590i.getMeasuredHeight() <= 0 || this.f590i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f592k.b(this.f590i) ? 1048576 : (this.f590i.getMeasuredWidth() - this.f590i.getTotalPaddingLeft()) - this.f590i.getTotalPaddingRight();
                int height = (this.f590i.getHeight() - this.f590i.getCompoundPaddingBottom()) - this.f590i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f579l;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float fC = c(rectF);
                    if (fC != this.f590i.getTextSize()) {
                        f(0, fC);
                    }
                }
            }
            this.f583b = true;
        }
    }

    public final int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i3 : iArr) {
            if (i3 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i3)) < 0) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = ((Integer) arrayList.get(i4)).intValue();
        }
        return iArr2;
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f587f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i3 = length - 1;
        int i4 = 1;
        int i5 = 0;
        while (i4 <= i3) {
            int i6 = (i4 + i3) / 2;
            int i7 = this.f587f[i6];
            CharSequence text = this.f590i.getText();
            TransformationMethod transformationMethod = this.f590i.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f590i)) != null) {
                text = transformation;
            }
            int maxLines = this.f590i.getMaxLines();
            TextPaint textPaint = this.f589h;
            if (textPaint == null) {
                this.f589h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f589h.set(this.f590i.getPaint());
            this.f589h.setTextSize(i7);
            Layout.Alignment alignment = (Layout.Alignment) e(this.f590i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), this.f589h, Math.round(rectF.right));
            builderObtain.setAlignment(alignment).setLineSpacing(this.f590i.getLineSpacingExtra(), this.f590i.getLineSpacingMultiplier()).setIncludePad(this.f590i.getIncludeFontPadding()).setBreakStrategy(this.f590i.getBreakStrategy()).setHyphenationFrequency(this.f590i.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
            try {
                this.f592k.a(builderObtain, this.f590i);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            StaticLayout staticLayoutBuild = builderObtain.build();
            if ((maxLines == -1 || (staticLayoutBuild.getLineCount() <= maxLines && staticLayoutBuild.getLineEnd(staticLayoutBuild.getLineCount() - 1) == text.length())) && ((float) staticLayoutBuild.getHeight()) <= rectF.bottom) {
                int i8 = i6 + 1;
                i5 = i4;
                i4 = i8;
            } else {
                i5 = i6 - 1;
                i3 = i5;
            }
        }
        return this.f587f[i5];
    }

    public void f(int i3, float f4) {
        Context context = this.f591j;
        float fApplyDimension = TypedValue.applyDimension(i3, f4, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        if (fApplyDimension != this.f590i.getPaint().getTextSize()) {
            this.f590i.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = this.f590i.isInLayout();
            if (this.f590i.getLayout() != null) {
                this.f583b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(this.f590i, new Object[0]);
                    }
                } catch (Exception e4) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e4);
                }
                if (zIsInLayout) {
                    this.f590i.forceLayout();
                } else {
                    this.f590i.requestLayout();
                }
                this.f590i.invalidate();
            }
        }
    }

    public final boolean g() {
        if (i() && this.f582a == 1) {
            if (!this.f588g || this.f587f.length == 0) {
                int iFloor = ((int) Math.floor((this.f586e - this.f585d) / this.f584c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i3 = 0; i3 < iFloor; i3++) {
                    iArr[i3] = Math.round((i3 * this.f584c) + this.f585d);
                }
                this.f587f = b(iArr);
            }
            this.f583b = true;
        } else {
            this.f583b = false;
        }
        return this.f583b;
    }

    public final boolean h() {
        int[] iArr = this.f587f;
        int length = iArr.length;
        boolean z3 = length > 0;
        this.f588g = z3;
        if (z3) {
            this.f582a = 1;
            this.f585d = iArr[0];
            this.f586e = iArr[length - 1];
            this.f584c = -1.0f;
        }
        return z3;
    }

    public final boolean i() {
        return !(this.f590i instanceof k);
    }

    public final void j(float f4, float f5, float f6) {
        if (f4 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f4 + "px) is less or equal to (0px)");
        }
        if (f5 <= f4) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f5 + "px) is less or equal to minimum auto-size text size (" + f4 + "px)");
        }
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f6 + "px) is less or equal to (0px)");
        }
        this.f582a = 1;
        this.f585d = f4;
        this.f586e = f5;
        this.f584c = f6;
        this.f588g = false;
    }
}
