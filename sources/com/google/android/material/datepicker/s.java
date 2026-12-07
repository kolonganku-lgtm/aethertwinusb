package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparable<s>, Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Calendar f2922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2927i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2928j;

    public static class a implements Parcelable.Creator<s> {
        @Override // android.os.Parcelable.Creator
        public s createFromParcel(Parcel parcel) {
            return s.k(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public s[] newArray(int i3) {
            return new s[i3];
        }
    }

    public s(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = a0.b(calendar);
        this.f2922d = calendarB;
        this.f2923e = calendarB.get(2);
        this.f2924f = calendarB.get(1);
        this.f2925g = calendarB.getMaximum(7);
        this.f2926h = calendarB.getActualMaximum(5);
        this.f2927i = calendarB.getTimeInMillis();
    }

    public static s k(int i3, int i4) {
        Calendar calendarE = a0.e();
        calendarE.set(1, i3);
        calendarE.set(2, i4);
        return new s(calendarE);
    }

    public static s l(long j3) {
        Calendar calendarE = a0.e();
        calendarE.setTimeInMillis(j3);
        return new s(calendarE);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f2923e == sVar.f2923e && this.f2924f == sVar.f2924f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2923e), Integer.valueOf(this.f2924f)});
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(s sVar) {
        return this.f2922d.compareTo(sVar.f2922d);
    }

    public int m() {
        int firstDayOfWeek = this.f2922d.get(7) - this.f2922d.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f2925g : firstDayOfWeek;
    }

    public String n(Context context) {
        if (this.f2928j == null) {
            long timeInMillis = this.f2922d.getTimeInMillis();
            this.f2928j = DateUtils.formatDateTime(context, timeInMillis - ((long) TimeZone.getDefault().getOffset(timeInMillis)), 36);
        }
        return this.f2928j;
    }

    public s o(int i3) {
        Calendar calendarB = a0.b(this.f2922d);
        calendarB.add(2, i3);
        return new s(calendarB);
    }

    public int p(s sVar) {
        if (!(this.f2922d instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (sVar.f2923e - this.f2923e) + ((sVar.f2924f - this.f2924f) * 12);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f2924f);
        parcel.writeInt(this.f2923e);
    }
}
