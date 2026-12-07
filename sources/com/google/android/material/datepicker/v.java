package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class v extends RecyclerView.e<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.datepicker.a f2938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d<?> f2939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g.e f2940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2941g;

    public static class a extends RecyclerView.b0 {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final TextView f2942w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final MaterialCalendarGridView f2943x;

        public a(LinearLayout linearLayout, boolean z3) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.f2942w = textView;
            WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
            new i0.q(R.id.tag_accessibility_heading, Boolean.class, 28).e(textView, Boolean.TRUE);
            this.f2943x = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (z3) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public v(Context context, d<?> dVar, com.google.android.material.datepicker.a aVar, g.e eVar) {
        s sVar = aVar.f2846d;
        s sVar2 = aVar.f2847e;
        s sVar3 = aVar.f2849g;
        if (sVar.compareTo(sVar3) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (sVar3.compareTo(sVar2) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i3 = t.f2929i;
        int i4 = g.f2881i0;
        int dimensionPixelSize = i3 * context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
        int dimensionPixelSize2 = o.w0(context) ? context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0;
        this.f2937c = context;
        this.f2941g = dimensionPixelSize + dimensionPixelSize2;
        this.f2938d = aVar;
        this.f2939e = dVar;
        this.f2940f = eVar;
        m(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public int c() {
        return this.f2938d.f2851i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public long d(int i3) {
        return this.f2938d.f2846d.o(i3).f2922d.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public void g(RecyclerView.b0 b0Var, int i3) {
        a aVar = (a) b0Var;
        s sVarO = this.f2938d.f2846d.o(i3);
        aVar.f2942w.setText(sVarO.n(aVar.f1937d.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.f2943x.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !sVarO.equals(materialCalendarGridView.getAdapter().f2930d)) {
            t tVar = new t(sVarO, this.f2939e, this.f2938d);
            materialCalendarGridView.setNumColumns(sVarO.f2925g);
            materialCalendarGridView.setAdapter((ListAdapter) tVar);
        } else {
            materialCalendarGridView.invalidate();
            t adapter = materialCalendarGridView.getAdapter();
            Iterator<Long> it = adapter.f2932f.iterator();
            while (it.hasNext()) {
                adapter.f(materialCalendarGridView, it.next().longValue());
            }
            d<?> dVar = adapter.f2931e;
            if (dVar != null) {
                Iterator<Long> it2 = dVar.h().iterator();
                while (it2.hasNext()) {
                    adapter.f(materialCalendarGridView, it2.next().longValue());
                }
                adapter.f2932f = adapter.f2931e.h();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new u(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public RecyclerView.b0 h(ViewGroup viewGroup, int i3) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!o.w0(viewGroup.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.n(-1, this.f2941g));
        return new a(linearLayout, true);
    }

    public s n(int i3) {
        return this.f2938d.f2846d.o(i3);
    }

    public int o(s sVar) {
        return this.f2938d.f2846d.p(sVar);
    }
}
