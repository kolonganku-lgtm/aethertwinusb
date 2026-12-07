package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import x0.i;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {
    public CharSequence[] X;
    public CharSequence[] Y;
    public Set<String> Z;

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iA = a0.d.a(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iA, 0);
        this.Z = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4958f, iA, 0);
        this.X = a0.d.e(typedArrayObtainStyledAttributes, 2, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(3);
        this.Y = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Parcelable A() {
        Parcelable parcelableA = super.A();
        if (this.f1786v) {
            return parcelableA;
        }
        a aVar = new a(parcelableA);
        aVar.f1767d = this.Z;
        return aVar;
    }

    @Override // androidx.preference.Preference
    public void B(Object obj) {
        R(i((Set) obj));
    }

    public void R(Set<String> set) {
        this.Z.clear();
        this.Z.addAll(set);
        if (P() && !set.equals(i(null))) {
            if (j() != null) {
                throw new UnsupportedOperationException("Not implemented on this data store");
            }
            SharedPreferences.Editor editor = this.f1769e.getEditor();
            editor.putStringSet(this.f1779o, set);
            if (this.f1769e.shouldCommit()) {
                editor.apply();
            }
        }
        o();
    }

    @Override // androidx.preference.Preference
    public Object x(TypedArray typedArray, int i3) {
        CharSequence[] textArray = typedArray.getTextArray(i3);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    public void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(a.class)) {
            super.z(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.z(aVar.getSuperState());
        R(aVar.f1767d);
    }

    public static class a extends Preference.b {
        public static final Parcelable.Creator<a> CREATOR = new C0020a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Set<String> f1767d;

        /* JADX INFO: renamed from: androidx.preference.MultiSelectListPreference$a$a, reason: collision with other inner class name */
        public static class C0020a implements Parcelable.Creator<a> {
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
            int i3 = parcel.readInt();
            this.f1767d = new HashSet();
            String[] strArr = new String[i3];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f1767d, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f1767d.size());
            Set<String> set = this.f1767d;
            parcel.writeStringArray((String[]) set.toArray(new String[set.size()]));
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
