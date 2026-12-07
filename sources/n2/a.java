package n2;

import g2.e;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements Serializable {

    /* JADX INFO: renamed from: n2.a$a, reason: collision with other inner class name */
    public static final class C0066a implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Throwable f4400d;

        public C0066a(Throwable th) {
            this.f4400d = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C0066a) && e.a(this.f4400d, ((C0066a) obj).f4400d);
        }

        public int hashCode() {
            return this.f4400d.hashCode();
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("Failure(");
            sbA.append(this.f4400d);
            sbA.append(')');
            return sbA.toString();
        }
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof C0066a) {
            return ((C0066a) obj).f4400d;
        }
        return null;
    }
}
