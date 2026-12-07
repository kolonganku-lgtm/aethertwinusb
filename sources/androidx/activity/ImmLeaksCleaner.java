package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.g;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements androidx.lifecycle.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f93b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f94c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f95d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f96e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f97a;

    @Override // androidx.lifecycle.e
    public void g(g gVar, androidx.lifecycle.d.b bVar) {
        if (bVar != androidx.lifecycle.d.b.ON_DESTROY) {
            return;
        }
        if (f93b == 0) {
            try {
                f93b = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f95d = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f96e = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f94c = declaredField3;
                declaredField3.setAccessible(true);
                f93b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f93b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f97a.getSystemService("input_method");
            try {
                Object obj = f94c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f95d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f96e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        } catch (IllegalAccessException unused4) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
