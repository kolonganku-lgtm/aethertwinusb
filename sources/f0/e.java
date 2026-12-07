package f0;

import android.util.Base64;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f3732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3733e;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f3729a = str;
        this.f3730b = str2;
        this.f3731c = str3;
        Objects.requireNonNull(list);
        this.f3732d = list;
        this.f3733e = str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sbA = android.support.v4.media.b.a("FontRequest {mProviderAuthority: ");
        sbA.append(this.f3729a);
        sbA.append(", mProviderPackage: ");
        sbA.append(this.f3730b);
        sbA.append(", mQuery: ");
        sbA.append(this.f3731c);
        sbA.append(", mCertificates:");
        sb.append(sbA.toString());
        for (int i3 = 0; i3 < this.f3732d.size(); i3++) {
            sb.append(" [");
            List<byte[]> list = this.f3732d.get(i3);
            for (int i4 = 0; i4 < list.size(); i4++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i4), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        return androidx.activity.b.a(sb, "}", "mCertificatesArray: 0");
    }
}
