package b1;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f2457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f2458c;

    static {
        int i3 = Build.VERSION.SDK_INT;
        f2456a = true;
        f2457b = true;
        f2458c = i3 >= 28;
    }
}
