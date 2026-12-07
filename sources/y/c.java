package y;

import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5240e;

    public c(Object obj, Object obj2) {
        this.f5239d = obj;
        this.f5240e = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Method method = b.f5225d;
            if (method != null) {
                method.invoke(this.f5239d, this.f5240e, Boolean.FALSE, "AppCompat recreation");
            } else {
                b.f5226e.invoke(this.f5239d, this.f5240e, Boolean.FALSE);
            }
        } catch (RuntimeException e4) {
            if (e4.getClass() == RuntimeException.class && e4.getMessage() != null && e4.getMessage().startsWith("Unable to stop")) {
                throw e4;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
