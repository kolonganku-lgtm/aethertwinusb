package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class d0 implements Parcelable {
    public static final Parcelable.Creator<d0> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<g0> f1299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<String> f1300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b[] f1301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<String> f1304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<Bundle> f1305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<b0.l> f1306k;

    public class a implements Parcelable.Creator<d0> {
        @Override // android.os.Parcelable.Creator
        public d0 createFromParcel(Parcel parcel) {
            return new d0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public d0[] newArray(int i3) {
            return new d0[i3];
        }
    }

    public d0() {
        this.f1303h = null;
        this.f1304i = new ArrayList<>();
        this.f1305j = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeTypedList(this.f1299d);
        parcel.writeStringList(this.f1300e);
        parcel.writeTypedArray(this.f1301f, i3);
        parcel.writeInt(this.f1302g);
        parcel.writeString(this.f1303h);
        parcel.writeStringList(this.f1304i);
        parcel.writeTypedList(this.f1305j);
        parcel.writeTypedList(this.f1306k);
    }

    public d0(Parcel parcel) {
        this.f1303h = null;
        this.f1304i = new ArrayList<>();
        this.f1305j = new ArrayList<>();
        this.f1299d = parcel.createTypedArrayList(g0.CREATOR);
        this.f1300e = parcel.createStringArrayList();
        this.f1301f = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f1302g = parcel.readInt();
        this.f1303h = parcel.readString();
        this.f1304i = parcel.createStringArrayList();
        this.f1305j = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f1306k = parcel.createTypedArrayList(b0.l.CREATOR);
    }
}
