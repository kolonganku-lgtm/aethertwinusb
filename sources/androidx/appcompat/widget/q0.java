package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.view.menu.e f772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.view.menu.h f773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f774d;

    public interface a {
    }

    public q0(Context context, View view, int i3) {
        this.f771a = context;
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        this.f772b = eVar;
        eVar.f289e = new o0(this);
        androidx.appcompat.view.menu.h hVar = new androidx.appcompat.view.menu.h(context, eVar, view, false, R.attr.popupMenuStyle, 0);
        this.f773c = hVar;
        hVar.f345g = i3;
        hVar.f349k = new p0(this);
    }
}
