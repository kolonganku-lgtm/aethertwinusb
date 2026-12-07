package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import x0.i;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    public String X;

    public static final class b implements Preference.g<EditTextPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static b f1762a;

        @Override // androidx.preference.Preference.g
        public CharSequence a(Preference preference) {
            EditTextPreference editTextPreference = (EditTextPreference) preference;
            return TextUtils.isEmpty(editTextPreference.X) ? editTextPreference.f1768d.getString(R.string.not_set) : editTextPreference.X;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iA = a0.d.a(context, R.attr.editTextPreferenceStyle, android.R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iA, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4956d, iA, 0);
        if (a0.d.b(typedArrayObtainStyledAttributes, 0, 0, false)) {
            if (b.f1762a == null) {
                b.f1762a = new b();
            }
            this.P = b.f1762a;
            o();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Parcelable A() {
        Parcelable parcelableA = super.A();
        if (this.f1786v) {
            return parcelableA;
        }
        a aVar = new a(parcelableA);
        aVar.f1761d = this.X;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public void B(Object obj) {
        R(h((String) obj));
    }

    @Override // androidx.preference.Preference
    public boolean O() {
        return TextUtils.isEmpty(this.X) || super.O();
    }

    public void R(String str) {
        boolean zO = O();
        this.X = str;
        F(str);
        boolean zO2 = O();
        if (zO2 != zO) {
            p(zO2);
        }
        o();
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
        R(aVar.f1761d);
    }

    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0018a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f1761d;

        /* JADX INFO: renamed from: androidx.preference.EditTextPreference$a$a, reason: collision with other inner class name */
        public static class C0018a implements Parcelable.Creator<a> {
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
            this.f1761d = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f1761d);
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
