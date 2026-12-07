package b1;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class r extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f2466d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f2467e = true;

    @Override // b1.v
    @SuppressLint({"NewApi"})
    public void g(View view, Matrix matrix) {
        if (f2466d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f2466d = false;
            }
        }
    }

    @Override // b1.v
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (f2467e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f2467e = false;
            }
        }
    }
}
