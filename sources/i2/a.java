package i2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.b;
import o.h;

/* JADX INFO: loaded from: classes.dex */
public class a extends n0.a {
    public static final Parcelable.Creator<a> CREATOR = new C0055a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h<String, Bundle> f4127f;

    /* JADX INFO: renamed from: i2.a$a, reason: collision with other inner class name */
    public static class C0055a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.ClassLoaderCreator
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i3) {
            return new a[i3];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new a(parcel, null, null);
        }
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f4127f = new h<>();
    }

    public String toString() {
        StringBuilder sbA = b.a("ExtendableSavedState{");
        sbA.append(Integer.toHexString(System.identityHashCode(this)));
        sbA.append(" states=");
        sbA.append(this.f4127f);
        sbA.append("}");
        return sbA.toString();
    }

    @Override // n0.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f4394d, i3);
        int i4 = this.f4127f.f4451f;
        parcel.writeInt(i4);
        String[] strArr = new String[i4];
        Bundle[] bundleArr = new Bundle[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            strArr[i5] = this.f4127f.p(i5);
            bundleArr[i5] = this.f4127f.s(i5);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public a(Parcel parcel, ClassLoader classLoader, C0055a c0055a) {
        super(parcel, classLoader);
        int i3 = parcel.readInt();
        String[] strArr = new String[i3];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i3];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f4127f = new h<>(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            this.f4127f.put(strArr[i4], bundleArr[i4]);
        }
    }
}
