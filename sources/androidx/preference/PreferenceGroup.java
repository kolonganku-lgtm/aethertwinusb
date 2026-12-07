package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.h;
import x0.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    public final h<String, Long> R;
    public final Handler S;
    public List<Preference> T;
    public boolean U;
    public int V;
    public boolean W;
    public int X;
    public final Runnable Y;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.R.clear();
            }
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.R = new h<>();
        this.S = new Handler();
        this.U = true;
        this.V = 0;
        this.W = false;
        this.X = Integer.MAX_VALUE;
        this.Y = new a();
        this.T = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4961i, i3, i4);
        this.U = a0.d.b(typedArrayObtainStyledAttributes, 2, 2, true);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            X(typedArrayObtainStyledAttributes.getInt(1, typedArrayObtainStyledAttributes.getInt(1, Integer.MAX_VALUE)));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Parcelable A() {
        return new b(super.A(), this.X);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    public boolean R(Preference preference) {
        long nextId;
        if (this.T.contains(preference)) {
            return true;
        }
        if (preference.f1779o != null) {
            PreferenceGroup preferenceGroup = this;
            while (true) {
                PreferenceGroup preferenceGroup2 = preferenceGroup.M;
                if (preferenceGroup2 == null) {
                    break;
                }
                preferenceGroup = preferenceGroup2;
            }
            String str = preference.f1779o;
            if (preferenceGroup.S(str) != null) {
                Log.e("PreferenceGroup", "Found duplicated key: \"" + str + "\". This can cause unintended behaviour, please use unique keys for every preference.");
            }
        }
        int i3 = preference.f1774j;
        if (i3 == Integer.MAX_VALUE) {
            if (this.U) {
                int i4 = this.V;
                this.V = i4 + 1;
                if (i4 != i3) {
                    preference.f1774j = i4;
                    preference.q();
                }
            }
            if (preference instanceof PreferenceGroup) {
                ((PreferenceGroup) preference).U = this.U;
            }
        }
        int iBinarySearch = Collections.binarySearch(this.T, preference);
        if (iBinarySearch < 0) {
            iBinarySearch = (iBinarySearch * (-1)) - 1;
        }
        boolean zO = O();
        if (preference.f1790z == zO) {
            preference.f1790z = !zO;
            preference.p(preference.O());
            preference.o();
        }
        synchronized (this) {
            this.T.add(iBinarySearch, preference);
        }
        PreferenceManager preferenceManager = this.f1769e;
        String str2 = preference.f1779o;
        if (str2 == null) {
            nextId = preferenceManager.getNextId();
        } else {
            if (this.R.m(str2) >= 0) {
                nextId = this.R.getOrDefault(str2, null).longValue();
                this.R.remove(str2);
            } else {
                nextId = preferenceManager.getNextId();
            }
        }
        preference.f1770f = nextId;
        preference.f1771g = true;
        try {
            preference.s(preferenceManager);
            preference.f1771g = false;
            if (preference.M != null) {
                throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
            }
            preference.M = this;
            if (this.W) {
                preference.r();
            }
            q();
            return true;
        } catch (Throwable th) {
            preference.f1771g = false;
            throw th;
        }
    }

    public <T extends Preference> T S(CharSequence charSequence) {
        T t3;
        if (charSequence == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(this.f1779o, charSequence)) {
            return this;
        }
        int iU = U();
        for (int i3 = 0; i3 < iU; i3++) {
            PreferenceGroup preferenceGroup = (T) T(i3);
            if (TextUtils.equals(preferenceGroup.f1779o, charSequence)) {
                return preferenceGroup;
            }
            if ((preferenceGroup instanceof PreferenceGroup) && (t3 = (T) preferenceGroup.S(charSequence)) != null) {
                return t3;
            }
        }
        return null;
    }

    public Preference T(int i3) {
        return this.T.get(i3);
    }

    public int U() {
        return this.T.size();
    }

    public void V() {
        synchronized (this) {
            List<Preference> list = this.T;
            for (int size = list.size() - 1; size >= 0; size--) {
                W(list.get(0));
            }
        }
        q();
    }

    public final boolean W(Preference preference) {
        boolean zRemove;
        synchronized (this) {
            preference.Q();
            if (preference.M == this) {
                preference.M = null;
            }
            zRemove = this.T.remove(preference);
            if (zRemove) {
                String str = preference.f1779o;
                if (str != null) {
                    this.R.put(str, Long.valueOf(preference.d()));
                    this.S.removeCallbacks(this.Y);
                    this.S.post(this.Y);
                }
                if (this.W) {
                    preference.w();
                }
            }
        }
        return zRemove;
    }

    public void X(int i3) {
        if (i3 != Integer.MAX_VALUE && !m()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.X = i3;
    }

    @Override // androidx.preference.Preference
    public void b(Bundle bundle) {
        super.b(bundle);
        int iU = U();
        for (int i3 = 0; i3 < iU; i3++) {
            T(i3).b(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public void c(Bundle bundle) {
        super.c(bundle);
        int iU = U();
        for (int i3 = 0; i3 < iU; i3++) {
            T(i3).c(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public void p(boolean z3) {
        super.p(z3);
        int iU = U();
        for (int i3 = 0; i3 < iU; i3++) {
            Preference preferenceT = T(i3);
            if (preferenceT.f1790z == z3) {
                preferenceT.f1790z = !z3;
                preferenceT.p(preferenceT.O());
                preferenceT.o();
            }
        }
    }

    @Override // androidx.preference.Preference
    public void r() {
        super.r();
        this.W = true;
        int iU = U();
        for (int i3 = 0; i3 < iU; i3++) {
            T(i3).r();
        }
    }

    @Override // androidx.preference.Preference
    public void w() {
        Q();
        this.W = false;
        int iU = U();
        for (int i3 = 0; i3 < iU; i3++) {
            T(i3).w();
        }
    }

    @Override // androidx.preference.Preference
    public void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(b.class)) {
            super.z(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        this.X = bVar.f1794d;
        super.z(bVar.getSuperState());
    }

    public static class b extends Preference.b {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1794d;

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
            this.f1794d = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f1794d);
        }

        public b(Parcelable parcelable, int i3) {
            super(parcelable);
            this.f1794d = i3;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }
}
