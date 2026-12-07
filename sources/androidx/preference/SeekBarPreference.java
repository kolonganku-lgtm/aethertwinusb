package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import x0.h;
import x0.i;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public SeekBar W;
    public TextView X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f1795a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public SeekBar.OnSeekBarChangeListener f1796b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public View.OnKeyListener f1797c0;

    public class a implements SeekBar.OnSeekBarChangeListener {
        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i3, boolean z3) {
            if (z3) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.f1795a0 || !seekBarPreference.V) {
                    seekBarPreference.S(seekBar);
                    return;
                }
            }
            SeekBarPreference seekBarPreference2 = SeekBarPreference.this;
            seekBarPreference2.T(i3 + seekBarPreference2.S);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.V = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.V = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.S != seekBarPreference.R) {
                seekBarPreference.S(seekBar);
            }
        }
    }

    public class b implements View.OnKeyListener {
        public b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i3, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.Y && (i3 == 21 || i3 == 22)) || i3 == 23 || i3 == 66) {
                return false;
            }
            SeekBar seekBar = seekBarPreference.W;
            if (seekBar != null) {
                return seekBar.onKeyDown(i3, keyEvent);
            }
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle, 0);
        this.f1796b0 = new a();
        this.f1797c0 = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4963k, R.attr.seekBarPreferenceStyle, 0);
        this.S = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i4 = this.S;
        i3 = i3 < i4 ? i4 : i3;
        if (i3 != this.T) {
            this.T = i3;
            o();
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i5 != this.U) {
            this.U = Math.min(this.T - this.S, Math.abs(i5));
            o();
        }
        this.Y = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.Z = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.f1795a0 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Parcelable A() {
        Parcelable parcelableA = super.A();
        if (this.f1786v) {
            return parcelableA;
        }
        c cVar = new c(parcelableA);
        cVar.f1800d = this.R;
        cVar.f1801e = this.S;
        cVar.f1802f = this.T;
        return cVar;
    }

    @Override // androidx.preference.Preference
    public void B(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        R(g(((Integer) obj).intValue()), true);
    }

    public final void R(int i3, boolean z3) {
        int i4 = this.S;
        if (i3 < i4) {
            i3 = i4;
        }
        int i5 = this.T;
        if (i3 > i5) {
            i3 = i5;
        }
        if (i3 != this.R) {
            this.R = i3;
            T(i3);
            E(i3);
            if (z3) {
                o();
            }
        }
    }

    public void S(SeekBar seekBar) {
        int progress = seekBar.getProgress() + this.S;
        if (progress != this.R) {
            if (a(Integer.valueOf(progress))) {
                R(progress, false);
            } else {
                seekBar.setProgress(this.R - this.S);
                T(this.R);
            }
        }
    }

    public void T(int i3) {
        TextView textView = this.X;
        if (textView != null) {
            textView.setText(String.valueOf(i3));
        }
    }

    @Override // androidx.preference.Preference
    public void t(h hVar) {
        super.t(hVar);
        hVar.f1937d.setOnKeyListener(this.f1797c0);
        this.W = (SeekBar) hVar.w(R.id.seekbar);
        TextView textView = (TextView) hVar.w(R.id.seekbar_value);
        this.X = textView;
        if (this.Z) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.X = null;
        }
        SeekBar seekBar = this.W;
        if (seekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.f1796b0);
        this.W.setMax(this.T - this.S);
        int i3 = this.U;
        if (i3 != 0) {
            this.W.setKeyProgressIncrement(i3);
        } else {
            this.U = this.W.getKeyProgressIncrement();
        }
        this.W.setProgress(this.R - this.S);
        T(this.R);
        this.W.setEnabled(n());
    }

    @Override // androidx.preference.Preference
    public Object x(TypedArray typedArray, int i3) {
        return Integer.valueOf(typedArray.getInt(i3, 0));
    }

    @Override // androidx.preference.Preference
    public void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(c.class)) {
            super.z(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.z(cVar.getSuperState());
        this.R = cVar.f1800d;
        this.S = cVar.f1801e;
        this.T = cVar.f1802f;
        o();
    }

    public static class c extends Preference.b {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1801e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1802f;

        public static class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public c[] newArray(int i3) {
                return new c[i3];
            }
        }

        public c(Parcel parcel) {
            super(parcel);
            this.f1800d = parcel.readInt();
            this.f1801e = parcel.readInt();
            this.f1802f = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f1800d);
            parcel.writeInt(this.f1801e);
            parcel.writeInt(this.f1802f);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
