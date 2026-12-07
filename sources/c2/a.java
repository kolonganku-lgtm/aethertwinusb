package c2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.r;
import d2.c;
import z1.p;

/* JADX INFO: loaded from: classes.dex */
public class a extends r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[][] f2608i = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2610h;

    public a(Context context, AttributeSet attributeSet) {
        super(l2.a.a(context, attributeSet, xyz.aethersx2.custom.R.attr.radioButtonStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, xyz.aethersx2.custom.R.attr.radioButtonStyle);
        Context context2 = getContext();
        TypedArray typedArrayD = p.d(context2, attributeSet, h1.a.f3951v, xyz.aethersx2.custom.R.attr.radioButtonStyle, xyz.aethersx2.custom.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayD.hasValue(0)) {
            setButtonTintList(c.a(context2, typedArrayD, 0));
        }
        this.f2610h = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2609g == null) {
            int iD = u0.a.d(this, xyz.aethersx2.custom.R.attr.colorControlActivated);
            int iD2 = u0.a.d(this, xyz.aethersx2.custom.R.attr.colorOnSurface);
            int iD3 = u0.a.d(this, xyz.aethersx2.custom.R.attr.colorSurface);
            int[][] iArr = f2608i;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = u0.a.e(iD3, iD, 1.0f);
            iArr2[1] = u0.a.e(iD3, iD2, 0.54f);
            iArr2[2] = u0.a.e(iD3, iD2, 0.38f);
            iArr2[3] = u0.a.e(iD3, iD2, 0.38f);
            this.f2609g = new ColorStateList(iArr, iArr2);
        }
        return this.f2609g;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2610h && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z3) {
        this.f2610h = z3;
        if (z3) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
