package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ViewPager2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayoutManager f2349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager2.g f2350b;

    public b(LinearLayoutManager linearLayoutManager) {
        this.f2349a = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i3) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void b(int i3, float f4, int i4) {
        if (this.f2350b == null) {
            return;
        }
        float f5 = -f4;
        for (int i5 = 0; i5 < this.f2349a.x(); i5++) {
            View viewW = this.f2349a.w(i5);
            if (viewW == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i5), Integer.valueOf(this.f2349a.x())));
            }
            this.f2350b.a(viewW, (this.f2349a.P(viewW) - i3) + f5);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void c(int i3) {
    }
}
