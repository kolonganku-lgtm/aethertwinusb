package androidx.lifecycle;

import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
class FullLifecycleObserverAdapter implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f1572b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1573a;

        static {
            int[] iArr = new int[d.b.values().length];
            f1573a = iArr;
            try {
                iArr[d.b.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1573a[d.b.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1573a[d.b.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1573a[d.b.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1573a[d.b.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1573a[d.b.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1573a[d.b.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public FullLifecycleObserverAdapter(b bVar, e eVar) {
        this.f1571a = bVar;
        this.f1572b = eVar;
    }

    @Override // androidx.lifecycle.e
    public void g(g gVar, d.b bVar) {
        switch (a.f1573a[bVar.ordinal()]) {
            case 1:
                this.f1571a.e(gVar);
                break;
            case 2:
                this.f1571a.f(gVar);
                break;
            case 3:
                this.f1571a.a(gVar);
                break;
            case 4:
                this.f1571a.b(gVar);
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                this.f1571a.d(gVar);
                break;
            case 6:
                this.f1571a.c(gVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        e eVar = this.f1572b;
        if (eVar != null) {
            eVar.g(gVar, bVar);
        }
    }
}
