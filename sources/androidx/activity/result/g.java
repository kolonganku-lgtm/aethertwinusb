package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IntentSender f130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Intent f131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f133g;

    public class a implements Parcelable.Creator<g> {
        @Override // android.os.Parcelable.Creator
        public g createFromParcel(Parcel parcel) {
            return new g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public g[] newArray(int i3) {
            return new g[i3];
        }
    }

    public g(IntentSender intentSender, Intent intent, int i3, int i4) {
        this.f130d = intentSender;
        this.f131e = intent;
        this.f132f = i3;
        this.f133g = i4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f130d, i3);
        parcel.writeParcelable(this.f131e, i3);
        parcel.writeInt(this.f132f);
        parcel.writeInt(this.f133g);
    }

    public g(Parcel parcel) {
        this.f130d = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f131e = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f132f = parcel.readInt();
        this.f133g = parcel.readInt();
    }
}
