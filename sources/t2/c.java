package t2;

import g2.e;
import java.util.Objects;
import java.util.Random;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f4855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4856b = new a(null);

    public static final class a extends c {
        public a(q qVar) {
        }

        public int a() {
            t2.a aVar = (t2.a) c.f4855a;
            Objects.requireNonNull(aVar);
            Random random = ((b) aVar).f4854c.get();
            e.c(random, "implStorage.get()");
            return random.nextInt();
        }
    }

    static {
        Objects.requireNonNull(q2.b.f4599a);
        f4855a = new b();
    }
}
