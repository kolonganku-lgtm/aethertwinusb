package a3;

import a3.h;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes.dex */
public class g<T extends h & Comparable<? super T>> {
    public volatile int _size;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f39a;

    public final T a() {
        T[] tArr = this.f39a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d A[LOOP:0: B:9:0x0033->B:20:0x006d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0072 A[EDGE_INSN: B:23:0x0072->B:21:0x0072 BREAK  A[LOOP:0: B:9:0x0033->B:20:0x006d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0072 A[EDGE_INSN: B:24:0x0072->B:21:0x0072 BREAK  A[LOOP:0: B:9:0x0033->B:20:0x006d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:? A[SYNTHETIC] */
    public final T b(int i3) {
        int i4;
        T[] tArr;
        int i5;
        T t3;
        T t4;
        T t5;
        T t6;
        T[] tArr2 = this.f39a;
        g2.e.b(tArr2);
        this._size--;
        if (i3 < this._size) {
            d(i3, this._size);
            int i6 = (i3 - 1) / 2;
            if (i3 > 0) {
                T t7 = tArr2[i3];
                g2.e.b(t7);
                T t8 = tArr2[i6];
                g2.e.b(t8);
                if (((Comparable) t7).compareTo(t8) < 0) {
                    d(i3, i6);
                    c(i6);
                } else {
                    while (true) {
                        i4 = (i3 * 2) + 1;
                        if (i4 >= this._size) {
                            break;
                        }
                        tArr = this.f39a;
                        g2.e.b(tArr);
                        i5 = i4 + 1;
                        if (i5 < this._size) {
                            t5 = tArr[i5];
                            g2.e.b(t5);
                            t6 = tArr[i4];
                            g2.e.b(t6);
                            if (((Comparable) t5).compareTo(t6) < 0) {
                                i4 = i5;
                            }
                        }
                        t3 = tArr[i3];
                        g2.e.b(t3);
                        t4 = tArr[i4];
                        g2.e.b(t4);
                        if (((Comparable) t3).compareTo(t4) <= 0) {
                            break;
                        }
                        d(i3, i4);
                        i3 = i4;
                    }
                }
            } else {
                while (true) {
                    i4 = (i3 * 2) + 1;
                    if (i4 >= this._size) {
                        break;
                        break;
                    }
                    tArr = this.f39a;
                    g2.e.b(tArr);
                    i5 = i4 + 1;
                    if (i5 < this._size) {
                        t5 = tArr[i5];
                        g2.e.b(t5);
                        t6 = tArr[i4];
                        g2.e.b(t6);
                        if (((Comparable) t5).compareTo(t6) < 0) {
                            i4 = i5;
                        }
                    }
                    t3 = tArr[i3];
                    g2.e.b(t3);
                    t4 = tArr[i4];
                    g2.e.b(t4);
                    if (((Comparable) t3).compareTo(t4) <= 0) {
                        break;
                        break;
                    }
                    d(i3, i4);
                    i3 = i4;
                }
            }
        }
        T t9 = tArr2[this._size];
        g2.e.b(t9);
        t9.b(null);
        t9.a(-1);
        tArr2[this._size] = null;
        return t9;
    }

    public final void c(int i3) {
        while (i3 > 0) {
            T[] tArr = this.f39a;
            g2.e.b(tArr);
            int i4 = (i3 - 1) / 2;
            T t3 = tArr[i4];
            g2.e.b(t3);
            T t4 = tArr[i3];
            g2.e.b(t4);
            if (((Comparable) t3).compareTo(t4) <= 0) {
                return;
            }
            d(i3, i4);
            i3 = i4;
        }
    }

    public final void d(int i3, int i4) {
        T[] tArr = this.f39a;
        g2.e.b(tArr);
        T t3 = tArr[i4];
        g2.e.b(t3);
        T t4 = tArr[i3];
        g2.e.b(t4);
        tArr[i3] = t3;
        tArr[i4] = t4;
        t3.a(i3);
        t4.a(i4);
    }
}
