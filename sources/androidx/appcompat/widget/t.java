package androidx.appcompat.widget;

import android.content.ClipData;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public class t implements k0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f789a;

    public t(View view) {
        this.f789a = view;
    }

    public boolean a(k0.d dVar, int i3, Bundle bundle) {
        if ((i3 & 1) != 0) {
            try {
                ((k0.d.a) dVar.f4215a).b();
                InputContentInfo inputContentInfo = (InputContentInfo) ((k0.d.a) dVar.f4215a).a();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e4) {
                Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e4);
                return false;
            }
        }
        i0.c.a aVar = new i0.c.a(new ClipData(((k0.d.a) dVar.f4215a).f4216a.getDescription(), new ClipData.Item(((k0.d.a) dVar.f4215a).f4216a.getContentUri())), 2);
        aVar.f4045d = ((k0.d.a) dVar.f4215a).f4216a.getLinkUri();
        aVar.f4046e = bundle;
        return i0.o.k(this.f789a, new i0.c(aVar)) == null;
    }
}
