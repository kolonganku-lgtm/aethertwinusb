package kotlinx.coroutines;

import p2.f;

/* JADX INFO: loaded from: classes.dex */
public interface CoroutineExceptionHandler extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4289a = 0;

    public static final class a implements f.b<CoroutineExceptionHandler> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f4290a = new a();
    }

    void handleException(f fVar, Throwable th);
}
