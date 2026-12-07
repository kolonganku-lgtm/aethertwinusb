package o2;

import java.util.NoSuchElementException;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public class a extends q {
    public static final char v(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }
}
