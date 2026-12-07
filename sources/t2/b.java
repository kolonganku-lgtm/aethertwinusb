package t2;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class b extends t2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4854c = new a();

    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        public Random initialValue() {
            return new Random();
        }
    }
}
