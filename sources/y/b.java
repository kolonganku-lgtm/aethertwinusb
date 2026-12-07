package y;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f5222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f5223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f5224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f5225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f5226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f5227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f5228g = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c f5229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f5230e;

        public a(c cVar, Object obj) {
            this.f5229d = cVar;
            this.f5230e = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5229d.f5233a = this.f5230e;
        }
    }

    /* JADX INFO: renamed from: y.b$b, reason: collision with other inner class name */
    public class RunnableC0085b implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Application f5231d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ c f5232e;

        public RunnableC0085b(Application application, c cVar) {
            this.f5231d = application;
            this.f5232e = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5231d.unregisterActivityLifecycleCallbacks(this.f5232e);
        }
    }

    public static final class c implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f5233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Activity f5234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5236d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f5237e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f5238f = false;

        public c(Activity activity) {
            this.f5234b = activity;
            this.f5235c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f5234b == activity) {
                this.f5234b = null;
                this.f5237e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f5237e || this.f5238f || this.f5236d) {
                return;
            }
            Object obj = this.f5233a;
            int i3 = this.f5235c;
            boolean z3 = false;
            try {
                Object obj2 = b.f5224c.get(activity);
                if (obj2 == obj && activity.hashCode() == i3) {
                    b.f5228g.postAtFrontOfQueue(new y.c(b.f5223b.get(activity), obj2));
                    z3 = true;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
            if (z3) {
                this.f5238f = true;
                this.f5233a = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f5234b == activity) {
                this.f5236d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f5222a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f5223b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f5224c = declaredField2;
        Class<?> cls2 = f5222a;
        if (cls2 == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls2.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
        }
        f5225d = declaredMethod;
        Class<?> cls3 = f5222a;
        if (cls3 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls3.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
                declaredMethod2 = null;
            }
        }
        f5226e = declaredMethod2;
        Class<?> cls4 = f5222a;
        if (a() && cls4 != null) {
            try {
                Class<?> cls5 = Boolean.TYPE;
                Method declaredMethod3 = cls4.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls5, Configuration.class, Configuration.class, cls5, cls5);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f5227f = method;
    }

    public static boolean a() {
        int i3 = Build.VERSION.SDK_INT;
        return i3 == 26 || i3 == 27;
    }

    public static boolean b(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (a() && f5227f == null) {
            return false;
        }
        if (f5226e == null && f5225d == null) {
            return false;
        }
        try {
            Object obj2 = f5224c.get(activity);
            if (obj2 == null || (obj = f5223b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            c cVar = new c(activity);
            application.registerActivityLifecycleCallbacks(cVar);
            f5228g.post(new a(cVar, obj2));
            try {
                if (a()) {
                    Method method = f5227f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f5228g.post(new RunnableC0085b(application, cVar));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
