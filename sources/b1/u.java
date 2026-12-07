package b1;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class u extends t {
    @Override // b1.q, b1.v
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // b1.s, b1.v
    public void d(View view, int i3, int i4, int i5, int i6) {
        view.setLeftTopRightBottom(i3, i4, i5, i6);
    }

    @Override // b1.q, b1.v
    public void e(View view, float f4) {
        view.setTransitionAlpha(f4);
    }

    @Override // b1.t, b1.v
    public void f(View view, int i3) {
        view.setTransitionVisibility(i3);
    }

    @Override // b1.r, b1.v
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // b1.r, b1.v
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
