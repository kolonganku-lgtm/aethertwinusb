package g2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3817b;

    public b(float f4, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f3816a;
            f4 += ((b) cVar).f3817b;
        }
        this.f3816a = cVar;
        this.f3817b = f4;
    }

    @Override // g2.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f3816a.a(rectF) + this.f3817b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3816a.equals(bVar.f3816a) && this.f3817b == bVar.f3817b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3816a, Float.valueOf(this.f3817b)});
    }
}
