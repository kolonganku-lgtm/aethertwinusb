package g0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements Spannable {
    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i3, int i4, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        throw null;
    }

    @Override // java.lang.CharSequence
    public int length() {
        throw null;
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i3, int i4, Class cls) {
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw null;
        }
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i3, int i4, int i5) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw null;
        }
        throw null;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i3, int i4) {
        throw null;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        throw null;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextPaint f3801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextDirectionHeuristic f3802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3804d;

        @SuppressLint({"NewApi"})
        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i3, int i4) {
            if (Build.VERSION.SDK_INT >= 29) {
                new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i3).setHyphenationFrequency(i4).setTextDirection(textDirectionHeuristic).build();
            }
            this.f3801a = textPaint;
            this.f3802b = textDirectionHeuristic;
            this.f3803c = i3;
            this.f3804d = i4;
        }

        public boolean a(a aVar) {
            if (this.f3803c != aVar.f3803c || this.f3804d != aVar.f3804d || this.f3801a.getTextSize() != aVar.f3801a.getTextSize() || this.f3801a.getTextScaleX() != aVar.f3801a.getTextScaleX() || this.f3801a.getTextSkewX() != aVar.f3801a.getTextSkewX() || this.f3801a.getLetterSpacing() != aVar.f3801a.getLetterSpacing() || !TextUtils.equals(this.f3801a.getFontFeatureSettings(), aVar.f3801a.getFontFeatureSettings()) || this.f3801a.getFlags() != aVar.f3801a.getFlags() || !this.f3801a.getTextLocales().equals(aVar.f3801a.getTextLocales())) {
                return false;
            }
            if (this.f3801a.getTypeface() == null) {
                return aVar.f3801a.getTypeface() == null;
            }
            return this.f3801a.getTypeface().equals(aVar.f3801a.getTypeface());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f3802b == aVar.f3802b;
        }

        public int hashCode() {
            return Objects.hash(Float.valueOf(this.f3801a.getTextSize()), Float.valueOf(this.f3801a.getTextScaleX()), Float.valueOf(this.f3801a.getTextSkewX()), Float.valueOf(this.f3801a.getLetterSpacing()), Integer.valueOf(this.f3801a.getFlags()), this.f3801a.getTextLocales(), this.f3801a.getTypeface(), Boolean.valueOf(this.f3801a.isElegantTextHeight()), this.f3802b, Integer.valueOf(this.f3803c), Integer.valueOf(this.f3804d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            StringBuilder sbA = android.support.v4.media.b.a("textSize=");
            sbA.append(this.f3801a.getTextSize());
            sb.append(sbA.toString());
            sb.append(", textScaleX=" + this.f3801a.getTextScaleX());
            sb.append(", textSkewX=" + this.f3801a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f3801a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f3801a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f3801a.getTextLocales());
            sb.append(", typeface=" + this.f3801a.getTypeface());
            sb.append(", variationSettings=" + this.f3801a.getFontVariationSettings());
            sb.append(", textDir=" + this.f3802b);
            sb.append(", breakStrategy=" + this.f3803c);
            sb.append(", hyphenationFrequency=" + this.f3804d);
            sb.append("}");
            return sb.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f3801a = params.getTextPaint();
            this.f3802b = params.getTextDirection();
            this.f3803c = params.getBreakStrategy();
            this.f3804d = params.getHyphenationFrequency();
        }
    }
}
