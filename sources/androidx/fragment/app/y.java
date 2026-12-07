package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class y<E> extends v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f1563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f1564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f1565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b0 f1566g;

    public y(q qVar) {
        Handler handler = new Handler();
        this.f1566g = new c0();
        this.f1563d = qVar;
        d.a.c(qVar, "context == null");
        this.f1564e = qVar;
        this.f1565f = handler;
    }

    public abstract void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract E j();

    public abstract LayoutInflater k();

    public abstract boolean l(n nVar);

    public abstract void m();
}
