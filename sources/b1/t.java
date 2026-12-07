package b1;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class t extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f2469g = true;

    @Override // b1.v
    @SuppressLint({"NewApi"})
    public void f(View view, int i3) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i3);
        } else if (f2469g) {
            try {
                view.setTransitionVisibility(i3);
            } catch (NoSuchMethodError unused) {
                f2469g = false;
            }
        }
    }
}
