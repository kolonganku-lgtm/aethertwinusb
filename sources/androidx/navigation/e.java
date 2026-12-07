package androidx.navigation;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.t;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.lifecycle.g, t, androidx.savedstate.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f1658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle f1659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.h f1660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.savedstate.b f1661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final UUID f1662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.lifecycle.d.c f1663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.lifecycle.d.c f1664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f1665k;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1666a;

        static {
            int[] iArr = new int[androidx.lifecycle.d.b.values().length];
            f1666a = iArr;
            try {
                iArr[androidx.lifecycle.d.b.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1666a[androidx.lifecycle.d.b.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1666a[androidx.lifecycle.d.b.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1666a[androidx.lifecycle.d.b.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1666a[androidx.lifecycle.d.b.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1666a[androidx.lifecycle.d.b.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1666a[androidx.lifecycle.d.b.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public e(Context context, i iVar, Bundle bundle, androidx.lifecycle.g gVar, g gVar2) {
        this(context, iVar, bundle, gVar, gVar2, UUID.randomUUID(), null);
    }

    @Override // androidx.lifecycle.g
    public androidx.lifecycle.d a() {
        return this.f1660f;
    }

    public void b() {
        if (this.f1663i.ordinal() < this.f1664j.ordinal()) {
            this.f1660f.i(this.f1663i);
        } else {
            this.f1660f.i(this.f1664j);
        }
    }

    @Override // androidx.savedstate.c
    public androidx.savedstate.a e() {
        return this.f1661g.f2252b;
    }

    @Override // androidx.lifecycle.t
    public androidx.lifecycle.s f() {
        g gVar = this.f1665k;
        if (gVar == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        UUID uuid = this.f1662h;
        androidx.lifecycle.s sVar = gVar.f1689b.get(uuid);
        if (sVar != null) {
            return sVar;
        }
        androidx.lifecycle.s sVar2 = new androidx.lifecycle.s();
        gVar.f1689b.put(uuid, sVar2);
        return sVar2;
    }

    public e(Context context, i iVar, Bundle bundle, androidx.lifecycle.g gVar, g gVar2, UUID uuid, Bundle bundle2) {
        this.f1660f = new androidx.lifecycle.h(this);
        androidx.savedstate.b bVar = new androidx.savedstate.b(this);
        this.f1661g = bVar;
        this.f1663i = androidx.lifecycle.d.c.CREATED;
        this.f1664j = androidx.lifecycle.d.c.RESUMED;
        this.f1662h = uuid;
        this.f1658d = iVar;
        this.f1659e = bundle;
        this.f1665k = gVar2;
        bVar.a(bundle2);
        if (gVar != null) {
            this.f1663i = ((androidx.lifecycle.h) gVar.a()).f1612b;
        }
    }
}
