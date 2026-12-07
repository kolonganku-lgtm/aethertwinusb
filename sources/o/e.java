package o;

/* JADX INFO: loaded from: classes.dex */
public class e<E> implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f4418h = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4419d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f4420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f4421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4422g;

    public e() {
        int iF = d.f(10);
        this.f4420e = new long[iF];
        this.f4421f = new Object[iF];
    }

    public void a() {
        int i3 = this.f4422g;
        Object[] objArr = this.f4421f;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        this.f4422g = 0;
        this.f4419d = false;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.f4420e = (long[]) this.f4420e.clone();
            eVar.f4421f = (Object[]) this.f4421f.clone();
            return eVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public boolean c(long j3) {
        if (this.f4419d) {
            d();
        }
        return d.b(this.f4420e, this.f4422g, j3) >= 0;
    }

    public final void d() {
        int i3 = this.f4422g;
        long[] jArr = this.f4420e;
        Object[] objArr = this.f4421f;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = objArr[i5];
            if (obj != f4418h) {
                if (i5 != i4) {
                    jArr[i4] = jArr[i5];
                    objArr[i4] = obj;
                    objArr[i5] = null;
                }
                i4++;
            }
        }
        this.f4419d = false;
        this.f4422g = i4;
    }

    public E e(long j3) {
        return f(j3, null);
    }

    public E f(long j3, E e4) {
        int iB = d.b(this.f4420e, this.f4422g, j3);
        if (iB >= 0) {
            Object[] objArr = this.f4421f;
            if (objArr[iB] != f4418h) {
                return (E) objArr[iB];
            }
        }
        return e4;
    }

    public boolean g() {
        return k() == 0;
    }

    public long h(int i3) {
        if (this.f4419d) {
            d();
        }
        return this.f4420e[i3];
    }

    public void i(long j3, E e4) {
        int iB = d.b(this.f4420e, this.f4422g, j3);
        if (iB >= 0) {
            this.f4421f[iB] = e4;
            return;
        }
        int i3 = ~iB;
        int i4 = this.f4422g;
        if (i3 < i4) {
            Object[] objArr = this.f4421f;
            if (objArr[i3] == f4418h) {
                this.f4420e[i3] = j3;
                objArr[i3] = e4;
                return;
            }
        }
        if (this.f4419d && i4 >= this.f4420e.length) {
            d();
            i3 = ~d.b(this.f4420e, this.f4422g, j3);
        }
        int i5 = this.f4422g;
        if (i5 >= this.f4420e.length) {
            int iF = d.f(i5 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.f4420e;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f4421f;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4420e = jArr;
            this.f4421f = objArr2;
        }
        int i6 = this.f4422g;
        if (i6 - i3 != 0) {
            long[] jArr3 = this.f4420e;
            int i7 = i3 + 1;
            System.arraycopy(jArr3, i3, jArr3, i7, i6 - i3);
            Object[] objArr4 = this.f4421f;
            System.arraycopy(objArr4, i3, objArr4, i7, this.f4422g - i3);
        }
        this.f4420e[i3] = j3;
        this.f4421f[i3] = e4;
        this.f4422g++;
    }

    public void j(long j3) {
        int iB = d.b(this.f4420e, this.f4422g, j3);
        if (iB >= 0) {
            Object[] objArr = this.f4421f;
            Object obj = objArr[iB];
            Object obj2 = f4418h;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f4419d = true;
            }
        }
    }

    public int k() {
        if (this.f4419d) {
            d();
        }
        return this.f4422g;
    }

    public E l(int i3) {
        if (this.f4419d) {
            d();
        }
        return (E) this.f4421f[i3];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4422g * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f4422g; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(h(i3));
            sb.append('=');
            E eL = l(i3);
            if (eL != this) {
                sb.append(eL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
