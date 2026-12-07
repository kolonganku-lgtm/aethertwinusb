package b1;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class q extends v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f2465c = true;

    @Override // b1.v
    public void a(View view) {
    }

    @Override // b1.v
    @SuppressLint({"NewApi"})
    public float b(View view) {
        if (f2465c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f2465c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // b1.v
    public void c(View view) {
    }

    @Override // b1.v
    @SuppressLint({"NewApi"})
    public void e(View view, float f4) {
        if (f2465c) {
            try {
                view.setTransitionAlpha(f4);
                return;
            } catch (NoSuchMethodError unused) {
                f2465c = false;
            }
        }
        view.setAlpha(f4);
    }
}
