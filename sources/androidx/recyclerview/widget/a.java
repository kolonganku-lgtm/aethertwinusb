package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a implements r.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0024a f2082d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p.e f2079a = new p.e(30, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f2080b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f2081c = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2084f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f2083e = new r(this);

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0024a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f2087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2088d;

        public b(int i3, int i4, int i5, Object obj) {
            this.f2085a = i3;
            this.f2086b = i4;
            this.f2088d = i5;
            this.f2087c = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i3 = this.f2085a;
            if (i3 != bVar.f2085a) {
                return false;
            }
            if (i3 == 8 && Math.abs(this.f2088d - this.f2086b) == 1 && this.f2088d == bVar.f2086b && this.f2086b == bVar.f2088d) {
                return true;
            }
            if (this.f2088d != bVar.f2088d || this.f2086b != bVar.f2086b) {
                return false;
            }
            Object obj2 = this.f2087c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f2087c)) {
                    return false;
                }
            } else if (bVar.f2087c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f2085a * 31) + this.f2086b) * 31) + this.f2088d;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i3 = this.f2085a;
            if (i3 == 1) {
                str = "add";
            } else if (i3 == 2) {
                str = "rm";
            } else if (i3 != 4) {
                str = i3 != 8 ? "??" : "mv";
            } else {
                str = "up";
            }
            sb.append(str);
            sb.append(",s:");
            sb.append(this.f2086b);
            sb.append("c:");
            sb.append(this.f2088d);
            sb.append(",p:");
            sb.append(this.f2087c);
            sb.append("]");
            return sb.toString();
        }
    }

    public a(InterfaceC0024a interfaceC0024a) {
        this.f2082d = interfaceC0024a;
    }

    public final boolean a(int i3) {
        int size = this.f2081c.size();
        for (int i4 = 0; i4 < size; i4++) {
            b bVar = this.f2081c.get(i4);
            int i5 = bVar.f2085a;
            if (i5 == 8) {
                if (f(bVar.f2088d, i4 + 1) == i3) {
                    return true;
                }
            } else if (i5 == 1) {
                int i6 = bVar.f2086b;
                int i7 = bVar.f2088d + i6;
                while (i6 < i7) {
                    if (f(i6, i4 + 1) == i3) {
                        return true;
                    }
                    i6++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public void b() {
        int size = this.f2081c.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((y) this.f2082d).a(this.f2081c.get(i3));
        }
        l(this.f2081c);
        this.f2084f = 0;
    }

    public void c() {
        b();
        int size = this.f2080b.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = this.f2080b.get(i3);
            int i4 = bVar.f2085a;
            if (i4 == 1) {
                ((y) this.f2082d).a(bVar);
                ((y) this.f2082d).d(bVar.f2086b, bVar.f2088d);
            } else if (i4 == 2) {
                ((y) this.f2082d).a(bVar);
                InterfaceC0024a interfaceC0024a = this.f2082d;
                int i5 = bVar.f2086b;
                int i6 = bVar.f2088d;
                y yVar = (y) interfaceC0024a;
                yVar.f2238a.T(i5, i6, true);
                RecyclerView recyclerView = yVar.f2238a;
                recyclerView.f1900m0 = true;
                recyclerView.f1894j0.f2025c += i6;
            } else if (i4 == 4) {
                ((y) this.f2082d).a(bVar);
                ((y) this.f2082d).c(bVar.f2086b, bVar.f2088d, bVar.f2087c);
            } else if (i4 == 8) {
                ((y) this.f2082d).a(bVar);
                ((y) this.f2082d).e(bVar.f2086b, bVar.f2088d);
            }
        }
        l(this.f2080b);
        this.f2084f = 0;
    }

    public final void d(b bVar) {
        int i3;
        int i4 = bVar.f2085a;
        if (i4 == 1 || i4 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(bVar.f2086b, i4);
        int i5 = bVar.f2086b;
        int i6 = bVar.f2085a;
        if (i6 == 2) {
            i3 = 0;
        } else {
            if (i6 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i3 = 1;
        }
        int i7 = 1;
        for (int i8 = 1; i8 < bVar.f2088d; i8++) {
            int iM2 = m((i3 * i8) + bVar.f2086b, bVar.f2085a);
            int i9 = bVar.f2085a;
            if (i9 == 2 ? iM2 == iM : i9 == 4 && iM2 == iM + 1) {
                i7++;
            } else {
                b bVarH = h(i9, iM, i7, bVar.f2087c);
                e(bVarH, i5);
                bVarH.f2087c = null;
                this.f2079a.c(bVarH);
                if (bVar.f2085a == 4) {
                    i5 += i7;
                }
                i7 = 1;
                iM = iM2;
            }
        }
        Object obj = bVar.f2087c;
        bVar.f2087c = null;
        this.f2079a.c(bVar);
        if (i7 > 0) {
            b bVarH2 = h(bVar.f2085a, iM, i7, obj);
            e(bVarH2, i5);
            bVarH2.f2087c = null;
            this.f2079a.c(bVarH2);
        }
    }

    public void e(b bVar, int i3) {
        ((y) this.f2082d).a(bVar);
        int i4 = bVar.f2085a;
        if (i4 != 2) {
            if (i4 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            ((y) this.f2082d).c(i3, bVar.f2088d, bVar.f2087c);
            return;
        }
        InterfaceC0024a interfaceC0024a = this.f2082d;
        int i5 = bVar.f2088d;
        y yVar = (y) interfaceC0024a;
        yVar.f2238a.T(i3, i5, true);
        RecyclerView recyclerView = yVar.f2238a;
        recyclerView.f1900m0 = true;
        recyclerView.f1894j0.f2025c += i5;
    }

    public int f(int i3, int i4) {
        int size = this.f2081c.size();
        while (i4 < size) {
            b bVar = this.f2081c.get(i4);
            int i5 = bVar.f2085a;
            if (i5 == 8) {
                int i6 = bVar.f2086b;
                if (i6 == i3) {
                    i3 = bVar.f2088d;
                } else {
                    if (i6 < i3) {
                        i3--;
                    }
                    if (bVar.f2088d <= i3) {
                        i3++;
                    }
                }
            } else {
                int i7 = bVar.f2086b;
                if (i7 > i3) {
                    continue;
                } else if (i5 == 2) {
                    int i8 = bVar.f2088d;
                    if (i3 < i7 + i8) {
                        return -1;
                    }
                    i3 -= i8;
                } else if (i5 == 1) {
                    i3 += bVar.f2088d;
                }
            }
            i4++;
        }
        return i3;
    }

    public boolean g() {
        return this.f2080b.size() > 0;
    }

    public b h(int i3, int i4, int i5, Object obj) {
        b bVar = (b) this.f2079a.a();
        if (bVar == null) {
            return new b(i3, i4, i5, obj);
        }
        bVar.f2085a = i3;
        bVar.f2086b = i4;
        bVar.f2088d = i5;
        bVar.f2087c = obj;
        return bVar;
    }

    public final void i(b bVar) {
        this.f2081c.add(bVar);
        int i3 = bVar.f2085a;
        if (i3 == 1) {
            ((y) this.f2082d).d(bVar.f2086b, bVar.f2088d);
            return;
        }
        if (i3 == 2) {
            y yVar = (y) this.f2082d;
            yVar.f2238a.T(bVar.f2086b, bVar.f2088d, false);
            yVar.f2238a.f1900m0 = true;
            return;
        }
        if (i3 == 4) {
            ((y) this.f2082d).c(bVar.f2086b, bVar.f2088d, bVar.f2087c);
        } else if (i3 == 8) {
            ((y) this.f2082d).e(bVar.f2086b, bVar.f2088d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0199  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:182:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:75:0x0141  */
    /* JADX WARN: Code duplicated, block: B:76:0x0143  */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:81:0x0154  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:87:0x016a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0170  */
    /* JADX WARN: Code duplicated, block: B:89:0x0172  */
    /* JADX WARN: Code duplicated, block: B:91:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x0183  */
    /* JADX WARN: Code duplicated, block: B:97:0x018e  */
    public void j() {
        boolean z3;
        byte b4;
        b bVarH;
        int i3;
        int i4;
        int i5;
        b bVarH2;
        boolean z4;
        boolean z5;
        b bVarH3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        r rVar = this.f2083e;
        ArrayList<b> arrayList = this.f2080b;
        Objects.requireNonNull(rVar);
        while (true) {
            int size = arrayList.size() - 1;
            boolean z6 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (arrayList.get(size).f2085a == 8) {
                    if (z6) {
                        break;
                    }
                } else {
                    z6 = true;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i14 = size + 1;
            b bVar = arrayList.get(size);
            b bVar2 = arrayList.get(i14);
            int i15 = bVar2.f2085a;
            if (i15 == 1) {
                int i16 = bVar.f2088d;
                int i17 = bVar2.f2086b;
                int i18 = i16 < i17 ? -1 : 0;
                int i19 = bVar.f2086b;
                if (i19 < i17) {
                    i18++;
                }
                if (i17 <= i19) {
                    bVar.f2086b = i19 + bVar2.f2088d;
                }
                int i20 = bVar2.f2086b;
                if (i20 <= i16) {
                    bVar.f2088d = i16 + bVar2.f2088d;
                }
                bVar2.f2086b = i20 + i18;
                arrayList.set(size, bVar2);
                arrayList.set(i14, bVar);
            } else if (i15 == 2) {
                int i21 = bVar.f2086b;
                int i22 = bVar.f2088d;
                if (i21 < i22) {
                    if (bVar2.f2086b == i21 && bVar2.f2088d == i22 - i21) {
                        z5 = true;
                        z4 = false;
                    } else {
                        z5 = false;
                        z4 = z5;
                    }
                } else if (bVar2.f2086b == i22 + 1 && bVar2.f2088d == i21 - i22) {
                    z5 = true;
                    z4 = z5;
                } else {
                    z4 = true;
                    z5 = false;
                }
                int i23 = bVar2.f2086b;
                if (i22 < i23) {
                    bVar2.f2086b = i23 - 1;
                } else {
                    int i24 = bVar2.f2088d;
                    if (i22 < i23 + i24) {
                        bVar2.f2088d = i24 - 1;
                        bVar.f2085a = 2;
                        bVar.f2088d = 1;
                        if (bVar2.f2088d == 0) {
                            arrayList.remove(i14);
                            a aVar = (a) rVar.f2230a;
                            Objects.requireNonNull(aVar);
                            bVar2.f2087c = null;
                            aVar.f2079a.c(bVar2);
                        }
                    }
                }
                int i25 = bVar.f2086b;
                int i26 = bVar2.f2086b;
                if (i25 <= i26) {
                    bVar2.f2086b = i26 + 1;
                } else {
                    int i27 = i26 + bVar2.f2088d;
                    if (i25 < i27) {
                        bVarH3 = ((a) rVar.f2230a).h(2, i25 + 1, i27 - i25, null);
                        bVar2.f2088d = bVar.f2086b - bVar2.f2086b;
                    }
                    if (z5) {
                        arrayList.set(size, bVar2);
                        arrayList.remove(i14);
                        a aVar2 = (a) rVar.f2230a;
                        Objects.requireNonNull(aVar2);
                        bVar.f2087c = null;
                        aVar2.f2079a.c(bVar);
                    } else {
                        if (z4) {
                            if (bVarH3 != null) {
                                i12 = bVar.f2086b;
                                if (i12 > bVarH3.f2086b) {
                                    bVar.f2086b = i12 - bVarH3.f2088d;
                                }
                                i13 = bVar.f2088d;
                                if (i13 > bVarH3.f2086b) {
                                    bVar.f2088d = i13 - bVarH3.f2088d;
                                }
                            }
                            i10 = bVar.f2086b;
                            if (i10 > bVar2.f2086b) {
                                bVar.f2086b = i10 - bVar2.f2088d;
                            }
                            i11 = bVar.f2088d;
                            if (i11 > bVar2.f2086b) {
                                bVar.f2088d = i11 - bVar2.f2088d;
                            }
                        } else {
                            if (bVarH3 != null) {
                                i8 = bVar.f2086b;
                                if (i8 >= bVarH3.f2086b) {
                                    bVar.f2086b = i8 - bVarH3.f2088d;
                                }
                                i9 = bVar.f2088d;
                                if (i9 >= bVarH3.f2086b) {
                                    bVar.f2088d = i9 - bVarH3.f2088d;
                                }
                            }
                            i6 = bVar.f2086b;
                            if (i6 >= bVar2.f2086b) {
                                bVar.f2086b = i6 - bVar2.f2088d;
                            }
                            i7 = bVar.f2088d;
                            if (i7 >= bVar2.f2086b) {
                                bVar.f2088d = i7 - bVar2.f2088d;
                            }
                        }
                        arrayList.set(size, bVar2);
                        if (bVar.f2086b != bVar.f2088d) {
                            arrayList.set(i14, bVar);
                        } else {
                            arrayList.remove(i14);
                        }
                        if (bVarH3 != null) {
                            arrayList.add(size, bVarH3);
                        }
                    }
                }
                bVarH3 = null;
                if (z5) {
                    arrayList.set(size, bVar2);
                    arrayList.remove(i14);
                    a aVar3 = (a) rVar.f2230a;
                    Objects.requireNonNull(aVar3);
                    bVar.f2087c = null;
                    aVar3.f2079a.c(bVar);
                } else {
                    if (z4) {
                        if (bVarH3 != null) {
                            i12 = bVar.f2086b;
                            if (i12 > bVarH3.f2086b) {
                                bVar.f2086b = i12 - bVarH3.f2088d;
                            }
                            i13 = bVar.f2088d;
                            if (i13 > bVarH3.f2086b) {
                                bVar.f2088d = i13 - bVarH3.f2088d;
                            }
                        }
                        i10 = bVar.f2086b;
                        if (i10 > bVar2.f2086b) {
                            bVar.f2086b = i10 - bVar2.f2088d;
                        }
                        i11 = bVar.f2088d;
                        if (i11 > bVar2.f2086b) {
                            bVar.f2088d = i11 - bVar2.f2088d;
                        }
                    } else {
                        if (bVarH3 != null) {
                            i8 = bVar.f2086b;
                            if (i8 >= bVarH3.f2086b) {
                                bVar.f2086b = i8 - bVarH3.f2088d;
                            }
                            i9 = bVar.f2088d;
                            if (i9 >= bVarH3.f2086b) {
                                bVar.f2088d = i9 - bVarH3.f2088d;
                            }
                        }
                        i6 = bVar.f2086b;
                        if (i6 >= bVar2.f2086b) {
                            bVar.f2086b = i6 - bVar2.f2088d;
                        }
                        i7 = bVar.f2088d;
                        if (i7 >= bVar2.f2086b) {
                            bVar.f2088d = i7 - bVar2.f2088d;
                        }
                    }
                    arrayList.set(size, bVar2);
                    if (bVar.f2086b != bVar.f2088d) {
                        arrayList.set(i14, bVar);
                    } else {
                        arrayList.remove(i14);
                    }
                    if (bVarH3 != null) {
                        arrayList.add(size, bVarH3);
                    }
                }
            } else if (i15 == 4) {
                int i28 = bVar.f2088d;
                int i29 = bVar2.f2086b;
                if (i28 < i29) {
                    bVar2.f2086b = i29 - 1;
                } else {
                    int i30 = bVar2.f2088d;
                    if (i28 < i29 + i30) {
                        bVar2.f2088d = i30 - 1;
                        bVarH = ((a) rVar.f2230a).h(4, bVar.f2086b, 1, bVar2.f2087c);
                    }
                    i3 = bVar.f2086b;
                    i4 = bVar2.f2086b;
                    if (i3 <= i4) {
                        bVar2.f2086b = i4 + 1;
                    } else {
                        i5 = i4 + bVar2.f2088d;
                        if (i3 < i5) {
                            int i31 = i5 - i3;
                            bVarH2 = ((a) rVar.f2230a).h(4, i3 + 1, i31, bVar2.f2087c);
                            bVar2.f2088d -= i31;
                        }
                        arrayList.set(i14, bVar);
                        if (bVar2.f2088d > 0) {
                            arrayList.set(size, bVar2);
                        } else {
                            arrayList.remove(size);
                            a aVar4 = (a) rVar.f2230a;
                            Objects.requireNonNull(aVar4);
                            bVar2.f2087c = null;
                            aVar4.f2079a.c(bVar2);
                        }
                        if (bVarH != null) {
                            arrayList.add(size, bVarH);
                        }
                        if (bVarH2 != null) {
                            arrayList.add(size, bVarH2);
                        }
                    }
                    bVarH2 = null;
                    arrayList.set(i14, bVar);
                    if (bVar2.f2088d > 0) {
                        arrayList.set(size, bVar2);
                    } else {
                        arrayList.remove(size);
                        a aVar5 = (a) rVar.f2230a;
                        Objects.requireNonNull(aVar5);
                        bVar2.f2087c = null;
                        aVar5.f2079a.c(bVar2);
                    }
                    if (bVarH != null) {
                        arrayList.add(size, bVarH);
                    }
                    if (bVarH2 != null) {
                        arrayList.add(size, bVarH2);
                    }
                }
                bVarH = null;
                i3 = bVar.f2086b;
                i4 = bVar2.f2086b;
                if (i3 <= i4) {
                    bVar2.f2086b = i4 + 1;
                } else {
                    i5 = i4 + bVar2.f2088d;
                    if (i3 < i5) {
                        int i32 = i5 - i3;
                        bVarH2 = ((a) rVar.f2230a).h(4, i3 + 1, i32, bVar2.f2087c);
                        bVar2.f2088d -= i32;
                    }
                    arrayList.set(i14, bVar);
                    if (bVar2.f2088d > 0) {
                        arrayList.set(size, bVar2);
                    } else {
                        arrayList.remove(size);
                        a aVar6 = (a) rVar.f2230a;
                        Objects.requireNonNull(aVar6);
                        bVar2.f2087c = null;
                        aVar6.f2079a.c(bVar2);
                    }
                    if (bVarH != null) {
                        arrayList.add(size, bVarH);
                    }
                    if (bVarH2 != null) {
                        arrayList.add(size, bVarH2);
                    }
                }
                bVarH2 = null;
                arrayList.set(i14, bVar);
                if (bVar2.f2088d > 0) {
                    arrayList.set(size, bVar2);
                } else {
                    arrayList.remove(size);
                    a aVar7 = (a) rVar.f2230a;
                    Objects.requireNonNull(aVar7);
                    bVar2.f2087c = null;
                    aVar7.f2079a.c(bVar2);
                }
                if (bVarH != null) {
                    arrayList.add(size, bVarH);
                }
                if (bVarH2 != null) {
                    arrayList.add(size, bVarH2);
                }
            }
        }
        int size2 = this.f2080b.size();
        for (int i33 = 0; i33 < size2; i33++) {
            b bVarH4 = this.f2080b.get(i33);
            int i34 = bVarH4.f2085a;
            if (i34 == 1) {
                i(bVarH4);
            } else if (i34 == 2) {
                int i35 = bVarH4.f2086b;
                int i36 = bVarH4.f2088d + i35;
                int i37 = i35;
                byte b5 = -1;
                int i38 = 0;
                while (i37 < i36) {
                    if (((y) this.f2082d).b(i37) != null || a(i37)) {
                        if (b5 == 0) {
                            d(h(2, i35, i38, null));
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        b4 = 1;
                    } else {
                        if (b5 == 1) {
                            i(h(2, i35, i38, null));
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        b4 = 0;
                    }
                    if (z3) {
                        i37 -= i38;
                        i36 -= i38;
                        i38 = 1;
                    } else {
                        i38++;
                    }
                    i37++;
                    b5 = b4;
                }
                if (i38 != bVarH4.f2088d) {
                    bVarH4.f2087c = null;
                    this.f2079a.c(bVarH4);
                    bVarH4 = h(2, i35, i38, null);
                }
                if (b5 == 0) {
                    d(bVarH4);
                } else {
                    i(bVarH4);
                }
            } else if (i34 == 4) {
                int i39 = bVarH4.f2086b;
                int i40 = bVarH4.f2088d + i39;
                byte b6 = -1;
                int i41 = i39;
                int i42 = 0;
                while (i39 < i40) {
                    if (((y) this.f2082d).b(i39) != null || a(i39)) {
                        if (b6 == 0) {
                            d(h(4, i41, i42, bVarH4.f2087c));
                            i41 = i39;
                            i42 = 0;
                        }
                        b6 = 1;
                    } else {
                        if (b6 == 1) {
                            i(h(4, i41, i42, bVarH4.f2087c));
                            i41 = i39;
                            i42 = 0;
                        }
                        b6 = 0;
                    }
                    i42++;
                    i39++;
                }
                if (i42 != bVarH4.f2088d) {
                    Object obj = bVarH4.f2087c;
                    bVarH4.f2087c = null;
                    this.f2079a.c(bVarH4);
                    bVarH4 = h(4, i41, i42, obj);
                }
                if (b6 == 0) {
                    d(bVarH4);
                } else {
                    i(bVarH4);
                }
            } else if (i34 == 8) {
                i(bVarH4);
            }
        }
        this.f2080b.clear();
    }

    public void k(b bVar) {
        bVar.f2087c = null;
        this.f2079a.c(bVar);
    }

    public void l(List<b> list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            k(list.get(i3));
        }
        list.clear();
    }

    public final int m(int i3, int i4) {
        int i5;
        int i6;
        for (int size = this.f2081c.size() - 1; size >= 0; size--) {
            b bVar = this.f2081c.get(size);
            int i7 = bVar.f2085a;
            if (i7 == 8) {
                int i8 = bVar.f2086b;
                int i9 = bVar.f2088d;
                if (i8 < i9) {
                    i6 = i8;
                    i5 = i9;
                } else {
                    i5 = i8;
                    i6 = i9;
                }
                if (i3 < i6 || i3 > i5) {
                    if (i3 < i8) {
                        if (i4 == 1) {
                            bVar.f2086b = i8 + 1;
                            bVar.f2088d = i9 + 1;
                        } else if (i4 == 2) {
                            bVar.f2086b = i8 - 1;
                            bVar.f2088d = i9 - 1;
                        }
                    }
                } else if (i6 == i8) {
                    if (i4 == 1) {
                        bVar.f2088d = i9 + 1;
                    } else if (i4 == 2) {
                        bVar.f2088d = i9 - 1;
                    }
                    i3++;
                } else {
                    if (i4 == 1) {
                        bVar.f2086b = i8 + 1;
                    } else if (i4 == 2) {
                        bVar.f2086b = i8 - 1;
                    }
                    i3--;
                }
            } else {
                int i10 = bVar.f2086b;
                if (i10 <= i3) {
                    if (i7 == 1) {
                        i3 -= bVar.f2088d;
                    } else if (i7 == 2) {
                        i3 += bVar.f2088d;
                    }
                } else if (i4 == 1) {
                    bVar.f2086b = i10 + 1;
                } else if (i4 == 2) {
                    bVar.f2086b = i10 - 1;
                }
            }
        }
        for (int size2 = this.f2081c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f2081c.get(size2);
            if (bVar2.f2085a == 8) {
                int i11 = bVar2.f2088d;
                if (i11 == bVar2.f2086b || i11 < 0) {
                    this.f2081c.remove(size2);
                    bVar2.f2087c = null;
                    this.f2079a.c(bVar2);
                }
            } else if (bVar2.f2088d <= 0) {
                this.f2081c.remove(size2);
                bVar2.f2087c = null;
                this.f2079a.c(bVar2);
            }
        }
        return i3;
    }
}
