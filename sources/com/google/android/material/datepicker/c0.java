package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends RecyclerView.e<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g<?> f2875c;

    public static class a extends RecyclerView.b0 {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final TextView f2876w;

        public a(TextView textView) {
            super(textView);
            this.f2876w = textView;
        }
    }

    public c0(g<?> gVar) {
        this.f2875c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public int c() {
        return this.f2875c.f2882a0.f2850h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public void g(RecyclerView.b0 b0Var, int i3) {
        a aVar = (a) b0Var;
        int i4 = this.f2875c.f2882a0.f2846d.f2924f + i3;
        String string = aVar.f2876w.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        aVar.f2876w.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i4)));
        aVar.f2876w.setContentDescription(String.format(string, Integer.valueOf(i4)));
        c cVar = this.f2875c.f2885d0;
        Calendar calendarD = a0.d();
        b bVar = (b) (calendarD.get(1) == i4 ? cVar.f2872f : cVar.f2870d);
        Iterator<Long> it = this.f2875c.Z.h().iterator();
        while (it.hasNext()) {
            calendarD.setTimeInMillis(it.next().longValue());
            if (calendarD.get(1) == i4) {
                bVar = (b) cVar.f2871e;
            }
        }
        bVar.b(aVar.f2876w);
        aVar.f2876w.setOnClickListener(new b0(this, i4));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public RecyclerView.b0 h(ViewGroup viewGroup, int i3) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }

    public int n(int i3) {
        return i3 - this.f2875c.f2882a0.f2846d.f2924f;
    }
}
