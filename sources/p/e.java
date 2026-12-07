package p;

/* JADX INFO: loaded from: classes.dex */
public class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f4559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4560c;

    public e(int i3, int i4) {
        this.f4558a = i4;
        if (i4 != 1) {
            if (i3 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f4559b = new Object[i3];
        } else {
            if (i3 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f4559b = new Object[i3];
        }
    }

    public Object a() {
        switch (this.f4558a) {
            case 0:
                int i3 = this.f4560c;
                if (i3 <= 0) {
                    return null;
                }
                int i4 = i3 - 1;
                Object[] objArr = this.f4559b;
                Object obj = objArr[i4];
                objArr[i4] = null;
                this.f4560c = i4;
                return obj;
            default:
                int i5 = this.f4560c;
                if (i5 <= 0) {
                    return null;
                }
                int i6 = i5 - 1;
                Object[] objArr2 = this.f4559b;
                Object obj2 = objArr2[i6];
                objArr2[i6] = null;
                this.f4560c = i6;
                return obj2;
        }
    }

    public boolean b(T t3) {
        for (int i3 = 0; i3 < this.f4560c; i3++) {
            if (this.f4559b[i3] == t3) {
                return true;
            }
        }
        return false;
    }

    public boolean c(Object obj) {
        switch (this.f4558a) {
            case 0:
                int i3 = this.f4560c;
                Object[] objArr = this.f4559b;
                if (i3 >= objArr.length) {
                    return false;
                }
                objArr[i3] = obj;
                this.f4560c = i3 + 1;
                return true;
            default:
                if (b(obj)) {
                    throw new IllegalStateException("Already in the pool!");
                }
                int i4 = this.f4560c;
                Object[] objArr2 = this.f4559b;
                if (i4 >= objArr2.length) {
                    return false;
                }
                objArr2[i4] = obj;
                this.f4560c = i4 + 1;
                return true;
        }
    }
}
