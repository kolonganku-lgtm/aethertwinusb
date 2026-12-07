package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewPager2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ViewPager2.e> f2348a;

    public a(int i3) {
        this.f2348a = new ArrayList(i3);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i3) {
        try {
            Iterator<ViewPager2.e> it = this.f2348a.iterator();
            while (it.hasNext()) {
                it.next().a(i3);
            }
        } catch (ConcurrentModificationException e4) {
            d(e4);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void b(int i3, float f4, int i4) {
        try {
            Iterator<ViewPager2.e> it = this.f2348a.iterator();
            while (it.hasNext()) {
                it.next().b(i3, f4, i4);
            }
        } catch (ConcurrentModificationException e4) {
            d(e4);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void c(int i3) {
        try {
            Iterator<ViewPager2.e> it = this.f2348a.iterator();
            while (it.hasNext()) {
                it.next().c(i3);
            }
        } catch (ConcurrentModificationException e4) {
            d(e4);
            throw null;
        }
    }

    public final void d(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }
}
