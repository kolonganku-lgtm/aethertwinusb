package i0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipData f4037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f4040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f4041e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ClipData f4042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Uri f4045d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f4046e;

        public a(ClipData clipData, int i3) {
            this.f4042a = clipData;
            this.f4043b = i3;
        }
    }

    public c(a aVar) {
        ClipData clipData = aVar.f4042a;
        Objects.requireNonNull(clipData);
        this.f4037a = clipData;
        int i3 = aVar.f4043b;
        if (i3 < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 3));
        }
        if (i3 > 3) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 3));
        }
        this.f4038b = i3;
        int i4 = aVar.f4044c;
        if ((i4 & 1) == i4) {
            this.f4039c = i4;
            this.f4040d = aVar.f4045d;
            this.f4041e = aVar.f4046e;
        } else {
            StringBuilder sbA = android.support.v4.media.b.a("Requested flags 0x");
            sbA.append(Integer.toHexString(i4));
            sbA.append(", but only 0x");
            sbA.append(Integer.toHexString(1));
            sbA.append(" are allowed");
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    public String toString() {
        String strValueOf;
        StringBuilder sbA = android.support.v4.media.b.a("ContentInfoCompat{clip=");
        sbA.append(this.f4037a);
        sbA.append(", source=");
        int i3 = this.f4038b;
        if (i3 == 0) {
            strValueOf = "SOURCE_APP";
        } else if (i3 == 1) {
            strValueOf = "SOURCE_CLIPBOARD";
        } else if (i3 != 2) {
            strValueOf = i3 != 3 ? String.valueOf(i3) : "SOURCE_DRAG_AND_DROP";
        } else {
            strValueOf = "SOURCE_INPUT_METHOD";
        }
        sbA.append(strValueOf);
        sbA.append(", flags=");
        int i4 = this.f4039c;
        sbA.append((i4 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i4));
        sbA.append(", linkUri=");
        sbA.append(this.f4040d);
        sbA.append(", extras=");
        sbA.append(this.f4041e);
        sbA.append("}");
        return sbA.toString();
    }
}
