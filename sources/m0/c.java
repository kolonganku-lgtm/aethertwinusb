package m0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4358m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LayoutInflater f4359n;

    @Deprecated
    public c(Context context, int i3, Cursor cursor, boolean z3) {
        super(context, null, z3);
        this.f4358m = i3;
        this.f4357l = i3;
        this.f4359n = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
