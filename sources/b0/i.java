package b0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import f0.l;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public ConcurrentHashMap<Long, a0.a.b> f2391a = new ConcurrentHashMap<>();

    public Typeface a(Context context, a0.a.b bVar, Resources resources, int i3) {
        throw null;
    }

    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i3) {
        throw null;
    }

    public Typeface c(Context context, Resources resources, int i3, String str, int i4) {
        File fileC = j.c(context);
        if (fileC == null) {
            return null;
        }
        try {
            if (j.a(fileC, resources, i3)) {
                return Typeface.createFromFile(fileC.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileC.delete();
        }
    }

    public l d(l[] lVarArr, int i3) {
        int i4 = (i3 & 1) == 0 ? 400 : 700;
        boolean z3 = (i3 & 2) != 0;
        l lVar = null;
        int i5 = Integer.MAX_VALUE;
        for (l lVar2 : lVarArr) {
            int iAbs = (Math.abs(lVar2.f3754c - i4) * 2) + (lVar2.f3755d == z3 ? 0 : 1);
            if (lVar == null || i5 > iAbs) {
                lVar = lVar2;
                i5 = iAbs;
            }
        }
        return lVar;
    }
}
