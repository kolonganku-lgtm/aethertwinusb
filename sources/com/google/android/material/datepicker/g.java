package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class g<S> extends x<S> {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f2881i0 = 0;
    public int Y;
    public com.google.android.material.datepicker.d<S> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.google.android.material.datepicker.a f2882a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public s f2883b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f2884c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.google.android.material.datepicker.c f2885d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public RecyclerView f2886e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public RecyclerView f2887f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View f2888g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View f2889h0;

    public class a implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f2890d;

        public a(int i3) {
            this.f2890d = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f2887f0.j0(this.f2890d);
        }
    }

    public class b extends i0.a {
        public b(g gVar) {
        }

        @Override // i0.a
        public void d(View view, j0.b bVar) {
            this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
            bVar.m(null);
        }
    }

    public class c extends y {
        public final /* synthetic */ int E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i3, boolean z3, int i4) {
            super(context, i3, z3);
            this.E = i4;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void K0(RecyclerView.y yVar, int[] iArr) {
            if (this.E == 0) {
                iArr[0] = g.this.f2887f0.getWidth();
                iArr[1] = g.this.f2887f0.getWidth();
            } else {
                iArr[0] = g.this.f2887f0.getHeight();
                iArr[1] = g.this.f2887f0.getHeight();
            }
        }
    }

    public class d implements e {
        public d() {
        }
    }

    public interface e {
    }

    @Override // androidx.fragment.app.n
    public void N(Bundle bundle) {
        super.N(bundle);
        if (bundle == null) {
            bundle = this.f1409i;
        }
        this.Y = bundle.getInt("THEME_RES_ID_KEY");
        this.Z = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f2882a0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f2883b0 = (s) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.n
    public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i3;
        int i4;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m(), this.Y);
        this.f2885d0 = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        s sVar = this.f2882a0.f2846d;
        if (o.w0(contextThemeWrapper)) {
            i3 = R.layout.mtrl_calendar_vertical;
            i4 = 1;
        } else {
            i3 = R.layout.mtrl_calendar_horizontal;
            i4 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i3, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(R.id.mtrl_calendar_days_of_week);
        i0.o.p(gridView, new b(this));
        gridView.setAdapter((ListAdapter) new f());
        gridView.setNumColumns(sVar.f2925g);
        gridView.setEnabled(false);
        this.f2887f0 = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_months);
        this.f2887f0.setLayoutManager(new c(m(), i4, false, i4));
        this.f2887f0.setTag("MONTHS_VIEW_GROUP_TAG");
        v vVar = new v(contextThemeWrapper, this.Z, this.f2882a0, new d());
        this.f2887f0.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f2886e0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f2886e0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f2886e0.setAdapter(new c0(this));
            this.f2886e0.g(new h(this));
        }
        if (viewInflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            i0.o.p(materialButton, new i(this));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.f2888g0 = viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.f2889h0 = viewInflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            v0(1);
            materialButton.setText(this.f2883b0.n(viewInflate.getContext()));
            this.f2887f0.h(new j(this, vVar, materialButton));
            materialButton.setOnClickListener(new k(this));
            materialButton3.setOnClickListener(new l(this, vVar));
            materialButton2.setOnClickListener(new m(this, vVar));
        }
        if (!o.w0(contextThemeWrapper)) {
            new androidx.recyclerview.widget.w().a(this.f2887f0);
        }
        this.f2887f0.g0(vVar.o(this.f2883b0));
        return viewInflate;
    }

    @Override // androidx.fragment.app.n
    public void U(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Y);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.Z);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f2882a0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f2883b0);
    }

    @Override // com.google.android.material.datepicker.x
    public boolean r0(w<S> wVar) {
        return this.X.add(wVar);
    }

    public LinearLayoutManager s0() {
        return (LinearLayoutManager) this.f2887f0.getLayoutManager();
    }

    public final void t0(int i3) {
        this.f2887f0.post(new a(i3));
    }

    public void u0(s sVar) {
        v vVar = (v) this.f2887f0.getAdapter();
        int iP = vVar.f2938d.f2846d.p(sVar);
        int iO = iP - vVar.o(this.f2883b0);
        boolean z3 = Math.abs(iO) > 3;
        boolean z4 = iO > 0;
        this.f2883b0 = sVar;
        if (z3 && z4) {
            this.f2887f0.g0(iP - 3);
            t0(iP);
        } else if (!z3) {
            t0(iP);
        } else {
            this.f2887f0.g0(iP + 3);
            t0(iP);
        }
    }

    public void v0(int i3) {
        this.f2884c0 = i3;
        if (i3 == 2) {
            this.f2886e0.getLayoutManager().x0(((c0) this.f2886e0.getAdapter()).n(this.f2883b0.f2924f));
            this.f2888g0.setVisibility(0);
            this.f2889h0.setVisibility(8);
        } else if (i3 == 1) {
            this.f2888g0.setVisibility(8);
            this.f2889h0.setVisibility(0);
            u0(this.f2883b0);
        }
    }
}
