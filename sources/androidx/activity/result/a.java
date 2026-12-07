package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0006a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Intent f115e;

    /* JADX INFO: renamed from: androidx.activity.result.a$a, reason: collision with other inner class name */
    public class C0006a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i3) {
            return new a[i3];
        }
    }

    public a(int i3, Intent intent) {
        this.f114d = i3;
        this.f115e = intent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        String strValueOf;
        StringBuilder sbA = android.support.v4.media.b.a("ActivityResult{resultCode=");
        int i3 = this.f114d;
        if (i3 != -1) {
            strValueOf = i3 != 0 ? String.valueOf(i3) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sbA.append(strValueOf);
        sbA.append(", data=");
        sbA.append(this.f115e);
        sbA.append('}');
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f114d);
        parcel.writeInt(this.f115e == null ? 0 : 1);
        Intent intent = this.f115e;
        if (intent != null) {
            intent.writeToParcel(parcel, i3);
        }
    }

    public a(Parcel parcel) {
        this.f114d = parcel.readInt();
        this.f115e = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
