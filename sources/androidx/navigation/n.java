package androidx.navigation;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1732g;

    public n(boolean z3, int i3, boolean z4, int i4, int i5, int i6, int i7) {
        this.f1726a = z3;
        this.f1727b = i3;
        this.f1728c = z4;
        this.f1729d = i4;
        this.f1730e = i5;
        this.f1731f = i6;
        this.f1732g = i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f1726a == nVar.f1726a && this.f1727b == nVar.f1727b && this.f1728c == nVar.f1728c && this.f1729d == nVar.f1729d && this.f1730e == nVar.f1730e && this.f1731f == nVar.f1731f && this.f1732g == nVar.f1732g;
    }

    public int hashCode() {
        return ((((((((((((this.f1726a ? 1 : 0) * 31) + this.f1727b) * 31) + (this.f1728c ? 1 : 0)) * 31) + this.f1729d) * 31) + this.f1730e) * 31) + this.f1731f) * 31) + this.f1732g;
    }
}
