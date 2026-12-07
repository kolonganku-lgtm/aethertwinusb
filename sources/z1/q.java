package z1;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class q {
    public static final void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        g2.e.d(th2, "exception");
        if (th != th2) {
            Objects.requireNonNull(q2.b.f4599a);
            Method method = q2.a.C0073a.f4598a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final int b(int i3) {
        if (2 <= i3 && 36 >= i3) {
            return i3;
        }
        throw new IllegalArgumentException("radix " + i3 + " was not in valid range " + new u2.c(2, 36));
    }

    public static u.d c(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? new g2.h() : new g2.d();
        }
        return new g2.h();
    }

    public static g2.e d() {
        return new g2.e(0);
    }

    public static final Object e(Throwable th) {
        return new n2.a.C0066a(th);
    }

    public static float f(float f4, float f5, float f6, float f7) {
        return (float) Math.hypot(f6 - f4, f7 - f5);
    }

    public static final boolean g(char c4, char c5, boolean z3) {
        if (c4 == c5) {
            return true;
        }
        if (z3) {
            return Character.toUpperCase(c4) == Character.toUpperCase(c5) || Character.toLowerCase(c4) == Character.toLowerCase(c5);
        }
        return false;
    }

    public static <T> T h(Class<T> cls) {
        try {
            return cls.cast(i(cls).newInstance());
        } catch (Exception e4) {
            StringBuilder sbA = android.support.v4.media.b.a("Provider ");
            sbA.append(cls.getName());
            sbA.append(" could not be instantiated: ");
            sbA.append(e4);
            throw ((IllegalArgumentException) new IllegalArgumentException(sbA.toString()).initCause(e4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Class, java.lang.Class<T>] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Class<? extends T>] */
    public static <T> Class<? extends T> i(Class<T> cls) {
        String property;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        String name = cls.getName();
        String str = null;
        try {
            property = System.getProperty(name);
            if (property == null) {
                property = null;
            }
        } catch (SecurityException unused) {
        }
        if (property == null) {
            String strA = i.f.a("META-INF/services/", name);
            try {
                ClassLoader contextClassLoader2 = Thread.currentThread().getContextClassLoader();
                InputStream systemResourceAsStream = contextClassLoader2 == null ? ClassLoader.getSystemResourceAsStream(strA) : contextClassLoader2.getResourceAsStream(strA);
                if (systemResourceAsStream != null) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(systemResourceAsStream, "UTF-8"));
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    if (line != null) {
                        String strTrim = line.trim();
                        if (strTrim.length() != 0) {
                            str = strTrim.split("\\s|#")[0];
                        }
                    }
                }
            } catch (Exception unused2) {
            }
            property = str;
        }
        if (property != null) {
            try {
                cls = contextClassLoader == null ? (Class<? extends T>) Class.forName(property) : contextClassLoader.loadClass(property);
            } catch (ClassNotFoundException e4) {
                throw ((IllegalArgumentException) new IllegalArgumentException(b0.c.a("Provider ", property, " not found")).initCause(e4));
            }
        }
        return (Class<? extends T>) cls;
    }

    public static final String j(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String k(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static TextView l(Toolbar toolbar, CharSequence charSequence) {
        for (int i3 = 0; i3 < toolbar.getChildCount(); i3++) {
            View childAt = toolbar.getChildAt(i3);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    return textView;
                }
            }
        }
        return null;
    }

    public static float m(float f4, float f5, float f6) {
        return (f6 * f5) + ((1.0f - f6) * f4);
    }

    public static final int n(int i3, int i4) {
        int i5 = i3 % i4;
        return i5 >= 0 ? i5 : i5 + i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> o(List<? extends T> list) {
        int size = list.size();
        if (size == 0) {
            return o2.c.f4520d;
        }
        if (size != 1) {
            return list;
        }
        List<T> listSingletonList = Collections.singletonList(list.get(0));
        g2.e.c(listSingletonList, "java.util.Collections.singletonList(element)");
        return listSingletonList;
    }

    public static void p(View view, float f4) {
        Drawable background = view.getBackground();
        if (background instanceof g2.f) {
            g2.f fVar = (g2.f) background;
            g2.f.b bVar = fVar.f3819d;
            if (bVar.f3856o != f4) {
                bVar.f3856o = f4;
                fVar.w();
            }
        }
    }

    public static void q(View view, g2.f fVar) {
        w1.a aVar = fVar.f3819d.f3843b;
        if (aVar != null && aVar.f4918a) {
            float elevation = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                WeakHashMap<View, i0.r> weakHashMap = i0.o.f4062a;
                elevation += ((View) parent).getElevation();
            }
            g2.f.b bVar = fVar.f3819d;
            if (bVar.f3855n != elevation) {
                bVar.f3855n = elevation;
                fVar.w();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0078 A[PHI: r16
      0x0078: PHI (r16v2 long) = (r16v1 long), (r16v3 long) binds: [B:30:0x006a, B:34:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0083 A[LOOP:0: B:25:0x0056->B:39:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x0081 A[SYNTHETIC] */
    public static final long r(String str, long j3, long j4, long j5) {
        Long lValueOf;
        byte b4;
        long j6;
        long j7;
        String strS = s(str);
        if (strS == null) {
            return j3;
        }
        g2.e.d(strS, "$this$toLongOrNull");
        g2.e.d(strS, "$this$toLongOrNull");
        b(10);
        int length = strS.length();
        if (length != 0) {
            int i3 = 0;
            char cCharAt = strS.charAt(0);
            boolean z3 = true;
            if (cCharAt < '0') {
                b4 = -1;
            } else {
                b4 = cCharAt == '0' ? (byte) 0 : (byte) 1;
            }
            long j8 = -9223372036854775807L;
            if (b4 < 0) {
                if (length != 1) {
                    if (cCharAt == '-') {
                        j8 = Long.MIN_VALUE;
                        i3 = 1;
                    } else if (cCharAt == '+') {
                        z3 = false;
                        i3 = 1;
                    }
                }
                lValueOf = null;
                break;
            }
            z3 = false;
            long j9 = 0;
            long j10 = -256204778801521550L;
            while (true) {
                if (i3 >= length) {
                    if (!z3) {
                        j9 = -j9;
                    }
                    lValueOf = Long.valueOf(j9);
                    break;
                }
                int iDigit = Character.digit((int) strS.charAt(i3), 10);
                if (iDigit >= 0) {
                    if (j9 >= j10) {
                        j6 = j9 * ((long) 10);
                        j7 = iDigit;
                        if (j6 < j8 + j7) {
                            j9 = j6 - j7;
                            i3++;
                        }
                    } else if (j10 == -256204778801521550L) {
                        j10 = j8 / ((long) 10);
                        if (j9 >= j10) {
                            j6 = j9 * ((long) 10);
                            j7 = iDigit;
                            if (j6 < j8 + j7) {
                                j9 = j6 - j7;
                                i3++;
                            }
                        }
                    }
                }
                lValueOf = null;
                break;
            }
        }
        lValueOf = null;
        break;
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strS + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j4 <= jLongValue && j5 >= jLongValue) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j4 + ".." + j5 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final String s(String str) {
        int i3 = a3.f.f38a;
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static int t(String str, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            i4 = 1;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return (int) r(str, i3, i4, i5);
    }

    public static /* synthetic */ long u(String str, long j3, long j4, long j5, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            j4 = 1;
        }
        long j6 = j4;
        if ((i3 & 8) != 0) {
            j5 = Long.MAX_VALUE;
        }
        return r(str, j3, j6, j5);
    }
}
