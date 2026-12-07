package o;

/* JADX INFO: loaded from: classes.dex */
public class i<E> implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f4452h = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4453d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f4454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f4455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4456g;

    public i() {
        int iE = d.e(10);
        this.f4454e = new int[iE];
        this.f4455f = new Object[iE];
    }

    public void a(int i3, E e4) {
        int i4 = this.f4456g;
        if (i4 != 0 && i3 <= this.f4454e[i4 - 1]) {
            g(i3, e4);
            return;
        }
        if (this.f4453d && i4 >= this.f4454e.length) {
            c();
        }
        int i5 = this.f4456g;
        if (i5 >= this.f4454e.length) {
            int iE = d.e(i5 + 1);
            int[] iArr = new int[iE];
            Object[] objArr = new Object[iE];
            int[] iArr2 = this.f4454e;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f4455f;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f4454e = iArr;
            this.f4455f = objArr;
        }
        this.f4454e[i5] = i3;
        this.f4455f[i5] = e4;
        this.f4456g = i5 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f4454e = (int[]) this.f4454e.clone();
            iVar.f4455f = (Object[]) this.f4455f.clone();
            return iVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public final void c() {
        int i3 = this.f4456g;
        int[] iArr = this.f4454e;
        Object[] objArr = this.f4455f;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = objArr[i5];
            if (obj != f4452h) {
                if (i5 != i4) {
                    iArr[i4] = iArr[i5];
                    objArr[i4] = obj;
                    objArr[i5] = null;
                }
                i4++;
            }
        }
        this.f4453d = false;
        this.f4456g = i4;
    }

    public E d(int i3) {
        return e(i3, null);
    }

    public E e(int i3, E e4) {
        int iA = d.a(this.f4454e, this.f4456g, i3);
        if (iA >= 0) {
            Object[] objArr = this.f4455f;
            if (objArr[iA] != f4452h) {
                return (E) objArr[iA];
            }
        }
        return e4;
    }

    public int f(int i3) {
        if (this.f4453d) {
            c();
        }
        return this.f4454e[i3];
    }

    public void g(int i3, E e4) {
        int iA = d.a(this.f4454e, this.f4456g, i3);
        if (iA >= 0) {
            this.f4455f[iA] = e4;
            return;
        }
        int i4 = ~iA;
        int i5 = this.f4456g;
        if (i4 < i5) {
            Object[] objArr = this.f4455f;
            if (objArr[i4] == f4452h) {
                this.f4454e[i4] = i3;
                objArr[i4] = e4;
                return;
            }
        }
        if (this.f4453d && i5 >= this.f4454e.length) {
            c();
            i4 = ~d.a(this.f4454e, this.f4456g, i3);
        }
        int i6 = this.f4456g;
        if (i6 >= this.f4454e.length) {
            int iE = d.e(i6 + 1);
            int[] iArr = new int[iE];
            Object[] objArr2 = new Object[iE];
            int[] iArr2 = this.f4454e;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f4455f;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4454e = iArr;
            this.f4455f = objArr2;
        }
        int i7 = this.f4456g;
        if (i7 - i4 != 0) {
            int[] iArr3 = this.f4454e;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr4 = this.f4455f;
            System.arraycopy(objArr4, i4, objArr4, i8, this.f4456g - i4);
        }
        this.f4454e[i4] = i3;
        this.f4455f[i4] = e4;
        this.f4456g++;
    }

    public int h() {
        if (this.f4453d) {
            c();
        }
        return this.f4456g;
    }

    public E i(int i3) {
        if (this.f4453d) {
            c();
        }
        return (E) this.f4455f[i3];
    }

    public String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4456g * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f4456g; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(f(i3));
            sb.append('=');
            E eI = i(i3);
            if (eI != this) {
                sb.append(eI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
