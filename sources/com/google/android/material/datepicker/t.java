package com.google.android.material.datepicker;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class t extends BaseAdapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f2929i = a0.e().getMaximum(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f2930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d<?> f2931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Collection<Long> f2932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f2933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f2934h;

    public t(s sVar, d<?> dVar, a aVar) {
        this.f2930d = sVar;
        this.f2931e = dVar;
        this.f2934h = aVar;
        this.f2932f = dVar.h();
    }

    public int a(int i3) {
        return b() + (i3 - 1);
    }

    public int b() {
        return this.f2930d.m();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i3) {
        if (i3 < this.f2930d.m() || i3 > d()) {
            return null;
        }
        s sVar = this.f2930d;
        int iM = (i3 - sVar.m()) + 1;
        Calendar calendarB = a0.b(sVar.f2922d);
        calendarB.set(5, iM);
        return Long.valueOf(calendarB.getTimeInMillis());
    }

    public int d() {
        return (this.f2930d.m() + this.f2930d.f2926h) - 1;
    }

    public final void e(TextView textView, long j3) {
        b bVar;
        if (textView == null) {
            return;
        }
        boolean z3 = false;
        if (this.f2934h.f2848f.i(j3)) {
            textView.setEnabled(true);
            Iterator<Long> it = this.f2931e.h().iterator();
            while (it.hasNext()) {
                if (a0.a(j3) == a0.a(it.next().longValue())) {
                    z3 = true;
                    break;
                }
            }
            if (z3) {
                bVar = (b) this.f2933g.f2868b;
            } else {
                bVar = a0.d().getTimeInMillis() == j3 ? (b) this.f2933g.f2869c : (b) this.f2933g.f2867a;
            }
        } else {
            textView.setEnabled(false);
            bVar = (b) this.f2933g.f2873g;
        }
        bVar.b(textView);
    }

    public final void f(MaterialCalendarGridView materialCalendarGridView, long j3) {
        if (s.l(j3).equals(this.f2930d)) {
            Calendar calendarB = a0.b(this.f2930d.f2922d);
            calendarB.setTimeInMillis(j3);
            e((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(calendarB.get(5)) - materialCalendarGridView.getFirstVisiblePosition()), j3);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return b() + this.f2930d.f2926h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3 / this.f2930d.f2925g;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00d2  */
    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f2933g == null) {
            this.f2933g = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i3 - b();
        if (iB >= 0) {
            s sVar = this.f2930d;
            if (iB >= sVar.f2926h) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i4 = iB + 1;
                textView.setTag(sVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i4)));
                Calendar calendarB = a0.b(this.f2930d.f2922d);
                calendarB.set(5, i4);
                long timeInMillis = calendarB.getTimeInMillis();
                int i5 = this.f2930d.f2924f;
                Calendar calendarD = a0.d();
                calendarD.set(5, 1);
                Calendar calendarB2 = a0.b(calendarD);
                calendarB2.get(2);
                int i6 = calendarB2.get(1);
                calendarB2.getMaximum(7);
                calendarB2.getActualMaximum(5);
                calendarB2.getTimeInMillis();
                if (i5 == i6) {
                    Locale locale = Locale.getDefault();
                    AtomicReference<z> atomicReference = a0.f2858a;
                    DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                    instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                    textView.setContentDescription(instanceForSkeleton.format(new Date(timeInMillis)));
                } else {
                    Locale locale2 = Locale.getDefault();
                    AtomicReference<z> atomicReference2 = a0.f2858a;
                    DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                    instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                    textView.setContentDescription(instanceForSkeleton2.format(new Date(timeInMillis)));
                }
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i3);
        if (item != null) {
            e(textView, item.longValue());
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
