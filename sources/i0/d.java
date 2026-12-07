package i0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4047a;

    public d(Object obj) {
        this.f4047a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f4047a, ((d) obj).f4047a);
    }

    public int hashCode() {
        Object obj = this.f4047a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbA = android.support.v4.media.b.a("DisplayCutoutCompat{");
        sbA.append(this.f4047a);
        sbA.append("}");
        return sbA.toString();
    }
}
