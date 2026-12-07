package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class g0 implements Parcelable {
    public static final Parcelable.Creator<g0> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f1330l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Bundle f1331m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f1332n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1333o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Bundle f1334p;

    public class a implements Parcelable.Creator<g0> {
        @Override // android.os.Parcelable.Creator
        public g0 createFromParcel(Parcel parcel) {
            return new g0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public g0[] newArray(int i3) {
            return new g0[i3];
        }
    }

    public g0(n nVar) {
        this.f1322d = nVar.getClass().getName();
        this.f1323e = nVar.f1408h;
        this.f1324f = nVar.f1416p;
        this.f1325g = nVar.f1425y;
        this.f1326h = nVar.f1426z;
        this.f1327i = nVar.A;
        this.f1328j = nVar.D;
        this.f1329k = nVar.f1415o;
        this.f1330l = nVar.C;
        this.f1331m = nVar.f1409i;
        this.f1332n = nVar.B;
        this.f1333o = nVar.P.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1322d);
        sb.append(" (");
        sb.append(this.f1323e);
        sb.append(")}:");
        if (this.f1324f) {
            sb.append(" fromLayout");
        }
        if (this.f1326h != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f1326h));
        }
        String str = this.f1327i;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f1327i);
        }
        if (this.f1328j) {
            sb.append(" retainInstance");
        }
        if (this.f1329k) {
            sb.append(" removing");
        }
        if (this.f1330l) {
            sb.append(" detached");
        }
        if (this.f1332n) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f1322d);
        parcel.writeString(this.f1323e);
        parcel.writeInt(this.f1324f ? 1 : 0);
        parcel.writeInt(this.f1325g);
        parcel.writeInt(this.f1326h);
        parcel.writeString(this.f1327i);
        parcel.writeInt(this.f1328j ? 1 : 0);
        parcel.writeInt(this.f1329k ? 1 : 0);
        parcel.writeInt(this.f1330l ? 1 : 0);
        parcel.writeBundle(this.f1331m);
        parcel.writeInt(this.f1332n ? 1 : 0);
        parcel.writeBundle(this.f1334p);
        parcel.writeInt(this.f1333o);
    }

    public g0(Parcel parcel) {
        this.f1322d = parcel.readString();
        this.f1323e = parcel.readString();
        this.f1324f = parcel.readInt() != 0;
        this.f1325g = parcel.readInt();
        this.f1326h = parcel.readInt();
        this.f1327i = parcel.readString();
        this.f1328j = parcel.readInt() != 0;
        this.f1329k = parcel.readInt() != 0;
        this.f1330l = parcel.readInt() != 0;
        this.f1331m = parcel.readBundle();
        this.f1332n = parcel.readInt() != 0;
        this.f1334p = parcel.readBundle();
        this.f1333o = parcel.readInt();
    }
}
