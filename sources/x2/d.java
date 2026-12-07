package x2;

import g2.e;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public class d extends c {
    public static final int v(CharSequence charSequence) {
        e.d(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    public static int w(CharSequence charSequence, char c4, int i3, boolean z3, int i4) {
        boolean z4;
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z3 = false;
        }
        if (!z3) {
            return ((String) charSequence).indexOf(c4, i3);
        }
        char[] cArr = {c4};
        if (!z3) {
            return ((String) charSequence).indexOf(o2.a.v(cArr), i3);
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iV = v(charSequence);
        if (i3 <= iV) {
            while (true) {
                char cCharAt = charSequence.charAt(i3);
                int i5 = 0;
                while (true) {
                    if (i5 >= 1) {
                        z4 = false;
                        break;
                    }
                    if (q.g(cArr[i5], cCharAt, z3)) {
                        z4 = true;
                        break;
                    }
                    i5++;
                }
                if (z4) {
                    return i3;
                }
                if (i3 != iV) {
                    i3++;
                }
            }
        }
        return -1;
    }
}
