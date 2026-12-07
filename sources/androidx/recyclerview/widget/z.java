package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class z extends i0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f2239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f2240e;

    public static class a extends i0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final z f2241d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<View, i0.a> f2242e = new WeakHashMap();

        public a(z zVar) {
            this.f2241d = zVar;
        }

        @Override // i0.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            i0.a aVar = this.f2242e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : this.f4033a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // i0.a
        public j0.c b(View view) {
            i0.a aVar = this.f2242e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // i0.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            i0.a aVar = this.f2242e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                this.f4033a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // i0.a
        public void d(View view, j0.b bVar) {
            if (this.f2241d.k() || this.f2241d.f2239d.getLayoutManager() == null) {
                this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
                return;
            }
            this.f2241d.f2239d.getLayoutManager().c0(view, bVar);
            i0.a aVar = this.f2242e.get(view);
            if (aVar != null) {
                aVar.d(view, bVar);
            } else {
                this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
            }
        }

        @Override // i0.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            i0.a aVar = this.f2242e.get(view);
            if (aVar != null) {
                aVar.e(view, accessibilityEvent);
            } else {
                this.f4033a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // i0.a
        public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            i0.a aVar = this.f2242e.get(viewGroup);
            return aVar != null ? aVar.f(viewGroup, view, accessibilityEvent) : this.f4033a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // i0.a
        public boolean g(View view, int i3, Bundle bundle) {
            if (this.f2241d.k() || this.f2241d.f2239d.getLayoutManager() == null) {
                return super.g(view, i3, bundle);
            }
            i0.a aVar = this.f2242e.get(view);
            if (aVar != null) {
                if (aVar.g(view, i3, bundle)) {
                    return true;
                }
            } else if (super.g(view, i3, bundle)) {
                return true;
            }
            RecyclerView.t tVar = this.f2241d.f2239d.getLayoutManager().f1968b.f1883e;
            return false;
        }

        @Override // i0.a
        public void h(View view, int i3) {
            i0.a aVar = this.f2242e.get(view);
            if (aVar != null) {
                aVar.h(view, i3);
            } else {
                this.f4033a.sendAccessibilityEvent(view, i3);
            }
        }

        @Override // i0.a
        public void i(View view, AccessibilityEvent accessibilityEvent) {
            i0.a aVar = this.f2242e.get(view);
            if (aVar != null) {
                aVar.i(view, accessibilityEvent);
            } else {
                this.f4033a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public z(RecyclerView recyclerView) {
        this.f2239d = recyclerView;
        i0.a aVarJ = j();
        if (aVarJ == null || !(aVarJ instanceof a)) {
            this.f2240e = new a(this);
        } else {
            this.f2240e = (a) aVarJ;
        }
    }

    @Override // i0.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f4033a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || k()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().a0(accessibilityEvent);
        }
    }

    @Override // i0.a
    public void d(View view, j0.b bVar) {
        this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
        if (k() || this.f2239d.getLayoutManager() == null) {
            return;
        }
        RecyclerView.m layoutManager = this.f2239d.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f1968b;
        layoutManager.b0(recyclerView.f1883e, recyclerView.f1894j0, bVar);
    }

    @Override // i0.a
    public boolean g(View view, int i3, Bundle bundle) {
        if (super.g(view, i3, bundle)) {
            return true;
        }
        if (k() || this.f2239d.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.m layoutManager = this.f2239d.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f1968b;
        return layoutManager.o0(recyclerView.f1883e, recyclerView.f1894j0, i3, bundle);
    }

    public i0.a j() {
        return this.f2240e;
    }

    public boolean k() {
        return this.f2239d.N();
    }
}
