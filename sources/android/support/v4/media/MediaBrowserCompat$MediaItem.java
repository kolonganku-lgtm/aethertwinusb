package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaDescriptionCompat f41e;

    public static class a implements Parcelable.Creator<MediaBrowserCompat$MediaItem> {
        @Override // android.os.Parcelable.Creator
        public MediaBrowserCompat$MediaItem createFromParcel(Parcel parcel) {
            return new MediaBrowserCompat$MediaItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MediaBrowserCompat$MediaItem[] newArray(int i3) {
            return new MediaBrowserCompat$MediaItem[i3];
        }
    }

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f40d = parcel.readInt();
        this.f41e = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MediaItem{mFlags=" + this.f40d + ", mDescription=" + this.f41e + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f40d);
        this.f41e.writeToParcel(parcel, i3);
    }
}
