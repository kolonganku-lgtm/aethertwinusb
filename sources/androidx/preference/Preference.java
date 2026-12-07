package androidx.preference;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.b0;
import androidx.fragment.app.n;
import e3.s0;
import i0.o;
import i0.r;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import x0.h;
import x0.i;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public c K;
    public List<Preference> L;
    public PreferenceGroup M;
    public boolean N;
    public f O;
    public g P;
    public final View.OnClickListener Q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f1768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PreferenceManager f1769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f1772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f1773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f1775k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f1776l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1777m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f1778n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f1779o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Intent f1780p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f1781q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bundle f1782r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1783s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1784t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1785u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1786v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1787w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object f1788x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1789y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1790z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.C(view);
        }
    }

    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        public static class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public b[] newArray(int i3) {
                return new b[i3];
            }
        }

        public b(Parcel parcel) {
            super(parcel);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public interface c {
    }

    public interface d {
        boolean a(Preference preference, Object obj);
    }

    public interface e {
        boolean b(Preference preference);
    }

    public static class f implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Preference f1792d;

        public f(Preference preference) {
            this.f1792d = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            CharSequence charSequenceL = this.f1792d.l();
            if (!this.f1792d.G || TextUtils.isEmpty(charSequenceL)) {
                return;
            }
            contextMenu.setHeaderTitle(charSequenceL);
            contextMenu.add(0, 0, 0, R.string.copy).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ClipboardManager clipboardManager = (ClipboardManager) this.f1792d.f1768d.getSystemService("clipboard");
            CharSequence charSequenceL = this.f1792d.l();
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceL));
            Context context = this.f1792d.f1768d;
            Toast.makeText(context, context.getString(R.string.preference_copied, charSequenceL), 0).show();
            return true;
        }
    }

    public interface g<T extends Preference> {
        CharSequence a(T t3);
    }

    public Preference(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f1774j = Integer.MAX_VALUE;
        this.f1783s = true;
        this.f1784t = true;
        this.f1786v = true;
        this.f1789y = true;
        this.f1790z = true;
        this.A = true;
        this.B = true;
        this.C = true;
        this.E = true;
        this.H = true;
        this.I = R.layout.preference;
        this.Q = new a();
        this.f1768d = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4959g, i3, i4);
        this.f1777m = a0.d.c(typedArrayObtainStyledAttributes, 23, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(26);
        this.f1779o = string == null ? typedArrayObtainStyledAttributes.getString(6) : string;
        CharSequence text = typedArrayObtainStyledAttributes.getText(34);
        this.f1775k = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(33);
        this.f1776l = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.f1774j = typedArrayObtainStyledAttributes.getInt(28, typedArrayObtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        String string2 = typedArrayObtainStyledAttributes.getString(22);
        this.f1781q = string2 == null ? typedArrayObtainStyledAttributes.getString(13) : string2;
        this.I = typedArrayObtainStyledAttributes.getResourceId(27, typedArrayObtainStyledAttributes.getResourceId(3, R.layout.preference));
        this.J = typedArrayObtainStyledAttributes.getResourceId(35, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.f1783s = typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        this.f1784t = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.f1786v = typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(1, true));
        String string3 = typedArrayObtainStyledAttributes.getString(19);
        this.f1787w = string3 == null ? typedArrayObtainStyledAttributes.getString(10) : string3;
        this.B = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, this.f1784t));
        this.C = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, this.f1784t));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.f1788x = x(typedArrayObtainStyledAttributes, 18);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.f1788x = x(typedArrayObtainStyledAttributes, 11);
        }
        this.H = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(32);
        this.D = zHasValue;
        if (zHasValue) {
            this.E = typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.F = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.A = typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, true));
        this.G = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public Parcelable A() {
        this.N = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void B(Object obj) {
    }

    public void C(View view) {
        PreferenceManager.c onPreferenceTreeClickListener;
        if (n() && this.f1784t) {
            u();
            e eVar = this.f1773i;
            if (eVar == null || !eVar.b(this)) {
                PreferenceManager preferenceManager = this.f1769e;
                if (preferenceManager != null && (onPreferenceTreeClickListener = preferenceManager.getOnPreferenceTreeClickListener()) != null) {
                    androidx.preference.b bVar = (androidx.preference.b) onPreferenceTreeClickListener;
                    boolean z3 = false;
                    if (this.f1781q != null) {
                        if (!(bVar.j() instanceof androidx.preference.b.e ? ((androidx.preference.b.e) bVar.j()).a(bVar, this) : false)) {
                            Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
                            b0 b0VarO = bVar.e0().o();
                            if (this.f1782r == null) {
                                this.f1782r = new Bundle();
                            }
                            Bundle bundle = this.f1782r;
                            n nVarA = b0VarO.K().a(bVar.e0().getClassLoader(), this.f1781q);
                            nVarA.k0(bundle);
                            nVarA.p0(bVar, 0);
                            androidx.fragment.app.a aVar = new androidx.fragment.app.a(b0VarO);
                            aVar.g(((View) bVar.H.getParent()).getId(), nVarA);
                            aVar.c(null);
                            aVar.d();
                        }
                        z3 = true;
                    }
                    if (z3) {
                        return;
                    }
                }
                Intent intent = this.f1780p;
                if (intent != null) {
                    this.f1768d.startActivity(intent);
                }
            }
        }
    }

    public boolean D(float f4) {
        if (!P()) {
            return false;
        }
        if (f4 == f(Float.NaN)) {
            return true;
        }
        x0.e eVarJ = j();
        if (eVarJ != null) {
            String str = this.f1779o;
            s0 s0Var = (s0) eVarJ;
            s0Var.f3692b.m(s0.f(str), s0.e(str), String.valueOf(f4));
            s0Var.h();
        } else {
            SharedPreferences.Editor editor = this.f1769e.getEditor();
            editor.putFloat(this.f1779o, f4);
            if (this.f1769e.shouldCommit()) {
                editor.apply();
            }
        }
        return true;
    }

    public boolean E(int i3) {
        if (!P()) {
            return false;
        }
        if (i3 == g(~i3)) {
            return true;
        }
        x0.e eVarJ = j();
        if (eVarJ != null) {
            String str = this.f1779o;
            s0 s0Var = (s0) eVarJ;
            s0Var.f3692b.m(s0.f(str), s0.e(str), String.valueOf(i3));
            s0Var.h();
        } else {
            SharedPreferences.Editor editor = this.f1769e.getEditor();
            editor.putInt(this.f1779o, i3);
            if (this.f1769e.shouldCommit()) {
                editor.apply();
            }
        }
        return true;
    }

    public boolean F(String str) {
        if (!P()) {
            return false;
        }
        if (TextUtils.equals(str, h(null))) {
            return true;
        }
        x0.e eVarJ = j();
        if (eVarJ != null) {
            eVarJ.d(this.f1779o, str);
        } else {
            SharedPreferences.Editor editor = this.f1769e.getEditor();
            editor.putString(this.f1779o, str);
            if (this.f1769e.shouldCommit()) {
                editor.apply();
            }
        }
        return true;
    }

    public final void G(View view, boolean z3) {
        view.setEnabled(z3);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                G(viewGroup.getChildAt(childCount), z3);
            }
        }
    }

    public void H(int i3) {
        Drawable drawableA = f.a.a(this.f1768d, i3);
        if (this.f1778n != drawableA) {
            this.f1778n = drawableA;
            this.f1777m = 0;
            o();
        }
        this.f1777m = i3;
    }

    public void I(boolean z3) {
        if (this.F != z3) {
            this.F = z3;
            o();
        }
    }

    public void J(String str) {
        this.f1779o = str;
        if (!this.f1785u || m()) {
            return;
        }
        if (TextUtils.isEmpty(this.f1779o)) {
            throw new IllegalStateException("Preference does not have a key assigned.");
        }
        this.f1785u = true;
    }

    public void K(int i3) {
        L(this.f1768d.getString(i3));
    }

    public void L(CharSequence charSequence) {
        if (this.P != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (TextUtils.equals(this.f1776l, charSequence)) {
            return;
        }
        this.f1776l = charSequence;
        o();
    }

    public void M(int i3) {
        N(this.f1768d.getString(i3));
    }

    public void N(CharSequence charSequence) {
        if ((charSequence != null || this.f1775k == null) && (charSequence == null || charSequence.equals(this.f1775k))) {
            return;
        }
        this.f1775k = charSequence;
        o();
    }

    public boolean O() {
        return !n();
    }

    public boolean P() {
        return this.f1769e != null && this.f1786v && m();
    }

    public final void Q() {
        List<Preference> list;
        String str = this.f1787w;
        if (str != null) {
            PreferenceManager preferenceManager = this.f1769e;
            Preference preferenceFindPreference = preferenceManager == null ? null : preferenceManager.findPreference(str);
            if (preferenceFindPreference == null || (list = preferenceFindPreference.L) == null) {
                return;
            }
            list.remove(this);
        }
    }

    public boolean a(Object obj) {
        d dVar = this.f1772h;
        return dVar == null || dVar.a(this, obj);
    }

    public void b(Bundle bundle) {
        Parcelable parcelable;
        if (!m() || (parcelable = bundle.getParcelable(this.f1779o)) == null) {
            return;
        }
        this.N = false;
        z(parcelable);
        if (!this.N) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    public void c(Bundle bundle) {
        if (m()) {
            this.N = false;
            Parcelable parcelableA = A();
            if (!this.N) {
                throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableA != null) {
                bundle.putParcelable(this.f1779o, parcelableA);
            }
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i3 = this.f1774j;
        int i4 = preference2.f1774j;
        if (i3 != i4) {
            return i3 - i4;
        }
        CharSequence charSequence = this.f1775k;
        CharSequence charSequence2 = preference2.f1775k;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.f1775k.toString());
    }

    public long d() {
        return this.f1770f;
    }

    public boolean e(boolean z3) {
        if (!P()) {
            return z3;
        }
        x0.e eVarJ = j();
        if (eVarJ == null) {
            return this.f1769e.getSharedPreferences().getBoolean(this.f1779o, z3);
        }
        String str = this.f1779o;
        String strL = ((s0) eVarJ).f3692b.l(s0.f(str), s0.e(str));
        if (strL == null) {
            return z3;
        }
        String lowerCase = strL.toLowerCase();
        return lowerCase.equals("yes") || lowerCase.equals("true") || lowerCase.equals("enabled") || lowerCase.equals("1");
    }

    public float f(float f4) {
        if (!P()) {
            return f4;
        }
        x0.e eVarJ = j();
        return eVarJ != null ? eVarJ.a(this.f1779o, f4) : this.f1769e.getSharedPreferences().getFloat(this.f1779o, f4);
    }

    public int g(int i3) {
        if (!P()) {
            return i3;
        }
        x0.e eVarJ = j();
        return eVarJ != null ? eVarJ.b(this.f1779o, i3) : this.f1769e.getSharedPreferences().getInt(this.f1779o, i3);
    }

    public String h(String str) {
        if (!P()) {
            return str;
        }
        x0.e eVarJ = j();
        return eVarJ != null ? eVarJ.c(this.f1779o, str) : this.f1769e.getSharedPreferences().getString(this.f1779o, str);
    }

    public Set<String> i(Set<String> set) {
        return (P() && j() == null) ? this.f1769e.getSharedPreferences().getStringSet(this.f1779o, set) : set;
    }

    public x0.e j() {
        PreferenceManager preferenceManager = this.f1769e;
        if (preferenceManager != null) {
            return preferenceManager.getPreferenceDataStore();
        }
        return null;
    }

    public SharedPreferences k() {
        if (this.f1769e == null || j() != null) {
            return null;
        }
        return this.f1769e.getSharedPreferences();
    }

    public CharSequence l() {
        g gVar = this.P;
        return gVar != null ? gVar.a(this) : this.f1776l;
    }

    public boolean m() {
        return !TextUtils.isEmpty(this.f1779o);
    }

    public boolean n() {
        return this.f1783s && this.f1789y && this.f1790z;
    }

    public void o() {
        c cVar = this.K;
        if (cVar != null) {
            androidx.preference.c cVar2 = (androidx.preference.c) cVar;
            int iIndexOf = cVar2.f1827e.indexOf(this);
            if (iIndexOf != -1) {
                cVar2.f1956a.c(iIndexOf, 1, this);
            }
        }
    }

    public void p(boolean z3) {
        List<Preference> list = this.L;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            list.get(i3).v(this, z3);
        }
    }

    public void q() {
        c cVar = this.K;
        if (cVar != null) {
            androidx.preference.c cVar2 = (androidx.preference.c) cVar;
            cVar2.f1829g.removeCallbacks(cVar2.f1830h);
            cVar2.f1829g.post(cVar2.f1830h);
        }
    }

    public void r() {
        if (TextUtils.isEmpty(this.f1787w)) {
            return;
        }
        String str = this.f1787w;
        PreferenceManager preferenceManager = this.f1769e;
        Preference preferenceFindPreference = preferenceManager == null ? null : preferenceManager.findPreference(str);
        if (preferenceFindPreference != null) {
            if (preferenceFindPreference.L == null) {
                preferenceFindPreference.L = new ArrayList();
            }
            preferenceFindPreference.L.add(this);
            v(preferenceFindPreference, preferenceFindPreference.O());
            return;
        }
        StringBuilder sbA = android.support.v4.media.b.a("Dependency \"");
        sbA.append(this.f1787w);
        sbA.append("\" not found for preference \"");
        sbA.append(this.f1779o);
        sbA.append("\" (title: \"");
        sbA.append((Object) this.f1775k);
        sbA.append("\"");
        throw new IllegalStateException(sbA.toString());
    }

    public void s(PreferenceManager preferenceManager) {
        this.f1769e = preferenceManager;
        if (!this.f1771g) {
            this.f1770f = preferenceManager.getNextId();
        }
        if (j() != null) {
            B(this.f1788x);
            return;
        }
        if (P() && k().contains(this.f1779o)) {
            B(null);
            return;
        }
        Object obj = this.f1788x;
        if (obj != null) {
            B(obj);
        }
    }

    public void t(h hVar) {
        Integer numValueOf;
        View view = hVar.f1937d;
        view.setOnClickListener(this.Q);
        view.setId(0);
        TextView textView = (TextView) hVar.w(android.R.id.summary);
        if (textView != null) {
            CharSequence charSequenceL = l();
            if (TextUtils.isEmpty(charSequenceL)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceL);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) hVar.w(android.R.id.title);
        if (textView2 != null) {
            CharSequence charSequence = this.f1775k;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.D) {
                    textView2.setSingleLine(this.E);
                }
                if (!this.f1784t && n() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) hVar.w(android.R.id.icon);
        if (imageView != null) {
            int i3 = this.f1777m;
            if (i3 != 0 || this.f1778n != null) {
                if (this.f1778n == null) {
                    this.f1778n = f.a.a(this.f1768d, i3);
                }
                Drawable drawable = this.f1778n;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.f1778n != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(this.F ? 4 : 8);
            }
        }
        View viewW = hVar.w(R.id.icon_frame);
        if (viewW == null) {
            viewW = hVar.w(android.R.id.icon_frame);
        }
        if (viewW != null) {
            if (this.f1778n != null) {
                viewW.setVisibility(0);
            } else {
                viewW.setVisibility(this.F ? 4 : 8);
            }
        }
        if (this.H) {
            G(view, n());
        } else {
            G(view, true);
        }
        boolean z3 = this.f1784t;
        view.setFocusable(z3);
        view.setClickable(z3);
        hVar.f4951x = this.B;
        hVar.f4952y = this.C;
        boolean z4 = this.G;
        if (z4 && this.O == null) {
            this.O = new f(this);
        }
        view.setOnCreateContextMenuListener(z4 ? this.O : null);
        view.setLongClickable(z4);
        if (!z4 || z3) {
            return;
        }
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        view.setBackground(null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.f1775k;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence charSequenceL = l();
        if (!TextUtils.isEmpty(charSequenceL)) {
            sb.append(charSequenceL);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public void u() {
    }

    public void v(Preference preference, boolean z3) {
        if (this.f1789y == z3) {
            this.f1789y = !z3;
            p(O());
            o();
        }
    }

    public void w() {
        Q();
    }

    public Object x(TypedArray typedArray, int i3) {
        return null;
    }

    @Deprecated
    public void y(j0.b bVar) {
    }

    public void z(Parcelable parcelable) {
        this.N = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a0.d.a(context, R.attr.preferenceStyle, android.R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
