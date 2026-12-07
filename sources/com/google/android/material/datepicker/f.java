package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Calendar f2878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2880f;

    public f() {
        Calendar calendarE = a0.e();
        this.f2878d = calendarE;
        this.f2879e = calendarE.getMaximum(7);
        this.f2880f = calendarE.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2879e;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i3) {
        int i4 = this.f2879e;
        if (i3 >= i4) {
            return null;
        }
        int i5 = i3 + this.f2880f;
        if (i5 > i4) {
            i5 -= i4;
        }
        return Integer.valueOf(i5);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i3, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        Calendar calendar = this.f2878d;
        int i4 = i3 + this.f2880f;
        int i5 = this.f2879e;
        if (i4 > i5) {
            i4 -= i5;
        }
        calendar.set(7, i4);
        textView.setText(this.f2878d.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), this.f2878d.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
