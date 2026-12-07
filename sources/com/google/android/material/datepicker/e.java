package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.google.android.material.datepicker.a.c {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2877d;

    public static class a implements Parcelable.Creator<e> {
        @Override // android.os.Parcelable.Creator
        public e createFromParcel(Parcel parcel) {
            return new e(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        public e[] newArray(int i3) {
            return new e[i3];
        }
    }

    public e(long j3) {
        this.f2877d = j3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f2877d == ((e) obj).f2877d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f2877d)});
    }

    @Override // com.google.android.material.datepicker.a.c
    public boolean i(long j3) {
        return j3 >= this.f2877d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f2877d);
    }

    public e(long j3, a aVar) {
        this.f2877d = j3;
    }
}
