package o;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object[] f4445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f4446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Object[] f4447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f4448j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f4449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f4450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4451f;

    public h() {
        this.f4449d = d.f4415a;
        this.f4450e = d.f4417c;
        this.f4451f = 0;
    }

    private void i(int i3) {
        if (i3 == 8) {
            synchronized (h.class) {
                Object[] objArr = f4447i;
                if (objArr != null) {
                    this.f4450e = objArr;
                    f4447i = (Object[]) objArr[0];
                    this.f4449d = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f4448j--;
                    return;
                }
            }
        } else if (i3 == 4) {
            synchronized (h.class) {
                Object[] objArr2 = f4445g;
                if (objArr2 != null) {
                    this.f4450e = objArr2;
                    f4445g = (Object[]) objArr2[0];
                    this.f4449d = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f4446h--;
                    return;
                }
            }
        }
        this.f4449d = new int[i3];
        this.f4450e = new Object[i3 << 1];
    }

    public static void k(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (h.class) {
                if (f4448j < 10) {
                    objArr[0] = f4447i;
                    objArr[1] = iArr;
                    for (int i4 = (i3 << 1) - 1; i4 >= 2; i4--) {
                        objArr[i4] = null;
                    }
                    f4447i = objArr;
                    f4448j++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (h.class) {
                if (f4446h < 10) {
                    objArr[0] = f4445g;
                    objArr[1] = iArr;
                    for (int i5 = (i3 << 1) - 1; i5 >= 2; i5--) {
                        objArr[i5] = null;
                    }
                    f4445g = objArr;
                    f4446h++;
                }
            }
        }
    }

    public void clear() {
        int i3 = this.f4451f;
        if (i3 > 0) {
            int[] iArr = this.f4449d;
            Object[] objArr = this.f4450e;
            this.f4449d = d.f4415a;
            this.f4450e = d.f4417c;
            this.f4451f = 0;
            k(iArr, objArr, i3);
        }
        if (this.f4451f > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return o(obj) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f4451f != hVar.f4451f) {
                return false;
            }
            for (int i3 = 0; i3 < this.f4451f; i3++) {
                try {
                    K kP = p(i3);
                    V vS = s(i3);
                    Object obj2 = hVar.get(kP);
                    if (vS == null) {
                        if (obj2 != null || !hVar.containsKey(kP)) {
                            return false;
                        }
                    } else if (!vS.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f4451f != map.size()) {
                return false;
            }
            for (int i4 = 0; i4 < this.f4451f; i4++) {
                try {
                    K kP2 = p(i4);
                    V vS2 = s(i4);
                    Object obj3 = map.get(kP2);
                    if (vS2 == null) {
                        if (obj3 != null || !map.containsKey(kP2)) {
                            return false;
                        }
                    } else if (!vS2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v3) {
        int iM = m(obj);
        return iM >= 0 ? (V) this.f4450e[(iM << 1) + 1] : v3;
    }

    public int hashCode() {
        int[] iArr = this.f4449d;
        Object[] objArr = this.f4450e;
        int i3 = this.f4451f;
        int i4 = 1;
        int i5 = 0;
        int iHashCode = 0;
        while (i5 < i3) {
            Object obj = objArr[i4];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i5];
            i5++;
            i4 += 2;
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.f4451f <= 0;
    }

    public void j(int i3) {
        int i4 = this.f4451f;
        int[] iArr = this.f4449d;
        if (iArr.length < i3) {
            Object[] objArr = this.f4450e;
            i(i3);
            if (this.f4451f > 0) {
                System.arraycopy(iArr, 0, this.f4449d, 0, i4);
                System.arraycopy(objArr, 0, this.f4450e, 0, i4 << 1);
            }
            k(iArr, objArr, i4);
        }
        if (this.f4451f != i4) {
            throw new ConcurrentModificationException();
        }
    }

    public int l(Object obj, int i3) {
        int i4 = this.f4451f;
        if (i4 == 0) {
            return -1;
        }
        try {
            int iA = d.a(this.f4449d, i4, i3);
            if (iA < 0 || obj.equals(this.f4450e[iA << 1])) {
                return iA;
            }
            int i5 = iA + 1;
            while (i5 < i4 && this.f4449d[i5] == i3) {
                if (obj.equals(this.f4450e[i5 << 1])) {
                    return i5;
                }
                i5++;
            }
            for (int i6 = iA - 1; i6 >= 0 && this.f4449d[i6] == i3; i6--) {
                if (obj.equals(this.f4450e[i6 << 1])) {
                    return i6;
                }
            }
            return ~i5;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public int m(Object obj) {
        return obj == null ? n() : l(obj, obj.hashCode());
    }

    public int n() {
        int i3 = this.f4451f;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iA = d.a(this.f4449d, i3, 0);
            if (iA < 0 || this.f4450e[iA << 1] == null) {
                return iA;
            }
            int i4 = iA + 1;
            while (i4 < i3 && this.f4449d[i4] == 0) {
                if (this.f4450e[i4 << 1] == null) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iA - 1; i5 >= 0 && this.f4449d[i5] == 0; i5--) {
                if (this.f4450e[i5 << 1] == null) {
                    return i5;
                }
            }
            return ~i4;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    int o(Object obj) {
        int i3 = this.f4451f * 2;
        Object[] objArr = this.f4450e;
        if (obj == null) {
            for (int i4 = 1; i4 < i3; i4 += 2) {
                if (objArr[i4] == null) {
                    return i4 >> 1;
                }
            }
            return -1;
        }
        for (int i5 = 1; i5 < i3; i5 += 2) {
            if (obj.equals(objArr[i5])) {
                return i5 >> 1;
            }
        }
        return -1;
    }

    public K p(int i3) {
        return (K) this.f4450e[i3 << 1];
    }

    public V put(K k3, V v3) {
        int i3;
        int iL;
        int i4 = this.f4451f;
        if (k3 == null) {
            iL = n();
            i3 = 0;
        } else {
            int iHashCode = k3.hashCode();
            i3 = iHashCode;
            iL = l(k3, iHashCode);
        }
        if (iL >= 0) {
            int i5 = (iL << 1) + 1;
            Object[] objArr = this.f4450e;
            V v4 = (V) objArr[i5];
            objArr[i5] = v3;
            return v4;
        }
        int i6 = ~iL;
        int[] iArr = this.f4449d;
        if (i4 >= iArr.length) {
            int i7 = 4;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i7 = 8;
            }
            Object[] objArr2 = this.f4450e;
            i(i7);
            if (i4 != this.f4451f) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f4449d;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f4450e, 0, objArr2.length);
            }
            k(iArr, objArr2, i4);
        }
        if (i6 < i4) {
            int[] iArr3 = this.f4449d;
            int i8 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i8, i4 - i6);
            Object[] objArr3 = this.f4450e;
            System.arraycopy(objArr3, i6 << 1, objArr3, i8 << 1, (this.f4451f - i6) << 1);
        }
        int i9 = this.f4451f;
        if (i4 == i9) {
            int[] iArr4 = this.f4449d;
            if (i6 < iArr4.length) {
                iArr4[i6] = i3;
                Object[] objArr4 = this.f4450e;
                int i10 = i6 << 1;
                objArr4[i10] = k3;
                objArr4[i10 + 1] = v3;
                this.f4451f = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k3, V v3) {
        V orDefault = getOrDefault(k3, null);
        return orDefault == null ? put(k3, v3) : orDefault;
    }

    public V q(int i3) {
        Object[] objArr = this.f4450e;
        int i4 = i3 << 1;
        V v3 = (V) objArr[i4 + 1];
        int i5 = this.f4451f;
        int i6 = 0;
        if (i5 <= 1) {
            k(this.f4449d, objArr, i5);
            this.f4449d = d.f4415a;
            this.f4450e = d.f4417c;
        } else {
            int i7 = i5 - 1;
            int[] iArr = this.f4449d;
            if (iArr.length <= 8 || i5 >= iArr.length / 3) {
                if (i3 < i7) {
                    int i8 = i3 + 1;
                    int i9 = i7 - i3;
                    System.arraycopy(iArr, i8, iArr, i3, i9);
                    Object[] objArr2 = this.f4450e;
                    System.arraycopy(objArr2, i8 << 1, objArr2, i4, i9 << 1);
                }
                Object[] objArr3 = this.f4450e;
                int i10 = i7 << 1;
                objArr3[i10] = null;
                objArr3[i10 + 1] = null;
            } else {
                i(i5 > 8 ? i5 + (i5 >> 1) : 8);
                if (i5 != this.f4451f) {
                    throw new ConcurrentModificationException();
                }
                if (i3 > 0) {
                    System.arraycopy(iArr, 0, this.f4449d, 0, i3);
                    System.arraycopy(objArr, 0, this.f4450e, 0, i4);
                }
                if (i3 < i7) {
                    int i11 = i3 + 1;
                    int i12 = i7 - i3;
                    System.arraycopy(iArr, i11, this.f4449d, i3, i12);
                    System.arraycopy(objArr, i11 << 1, this.f4450e, i4, i12 << 1);
                }
            }
            i6 = i7;
        }
        if (i5 != this.f4451f) {
            throw new ConcurrentModificationException();
        }
        this.f4451f = i6;
        return v3;
    }

    public V r(int i3, V v3) {
        int i4 = (i3 << 1) + 1;
        Object[] objArr = this.f4450e;
        V v4 = (V) objArr[i4];
        objArr[i4] = v3;
        return v4;
    }

    public V remove(Object obj) {
        int iM = m(obj);
        if (iM >= 0) {
            return q(iM);
        }
        return null;
    }

    public V replace(K k3, V v3) {
        int iM = m(k3);
        if (iM >= 0) {
            return r(iM, v3);
        }
        return null;
    }

    public V s(int i3) {
        return (V) this.f4450e[(i3 << 1) + 1];
    }

    public int size() {
        return this.f4451f;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4451f * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f4451f; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            K kP = p(i3);
            if (kP != this) {
                sb.append(kP);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vS = s(i3);
            if (vS != this) {
                sb.append(vS);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public boolean remove(Object obj, Object obj2) {
        int iM = m(obj);
        if (iM < 0) {
            return false;
        }
        V vS = s(iM);
        if (obj2 != vS && (obj2 == null || !obj2.equals(vS))) {
            return false;
        }
        q(iM);
        return true;
    }

    public boolean replace(K k3, V v3, V v4) {
        int iM = m(k3);
        if (iM < 0) {
            return false;
        }
        V vS = s(iM);
        if (vS != v3 && (v3 == null || !v3.equals(vS))) {
            return false;
        }
        r(iM, v4);
        return true;
    }

    public h(int i3) {
        if (i3 == 0) {
            this.f4449d = d.f4415a;
            this.f4450e = d.f4417c;
        } else {
            i(i3);
        }
        this.f4451f = 0;
    }
}
