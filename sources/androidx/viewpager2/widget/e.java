package androidx.viewpager2.widget;

/* JADX INFO: loaded from: classes.dex */
public class e extends ViewPager2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f2368a;

    public e(ViewPager2 viewPager2) {
        this.f2368a = viewPager2;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public void c(int i3) {
        this.f2368a.clearFocus();
        if (this.f2368a.hasFocus()) {
            this.f2368a.f2323m.requestFocus(2);
        }
    }
}
