package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class q extends r implements p {
    @Override // androidx.lifecycle.p
    public <T extends o> T a(Class<T> cls) {
        throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
    }

    public abstract <T extends o> T b(String str, Class<T> cls);
}
