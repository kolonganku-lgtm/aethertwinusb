package o;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4405h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object[] f4406i = new Object[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Object[] f4407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f4408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Object[] f4409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f4410m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f4411d = f4405h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f4412e = f4406i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4413f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g<E, E> f4414g;

    public static void b(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                if (f4410m < 10) {
                    objArr[0] = f4409l;
                    objArr[1] = iArr;
                    for (int i4 = i3 - 1; i4 >= 2; i4--) {
                        objArr[i4] = null;
                    }
                    f4409l = objArr;
                    f4410m++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (c.class) {
                if (f4408k < 10) {
                    objArr[0] = f4407j;
                    objArr[1] = iArr;
                    for (int i5 = i3 - 1; i5 >= 2; i5--) {
                        objArr[i5] = null;
                    }
                    f4407j = objArr;
                    f4408k++;
                }
            }
        }
    }

    public final void a(int i3) {
        if (i3 == 8) {
            synchronized (c.class) {
                Object[] objArr = f4409l;
                if (objArr != null) {
                    this.f4412e = objArr;
                    f4409l = (Object[]) objArr[0];
                    this.f4411d = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f4410m--;
                    return;
                }
            }
        } else if (i3 == 4) {
            synchronized (c.class) {
                Object[] objArr2 = f4407j;
                if (objArr2 != null) {
                    this.f4412e = objArr2;
                    f4407j = (Object[]) objArr2[0];
                    this.f4411d = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f4408k--;
                    return;
                }
            }
        }
        this.f4411d = new int[i3];
        this.f4412e = new Object[i3];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e4) {
        int i3;
        int iC;
        if (e4 == null) {
            iC = d();
            i3 = 0;
        } else {
            int iHashCode = e4.hashCode();
            i3 = iHashCode;
            iC = c(e4, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i4 = ~iC;
        int i5 = this.f4413f;
        int[] iArr = this.f4411d;
        if (i5 >= iArr.length) {
            int i6 = 4;
            if (i5 >= 8) {
                i6 = (i5 >> 1) + i5;
            } else if (i5 >= 4) {
                i6 = 8;
            }
            Object[] objArr = this.f4412e;
            a(i6);
            int[] iArr2 = this.f4411d;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f4412e, 0, objArr.length);
            }
            b(iArr, objArr, this.f4413f);
        }
        int i7 = this.f4413f;
        if (i4 < i7) {
            int[] iArr3 = this.f4411d;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr2 = this.f4412e;
            System.arraycopy(objArr2, i4, objArr2, i8, this.f4413f - i4);
        }
        this.f4411d[i4] = i3;
        this.f4412e[i4] = e4;
        this.f4413f++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f4413f;
        int[] iArr = this.f4411d;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f4412e;
            a(size);
            int i3 = this.f4413f;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f4411d, 0, i3);
                System.arraycopy(objArr, 0, this.f4412e, 0, this.f4413f);
            }
            b(iArr, objArr, this.f4413f);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final int c(Object obj, int i3) {
        int i4 = this.f4413f;
        if (i4 == 0) {
            return -1;
        }
        int iA = d.a(this.f4411d, i4, i3);
        if (iA < 0 || obj.equals(this.f4412e[iA])) {
            return iA;
        }
        int i5 = iA + 1;
        while (i5 < i4 && this.f4411d[i5] == i3) {
            if (obj.equals(this.f4412e[i5])) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iA - 1; i6 >= 0 && this.f4411d[i6] == i3; i6--) {
            if (obj.equals(this.f4412e[i6])) {
                return i6;
            }
        }
        return ~i5;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i3 = this.f4413f;
        if (i3 != 0) {
            b(this.f4411d, this.f4412e, i3);
            this.f4411d = f4405h;
            this.f4412e = f4406i;
            this.f4413f = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d() {
        int i3 = this.f4413f;
        if (i3 == 0) {
            return -1;
        }
        int iA = d.a(this.f4411d, i3, 0);
        if (iA < 0 || this.f4412e[iA] == null) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f4411d[i4] == 0) {
            if (this.f4412e[i4] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f4411d[i5] == 0; i5--) {
            if (this.f4412e[i5] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    public E e(int i3) {
        Object[] objArr = this.f4412e;
        E e4 = (E) objArr[i3];
        int i4 = this.f4413f;
        if (i4 <= 1) {
            b(this.f4411d, objArr, i4);
            this.f4411d = f4405h;
            this.f4412e = f4406i;
            this.f4413f = 0;
        } else {
            int[] iArr = this.f4411d;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                int i5 = i4 - 1;
                this.f4413f = i5;
                if (i3 < i5) {
                    int i6 = i3 + 1;
                    System.arraycopy(iArr, i6, iArr, i3, i5 - i3);
                    Object[] objArr2 = this.f4412e;
                    System.arraycopy(objArr2, i6, objArr2, i3, this.f4413f - i3);
                }
                this.f4412e[this.f4413f] = null;
            } else {
                a(i4 > 8 ? i4 + (i4 >> 1) : 8);
                this.f4413f--;
                if (i3 > 0) {
                    System.arraycopy(iArr, 0, this.f4411d, 0, i3);
                    System.arraycopy(objArr, 0, this.f4412e, 0, i3);
                }
                int i7 = this.f4413f;
                if (i3 < i7) {
                    int i8 = i3 + 1;
                    System.arraycopy(iArr, i8, this.f4411d, i3, i7 - i3);
                    System.arraycopy(objArr, i8, this.f4412e, i3, this.f4413f - i3);
                }
            }
        }
        return e4;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f4413f != set.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f4413f; i3++) {
                try {
                    if (!set.contains(this.f4412e[i3])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f4411d;
        int i3 = this.f4413f;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += iArr[i5];
        }
        return i4;
    }

    public int indexOf(Object obj) {
        return obj == null ? d() : c(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f4413f <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        if (this.f4414g == null) {
            this.f4414g = new b(this);
        }
        g<E, E> gVar = this.f4414g;
        if (gVar.f4431b == null) {
            gVar.f4431b = new g.c();
        }
        return gVar.f4431b.iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z3 = false;
        for (int i3 = this.f4413f - 1; i3 >= 0; i3--) {
            if (!collection.contains(this.f4412e[i3])) {
                e(i3);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f4413f;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i3 = this.f4413f;
        Object[] objArr = new Object[i3];
        System.arraycopy(this.f4412e, 0, objArr, 0, i3);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4413f * 14);
        sb.append('{');
        for (int i3 = 0; i3 < this.f4413f; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f4412e[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f4413f) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f4413f));
        }
        System.arraycopy(this.f4412e, 0, tArr, 0, this.f4413f);
        int length = tArr.length;
        int i3 = this.f4413f;
        if (length > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }
}
