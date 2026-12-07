package w1;

import android.content.Context;
import d2.b;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4921d;

    public a(Context context) {
        this.f4918a = b.b(context, R.attr.elevationOverlayEnabled, false);
        this.f4919b = u0.a.c(context, R.attr.elevationOverlayColor, 0);
        this.f4920c = u0.a.c(context, R.attr.colorSurface, 0);
        this.f4921d = context.getResources().getDisplayMetrics().density;
    }
}
