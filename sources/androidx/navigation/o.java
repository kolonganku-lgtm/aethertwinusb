package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class o<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o<Integer> f1733b = new c(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o<Integer> f1734c = new d(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o<int[]> f1735d = new e(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o<Long> f1736e = new f(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o<long[]> f1737f = new g(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o<Float> f1738g = new h(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o<float[]> f1739h = new i(true);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o<Boolean> f1740i = new j(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final o<boolean[]> f1741j = new k(true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o<String> f1742k = new a(true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final o<String[]> f1743l = new b(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1744a;

    public class a extends o<String> {
        public a(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public String a(Bundle bundle, String str) {
            return (String) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "string";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public String e(String str) {
            return str;
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, String str2) {
            bundle.putString(str, str2);
        }
    }

    public class b extends o<String[]> {
        public b(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public String[] a(Bundle bundle, String str) {
            return (String[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "string[]";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public String[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, String[] strArr) {
            bundle.putStringArray(str, strArr);
        }
    }

    public class c extends o<Integer> {
        public c(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public Integer a(Bundle bundle, String str) {
            return (Integer) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "integer";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public Integer e(String str) {
            return str.startsWith("0x") ? Integer.valueOf(Integer.parseInt(str.substring(2), 16)) : Integer.valueOf(Integer.parseInt(str));
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, Integer num) {
            bundle.putInt(str, num.intValue());
        }
    }

    public class d extends o<Integer> {
        public d(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public Integer a(Bundle bundle, String str) {
            return (Integer) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "reference";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public Integer e(String str) {
            return str.startsWith("0x") ? Integer.valueOf(Integer.parseInt(str.substring(2), 16)) : Integer.valueOf(Integer.parseInt(str));
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, Integer num) {
            bundle.putInt(str, num.intValue());
        }
    }

    public class e extends o<int[]> {
        public e(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public int[] a(Bundle bundle, String str) {
            return (int[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "integer[]";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public int[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, int[] iArr) {
            bundle.putIntArray(str, iArr);
        }
    }

    public class f extends o<Long> {
        public f(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public Long a(Bundle bundle, String str) {
            return (Long) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "long";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public Long e(String str) {
            if (str.endsWith("L")) {
                str = str.substring(0, str.length() - 1);
            }
            return str.startsWith("0x") ? Long.valueOf(Long.parseLong(str.substring(2), 16)) : Long.valueOf(Long.parseLong(str));
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, Long l3) {
            bundle.putLong(str, l3.longValue());
        }
    }

    public class g extends o<long[]> {
        public g(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public long[] a(Bundle bundle, String str) {
            return (long[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "long[]";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public long[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, long[] jArr) {
            bundle.putLongArray(str, jArr);
        }
    }

    public class h extends o<Float> {
        public h(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public Float a(Bundle bundle, String str) {
            return (Float) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "float";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public Float e(String str) {
            return Float.valueOf(Float.parseFloat(str));
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, Float f4) {
            bundle.putFloat(str, f4.floatValue());
        }
    }

    public class i extends o<float[]> {
        public i(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public float[] a(Bundle bundle, String str) {
            return (float[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "float[]";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public float[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, float[] fArr) {
            bundle.putFloatArray(str, fArr);
        }
    }

    public class j extends o<Boolean> {
        public j(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public Boolean a(Bundle bundle, String str) {
            return (Boolean) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "boolean";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public Boolean e(String str) {
            if ("true".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equals(str)) {
                return Boolean.FALSE;
            }
            throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, Boolean bool) {
            bundle.putBoolean(str, bool.booleanValue());
        }
    }

    public class k extends o<boolean[]> {
        public k(boolean z3) {
            super(z3);
        }

        @Override // androidx.navigation.o
        public boolean[] a(Bundle bundle, String str) {
            return (boolean[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return "boolean[]";
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public boolean[] e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, boolean[] zArr) {
            bundle.putBooleanArray(str, zArr);
        }
    }

    public static final class l<D extends Enum> extends p<D> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final Class<D> f1745n;

        public l(Class<D> cls) {
            super(false, cls);
            if (cls.isEnum()) {
                this.f1745n = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " is not an Enum type.");
        }

        @Override // androidx.navigation.o.p, androidx.navigation.o
        public String b() {
            return this.f1745n.getName();
        }

        @Override // androidx.navigation.o.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public D e(String str) {
            for (D d4 : this.f1745n.getEnumConstants()) {
                if (d4.name().equals(str)) {
                    return d4;
                }
            }
            StringBuilder sbA = androidx.activity.result.d.a("Enum value ", str, " not found for type ");
            sbA.append(this.f1745n.getName());
            sbA.append(".");
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    public static final class m<D extends Parcelable> extends o<D[]> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Class<D[]> f1746m;

        public m(Class<D> cls) {
            super(true);
            if (!Parcelable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Parcelable.");
            }
            try {
                this.f1746m = (Class<D[]>) Class.forName("[L" + cls.getName() + ";");
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException(e4);
            }
        }

        @Override // androidx.navigation.o
        public Object a(Bundle bundle, String str) {
            return (Parcelable[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return this.f1746m.getName();
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public Object e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, Object obj) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            this.f1746m.cast(parcelableArr);
            bundle.putParcelableArray(str, parcelableArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || m.class != obj.getClass()) {
                return false;
            }
            return this.f1746m.equals(((m) obj).f1746m);
        }

        public int hashCode() {
            return this.f1746m.hashCode();
        }
    }

    public static final class n<D> extends o<D> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Class<D> f1747m;

        public n(Class<D> cls) {
            super(true);
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.f1747m = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " does not implement Parcelable or Serializable.");
        }

        @Override // androidx.navigation.o
        public D a(Bundle bundle, String str) {
            return (D) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return this.f1747m.getName();
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public D e(String str) {
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, D d4) {
            this.f1747m.cast(d4);
            if (d4 == null || (d4 instanceof Parcelable)) {
                bundle.putParcelable(str, (Parcelable) d4);
            } else if (d4 instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) d4);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || n.class != obj.getClass()) {
                return false;
            }
            return this.f1747m.equals(((n) obj).f1747m);
        }

        public int hashCode() {
            return this.f1747m.hashCode();
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.o$o, reason: collision with other inner class name */
    public static final class C0017o<D extends Serializable> extends o<D[]> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Class<D[]> f1748m;

        public C0017o(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            }
            try {
                this.f1748m = (Class<D[]>) Class.forName("[L" + cls.getName() + ";");
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException(e4);
            }
        }

        @Override // androidx.navigation.o
        public Object a(Bundle bundle, String str) {
            return (Serializable[]) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return this.f1748m.getName();
        }

        @Override // androidx.navigation.o
        /* JADX INFO: renamed from: c */
        public Object e(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Serializable, java.io.Serializable[], java.lang.Object] */
        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, Object obj) {
            ?? r4 = (Serializable[]) obj;
            this.f1748m.cast(r4);
            bundle.putSerializable(str, r4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0017o.class != obj.getClass()) {
                return false;
            }
            return this.f1748m.equals(((C0017o) obj).f1748m);
        }

        public int hashCode() {
            return this.f1748m.hashCode();
        }
    }

    public o(boolean z3) {
        this.f1744a = z3;
    }

    public abstract T a(Bundle bundle, String str);

    public abstract String b();

    /* JADX INFO: renamed from: c */
    public abstract T e(String str);

    public abstract void d(Bundle bundle, String str, T t3);

    public String toString() {
        return b();
    }

    public static class p<D extends Serializable> extends o<D> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Class<D> f1749m;

        public p(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            }
            if (!cls.isEnum()) {
                this.f1749m = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " is an Enum. You should use EnumType instead.");
        }

        @Override // androidx.navigation.o
        public Object a(Bundle bundle, String str) {
            return (Serializable) bundle.get(str);
        }

        @Override // androidx.navigation.o
        public String b() {
            return this.f1749m.getName();
        }

        @Override // androidx.navigation.o
        public void d(Bundle bundle, String str, Object obj) {
            Serializable serializable = (Serializable) obj;
            this.f1749m.cast(serializable);
            bundle.putSerializable(str, serializable);
        }

        @Override // androidx.navigation.o
        public D e(String str) {
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof p) {
                return this.f1749m.equals(((p) obj).f1749m);
            }
            return false;
        }

        public int hashCode() {
            return this.f1749m.hashCode();
        }

        public p(boolean z3, Class<D> cls) {
            super(z3);
            if (Serializable.class.isAssignableFrom(cls)) {
                this.f1749m = cls;
                return;
            }
            throw new IllegalArgumentException(cls + " does not implement Serializable.");
        }
    }
}
