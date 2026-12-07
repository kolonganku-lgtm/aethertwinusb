package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class SavedStateHandleController implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1592a;

    /* JADX INFO: renamed from: androidx.lifecycle.SavedStateHandleController$1, reason: invalid class name */
    class AnonymousClass1 implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f1593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.savedstate.a f1594b;

        @Override // androidx.lifecycle.e
        public void g(g gVar, d.b bVar) {
            if (bVar == d.b.ON_START) {
                h hVar = (h) this.f1593a;
                hVar.d("removeObserver");
                hVar.f1611a.e(this);
                this.f1594b.c(a.class);
            }
        }
    }

    public static final class a implements androidx.savedstate.a.InterfaceC0025a {
        @Override // androidx.savedstate.a.InterfaceC0025a
        public void a(androidx.savedstate.c cVar) {
            Object obj;
            boolean z3;
            if (!(cVar instanceof t)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
            }
            s sVarF = ((t) cVar).f();
            androidx.savedstate.a aVarE = cVar.e();
            Objects.requireNonNull(sVarF);
            Iterator it = new HashSet(sVarF.f1624a.keySet()).iterator();
            while (it.hasNext()) {
                o oVar = sVarF.f1624a.get((String) it.next());
                d dVarA = cVar.a();
                Map<String, Object> map = oVar.f1623a;
                if (map == null) {
                    obj = null;
                } else {
                    synchronized (map) {
                        obj = oVar.f1623a.get("androidx.lifecycle.savedstate.vm.tag");
                    }
                }
                SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                if (savedStateHandleController != null && !(z3 = savedStateHandleController.f1592a)) {
                    if (z3) {
                        throw new IllegalStateException("Already attached to lifecycleOwner");
                    }
                    savedStateHandleController.f1592a = true;
                    dVarA.a(savedStateHandleController);
                    throw null;
                }
            }
            if (new HashSet(sVarF.f1624a.keySet()).isEmpty()) {
                return;
            }
            aVarE.c(a.class);
        }
    }

    @Override // androidx.lifecycle.e
    public void g(g gVar, d.b bVar) {
        if (bVar == d.b.ON_DESTROY) {
            this.f1592a = false;
            h hVar = (h) gVar.a();
            hVar.d("removeObserver");
            hVar.f1611a.e(this);
        }
    }
}
