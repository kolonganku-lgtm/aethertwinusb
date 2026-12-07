package androidx.viewpager2.adapter;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentStateAdapter f2310d;

    public c(FragmentStateAdapter fragmentStateAdapter) {
        this.f2310d = fragmentStateAdapter;
    }

    @Override // java.lang.Runnable
    public void run() {
        FragmentStateAdapter fragmentStateAdapter = this.f2310d;
        fragmentStateAdapter.f2291i = false;
        fragmentStateAdapter.q();
    }
}
