package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public class y0 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f874a = new Object();

    public static Context a(Context context) {
        if (!(context instanceof y0) && !(context.getResources() instanceof a1)) {
            context.getResources();
            int i3 = e1.f651a;
        }
        return context;
    }
}
