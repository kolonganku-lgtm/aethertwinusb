package androidx.viewpager2.widget;

/* JADX INFO: loaded from: classes.dex */
public class d extends ViewPager2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f2367a;

    public d(ViewPager2 viewPager2) {
        this.f2367a = viewPager2;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void a(int i3) {
        if (i3 == 0) {
            this.f2367a.e();
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void c(int i3) {
        ViewPager2 viewPager2 = this.f2367a;
        if (viewPager2.f2317g != i3) {
            viewPager2.f2317g = i3;
            viewPager2.f2333w.b();
        }
    }
}
