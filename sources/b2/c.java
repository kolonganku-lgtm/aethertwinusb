package b2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import xyz.aethersx2.custom.R;
import z1.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2510f;

    public c(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f2507c = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        int[] iArr = h1.a.f3933d;
        p.a(context, attributeSet, i3, i4);
        p.b(context, attributeSet, iArr, i3, i4, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, i4);
        this.f2505a = d2.c.c(context, typedArrayObtainStyledAttributes, 8, dimensionPixelSize);
        this.f2506b = Math.min(d2.c.c(context, typedArrayObtainStyledAttributes, 7, 0), this.f2505a / 2);
        this.f2509e = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.f2510f = typedArrayObtainStyledAttributes.getInt(1, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            this.f2507c = new int[]{u0.a.c(context, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            this.f2507c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            this.f2507c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f2508d = typedArrayObtainStyledAttributes.getColor(6, -1);
        } else {
            this.f2508d = this.f2507c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f4 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f2508d = u0.a.a(this.f2508d, (int) (f4 * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public abstract void a();
}
