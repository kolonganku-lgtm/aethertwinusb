package q2;

import g2.e;
import x2.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4599a;

    /* JADX WARN: Code duplicated, block: B:42:0x0158  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        a aVar;
        Object objNewInstance;
        String property = System.getProperty("java.specification.version");
        int i3 = 65542;
        if (property != null) {
            int iW = d.w(property, '.', 0, false, 6);
            try {
                if (iW < 0) {
                    i3 = Integer.parseInt(property) * 65536;
                } else {
                    int i4 = iW + 1;
                    int iW2 = d.w(property, '.', i4, false, 4);
                    if (iW2 < 0) {
                        iW2 = property.length();
                    }
                    String strSubstring = property.substring(0, iW);
                    e.c(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    String strSubstring2 = property.substring(i4, iW2);
                    e.c(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    i3 = (Integer.parseInt(strSubstring) * 65536) + Integer.parseInt(strSubstring2);
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i3 >= 65544) {
            try {
                Object objNewInstance2 = Class.forName("kotlin.internal.jdk8.JDK8PlatformImplementations").newInstance();
                e.c(objNewInstance2, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    try {
                        aVar = (a) objNewInstance2;
                    } catch (ClassCastException e4) {
                        Throwable thInitCause = new ClassCastException("Instance classloader: " + objNewInstance2.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e4);
                        e.c(thInitCause, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                        throw thInitCause;
                    }
                } catch (ClassNotFoundException unused2) {
                    if (i3 >= 65543) {
                        try {
                            try {
                                objNewInstance = Class.forName("kotlin.internal.jdk7.JDK7PlatformImplementations").newInstance();
                                e.c(objNewInstance, "Class.forName(\"kotlin.in…entations\").newInstance()");
                                try {
                                    aVar = (a) objNewInstance;
                                } catch (ClassCastException e5) {
                                    Throwable thInitCause2 = new ClassCastException("Instance classloader: " + objNewInstance.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e5);
                                    e.c(thInitCause2, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                                    throw thInitCause2;
                                }
                            } catch (ClassNotFoundException unused3) {
                                aVar = new a();
                            }
                        } catch (ClassNotFoundException unused4) {
                            Object objNewInstance3 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                            e.c(objNewInstance3, "Class.forName(\"kotlin.in…entations\").newInstance()");
                            try {
                                aVar = (a) objNewInstance3;
                            } catch (ClassCastException e6) {
                                Throwable thInitCause3 = new ClassCastException("Instance classloader: " + objNewInstance3.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e6);
                                e.c(thInitCause3, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                                throw thInitCause3;
                            }
                        }
                    } else {
                        aVar = new a();
                    }
                }
            } catch (ClassNotFoundException unused5) {
                Object objNewInstance4 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                e.c(objNewInstance4, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    aVar = (a) objNewInstance4;
                } catch (ClassCastException e7) {
                    Throwable thInitCause4 = new ClassCastException("Instance classloader: " + objNewInstance4.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e7);
                    e.c(thInitCause4, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw thInitCause4;
                }
            }
        } else if (i3 >= 65543) {
            objNewInstance = Class.forName("kotlin.internal.jdk7.JDK7PlatformImplementations").newInstance();
            e.c(objNewInstance, "Class.forName(\"kotlin.in…entations\").newInstance()");
            aVar = (a) objNewInstance;
        } else {
            aVar = new a();
        }
        f4599a = aVar;
    }
}
