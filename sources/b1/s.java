package b1;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class s extends r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f2468f = true;

    @Override // b1.v
    @SuppressLint({"NewApi"})
    public void d(View view, int i3, int i4, int i5, int i6) {
        if (f2468f) {
            try {
                view.setLeftTopRightBottom(i3, i4, i5, i6);
            } catch (NoSuchMethodError unused) {
                f2468f = false;
            }
        }
    }
}
