package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class z implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Typeface f876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f877f;

    public z(y yVar, TextView textView, Typeface typeface, int i3) {
        this.f875d = textView;
        this.f876e = typeface;
        this.f877f = i3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f875d.setTypeface(this.f876e, this.f877f);
    }
}
