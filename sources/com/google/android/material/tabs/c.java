package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TabLayout f3102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewPager2 f3103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f3104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecyclerView.e<?> f3105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3106e;

    public class a extends RecyclerView.g {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void a() {
            c.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void b(int i3, int i4) {
            c.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void c(int i3, int i4, Object obj) {
            c.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void d(int i3, int i4) {
            c.this.b();
        }
    }

    public interface b {
        void a(TabLayout.f fVar, int i3);
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.c$c, reason: collision with other inner class name */
    public static class C0039c extends ViewPager2.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<TabLayout> f3108a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3110c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3109b = 0;

        public C0039c(TabLayout tabLayout) {
            this.f3108a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void a(int i3) {
            this.f3109b = this.f3110c;
            this.f3110c = i3;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void b(int i3, float f4, int i4) {
            TabLayout tabLayout = this.f3108a.get();
            if (tabLayout != null) {
                int i5 = this.f3110c;
                tabLayout.k(i3, f4, i5 != 2 || this.f3109b == 1, (i5 == 2 && this.f3109b == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void c(int i3) {
            TabLayout tabLayout = this.f3108a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i3 || i3 >= tabLayout.getTabCount()) {
                return;
            }
            int i4 = this.f3110c;
            tabLayout.j(tabLayout.g(i3), i4 == 0 || (i4 == 2 && this.f3109b == 0));
        }
    }

    public static class d implements TabLayout.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewPager2 f3111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3112b;

        public d(ViewPager2 viewPager2, boolean z3) {
            this.f3111a = viewPager2;
            this.f3112b = z3;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.f fVar) {
            this.f3111a.c(fVar.f3079d, this.f3112b);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.f fVar) {
        }
    }

    public c(TabLayout tabLayout, ViewPager2 viewPager2, b bVar) {
        this.f3102a = tabLayout;
        this.f3103b = viewPager2;
        this.f3104c = bVar;
    }

    public void a() {
        if (this.f3106e) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.e<?> adapter = this.f3103b.getAdapter();
        this.f3105d = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f3106e = true;
        this.f3103b.f2316f.f2348a.add(new C0039c(this.f3102a));
        d dVar = new d(this.f3103b, true);
        TabLayout tabLayout = this.f3102a;
        if (!tabLayout.J.contains(dVar)) {
            tabLayout.J.add(dVar);
        }
        this.f3105d.f1956a.registerObserver(new a());
        b();
        this.f3102a.k(this.f3103b.getCurrentItem(), 0.0f, true, true);
    }

    public void b() {
        this.f3102a.i();
        RecyclerView.e<?> eVar = this.f3105d;
        if (eVar != null) {
            int iC = eVar.c();
            for (int i3 = 0; i3 < iC; i3++) {
                TabLayout.f fVarH = this.f3102a.h();
                this.f3104c.a(fVarH, i3);
                this.f3102a.a(fVarH, false);
            }
            if (iC > 0) {
                int iMin = Math.min(this.f3103b.getCurrentItem(), this.f3102a.getTabCount() - 1);
                if (iMin != this.f3102a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.f3102a;
                    tabLayout.j(tabLayout.g(iMin), true);
                }
            }
        }
    }
}
