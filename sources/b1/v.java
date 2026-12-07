package b1;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f2470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2471b;

    public void a(View view) {
        throw null;
    }

    public float b(View view) {
        throw null;
    }

    public void c(View view) {
        throw null;
    }

    public void d(View view, int i3, int i4, int i5, int i6) {
        throw null;
    }

    public void e(View view, float f4) {
        throw null;
    }

    public void f(View view, int i3) {
        if (!f2471b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f2470a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f2471b = true;
        }
        Field field = f2470a;
        if (field != null) {
            try {
                f2470a.setInt(view, i3 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void g(View view, Matrix matrix) {
        throw null;
    }

    public void h(View view, Matrix matrix) {
        throw null;
    }
}
