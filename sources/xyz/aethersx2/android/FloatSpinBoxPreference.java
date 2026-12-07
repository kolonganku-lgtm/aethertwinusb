package xyz.aethersx2.android;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.preference.Preference;
import e3.c1;
import e3.n;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class FloatSpinBoxPreference extends Preference {
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public boolean W;
    public String X;
    public TextView Y;
    public CheckBox Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ImageButton f5013a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ImageButton f5014b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Float f5015c0;

    public class a implements g.c, g.b, g.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5016a;

        public a(float f4) {
            this.f5016a = f4;
        }

        @Override // xyz.aethersx2.android.g.b
        public void a(View view) {
            d();
        }

        @Override // xyz.aethersx2.android.g.d
        public void b(View view) {
            FloatSpinBoxPreference floatSpinBoxPreference = FloatSpinBoxPreference.this;
            floatSpinBoxPreference.D(floatSpinBoxPreference.f5015c0.floatValue());
        }

        @Override // xyz.aethersx2.android.g.c
        public void c(View view) {
            d();
        }

        /* JADX WARN: Code duplicated, block: B:4:0x0016 A[PHI: r0
          0x0016: PHI (r0v7 float) = (r0v3 float), (r0v4 float) binds: [B:3:0x0014, B:6:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
        public final void d() {
            float fFloatValue = FloatSpinBoxPreference.this.f5015c0.floatValue();
            FloatSpinBoxPreference floatSpinBoxPreference = FloatSpinBoxPreference.this;
            float f4 = (floatSpinBoxPreference.T * this.f5016a) + fFloatValue;
            float f5 = floatSpinBoxPreference.R;
            if (f4 < f5) {
                f4 = f5;
            } else {
                f5 = floatSpinBoxPreference.S;
                if (f4 > f5) {
                    f4 = f5;
                }
            }
            floatSpinBoxPreference.f5015c0 = Float.valueOf(f4);
            FloatSpinBoxPreference.this.R();
        }
    }

    public FloatSpinBoxPreference(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.R = 0.0f;
        this.S = 1.0f;
        this.T = 0.1f;
        this.U = 0.0f;
        this.V = 1.0f;
        this.W = false;
        this.X = "%.1f";
        this.f5015c0 = Float.valueOf(0.0f);
        this.J = R.layout.layout_float_spin_box_preference;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c1.f3564b, i3, i4);
        this.R = typedArrayObtainStyledAttributes.getFloat(3, this.R);
        this.S = typedArrayObtainStyledAttributes.getFloat(2, this.S);
        float f4 = typedArrayObtainStyledAttributes.getFloat(1, this.T);
        this.T = f4;
        this.V = typedArrayObtainStyledAttributes.getFloat(4, f4);
        this.W = typedArrayObtainStyledAttributes.getBoolean(5, this.W);
        String string = typedArrayObtainStyledAttributes.getString(0);
        if (string != null) {
            this.X = string;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void B(Object obj) {
        boolean z3 = obj instanceof Float;
        float fFloatValue = z3 ? ((Float) obj).floatValue() : this.U;
        this.U = fFloatValue;
        if (!this.W) {
            if (z3) {
                fFloatValue = ((Float) obj).floatValue();
            }
            this.f5015c0 = Float.valueOf(f(fFloatValue));
        } else {
            if (!P()) {
                this.f5015c0 = null;
                return;
            }
            try {
                x0.e eVarJ = j();
                if (eVarJ != null) {
                    float fA = eVarJ.a(this.f1779o, Float.MAX_VALUE);
                    this.f5015c0 = fA == Float.MAX_VALUE ? null : Float.valueOf(fA);
                } else {
                    float f4 = this.f1769e.getSharedPreferences().getFloat(this.f1779o, Float.MAX_VALUE);
                    this.f5015c0 = f4 == Float.MAX_VALUE ? null : Float.valueOf(f4);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
                this.f5015c0 = null;
            }
        }
    }

    public final void R() {
        Float f4 = this.f5015c0;
        if (f4 != null) {
            this.Y.setText(String.format(this.X, Float.valueOf(f4.floatValue() * this.V)));
            this.f5013a0.setEnabled(n());
            this.f5014b0.setEnabled(n());
            this.Y.setEnabled(n());
            return;
        }
        this.Y.setText(R.string.game_setting_follow_default);
        this.f5013a0.setEnabled(false);
        this.f5014b0.setEnabled(false);
        this.Y.setEnabled(false);
    }

    @Override // androidx.preference.Preference
    public void t(x0.h hVar) {
        super.t(hVar);
        hVar.f1937d.setClickable(false);
        CheckBox checkBox = (CheckBox) hVar.w(R.id.checkbox);
        this.Z = checkBox;
        if (checkBox != null) {
            if (this.W) {
                checkBox.setChecked(this.f5015c0 != null);
                this.Z.setOnClickListener(new n(this));
                this.Z.setEnabled(n());
            } else {
                checkBox.setVisibility(8);
            }
        }
        ImageButton imageButton = (ImageButton) hVar.w(R.id.increase);
        this.f5013a0 = imageButton;
        if (imageButton != null) {
            a aVar = new a(1.0f);
            imageButton.setOnTouchListener(new g(1000, 100, aVar, aVar, aVar));
            this.f5013a0.setEnabled(n());
        }
        ImageButton imageButton2 = (ImageButton) hVar.w(R.id.decrease);
        this.f5014b0 = imageButton2;
        if (imageButton2 != null) {
            a aVar2 = new a(-1.0f);
            imageButton2.setOnTouchListener(new g(1000, 100, aVar2, aVar2, aVar2));
            this.f5014b0.setEnabled(n());
        }
        TextView textView = (TextView) hVar.w(R.id.value);
        this.Y = textView;
        if (textView != null) {
            textView.setEnabled(n());
            R();
        }
    }

    @Override // androidx.preference.Preference
    public void v(Preference preference, boolean z3) {
        super.v(preference, z3);
        ImageButton imageButton = this.f5013a0;
        if (imageButton != null) {
            imageButton.setEnabled(n());
        }
        ImageButton imageButton2 = this.f5014b0;
        if (imageButton2 != null) {
            imageButton2.setEnabled(n());
        }
        CheckBox checkBox = this.Z;
        if (checkBox != null) {
            checkBox.setEnabled(n());
        }
        TextView textView = this.Y;
        if (textView != null) {
            textView.setEnabled(n());
        }
    }

    @Override // androidx.preference.Preference
    public Object x(TypedArray typedArray, int i3) {
        float f4 = typedArray.getFloat(i3, this.U);
        this.U = f4;
        return Float.valueOf(f4);
    }

    public FloatSpinBoxPreference(Context context, AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, 0);
    }

    public FloatSpinBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.dropdownPreferenceStyle);
    }

    public FloatSpinBoxPreference(Context context) {
        this(context, null);
    }
}
