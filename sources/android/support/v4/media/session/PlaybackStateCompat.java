package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.b;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f64d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f65e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f66f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f67g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f68h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f69i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f70j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f71k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<CustomAction> f72l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f73m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bundle f74n;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f75d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final CharSequence f76e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f77f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Bundle f78g;

        public static class a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public CustomAction[] newArray(int i3) {
                return new CustomAction[i3];
            }
        }

        public CustomAction(Parcel parcel) {
            this.f75d = parcel.readString();
            this.f76e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f77f = parcel.readInt();
            this.f78g = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sbA = b.a("Action:mName='");
            sbA.append((Object) this.f76e);
            sbA.append(", mIcon=");
            sbA.append(this.f77f);
            sbA.append(", mExtras=");
            sbA.append(this.f78g);
            return sbA.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeString(this.f75d);
            TextUtils.writeToParcel(this.f76e, parcel, i3);
            parcel.writeInt(this.f77f);
            parcel.writeBundle(this.f78g);
        }
    }

    public static class a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PlaybackStateCompat[] newArray(int i3) {
            return new PlaybackStateCompat[i3];
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f64d = parcel.readInt();
        this.f65e = parcel.readLong();
        this.f67g = parcel.readFloat();
        this.f71k = parcel.readLong();
        this.f66f = parcel.readLong();
        this.f68h = parcel.readLong();
        this.f70j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f72l = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f73m = parcel.readLong();
        this.f74n = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f69i = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f64d + ", position=" + this.f65e + ", buffered position=" + this.f66f + ", speed=" + this.f67g + ", updated=" + this.f71k + ", actions=" + this.f68h + ", error code=" + this.f69i + ", error message=" + this.f70j + ", custom actions=" + this.f72l + ", active item id=" + this.f73m + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f64d);
        parcel.writeLong(this.f65e);
        parcel.writeFloat(this.f67g);
        parcel.writeLong(this.f71k);
        parcel.writeLong(this.f66f);
        parcel.writeLong(this.f68h);
        TextUtils.writeToParcel(this.f70j, parcel, i3);
        parcel.writeTypedList(this.f72l);
        parcel.writeLong(this.f73m);
        parcel.writeBundle(this.f74n);
        parcel.writeInt(this.f69i);
    }
}
