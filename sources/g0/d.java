package g0;

import xyz.aethersx2.android.FileHelper;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0.c f3805a = new C0052d(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0.c f3806b = new C0052d(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g0.c f3807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g0.c f3808d;

    public static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3809a = new a();

        /* JADX WARN: Code duplicated, block: B:11:0x001d  */
        /* JADX WARN: Code duplicated, block: B:12:0x001f  */
        @Override // g0.d.b
        public int a(CharSequence charSequence, int i3, int i4) {
            int i5 = i4 + i3;
            int i6 = 2;
            while (i3 < i5 && i6 == 2) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i3));
                g0.c cVar = d.f3805a;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i6 = 1;
                                break;
                            case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                            case 17:
                                i6 = 0;
                                break;
                            default:
                                i6 = 2;
                                break;
                        }
                    } else {
                        i6 = 0;
                    }
                } else {
                    i6 = 1;
                }
                i3++;
            }
            return i6;
        }
    }

    public interface b {
        int a(CharSequence charSequence, int i3, int i4);
    }

    public static abstract class c implements g0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f3810a;

        public c(b bVar) {
            this.f3810a = bVar;
        }

        public abstract boolean a();

        public boolean b(CharSequence charSequence, int i3, int i4) {
            if (i3 < 0 || i4 < 0 || charSequence.length() - i4 < i3) {
                throw new IllegalArgumentException();
            }
            b bVar = this.f3810a;
            if (bVar == null) {
                return a();
            }
            int iA = bVar.a(charSequence, i3, i4);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: g0.d$d, reason: collision with other inner class name */
    public static class C0052d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3811b;

        public C0052d(b bVar, boolean z3) {
            super(bVar);
            this.f3811b = z3;
        }

        @Override // g0.d.c
        public boolean a() {
            return this.f3811b;
        }
    }

    static {
        a aVar = a.f3809a;
        f3807c = new C0052d(aVar, false);
        f3808d = new C0052d(aVar, true);
    }
}
