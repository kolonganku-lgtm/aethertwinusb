package d3;

import c3.i;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c3.g f3351b = c3.g.f2620z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3352c = ":=";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3350a = ";#";

    public final int a(String str) {
        int i3 = -1;
        for (char c4 : this.f3352c.toCharArray()) {
            int iIndexOf = str.indexOf(c4);
            while (iIndexOf >= 0) {
                if (iIndexOf >= 0 && ((iIndexOf == 0 || str.charAt(iIndexOf - 1) != '\\') && (i3 == -1 || iIndexOf < i3))) {
                    i3 = iIndexOf;
                    break;
                }
                iIndexOf = iIndexOf == str.length() + (-1) ? -1 : str.indexOf(c4, iIndexOf + 1);
            }
        }
        return i3;
    }

    public void b(String str, int i3) throws i {
        throw new i("parse error (at line: " + i3 + "): " + str);
    }
}
