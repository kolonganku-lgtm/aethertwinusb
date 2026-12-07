package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.android.MainActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends j0 implements i.b {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final n f453p0;
    public final View A;
    public p B;
    public Rect C;
    public Rect D;
    public int[] E;
    public int[] F;
    public final ImageView G;
    public final Drawable H;
    public final int I;
    public final int J;
    public final Intent K;
    public final Intent L;
    public final CharSequence M;
    public l N;
    public k O;
    public View.OnFocusChangeListener P;
    public m Q;
    public View.OnClickListener R;
    public boolean S;
    public boolean T;
    public m0.a U;
    public boolean V;
    public CharSequence W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f454a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f455b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f456c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f457d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public CharSequence f458e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public CharSequence f459f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f460g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f461h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public SearchableInfo f462i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Bundle f463j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Runnable f464k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Runnable f465l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f466m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View.OnKeyListener f467n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public TextWatcher f468o0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SearchAutoComplete f469s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final View f470t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final View f471u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final View f472v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f473w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f474x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f475y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f476z;

    public static class SearchAutoComplete extends androidx.appcompat.widget.d {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f477g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public SearchView f478h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f479i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Runnable f480j;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.f479i) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.f479i = false;
                }
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet, R.attr.autoCompleteTextViewStyle);
            this.f480j = new a();
            this.f477g = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i3 = configuration.screenWidthDp;
            int i4 = configuration.screenHeightDp;
            if (i3 >= 960 && i4 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i3 < 600) {
                return (i3 < 640 || i4 < 480) ? 160 : 192;
            }
            return 192;
        }

        public void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            n nVar = SearchView.f453p0;
            Objects.requireNonNull(nVar);
            n.a();
            Method method = nVar.f494c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f477g <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f479i) {
                removeCallbacks(this.f480j);
                post(this.f480j);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z3, int i3, Rect rect) {
            super.onFocusChanged(z3, i3, rect);
            SearchView searchView = this.f478h;
            searchView.A(searchView.T);
            searchView.post(searchView.f464k0);
            if (searchView.f469s.hasFocus()) {
                searchView.n();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i3, KeyEvent keyEvent) {
            if (i3 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f478h.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i3, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z3) {
            super.onWindowFocusChanged(z3);
            if (z3 && this.f478h.hasFocus() && getVisibility() == 0) {
                this.f479i = true;
                Context context = getContext();
                n nVar = SearchView.f453p0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z3) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z3) {
                this.f479i = false;
                removeCallbacks(this.f480j);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f479i = true;
                    return;
                }
                this.f479i = false;
                removeCallbacks(this.f480j);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f478h = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i3) {
            super.setThreshold(i3);
            this.f477g = i3;
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            SearchView searchView = SearchView.this;
            Editable text = searchView.f469s.getText();
            searchView.f459f0 = text;
            boolean z3 = !TextUtils.isEmpty(text);
            searchView.z(z3);
            searchView.B(!z3);
            searchView.v();
            searchView.y();
            if (searchView.N != null && !TextUtils.equals(charSequence, searchView.f458e0)) {
                l lVar = searchView.N;
                String string = charSequence.toString();
                xyz.aethersx2.android.d dVar = MainActivity.this.f5043u;
                dVar.f5155f = string;
                dVar.d();
            }
            searchView.f458e0 = charSequence.toString();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.w();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m0.a aVar = SearchView.this.U;
            if (aVar instanceof v0) {
                aVar.b(null);
            }
        }
    }

    public class d implements View.OnFocusChangeListener {
        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z3) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.P;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z3);
            }
        }
    }

    public class e implements View.OnLayoutChangeListener {
        public e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            int dimensionPixelSize;
            SearchView searchView = SearchView.this;
            if (searchView.A.getWidth() > 1) {
                Resources resources = searchView.getContext().getResources();
                int paddingLeft = searchView.f471u.getPaddingLeft();
                Rect rect = new Rect();
                boolean zB = f1.b(searchView);
                if (searchView.S) {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
                } else {
                    dimensionPixelSize = 0;
                }
                searchView.f469s.getDropDownBackground().getPadding(rect);
                searchView.f469s.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                searchView.f469s.setDropDownWidth((((searchView.A.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f473w) {
                searchView.t();
                return;
            }
            if (view == searchView.f475y) {
                searchView.p();
                return;
            }
            if (view == searchView.f474x) {
                searchView.u();
                return;
            }
            if (view != searchView.f476z) {
                if (view == searchView.f469s) {
                    searchView.n();
                    return;
                }
                return;
            }
            SearchableInfo searchableInfo = searchView.f462i0;
            if (searchableInfo == null) {
                return;
            }
            try {
                if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.m(searchView.L, searchableInfo));
                    }
                } else {
                    Intent intent = new Intent(searchView.K);
                    ComponentName searchActivity = searchableInfo.getSearchActivity();
                    intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                    searchView.getContext().startActivity(intent);
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    public class g implements View.OnKeyListener {
        public g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i3, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f462i0 == null) {
                return false;
            }
            if (!searchView.f469s.isPopupShowing() || SearchView.this.f469s.getListSelection() == -1) {
                if ((TextUtils.getTrimmedLength(SearchView.this.f469s.getText()) == 0) || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i3 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView2 = SearchView.this;
                searchView2.o(0, null, searchView2.f469s.getText().toString());
                return true;
            }
            SearchView searchView3 = SearchView.this;
            if (searchView3.f462i0 == null || searchView3.U == null || keyEvent.getAction() != 0 || !keyEvent.hasNoModifiers()) {
                return false;
            }
            if (i3 == 66 || i3 == 84 || i3 == 61) {
                return searchView3.q(searchView3.f469s.getListSelection());
            }
            if (i3 != 21 && i3 != 22) {
                if (i3 != 19) {
                    return false;
                }
                searchView3.f469s.getListSelection();
                return false;
            }
            searchView3.f469s.setSelection(i3 == 21 ? 0 : searchView3.f469s.length());
            searchView3.f469s.setListSelection(0);
            searchView3.f469s.clearListSelection();
            searchView3.f469s.a();
            return true;
        }
    }

    public class h implements TextView.OnEditorActionListener {
        public h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
            SearchView.this.u();
            return true;
        }
    }

    public class i implements AdapterView.OnItemClickListener {
        public i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
            SearchView.this.q(i3);
        }
    }

    public class j implements AdapterView.OnItemSelectedListener {
        public j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i3, long j3) {
            SearchView.this.r(i3);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public interface k {
        boolean a();
    }

    public interface l {
    }

    public interface m {
        boolean a(int i3);

        boolean b(int i3);
    }

    public static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Method f492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Method f494c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public n() {
            this.f492a = null;
            this.f493b = null;
            this.f494c = null;
            a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f492a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f493b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f494c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        public static void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }

    public static class o extends n0.a {
        public static final Parcelable.Creator<o> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f495f;

        public class a implements Parcelable.ClassLoaderCreator<o> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new o(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new o[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new o(parcel, null);
            }
        }

        public o(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbA = android.support.v4.media.b.a("SearchView.SavedState{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" isIconified=");
            sbA.append(this.f495f);
            sbA.append("}");
            return sbA.toString();
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeValue(Boolean.valueOf(this.f495f));
        }

        public o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f495f = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    public static class p extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rect f499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f501f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f500e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f497b = new Rect();
            this.f499d = new Rect();
            this.f498c = new Rect();
            a(rect, rect2);
            this.f496a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f497b.set(rect);
            this.f499d.set(rect);
            Rect rect3 = this.f499d;
            int i3 = this.f500e;
            rect3.inset(-i3, -i3);
            this.f498c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003f  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z3;
            boolean z4;
            int x3 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z5 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z4 = this.f501f;
                    if (z4 && !this.f499d.contains(x3, y3)) {
                        z5 = z4;
                        z3 = false;
                    }
                } else if (action != 3) {
                    z3 = true;
                    z5 = false;
                } else {
                    z4 = this.f501f;
                    this.f501f = false;
                }
                z5 = z4;
                z3 = true;
            } else if (this.f497b.contains(x3, y3)) {
                this.f501f = true;
                z3 = true;
            } else {
                z3 = true;
                z5 = false;
            }
            if (!z5) {
                return false;
            }
            if (!z3 || this.f498c.contains(x3, y3)) {
                Rect rect = this.f498c;
                motionEvent.setLocation(x3 - rect.left, y3 - rect.top);
            } else {
                motionEvent.setLocation(this.f496a.getWidth() / 2, this.f496a.getHeight() / 2);
            }
            return this.f496a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f453p0 = Build.VERSION.SDK_INT < 29 ? new n() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        this.f469s.setText(charSequence);
        this.f469s.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    public final void A(boolean z3) {
        this.T = z3;
        int i3 = z3 ? 0 : 8;
        boolean z4 = !TextUtils.isEmpty(this.f469s.getText());
        this.f473w.setVisibility(i3);
        z(z4);
        this.f470t.setVisibility(z3 ? 8 : 0);
        this.G.setVisibility((this.G.getDrawable() == null || this.S) ? 8 : 0);
        v();
        B(!z4);
        y();
    }

    public final void B(boolean z3) {
        int i3 = 8;
        if (this.f457d0 && !this.T && z3) {
            this.f474x.setVisibility(8);
            i3 = 0;
        }
        this.f476z.setVisibility(i3);
    }

    @Override // i.b
    public void a() {
        if (this.f460g0) {
            return;
        }
        this.f460g0 = true;
        int imeOptions = this.f469s.getImeOptions();
        this.f461h0 = imeOptions;
        this.f469s.setImeOptions(imeOptions | 33554432);
        this.f469s.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f455b0 = true;
        super.clearFocus();
        this.f469s.clearFocus();
        this.f469s.setImeVisibility(false);
        this.f455b0 = false;
    }

    @Override // i.b
    public void e() {
        this.f469s.setText("");
        SearchAutoComplete searchAutoComplete = this.f469s;
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f459f0 = "";
        clearFocus();
        A(true);
        this.f469s.setImeOptions(this.f461h0);
        this.f460g0 = false;
    }

    public int getImeOptions() {
        return this.f469s.getImeOptions();
    }

    public int getInputType() {
        return this.f469s.getInputType();
    }

    public int getMaxWidth() {
        return this.f456c0;
    }

    public CharSequence getQuery() {
        return this.f469s.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.W;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f462i0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.M : getContext().getText(this.f462i0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.J;
    }

    public int getSuggestionRowLayout() {
        return this.I;
    }

    public m0.a getSuggestionsAdapter() {
        return this.U;
    }

    public final Intent l(String str, Uri uri, String str2, String str3, int i3, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f459f0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f463j0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i3 != 0) {
            intent.putExtra("action_key", i3);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f462i0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f463j0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public void n() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f469s.refreshAutoCompleteResults();
            return;
        }
        n nVar = f453p0;
        SearchAutoComplete searchAutoComplete = this.f469s;
        Objects.requireNonNull(nVar);
        n.a();
        Method method = nVar.f492a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        n nVar2 = f453p0;
        SearchAutoComplete searchAutoComplete2 = this.f469s;
        Objects.requireNonNull(nVar2);
        n.a();
        Method method2 = nVar2.f493b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete2, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public void o(int i3, String str, String str2) {
        getContext().startActivity(l("android.intent.action.SEARCH", null, null, str2, i3, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f464k0);
        post(this.f465l0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.j0, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        if (z3) {
            SearchAutoComplete searchAutoComplete = this.f469s;
            Rect rect = this.C;
            searchAutoComplete.getLocationInWindow(this.E);
            getLocationInWindow(this.F);
            int[] iArr = this.E;
            int i7 = iArr[1];
            int[] iArr2 = this.F;
            int i8 = i7 - iArr2[1];
            int i9 = iArr[0] - iArr2[0];
            rect.set(i9, i8, searchAutoComplete.getWidth() + i9, searchAutoComplete.getHeight() + i8);
            Rect rect2 = this.D;
            Rect rect3 = this.C;
            rect2.set(rect3.left, 0, rect3.right, i6 - i4);
            p pVar = this.B;
            if (pVar != null) {
                pVar.a(this.D, this.C);
                return;
            }
            p pVar2 = new p(this.D, this.C, this.f469s);
            this.B = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    @Override // androidx.appcompat.widget.j0, android.view.View
    public void onMeasure(int i3, int i4) {
        int i5;
        if (this.T) {
            super.onMeasure(i3, i4);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            int i6 = this.f456c0;
            size = i6 > 0 ? Math.min(i6, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f456c0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i5 = this.f456c0) > 0) {
            size = Math.min(i5, size);
        }
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        o oVar = (o) parcelable;
        super.onRestoreInstanceState(oVar.f4394d);
        A(oVar.f495f);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        o oVar = new o(super.onSaveInstanceState());
        oVar.f495f = this.T;
        return oVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        post(this.f464k0);
    }

    public void p() {
        if (!TextUtils.isEmpty(this.f469s.getText())) {
            this.f469s.setText("");
            this.f469s.requestFocus();
            this.f469s.setImeVisibility(true);
        } else if (this.S) {
            k kVar = this.O;
            if (kVar == null || !kVar.a()) {
                clearFocus();
                A(true);
            }
        }
    }

    public boolean q(int i3) {
        int position;
        String strH;
        m mVar = this.Q;
        if (mVar != null && mVar.b(i3)) {
            return false;
        }
        Cursor cursor = this.U.f4348f;
        if (cursor != null && cursor.moveToPosition(i3)) {
            Intent intentL = null;
            try {
                int i4 = v0.B;
                String strH2 = v0.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f462i0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String str = strH2;
                String strH3 = v0.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f462i0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = v0.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentL = l(str, strH3 == null ? null : Uri.parse(strH3), v0.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), v0.h(cursor, cursor.getColumnIndex("suggest_intent_query")), 0, null);
            } catch (RuntimeException e4) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e4);
            }
            if (intentL != null) {
                try {
                    getContext().startActivity(intentL);
                } catch (RuntimeException e5) {
                    Log.e("SearchView", "Failed launch activity: " + intentL, e5);
                }
            }
        }
        this.f469s.setImeVisibility(false);
        this.f469s.dismissDropDown();
        return true;
    }

    public boolean r(int i3) {
        m mVar = this.Q;
        if (mVar != null && mVar.a(i3)) {
            return false;
        }
        Editable text = this.f469s.getText();
        Cursor cursor = this.U.f4348f;
        if (cursor == null) {
            return true;
        }
        if (!cursor.moveToPosition(i3)) {
            setQuery(text);
            return true;
        }
        CharSequence charSequenceC = this.U.c(cursor);
        if (charSequenceC != null) {
            setQuery(charSequenceC);
            return true;
        }
        setQuery(text);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i3, Rect rect) {
        if (this.f455b0 || !isFocusable()) {
            return false;
        }
        if (this.T) {
            return super.requestFocus(i3, rect);
        }
        boolean zRequestFocus = this.f469s.requestFocus(i3, rect);
        if (zRequestFocus) {
            A(false);
        }
        return zRequestFocus;
    }

    public void s(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public void setAppSearchData(Bundle bundle) {
        this.f463j0 = bundle;
    }

    public void setIconified(boolean z3) {
        if (z3) {
            p();
        } else {
            t();
        }
    }

    public void setIconifiedByDefault(boolean z3) {
        if (this.S == z3) {
            return;
        }
        this.S = z3;
        A(z3);
        x();
    }

    public void setImeOptions(int i3) {
        this.f469s.setImeOptions(i3);
    }

    public void setInputType(int i3) {
        this.f469s.setInputType(i3);
    }

    public void setMaxWidth(int i3) {
        this.f456c0 = i3;
        requestLayout();
    }

    public void setOnCloseListener(k kVar) {
        this.O = kVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.P = onFocusChangeListener;
    }

    public void setOnQueryTextListener(l lVar) {
        this.N = lVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.R = onClickListener;
    }

    public void setOnSuggestionListener(m mVar) {
        this.Q = mVar;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.W = charSequence;
        x();
    }

    public void setQueryRefinementEnabled(boolean z3) {
        this.f454a0 = z3;
        m0.a aVar = this.U;
        if (aVar instanceof v0) {
            ((v0) aVar).f815t = z3 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z3;
        this.f462i0 = searchableInfo;
        Intent intent = null;
        if (searchableInfo != null) {
            this.f469s.setThreshold(searchableInfo.getSuggestThreshold());
            this.f469s.setImeOptions(this.f462i0.getImeOptions());
            int inputType = this.f462i0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f462i0.getSuggestAuthority() != null) {
                    inputType = inputType | 65536 | 524288;
                }
            }
            this.f469s.setInputType(inputType);
            m0.a aVar = this.U;
            if (aVar != null) {
                aVar.b(null);
            }
            if (this.f462i0.getSuggestAuthority() != null) {
                v0 v0Var = new v0(getContext(), this, this.f462i0, this.f466m0);
                this.U = v0Var;
                this.f469s.setAdapter(v0Var);
                ((v0) this.U).f815t = this.f454a0 ? 2 : 1;
            }
            x();
        }
        SearchableInfo searchableInfo2 = this.f462i0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f462i0.getVoiceSearchLaunchWebSearch()) {
                intent = this.K;
            } else if (this.f462i0.getVoiceSearchLaunchRecognizer()) {
                intent = this.L;
            }
            z3 = (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        this.f457d0 = z3;
        if (z3) {
            this.f469s.setPrivateImeOptions("nm");
        }
        A(this.T);
    }

    public void setSubmitButtonEnabled(boolean z3) {
        this.V = z3;
        A(this.T);
    }

    public void setSuggestionsAdapter(m0.a aVar) {
        this.U = aVar;
        this.f469s.setAdapter(aVar);
    }

    public void t() {
        A(false);
        this.f469s.requestFocus();
        this.f469s.setImeVisibility(true);
        View.OnClickListener onClickListener = this.R;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void u() {
        Editable text = this.f469s.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.N != null) {
            text.toString();
            return;
        }
        if (this.f462i0 != null) {
            o(0, null, text.toString());
        }
        this.f469s.setImeVisibility(false);
        this.f469s.dismissDropDown();
    }

    public final void v() {
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(this.f469s.getText());
        if (!z4 && (!this.S || this.f460g0)) {
            z3 = false;
        }
        this.f475y.setVisibility(z3 ? 0 : 8);
        Drawable drawable = this.f475y.getDrawable();
        if (drawable != null) {
            drawable.setState(z4 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void w() {
        int[] iArr = this.f469s.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f471u.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f472v.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void x() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f469s;
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        CharSequence charSequence2 = charSequence;
        if (this.S && this.H != null) {
            charSequence2 = charSequence;
            int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
            this.H.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(this.H), 1, 2, 33);
            spannableStringBuilder.append(charSequence);
            charSequence2 = spannableStringBuilder;
        }
        charSequence2 = charSequence;
        searchAutoComplete.setHint(charSequence2);
    }

    public final void y() {
        int i3 = 0;
        if (!((this.V || this.f457d0) && !this.T) || (this.f474x.getVisibility() != 0 && this.f476z.getVisibility() != 0)) {
            i3 = 8;
        }
        this.f472v.setVisibility(i3);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0021  */
    public final void z(boolean z3) {
        boolean z4 = this.V;
        int i3 = 0;
        if (z4) {
            if (!((z4 || this.f457d0) && !this.T) || !hasFocus() || (!z3 && this.f457d0)) {
                i3 = 8;
            }
        } else {
            i3 = 8;
        }
        this.f474x.setVisibility(i3);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.C = new Rect();
        this.D = new Rect();
        this.E = new int[2];
        this.F = new int[2];
        this.f464k0 = new b();
        this.f465l0 = new c();
        this.f466m0 = new WeakHashMap<>();
        f fVar = new f();
        this.f467n0 = new g();
        h hVar = new h();
        i iVar = new i();
        j jVar = new j();
        this.f468o0 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.f3301t, i3, 0);
        b1 b1Var = new b1(context, typedArrayObtainStyledAttributes);
        LayoutInflater.from(context).inflate(b1Var.l(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f469s = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f470t = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f471u = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f472v = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f473w = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f474x = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f475y = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f476z = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.G = imageView5;
        Drawable drawableG = b1Var.g(10);
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        viewFindViewById.setBackground(drawableG);
        viewFindViewById2.setBackground(b1Var.g(14));
        imageView.setImageDrawable(b1Var.g(13));
        imageView2.setImageDrawable(b1Var.g(7));
        imageView3.setImageDrawable(b1Var.g(4));
        imageView4.setImageDrawable(b1Var.g(16));
        imageView5.setImageDrawable(b1Var.g(13));
        this.H = b1Var.g(12);
        imageView.setTooltipText(getResources().getString(R.string.abc_searchview_description_search));
        this.I = b1Var.l(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.J = b1Var.l(5, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f468o0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f467n0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(b1Var.a(8, true));
        int iF = b1Var.f(1, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.M = b1Var.n(6);
        this.W = b1Var.n(11);
        int iJ = b1Var.j(3, -1);
        if (iJ != -1) {
            setImeOptions(iJ);
        }
        int iJ2 = b1Var.j(2, -1);
        if (iJ2 != -1) {
            setInputType(iJ2);
        }
        setFocusable(b1Var.a(0, true));
        typedArrayObtainStyledAttributes.recycle();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.K = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.L = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.A = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        A(this.S);
        x();
    }
}
