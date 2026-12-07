package d3;

import z1.q;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f3344a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f3345b = (b) q.h(b.class);

    public String a(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length * 2);
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            int iIndexOf = "\\\t\n\f\b\r:=".indexOf(cCharAt);
            if (iIndexOf >= 0) {
                sb.append('\\');
                sb.append("\\tnfbr:=".charAt(iIndexOf));
            } else if (cCharAt < ' ' || cCharAt > '~') {
                sb.append("\\u");
                char[] cArr = f3344a;
                sb.append(cArr[(cCharAt >>> '\f') & 15]);
                sb.append(cArr[(cCharAt >>> '\b') & 15]);
                sb.append(cArr[(cCharAt >>> 4) & 15]);
                sb.append(cArr[cCharAt & 15]);
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public String b(String str) {
        int i3;
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (cCharAt == '\\') {
                i4 = i5 + 1;
                char cCharAt2 = str.charAt(i5);
                if (cCharAt2 == 'u') {
                    i3 = i4 + 4;
                    try {
                        sb.append((char) Integer.parseInt(str.substring(i4, i3), 16));
                    } catch (Exception e4) {
                        throw new IllegalArgumentException("Malformed \\uxxxx encoding.", e4);
                    }
                } else {
                    i3 = i4;
                }
                if (i3 == i4) {
                    int iIndexOf = "\\tnfbr:=".indexOf(cCharAt2);
                    if (iIndexOf >= 0) {
                        cCharAt2 = "\\\t\n\f\b\r:=".charAt(iIndexOf);
                    }
                    sb.append(cCharAt2);
                } else {
                    i4 = i3;
                }
            } else {
                sb.append(cCharAt);
                i4 = i5;
            }
        }
        return sb.toString();
    }
}
