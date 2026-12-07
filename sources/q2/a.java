package q2;

import g2.e;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: q2.a$a, reason: collision with other inner class name */
    public static final class C0073a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Method f4598a;

        /* JADX WARN: Code duplicated, block: B:13:0x003f  */
        static {
            Method method;
            boolean z3;
            Method[] methods = Throwable.class.getMethods();
            e.c(methods, "throwableMethods");
            int length = methods.length;
            int i3 = 0;
            while (true) {
                method = null;
                if (i3 >= length) {
                    break;
                }
                Method method2 = methods[i3];
                e.c(method2, "it");
                if (e.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    e.c(parameterTypes, "it.parameterTypes");
                    e.d(parameterTypes, "$this$singleOrNull");
                    z3 = e.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class);
                }
                if (z3) {
                    method = method2;
                    break;
                }
                i3++;
            }
            f4598a = method;
            for (Method method3 : methods) {
                e.c(method3, "it");
                if (e.a(method3.getName(), "getSuppressed")) {
                    return;
                }
            }
        }
    }
}
