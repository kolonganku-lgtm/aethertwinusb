package f0;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class h implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f3741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3742d;

    public h(String str, Context context, e eVar, int i3) {
        this.f3739a = str;
        this.f3740b = context;
        this.f3741c = eVar;
        this.f3742d = i3;
    }

    @Override // java.util.concurrent.Callable
    public j.a call() {
        return j.a(this.f3739a, this.f3740b, this.f3741c, this.f3742d);
    }
}
