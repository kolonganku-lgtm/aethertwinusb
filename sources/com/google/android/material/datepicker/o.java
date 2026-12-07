package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class o<S> extends androidx.fragment.app.l {
    public static final /* synthetic */ int E0 = 0;
    public TextView A0;
    public CheckableImageButton B0;
    public g2.f C0;
    public Button D0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final LinkedHashSet<q<? super S>> f2903n0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final LinkedHashSet<View.OnClickListener> f2904o0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f2905p0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f2906q0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f2907r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public d<S> f2908s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public x<S> f2909t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public com.google.android.material.datepicker.a f2910u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public g<S> f2911v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f2912w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public CharSequence f2913x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f2914y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f2915z0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<q<? super S>> it = o.this.f2903n0.iterator();
            while (it.hasNext()) {
                it.next().a(o.this.f2908s0.a());
            }
            o.this.r0(false, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<View.OnClickListener> it = o.this.f2904o0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            o.this.r0(false, false);
        }
    }

    public class c extends w<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.w
        public void a(S s3) {
            o oVar = o.this;
            int i3 = o.E0;
            oVar.z0();
            o oVar2 = o.this;
            oVar2.D0.setEnabled(oVar2.f2908s0.b());
        }
    }

    public static int v0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarD = a0.d();
        calendarD.set(5, 1);
        Calendar calendarB = a0.b(calendarD);
        calendarB.get(2);
        calendarB.get(1);
        int maximum = calendarB.getMaximum(7);
        calendarB.getActualMaximum(5);
        calendarB.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean w0(Context context) {
        return x0(context, android.R.attr.windowFullscreen);
    }

    public static boolean x0(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d2.b.c(context, R.attr.materialCalendarStyle, g.class.getCanonicalName()), new int[]{i3});
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z3;
    }

    public final void A0(CheckableImageButton checkableImageButton) {
        this.B0.setContentDescription(this.B0.isChecked() ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.n
    public final void N(Bundle bundle) {
        super.N(bundle);
        if (bundle == null) {
            bundle = this.f1409i;
        }
        this.f2907r0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f2908s0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f2910u0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f2912w0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f2913x0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f2915z0 = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.n
    public final View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f2914y0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f2914y0) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(v0(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(R.id.mtrl_calendar_main_pane);
            View viewFindViewById2 = viewInflate.findViewById(R.id.mtrl_calendar_frame);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(v0(context), -1));
            Resources resources = f0().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
            int i3 = t.f2929i;
            viewFindViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.A0 = textView;
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        textView.setAccessibilityLiveRegion(1);
        this.B0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        CharSequence charSequence = this.f2913x0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f2912w0);
        }
        this.B0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.B0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, f.a.a(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], f.a.a(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.B0.setChecked(this.f2915z0 != 0);
        i0.o.p(this.B0, null);
        A0(this.B0);
        this.B0.setOnClickListener(new p(this));
        this.D0 = (Button) viewInflate.findViewById(R.id.confirm_button);
        if (this.f2908s0.b()) {
            this.D0.setEnabled(true);
        } else {
            this.D0.setEnabled(false);
        }
        this.D0.setTag("CONFIRM_BUTTON_TAG");
        this.D0.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.n
    public final void U(Bundle bundle) {
        super.U(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f2907r0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f2908s0);
        com.google.android.material.datepicker.a.b bVar = new com.google.android.material.datepicker.a.b(this.f2910u0);
        s sVar = this.f2911v0.f2883b0;
        if (sVar != null) {
            bVar.f2856c = Long.valueOf(sVar.f2927i);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f2857d);
        s sVarL = s.l(bVar.f2854a);
        s sVarL2 = s.l(bVar.f2855b);
        com.google.android.material.datepicker.a.c cVar = (com.google.android.material.datepicker.a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l3 = bVar.f2856c;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new com.google.android.material.datepicker.a(sVarL, sVarL2, cVar, l3 == null ? null : s.l(l3.longValue()), null));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f2912w0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f2913x0);
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.n
    public void V() {
        super.V();
        Window window = t0().getWindow();
        if (this.f2914y0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.C0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = z().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.C0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new u1.a(t0(), rect));
        }
        y0();
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.n
    public void W() {
        this.f2909t0.X.clear();
        this.F = true;
        Dialog dialog = this.f1389i0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.l, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f2905p0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.l, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f2906q0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.H;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.l
    public final Dialog s0(Bundle bundle) {
        Context contextF0 = f0();
        Context contextF1 = f0();
        int iF = this.f2907r0;
        if (iF == 0) {
            iF = this.f2908s0.f(contextF1);
        }
        Dialog dialog = new Dialog(contextF0, iF);
        Context context = dialog.getContext();
        this.f2914y0 = w0(context);
        int iC = d2.b.c(context, R.attr.colorSurface, o.class.getCanonicalName());
        g2.f fVar = new g2.f(g2.i.b(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar, new g2.a(0)).a());
        this.C0 = fVar;
        fVar.f3819d.f3843b = new w1.a(context);
        fVar.w();
        this.C0.p(ColorStateList.valueOf(iC));
        g2.f fVar2 = this.C0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        fVar2.o(decorView.getElevation());
        return dialog;
    }

    public final void y0() {
        x<S> rVar;
        Context contextF0 = f0();
        int iF = this.f2907r0;
        if (iF == 0) {
            iF = this.f2908s0.f(contextF0);
        }
        d<S> dVar = this.f2908s0;
        com.google.android.material.datepicker.a aVar = this.f2910u0;
        g<S> gVar = new g<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iF);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.f2849g);
        gVar.k0(bundle);
        this.f2911v0 = gVar;
        if (this.B0.isChecked()) {
            d<S> dVar2 = this.f2908s0;
            com.google.android.material.datepicker.a aVar2 = this.f2910u0;
            rVar = new r<>();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iF);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            rVar.k0(bundle2);
        } else {
            rVar = this.f2911v0;
        }
        this.f2909t0 = rVar;
        z0();
        androidx.fragment.app.a aVar3 = new androidx.fragment.app.a(l());
        aVar3.g(R.id.mtrl_calendar_frame, this.f2909t0);
        aVar3.e();
        this.f2909t0.r0(new c());
    }

    public final void z0() {
        String strD = this.f2908s0.d(m());
        this.A0.setContentDescription(String.format(D(R.string.mtrl_picker_announce_current_selection), strD));
        this.A0.setText(strD);
    }
}
