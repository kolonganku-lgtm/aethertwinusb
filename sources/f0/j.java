package f0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o.f<String, Typeface> f3744a = new o.f<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f3745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f3746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o.h<String, ArrayList<h0.a<a>>> f3747d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new n("fonts-androidx", 10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f3745b = threadPoolExecutor;
        f3746c = new Object();
        f3747d = new o.h<>();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0035 A[EDGE_INSN: B:23:0x0035->B:28:0x003e BREAK  A[LOOP:0: B:19:0x002b->B:25:0x0039]] */
    public static a a(String str, Context context, e eVar, int i3) {
        int i4;
        Typeface typefaceA = f3744a.a(str);
        if (typefaceA != null) {
            return new a(typefaceA);
        }
        try {
            k kVarA = d.a(context, eVar, null);
            int i5 = kVarA.f3750a;
            int i6 = 1;
            if (i5 == 0) {
                l[] lVarArr = kVarA.f3751b;
                if (lVarArr == null || lVarArr.length == 0) {
                    i4 = i6;
                    break;
                }
                int length = lVarArr.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        i6 = 0;
                        i4 = i6;
                        break;
                    }
                    int i8 = lVarArr[i7].f3756e;
                    if (i8 != 0) {
                        if (i8 >= 0) {
                            i4 = i8;
                            break;
                        }
                        i4 = -3;
                        break;
                    }
                    i7++;
                }
            } else {
                if (i5 != 1) {
                    i4 = -3;
                    break;
                }
                i4 = -2;
            }
            if (i4 != 0) {
                return new a(i4);
            }
            Typeface typefaceB = b0.d.f2376a.b(context, null, kVarA.f3751b, i3);
            if (typefaceB == null) {
                return new a(-3);
            }
            f3744a.b(str, typefaceB);
            return new a(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Typeface f3748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3749b;

        public a(int i3) {
            this.f3748a = null;
            this.f3749b = i3;
        }

        @SuppressLint({"WrongConstant"})
        public a(Typeface typeface) {
            this.f3748a = typeface;
            this.f3749b = 0;
        }
    }
}
