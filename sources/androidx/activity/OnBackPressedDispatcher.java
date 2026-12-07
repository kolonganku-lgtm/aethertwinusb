package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.g;
import androidx.lifecycle.h;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f98a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<e> f99b = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements androidx.lifecycle.e, androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.d f100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.activity.a f102c;

        public LifecycleOnBackPressedCancellable(androidx.lifecycle.d dVar, e eVar) {
            this.f100a = dVar;
            this.f101b = eVar;
            dVar.a(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            h hVar = (h) this.f100a;
            hVar.d("removeObserver");
            hVar.f1611a.e(this);
            this.f101b.f113b.remove(this);
            androidx.activity.a aVar = this.f102c;
            if (aVar != null) {
                aVar.cancel();
                this.f102c = null;
            }
        }

        @Override // androidx.lifecycle.e
        public void g(g gVar, androidx.lifecycle.d.b bVar) {
            if (bVar == androidx.lifecycle.d.b.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                e eVar = this.f101b;
                onBackPressedDispatcher.f99b.add(eVar);
                a aVar = onBackPressedDispatcher.new a(eVar);
                eVar.f113b.add(aVar);
                this.f102c = aVar;
                return;
            }
            if (bVar != androidx.lifecycle.d.b.ON_STOP) {
                if (bVar == androidx.lifecycle.d.b.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar2 = this.f102c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }
    }

    public class a implements androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f104a;

        public a(e eVar) {
            this.f104a = eVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f99b.remove(this.f104a);
            this.f104a.f113b.remove(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f98a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    public void a(g gVar, e eVar) {
        androidx.lifecycle.d dVarA = gVar.a();
        if (((h) dVarA).f1612b == androidx.lifecycle.d.c.DESTROYED) {
            return;
        }
        eVar.f113b.add(new LifecycleOnBackPressedCancellable(dVarA, eVar));
    }

    public void b() {
        Iterator<e> itDescendingIterator = this.f99b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            e next = itDescendingIterator.next();
            if (next.f112a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f98a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
