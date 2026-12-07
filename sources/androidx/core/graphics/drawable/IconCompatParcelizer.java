package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import d1.a;
import java.nio.charset.Charset;
import java.util.Objects;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1140a = aVar.k(iconCompat.f1140a, 1);
        byte[] bArrG = iconCompat.f1142c;
        if (aVar.i(2)) {
            bArrG = aVar.g();
        }
        iconCompat.f1142c = bArrG;
        iconCompat.f1143d = aVar.m(iconCompat.f1143d, 3);
        iconCompat.f1144e = aVar.k(iconCompat.f1144e, 4);
        iconCompat.f1145f = aVar.k(iconCompat.f1145f, 5);
        iconCompat.f1146g = (ColorStateList) aVar.m(iconCompat.f1146g, 6);
        String strN = iconCompat.f1148i;
        if (aVar.i(7)) {
            strN = aVar.n();
        }
        iconCompat.f1148i = strN;
        String strN2 = iconCompat.f1149j;
        if (aVar.i(8)) {
            strN2 = aVar.n();
        }
        iconCompat.f1149j = strN2;
        iconCompat.f1147h = PorterDuff.Mode.valueOf(iconCompat.f1148i);
        switch (iconCompat.f1140a) {
            case -1:
                Parcelable parcelable = iconCompat.f1143d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1141b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                Parcelable parcelable2 = iconCompat.f1143d;
                if (parcelable2 != null) {
                    iconCompat.f1141b = parcelable2;
                } else {
                    byte[] bArr = iconCompat.f1142c;
                    iconCompat.f1141b = bArr;
                    iconCompat.f1140a = 3;
                    iconCompat.f1144e = 0;
                    iconCompat.f1145f = bArr.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1142c, Charset.forName("UTF-16"));
                iconCompat.f1141b = str;
                if (iconCompat.f1140a == 2 && iconCompat.f1149j == null) {
                    iconCompat.f1149j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1141b = iconCompat.f1142c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        Objects.requireNonNull(aVar);
        iconCompat.f1148i = iconCompat.f1147h.name();
        switch (iconCompat.f1140a) {
            case -1:
                iconCompat.f1143d = (Parcelable) iconCompat.f1141b;
                break;
            case 1:
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                iconCompat.f1143d = (Parcelable) iconCompat.f1141b;
                break;
            case 2:
                iconCompat.f1142c = ((String) iconCompat.f1141b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1142c = (byte[]) iconCompat.f1141b;
                break;
            case 4:
            case 6:
                iconCompat.f1142c = iconCompat.f1141b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i3 = iconCompat.f1140a;
        if (-1 != i3) {
            aVar.p(1);
            aVar.t(i3);
        }
        byte[] bArr = iconCompat.f1142c;
        if (bArr != null) {
            aVar.p(2);
            aVar.r(bArr);
        }
        Parcelable parcelable = iconCompat.f1143d;
        if (parcelable != null) {
            aVar.p(3);
            aVar.u(parcelable);
        }
        int i4 = iconCompat.f1144e;
        if (i4 != 0) {
            aVar.p(4);
            aVar.t(i4);
        }
        int i5 = iconCompat.f1145f;
        if (i5 != 0) {
            aVar.p(5);
            aVar.t(i5);
        }
        ColorStateList colorStateList = iconCompat.f1146g;
        if (colorStateList != null) {
            aVar.p(6);
            aVar.u(colorStateList);
        }
        String str = iconCompat.f1148i;
        if (str != null) {
            aVar.p(7);
            aVar.v(str);
        }
        String str2 = iconCompat.f1149j;
        if (str2 != null) {
            aVar.p(8);
            aVar.v(str2);
        }
    }
}
