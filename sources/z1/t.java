package z1;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import java.util.WeakHashMap;
import xyz.aethersx2.android.FileHelper;

/* JADX INFO: loaded from: classes.dex */
public class t {

    public interface a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5420d;

        public b(int i3, int i4, int i5, int i6) {
            this.f5417a = i3;
            this.f5418b = i4;
            this.f5419c = i5;
            this.f5420d = i6;
        }
    }

    public static float a(Context context, int i3) {
        return TypedValue.applyDimension(1, i3, context.getResources().getDisplayMetrics());
    }

    public static boolean b(View view) {
        WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
        return view.getLayoutDirection() == 1;
    }

    public static PorterDuff.Mode c(int i3, PorterDuff.Mode mode) {
        if (i3 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i3 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i3 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i3) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
