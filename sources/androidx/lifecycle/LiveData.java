package androidx.lifecycle;

import android.util.Log;
import android.view.View;
import androidx.fragment.app.b0;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f1574j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1575a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l.b<l<? super T>, LiveData<T>.b> f1576b = new l.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1577c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f1579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f1580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1583i;

    public class LifecycleBoundObserver extends LiveData<T>.b implements e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final g f1584e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ LiveData f1585f;

        @Override // androidx.lifecycle.e
        public void g(g gVar, d.b bVar) {
            d.c cVar = ((h) this.f1584e.a()).f1612b;
            if (cVar == d.c.DESTROYED) {
                this.f1585f.g(this.f1586a);
                return;
            }
            d.c cVar2 = null;
            while (cVar2 != cVar) {
                h(j());
                cVar2 = cVar;
                cVar = ((h) this.f1584e.a()).f1612b;
            }
        }

        @Override // androidx.lifecycle.LiveData.b
        public void i() {
            h hVar = (h) this.f1584e.a();
            hVar.d("removeObserver");
            hVar.f1611a.e(this);
        }

        @Override // androidx.lifecycle.LiveData.b
        public boolean j() {
            return ((h) this.f1584e.a()).f1612b.compareTo(d.c.STARTED) >= 0;
        }
    }

    public class a extends LiveData<T>.b {
        public a(LiveData liveData, l<? super T> lVar) {
            super(lVar);
        }

        @Override // androidx.lifecycle.LiveData.b
        public boolean j() {
            return true;
        }
    }

    public abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<? super T> f1586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1588c = -1;

        public b(l<? super T> lVar) {
            this.f1586a = lVar;
        }

        public void h(boolean z3) {
            if (z3 == this.f1587b) {
                return;
            }
            this.f1587b = z3;
            LiveData liveData = LiveData.this;
            int i3 = z3 ? 1 : -1;
            int i4 = liveData.f1577c;
            liveData.f1577c = i3 + i4;
            if (!liveData.f1578d) {
                liveData.f1578d = true;
                while (true) {
                    try {
                        int i5 = liveData.f1577c;
                        if (i4 == i5) {
                            break;
                        }
                        boolean z4 = i4 == 0 && i5 > 0;
                        boolean z5 = i4 > 0 && i5 == 0;
                        if (z4) {
                            liveData.e();
                        } else if (z5) {
                            liveData.f();
                        }
                        i4 = i5;
                    } catch (Throwable th) {
                        liveData.f1578d = false;
                        throw th;
                    }
                }
                liveData.f1578d = false;
            }
            if (this.f1587b) {
                LiveData.this.c(this);
            }
        }

        public void i() {
        }

        public abstract boolean j();
    }

    public LiveData() {
        Object obj = f1574j;
        this.f1580f = obj;
        this.f1579e = obj;
        this.f1581g = -1;
    }

    public static void a(String str) {
        if (!k.a.e().b()) {
            throw new IllegalStateException(b0.c.a("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.b bVar) {
        if (bVar.f1587b) {
            if (!bVar.j()) {
                bVar.h(false);
                return;
            }
            int i3 = bVar.f1588c;
            int i4 = this.f1581g;
            if (i3 >= i4) {
                return;
            }
            bVar.f1588c = i4;
            l<? super T> lVar = bVar.f1586a;
            Object obj = this.f1579e;
            androidx.fragment.app.l.d dVar = (androidx.fragment.app.l.d) lVar;
            Objects.requireNonNull(dVar);
            if (((g) obj) != null) {
                androidx.fragment.app.l lVar2 = androidx.fragment.app.l.this;
                if (lVar2.f1385e0) {
                    View viewG0 = lVar2.g0();
                    if (viewG0.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (androidx.fragment.app.l.this.f1389i0 != null) {
                        if (b0.N(3)) {
                            Log.d("FragmentManager", "DialogFragment " + dVar + " setting the content view on " + androidx.fragment.app.l.this.f1389i0);
                        }
                        androidx.fragment.app.l.this.f1389i0.setContentView(viewG0);
                    }
                }
            }
        }
    }

    public void c(LiveData<T>.b bVar) {
        if (this.f1582h) {
            this.f1583i = true;
            return;
        }
        this.f1582h = true;
        do {
            this.f1583i = false;
            if (bVar != null) {
                b(bVar);
                bVar = null;
            } else {
                l.b<l<? super T>, LiveData<T>.b>.d dVarB = this.f1576b.b();
                while (dVarB.hasNext()) {
                    b((b) ((Map.Entry) dVarB.next()).getValue());
                    if (this.f1583i) {
                        break;
                    }
                }
            }
        } while (this.f1583i);
        this.f1582h = false;
    }

    public void d(l<? super T> lVar) {
        a("observeForever");
        a aVar = new a(this, lVar);
        LiveData<T>.b bVarD = this.f1576b.d(lVar, aVar);
        if (bVarD instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (bVarD != null) {
            return;
        }
        aVar.h(true);
    }

    public void e() {
    }

    public void f() {
    }

    public void g(l<? super T> lVar) {
        a("removeObserver");
        LiveData<T>.b bVarE = this.f1576b.e(lVar);
        if (bVarE == null) {
            return;
        }
        bVarE.i();
        bVarE.h(false);
    }
}
