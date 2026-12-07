package f0;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class f implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f3736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3737d;

    public f(String str, Context context, e eVar, int i3) {
        this.f3734a = str;
        this.f3735b = context;
        this.f3736c = eVar;
        this.f3737d = i3;
    }

    @Override // java.util.concurrent.Callable
    public j.a call() {
        return j.a(this.f3734a, this.f3735b, this.f3736c, this.f3737d);
    }
}
