package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;
import xyz.aethersx2.android.FileHelper;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f654a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f655b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f656c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Class<?> f657d;

    static {
        try {
            f657d = Class.forName("android.graphics.Insets");
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(Drawable drawable) {
        if (!(drawable instanceof DrawableContainer)) {
            if (drawable instanceof c0.b) {
                return a(((c0.b) drawable).a());
            }
            if (drawable instanceof g.a) {
                return a(((g.a) drawable).f3787d);
            }
            if (drawable instanceof ScaleDrawable) {
                return a(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
            return true;
        }
        for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
            if (!a(drawable2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Rect b(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29) {
            Insets opticalInsets = drawable.getOpticalInsets();
            Rect rect = new Rect();
            rect.left = opticalInsets.left;
            rect.right = opticalInsets.right;
            rect.top = opticalInsets.top;
            rect.bottom = opticalInsets.bottom;
            return rect;
        }
        if (f657d != null) {
            try {
                Drawable drawableA = c0.a.a(drawable);
                Object objInvoke = drawableA.getClass().getMethod("getOpticalInsets", new Class[0]).invoke(drawableA, new Object[0]);
                if (objInvoke != null) {
                    Rect rect2 = new Rect();
                    for (Field field : f657d.getFields()) {
                        String name = field.getName();
                        byte b4 = -1;
                        switch (name.hashCode()) {
                            case -1383228885:
                                if (name.equals("bottom")) {
                                    b4 = 3;
                                }
                                break;
                            case 115029:
                                if (name.equals("top")) {
                                    b4 = 1;
                                }
                                break;
                            case 3317767:
                                if (name.equals("left")) {
                                    b4 = 0;
                                }
                                break;
                            case 108511772:
                                if (name.equals("right")) {
                                    b4 = 2;
                                }
                                break;
                        }
                        if (b4 == 0) {
                            rect2.left = field.getInt(objInvoke);
                        } else if (b4 == 1) {
                            rect2.top = field.getInt(objInvoke);
                        } else if (b4 == 2) {
                            rect2.right = field.getInt(objInvoke);
                        } else if (b4 == 3) {
                            rect2.bottom = field.getInt(objInvoke);
                        }
                    }
                    return rect2;
                }
            } catch (Exception unused) {
                Log.e("DrawableUtils", "Couldn't obtain the optical insets. Ignoring.");
            }
        }
        return f656c;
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
