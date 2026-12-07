package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f1596c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, C0014a> f1597a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Boolean> f1598b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.a$a, reason: collision with other inner class name */
    public static class C0014a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<d.b, List<b>> f1599a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<b, d.b> f1600b;

        public C0014a(Map<b, d.b> map) {
            this.f1600b = map;
            for (Map.Entry<b, d.b> entry : map.entrySet()) {
                d.b value = entry.getValue();
                List<b> arrayList = this.f1599a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f1599a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        public static void a(List<b> list, g gVar, d.b bVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar2 = list.get(size);
                    Objects.requireNonNull(bVar2);
                    try {
                        int i3 = bVar2.f1601a;
                        if (i3 == 0) {
                            bVar2.f1602b.invoke(obj, new Object[0]);
                        } else if (i3 == 1) {
                            bVar2.f1602b.invoke(obj, gVar);
                        } else if (i3 == 2) {
                            bVar2.f1602b.invoke(obj, gVar, bVar);
                        }
                    } catch (IllegalAccessException e4) {
                        throw new RuntimeException(e4);
                    } catch (InvocationTargetException e5) {
                        throw new RuntimeException("Failed to call observer method", e5.getCause());
                    }
                }
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f1602b;

        public b(int i3, Method method) {
            this.f1601a = i3;
            this.f1602b = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1601a == bVar.f1601a && this.f1602b.getName().equals(bVar.f1602b.getName());
        }

        public int hashCode() {
            return this.f1602b.getName().hashCode() + (this.f1601a * 31);
        }
    }

    public final C0014a a(Class<?> cls, Method[] methodArr) {
        int i3;
        C0014a c0014aB;
        Class<?> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0014aB = b(superclass)) != null) {
            map.putAll(c0014aB.f1600b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, d.b> entry : b(cls2).f1600b.entrySet()) {
                c(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e4) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e4);
            }
        }
        boolean z3 = false;
        for (Method method : methodArr) {
            m mVar = (m) method.getAnnotation(m.class);
            if (mVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i3 = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(g.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i3 = 1;
                }
                d.b bVarValue = mVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(d.b.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (bVarValue != d.b.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i3 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                c(map, new b(i3, method), bVarValue, cls);
                z3 = true;
            }
        }
        C0014a c0014a = new C0014a(map);
        this.f1597a.put(cls, c0014a);
        this.f1598b.put(cls, Boolean.valueOf(z3));
        return c0014a;
    }

    public C0014a b(Class<?> cls) {
        C0014a c0014a = this.f1597a.get(cls);
        return c0014a != null ? c0014a : a(cls, null);
    }

    public final void c(Map<b, d.b> map, b bVar, d.b bVar2, Class<?> cls) {
        d.b bVar3 = map.get(bVar);
        if (bVar3 == null || bVar2 == bVar3) {
            if (bVar3 == null) {
                map.put(bVar, bVar2);
                return;
            }
            return;
        }
        Method method = bVar.f1602b;
        StringBuilder sbA = android.support.v4.media.b.a("Method ");
        sbA.append(method.getName());
        sbA.append(" in ");
        sbA.append(cls.getName());
        sbA.append(" already declared with different @OnLifecycleEvent value: previous value ");
        sbA.append(bVar3);
        sbA.append(", new value ");
        sbA.append(bVar2);
        throw new IllegalArgumentException(sbA.toString());
    }
}
