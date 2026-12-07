package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import x0.h;
import x0.i;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public final a W;
    public CharSequence X;
    public CharSequence Y;

    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
            if (SwitchPreferenceCompat.this.a(Boolean.valueOf(z3))) {
                SwitchPreferenceCompat.this.R(z3);
            } else {
                compoundButton.setChecked(!z3);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.switchPreferenceCompatStyle, 0);
        this.W = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4965m, R.attr.switchPreferenceCompatStyle, 0);
        T(a0.d.d(typedArrayObtainStyledAttributes, 7, 0));
        String string = typedArrayObtainStyledAttributes.getString(6);
        S(string == null ? typedArrayObtainStyledAttributes.getString(1) : string);
        String string2 = typedArrayObtainStyledAttributes.getString(9);
        this.X = string2 == null ? typedArrayObtainStyledAttributes.getString(3) : string2;
        o();
        String string3 = typedArrayObtainStyledAttributes.getString(8);
        this.Y = string3 == null ? typedArrayObtainStyledAttributes.getString(4) : string3;
        o();
        this.V = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void C(View view) {
        super.C(view);
        if (((AccessibilityManager) this.f1768d.getSystemService("accessibility")).isEnabled()) {
            W(view.findViewById(R.id.switchWidget));
            U(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W(View view) {
        boolean z3 = view instanceof SwitchCompat;
        if (z3) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.R);
        }
        if (z3) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.X);
            switchCompat.setTextOff(this.Y);
            switchCompat.setOnCheckedChangeListener(this.W);
        }
    }

    @Override // androidx.preference.Preference
    public void t(h hVar) {
        super.t(hVar);
        W(hVar.w(R.id.switchWidget));
        V(hVar);
    }
}
