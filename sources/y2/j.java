package y2;

import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a3.a<h<?>> f5273g;

    public final long c(boolean z3) {
        return z3 ? 4294967296L : 1L;
    }

    public final boolean d() throws IllegalAccessException, InvocationTargetException {
        a3.a<h<?>> aVar = this.f5273g;
        if (aVar == null) {
            return false;
        }
        int i3 = aVar.f26b;
        Object obj = null;
        if (i3 != aVar.f27c) {
            Object[] objArr = aVar.f25a;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            aVar.f26b = (i3 + 1) & (objArr.length - 1);
            Objects.requireNonNull(obj2, "null cannot be cast to non-null type T");
            obj = obj2;
        }
        h hVar = (h) obj;
        if (hVar == null) {
            return false;
        }
        hVar.run();
        return true;
    }
}
