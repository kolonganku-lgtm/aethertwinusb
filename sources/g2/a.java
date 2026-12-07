package g2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3815a;

    public a(float f4) {
        this.f3815a = f4;
    }

    @Override // g2.c
    public float a(RectF rectF) {
        return this.f3815a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f3815a == ((a) obj).f3815a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3815a)});
    }
}
