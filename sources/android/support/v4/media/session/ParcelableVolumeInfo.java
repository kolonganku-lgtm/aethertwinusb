package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f62g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f63h;

    public static class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ParcelableVolumeInfo[] newArray(int i3) {
            return new ParcelableVolumeInfo[i3];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f59d = parcel.readInt();
        this.f61f = parcel.readInt();
        this.f62g = parcel.readInt();
        this.f63h = parcel.readInt();
        this.f60e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f59d);
        parcel.writeInt(this.f61f);
        parcel.writeInt(this.f62g);
        parcel.writeInt(this.f63h);
        parcel.writeInt(this.f60e);
    }
}
