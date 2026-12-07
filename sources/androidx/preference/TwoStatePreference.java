package androidx.preference;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import e3.s0;
import x0.e;
import x0.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    public boolean R;
    public CharSequence S;
    public CharSequence T;
    public boolean U;
    public boolean V;

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
    }

    @Override // androidx.preference.Preference
    public Parcelable A() {
        Parcelable parcelableA = super.A();
        if (this.f1786v) {
            return parcelableA;
        }
        a aVar = new a(parcelableA);
        aVar.f1805d = this.R;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public void B(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        R(e(((Boolean) obj).booleanValue()));
    }

    @Override // androidx.preference.Preference
    public boolean O() {
        boolean z3;
        if (this.V) {
            z3 = this.R;
        } else {
            z3 = !this.R;
        }
        return z3 || super.O();
    }

    public void R(boolean z3) {
        boolean z4 = this.R != z3;
        if (z4 || !this.U) {
            this.R = z3;
            this.U = true;
            if (P() && z3 != e(!z3)) {
                e eVarJ = j();
                if (eVarJ != null) {
                    String str = this.f1779o;
                    s0 s0Var = (s0) eVarJ;
                    s0Var.f3692b.m(s0.f(str), s0.e(str), z3 ? "true" : "false");
                    s0Var.h();
                } else {
                    SharedPreferences.Editor editor = this.f1769e.getEditor();
                    editor.putBoolean(this.f1779o, z3);
                    if (this.f1769e.shouldCommit()) {
                        editor.apply();
                    }
                }
            }
            if (z4) {
                p(O());
                o();
            }
        }
    }

    public void S(CharSequence charSequence) {
        this.T = charSequence;
        if (this.R) {
            return;
        }
        o();
    }

    public void T(CharSequence charSequence) {
        this.S = charSequence;
        if (this.R) {
            o();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public void U(View view) {
        int i3;
        CharSequence charSequenceL;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            boolean z3 = true;
            if (!this.R || TextUtils.isEmpty(this.S)) {
                if (!this.R && !TextUtils.isEmpty(this.T)) {
                    textView.setText(this.T);
                }
                if (z3) {
                    charSequenceL = l();
                    if (!TextUtils.isEmpty(charSequenceL)) {
                        textView.setText(charSequenceL);
                        z3 = false;
                    }
                }
                i3 = z3 ? 8 : 0;
                if (i3 != textView.getVisibility()) {
                    textView.setVisibility(i3);
                }
            }
            textView.setText(this.S);
            z3 = false;
            if (z3) {
                charSequenceL = l();
                if (!TextUtils.isEmpty(charSequenceL)) {
                    textView.setText(charSequenceL);
                    z3 = false;
                }
            }
            if (z3) {
            }
            if (i3 != textView.getVisibility()) {
                textView.setVisibility(i3);
            }
        }
    }

    public void V(h hVar) {
        U(hVar.w(R.id.summary));
    }

    @Override // androidx.preference.Preference
    public void u() {
        boolean z3 = !this.R;
        if (a(Boolean.valueOf(z3))) {
            R(z3);
        }
    }

    @Override // androidx.preference.Preference
    public Object x(TypedArray typedArray, int i3) {
        return Boolean.valueOf(typedArray.getBoolean(i3, false));
    }

    @Override // androidx.preference.Preference
    public void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(a.class)) {
            super.z(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.z(aVar.getSuperState());
        R(aVar.f1805d);
    }

    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0021a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1805d;

        /* JADX INFO: renamed from: androidx.preference.TwoStatePreference$a$a, reason: collision with other inner class name */
        public static class C0021a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public a[] newArray(int i3) {
                return new a[i3];
            }
        }

        public a(Parcel parcel) {
            super(parcel);
            this.f1805d = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f1805d ? 1 : 0);
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
    }
}
