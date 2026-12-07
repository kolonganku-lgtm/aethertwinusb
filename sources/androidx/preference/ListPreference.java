package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import x0.i;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    public CharSequence[] X;
    public CharSequence[] Y;
    public String Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f1763a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1764b0;

    public static final class b implements Preference.g<ListPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static b f1766a;

        public static b b() {
            if (f1766a == null) {
                f1766a = new b();
            }
            return f1766a;
        }

        @Override // androidx.preference.Preference.g
        public CharSequence a(Preference preference) {
            ListPreference listPreference = (ListPreference) preference;
            return TextUtils.isEmpty(listPreference.S()) ? listPreference.f1768d.getString(R.string.not_set) : listPreference.S();
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4957e, i3, i4);
        this.X = a0.d.e(typedArrayObtainStyledAttributes, 2, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(3);
        this.Y = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray;
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            this.P = b.b();
            o();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, i.f4959g, i3, i4);
        this.f1763a0 = a0.d.d(typedArrayObtainStyledAttributes2, 33, 7);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public Parcelable A() {
        Parcelable parcelableA = super.A();
        if (this.f1786v) {
            return parcelableA;
        }
        a aVar = new a(parcelableA);
        aVar.f1765d = this.Z;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public void B(Object obj) {
        W(h((String) obj));
    }

    @Override // androidx.preference.Preference
    public void L(CharSequence charSequence) {
        super.L(charSequence);
        if (charSequence == null && this.f1763a0 != null) {
            this.f1763a0 = null;
        } else {
            if (charSequence == null || charSequence.equals(this.f1763a0)) {
                return;
            }
            this.f1763a0 = charSequence.toString();
        }
    }

    public int R(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.Y) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (this.Y[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    public CharSequence S() {
        CharSequence[] charSequenceArr;
        int iR = R(this.Z);
        if (iR < 0 || (charSequenceArr = this.X) == null) {
            return null;
        }
        return charSequenceArr[iR];
    }

    public void T(int i3) {
        U(this.f1768d.getResources().getTextArray(i3));
    }

    public void U(CharSequence[] charSequenceArr) {
        this.X = charSequenceArr;
    }

    public void V(int i3) {
        this.Y = this.f1768d.getResources().getTextArray(i3);
    }

    public void W(String str) {
        boolean z3 = !TextUtils.equals(this.Z, str);
        if (z3 || !this.f1764b0) {
            this.Z = str;
            this.f1764b0 = true;
            F(str);
            if (z3) {
                o();
            }
        }
    }

    @Override // androidx.preference.Preference
    public CharSequence l() {
        Preference.g gVar = this.P;
        if (gVar != null) {
            return gVar.a(this);
        }
        CharSequence charSequenceS = S();
        CharSequence charSequenceL = super.l();
        String str = this.f1763a0;
        if (str == null) {
            return charSequenceL;
        }
        Object[] objArr = new Object[1];
        if (charSequenceS == null) {
            charSequenceS = "";
        }
        objArr[0] = charSequenceS;
        String str2 = String.format(str, objArr);
        if (TextUtils.equals(str2, charSequenceL)) {
            return charSequenceL;
        }
        Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return str2;
    }

    @Override // androidx.preference.Preference
    public Object x(TypedArray typedArray, int i3) {
        return typedArray.getString(i3);
    }

    @Override // androidx.preference.Preference
    public void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(a.class)) {
            super.z(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.z(aVar.getSuperState());
        W(aVar.f1765d);
    }

    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0019a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f1765d;

        /* JADX INFO: renamed from: androidx.preference.ListPreference$a$a, reason: collision with other inner class name */
        public static class C0019a implements Parcelable.Creator<a> {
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
            this.f1765d = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f1765d);
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a0.d.a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle), 0);
    }
}
