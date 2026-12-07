package u2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    static {
        new c(1, 0);
    }

    public c(int i3, int i4) {
        super(i3, i4, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f4898d != cVar.f4898d || this.f4899e != cVar.f4899e) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f4898d * 31) + this.f4899e;
    }

    public boolean isEmpty() {
        return this.f4898d > this.f4899e;
    }

    public String toString() {
        return this.f4898d + ".." + this.f4899e;
    }
}
