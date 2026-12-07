package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.AlertController;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class w extends Spinner {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f827l = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.appcompat.widget.e f828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i0 f830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SpinnerAdapter f831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f835k;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!w.this.getInternalPopup().a()) {
                w.this.b();
            }
            ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    public class b implements f, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.appcompat.app.d f837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ListAdapter f838e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f839f;

        public b() {
        }

        @Override // androidx.appcompat.widget.w.f
        public boolean a() {
            androidx.appcompat.app.d dVar = this.f837d;
            if (dVar != null) {
                return dVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.w.f
        public CharSequence b() {
            return this.f839f;
        }

        @Override // androidx.appcompat.widget.w.f
        public void c(int i3) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.f
        public int d() {
            return 0;
        }

        @Override // androidx.appcompat.widget.w.f
        public void dismiss() {
            androidx.appcompat.app.d dVar = this.f837d;
            if (dVar != null) {
                dVar.dismiss();
                this.f837d = null;
            }
        }

        @Override // androidx.appcompat.widget.w.f
        public void f(int i3, int i4) {
            if (this.f838e == null) {
                return;
            }
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(w.this.getPopupContext());
            CharSequence charSequence = this.f839f;
            if (charSequence != null) {
                aVar.f196a.f166d = charSequence;
            }
            ListAdapter listAdapter = this.f838e;
            int selectedItemPosition = w.this.getSelectedItemPosition();
            AlertController.b bVar = aVar.f196a;
            bVar.f179q = listAdapter;
            bVar.f180r = this;
            bVar.f185w = selectedItemPosition;
            bVar.f184v = true;
            androidx.appcompat.app.d dVarA = aVar.a();
            this.f837d = dVarA;
            ListView listView = dVarA.f195f.f140g;
            listView.setTextDirection(i3);
            listView.setTextAlignment(i4);
            this.f837d.show();
        }

        @Override // androidx.appcompat.widget.w.f
        public void h(CharSequence charSequence) {
            this.f839f = charSequence;
        }

        @Override // androidx.appcompat.widget.w.f
        public int j() {
            return 0;
        }

        @Override // androidx.appcompat.widget.w.f
        public void l(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.f
        public void m(int i3) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.w.f
        public Drawable n() {
            return null;
        }

        @Override // androidx.appcompat.widget.w.f
        public void o(ListAdapter listAdapter) {
            this.f838e = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i3) {
            w.this.setSelection(i3);
            if (w.this.getOnItemClickListener() != null) {
                w.this.performItemClick(null, i3, this.f838e.getItemId(i3));
            }
            androidx.appcompat.app.d dVar = this.f837d;
            if (dVar != null) {
                dVar.dismiss();
                this.f837d = null;
            }
        }

        @Override // androidx.appcompat.widget.w.f
        public void p(int i3) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }
    }

    public static class c implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public SpinnerAdapter f841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ListAdapter f842e;

        public c(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f841d = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f842e = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                        themedSpinnerAdapter.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof x0) {
                    x0 x0Var = (x0) spinnerAdapter;
                    if (x0Var.getDropDownViewTheme() == null) {
                        x0Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f842e;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f841d;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f841d;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i3, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i3) {
            SpinnerAdapter spinnerAdapter = this.f841d;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i3);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            SpinnerAdapter spinnerAdapter = this.f841d;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i3);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i3) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f841d;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i3, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f841d;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i3) {
            ListAdapter listAdapter = this.f842e;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i3);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f841d;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f841d;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    public class d extends l0 implements f {
        public CharSequence E;
        public ListAdapter F;
        public final Rect G;
        public int H;

        public class a implements AdapterView.OnItemClickListener {
            public a(w wVar) {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
                w.this.setSelection(i3);
                if (w.this.getOnItemClickListener() != null) {
                    d dVar = d.this;
                    w.this.performItemClick(view, i3, dVar.F.getItemId(i3));
                }
                d.this.dismiss();
            }
        }

        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                d dVar = d.this;
                w wVar = w.this;
                Objects.requireNonNull(dVar);
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                if (!(wVar.isAttachedToWindow() && wVar.getGlobalVisibleRect(dVar.G))) {
                    d.this.dismiss();
                } else {
                    d.this.t();
                    d.this.i();
                }
            }
        }

        public class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f845d;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f845d = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = w.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f845d);
                }
            }
        }

        public d(Context context, AttributeSet attributeSet, int i3) {
            super(context, attributeSet, i3, 0);
            this.G = new Rect();
            this.f741r = w.this;
            s(true);
            this.f742s = new a(w.this);
        }

        @Override // androidx.appcompat.widget.w.f
        public CharSequence b() {
            return this.E;
        }

        @Override // androidx.appcompat.widget.w.f
        public void f(int i3, int i4) {
            ViewTreeObserver viewTreeObserver;
            boolean zA = a();
            t();
            this.B.setInputMethodMode(2);
            i();
            g0 g0Var = this.f729f;
            g0Var.setChoiceMode(1);
            g0Var.setTextDirection(i3);
            g0Var.setTextAlignment(i4);
            int selectedItemPosition = w.this.getSelectedItemPosition();
            g0 g0Var2 = this.f729f;
            if (a() && g0Var2 != null) {
                g0Var2.setListSelectionHidden(false);
                g0Var2.setSelection(selectedItemPosition);
                if (g0Var2.getChoiceMode() != 0) {
                    g0Var2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (zA || (viewTreeObserver = w.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            this.B.setOnDismissListener(new c(bVar));
        }

        @Override // androidx.appcompat.widget.w.f
        public void h(CharSequence charSequence) {
            this.E = charSequence;
        }

        @Override // androidx.appcompat.widget.l0, androidx.appcompat.widget.w.f
        public void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.F = listAdapter;
        }

        @Override // androidx.appcompat.widget.w.f
        public void p(int i3) {
            this.H = i3;
        }

        public void t() {
            Drawable drawableN = n();
            int i3 = 0;
            if (drawableN != null) {
                drawableN.getPadding(w.this.f835k);
                i3 = f1.b(w.this) ? w.this.f835k.right : -w.this.f835k.left;
            } else {
                Rect rect = w.this.f835k;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = w.this.getPaddingLeft();
            int paddingRight = w.this.getPaddingRight();
            int width = w.this.getWidth();
            w wVar = w.this;
            int i4 = wVar.f834j;
            if (i4 == -2) {
                int iA = wVar.a((SpinnerAdapter) this.F, n());
                int i5 = w.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = w.this.f835k;
                int i6 = (i5 - rect2.left) - rect2.right;
                if (iA > i6) {
                    iA = i6;
                }
                r(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i4 == -1) {
                r((width - paddingLeft) - paddingRight);
            } else {
                r(i4);
            }
            this.f732i = f1.b(w.this) ? (((width - paddingRight) - this.f731h) - this.H) + i3 : paddingLeft + this.H + i3;
        }
    }

    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f847d;

        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i3) {
                return new e[i3];
            }
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeByte(this.f847d ? (byte) 1 : (byte) 0);
        }

        public e(Parcel parcel) {
            super(parcel);
            this.f847d = parcel.readByte() != 0;
        }
    }

    public interface f {
        boolean a();

        CharSequence b();

        void c(int i3);

        int d();

        void dismiss();

        void f(int i3, int i4);

        void h(CharSequence charSequence);

        int j();

        void l(Drawable drawable);

        void m(int i3);

        Drawable n();

        void o(ListAdapter listAdapter);

        void p(int i3);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0097  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    public w(Context context, AttributeSet attributeSet, int i3) throws Throwable {
        Exception e4;
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i3);
        this.f835k = new Rect();
        w0.a(this, getContext());
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, d.b.f3302u, i3, 0);
        this.f828d = new androidx.appcompat.widget.e(this);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f829e = new i.c(context, resourceId);
        } else {
            this.f829e = context;
        }
        TypedArray typedArray = null;
        int i4 = -1;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f827l, i3, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i4 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e5) {
                    e4 = e5;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e4);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i4 != 0) {
                        b bVar = new b();
                        this.f833i = bVar;
                        bVar.h(typedArrayObtainStyledAttributes2.getString(2));
                    } else if (i4 == 1) {
                        d dVar = new d(this.f829e, attributeSet, i3);
                        b1 b1VarQ = b1.q(this.f829e, attributeSet, d.b.f3302u, i3, 0);
                        this.f834j = b1VarQ.k(3, -2);
                        dVar.B.setBackgroundDrawable(b1VarQ.g(1));
                        dVar.E = typedArrayObtainStyledAttributes2.getString(2);
                        b1VarQ.f594b.recycle();
                        this.f833i = dVar;
                        this.f830f = new v(this, this, dVar);
                    }
                    textArray = typedArrayObtainStyledAttributes2.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(xyz.aethersx2.custom.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    this.f832h = true;
                    spinnerAdapter = this.f831g;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f831g = null;
                    }
                    this.f828d.d(attributeSet, i3);
                }
            } catch (Throwable th) {
                th = th;
                typedArray = typedArrayObtainStyledAttributes;
                if (typedArray != null) {
                    typedArray.recycle();
                }
                throw th;
            }
        } catch (Exception e6) {
            e4 = e6;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray != null) {
                typedArray.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i4 != 0) {
            b bVar2 = new b();
            this.f833i = bVar2;
            bVar2.h(typedArrayObtainStyledAttributes2.getString(2));
        } else if (i4 == 1) {
            d dVar2 = new d(this.f829e, attributeSet, i3);
            b1 b1VarQ2 = b1.q(this.f829e, attributeSet, d.b.f3302u, i3, 0);
            this.f834j = b1VarQ2.k(3, -2);
            dVar2.B.setBackgroundDrawable(b1VarQ2.g(1));
            dVar2.E = typedArrayObtainStyledAttributes2.getString(2);
            b1VarQ2.f594b.recycle();
            this.f833i = dVar2;
            this.f830f = new v(this, this, dVar2);
        }
        textArray = typedArrayObtainStyledAttributes2.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(xyz.aethersx2.custom.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.f832h = true;
        spinnerAdapter = this.f831g;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f831g = null;
        }
        this.f828d.d(attributeSet, i3);
    }

    public int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i3 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f835k);
        Rect rect = this.f835k;
        return iMax2 + rect.left + rect.right;
    }

    public void b() {
        this.f833i.f(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.e eVar = this.f828d;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        f fVar = this.f833i;
        return fVar != null ? fVar.d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        f fVar = this.f833i;
        return fVar != null ? fVar.j() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f833i != null ? this.f834j : super.getDropDownWidth();
    }

    public final f getInternalPopup() {
        return this.f833i;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        f fVar = this.f833i;
        return fVar != null ? fVar.n() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f829e;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        f fVar = this.f833i;
        return fVar != null ? fVar.b() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.e eVar = this.f828d;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.e eVar = this.f828d;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f fVar = this.f833i;
        if (fVar == null || !fVar.a()) {
            return;
        }
        this.f833i.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f833i == null || View.MeasureSpec.getMode(i3) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i3)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        if (!eVar.f847d || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new a());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        f fVar = this.f833i;
        eVar.f847d = fVar != null && fVar.a();
        return eVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        i0 i0Var = this.f830f;
        if (i0Var == null || !i0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        f fVar = this.f833i;
        if (fVar == null) {
            return super.performClick();
        }
        if (fVar.a()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.e eVar = this.f828d;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        androidx.appcompat.widget.e eVar = this.f828d;
        if (eVar != null) {
            eVar.f(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i3) {
        f fVar = this.f833i;
        if (fVar == null) {
            super.setDropDownHorizontalOffset(i3);
        } else {
            fVar.p(i3);
            this.f833i.c(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i3) {
        f fVar = this.f833i;
        if (fVar != null) {
            fVar.m(i3);
        } else {
            super.setDropDownVerticalOffset(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i3) {
        if (this.f833i != null) {
            this.f834j = i3;
        } else {
            super.setDropDownWidth(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        f fVar = this.f833i;
        if (fVar != null) {
            fVar.l(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i3) {
        setPopupBackgroundDrawable(f.a.a(getPopupContext(), i3));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        f fVar = this.f833i;
        if (fVar != null) {
            fVar.h(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.e eVar = this.f828d;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.e eVar = this.f828d;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f832h) {
            this.f831g = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f833i != null) {
            Context context = this.f829e;
            if (context == null) {
                context = getContext();
            }
            this.f833i.o(new c(spinnerAdapter, context.getTheme()));
        }
    }
}
