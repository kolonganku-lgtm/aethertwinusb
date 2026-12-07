package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0036a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f2846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f2847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f2848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s f2849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2851i;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    public static class C0036a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a((s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i3) {
            return new a[i3];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f2852e = a0.a(s.k(1900, 0).f2927i);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final long f2853f = a0.a(s.k(2100, 11).f2927i);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f2854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f2855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f2856c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f2857d;

        public b(a aVar) {
            this.f2854a = f2852e;
            this.f2855b = f2853f;
            this.f2857d = new e(Long.MIN_VALUE);
            this.f2854a = aVar.f2846d.f2927i;
            this.f2855b = aVar.f2847e.f2927i;
            this.f2856c = Long.valueOf(aVar.f2849g.f2927i);
            this.f2857d = aVar.f2848f;
        }
    }

    public interface c extends Parcelable {
        boolean i(long j3);
    }

    public a(s sVar, s sVar2, c cVar, s sVar3, C0036a c0036a) {
        this.f2846d = sVar;
        this.f2847e = sVar2;
        this.f2849g = sVar3;
        this.f2848f = cVar;
        if (sVar3 != null && sVar.f2922d.compareTo(sVar3.f2922d) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (sVar3 != null && sVar3.f2922d.compareTo(sVar2.f2922d) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f2851i = sVar.p(sVar2) + 1;
        this.f2850h = (sVar2.f2924f - sVar.f2924f) + 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2846d.equals(aVar.f2846d) && this.f2847e.equals(aVar.f2847e) && Objects.equals(this.f2849g, aVar.f2849g) && this.f2848f.equals(aVar.f2848f);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2846d, this.f2847e, this.f2849g, this.f2848f});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f2846d, 0);
        parcel.writeParcelable(this.f2847e, 0);
        parcel.writeParcelable(this.f2849g, 0);
        parcel.writeParcelable(this.f2848f, 0);
    }
}
