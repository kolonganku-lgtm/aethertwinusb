package r;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import s.p;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f4627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f4629f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p.h f4632i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<d> f4624a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4630g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4631h = Integer.MIN_VALUE;

    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, a aVar) {
        this.f4627d = eVar;
        this.f4628e = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0071  */
    public boolean a(d dVar, int i3, int i4, boolean z3) {
        boolean z4;
        if (dVar == null) {
            h();
            return true;
        }
        if (!z3) {
            a aVar = a.CENTER_Y;
            a aVar2 = a.RIGHT;
            a aVar3 = a.CENTER_X;
            a aVar4 = a.LEFT;
            a aVar5 = a.BASELINE;
            a aVar6 = dVar.f4628e;
            a aVar7 = this.f4628e;
            if (aVar6 != aVar7) {
                switch (aVar7.ordinal()) {
                    case 0:
                    case 7:
                    case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                        z4 = false;
                        break;
                    case 1:
                    case 3:
                        z4 = aVar6 == aVar4 || aVar6 == aVar2;
                        if (dVar.f4627d instanceof g) {
                            if (z4 || aVar6 == aVar3) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        break;
                    case 2:
                    case 4:
                        z4 = aVar6 == a.TOP || aVar6 == a.BOTTOM;
                        if (dVar.f4627d instanceof g) {
                            if (z4 || aVar6 == aVar) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        break;
                    case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        if (aVar6 == aVar4 || aVar6 == aVar2) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        break;
                    case 6:
                        if (aVar6 == aVar5 || aVar6 == aVar3 || aVar6 == aVar) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        break;
                    default:
                        throw new AssertionError(this.f4628e.name());
                }
            } else if (aVar7 != aVar5 || (dVar.f4627d.D && this.f4627d.D)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4) {
                return false;
            }
        }
        this.f4629f = dVar;
        if (dVar.f4624a == null) {
            dVar.f4624a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f4629f.f4624a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f4630g = i3;
        this.f4631h = i4;
        return true;
    }

    public void b(int i3, ArrayList<p> arrayList, p pVar) {
        HashSet<d> hashSet = this.f4624a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                s.j.a(it.next().f4627d, i3, arrayList, pVar);
            }
        }
    }

    public int c() {
        if (this.f4626c) {
            return this.f4625b;
        }
        return 0;
    }

    public int d() {
        d dVar;
        if (this.f4627d.f4657h0 == 8) {
            return 0;
        }
        int i3 = this.f4631h;
        return (i3 == Integer.MIN_VALUE || (dVar = this.f4629f) == null || dVar.f4627d.f4657h0 != 8) ? this.f4630g : i3;
    }

    public boolean e() {
        d dVar;
        HashSet<d> hashSet = this.f4624a;
        if (hashSet == null) {
            return false;
        }
        for (d dVar2 : hashSet) {
            switch (dVar2.f4628e.ordinal()) {
                case 0:
                case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                case 6:
                case 7:
                case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                    dVar = null;
                    break;
                case 1:
                    dVar = dVar2.f4627d.K;
                    break;
                case 2:
                    dVar = dVar2.f4627d.L;
                    break;
                case 3:
                    dVar = dVar2.f4627d.I;
                    break;
                case 4:
                    dVar = dVar2.f4627d.J;
                    break;
                default:
                    throw new AssertionError(dVar2.f4628e.name());
            }
            if (dVar.g()) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        HashSet<d> hashSet = this.f4624a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean g() {
        return this.f4629f != null;
    }

    public void h() {
        HashSet<d> hashSet;
        d dVar = this.f4629f;
        if (dVar != null && (hashSet = dVar.f4624a) != null) {
            hashSet.remove(this);
            if (this.f4629f.f4624a.size() == 0) {
                this.f4629f.f4624a = null;
            }
        }
        this.f4624a = null;
        this.f4629f = null;
        this.f4630g = 0;
        this.f4631h = Integer.MIN_VALUE;
        this.f4626c = false;
        this.f4625b = 0;
    }

    public void i() {
        p.h hVar = this.f4632i;
        if (hVar == null) {
            this.f4632i = new p.h(1);
        } else {
            hVar.c();
        }
    }

    public void j(int i3) {
        this.f4625b = i3;
        this.f4626c = true;
    }

    public String toString() {
        return this.f4627d.f4659i0 + ":" + this.f4628e.toString();
    }
}
