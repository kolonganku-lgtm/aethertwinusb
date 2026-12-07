package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LayoutInflater f232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i.a f233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f237l;

    public a(Context context, int i3, int i4) {
        this.f229d = context;
        this.f232g = LayoutInflater.from(context);
        this.f234i = i3;
        this.f235j = i4;
    }

    @Override // androidx.appcompat.view.menu.i
    public int c() {
        return this.f237l;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean d(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void f(i.a aVar) {
        this.f233h = aVar;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean n(e eVar, g gVar) {
        return false;
    }
}
