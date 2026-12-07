package androidx.navigation;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UUID f1667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f1669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f1670g;

    public class a implements Parcelable.Creator<f> {
        @Override // android.os.Parcelable.Creator
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public f[] newArray(int i3) {
            return new f[i3];
        }
    }

    public f(e eVar) {
        this.f1667d = eVar.f1662h;
        this.f1668e = eVar.f1658d.f1705f;
        this.f1669f = eVar.f1659e;
        Bundle bundle = new Bundle();
        this.f1670g = bundle;
        eVar.f1661g.b(bundle);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f1667d.toString());
        parcel.writeInt(this.f1668e);
        parcel.writeBundle(this.f1669f);
        parcel.writeBundle(this.f1670g);
    }

    public f(Parcel parcel) {
        this.f1667d = UUID.fromString(parcel.readString());
        this.f1668e = parcel.readInt();
        this.f1669f = parcel.readBundle(f.class.getClassLoader());
        this.f1670g = parcel.readBundle(f.class.getClassLoader());
    }
}
