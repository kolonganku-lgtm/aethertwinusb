package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<Class<?>, Integer> f1621a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map<Class<?>, List<Constructor<? extends c>>> f1622b = new HashMap();

    public static c a(Constructor<? extends c> constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException(e4);
        } catch (InstantiationException e5) {
            throw new RuntimeException(e5);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    public static String b(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:65:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    /* JADX WARN: Code duplicated, block: B:71:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0125  */
    /* JADX WARN: Code duplicated, block: B:86:0x012e A[EDGE_INSN: B:86:0x012e->B:77:0x012e BREAK  A[LOOP:0: B:59:0x00f3->B:74:0x0120], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0120 A[SYNTHETIC] */
    public static int c(Class<?> cls) {
        Constructor<?> declaredConstructor;
        boolean zBooleanValue;
        Class<?>[] interfaces;
        int length;
        int i3;
        Class<?> cls2;
        boolean z3;
        Integer num = (Integer) ((HashMap) f1621a).get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i4 = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r4 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r4 != null ? r4.getName() : "";
                if (!name.isEmpty()) {
                    canonicalName = canonicalName.substring(name.length() + 1);
                }
                String strB = b(canonicalName);
                if (!name.isEmpty()) {
                    strB = name + "." + strB;
                }
                declaredConstructor = Class.forName(strB).getDeclaredConstructor(cls);
                if (!declaredConstructor.isAccessible()) {
                    declaredConstructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                declaredConstructor = null;
            } catch (NoSuchMethodException e4) {
                throw new RuntimeException(e4);
            }
            if (declaredConstructor == null) {
                a aVar = a.f1596c;
                Boolean bool = aVar.f1598b.get(cls);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length2 = declaredMethods.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length2) {
                                aVar.f1598b.put(cls, Boolean.FALSE);
                                zBooleanValue = false;
                                break;
                            }
                            if (((m) declaredMethods[i5].getAnnotation(m.class)) != null) {
                                aVar.a(cls, declaredMethods);
                                zBooleanValue = true;
                                break;
                            }
                            i5++;
                        }
                    } catch (NoClassDefFoundError e5) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e5);
                    }
                }
                if (!zBooleanValue) {
                    Class<? super Object> superclass = cls.getSuperclass();
                    if (!(superclass != null && f.class.isAssignableFrom(superclass))) {
                        interfaces = cls.getInterfaces();
                        length = interfaces.length;
                        i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                if (arrayList != null) {
                                    break;
                                }
                                ((HashMap) f1622b).put(cls, arrayList);
                            } else {
                                cls2 = interfaces[i3];
                                if (cls2 == null && f.class.isAssignableFrom(cls2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    if (c(cls2) == 1) {
                                        break;
                                    }
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.addAll((Collection) ((HashMap) f1622b).get(cls2));
                                }
                                i3++;
                            }
                        }
                    } else if (c(superclass) != 1) {
                        arrayList = new ArrayList((Collection) ((HashMap) f1622b).get(superclass));
                        interfaces = cls.getInterfaces();
                        length = interfaces.length;
                        i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                if (arrayList != null) {
                                    break;
                                }
                                ((HashMap) f1622b).put(cls, arrayList);
                            } else {
                                cls2 = interfaces[i3];
                                if (cls2 == null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    if (c(cls2) == 1) {
                                        break;
                                        break;
                                    }
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.addAll((Collection) ((HashMap) f1622b).get(cls2));
                                }
                                i3++;
                            }
                        }
                    }
                }
            } else {
                ((HashMap) f1622b).put(cls, Collections.singletonList(declaredConstructor));
            }
            i4 = 2;
            break;
        }
        ((HashMap) f1621a).put(cls, Integer.valueOf(i4));
        return i4;
    }
}
