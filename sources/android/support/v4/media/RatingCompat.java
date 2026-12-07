package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f53e;

    public static class a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public RatingCompat[] newArray(int i3) {
            return new RatingCompat[i3];
        }
    }

    public RatingCompat(int i3, float f4) {
        this.f52d = i3;
        this.f53e = f4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f52d;
    }

    public String toString() {
        StringBuilder sbA = b.a("Rating:style=");
        sbA.append(this.f52d);
        sbA.append(" rating=");
        float f4 = this.f53e;
        sbA.append(f4 < 0.0f ? "unrated" : String.valueOf(f4));
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f52d);
        parcel.writeFloat(this.f53e);
    }
}
