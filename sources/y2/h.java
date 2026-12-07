package y2;

import java.lang.reflect.InvocationTargetException;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: classes.dex */
public abstract class h<T> extends b3.h {
    public abstract p2.d<T> a();

    public final void b(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th2 != null) {
            z1.q.a(th, th2);
        }
        g2.e.b(th);
        Throwable fVar = new f("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th);
        p2.f fVarG = a().g();
        try {
            int i3 = CoroutineExceptionHandler.f4289a;
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) fVarG.get(CoroutineExceptionHandler.a.f4290a);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.handleException(fVarG, fVar);
            } else {
                e.a(fVarG, fVar);
            }
        } catch (Throwable th3) {
            if (fVar != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                z1.q.a(runtimeException, fVar);
                fVar = runtimeException;
            }
            e.a(fVarG, fVar);
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        Object objE;
        b3.i iVar = this.f2595e;
        try {
            p2.d<T> dVarA = a();
            if (dVarA == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>");
            }
            throw null;
        } catch (Throwable th) {
            try {
                iVar.b();
                objE = n2.b.f4401a;
            } catch (Throwable th2) {
                objE = z1.q.e(th2);
            }
            b(th, n2.a.a(objE));
        }
    }
}
