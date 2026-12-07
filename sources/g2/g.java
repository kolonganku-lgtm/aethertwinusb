package g2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3864a;

    public g(float f4) {
        this.f3864a = f4;
    }

    @Override // g2.c
    public float a(RectF rectF) {
        return rectF.height() * this.f3864a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f3864a == ((g) obj).f3864a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3864a)});
    }
}
