package o;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<K, V> f4423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4429g;

    public f(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f4425c = i3;
        this.f4423a = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V a(K k3) {
        Objects.requireNonNull(k3, "key == null");
        synchronized (this) {
            V v3 = this.f4423a.get(k3);
            if (v3 != null) {
                this.f4428f++;
                return v3;
            }
            this.f4429g++;
            return null;
        }
    }

    public final V b(K k3, V v3) {
        V vPut;
        if (k3 == null || v3 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f4426d++;
            this.f4424b++;
            vPut = this.f4423a.put(k3, v3);
            if (vPut != null) {
                this.f4424b--;
            }
        }
        c(this.f4425c);
        return vPut;
    }

    public void c(int i3) {
        while (true) {
            synchronized (this) {
                if (this.f4424b < 0 || (this.f4423a.isEmpty() && this.f4424b != 0)) {
                    break;
                }
                if (this.f4424b > i3 && !this.f4423a.isEmpty()) {
                    Map.Entry<K, V> next = this.f4423a.entrySet().iterator().next();
                    K key = next.getKey();
                    next.getValue();
                    this.f4423a.remove(key);
                    this.f4424b--;
                    this.f4427e++;
                }
                return;
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i3;
        int i4;
        i3 = this.f4428f;
        i4 = this.f4429g + i3;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f4425c), Integer.valueOf(this.f4428f), Integer.valueOf(this.f4429g), Integer.valueOf(i4 != 0 ? (i3 * 100) / i4 : 0));
    }
}
