package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import d1.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Object objO = remoteActionCompat.f1133a;
        if (aVar.i(1)) {
            objO = aVar.o();
        }
        remoteActionCompat.f1133a = (IconCompat) objO;
        CharSequence charSequenceH = remoteActionCompat.f1134b;
        if (aVar.i(2)) {
            charSequenceH = aVar.h();
        }
        remoteActionCompat.f1134b = charSequenceH;
        CharSequence charSequenceH2 = remoteActionCompat.f1135c;
        if (aVar.i(3)) {
            charSequenceH2 = aVar.h();
        }
        remoteActionCompat.f1135c = charSequenceH2;
        remoteActionCompat.f1136d = (PendingIntent) aVar.m(remoteActionCompat.f1136d, 4);
        boolean zF = remoteActionCompat.f1137e;
        if (aVar.i(5)) {
            zF = aVar.f();
        }
        remoteActionCompat.f1137e = zF;
        boolean zF2 = remoteActionCompat.f1138f;
        if (aVar.i(6)) {
            zF2 = aVar.f();
        }
        remoteActionCompat.f1138f = zF2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        Objects.requireNonNull(aVar);
        IconCompat iconCompat = remoteActionCompat.f1133a;
        aVar.p(1);
        aVar.w(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1134b;
        aVar.p(2);
        aVar.s(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f1135c;
        aVar.p(3);
        aVar.s(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f1136d;
        aVar.p(4);
        aVar.u(pendingIntent);
        boolean z3 = remoteActionCompat.f1137e;
        aVar.p(5);
        aVar.q(z3);
        boolean z4 = remoteActionCompat.f1138f;
        aVar.p(6);
        aVar.q(z4);
    }
}
