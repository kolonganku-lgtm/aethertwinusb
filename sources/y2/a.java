package y2;

/* JADX INFO: loaded from: classes.dex */
public final class a extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f5263f = new a();

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:61:0x0076 A[SYNTHETIC] */
    static {
        String property;
        int i3;
        int i4;
        int iDigit;
        int i5;
        Integer numValueOf = null;
        try {
            property = System.getProperty("kotlinx.coroutines.default.parallelism");
        } catch (Throwable unused) {
            property = null;
        }
        int iIntValue = -1;
        if (property != null) {
            g2.e.d(property, "$this$toIntOrNull");
            g2.e.d(property, "$this$toIntOrNull");
            z1.q.b(10);
            int length = property.length();
            if (length != 0) {
                int i6 = 0;
                char cCharAt = property.charAt(0);
                if (cCharAt >= '0') {
                    iIntValue = cCharAt == '0' ? 0 : 1;
                }
                int i7 = -2147483647;
                if (iIntValue >= 0) {
                    i3 = 0;
                } else if (length != 1) {
                    if (cCharAt != '-') {
                        if (cCharAt == '+') {
                            i3 = 1;
                            i4 = 0;
                            int i8 = -59652323;
                            while (true) {
                                if (i3 < length) {
                                    if (i4 == 0) {
                                        i6 = -i6;
                                    }
                                    numValueOf = Integer.valueOf(i6);
                                    break;
                                }
                                iDigit = Character.digit((int) property.charAt(i3), 10);
                                if (iDigit >= 0 || ((i6 < i8 && (i8 != -59652323 || i6 < (i8 = i7 / 10))) || (i5 = i6 * 10) < i7 + iDigit)) {
                                    break;
                                }
                                i6 = i5 - iDigit;
                                i3++;
                            }
                        }
                    } else {
                        i7 = Integer.MIN_VALUE;
                        i3 = 1;
                    }
                }
                i4 = i3;
                int i9 = -59652323;
                while (true) {
                    if (i3 < length) {
                        if (i4 == 0) {
                            i6 = -i6;
                        }
                        numValueOf = Integer.valueOf(i6);
                        break;
                    } else {
                        iDigit = Character.digit((int) property.charAt(i3), 10);
                        if (iDigit >= 0) {
                            break;
                        }
                        i6 = i5 - iDigit;
                        i3++;
                    }
                }
            }
            if (numValueOf == null || numValueOf.intValue() < 1) {
                throw new IllegalStateException(i.f.a("Expected positive number in kotlinx.coroutines.default.parallelism, but has ", property).toString());
            }
            iIntValue = numValueOf.intValue();
        }
        f5262e = iIntValue;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on CommonPool".toString());
    }

    @Override // y2.d
    public String toString() {
        return "CommonPool";
    }
}
