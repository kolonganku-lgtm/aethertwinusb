package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import p.g;
import r.e;
import r.h;
import r.i;
import r.j;
import r.k;
import r.l;
import s.m;
import s.o;
import s.q;
import u.f;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static f f896u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray<View> f897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<androidx.constraintlayout.widget.a> f898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r.f f899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.constraintlayout.widget.b f906m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u.b f907n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f908o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HashMap<String, Integer> f909p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public SparseArray<e> f910q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f911r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f913t;

    public class b implements s.b.InterfaceC0077b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ConstraintLayout f957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f962f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f963g;

        public b(ConstraintLayout constraintLayout) {
            this.f957a = constraintLayout;
        }

        public final boolean a(int i3, int i4, int i5) {
            if (i3 == i4) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i3);
            View.MeasureSpec.getSize(i3);
            int mode2 = View.MeasureSpec.getMode(i4);
            int size = View.MeasureSpec.getSize(i4);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i5 == size;
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:122:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:124:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:127:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:128:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:130:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:131:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:137:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:142:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:148:0x01da  */
        /* JADX WARN: Code duplicated, block: B:153:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:155:0x01e8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:156:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:167:0x0209  */
        /* JADX WARN: Code duplicated, block: B:169:0x020d  */
        /* JADX WARN: Code duplicated, block: B:172:0x0218  */
        /* JADX WARN: Code duplicated, block: B:175:0x0232  */
        /* JADX WARN: Code duplicated, block: B:176:0x0237  */
        /* JADX WARN: Code duplicated, block: B:179:0x023c  */
        /* JADX WARN: Code duplicated, block: B:182:0x0244  */
        /* JADX WARN: Code duplicated, block: B:183:0x024b  */
        /* JADX WARN: Code duplicated, block: B:186:0x0252  */
        /* JADX WARN: Code duplicated, block: B:189:0x0261  */
        /* JADX WARN: Code duplicated, block: B:191:0x0265 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:193:0x026f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:194:0x0271 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:197:0x027c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:200:0x0283 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:201:0x0285  */
        /* JADX WARN: Code duplicated, block: B:202:0x028c  */
        /* JADX WARN: Code duplicated, block: B:204:0x0292  */
        /* JADX WARN: Code duplicated, block: B:207:0x02b1  */
        /* JADX WARN: Code duplicated, block: B:208:0x02b3  */
        /* JADX WARN: Code duplicated, block: B:215:0x02bf  */
        /* JADX WARN: Code duplicated, block: B:218:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:36:0x0072  */
        /* JADX WARN: Code duplicated, block: B:79:0x00f8  */
        @SuppressLint({"WrongCall"})
        public final void b(e eVar, s.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            r.f fVar;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            a aVar2;
            int i3;
            int measuredWidth;
            int measuredHeight;
            int i4;
            int iMin;
            int i5;
            int i6;
            int iMin2;
            int i7;
            int i8;
            int iMakeMeasureSpec3;
            boolean z9;
            int baseline;
            int i9;
            boolean z10;
            boolean z11;
            boolean z12;
            if (eVar == null) {
                return;
            }
            int iMakeMeasureSpec4 = 0;
            if (eVar.f4657h0 == 8 && !eVar.E) {
                aVar.f4754e = 0;
                aVar.f4755f = 0;
                aVar.f4756g = 0;
                return;
            }
            if (eVar.U == null) {
                return;
            }
            int i10 = aVar.f4750a;
            int i11 = aVar.f4751b;
            int i12 = aVar.f4752c;
            int i13 = aVar.f4753d;
            int i14 = this.f958b + this.f959c;
            int i15 = this.f960d;
            View view = (View) eVar.f4655g0;
            int iA = g.a(i10);
            if (iA == 0) {
                iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (iA == 1) {
                iMakeMeasureSpec4 = ViewGroup.getChildMeasureSpec(this.f962f, i15, -2);
            } else if (iA == 2) {
                iMakeMeasureSpec4 = ViewGroup.getChildMeasureSpec(this.f962f, i15, -2);
                boolean z13 = eVar.f4674q == 1;
                int i16 = aVar.f4759j;
                if (i16 == 1 || i16 == 2) {
                    if (aVar.f4759j == 2 || !z13 || (z13 && (view.getMeasuredHeight() == eVar.l())) || (view instanceof d) || eVar.A()) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(eVar.r(), 1073741824);
                    }
                }
            } else if (iA == 3) {
                int i17 = this.f962f;
                r.d dVar = eVar.I;
                int i18 = dVar != null ? dVar.f4630g + 0 : 0;
                r.d dVar2 = eVar.K;
                if (dVar2 != null) {
                    i18 += dVar2.f4630g;
                }
                iMakeMeasureSpec4 = ViewGroup.getChildMeasureSpec(i17, i15 + i18, -1);
            }
            int iA2 = g.a(i11);
            if (iA2 == 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
            } else if (iA2 == 1) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f963g, i14, -2);
            } else {
                if (iA2 != 2) {
                    if (iA2 != 3) {
                        iMakeMeasureSpec2 = 0;
                    } else {
                        int i19 = this.f963g;
                        int i20 = eVar.I != null ? eVar.J.f4630g + 0 : 0;
                        if (eVar.K != null) {
                            i20 += eVar.L.f4630g;
                        }
                        iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i19, i14 + i20, -1);
                    }
                    fVar = (r.f) eVar.U;
                    if (fVar != null && j.b(ConstraintLayout.this.f905l, 256) && view.getMeasuredWidth() == eVar.r() && view.getMeasuredWidth() < fVar.r() && view.getMeasuredHeight() == eVar.l() && view.getMeasuredHeight() < fVar.l() && view.getBaseline() == eVar.f4645b0 && !eVar.z()) {
                        if (a(eVar.G, iMakeMeasureSpec4, eVar.r()) || !a(eVar.H, iMakeMeasureSpec2, eVar.l())) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (z12) {
                            aVar.f4754e = eVar.r();
                            aVar.f4755f = eVar.l();
                            aVar.f4756g = eVar.f4645b0;
                            return;
                        }
                    }
                    if (i10 == 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i11 == 3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i11 != 4 || i11 == 1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (i10 != 4 || i10 == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z3 || eVar.X <= 0.0f) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z4 || eVar.X <= 0.0f) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (view == null) {
                        return;
                    }
                    aVar2 = (a) view.getLayoutParams();
                    i3 = aVar.f4759j;
                    if (i3 == 1 && i3 != 2 && z3 && eVar.f4674q == 0 && z4 && eVar.f4675r == 0) {
                        i9 = -1;
                        baseline = 0;
                        z9 = false;
                        iMin = 0;
                        iMin2 = 0;
                    } else {
                        if ((view instanceof u.g) || !(eVar instanceof k)) {
                            view.measure(iMakeMeasureSpec4, iMakeMeasureSpec2);
                        }
                        eVar.G = iMakeMeasureSpec4;
                        eVar.H = iMakeMeasureSpec2;
                        eVar.f4654g = false;
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline2 = view.getBaseline();
                        i4 = eVar.f4677t;
                        if (i4 > 0) {
                            iMin = Math.max(i4, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i5 = eVar.f4678u;
                        if (i5 > 0) {
                            iMin = Math.min(i5, iMin);
                        }
                        i6 = eVar.f4680w;
                        if (i6 > 0) {
                            iMin2 = Math.max(i6, measuredHeight);
                        } else {
                            iMin2 = measuredHeight;
                        }
                        i7 = eVar.f4681x;
                        if (i7 > 0) {
                            iMin2 = Math.min(i7, iMin2);
                        }
                        if (!j.b(ConstraintLayout.this.f905l, 1)) {
                            if (!z7 && z5) {
                                iMin = (int) ((iMin2 * eVar.X) + 0.5f);
                            } else if (z8 && z6) {
                                iMin2 = (int) ((iMin / eVar.X) + 0.5f);
                            }
                        }
                        if (measuredWidth == iMin || measuredHeight != iMin2) {
                            if (measuredWidth != iMin) {
                                i8 = 1073741824;
                                iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                            } else {
                                i8 = 1073741824;
                            }
                            if (measuredHeight != iMin2) {
                                iMakeMeasureSpec3 = iMakeMeasureSpec4;
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, i8);
                            }
                            iMakeMeasureSpec3 = iMakeMeasureSpec4;
                            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                            eVar.G = iMakeMeasureSpec3;
                            eVar.H = iMakeMeasureSpec2;
                            z9 = false;
                            eVar.f4654g = false;
                            int measuredWidth2 = view.getMeasuredWidth();
                            int measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            iMin = measuredWidth2;
                            iMin2 = measuredHeight2;
                            i9 = -1;
                        } else {
                            baseline = baseline2;
                            i9 = -1;
                            z9 = false;
                        }
                    }
                    if (baseline != i9) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    if (iMin == aVar.f4752c || iMin2 != aVar.f4753d) {
                        z11 = true;
                    } else {
                        z11 = z9;
                    }
                    aVar.f4758i = z11;
                    if (aVar2.f917b0) {
                        z10 = true;
                    }
                    if (z10 && baseline != -1 && eVar.f4645b0 != baseline) {
                        aVar.f4758i = true;
                    }
                    aVar.f4754e = iMin;
                    aVar.f4755f = iMin2;
                    aVar.f4757h = z10;
                    aVar.f4756g = baseline;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f963g, i14, -2);
                boolean z14 = eVar.f4675r == 1;
                int i21 = aVar.f4759j;
                if (i21 == 1 || i21 == 2) {
                    if (aVar.f4759j == 2 || !z14 || (z14 && (view.getMeasuredWidth() == eVar.r())) || (view instanceof d) || eVar.B()) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.l(), 1073741824);
                    }
                }
            }
            iMakeMeasureSpec2 = iMakeMeasureSpec;
            fVar = (r.f) eVar.U;
            if (fVar != null) {
                if (a(eVar.G, iMakeMeasureSpec4, eVar.r())) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                if (z12) {
                    aVar.f4754e = eVar.r();
                    aVar.f4755f = eVar.l();
                    aVar.f4756g = eVar.f4645b0;
                    return;
                }
            }
            if (i10 == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i11 == 3) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i11 != 4) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (i10 != 4) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (z3) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z4) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (view == null) {
                return;
            }
            aVar2 = (a) view.getLayoutParams();
            i3 = aVar.f4759j;
            if (i3 == 1) {
                if (view instanceof u.g) {
                    view.measure(iMakeMeasureSpec4, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec4, iMakeMeasureSpec2);
                }
                eVar.G = iMakeMeasureSpec4;
                eVar.H = iMakeMeasureSpec2;
                eVar.f4654g = false;
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline3 = view.getBaseline();
                i4 = eVar.f4677t;
                if (i4 > 0) {
                    iMin = Math.max(i4, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i5 = eVar.f4678u;
                if (i5 > 0) {
                    iMin = Math.min(i5, iMin);
                }
                i6 = eVar.f4680w;
                if (i6 > 0) {
                    iMin2 = Math.max(i6, measuredHeight);
                } else {
                    iMin2 = measuredHeight;
                }
                i7 = eVar.f4681x;
                if (i7 > 0) {
                    iMin2 = Math.min(i7, iMin2);
                }
                if (!j.b(ConstraintLayout.this.f905l, 1)) {
                    if (!z7) {
                        if (z8) {
                            iMin2 = (int) ((iMin / eVar.X) + 0.5f);
                        }
                    } else if (z8) {
                        iMin2 = (int) ((iMin / eVar.X) + 0.5f);
                    }
                }
                if (measuredWidth == iMin) {
                    if (measuredWidth != iMin) {
                        i8 = 1073741824;
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                    } else {
                        i8 = 1073741824;
                    }
                    if (measuredHeight != iMin2) {
                        iMakeMeasureSpec3 = iMakeMeasureSpec4;
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, i8);
                    }
                    iMakeMeasureSpec3 = iMakeMeasureSpec4;
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    eVar.G = iMakeMeasureSpec3;
                    eVar.H = iMakeMeasureSpec2;
                    z9 = false;
                    eVar.f4654g = false;
                    int measuredWidth3 = view.getMeasuredWidth();
                    int measuredHeight3 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMin = measuredWidth3;
                    iMin2 = measuredHeight3;
                    i9 = -1;
                } else {
                    if (measuredWidth != iMin) {
                        i8 = 1073741824;
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                    } else {
                        i8 = 1073741824;
                    }
                    if (measuredHeight != iMin2) {
                        iMakeMeasureSpec3 = iMakeMeasureSpec4;
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, i8);
                    }
                    iMakeMeasureSpec3 = iMakeMeasureSpec4;
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    eVar.G = iMakeMeasureSpec3;
                    eVar.H = iMakeMeasureSpec2;
                    z9 = false;
                    eVar.f4654g = false;
                    int measuredWidth4 = view.getMeasuredWidth();
                    int measuredHeight4 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMin = measuredWidth4;
                    iMin2 = measuredHeight4;
                    i9 = -1;
                }
            } else {
                if (view instanceof u.g) {
                    view.measure(iMakeMeasureSpec4, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec4, iMakeMeasureSpec2);
                }
                eVar.G = iMakeMeasureSpec4;
                eVar.H = iMakeMeasureSpec2;
                eVar.f4654g = false;
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline4 = view.getBaseline();
                i4 = eVar.f4677t;
                if (i4 > 0) {
                    iMin = Math.max(i4, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i5 = eVar.f4678u;
                if (i5 > 0) {
                    iMin = Math.min(i5, iMin);
                }
                i6 = eVar.f4680w;
                if (i6 > 0) {
                    iMin2 = Math.max(i6, measuredHeight);
                } else {
                    iMin2 = measuredHeight;
                }
                i7 = eVar.f4681x;
                if (i7 > 0) {
                    iMin2 = Math.min(i7, iMin2);
                }
                if (!j.b(ConstraintLayout.this.f905l, 1)) {
                    if (!z7) {
                        if (z8) {
                            iMin2 = (int) ((iMin / eVar.X) + 0.5f);
                        }
                    } else if (z8) {
                        iMin2 = (int) ((iMin / eVar.X) + 0.5f);
                    }
                }
                if (measuredWidth == iMin) {
                    if (measuredWidth != iMin) {
                        i8 = 1073741824;
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                    } else {
                        i8 = 1073741824;
                    }
                    if (measuredHeight != iMin2) {
                        iMakeMeasureSpec3 = iMakeMeasureSpec4;
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, i8);
                    }
                    iMakeMeasureSpec3 = iMakeMeasureSpec4;
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    eVar.G = iMakeMeasureSpec3;
                    eVar.H = iMakeMeasureSpec2;
                    z9 = false;
                    eVar.f4654g = false;
                    int measuredWidth5 = view.getMeasuredWidth();
                    int measuredHeight5 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMin = measuredWidth5;
                    iMin2 = measuredHeight5;
                    i9 = -1;
                } else {
                    if (measuredWidth != iMin) {
                        i8 = 1073741824;
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                    } else {
                        i8 = 1073741824;
                    }
                    if (measuredHeight != iMin2) {
                        iMakeMeasureSpec3 = iMakeMeasureSpec4;
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, i8);
                    }
                    iMakeMeasureSpec3 = iMakeMeasureSpec4;
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    eVar.G = iMakeMeasureSpec3;
                    eVar.H = iMakeMeasureSpec2;
                    z9 = false;
                    eVar.f4654g = false;
                    int measuredWidth6 = view.getMeasuredWidth();
                    int measuredHeight6 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMin = measuredWidth6;
                    iMin2 = measuredHeight6;
                    i9 = -1;
                }
            }
            if (baseline != i9) {
                z10 = true;
            } else {
                z10 = z9;
            }
            if (iMin == aVar.f4752c) {
                z11 = true;
            } else {
                z11 = true;
            }
            aVar.f4758i = z11;
            if (aVar2.f917b0) {
                z10 = true;
            }
            if (z10) {
                aVar.f4758i = true;
            }
            aVar.f4754e = iMin;
            aVar.f4755f = iMin2;
            aVar.f4757h = z10;
            aVar.f4756g = baseline;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f897d = new SparseArray<>();
        this.f898e = new ArrayList<>(4);
        this.f899f = new r.f();
        this.f900g = 0;
        this.f901h = 0;
        this.f902i = Integer.MAX_VALUE;
        this.f903j = Integer.MAX_VALUE;
        this.f904k = true;
        this.f905l = 257;
        this.f906m = null;
        this.f907n = null;
        this.f908o = -1;
        this.f909p = new HashMap<>();
        this.f910q = new SparseArray<>();
        this.f911r = new b(this);
        this.f912s = 0;
        this.f913t = 0;
        f(attributeSet, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static f getSharedValues() {
        if (f896u == null) {
            f896u = new f();
        }
        return f896u;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public Object c(int i3, Object obj) {
        if (i3 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f909p;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f909p.get(str);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public View d(int i3) {
        return this.f897d.get(i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.f898e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                Objects.requireNonNull(this.f898e.get(i3));
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i5 = Integer.parseInt(strArrSplit[0]);
                        int i6 = Integer.parseInt(strArrSplit[1]);
                        int i7 = Integer.parseInt(strArrSplit[2]);
                        int i8 = (int) ((i5 / 1080.0f) * width);
                        int i9 = (int) ((i6 / 1920.0f) * height);
                        int i10 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f4 = i8;
                        float f5 = i9;
                        float f6 = i8 + ((int) ((i7 / 1080.0f) * width));
                        canvas.drawLine(f4, f5, f6, f5, paint);
                        float f7 = i9 + i10;
                        canvas.drawLine(f6, f5, f6, f7, paint);
                        canvas.drawLine(f6, f7, f4, f7, paint);
                        canvas.drawLine(f4, f7, f4, f5, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f4, f5, f6, f7, paint);
                        canvas.drawLine(f4, f7, f6, f5, paint);
                    }
                }
            }
        }
    }

    public final e e(View view) {
        if (view == this) {
            return this.f899f;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof a) {
            return ((a) view.getLayoutParams()).f945p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof a) {
            return ((a) view.getLayoutParams()).f945p0;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i3, int i4) {
        r.f fVar = this.f899f;
        fVar.f4655g0 = this;
        b bVar = this.f911r;
        fVar.f4687u0 = bVar;
        fVar.f4685s0.f4767f = bVar;
        this.f897d.put(getId(), this);
        this.f906m = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.e.f4881b, i3, i4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == 16) {
                    this.f900g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f900g);
                } else if (index == 17) {
                    this.f901h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f901h);
                } else if (index == 14) {
                    this.f902i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f902i);
                } else if (index == 15) {
                    this.f903j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f903j);
                } else if (index == 112) {
                    this.f905l = typedArrayObtainStyledAttributes.getInt(index, this.f905l);
                } else if (index == 55) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            i(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f907n = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        this.f906m = bVar2;
                        bVar2.f(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f906m = null;
                    }
                    this.f908o = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f899f.b0(this.f905l);
    }

    @Override // android.view.View
    public void forceLayout() {
        this.f904k = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f903j;
    }

    public int getMaxWidth() {
        return this.f902i;
    }

    public int getMinHeight() {
        return this.f901h;
    }

    public int getMinWidth() {
        return this.f900g;
    }

    public int getOptimizationLevel() {
        return this.f899f.D0;
    }

    public boolean h() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    public void i(int i3) {
        this.f907n = new u.b(getContext(), this, i3);
    }

    public void j(int i3, int i4, int i5, int i6, boolean z3, boolean z4) {
        b bVar = this.f911r;
        int i7 = bVar.f961e;
        int iResolveSizeAndState = ViewGroup.resolveSizeAndState(i5 + bVar.f960d, i3, 0);
        int iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(i6 + i7, i4, 0) & 16777215;
        int iMin = Math.min(this.f902i, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f903j, iResolveSizeAndState2);
        if (z3) {
            iMin |= 16777216;
        }
        if (z4) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            a aVar = (a) childAt.getLayoutParams();
            e eVar = aVar.f945p0;
            if ((childAt.getVisibility() != 8 || aVar.f919c0 || aVar.f921d0 || zIsInEditMode) && !aVar.f923e0) {
                int iS = eVar.s();
                int iT = eVar.t();
                int iR = eVar.r() + iS;
                int iL = eVar.l() + iT;
                childAt.layout(iS, iT, iR, iL);
                if ((childAt instanceof d) && (content = ((d) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iS, iT, iR, iL);
                }
            }
        }
        int size = this.f898e.size();
        if (size > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                Objects.requireNonNull(this.f898e.get(i8));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ee A[PHI: r5
      0x01ee: PHI (r5v4 boolean) = (r5v3 boolean), (r5v47 boolean) binds: [B:66:0x018f, B:408:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x01f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:111:0x0219  */
    /* JADX WARN: Code duplicated, block: B:115:0x0227  */
    /* JADX WARN: Code duplicated, block: B:119:0x0235 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:203:0x040e  */
    /* JADX WARN: Code duplicated, block: B:206:0x041c A[LOOP:12: B:204:0x0416->B:206:0x041c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x0465  */
    /* JADX WARN: Code duplicated, block: B:211:0x0485  */
    /* JADX WARN: Code duplicated, block: B:212:0x0490  */
    /* JADX WARN: Code duplicated, block: B:214:0x0495  */
    /* JADX WARN: Code duplicated, block: B:216:0x049e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:218:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:220:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:221:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:223:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:225:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:229:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:231:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:233:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:236:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:251:0x0506  */
    /* JADX WARN: Code duplicated, block: B:254:0x0516  */
    /* JADX WARN: Code duplicated, block: B:260:0x0522  */
    /* JADX WARN: Code duplicated, block: B:262:0x0525  */
    /* JADX WARN: Code duplicated, block: B:286:0x055b  */
    /* JADX WARN: Code duplicated, block: B:290:0x0560  */
    /* JADX WARN: Code duplicated, block: B:294:0x0573  */
    /* JADX WARN: Code duplicated, block: B:296:0x057d  */
    /* JADX WARN: Code duplicated, block: B:299:0x0584  */
    /* JADX WARN: Code duplicated, block: B:301:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:304:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:309:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:311:0x05d2 A[LOOP:6: B:310:0x05d0->B:311:0x05d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:314:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:316:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:318:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:319:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:322:0x0605  */
    /* JADX WARN: Code duplicated, block: B:323:0x0607  */
    /* JADX WARN: Code duplicated, block: B:326:0x0626  */
    /* JADX WARN: Code duplicated, block: B:328:0x0632  */
    /* JADX WARN: Code duplicated, block: B:329:0x063d  */
    /* JADX WARN: Code duplicated, block: B:331:0x065c  */
    /* JADX WARN: Code duplicated, block: B:333:0x0661  */
    /* JADX WARN: Code duplicated, block: B:336:0x067c  */
    /* JADX WARN: Code duplicated, block: B:338:0x0681  */
    /* JADX WARN: Code duplicated, block: B:340:0x0685  */
    /* JADX WARN: Code duplicated, block: B:342:0x068a  */
    /* JADX WARN: Code duplicated, block: B:345:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:347:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:352:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:354:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:356:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:358:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:364:0x06fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:372:0x0711 A[PHI: r20
      0x0711: PHI (r20v3 r.f) = (r20v1 r.f), (r20v1 r.f), (r20v1 r.f), (r20v4 r.f) binds: [B:362:0x06f7, B:371:0x070f, B:368:0x070a, B:360:0x06ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:375:0x0729  */
    /* JADX WARN: Code duplicated, block: B:378:0x073b  */
    /* JADX WARN: Code duplicated, block: B:380:0x0740  */
    /* JADX WARN: Code duplicated, block: B:385:0x075a  */
    /* JADX WARN: Code duplicated, block: B:387:0x075f  */
    /* JADX WARN: Code duplicated, block: B:393:0x077c  */
    /* JADX WARN: Code duplicated, block: B:399:0x079c A[LOOP:8: B:351:0x06cb->B:399:0x079c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:402:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:408:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:436:0x0564 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x05c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:440:0x05c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x07b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:450:0x0781 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:58:0x0121  */
    /* JADX WARN: Code duplicated, block: B:61:0x0185  */
    /* JADX WARN: Code duplicated, block: B:65:0x018e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Code duplicated, block: B:69:0x0194  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:76:0x01af  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c7  */
    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int iMax;
        int iMin;
        int i5;
        int i6;
        int iMax2;
        int i7;
        int i8;
        s.b bVar;
        r.d.a aVar;
        r.d.a aVar2;
        s.b.InterfaceC0077b interfaceC0077b;
        int size;
        int iR;
        int iL;
        boolean zB;
        boolean z3;
        boolean z4;
        int i9;
        boolean z5;
        r.d.a aVar3;
        boolean z6;
        int i10;
        boolean zX;
        int i11;
        int i12;
        int size2;
        int i13;
        int i14;
        boolean z7;
        boolean z8;
        int iMax3;
        int i15;
        boolean z9;
        r.d.a aVar4;
        r.d.a aVar5;
        s.b.InterfaceC0077b interfaceC0077b2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iMax4;
        int iMax5;
        boolean zA;
        r.f fVar;
        s.b.InterfaceC0077b interfaceC0077b3;
        int i21;
        int i22;
        int i23;
        e eVar;
        r.f fVar2;
        int iR2;
        int iL2;
        int i24;
        int i25;
        int iR3;
        s.b.InterfaceC0077b interfaceC0077b4;
        int iL3;
        e eVar2;
        int iR4;
        int iL4;
        s.b.InterfaceC0077b interfaceC0077b5;
        int iR5;
        boolean z10;
        int iL5;
        r.d.a aVar6;
        r.d.a aVar7;
        int size3;
        s.b.InterfaceC0077b interfaceC0077b6;
        int i26;
        b bVar2;
        int childCount;
        int i27;
        int size4;
        int i28;
        View childAt;
        d dVar;
        a aVar8;
        a aVar9;
        e eVar3;
        int iK;
        boolean z11;
        m mVar;
        o oVar;
        int iMin2;
        int iMin3;
        s.f fVar3;
        int i29;
        int i30;
        int i31;
        boolean z12;
        boolean z13;
        int i32;
        boolean z14;
        boolean z15;
        int i33;
        e eVar4;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        if (!this.f904k) {
            int childCount2 = getChildCount();
            for (int i34 = 0; i34 < childCount2; i34++) {
                if (getChildAt(i34).isLayoutRequested()) {
                    this.f904k = true;
                    break;
                }
            }
        }
        this.f912s = i3;
        this.f913t = i4;
        this.f899f.f4688v0 = h();
        if (this.f904k) {
            this.f904k = false;
            if (r()) {
                r.f fVar4 = this.f899f;
                fVar4.f4684r0.c(fVar4);
            }
        }
        r.f fVar5 = this.f899f;
        int i35 = this.f905l;
        int mode = View.MeasureSpec.getMode(i3);
        int size5 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size6 = View.MeasureSpec.getSize(i4);
        int iMax6 = Math.max(0, getPaddingTop());
        int iMax7 = Math.max(0, getPaddingBottom());
        int i36 = iMax6 + iMax7;
        int paddingWidth = getPaddingWidth();
        b bVar3 = this.f911r;
        bVar3.f958b = iMax6;
        bVar3.f959c = iMax7;
        bVar3.f960d = paddingWidth;
        bVar3.f961e = i36;
        bVar3.f962f = i3;
        bVar3.f963g = i4;
        int iMax8 = Math.max(0, getPaddingStart());
        int iMax9 = Math.max(0, getPaddingEnd());
        if (iMax8 <= 0 && iMax9 <= 0) {
            iMax8 = Math.max(0, getPaddingLeft());
        } else if (h()) {
            iMax8 = iMax9;
        }
        int i37 = size5 - paddingWidth;
        int i38 = size6 - i36;
        b bVar4 = this.f911r;
        int i39 = bVar4.f961e;
        int i40 = bVar4.f960d;
        int childCount3 = getChildCount();
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                iMax = childCount3 == 0 ? Math.max(0, this.f900g) : 0;
            } else if (mode != 1073741824) {
                i5 = 1;
                iMin = 0;
                i6 = Integer.MIN_VALUE;
            } else {
                iMin = Math.min(this.f902i - i40, i37);
                i6 = Integer.MIN_VALUE;
                i5 = 1;
            }
            if (mode2 != i6) {
                if (mode2 != 0) {
                    if (mode2 != 1073741824) {
                        i7 = 1;
                        iMax2 = 0;
                    } else {
                        iMax2 = Math.min(this.f903j - i39, i38);
                        i7 = 1;
                    }
                } else if (childCount3 == 0) {
                    iMax2 = Math.max(0, this.f901h);
                } else {
                    iMax2 = 0;
                }
                if (iMin == fVar5.r() || iMax2 != fVar5.l()) {
                    fVar5.f4685s0.f4764c = true;
                    i8 = 0;
                } else {
                    i8 = 0;
                }
                fVar5.Z = i8;
                fVar5.f4643a0 = i8;
                int i41 = this.f902i - i40;
                int[] iArr = fVar5.B;
                iArr[i8] = i41;
                iArr[1] = this.f903j - i39;
                fVar5.L(i8);
                fVar5.K(i8);
                fVar5.T[i8] = i5;
                fVar5.N(iMin);
                fVar5.T[1] = i7;
                fVar5.I(iMax2);
                fVar5.L(this.f900g - i40);
                fVar5.K(this.f901h - i39);
                fVar5.f4690x0 = iMax8;
                fVar5.f4691y0 = iMax6;
                bVar = fVar5.f4684r0;
                Objects.requireNonNull(bVar);
                aVar = r.d.a.BOTTOM;
                aVar2 = r.d.a.RIGHT;
                interfaceC0077b = fVar5.f4687u0;
                size = fVar5.f4702q0.size();
                iR = fVar5.r();
                iL = fVar5.l();
                zB = j.b(i35, 128);
                if (!zB || j.b(i35, 64)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    i33 = 0;
                    while (true) {
                        if (i33 < size) {
                            eVar4 = fVar5.f4702q0.get(i33);
                            z16 = z3;
                            if (eVar4.m() == 3) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (eVar4.q() == 3) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (z17 || !z18 || eVar4.X <= 0.0f) {
                                z19 = false;
                            } else {
                                z19 = true;
                            }
                            if ((eVar4.x() || !z19) && !((eVar4.y() && z19) || (eVar4 instanceof k) || eVar4.x() || eVar4.y())) {
                                i33++;
                                z3 = z16;
                            } else {
                                i9 = 1073741824;
                                z4 = false;
                            }
                        } else {
                            z4 = z3;
                            i9 = 1073741824;
                        }
                    }
                } else {
                    z4 = z3;
                    i9 = 1073741824;
                }
                z5 = z4 & ((mode != i9 && mode2 == i9) || zB);
                if (z5) {
                    iMin2 = Math.min(fVar5.B[0], i37);
                    iMin3 = Math.min(fVar5.B[1], i38);
                    if (mode == 1073741824 && fVar5.r() != iMin2) {
                        fVar5.N(iMin2);
                        fVar5.Y();
                    }
                    if (mode2 == 1073741824 && fVar5.l() != iMin3) {
                        fVar5.I(iMin3);
                        fVar5.Y();
                    }
                    if (mode == 1073741824 || mode2 != 1073741824) {
                        aVar3 = aVar;
                        aVar2 = aVar2;
                        z6 = z5;
                        interfaceC0077b = interfaceC0077b;
                        i10 = iR;
                        fVar3 = fVar5.f4685s0;
                        if (fVar3.f4763b) {
                            for (e eVar5 : fVar3.f4762a.f4702q0) {
                                eVar5.h();
                                eVar5.f4642a = false;
                                m mVar2 = eVar5.f4648d;
                                mVar2.f4811e.f4779j = false;
                                mVar2.f4813g = false;
                                mVar2.n();
                                o oVar2 = eVar5.f4650e;
                                oVar2.f4811e.f4779j = false;
                                oVar2.f4813g = false;
                                oVar2.m();
                            }
                            i29 = 0;
                            fVar3.f4762a.h();
                            r.f fVar6 = fVar3.f4762a;
                            fVar6.f4642a = false;
                            m mVar3 = fVar6.f4648d;
                            mVar3.f4811e.f4779j = false;
                            mVar3.f4813g = false;
                            mVar3.n();
                            o oVar3 = fVar3.f4762a.f4650e;
                            oVar3.f4811e.f4779j = false;
                            oVar3.f4813g = false;
                            oVar3.m();
                            fVar3.c();
                        } else {
                            i29 = 0;
                        }
                        fVar3.b(fVar3.f4765d);
                        r.f fVar7 = fVar3.f4762a;
                        fVar7.Z = i29;
                        fVar7.f4643a0 = i29;
                        fVar7.f4648d.f4814h.c(i29);
                        fVar3.f4762a.f4650e.f4814h.c(i29);
                        i30 = 1073741824;
                        if (mode == 1073741824) {
                            i31 = 1;
                            boolean zX2 = fVar5.X(zB, i29) & true;
                            i11 = 1;
                            zX = zX2;
                        } else {
                            i31 = 1;
                            zX = true;
                            i11 = 0;
                        }
                        if (mode2 == 1073741824) {
                            zX &= fVar5.X(zB, i31);
                            i11++;
                        }
                    } else {
                        s.f fVar8 = fVar5.f4685s0;
                        boolean z20 = zB & true;
                        if (fVar8.f4763b || fVar8.f4764c) {
                            for (e eVar6 : fVar8.f4762a.f4702q0) {
                                eVar6.h();
                                eVar6.f4642a = false;
                                eVar6.f4648d.n();
                                eVar6.f4650e.m();
                            }
                            fVar8.f4762a.h();
                            r.f fVar9 = fVar8.f4762a;
                            i32 = 0;
                            fVar9.f4642a = false;
                            fVar9.f4648d.n();
                            fVar8.f4762a.f4650e.m();
                            fVar8.f4764c = false;
                        } else {
                            i32 = 0;
                        }
                        fVar8.b(fVar8.f4765d);
                        r.f fVar10 = fVar8.f4762a;
                        fVar10.Z = i32;
                        fVar10.f4643a0 = i32;
                        int iK2 = fVar10.k(i32);
                        int iK3 = fVar8.f4762a.k(1);
                        if (fVar8.f4763b) {
                            fVar8.c();
                        }
                        int iS = fVar8.f4762a.s();
                        z6 = z5;
                        int iT = fVar8.f4762a.t();
                        aVar3 = aVar;
                        fVar8.f4762a.f4648d.f4814h.c(iS);
                        fVar8.f4762a.f4650e.f4814h.c(iT);
                        fVar8.g();
                        if (iK2 == 2 || iK3 == 2) {
                            if (z20) {
                                Iterator<q> it = fVar8.f4766e.iterator();
                                while (it.hasNext()) {
                                    if (!it.next().k()) {
                                        z20 = false;
                                        break;
                                    }
                                }
                            }
                            if (z20 && iK2 == 2) {
                                r.f fVar11 = fVar8.f4762a;
                                fVar11.T[0] = 1;
                                fVar11.N(fVar8.d(fVar11, 0));
                                r.f fVar12 = fVar8.f4762a;
                                fVar12.f4648d.f4811e.c(fVar12.r());
                            }
                            if (z20 && iK3 == 2) {
                                r.f fVar13 = fVar8.f4762a;
                                fVar13.T[1] = 1;
                                fVar13.I(fVar8.d(fVar13, 1));
                                r.f fVar14 = fVar8.f4762a;
                                fVar14.f4650e.f4811e.c(fVar14.l());
                            }
                        } else {
                            aVar2 = aVar2;
                            interfaceC0077b = interfaceC0077b;
                        }
                        r.f fVar15 = fVar8.f4762a;
                        int[] iArr2 = fVar15.T;
                        i10 = iR;
                        if (iArr2[0] == 1 || iArr2[0] == 4) {
                            int iR6 = fVar15.r() + iS;
                            fVar8.f4762a.f4648d.f4815i.c(iR6);
                            fVar8.f4762a.f4648d.f4811e.c(iR6 - iS);
                            fVar8.g();
                            r.f fVar16 = fVar8.f4762a;
                            int[] iArr3 = fVar16.T;
                            if (iArr3[1] == 1 || iArr3[1] == 4) {
                                int iL6 = fVar16.l() + iT;
                                fVar8.f4762a.f4650e.f4815i.c(iL6);
                                fVar8.f4762a.f4650e.f4811e.c(iL6 - iT);
                            }
                            fVar8.g();
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        for (q qVar : fVar8.f4766e) {
                            if (qVar.f4808b != fVar8.f4762a || qVar.f4813g) {
                                qVar.e();
                            }
                        }
                        Iterator<q> it2 = fVar8.f4766e.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z15 = true;
                                break;
                            }
                            q next = it2.next();
                            if (z14 || next.f4808b != fVar8.f4762a) {
                                if (!next.f4814h.f4779j || ((!next.f4815i.f4779j && !(next instanceof s.k)) || (!next.f4811e.f4779j && !(next instanceof s.c) && !(next instanceof s.k)))) {
                                    z15 = false;
                                    break;
                                }
                            }
                        }
                        fVar8.f4762a.J(iK2);
                        fVar8.f4762a.M(iK3);
                        zX = z15;
                        i30 = 1073741824;
                        i11 = 2;
                    }
                    if (zX) {
                        if (mode == i30) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (mode2 == i30) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        fVar5.O(z12, z13);
                    }
                } else {
                    aVar3 = aVar;
                    aVar2 = aVar2;
                    z6 = z5;
                    interfaceC0077b = interfaceC0077b;
                    i10 = iR;
                    zX = false;
                    i11 = 0;
                }
                if (zX || i11 != 2) {
                    i12 = fVar5.D0;
                    if (size > 0) {
                        size3 = fVar5.f4702q0.size();
                        boolean zA0 = fVar5.a0(64);
                        interfaceC0077b6 = fVar5.f4687u0;
                        for (i26 = 0; i26 < size3; i26++) {
                            eVar3 = fVar5.f4702q0.get(i26);
                            if ((eVar3 instanceof r.g) && !(eVar3 instanceof r.a) && !eVar3.F && (!zA0 || (mVar = eVar3.f4648d) == null || (oVar = eVar3.f4650e) == null || !mVar.f4811e.f4779j || !oVar.f4811e.f4779j)) {
                                iK = eVar3.k(0);
                                int iK4 = eVar3.k(1);
                                if (iK == 3 || eVar3.f4674q == 1 || iK4 != 3 || eVar3.f4675r == 1) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                if (z11 && fVar5.a0(1) && !(eVar3 instanceof k)) {
                                    if (iK == 3 && eVar3.f4674q == 0 && iK4 != 3 && !eVar3.x()) {
                                        z11 = true;
                                    }
                                    if (iK4 == 3 && eVar3.f4675r == 0 && iK != 3 && !eVar3.x()) {
                                        z11 = true;
                                    }
                                    if (iK == 3 || iK4 == 3) {
                                        if (eVar3.X > 0.0f) {
                                            z11 = true;
                                        }
                                    }
                                    if (z11) {
                                        bVar.a(interfaceC0077b6, eVar3, 0);
                                    }
                                }
                                if (z11) {
                                    bVar.a(interfaceC0077b6, eVar3, 0);
                                }
                            }
                        }
                        bVar2 = (b) interfaceC0077b6;
                        childCount = bVar2.f957a.getChildCount();
                        for (i27 = 0; i27 < childCount; i27++) {
                            childAt = bVar2.f957a.getChildAt(i27);
                            if (childAt instanceof d) {
                                dVar = (d) childAt;
                                if (dVar.f1087e != null) {
                                    aVar8 = (a) dVar.getLayoutParams();
                                    aVar9 = (a) dVar.f1087e.getLayoutParams();
                                    aVar9.f945p0.f4657h0 = 0;
                                    if (aVar8.f945p0.m() != 1) {
                                        aVar8.f945p0.N(aVar9.f945p0.r());
                                    }
                                    if (aVar8.f945p0.q() != 1) {
                                        aVar8.f945p0.I(aVar9.f945p0.l());
                                    }
                                    aVar9.f945p0.f4657h0 = 8;
                                }
                            }
                        }
                        size4 = bVar2.f957a.f898e.size();
                        if (size4 > 0) {
                            for (i28 = 0; i28 < size4; i28++) {
                                Objects.requireNonNull(bVar2.f957a.f898e.get(i28));
                            }
                        }
                    }
                    bVar.c(fVar5);
                    size2 = bVar.f4747a.size();
                    i13 = i10;
                    if (size > 0) {
                        bVar.b(fVar5, 0, i13, iL);
                    }
                    if (size2 > 0) {
                        if (fVar5.m() == 2) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (fVar5.q() == 2) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        iMax3 = Math.max(fVar5.r(), bVar.f4749c.f4647c0);
                        int iMax10 = Math.max(fVar5.l(), bVar.f4749c.f4649d0);
                        i15 = 0;
                        z9 = false;
                        while (i15 < size2) {
                            eVar2 = bVar.f4747a.get(i15);
                            if (eVar2 instanceof k) {
                                iR4 = eVar2.r();
                                iL4 = eVar2.l();
                                interfaceC0077b5 = interfaceC0077b;
                                boolean zA2 = z9 | bVar.a(interfaceC0077b5, eVar2, 1);
                                iR5 = eVar2.r();
                                z10 = zA2;
                                iL5 = eVar2.l();
                                if (iR5 != iR4) {
                                    eVar2.N(iR5);
                                    if (z7 || eVar2.p() <= iMax3) {
                                        aVar6 = aVar2;
                                    } else {
                                        aVar6 = aVar2;
                                        iMax3 = Math.max(iMax3, eVar2.i(aVar6).d() + eVar2.p());
                                    }
                                    z10 = true;
                                } else {
                                    aVar6 = aVar2;
                                }
                                if (iL5 != iL4) {
                                    eVar2.I(iL5);
                                    if (z8 || eVar2.j() <= iMax10) {
                                        aVar7 = aVar3;
                                    } else {
                                        aVar7 = aVar3;
                                        iMax10 = Math.max(iMax10, eVar2.i(aVar7).d() + eVar2.j());
                                    }
                                    z10 = true;
                                } else {
                                    aVar7 = aVar3;
                                }
                                z9 = z10 | false;
                            } else {
                                aVar7 = aVar3;
                                aVar6 = aVar2;
                                interfaceC0077b5 = interfaceC0077b;
                            }
                            i15++;
                            interfaceC0077b = interfaceC0077b5;
                            aVar2 = aVar6;
                            aVar3 = aVar7;
                            i12 = i12;
                        }
                        int i42 = i12;
                        aVar4 = aVar3;
                        aVar5 = aVar2;
                        interfaceC0077b2 = interfaceC0077b;
                        i16 = 0;
                        i17 = 0;
                        i18 = iMax10;
                        i19 = 2;
                        while (i17 < i19) {
                            boolean z21 = z9;
                            i20 = i16;
                            iMax4 = i18;
                            iMax5 = iMax3;
                            zA = z21;
                            while (i20 < size2) {
                                eVar = bVar.f4747a.get(i20);
                                int i43 = size2;
                                if (((eVar instanceof h) || (eVar instanceof k)) && !(eVar instanceof r.g)) {
                                    fVar2 = fVar5;
                                    if (eVar.f4657h0 == 8 && ((!z6 || !eVar.f4648d.f4811e.f4779j || !eVar.f4650e.f4811e.f4779j) && !(eVar instanceof k))) {
                                        iR2 = eVar.r();
                                        iL2 = eVar.l();
                                        i24 = i13;
                                        int i44 = eVar.f4645b0;
                                        i25 = iL;
                                        zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                        iR3 = eVar.r();
                                        interfaceC0077b4 = interfaceC0077b2;
                                        iL3 = eVar.l();
                                        if (iR3 != iR2) {
                                            eVar.N(iR3);
                                            if (z7 && eVar.p() > iMax5) {
                                                iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                            }
                                            zA = true;
                                        }
                                        if (iL3 != iL2) {
                                            eVar.I(iL3);
                                            if (z8 && eVar.j() > iMax4) {
                                                iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                            }
                                            zA = true;
                                        }
                                        if (!eVar.D && i44 != eVar.f4645b0) {
                                            zA = true;
                                        }
                                    }
                                    i20++;
                                    size2 = i43;
                                    fVar5 = fVar2;
                                    iL = i25;
                                    interfaceC0077b2 = interfaceC0077b4;
                                    i13 = i24;
                                } else {
                                    fVar2 = fVar5;
                                }
                                interfaceC0077b4 = interfaceC0077b2;
                                i24 = i13;
                                i25 = iL;
                                i20++;
                                size2 = i43;
                                fVar5 = fVar2;
                                iL = i25;
                                interfaceC0077b2 = interfaceC0077b4;
                                i13 = i24;
                            }
                            fVar = fVar5;
                            interfaceC0077b3 = interfaceC0077b2;
                            i21 = size2;
                            i22 = i13;
                            i23 = iL;
                            if (!zA) {
                                fVar5 = fVar;
                                break;
                            }
                            i17++;
                            fVar5 = fVar;
                            bVar.b(fVar5, i17, i22, i23);
                            i13 = i22;
                            iL = i23;
                            iMax3 = iMax5;
                            size2 = i21;
                            interfaceC0077b2 = interfaceC0077b3;
                            z9 = false;
                            i19 = 2;
                            i18 = iMax4;
                            i16 = 0;
                        }
                        i14 = i42;
                    } else {
                        i14 = i12;
                    }
                    fVar5.b0(i14);
                }
                int iR7 = this.f899f.r();
                int iL7 = this.f899f.l();
                r.f fVar17 = this.f899f;
                j(i3, i4, iR7, iL7, fVar17.E0, fVar17.F0);
            }
            if (childCount3 == 0) {
                iMax2 = Math.max(0, this.f901h);
            } else {
                iMax2 = i38;
            }
            i7 = 2;
            if (iMin == fVar5.r()) {
                fVar5.f4685s0.f4764c = true;
                i8 = 0;
            } else {
                fVar5.f4685s0.f4764c = true;
                i8 = 0;
            }
            fVar5.Z = i8;
            fVar5.f4643a0 = i8;
            int i45 = this.f902i - i40;
            int[] iArr4 = fVar5.B;
            iArr4[i8] = i45;
            iArr4[1] = this.f903j - i39;
            fVar5.L(i8);
            fVar5.K(i8);
            fVar5.T[i8] = i5;
            fVar5.N(iMin);
            fVar5.T[1] = i7;
            fVar5.I(iMax2);
            fVar5.L(this.f900g - i40);
            fVar5.K(this.f901h - i39);
            fVar5.f4690x0 = iMax8;
            fVar5.f4691y0 = iMax6;
            bVar = fVar5.f4684r0;
            Objects.requireNonNull(bVar);
            aVar = r.d.a.BOTTOM;
            aVar2 = r.d.a.RIGHT;
            interfaceC0077b = fVar5.f4687u0;
            size = fVar5.f4702q0.size();
            iR = fVar5.r();
            iL = fVar5.l();
            zB = j.b(i35, 128);
            if (zB) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (z3) {
                i33 = 0;
                while (true) {
                    if (i33 < size) {
                        eVar4 = fVar5.f4702q0.get(i33);
                        z16 = z3;
                        if (eVar4.m() == 3) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (eVar4.q() == 3) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (z17) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                        if (eVar4.x()) {
                            i33++;
                            z3 = z16;
                        } else {
                            i33++;
                            z3 = z16;
                        }
                        i9 = 1073741824;
                        z4 = false;
                    } else {
                        z4 = z3;
                        i9 = 1073741824;
                    }
                }
            } else {
                z4 = z3;
                i9 = 1073741824;
            }
            z5 = z4 & ((mode != i9 && mode2 == i9) || zB);
            if (z5) {
                iMin2 = Math.min(fVar5.B[0], i37);
                iMin3 = Math.min(fVar5.B[1], i38);
                if (mode == 1073741824) {
                    fVar5.N(iMin2);
                    fVar5.Y();
                }
                if (mode2 == 1073741824) {
                    fVar5.I(iMin3);
                    fVar5.Y();
                }
                if (mode == 1073741824) {
                    aVar3 = aVar;
                    aVar2 = aVar2;
                    z6 = z5;
                    interfaceC0077b = interfaceC0077b;
                    i10 = iR;
                    fVar3 = fVar5.f4685s0;
                    if (fVar3.f4763b) {
                        while (r3.hasNext()) {
                            eVar5.h();
                            eVar5.f4642a = false;
                            m mVar4 = eVar5.f4648d;
                            mVar4.f4811e.f4779j = false;
                            mVar4.f4813g = false;
                            mVar4.n();
                            o oVar4 = eVar5.f4650e;
                            oVar4.f4811e.f4779j = false;
                            oVar4.f4813g = false;
                            oVar4.m();
                        }
                        i29 = 0;
                        fVar3.f4762a.h();
                        r.f fVar18 = fVar3.f4762a;
                        fVar18.f4642a = false;
                        m mVar5 = fVar18.f4648d;
                        mVar5.f4811e.f4779j = false;
                        mVar5.f4813g = false;
                        mVar5.n();
                        o oVar5 = fVar3.f4762a.f4650e;
                        oVar5.f4811e.f4779j = false;
                        oVar5.f4813g = false;
                        oVar5.m();
                        fVar3.c();
                    } else {
                        i29 = 0;
                    }
                    fVar3.b(fVar3.f4765d);
                    r.f fVar19 = fVar3.f4762a;
                    fVar19.Z = i29;
                    fVar19.f4643a0 = i29;
                    fVar19.f4648d.f4814h.c(i29);
                    fVar3.f4762a.f4650e.f4814h.c(i29);
                    i30 = 1073741824;
                    if (mode == 1073741824) {
                        i31 = 1;
                        boolean zX3 = fVar5.X(zB, i29) & true;
                        i11 = 1;
                        zX = zX3;
                    } else {
                        i31 = 1;
                        zX = true;
                        i11 = 0;
                    }
                    if (mode2 == 1073741824) {
                        zX &= fVar5.X(zB, i31);
                        i11++;
                    }
                } else {
                    aVar3 = aVar;
                    aVar2 = aVar2;
                    z6 = z5;
                    interfaceC0077b = interfaceC0077b;
                    i10 = iR;
                    fVar3 = fVar5.f4685s0;
                    if (fVar3.f4763b) {
                        while (r3.hasNext()) {
                            eVar5.h();
                            eVar5.f4642a = false;
                            m mVar6 = eVar5.f4648d;
                            mVar6.f4811e.f4779j = false;
                            mVar6.f4813g = false;
                            mVar6.n();
                            o oVar6 = eVar5.f4650e;
                            oVar6.f4811e.f4779j = false;
                            oVar6.f4813g = false;
                            oVar6.m();
                        }
                        i29 = 0;
                        fVar3.f4762a.h();
                        r.f fVar110 = fVar3.f4762a;
                        fVar110.f4642a = false;
                        m mVar7 = fVar110.f4648d;
                        mVar7.f4811e.f4779j = false;
                        mVar7.f4813g = false;
                        mVar7.n();
                        o oVar7 = fVar3.f4762a.f4650e;
                        oVar7.f4811e.f4779j = false;
                        oVar7.f4813g = false;
                        oVar7.m();
                        fVar3.c();
                    } else {
                        i29 = 0;
                    }
                    fVar3.b(fVar3.f4765d);
                    r.f fVar111 = fVar3.f4762a;
                    fVar111.Z = i29;
                    fVar111.f4643a0 = i29;
                    fVar111.f4648d.f4814h.c(i29);
                    fVar3.f4762a.f4650e.f4814h.c(i29);
                    i30 = 1073741824;
                    if (mode == 1073741824) {
                        i31 = 1;
                        boolean zX4 = fVar5.X(zB, i29) & true;
                        i11 = 1;
                        zX = zX4;
                    } else {
                        i31 = 1;
                        zX = true;
                        i11 = 0;
                    }
                    if (mode2 == 1073741824) {
                        zX &= fVar5.X(zB, i31);
                        i11++;
                    }
                }
                if (zX) {
                    if (mode == i30) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (mode2 == i30) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    fVar5.O(z12, z13);
                }
            } else {
                aVar3 = aVar;
                aVar2 = aVar2;
                z6 = z5;
                interfaceC0077b = interfaceC0077b;
                i10 = iR;
                zX = false;
                i11 = 0;
            }
            if (zX) {
                i12 = fVar5.D0;
                if (size > 0) {
                    size3 = fVar5.f4702q0.size();
                    boolean zA1 = fVar5.a0(64);
                    interfaceC0077b6 = fVar5.f4687u0;
                    while (i26 < size3) {
                        eVar3 = fVar5.f4702q0.get(i26);
                        if (eVar3 instanceof r.g) {
                            iK = eVar3.k(0);
                            int iK5 = eVar3.k(1);
                            if (iK == 3) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                            }
                            if (z11) {
                                bVar.a(interfaceC0077b6, eVar3, 0);
                            }
                        }
                    }
                    bVar2 = (b) interfaceC0077b6;
                    childCount = bVar2.f957a.getChildCount();
                    while (i27 < childCount) {
                        childAt = bVar2.f957a.getChildAt(i27);
                        if (childAt instanceof d) {
                            dVar = (d) childAt;
                            if (dVar.f1087e != null) {
                                aVar8 = (a) dVar.getLayoutParams();
                                aVar9 = (a) dVar.f1087e.getLayoutParams();
                                aVar9.f945p0.f4657h0 = 0;
                                if (aVar8.f945p0.m() != 1) {
                                    aVar8.f945p0.N(aVar9.f945p0.r());
                                }
                                if (aVar8.f945p0.q() != 1) {
                                    aVar8.f945p0.I(aVar9.f945p0.l());
                                }
                                aVar9.f945p0.f4657h0 = 8;
                            }
                        }
                    }
                    size4 = bVar2.f957a.f898e.size();
                    if (size4 > 0) {
                        while (i28 < size4) {
                            Objects.requireNonNull(bVar2.f957a.f898e.get(i28));
                        }
                    }
                }
                bVar.c(fVar5);
                size2 = bVar.f4747a.size();
                i13 = i10;
                if (size > 0) {
                    bVar.b(fVar5, 0, i13, iL);
                }
                if (size2 > 0) {
                    if (fVar5.m() == 2) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (fVar5.q() == 2) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    iMax3 = Math.max(fVar5.r(), bVar.f4749c.f4647c0);
                    int iMax11 = Math.max(fVar5.l(), bVar.f4749c.f4649d0);
                    i15 = 0;
                    z9 = false;
                    while (i15 < size2) {
                        eVar2 = bVar.f4747a.get(i15);
                        if (eVar2 instanceof k) {
                            aVar7 = aVar3;
                            aVar6 = aVar2;
                            interfaceC0077b5 = interfaceC0077b;
                        } else {
                            iR4 = eVar2.r();
                            iL4 = eVar2.l();
                            interfaceC0077b5 = interfaceC0077b;
                            boolean zA3 = z9 | bVar.a(interfaceC0077b5, eVar2, 1);
                            iR5 = eVar2.r();
                            z10 = zA3;
                            iL5 = eVar2.l();
                            if (iR5 != iR4) {
                                eVar2.N(iR5);
                                if (z7) {
                                    aVar6 = aVar2;
                                } else {
                                    aVar6 = aVar2;
                                }
                                z10 = true;
                            } else {
                                aVar6 = aVar2;
                            }
                            if (iL5 != iL4) {
                                eVar2.I(iL5);
                                if (z8) {
                                    aVar7 = aVar3;
                                } else {
                                    aVar7 = aVar3;
                                }
                                z10 = true;
                            } else {
                                aVar7 = aVar3;
                            }
                            z9 = z10 | false;
                        }
                        i15++;
                        interfaceC0077b = interfaceC0077b5;
                        aVar2 = aVar6;
                        aVar3 = aVar7;
                        i12 = i12;
                    }
                    int i46 = i12;
                    aVar4 = aVar3;
                    aVar5 = aVar2;
                    interfaceC0077b2 = interfaceC0077b;
                    i16 = 0;
                    i17 = 0;
                    i18 = iMax11;
                    i19 = 2;
                    while (i17 < i19) {
                        boolean z22 = z9;
                        i20 = i16;
                        iMax4 = i18;
                        iMax5 = iMax3;
                        zA = z22;
                        while (i20 < size2) {
                            eVar = bVar.f4747a.get(i20);
                            int i47 = size2;
                            if (eVar instanceof h) {
                                fVar2 = fVar5;
                                if (eVar.f4657h0 == 8) {
                                    interfaceC0077b4 = interfaceC0077b2;
                                    i24 = i13;
                                    i25 = iL;
                                } else {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    i24 = i13;
                                    int i48 = eVar.f4645b0;
                                    i25 = iL;
                                    zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                    iR3 = eVar.r();
                                    interfaceC0077b4 = interfaceC0077b2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.N(iR3);
                                        if (z7) {
                                            iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                        }
                                        zA = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.I(iL3);
                                        if (z8) {
                                            iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                        }
                                        zA = true;
                                    }
                                    if (!eVar.D) {
                                    }
                                }
                            } else {
                                fVar2 = fVar5;
                                if (eVar.f4657h0 == 8) {
                                    interfaceC0077b4 = interfaceC0077b2;
                                    i24 = i13;
                                    i25 = iL;
                                } else {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    i24 = i13;
                                    int i49 = eVar.f4645b0;
                                    i25 = iL;
                                    zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                    iR3 = eVar.r();
                                    interfaceC0077b4 = interfaceC0077b2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.N(iR3);
                                        if (z7) {
                                            iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                        }
                                        zA = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.I(iL3);
                                        if (z8) {
                                            iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                        }
                                        zA = true;
                                    }
                                    if (!eVar.D) {
                                    }
                                }
                            }
                            i20++;
                            size2 = i47;
                            fVar5 = fVar2;
                            iL = i25;
                            interfaceC0077b2 = interfaceC0077b4;
                            i13 = i24;
                        }
                        fVar = fVar5;
                        interfaceC0077b3 = interfaceC0077b2;
                        i21 = size2;
                        i22 = i13;
                        i23 = iL;
                        if (!zA) {
                            fVar5 = fVar;
                            break;
                        }
                        i17++;
                        fVar5 = fVar;
                        bVar.b(fVar5, i17, i22, i23);
                        i13 = i22;
                        iL = i23;
                        iMax3 = iMax5;
                        size2 = i21;
                        interfaceC0077b2 = interfaceC0077b3;
                        z9 = false;
                        i19 = 2;
                        i18 = iMax4;
                        i16 = 0;
                    }
                    i14 = i46;
                } else {
                    i14 = i12;
                }
                fVar5.b0(i14);
            } else {
                i12 = fVar5.D0;
                if (size > 0) {
                    size3 = fVar5.f4702q0.size();
                    boolean zA4 = fVar5.a0(64);
                    interfaceC0077b6 = fVar5.f4687u0;
                    while (i26 < size3) {
                        eVar3 = fVar5.f4702q0.get(i26);
                        if (eVar3 instanceof r.g) {
                            iK = eVar3.k(0);
                            int iK6 = eVar3.k(1);
                            if (iK == 3) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                            }
                            if (z11) {
                                bVar.a(interfaceC0077b6, eVar3, 0);
                            }
                        }
                    }
                    bVar2 = (b) interfaceC0077b6;
                    childCount = bVar2.f957a.getChildCount();
                    while (i27 < childCount) {
                        childAt = bVar2.f957a.getChildAt(i27);
                        if (childAt instanceof d) {
                            dVar = (d) childAt;
                            if (dVar.f1087e != null) {
                                aVar8 = (a) dVar.getLayoutParams();
                                aVar9 = (a) dVar.f1087e.getLayoutParams();
                                aVar9.f945p0.f4657h0 = 0;
                                if (aVar8.f945p0.m() != 1) {
                                    aVar8.f945p0.N(aVar9.f945p0.r());
                                }
                                if (aVar8.f945p0.q() != 1) {
                                    aVar8.f945p0.I(aVar9.f945p0.l());
                                }
                                aVar9.f945p0.f4657h0 = 8;
                            }
                        }
                    }
                    size4 = bVar2.f957a.f898e.size();
                    if (size4 > 0) {
                        while (i28 < size4) {
                            Objects.requireNonNull(bVar2.f957a.f898e.get(i28));
                        }
                    }
                }
                bVar.c(fVar5);
                size2 = bVar.f4747a.size();
                i13 = i10;
                if (size > 0) {
                    bVar.b(fVar5, 0, i13, iL);
                }
                if (size2 > 0) {
                    if (fVar5.m() == 2) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (fVar5.q() == 2) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    iMax3 = Math.max(fVar5.r(), bVar.f4749c.f4647c0);
                    int iMax12 = Math.max(fVar5.l(), bVar.f4749c.f4649d0);
                    i15 = 0;
                    z9 = false;
                    while (i15 < size2) {
                        eVar2 = bVar.f4747a.get(i15);
                        if (eVar2 instanceof k) {
                            aVar7 = aVar3;
                            aVar6 = aVar2;
                            interfaceC0077b5 = interfaceC0077b;
                        } else {
                            iR4 = eVar2.r();
                            iL4 = eVar2.l();
                            interfaceC0077b5 = interfaceC0077b;
                            boolean zA5 = z9 | bVar.a(interfaceC0077b5, eVar2, 1);
                            iR5 = eVar2.r();
                            z10 = zA5;
                            iL5 = eVar2.l();
                            if (iR5 != iR4) {
                                eVar2.N(iR5);
                                if (z7) {
                                    aVar6 = aVar2;
                                } else {
                                    aVar6 = aVar2;
                                }
                                z10 = true;
                            } else {
                                aVar6 = aVar2;
                            }
                            if (iL5 != iL4) {
                                eVar2.I(iL5);
                                if (z8) {
                                    aVar7 = aVar3;
                                } else {
                                    aVar7 = aVar3;
                                }
                                z10 = true;
                            } else {
                                aVar7 = aVar3;
                            }
                            z9 = z10 | false;
                        }
                        i15++;
                        interfaceC0077b = interfaceC0077b5;
                        aVar2 = aVar6;
                        aVar3 = aVar7;
                        i12 = i12;
                    }
                    int i410 = i12;
                    aVar4 = aVar3;
                    aVar5 = aVar2;
                    interfaceC0077b2 = interfaceC0077b;
                    i16 = 0;
                    i17 = 0;
                    i18 = iMax12;
                    i19 = 2;
                    while (i17 < i19) {
                        boolean z23 = z9;
                        i20 = i16;
                        iMax4 = i18;
                        iMax5 = iMax3;
                        zA = z23;
                        while (i20 < size2) {
                            eVar = bVar.f4747a.get(i20);
                            int i411 = size2;
                            if (eVar instanceof h) {
                                fVar2 = fVar5;
                                if (eVar.f4657h0 == 8) {
                                    interfaceC0077b4 = interfaceC0077b2;
                                    i24 = i13;
                                    i25 = iL;
                                } else {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    i24 = i13;
                                    int i412 = eVar.f4645b0;
                                    i25 = iL;
                                    zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                    iR3 = eVar.r();
                                    interfaceC0077b4 = interfaceC0077b2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.N(iR3);
                                        if (z7) {
                                            iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                        }
                                        zA = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.I(iL3);
                                        if (z8) {
                                            iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                        }
                                        zA = true;
                                    }
                                    if (!eVar.D) {
                                    }
                                }
                            } else {
                                fVar2 = fVar5;
                                if (eVar.f4657h0 == 8) {
                                    interfaceC0077b4 = interfaceC0077b2;
                                    i24 = i13;
                                    i25 = iL;
                                } else {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    i24 = i13;
                                    int i413 = eVar.f4645b0;
                                    i25 = iL;
                                    zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                    iR3 = eVar.r();
                                    interfaceC0077b4 = interfaceC0077b2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.N(iR3);
                                        if (z7) {
                                            iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                        }
                                        zA = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.I(iL3);
                                        if (z8) {
                                            iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                        }
                                        zA = true;
                                    }
                                    if (!eVar.D) {
                                    }
                                }
                            }
                            i20++;
                            size2 = i411;
                            fVar5 = fVar2;
                            iL = i25;
                            interfaceC0077b2 = interfaceC0077b4;
                            i13 = i24;
                        }
                        fVar = fVar5;
                        interfaceC0077b3 = interfaceC0077b2;
                        i21 = size2;
                        i22 = i13;
                        i23 = iL;
                        if (!zA) {
                            fVar5 = fVar;
                            break;
                        }
                        i17++;
                        fVar5 = fVar;
                        bVar.b(fVar5, i17, i22, i23);
                        i13 = i22;
                        iL = i23;
                        iMax3 = iMax5;
                        size2 = i21;
                        interfaceC0077b2 = interfaceC0077b3;
                        z9 = false;
                        i19 = 2;
                        i18 = iMax4;
                        i16 = 0;
                    }
                    i14 = i410;
                } else {
                    i14 = i12;
                }
                fVar5.b0(i14);
            }
            int iR8 = this.f899f.r();
            int iL8 = this.f899f.l();
            r.f fVar112 = this.f899f;
            j(i3, i4, iR8, iL8, fVar112.E0, fVar112.F0);
        }
        iMax = childCount3 == 0 ? Math.max(0, this.f900g) : i37;
        iMin = iMax;
        i5 = 2;
        i6 = Integer.MIN_VALUE;
        if (mode2 != i6) {
            if (mode2 != 0) {
                if (mode2 != 1073741824) {
                    i7 = 1;
                    iMax2 = 0;
                } else {
                    iMax2 = Math.min(this.f903j - i39, i38);
                    i7 = 1;
                }
            } else if (childCount3 == 0) {
                iMax2 = Math.max(0, this.f901h);
            } else {
                iMax2 = 0;
            }
            if (iMin == fVar5.r()) {
                fVar5.f4685s0.f4764c = true;
                i8 = 0;
            } else {
                fVar5.f4685s0.f4764c = true;
                i8 = 0;
            }
            fVar5.Z = i8;
            fVar5.f4643a0 = i8;
            int i414 = this.f902i - i40;
            int[] iArr5 = fVar5.B;
            iArr5[i8] = i414;
            iArr5[1] = this.f903j - i39;
            fVar5.L(i8);
            fVar5.K(i8);
            fVar5.T[i8] = i5;
            fVar5.N(iMin);
            fVar5.T[1] = i7;
            fVar5.I(iMax2);
            fVar5.L(this.f900g - i40);
            fVar5.K(this.f901h - i39);
            fVar5.f4690x0 = iMax8;
            fVar5.f4691y0 = iMax6;
            bVar = fVar5.f4684r0;
            Objects.requireNonNull(bVar);
            aVar = r.d.a.BOTTOM;
            aVar2 = r.d.a.RIGHT;
            interfaceC0077b = fVar5.f4687u0;
            size = fVar5.f4702q0.size();
            iR = fVar5.r();
            iL = fVar5.l();
            zB = j.b(i35, 128);
            if (zB) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (z3) {
                i33 = 0;
                while (true) {
                    if (i33 < size) {
                        eVar4 = fVar5.f4702q0.get(i33);
                        z16 = z3;
                        if (eVar4.m() == 3) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (eVar4.q() == 3) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (z17) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                        if (eVar4.x()) {
                            i33++;
                            z3 = z16;
                        } else {
                            i33++;
                            z3 = z16;
                        }
                        i9 = 1073741824;
                        z4 = false;
                    } else {
                        z4 = z3;
                        i9 = 1073741824;
                    }
                }
            } else {
                z4 = z3;
                i9 = 1073741824;
            }
            z5 = z4 & ((mode != i9 && mode2 == i9) || zB);
            if (z5) {
                iMin2 = Math.min(fVar5.B[0], i37);
                iMin3 = Math.min(fVar5.B[1], i38);
                if (mode == 1073741824) {
                    fVar5.N(iMin2);
                    fVar5.Y();
                }
                if (mode2 == 1073741824) {
                    fVar5.I(iMin3);
                    fVar5.Y();
                }
                if (mode == 1073741824) {
                    aVar3 = aVar;
                    aVar2 = aVar2;
                    z6 = z5;
                    interfaceC0077b = interfaceC0077b;
                    i10 = iR;
                    fVar3 = fVar5.f4685s0;
                    if (fVar3.f4763b) {
                        while (r3.hasNext()) {
                            eVar5.h();
                            eVar5.f4642a = false;
                            m mVar8 = eVar5.f4648d;
                            mVar8.f4811e.f4779j = false;
                            mVar8.f4813g = false;
                            mVar8.n();
                            o oVar8 = eVar5.f4650e;
                            oVar8.f4811e.f4779j = false;
                            oVar8.f4813g = false;
                            oVar8.m();
                        }
                        i29 = 0;
                        fVar3.f4762a.h();
                        r.f fVar113 = fVar3.f4762a;
                        fVar113.f4642a = false;
                        m mVar9 = fVar113.f4648d;
                        mVar9.f4811e.f4779j = false;
                        mVar9.f4813g = false;
                        mVar9.n();
                        o oVar9 = fVar3.f4762a.f4650e;
                        oVar9.f4811e.f4779j = false;
                        oVar9.f4813g = false;
                        oVar9.m();
                        fVar3.c();
                    } else {
                        i29 = 0;
                    }
                    fVar3.b(fVar3.f4765d);
                    r.f fVar114 = fVar3.f4762a;
                    fVar114.Z = i29;
                    fVar114.f4643a0 = i29;
                    fVar114.f4648d.f4814h.c(i29);
                    fVar3.f4762a.f4650e.f4814h.c(i29);
                    i30 = 1073741824;
                    if (mode == 1073741824) {
                        i31 = 1;
                        boolean zX5 = fVar5.X(zB, i29) & true;
                        i11 = 1;
                        zX = zX5;
                    } else {
                        i31 = 1;
                        zX = true;
                        i11 = 0;
                    }
                    if (mode2 == 1073741824) {
                        zX &= fVar5.X(zB, i31);
                        i11++;
                    }
                } else {
                    aVar3 = aVar;
                    aVar2 = aVar2;
                    z6 = z5;
                    interfaceC0077b = interfaceC0077b;
                    i10 = iR;
                    fVar3 = fVar5.f4685s0;
                    if (fVar3.f4763b) {
                        while (r3.hasNext()) {
                            eVar5.h();
                            eVar5.f4642a = false;
                            m mVar10 = eVar5.f4648d;
                            mVar10.f4811e.f4779j = false;
                            mVar10.f4813g = false;
                            mVar10.n();
                            o oVar10 = eVar5.f4650e;
                            oVar10.f4811e.f4779j = false;
                            oVar10.f4813g = false;
                            oVar10.m();
                        }
                        i29 = 0;
                        fVar3.f4762a.h();
                        r.f fVar115 = fVar3.f4762a;
                        fVar115.f4642a = false;
                        m mVar11 = fVar115.f4648d;
                        mVar11.f4811e.f4779j = false;
                        mVar11.f4813g = false;
                        mVar11.n();
                        o oVar11 = fVar3.f4762a.f4650e;
                        oVar11.f4811e.f4779j = false;
                        oVar11.f4813g = false;
                        oVar11.m();
                        fVar3.c();
                    } else {
                        i29 = 0;
                    }
                    fVar3.b(fVar3.f4765d);
                    r.f fVar116 = fVar3.f4762a;
                    fVar116.Z = i29;
                    fVar116.f4643a0 = i29;
                    fVar116.f4648d.f4814h.c(i29);
                    fVar3.f4762a.f4650e.f4814h.c(i29);
                    i30 = 1073741824;
                    if (mode == 1073741824) {
                        i31 = 1;
                        boolean zX6 = fVar5.X(zB, i29) & true;
                        i11 = 1;
                        zX = zX6;
                    } else {
                        i31 = 1;
                        zX = true;
                        i11 = 0;
                    }
                    if (mode2 == 1073741824) {
                        zX &= fVar5.X(zB, i31);
                        i11++;
                    }
                }
                if (zX) {
                    if (mode == i30) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (mode2 == i30) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    fVar5.O(z12, z13);
                }
            } else {
                aVar3 = aVar;
                aVar2 = aVar2;
                z6 = z5;
                interfaceC0077b = interfaceC0077b;
                i10 = iR;
                zX = false;
                i11 = 0;
            }
            if (zX) {
                i12 = fVar5.D0;
                if (size > 0) {
                    size3 = fVar5.f4702q0.size();
                    boolean zA6 = fVar5.a0(64);
                    interfaceC0077b6 = fVar5.f4687u0;
                    while (i26 < size3) {
                        eVar3 = fVar5.f4702q0.get(i26);
                        if (eVar3 instanceof r.g) {
                            iK = eVar3.k(0);
                            int iK7 = eVar3.k(1);
                            if (iK == 3) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                            }
                            if (z11) {
                                bVar.a(interfaceC0077b6, eVar3, 0);
                            }
                        }
                    }
                    bVar2 = (b) interfaceC0077b6;
                    childCount = bVar2.f957a.getChildCount();
                    while (i27 < childCount) {
                        childAt = bVar2.f957a.getChildAt(i27);
                        if (childAt instanceof d) {
                            dVar = (d) childAt;
                            if (dVar.f1087e != null) {
                                aVar8 = (a) dVar.getLayoutParams();
                                aVar9 = (a) dVar.f1087e.getLayoutParams();
                                aVar9.f945p0.f4657h0 = 0;
                                if (aVar8.f945p0.m() != 1) {
                                    aVar8.f945p0.N(aVar9.f945p0.r());
                                }
                                if (aVar8.f945p0.q() != 1) {
                                    aVar8.f945p0.I(aVar9.f945p0.l());
                                }
                                aVar9.f945p0.f4657h0 = 8;
                            }
                        }
                    }
                    size4 = bVar2.f957a.f898e.size();
                    if (size4 > 0) {
                        while (i28 < size4) {
                            Objects.requireNonNull(bVar2.f957a.f898e.get(i28));
                        }
                    }
                }
                bVar.c(fVar5);
                size2 = bVar.f4747a.size();
                i13 = i10;
                if (size > 0) {
                    bVar.b(fVar5, 0, i13, iL);
                }
                if (size2 > 0) {
                    if (fVar5.m() == 2) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (fVar5.q() == 2) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    iMax3 = Math.max(fVar5.r(), bVar.f4749c.f4647c0);
                    int iMax13 = Math.max(fVar5.l(), bVar.f4749c.f4649d0);
                    i15 = 0;
                    z9 = false;
                    while (i15 < size2) {
                        eVar2 = bVar.f4747a.get(i15);
                        if (eVar2 instanceof k) {
                            aVar7 = aVar3;
                            aVar6 = aVar2;
                            interfaceC0077b5 = interfaceC0077b;
                        } else {
                            iR4 = eVar2.r();
                            iL4 = eVar2.l();
                            interfaceC0077b5 = interfaceC0077b;
                            boolean zA7 = z9 | bVar.a(interfaceC0077b5, eVar2, 1);
                            iR5 = eVar2.r();
                            z10 = zA7;
                            iL5 = eVar2.l();
                            if (iR5 != iR4) {
                                eVar2.N(iR5);
                                if (z7) {
                                    aVar6 = aVar2;
                                } else {
                                    aVar6 = aVar2;
                                }
                                z10 = true;
                            } else {
                                aVar6 = aVar2;
                            }
                            if (iL5 != iL4) {
                                eVar2.I(iL5);
                                if (z8) {
                                    aVar7 = aVar3;
                                } else {
                                    aVar7 = aVar3;
                                }
                                z10 = true;
                            } else {
                                aVar7 = aVar3;
                            }
                            z9 = z10 | false;
                        }
                        i15++;
                        interfaceC0077b = interfaceC0077b5;
                        aVar2 = aVar6;
                        aVar3 = aVar7;
                        i12 = i12;
                    }
                    int i415 = i12;
                    aVar4 = aVar3;
                    aVar5 = aVar2;
                    interfaceC0077b2 = interfaceC0077b;
                    i16 = 0;
                    i17 = 0;
                    i18 = iMax13;
                    i19 = 2;
                    while (i17 < i19) {
                        boolean z24 = z9;
                        i20 = i16;
                        iMax4 = i18;
                        iMax5 = iMax3;
                        zA = z24;
                        while (i20 < size2) {
                            eVar = bVar.f4747a.get(i20);
                            int i416 = size2;
                            if (eVar instanceof h) {
                                fVar2 = fVar5;
                                if (eVar.f4657h0 == 8) {
                                    interfaceC0077b4 = interfaceC0077b2;
                                    i24 = i13;
                                    i25 = iL;
                                } else {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    i24 = i13;
                                    int i417 = eVar.f4645b0;
                                    i25 = iL;
                                    zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                    iR3 = eVar.r();
                                    interfaceC0077b4 = interfaceC0077b2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.N(iR3);
                                        if (z7) {
                                            iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                        }
                                        zA = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.I(iL3);
                                        if (z8) {
                                            iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                        }
                                        zA = true;
                                    }
                                    if (!eVar.D) {
                                    }
                                }
                            } else {
                                fVar2 = fVar5;
                                if (eVar.f4657h0 == 8) {
                                    interfaceC0077b4 = interfaceC0077b2;
                                    i24 = i13;
                                    i25 = iL;
                                } else {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    i24 = i13;
                                    int i418 = eVar.f4645b0;
                                    i25 = iL;
                                    zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                    iR3 = eVar.r();
                                    interfaceC0077b4 = interfaceC0077b2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.N(iR3);
                                        if (z7) {
                                            iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                        }
                                        zA = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.I(iL3);
                                        if (z8) {
                                            iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                        }
                                        zA = true;
                                    }
                                    if (!eVar.D) {
                                    }
                                }
                            }
                            i20++;
                            size2 = i416;
                            fVar5 = fVar2;
                            iL = i25;
                            interfaceC0077b2 = interfaceC0077b4;
                            i13 = i24;
                        }
                        fVar = fVar5;
                        interfaceC0077b3 = interfaceC0077b2;
                        i21 = size2;
                        i22 = i13;
                        i23 = iL;
                        if (!zA) {
                            fVar5 = fVar;
                            break;
                        }
                        i17++;
                        fVar5 = fVar;
                        bVar.b(fVar5, i17, i22, i23);
                        i13 = i22;
                        iL = i23;
                        iMax3 = iMax5;
                        size2 = i21;
                        interfaceC0077b2 = interfaceC0077b3;
                        z9 = false;
                        i19 = 2;
                        i18 = iMax4;
                        i16 = 0;
                    }
                    i14 = i415;
                } else {
                    i14 = i12;
                }
                fVar5.b0(i14);
            } else {
                i12 = fVar5.D0;
                if (size > 0) {
                    size3 = fVar5.f4702q0.size();
                    boolean zA8 = fVar5.a0(64);
                    interfaceC0077b6 = fVar5.f4687u0;
                    while (i26 < size3) {
                        eVar3 = fVar5.f4702q0.get(i26);
                        if (eVar3 instanceof r.g) {
                            iK = eVar3.k(0);
                            int iK8 = eVar3.k(1);
                            if (iK == 3) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                            }
                            if (z11) {
                                bVar.a(interfaceC0077b6, eVar3, 0);
                            }
                        }
                    }
                    bVar2 = (b) interfaceC0077b6;
                    childCount = bVar2.f957a.getChildCount();
                    while (i27 < childCount) {
                        childAt = bVar2.f957a.getChildAt(i27);
                        if (childAt instanceof d) {
                            dVar = (d) childAt;
                            if (dVar.f1087e != null) {
                                aVar8 = (a) dVar.getLayoutParams();
                                aVar9 = (a) dVar.f1087e.getLayoutParams();
                                aVar9.f945p0.f4657h0 = 0;
                                if (aVar8.f945p0.m() != 1) {
                                    aVar8.f945p0.N(aVar9.f945p0.r());
                                }
                                if (aVar8.f945p0.q() != 1) {
                                    aVar8.f945p0.I(aVar9.f945p0.l());
                                }
                                aVar9.f945p0.f4657h0 = 8;
                            }
                        }
                    }
                    size4 = bVar2.f957a.f898e.size();
                    if (size4 > 0) {
                        while (i28 < size4) {
                            Objects.requireNonNull(bVar2.f957a.f898e.get(i28));
                        }
                    }
                }
                bVar.c(fVar5);
                size2 = bVar.f4747a.size();
                i13 = i10;
                if (size > 0) {
                    bVar.b(fVar5, 0, i13, iL);
                }
                if (size2 > 0) {
                    if (fVar5.m() == 2) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (fVar5.q() == 2) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    iMax3 = Math.max(fVar5.r(), bVar.f4749c.f4647c0);
                    int iMax14 = Math.max(fVar5.l(), bVar.f4749c.f4649d0);
                    i15 = 0;
                    z9 = false;
                    while (i15 < size2) {
                        eVar2 = bVar.f4747a.get(i15);
                        if (eVar2 instanceof k) {
                            aVar7 = aVar3;
                            aVar6 = aVar2;
                            interfaceC0077b5 = interfaceC0077b;
                        } else {
                            iR4 = eVar2.r();
                            iL4 = eVar2.l();
                            interfaceC0077b5 = interfaceC0077b;
                            boolean zA9 = z9 | bVar.a(interfaceC0077b5, eVar2, 1);
                            iR5 = eVar2.r();
                            z10 = zA9;
                            iL5 = eVar2.l();
                            if (iR5 != iR4) {
                                eVar2.N(iR5);
                                if (z7) {
                                    aVar6 = aVar2;
                                } else {
                                    aVar6 = aVar2;
                                }
                                z10 = true;
                            } else {
                                aVar6 = aVar2;
                            }
                            if (iL5 != iL4) {
                                eVar2.I(iL5);
                                if (z8) {
                                    aVar7 = aVar3;
                                } else {
                                    aVar7 = aVar3;
                                }
                                z10 = true;
                            } else {
                                aVar7 = aVar3;
                            }
                            z9 = z10 | false;
                        }
                        i15++;
                        interfaceC0077b = interfaceC0077b5;
                        aVar2 = aVar6;
                        aVar3 = aVar7;
                        i12 = i12;
                    }
                    int i419 = i12;
                    aVar4 = aVar3;
                    aVar5 = aVar2;
                    interfaceC0077b2 = interfaceC0077b;
                    i16 = 0;
                    i17 = 0;
                    i18 = iMax14;
                    i19 = 2;
                    while (i17 < i19) {
                        boolean z25 = z9;
                        i20 = i16;
                        iMax4 = i18;
                        iMax5 = iMax3;
                        zA = z25;
                        while (i20 < size2) {
                            eVar = bVar.f4747a.get(i20);
                            int i4110 = size2;
                            if (eVar instanceof h) {
                                fVar2 = fVar5;
                                if (eVar.f4657h0 == 8) {
                                    interfaceC0077b4 = interfaceC0077b2;
                                    i24 = i13;
                                    i25 = iL;
                                } else {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    i24 = i13;
                                    int i4111 = eVar.f4645b0;
                                    i25 = iL;
                                    zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                    iR3 = eVar.r();
                                    interfaceC0077b4 = interfaceC0077b2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.N(iR3);
                                        if (z7) {
                                            iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                        }
                                        zA = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.I(iL3);
                                        if (z8) {
                                            iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                        }
                                        zA = true;
                                    }
                                    if (!eVar.D) {
                                    }
                                }
                            } else {
                                fVar2 = fVar5;
                                if (eVar.f4657h0 == 8) {
                                    interfaceC0077b4 = interfaceC0077b2;
                                    i24 = i13;
                                    i25 = iL;
                                } else {
                                    iR2 = eVar.r();
                                    iL2 = eVar.l();
                                    i24 = i13;
                                    int i4112 = eVar.f4645b0;
                                    i25 = iL;
                                    zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                    iR3 = eVar.r();
                                    interfaceC0077b4 = interfaceC0077b2;
                                    iL3 = eVar.l();
                                    if (iR3 != iR2) {
                                        eVar.N(iR3);
                                        if (z7) {
                                            iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                        }
                                        zA = true;
                                    }
                                    if (iL3 != iL2) {
                                        eVar.I(iL3);
                                        if (z8) {
                                            iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                        }
                                        zA = true;
                                    }
                                    if (!eVar.D) {
                                    }
                                }
                            }
                            i20++;
                            size2 = i4110;
                            fVar5 = fVar2;
                            iL = i25;
                            interfaceC0077b2 = interfaceC0077b4;
                            i13 = i24;
                        }
                        fVar = fVar5;
                        interfaceC0077b3 = interfaceC0077b2;
                        i21 = size2;
                        i22 = i13;
                        i23 = iL;
                        if (!zA) {
                            fVar5 = fVar;
                            break;
                        }
                        i17++;
                        fVar5 = fVar;
                        bVar.b(fVar5, i17, i22, i23);
                        i13 = i22;
                        iL = i23;
                        iMax3 = iMax5;
                        size2 = i21;
                        interfaceC0077b2 = interfaceC0077b3;
                        z9 = false;
                        i19 = 2;
                        i18 = iMax4;
                        i16 = 0;
                    }
                    i14 = i419;
                } else {
                    i14 = i12;
                }
                fVar5.b0(i14);
            }
            int iR9 = this.f899f.r();
            int iL9 = this.f899f.l();
            r.f fVar117 = this.f899f;
            j(i3, i4, iR9, iL9, fVar117.E0, fVar117.F0);
        }
        if (childCount3 == 0) {
            iMax2 = Math.max(0, this.f901h);
        } else {
            iMax2 = i38;
        }
        i7 = 2;
        if (iMin == fVar5.r()) {
            fVar5.f4685s0.f4764c = true;
            i8 = 0;
        } else {
            fVar5.f4685s0.f4764c = true;
            i8 = 0;
        }
        fVar5.Z = i8;
        fVar5.f4643a0 = i8;
        int i4113 = this.f902i - i40;
        int[] iArr6 = fVar5.B;
        iArr6[i8] = i4113;
        iArr6[1] = this.f903j - i39;
        fVar5.L(i8);
        fVar5.K(i8);
        fVar5.T[i8] = i5;
        fVar5.N(iMin);
        fVar5.T[1] = i7;
        fVar5.I(iMax2);
        fVar5.L(this.f900g - i40);
        fVar5.K(this.f901h - i39);
        fVar5.f4690x0 = iMax8;
        fVar5.f4691y0 = iMax6;
        bVar = fVar5.f4684r0;
        Objects.requireNonNull(bVar);
        aVar = r.d.a.BOTTOM;
        aVar2 = r.d.a.RIGHT;
        interfaceC0077b = fVar5.f4687u0;
        size = fVar5.f4702q0.size();
        iR = fVar5.r();
        iL = fVar5.l();
        zB = j.b(i35, 128);
        if (zB) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (z3) {
            i33 = 0;
            while (true) {
                if (i33 < size) {
                    eVar4 = fVar5.f4702q0.get(i33);
                    z16 = z3;
                    if (eVar4.m() == 3) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (eVar4.q() == 3) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (z17) {
                        z19 = false;
                    } else {
                        z19 = false;
                    }
                    if (eVar4.x()) {
                        i33++;
                        z3 = z16;
                    } else {
                        i33++;
                        z3 = z16;
                    }
                    i9 = 1073741824;
                    z4 = false;
                } else {
                    z4 = z3;
                    i9 = 1073741824;
                }
            }
        } else {
            z4 = z3;
            i9 = 1073741824;
        }
        z5 = z4 & ((mode != i9 && mode2 == i9) || zB);
        if (z5) {
            iMin2 = Math.min(fVar5.B[0], i37);
            iMin3 = Math.min(fVar5.B[1], i38);
            if (mode == 1073741824) {
                fVar5.N(iMin2);
                fVar5.Y();
            }
            if (mode2 == 1073741824) {
                fVar5.I(iMin3);
                fVar5.Y();
            }
            if (mode == 1073741824) {
                aVar3 = aVar;
                aVar2 = aVar2;
                z6 = z5;
                interfaceC0077b = interfaceC0077b;
                i10 = iR;
                fVar3 = fVar5.f4685s0;
                if (fVar3.f4763b) {
                    while (r3.hasNext()) {
                        eVar5.h();
                        eVar5.f4642a = false;
                        m mVar12 = eVar5.f4648d;
                        mVar12.f4811e.f4779j = false;
                        mVar12.f4813g = false;
                        mVar12.n();
                        o oVar12 = eVar5.f4650e;
                        oVar12.f4811e.f4779j = false;
                        oVar12.f4813g = false;
                        oVar12.m();
                    }
                    i29 = 0;
                    fVar3.f4762a.h();
                    r.f fVar118 = fVar3.f4762a;
                    fVar118.f4642a = false;
                    m mVar13 = fVar118.f4648d;
                    mVar13.f4811e.f4779j = false;
                    mVar13.f4813g = false;
                    mVar13.n();
                    o oVar13 = fVar3.f4762a.f4650e;
                    oVar13.f4811e.f4779j = false;
                    oVar13.f4813g = false;
                    oVar13.m();
                    fVar3.c();
                } else {
                    i29 = 0;
                }
                fVar3.b(fVar3.f4765d);
                r.f fVar119 = fVar3.f4762a;
                fVar119.Z = i29;
                fVar119.f4643a0 = i29;
                fVar119.f4648d.f4814h.c(i29);
                fVar3.f4762a.f4650e.f4814h.c(i29);
                i30 = 1073741824;
                if (mode == 1073741824) {
                    i31 = 1;
                    boolean zX7 = fVar5.X(zB, i29) & true;
                    i11 = 1;
                    zX = zX7;
                } else {
                    i31 = 1;
                    zX = true;
                    i11 = 0;
                }
                if (mode2 == 1073741824) {
                    zX &= fVar5.X(zB, i31);
                    i11++;
                }
            } else {
                aVar3 = aVar;
                aVar2 = aVar2;
                z6 = z5;
                interfaceC0077b = interfaceC0077b;
                i10 = iR;
                fVar3 = fVar5.f4685s0;
                if (fVar3.f4763b) {
                    while (r3.hasNext()) {
                        eVar5.h();
                        eVar5.f4642a = false;
                        m mVar14 = eVar5.f4648d;
                        mVar14.f4811e.f4779j = false;
                        mVar14.f4813g = false;
                        mVar14.n();
                        o oVar14 = eVar5.f4650e;
                        oVar14.f4811e.f4779j = false;
                        oVar14.f4813g = false;
                        oVar14.m();
                    }
                    i29 = 0;
                    fVar3.f4762a.h();
                    r.f fVar1110 = fVar3.f4762a;
                    fVar1110.f4642a = false;
                    m mVar15 = fVar1110.f4648d;
                    mVar15.f4811e.f4779j = false;
                    mVar15.f4813g = false;
                    mVar15.n();
                    o oVar15 = fVar3.f4762a.f4650e;
                    oVar15.f4811e.f4779j = false;
                    oVar15.f4813g = false;
                    oVar15.m();
                    fVar3.c();
                } else {
                    i29 = 0;
                }
                fVar3.b(fVar3.f4765d);
                r.f fVar1111 = fVar3.f4762a;
                fVar1111.Z = i29;
                fVar1111.f4643a0 = i29;
                fVar1111.f4648d.f4814h.c(i29);
                fVar3.f4762a.f4650e.f4814h.c(i29);
                i30 = 1073741824;
                if (mode == 1073741824) {
                    i31 = 1;
                    boolean zX8 = fVar5.X(zB, i29) & true;
                    i11 = 1;
                    zX = zX8;
                } else {
                    i31 = 1;
                    zX = true;
                    i11 = 0;
                }
                if (mode2 == 1073741824) {
                    zX &= fVar5.X(zB, i31);
                    i11++;
                }
            }
            if (zX) {
                if (mode == i30) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (mode2 == i30) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                fVar5.O(z12, z13);
            }
        } else {
            aVar3 = aVar;
            aVar2 = aVar2;
            z6 = z5;
            interfaceC0077b = interfaceC0077b;
            i10 = iR;
            zX = false;
            i11 = 0;
        }
        if (zX) {
            i12 = fVar5.D0;
            if (size > 0) {
                size3 = fVar5.f4702q0.size();
                boolean zA10 = fVar5.a0(64);
                interfaceC0077b6 = fVar5.f4687u0;
                while (i26 < size3) {
                    eVar3 = fVar5.f4702q0.get(i26);
                    if (eVar3 instanceof r.g) {
                        iK = eVar3.k(0);
                        int iK9 = eVar3.k(1);
                        if (iK == 3) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                        }
                        if (z11) {
                            bVar.a(interfaceC0077b6, eVar3, 0);
                        }
                    }
                }
                bVar2 = (b) interfaceC0077b6;
                childCount = bVar2.f957a.getChildCount();
                while (i27 < childCount) {
                    childAt = bVar2.f957a.getChildAt(i27);
                    if (childAt instanceof d) {
                        dVar = (d) childAt;
                        if (dVar.f1087e != null) {
                            aVar8 = (a) dVar.getLayoutParams();
                            aVar9 = (a) dVar.f1087e.getLayoutParams();
                            aVar9.f945p0.f4657h0 = 0;
                            if (aVar8.f945p0.m() != 1) {
                                aVar8.f945p0.N(aVar9.f945p0.r());
                            }
                            if (aVar8.f945p0.q() != 1) {
                                aVar8.f945p0.I(aVar9.f945p0.l());
                            }
                            aVar9.f945p0.f4657h0 = 8;
                        }
                    }
                }
                size4 = bVar2.f957a.f898e.size();
                if (size4 > 0) {
                    while (i28 < size4) {
                        Objects.requireNonNull(bVar2.f957a.f898e.get(i28));
                    }
                }
            }
            bVar.c(fVar5);
            size2 = bVar.f4747a.size();
            i13 = i10;
            if (size > 0) {
                bVar.b(fVar5, 0, i13, iL);
            }
            if (size2 > 0) {
                if (fVar5.m() == 2) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (fVar5.q() == 2) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                iMax3 = Math.max(fVar5.r(), bVar.f4749c.f4647c0);
                int iMax15 = Math.max(fVar5.l(), bVar.f4749c.f4649d0);
                i15 = 0;
                z9 = false;
                while (i15 < size2) {
                    eVar2 = bVar.f4747a.get(i15);
                    if (eVar2 instanceof k) {
                        aVar7 = aVar3;
                        aVar6 = aVar2;
                        interfaceC0077b5 = interfaceC0077b;
                    } else {
                        iR4 = eVar2.r();
                        iL4 = eVar2.l();
                        interfaceC0077b5 = interfaceC0077b;
                        boolean zA11 = z9 | bVar.a(interfaceC0077b5, eVar2, 1);
                        iR5 = eVar2.r();
                        z10 = zA11;
                        iL5 = eVar2.l();
                        if (iR5 != iR4) {
                            eVar2.N(iR5);
                            if (z7) {
                                aVar6 = aVar2;
                            } else {
                                aVar6 = aVar2;
                            }
                            z10 = true;
                        } else {
                            aVar6 = aVar2;
                        }
                        if (iL5 != iL4) {
                            eVar2.I(iL5);
                            if (z8) {
                                aVar7 = aVar3;
                            } else {
                                aVar7 = aVar3;
                            }
                            z10 = true;
                        } else {
                            aVar7 = aVar3;
                        }
                        z9 = z10 | false;
                    }
                    i15++;
                    interfaceC0077b = interfaceC0077b5;
                    aVar2 = aVar6;
                    aVar3 = aVar7;
                    i12 = i12;
                }
                int i4114 = i12;
                aVar4 = aVar3;
                aVar5 = aVar2;
                interfaceC0077b2 = interfaceC0077b;
                i16 = 0;
                i17 = 0;
                i18 = iMax15;
                i19 = 2;
                while (i17 < i19) {
                    boolean z26 = z9;
                    i20 = i16;
                    iMax4 = i18;
                    iMax5 = iMax3;
                    zA = z26;
                    while (i20 < size2) {
                        eVar = bVar.f4747a.get(i20);
                        int i4115 = size2;
                        if (eVar instanceof h) {
                            fVar2 = fVar5;
                            if (eVar.f4657h0 == 8) {
                                interfaceC0077b4 = interfaceC0077b2;
                                i24 = i13;
                                i25 = iL;
                            } else {
                                iR2 = eVar.r();
                                iL2 = eVar.l();
                                i24 = i13;
                                int i4116 = eVar.f4645b0;
                                i25 = iL;
                                zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                iR3 = eVar.r();
                                interfaceC0077b4 = interfaceC0077b2;
                                iL3 = eVar.l();
                                if (iR3 != iR2) {
                                    eVar.N(iR3);
                                    if (z7) {
                                        iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                    }
                                    zA = true;
                                }
                                if (iL3 != iL2) {
                                    eVar.I(iL3);
                                    if (z8) {
                                        iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                    }
                                    zA = true;
                                }
                                if (!eVar.D) {
                                }
                            }
                        } else {
                            fVar2 = fVar5;
                            if (eVar.f4657h0 == 8) {
                                interfaceC0077b4 = interfaceC0077b2;
                                i24 = i13;
                                i25 = iL;
                            } else {
                                iR2 = eVar.r();
                                iL2 = eVar.l();
                                i24 = i13;
                                int i4117 = eVar.f4645b0;
                                i25 = iL;
                                zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                iR3 = eVar.r();
                                interfaceC0077b4 = interfaceC0077b2;
                                iL3 = eVar.l();
                                if (iR3 != iR2) {
                                    eVar.N(iR3);
                                    if (z7) {
                                        iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                    }
                                    zA = true;
                                }
                                if (iL3 != iL2) {
                                    eVar.I(iL3);
                                    if (z8) {
                                        iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                    }
                                    zA = true;
                                }
                                if (!eVar.D) {
                                }
                            }
                        }
                        i20++;
                        size2 = i4115;
                        fVar5 = fVar2;
                        iL = i25;
                        interfaceC0077b2 = interfaceC0077b4;
                        i13 = i24;
                    }
                    fVar = fVar5;
                    interfaceC0077b3 = interfaceC0077b2;
                    i21 = size2;
                    i22 = i13;
                    i23 = iL;
                    if (!zA) {
                        fVar5 = fVar;
                        break;
                    }
                    i17++;
                    fVar5 = fVar;
                    bVar.b(fVar5, i17, i22, i23);
                    i13 = i22;
                    iL = i23;
                    iMax3 = iMax5;
                    size2 = i21;
                    interfaceC0077b2 = interfaceC0077b3;
                    z9 = false;
                    i19 = 2;
                    i18 = iMax4;
                    i16 = 0;
                }
                i14 = i4114;
            } else {
                i14 = i12;
            }
            fVar5.b0(i14);
        } else {
            i12 = fVar5.D0;
            if (size > 0) {
                size3 = fVar5.f4702q0.size();
                boolean zA12 = fVar5.a0(64);
                interfaceC0077b6 = fVar5.f4687u0;
                while (i26 < size3) {
                    eVar3 = fVar5.f4702q0.get(i26);
                    if (eVar3 instanceof r.g) {
                        iK = eVar3.k(0);
                        int iK10 = eVar3.k(1);
                        if (iK == 3) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                        }
                        if (z11) {
                            bVar.a(interfaceC0077b6, eVar3, 0);
                        }
                    }
                }
                bVar2 = (b) interfaceC0077b6;
                childCount = bVar2.f957a.getChildCount();
                while (i27 < childCount) {
                    childAt = bVar2.f957a.getChildAt(i27);
                    if (childAt instanceof d) {
                        dVar = (d) childAt;
                        if (dVar.f1087e != null) {
                            aVar8 = (a) dVar.getLayoutParams();
                            aVar9 = (a) dVar.f1087e.getLayoutParams();
                            aVar9.f945p0.f4657h0 = 0;
                            if (aVar8.f945p0.m() != 1) {
                                aVar8.f945p0.N(aVar9.f945p0.r());
                            }
                            if (aVar8.f945p0.q() != 1) {
                                aVar8.f945p0.I(aVar9.f945p0.l());
                            }
                            aVar9.f945p0.f4657h0 = 8;
                        }
                    }
                }
                size4 = bVar2.f957a.f898e.size();
                if (size4 > 0) {
                    while (i28 < size4) {
                        Objects.requireNonNull(bVar2.f957a.f898e.get(i28));
                    }
                }
            }
            bVar.c(fVar5);
            size2 = bVar.f4747a.size();
            i13 = i10;
            if (size > 0) {
                bVar.b(fVar5, 0, i13, iL);
            }
            if (size2 > 0) {
                if (fVar5.m() == 2) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (fVar5.q() == 2) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                iMax3 = Math.max(fVar5.r(), bVar.f4749c.f4647c0);
                int iMax16 = Math.max(fVar5.l(), bVar.f4749c.f4649d0);
                i15 = 0;
                z9 = false;
                while (i15 < size2) {
                    eVar2 = bVar.f4747a.get(i15);
                    if (eVar2 instanceof k) {
                        aVar7 = aVar3;
                        aVar6 = aVar2;
                        interfaceC0077b5 = interfaceC0077b;
                    } else {
                        iR4 = eVar2.r();
                        iL4 = eVar2.l();
                        interfaceC0077b5 = interfaceC0077b;
                        boolean zA13 = z9 | bVar.a(interfaceC0077b5, eVar2, 1);
                        iR5 = eVar2.r();
                        z10 = zA13;
                        iL5 = eVar2.l();
                        if (iR5 != iR4) {
                            eVar2.N(iR5);
                            if (z7) {
                                aVar6 = aVar2;
                            } else {
                                aVar6 = aVar2;
                            }
                            z10 = true;
                        } else {
                            aVar6 = aVar2;
                        }
                        if (iL5 != iL4) {
                            eVar2.I(iL5);
                            if (z8) {
                                aVar7 = aVar3;
                            } else {
                                aVar7 = aVar3;
                            }
                            z10 = true;
                        } else {
                            aVar7 = aVar3;
                        }
                        z9 = z10 | false;
                    }
                    i15++;
                    interfaceC0077b = interfaceC0077b5;
                    aVar2 = aVar6;
                    aVar3 = aVar7;
                    i12 = i12;
                }
                int i4118 = i12;
                aVar4 = aVar3;
                aVar5 = aVar2;
                interfaceC0077b2 = interfaceC0077b;
                i16 = 0;
                i17 = 0;
                i18 = iMax16;
                i19 = 2;
                while (i17 < i19) {
                    boolean z27 = z9;
                    i20 = i16;
                    iMax4 = i18;
                    iMax5 = iMax3;
                    zA = z27;
                    while (i20 < size2) {
                        eVar = bVar.f4747a.get(i20);
                        int i4119 = size2;
                        if (eVar instanceof h) {
                            fVar2 = fVar5;
                            if (eVar.f4657h0 == 8) {
                                interfaceC0077b4 = interfaceC0077b2;
                                i24 = i13;
                                i25 = iL;
                            } else {
                                iR2 = eVar.r();
                                iL2 = eVar.l();
                                i24 = i13;
                                int i41110 = eVar.f4645b0;
                                i25 = iL;
                                zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                iR3 = eVar.r();
                                interfaceC0077b4 = interfaceC0077b2;
                                iL3 = eVar.l();
                                if (iR3 != iR2) {
                                    eVar.N(iR3);
                                    if (z7) {
                                        iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                    }
                                    zA = true;
                                }
                                if (iL3 != iL2) {
                                    eVar.I(iL3);
                                    if (z8) {
                                        iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                    }
                                    zA = true;
                                }
                                if (!eVar.D) {
                                }
                            }
                        } else {
                            fVar2 = fVar5;
                            if (eVar.f4657h0 == 8) {
                                interfaceC0077b4 = interfaceC0077b2;
                                i24 = i13;
                                i25 = iL;
                            } else {
                                iR2 = eVar.r();
                                iL2 = eVar.l();
                                i24 = i13;
                                int i41111 = eVar.f4645b0;
                                i25 = iL;
                                zA |= bVar.a(interfaceC0077b2, eVar, i17 == 1 ? 2 : 1);
                                iR3 = eVar.r();
                                interfaceC0077b4 = interfaceC0077b2;
                                iL3 = eVar.l();
                                if (iR3 != iR2) {
                                    eVar.N(iR3);
                                    if (z7) {
                                        iMax5 = Math.max(iMax5, eVar.i(aVar5).d() + eVar.p());
                                    }
                                    zA = true;
                                }
                                if (iL3 != iL2) {
                                    eVar.I(iL3);
                                    if (z8) {
                                        iMax4 = Math.max(iMax4, eVar.i(aVar4).d() + eVar.j());
                                    }
                                    zA = true;
                                }
                                if (!eVar.D) {
                                }
                            }
                        }
                        i20++;
                        size2 = i4119;
                        fVar5 = fVar2;
                        iL = i25;
                        interfaceC0077b2 = interfaceC0077b4;
                        i13 = i24;
                    }
                    fVar = fVar5;
                    interfaceC0077b3 = interfaceC0077b2;
                    i21 = size2;
                    i22 = i13;
                    i23 = iL;
                    if (!zA) {
                        fVar5 = fVar;
                        break;
                    }
                    i17++;
                    fVar5 = fVar;
                    bVar.b(fVar5, i17, i22, i23);
                    i13 = i22;
                    iL = i23;
                    iMax3 = iMax5;
                    size2 = i21;
                    interfaceC0077b2 = interfaceC0077b3;
                    z9 = false;
                    i19 = 2;
                    i18 = iMax4;
                    i16 = 0;
                }
                i14 = i4118;
            } else {
                i14 = i12;
            }
            fVar5.b0(i14);
        }
        int iR10 = this.f899f.r();
        int iL10 = this.f899f.l();
        r.f fVar1112 = this.f899f;
        j(i3, i4, iR10, iL10, fVar1112.E0, fVar1112.F0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        e eVarE = e(view);
        if ((view instanceof Guideline) && !(eVarE instanceof r.g)) {
            a aVar = (a) view.getLayoutParams();
            r.g gVar = new r.g();
            aVar.f945p0 = gVar;
            aVar.f919c0 = true;
            gVar.R(aVar.U);
        }
        if (view instanceof androidx.constraintlayout.widget.a) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) view;
            aVar2.k();
            ((a) view.getLayoutParams()).f921d0 = true;
            if (!this.f898e.contains(aVar2)) {
                this.f898e.add(aVar2);
            }
        }
        this.f897d.put(view.getId(), view);
        this.f904k = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f897d.remove(view.getId());
        e eVarE = e(view);
        this.f899f.f4702q0.remove(eVarE);
        eVarE.C();
        this.f898e.remove(view);
        this.f904k = true;
    }

    public void p(int i3, Object obj, Object obj2) {
        if (i3 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f909p == null) {
                this.f909p = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f909p.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public final void q(e eVar, a aVar, SparseArray<e> sparseArray, int i3, r.d.a aVar2) {
        View view = this.f897d.get(i3);
        e eVar2 = sparseArray.get(i3);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof a)) {
            return;
        }
        aVar.f917b0 = true;
        r.d.a aVar3 = r.d.a.BASELINE;
        if (aVar2 == aVar3) {
            a aVar4 = (a) view.getLayoutParams();
            aVar4.f917b0 = true;
            aVar4.f945p0.D = true;
        }
        eVar.i(aVar3).a(eVar2.i(aVar2), aVar.C, aVar.B, true);
        eVar.D = true;
        eVar.i(r.d.a.TOP).h();
        eVar.i(r.d.a.BOTTOM).h();
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:150:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:158:0x031c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0324  */
    /* JADX WARN: Code duplicated, block: B:161:0x0335  */
    /* JADX WARN: Code duplicated, block: B:168:0x0357  */
    /* JADX WARN: Code duplicated, block: B:170:0x035f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0370  */
    /* JADX WARN: Code duplicated, block: B:178:0x0392  */
    /* JADX WARN: Code duplicated, block: B:179:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:181:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:182:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:184:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:187:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:190:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:262:0x04fb  */
    public final boolean r() {
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        boolean z6;
        boolean z7;
        int i4;
        int i5;
        char c4;
        int i6;
        e eVar;
        int i7;
        int i8;
        e eVar2;
        int i9;
        int i10;
        e eVar3;
        int i11;
        r.d.a aVar;
        r.d.a aVar2;
        r.d.a aVar3;
        r.d.a aVar4;
        int i12;
        int i13;
        float f4;
        e eVar4;
        e eVar5;
        e eVar6;
        int i14;
        int i15;
        float fAbs;
        int i16;
        String str;
        int iH;
        e eVar7;
        ConstraintLayout constraintLayout = this;
        int childCount = getChildCount();
        int i17 = 0;
        int i18 = 0;
        while (true) {
            z3 = true;
            if (i18 >= childCount) {
                z4 = false;
                break;
            }
            if (constraintLayout.getChildAt(i18).isLayoutRequested()) {
                z4 = true;
                break;
            }
            i18++;
        }
        if (z4) {
            boolean zIsInEditMode = isInEditMode();
            int childCount2 = getChildCount();
            for (int i19 = 0; i19 < childCount2; i19++) {
                e eVarE = constraintLayout.e(constraintLayout.getChildAt(i19));
                if (eVarE != null) {
                    eVarE.C();
                }
            }
            Object obj = null;
            int i20 = -1;
            if (zIsInEditMode) {
                for (int i21 = 0; i21 < childCount2; i21++) {
                    View childAt = constraintLayout.getChildAt(i21);
                    try {
                        String resourceName = getResources().getResourceName(childAt.getId());
                        constraintLayout.p(0, resourceName, Integer.valueOf(childAt.getId()));
                        int iIndexOf = resourceName.indexOf(47);
                        if (iIndexOf != -1) {
                            resourceName = resourceName.substring(iIndexOf + 1);
                        }
                        int id = childAt.getId();
                        if (id == 0) {
                            eVar7 = constraintLayout.f899f;
                        } else {
                            View viewFindViewById = constraintLayout.f897d.get(id);
                            if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                constraintLayout.onViewAdded(viewFindViewById);
                            }
                            eVar7 = viewFindViewById == constraintLayout ? constraintLayout.f899f : viewFindViewById == null ? null : ((a) viewFindViewById.getLayoutParams()).f945p0;
                        }
                        eVar7.f4659i0 = resourceName;
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            }
            if (constraintLayout.f908o != -1) {
                for (int i22 = 0; i22 < childCount2; i22++) {
                    View childAt2 = constraintLayout.getChildAt(i22);
                    if (childAt2.getId() == constraintLayout.f908o && (childAt2 instanceof c)) {
                        constraintLayout.f906m = ((c) childAt2).getConstraintSet();
                    }
                }
            }
            androidx.constraintlayout.widget.b bVar = constraintLayout.f906m;
            if (bVar != null) {
                bVar.b(constraintLayout, true);
            }
            constraintLayout.f899f.f4702q0.clear();
            int size = constraintLayout.f898e.size();
            if (size > 0) {
                int i23 = 0;
                while (i23 < size) {
                    androidx.constraintlayout.widget.a aVar5 = constraintLayout.f898e.get(i23);
                    if (aVar5.isInEditMode()) {
                        aVar5.setIds(aVar5.f969h);
                    }
                    h hVar = aVar5.f968g;
                    if (hVar != null) {
                        i iVar = (i) hVar;
                        iVar.f4700r0 = i17;
                        Arrays.fill(iVar.f4699q0, obj);
                        for (int i24 = i17; i24 < aVar5.f966e; i24++) {
                            int i25 = aVar5.f965d[i24];
                            View viewD = constraintLayout.d(i25);
                            if (viewD == null && (iH = aVar5.h(constraintLayout, (str = aVar5.f972k.get(Integer.valueOf(i25))))) != 0) {
                                aVar5.f965d[i24] = iH;
                                aVar5.f972k.put(Integer.valueOf(iH), str);
                                viewD = constraintLayout.d(iH);
                            }
                            if (viewD != null) {
                                h hVar2 = aVar5.f968g;
                                e eVarE2 = constraintLayout.e(viewD);
                                i iVar2 = (i) hVar2;
                                Objects.requireNonNull(iVar2);
                                if (eVarE2 != iVar2 && eVarE2 != null) {
                                    int i26 = iVar2.f4700r0 + 1;
                                    e[] eVarArr = iVar2.f4699q0;
                                    if (i26 > eVarArr.length) {
                                        iVar2.f4699q0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
                                    }
                                    e[] eVarArr2 = iVar2.f4699q0;
                                    int i27 = iVar2.f4700r0;
                                    eVarArr2[i27] = eVarE2;
                                    iVar2.f4700r0 = i27 + 1;
                                }
                            }
                        }
                        aVar5.f968g.a(constraintLayout.f899f);
                    }
                    i23++;
                    obj = null;
                    i17 = 0;
                }
            }
            for (int i28 = 0; i28 < childCount2; i28++) {
                View childAt3 = constraintLayout.getChildAt(i28);
                if (childAt3 instanceof d) {
                    d dVar = (d) childAt3;
                    if (dVar.f1086d == -1 && !dVar.isInEditMode()) {
                        dVar.setVisibility(dVar.f1088f);
                    }
                    View viewFindViewById2 = constraintLayout.findViewById(dVar.f1086d);
                    dVar.f1087e = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        ((a) viewFindViewById2.getLayoutParams()).f923e0 = true;
                        dVar.f1087e.setVisibility(0);
                        dVar.setVisibility(0);
                    }
                }
            }
            constraintLayout.f910q.clear();
            constraintLayout.f910q.put(0, constraintLayout.f899f);
            constraintLayout.f910q.put(getId(), constraintLayout.f899f);
            for (int i29 = 0; i29 < childCount2; i29++) {
                View childAt4 = constraintLayout.getChildAt(i29);
                constraintLayout.f910q.put(childAt4.getId(), constraintLayout.e(childAt4));
            }
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt5 = constraintLayout.getChildAt(i30);
                e eVarE3 = constraintLayout.e(childAt5);
                if (eVarE3 == null) {
                    i3 = i30;
                    z5 = z3;
                    z6 = z4;
                    z7 = zIsInEditMode;
                    i4 = childCount2;
                    i5 = i20;
                    c4 = 2;
                } else {
                    a aVar6 = (a) childAt5.getLayoutParams();
                    r.f fVar = constraintLayout.f899f;
                    fVar.f4702q0.add(eVarE3);
                    e eVar8 = eVarE3.U;
                    if (eVar8 != null) {
                        ((l) eVar8).f4702q0.remove(eVarE3);
                        eVarE3.C();
                    }
                    eVarE3.U = fVar;
                    SparseArray<e> sparseArray = constraintLayout.f910q;
                    r.d.a aVar7 = r.d.a.RIGHT;
                    r.d.a aVar8 = r.d.a.LEFT;
                    r.d.a aVar9 = r.d.a.BOTTOM;
                    r.d.a aVar10 = r.d.a.TOP;
                    aVar6.a();
                    eVarE3.f4657h0 = childAt5.getVisibility();
                    if (aVar6.f923e0) {
                        eVarE3.E = z3;
                        eVarE3.f4657h0 = 8;
                    }
                    eVarE3.f4655g0 = childAt5;
                    if (childAt5 instanceof androidx.constraintlayout.widget.a) {
                        ((androidx.constraintlayout.widget.a) childAt5).j(eVarE3, constraintLayout.f899f.f4688v0);
                    }
                    if (aVar6.f919c0) {
                        r.g gVar = (r.g) eVarE3;
                        int i31 = aVar6.f939m0;
                        int i32 = aVar6.f941n0;
                        float f5 = aVar6.f943o0;
                        if (f5 != -1.0f) {
                            if (f5 > -1.0f) {
                                gVar.f4693q0 = f5;
                                gVar.f4694r0 = i20;
                                gVar.f4695s0 = i20;
                            }
                        } else if (i31 != i20) {
                            if (i31 > i20) {
                                gVar.f4693q0 = -1.0f;
                                gVar.f4694r0 = i31;
                                gVar.f4695s0 = i20;
                            }
                        } else if (i32 != i20 && i32 > i20) {
                            gVar.f4693q0 = -1.0f;
                            gVar.f4694r0 = i20;
                            gVar.f4695s0 = i32;
                        }
                        i3 = i30;
                        z5 = z3;
                        z6 = z4;
                        z7 = zIsInEditMode;
                        i4 = childCount2;
                        i5 = i20;
                        c4 = 2;
                    } else {
                        int i33 = aVar6.f925f0;
                        int i34 = aVar6.f927g0;
                        int i35 = aVar6.f929h0;
                        int i36 = aVar6.f931i0;
                        int i37 = aVar6.f933j0;
                        i4 = childCount2;
                        int i38 = aVar6.f935k0;
                        z6 = z4;
                        float f6 = aVar6.f937l0;
                        i3 = i30;
                        int i39 = aVar6.f942o;
                        z7 = zIsInEditMode;
                        if (i39 != -1) {
                            e eVar9 = sparseArray.get(i39);
                            if (eVar9 != null) {
                                float f7 = aVar6.f946q;
                                int i40 = aVar6.f944p;
                                r.d.a aVar11 = r.d.a.CENTER;
                                eVarE3.i(aVar11).a(eVar9.i(aVar11), i40, 0, true);
                                eVarE3.C = f7;
                            }
                            aVar = aVar10;
                            aVar2 = aVar9;
                            aVar3 = aVar8;
                            aVar4 = aVar7;
                        } else {
                            if (i33 != -1) {
                                e eVar10 = sparseArray.get(i33);
                                if (eVar10 != null) {
                                    eVarE3.i(aVar8).a(eVar10.i(aVar8), ((ViewGroup.MarginLayoutParams) aVar6).leftMargin, i37, true);
                                }
                            } else {
                                i6 = -1;
                                if (i34 == -1) {
                                    if (i35 != i6) {
                                        eVar6 = sparseArray.get(i35);
                                        if (eVar6 != null) {
                                            eVarE3.i(aVar7).a(eVar6.i(aVar8), ((ViewGroup.MarginLayoutParams) aVar6).rightMargin, i38, true);
                                        }
                                    } else if (i36 != i6 && (eVar = sparseArray.get(i36)) != null) {
                                        eVarE3.i(aVar7).a(eVar.i(aVar7), ((ViewGroup.MarginLayoutParams) aVar6).rightMargin, i38, true);
                                    }
                                    i7 = aVar6.f928h;
                                    if (i7 != -1) {
                                        eVar5 = sparseArray.get(i7);
                                        if (eVar5 != null) {
                                            eVarE3.i(aVar10).a(eVar5.i(aVar10), ((ViewGroup.MarginLayoutParams) aVar6).topMargin, aVar6.f952w, true);
                                        }
                                    } else {
                                        i8 = aVar6.f930i;
                                        if (i8 != -1 && (eVar2 = sparseArray.get(i8)) != null) {
                                            eVarE3.i(aVar10).a(eVar2.i(aVar9), ((ViewGroup.MarginLayoutParams) aVar6).topMargin, aVar6.f952w, true);
                                        }
                                    }
                                    i9 = aVar6.f932j;
                                    if (i9 != -1) {
                                        eVar4 = sparseArray.get(i9);
                                        if (eVar4 != null) {
                                            eVarE3.i(aVar9).a(eVar4.i(aVar10), ((ViewGroup.MarginLayoutParams) aVar6).bottomMargin, aVar6.f954y, true);
                                        }
                                    } else {
                                        i10 = aVar6.f934k;
                                        if (i10 != -1 && (eVar3 = sparseArray.get(i10)) != null) {
                                            eVarE3.i(aVar9).a(eVar3.i(aVar9), ((ViewGroup.MarginLayoutParams) aVar6).bottomMargin, aVar6.f954y, true);
                                        }
                                    }
                                    i11 = aVar6.f936l;
                                    if (i11 != -1) {
                                        aVar = aVar10;
                                        aVar2 = aVar9;
                                        aVar3 = aVar8;
                                        aVar4 = aVar7;
                                        q(eVarE3, aVar6, sparseArray, i11, r.d.a.BASELINE);
                                    } else {
                                        aVar = aVar10;
                                        aVar2 = aVar9;
                                        aVar3 = aVar8;
                                        aVar4 = aVar7;
                                        i12 = aVar6.f938m;
                                        if (i12 != -1) {
                                            q(eVarE3, aVar6, sparseArray, i12, aVar);
                                        } else {
                                            i13 = aVar6.f940n;
                                            if (i13 != -1) {
                                                q(eVarE3, aVar6, sparseArray, i13, aVar2);
                                            }
                                        }
                                    }
                                    if (f6 >= 0.0f) {
                                        eVarE3.f4651e0 = f6;
                                    }
                                    f4 = aVar6.E;
                                    if (f4 >= 0.0f) {
                                        eVarE3.f4653f0 = f4;
                                    }
                                } else {
                                    e eVar11 = sparseArray.get(i34);
                                    if (eVar11 != null) {
                                        eVarE3.i(aVar8).a(eVar11.i(aVar7), ((ViewGroup.MarginLayoutParams) aVar6).leftMargin, i37, true);
                                    }
                                }
                            }
                            i6 = -1;
                            if (i35 != i6) {
                                eVar6 = sparseArray.get(i35);
                                if (eVar6 != null) {
                                    eVarE3.i(aVar7).a(eVar6.i(aVar8), ((ViewGroup.MarginLayoutParams) aVar6).rightMargin, i38, true);
                                }
                            } else if (i36 != i6) {
                                eVarE3.i(aVar7).a(eVar.i(aVar7), ((ViewGroup.MarginLayoutParams) aVar6).rightMargin, i38, true);
                            }
                            i7 = aVar6.f928h;
                            if (i7 != -1) {
                                eVar5 = sparseArray.get(i7);
                                if (eVar5 != null) {
                                    eVarE3.i(aVar10).a(eVar5.i(aVar10), ((ViewGroup.MarginLayoutParams) aVar6).topMargin, aVar6.f952w, true);
                                }
                            } else {
                                i8 = aVar6.f930i;
                                if (i8 != -1) {
                                    eVarE3.i(aVar10).a(eVar2.i(aVar9), ((ViewGroup.MarginLayoutParams) aVar6).topMargin, aVar6.f952w, true);
                                }
                            }
                            i9 = aVar6.f932j;
                            if (i9 != -1) {
                                eVar4 = sparseArray.get(i9);
                                if (eVar4 != null) {
                                    eVarE3.i(aVar9).a(eVar4.i(aVar10), ((ViewGroup.MarginLayoutParams) aVar6).bottomMargin, aVar6.f954y, true);
                                }
                            } else {
                                i10 = aVar6.f934k;
                                if (i10 != -1) {
                                    eVarE3.i(aVar9).a(eVar3.i(aVar9), ((ViewGroup.MarginLayoutParams) aVar6).bottomMargin, aVar6.f954y, true);
                                }
                            }
                            i11 = aVar6.f936l;
                            if (i11 != -1) {
                                aVar = aVar10;
                                aVar2 = aVar9;
                                aVar3 = aVar8;
                                aVar4 = aVar7;
                                q(eVarE3, aVar6, sparseArray, i11, r.d.a.BASELINE);
                            } else {
                                aVar = aVar10;
                                aVar2 = aVar9;
                                aVar3 = aVar8;
                                aVar4 = aVar7;
                                i12 = aVar6.f938m;
                                if (i12 != -1) {
                                    q(eVarE3, aVar6, sparseArray, i12, aVar);
                                } else {
                                    i13 = aVar6.f940n;
                                    if (i13 != -1) {
                                        q(eVarE3, aVar6, sparseArray, i13, aVar2);
                                    }
                                }
                            }
                            if (f6 >= 0.0f) {
                                eVarE3.f4651e0 = f6;
                            }
                            f4 = aVar6.E;
                            if (f4 >= 0.0f) {
                                eVarE3.f4653f0 = f4;
                            }
                        }
                        if (z7 && ((i16 = aVar6.S) != -1 || aVar6.T != -1)) {
                            int i41 = aVar6.T;
                            eVarE3.Z = i16;
                            eVarE3.f4643a0 = i41;
                        }
                        if (aVar6.Z) {
                            eVarE3.T[0] = 1;
                            eVarE3.N(((ViewGroup.MarginLayoutParams) aVar6).width);
                            if (((ViewGroup.MarginLayoutParams) aVar6).width == -2) {
                                eVarE3.T[0] = 2;
                            }
                        } else if (((ViewGroup.MarginLayoutParams) aVar6).width == -1) {
                            if (aVar6.V) {
                                eVarE3.T[0] = 3;
                            } else {
                                eVarE3.T[0] = 4;
                            }
                            eVarE3.i(aVar3).f4630g = ((ViewGroup.MarginLayoutParams) aVar6).leftMargin;
                            eVarE3.i(aVar4).f4630g = ((ViewGroup.MarginLayoutParams) aVar6).rightMargin;
                        } else {
                            eVarE3.T[0] = 3;
                            eVarE3.N(0);
                        }
                        if (aVar6.f915a0) {
                            i5 = -1;
                            eVarE3.T[1] = 1;
                            eVarE3.I(((ViewGroup.MarginLayoutParams) aVar6).height);
                            if (((ViewGroup.MarginLayoutParams) aVar6).height == -2) {
                                eVarE3.T[1] = 2;
                            }
                        } else {
                            i5 = -1;
                            if (((ViewGroup.MarginLayoutParams) aVar6).height == -1) {
                                if (aVar6.W) {
                                    eVarE3.T[1] = 3;
                                } else {
                                    eVarE3.T[1] = 4;
                                }
                                eVarE3.i(aVar).f4630g = ((ViewGroup.MarginLayoutParams) aVar6).topMargin;
                                eVarE3.i(aVar2).f4630g = ((ViewGroup.MarginLayoutParams) aVar6).bottomMargin;
                            } else {
                                eVarE3.T[1] = 3;
                                eVarE3.I(0);
                            }
                        }
                        String str2 = aVar6.F;
                        if (str2 == null || str2.length() == 0) {
                            eVarE3.X = 0.0f;
                        } else {
                            int length = str2.length();
                            int iIndexOf2 = str2.indexOf(44);
                            if (iIndexOf2 <= 0 || iIndexOf2 >= length - 1) {
                                i14 = i5;
                                i15 = 0;
                            } else {
                                String strSubstring = str2.substring(0, iIndexOf2);
                                i15 = iIndexOf2 + 1;
                                i14 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i5;
                            }
                            int iIndexOf3 = str2.indexOf(58);
                            if (iIndexOf3 < 0 || iIndexOf3 >= length - 1) {
                                String strSubstring2 = str2.substring(i15);
                                if (strSubstring2.length() > 0) {
                                    fAbs = Float.parseFloat(strSubstring2);
                                } else {
                                    fAbs = 0.0f;
                                }
                            } else {
                                String strSubstring3 = str2.substring(i15, iIndexOf3);
                                String strSubstring4 = str2.substring(iIndexOf3 + 1);
                                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                    fAbs = 0.0f;
                                } else {
                                    try {
                                        float f8 = Float.parseFloat(strSubstring3);
                                        float f9 = Float.parseFloat(strSubstring4);
                                        if (f8 <= 0.0f || f9 <= 0.0f) {
                                            fAbs = 0.0f;
                                        } else {
                                            fAbs = i14 == 1 ? Math.abs(f9 / f8) : Math.abs(f8 / f9);
                                        }
                                    } catch (NumberFormatException unused2) {
                                    }
                                }
                            }
                            if (fAbs > 0.0f) {
                                eVarE3.X = fAbs;
                                eVarE3.Y = i14;
                            }
                        }
                        float f10 = aVar6.G;
                        float[] fArr = eVarE3.f4665l0;
                        fArr[0] = f10;
                        z5 = true;
                        fArr[1] = aVar6.H;
                        eVarE3.f4661j0 = aVar6.I;
                        eVarE3.f4663k0 = aVar6.J;
                        int i42 = aVar6.Y;
                        if (i42 >= 0 && i42 <= 3) {
                            eVarE3.f4672p = i42;
                        }
                        int i43 = aVar6.K;
                        int i44 = aVar6.M;
                        int i45 = aVar6.O;
                        float f11 = aVar6.Q;
                        eVarE3.f4674q = i43;
                        eVarE3.f4677t = i44;
                        if (i45 == Integer.MAX_VALUE) {
                            i45 = 0;
                        }
                        eVarE3.f4678u = i45;
                        eVarE3.f4679v = f11;
                        if (f11 > 0.0f && f11 < 1.0f && i43 == 0) {
                            eVarE3.f4674q = 2;
                        }
                        int i46 = aVar6.L;
                        int i47 = aVar6.N;
                        int i48 = aVar6.P;
                        float f12 = aVar6.R;
                        eVarE3.f4675r = i46;
                        eVarE3.f4680w = i47;
                        if (i48 == Integer.MAX_VALUE) {
                            i48 = 0;
                        }
                        eVarE3.f4681x = i48;
                        eVarE3.f4682y = f12;
                        if (f12 <= 0.0f || f12 >= 1.0f || i46 != 0) {
                            c4 = 2;
                        } else {
                            c4 = 2;
                            eVarE3.f4675r = 2;
                        }
                    }
                }
                i30 = i3 + 1;
                constraintLayout = this;
                i20 = i5;
                z3 = z5;
                childCount2 = i4;
                z4 = z6;
                zIsInEditMode = z7;
            }
        }
        return z4;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f904k = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b bVar) {
        this.f906m = bVar;
    }

    @Override // android.view.View
    public void setId(int i3) {
        this.f897d.remove(getId());
        super.setId(i3);
        this.f897d.put(getId(), this);
    }

    public void setMaxHeight(int i3) {
        if (i3 == this.f903j) {
            return;
        }
        this.f903j = i3;
        requestLayout();
    }

    public void setMaxWidth(int i3) {
        if (i3 == this.f902i) {
            return;
        }
        this.f902i = i3;
        requestLayout();
    }

    public void setMinHeight(int i3) {
        if (i3 == this.f901h) {
            return;
        }
        this.f901h = i3;
        requestLayout();
    }

    public void setMinWidth(int i3) {
        if (i3 == this.f900g) {
            return;
        }
        this.f900g = i3;
        requestLayout();
    }

    public void setOnConstraintsChanged(u.c cVar) {
        u.b bVar = this.f907n;
        if (bVar != null) {
            Objects.requireNonNull(bVar);
        }
    }

    public void setOptimizationLevel(int i3) {
        this.f905l = i3;
        r.f fVar = this.f899f;
        fVar.D0 = i3;
        p.d.f4540p = fVar.a0(512);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f897d = new SparseArray<>();
        this.f898e = new ArrayList<>(4);
        this.f899f = new r.f();
        this.f900g = 0;
        this.f901h = 0;
        this.f902i = Integer.MAX_VALUE;
        this.f903j = Integer.MAX_VALUE;
        this.f904k = true;
        this.f905l = 257;
        this.f906m = null;
        this.f907n = null;
        this.f908o = -1;
        this.f909p = new HashMap<>();
        this.f910q = new SparseArray<>();
        this.f911r = new b(this);
        this.f912s = 0;
        this.f913t = 0;
        f(attributeSet, i3, 0);
    }

    public static class a extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public float D;
        public float E;
        public String F;
        public float G;
        public float H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public int N;
        public int O;
        public int P;
        public float Q;
        public float R;
        public int S;
        public int T;
        public int U;
        public boolean V;
        public boolean W;
        public String X;
        public int Y;
        public boolean Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f914a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f915a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f916b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f917b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f918c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public boolean f919c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f920d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public boolean f921d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f922e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public boolean f923e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f924f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f925f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f926g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f927g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f928h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f929h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f930i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f931i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f932j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f933j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f934k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int f935k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f936l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public float f937l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f938m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public int f939m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f940n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public int f941n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f942o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public float f943o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f944p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public e f945p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f946q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f947r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f948s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f949t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f950u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f951v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f952w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f953x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f954y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f955z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a, reason: collision with other inner class name */
        public static class C0010a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f956a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f956a = sparseIntArray;
                sparseIntArray.append(97, 64);
                sparseIntArray.append(74, 65);
                sparseIntArray.append(83, 8);
                sparseIntArray.append(84, 9);
                sparseIntArray.append(86, 10);
                sparseIntArray.append(87, 11);
                sparseIntArray.append(93, 12);
                sparseIntArray.append(92, 13);
                sparseIntArray.append(64, 14);
                sparseIntArray.append(63, 15);
                sparseIntArray.append(59, 16);
                sparseIntArray.append(61, 52);
                sparseIntArray.append(60, 53);
                sparseIntArray.append(65, 2);
                sparseIntArray.append(67, 3);
                sparseIntArray.append(66, 4);
                sparseIntArray.append(102, 49);
                sparseIntArray.append(103, 50);
                sparseIntArray.append(71, 5);
                sparseIntArray.append(72, 6);
                sparseIntArray.append(73, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(88, 17);
                sparseIntArray.append(89, 18);
                sparseIntArray.append(70, 19);
                sparseIntArray.append(69, 20);
                sparseIntArray.append(107, 21);
                sparseIntArray.append(110, 22);
                sparseIntArray.append(108, 23);
                sparseIntArray.append(105, 24);
                sparseIntArray.append(109, 25);
                sparseIntArray.append(106, 26);
                sparseIntArray.append(104, 55);
                sparseIntArray.append(111, 54);
                sparseIntArray.append(79, 29);
                sparseIntArray.append(94, 30);
                sparseIntArray.append(68, 44);
                sparseIntArray.append(81, 45);
                sparseIntArray.append(96, 46);
                sparseIntArray.append(80, 47);
                sparseIntArray.append(95, 48);
                sparseIntArray.append(57, 27);
                sparseIntArray.append(56, 28);
                sparseIntArray.append(98, 31);
                sparseIntArray.append(75, 32);
                sparseIntArray.append(100, 33);
                sparseIntArray.append(99, 34);
                sparseIntArray.append(101, 35);
                sparseIntArray.append(77, 36);
                sparseIntArray.append(76, 37);
                sparseIntArray.append(78, 38);
                sparseIntArray.append(82, 39);
                sparseIntArray.append(91, 40);
                sparseIntArray.append(85, 41);
                sparseIntArray.append(62, 42);
                sparseIntArray.append(58, 43);
                sparseIntArray.append(90, 51);
                sparseIntArray.append(113, 66);
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f914a = -1;
            this.f916b = -1;
            this.f918c = -1.0f;
            this.f920d = -1;
            this.f922e = -1;
            this.f924f = -1;
            this.f926g = -1;
            this.f928h = -1;
            this.f930i = -1;
            this.f932j = -1;
            this.f934k = -1;
            this.f936l = -1;
            this.f938m = -1;
            this.f940n = -1;
            this.f942o = -1;
            this.f944p = 0;
            this.f946q = 0.0f;
            this.f947r = -1;
            this.f948s = -1;
            this.f949t = -1;
            this.f950u = -1;
            this.f951v = Integer.MIN_VALUE;
            this.f952w = Integer.MIN_VALUE;
            this.f953x = Integer.MIN_VALUE;
            this.f954y = Integer.MIN_VALUE;
            this.f955z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = 0;
            this.D = 0.5f;
            this.E = 0.5f;
            this.F = null;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 1.0f;
            this.R = 1.0f;
            this.S = -1;
            this.T = -1;
            this.U = -1;
            this.V = false;
            this.W = false;
            this.X = null;
            this.Y = 0;
            this.Z = true;
            this.f915a0 = true;
            this.f917b0 = false;
            this.f919c0 = false;
            this.f921d0 = false;
            this.f923e0 = false;
            this.f925f0 = -1;
            this.f927g0 = -1;
            this.f929h0 = -1;
            this.f931i0 = -1;
            this.f933j0 = Integer.MIN_VALUE;
            this.f935k0 = Integer.MIN_VALUE;
            this.f937l0 = 0.5f;
            this.f945p0 = new e();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.e.f4881b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = C0010a.f956a.get(index);
                switch (i4) {
                    case 1:
                        this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f942o);
                        this.f942o = resourceId;
                        if (resourceId == -1) {
                            this.f942o = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f944p = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f944p);
                        break;
                    case 4:
                        float f4 = typedArrayObtainStyledAttributes.getFloat(index, this.f946q) % 360.0f;
                        this.f946q = f4;
                        if (f4 < 0.0f) {
                            this.f946q = (360.0f - f4) % 360.0f;
                        }
                        break;
                    case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        this.f914a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f914a);
                        break;
                    case 6:
                        this.f916b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f916b);
                        break;
                    case 7:
                        this.f918c = typedArrayObtainStyledAttributes.getFloat(index, this.f918c);
                        break;
                    case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f920d);
                        this.f920d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f920d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f922e);
                        this.f922e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f922e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f924f);
                        this.f924f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f924f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f926g);
                        this.f926g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f926g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f928h);
                        this.f928h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f928h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f930i);
                        this.f930i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f930i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f932j);
                        this.f932j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f932j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f934k);
                        this.f934k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f934k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f936l);
                        this.f936l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f936l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f947r);
                        this.f947r = resourceId11;
                        if (resourceId11 == -1) {
                            this.f947r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f948s);
                        this.f948s = resourceId12;
                        if (resourceId12 == -1) {
                            this.f948s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f949t);
                        this.f949t = resourceId13;
                        if (resourceId13 == -1) {
                            this.f949t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f950u);
                        this.f950u = resourceId14;
                        if (resourceId14 == -1) {
                            this.f950u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f951v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f951v);
                        break;
                    case 22:
                        this.f952w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f952w);
                        break;
                    case 23:
                        this.f953x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f953x);
                        break;
                    case 24:
                        this.f954y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f954y);
                        break;
                    case 25:
                        this.f955z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f955z);
                        break;
                    case 26:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 27:
                        this.V = typedArrayObtainStyledAttributes.getBoolean(index, this.V);
                        break;
                    case 28:
                        this.W = typedArrayObtainStyledAttributes.getBoolean(index, this.W);
                        break;
                    case 29:
                        this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                        break;
                    case 30:
                        this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                        break;
                    case 31:
                        int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.K = i5;
                        if (i5 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case FileHelper.FILESYSTEM_FIND_KEEP_ARRAY /* 32 */:
                        int i6 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.L = i6;
                        if (i6 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.O) == -2) {
                                this.O = -2;
                            }
                        }
                        break;
                    case 35:
                        this.Q = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.Q));
                        this.K = 2;
                        break;
                    case 36:
                        try {
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.N) == -2) {
                                this.N = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.P) == -2) {
                                this.P = -2;
                            }
                        }
                        break;
                    case 38:
                        this.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.R));
                        this.L = 2;
                        break;
                    default:
                        switch (i4) {
                            case 44:
                                androidx.constraintlayout.widget.b.h(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.G = typedArrayObtainStyledAttributes.getFloat(index, this.G);
                                break;
                            case 46:
                                this.H = typedArrayObtainStyledAttributes.getFloat(index, this.H);
                                break;
                            case 47:
                                this.I = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.S = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.S);
                                break;
                            case 50:
                                this.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.T);
                                break;
                            case 51:
                                this.X = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f938m);
                                this.f938m = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f938m = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f940n);
                                this.f940n = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f940n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 55:
                                this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                                break;
                            default:
                                switch (i4) {
                                    case 64:
                                        androidx.constraintlayout.widget.b.g(this, typedArrayObtainStyledAttributes, index, 0);
                                        break;
                                    case 65:
                                        androidx.constraintlayout.widget.b.g(this, typedArrayObtainStyledAttributes, index, 1);
                                        break;
                                    case 66:
                                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f919c0 = false;
            this.Z = true;
            this.f915a0 = true;
            int i3 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i3 == -2 && this.V) {
                this.Z = false;
                if (this.K == 0) {
                    this.K = 1;
                }
            }
            int i4 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i4 == -2 && this.W) {
                this.f915a0 = false;
                if (this.L == 0) {
                    this.L = 1;
                }
            }
            if (i3 == 0 || i3 == -1) {
                this.Z = false;
                if (i3 == 0 && this.K == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.V = true;
                }
            }
            if (i4 == 0 || i4 == -1) {
                this.f915a0 = false;
                if (i4 == 0 && this.L == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.W = true;
                }
            }
            if (this.f918c == -1.0f && this.f914a == -1 && this.f916b == -1) {
                return;
            }
            this.f919c0 = true;
            this.Z = true;
            this.f915a0 = true;
            if (!(this.f945p0 instanceof r.g)) {
                this.f945p0 = new r.g();
            }
            ((r.g) this.f945p0).R(this.U);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004e  */
        /* JADX WARN: Code duplicated, block: B:20:0x0055  */
        /* JADX WARN: Code duplicated, block: B:23:0x005c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0062  */
        /* JADX WARN: Code duplicated, block: B:29:0x0068  */
        /* JADX WARN: Code duplicated, block: B:36:0x007a  */
        /* JADX WARN: Code duplicated, block: B:37:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x0084  */
        /* JADX WARN: Code duplicated, block: B:39:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i3) {
            int i4;
            int i5;
            int i6;
            int i7;
            int i8 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i9 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i3);
            boolean z3 = false;
            boolean z4 = 1 == getLayoutDirection();
            this.f929h0 = -1;
            this.f931i0 = -1;
            this.f925f0 = -1;
            this.f927g0 = -1;
            this.f933j0 = -1;
            this.f935k0 = -1;
            this.f933j0 = this.f951v;
            this.f935k0 = this.f953x;
            float f4 = this.D;
            this.f937l0 = f4;
            int i10 = this.f914a;
            this.f939m0 = i10;
            int i11 = this.f916b;
            this.f941n0 = i11;
            float f5 = this.f918c;
            this.f943o0 = f5;
            if (z4) {
                int i12 = this.f947r;
                if (i12 != -1) {
                    this.f929h0 = i12;
                } else {
                    int i13 = this.f948s;
                    if (i13 != -1) {
                        this.f931i0 = i13;
                    } else {
                        i4 = this.f949t;
                        if (i4 != -1) {
                            this.f927g0 = i4;
                            z3 = true;
                        }
                        i5 = this.f950u;
                        if (i5 != -1) {
                            this.f925f0 = i5;
                            z3 = true;
                        }
                        i6 = this.f955z;
                        if (i6 != Integer.MIN_VALUE) {
                            this.f935k0 = i6;
                        }
                        i7 = this.A;
                        if (i7 != Integer.MIN_VALUE) {
                            this.f933j0 = i7;
                        }
                        if (z3) {
                            this.f937l0 = 1.0f - f4;
                        }
                        if (this.f919c0 && this.U == 1) {
                            if (f5 != -1.0f) {
                                this.f943o0 = 1.0f - f5;
                                this.f939m0 = -1;
                                this.f941n0 = -1;
                            } else if (i10 != -1) {
                                this.f941n0 = i10;
                                this.f939m0 = -1;
                                this.f943o0 = -1.0f;
                            } else if (i11 != -1) {
                                this.f939m0 = i11;
                                this.f941n0 = -1;
                                this.f943o0 = -1.0f;
                            }
                        }
                    }
                }
                z3 = true;
                i4 = this.f949t;
                if (i4 != -1) {
                    this.f927g0 = i4;
                    z3 = true;
                }
                i5 = this.f950u;
                if (i5 != -1) {
                    this.f925f0 = i5;
                    z3 = true;
                }
                i6 = this.f955z;
                if (i6 != Integer.MIN_VALUE) {
                    this.f935k0 = i6;
                }
                i7 = this.A;
                if (i7 != Integer.MIN_VALUE) {
                    this.f933j0 = i7;
                }
                if (z3) {
                    this.f937l0 = 1.0f - f4;
                }
                if (this.f919c0) {
                    if (f5 != -1.0f) {
                        this.f943o0 = 1.0f - f5;
                        this.f939m0 = -1;
                        this.f941n0 = -1;
                    } else if (i10 != -1) {
                        this.f941n0 = i10;
                        this.f939m0 = -1;
                        this.f943o0 = -1.0f;
                    } else if (i11 != -1) {
                        this.f939m0 = i11;
                        this.f941n0 = -1;
                        this.f943o0 = -1.0f;
                    }
                }
            } else {
                int i14 = this.f947r;
                if (i14 != -1) {
                    this.f927g0 = i14;
                }
                int i15 = this.f948s;
                if (i15 != -1) {
                    this.f925f0 = i15;
                }
                int i16 = this.f949t;
                if (i16 != -1) {
                    this.f929h0 = i16;
                }
                int i17 = this.f950u;
                if (i17 != -1) {
                    this.f931i0 = i17;
                }
                int i18 = this.f955z;
                if (i18 != Integer.MIN_VALUE) {
                    this.f933j0 = i18;
                }
                int i19 = this.A;
                if (i19 != Integer.MIN_VALUE) {
                    this.f935k0 = i19;
                }
            }
            if (this.f949t == -1 && this.f950u == -1 && this.f948s == -1 && this.f947r == -1) {
                int i20 = this.f924f;
                if (i20 != -1) {
                    this.f929h0 = i20;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i9 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i9;
                    }
                } else {
                    int i21 = this.f926g;
                    if (i21 != -1) {
                        this.f931i0 = i21;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i9 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i9;
                        }
                    }
                }
                int i22 = this.f920d;
                if (i22 != -1) {
                    this.f925f0 = i22;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
                    return;
                }
                int i23 = this.f922e;
                if (i23 != -1) {
                    this.f927g0 = i23;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
                }
            }
        }

        public a(int i3, int i4) {
            super(i3, i4);
            this.f914a = -1;
            this.f916b = -1;
            this.f918c = -1.0f;
            this.f920d = -1;
            this.f922e = -1;
            this.f924f = -1;
            this.f926g = -1;
            this.f928h = -1;
            this.f930i = -1;
            this.f932j = -1;
            this.f934k = -1;
            this.f936l = -1;
            this.f938m = -1;
            this.f940n = -1;
            this.f942o = -1;
            this.f944p = 0;
            this.f946q = 0.0f;
            this.f947r = -1;
            this.f948s = -1;
            this.f949t = -1;
            this.f950u = -1;
            this.f951v = Integer.MIN_VALUE;
            this.f952w = Integer.MIN_VALUE;
            this.f953x = Integer.MIN_VALUE;
            this.f954y = Integer.MIN_VALUE;
            this.f955z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = 0;
            this.D = 0.5f;
            this.E = 0.5f;
            this.F = null;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 1.0f;
            this.R = 1.0f;
            this.S = -1;
            this.T = -1;
            this.U = -1;
            this.V = false;
            this.W = false;
            this.X = null;
            this.Y = 0;
            this.Z = true;
            this.f915a0 = true;
            this.f917b0 = false;
            this.f919c0 = false;
            this.f921d0 = false;
            this.f923e0 = false;
            this.f925f0 = -1;
            this.f927g0 = -1;
            this.f929h0 = -1;
            this.f931i0 = -1;
            this.f933j0 = Integer.MIN_VALUE;
            this.f935k0 = Integer.MIN_VALUE;
            this.f937l0 = 0.5f;
            this.f945p0 = new e();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f914a = -1;
            this.f916b = -1;
            this.f918c = -1.0f;
            this.f920d = -1;
            this.f922e = -1;
            this.f924f = -1;
            this.f926g = -1;
            this.f928h = -1;
            this.f930i = -1;
            this.f932j = -1;
            this.f934k = -1;
            this.f936l = -1;
            this.f938m = -1;
            this.f940n = -1;
            this.f942o = -1;
            this.f944p = 0;
            this.f946q = 0.0f;
            this.f947r = -1;
            this.f948s = -1;
            this.f949t = -1;
            this.f950u = -1;
            this.f951v = Integer.MIN_VALUE;
            this.f952w = Integer.MIN_VALUE;
            this.f953x = Integer.MIN_VALUE;
            this.f954y = Integer.MIN_VALUE;
            this.f955z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = 0;
            this.D = 0.5f;
            this.E = 0.5f;
            this.F = null;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 1.0f;
            this.R = 1.0f;
            this.S = -1;
            this.T = -1;
            this.U = -1;
            this.V = false;
            this.W = false;
            this.X = null;
            this.Y = 0;
            this.Z = true;
            this.f915a0 = true;
            this.f917b0 = false;
            this.f919c0 = false;
            this.f921d0 = false;
            this.f923e0 = false;
            this.f925f0 = -1;
            this.f927g0 = -1;
            this.f929h0 = -1;
            this.f931i0 = -1;
            this.f933j0 = Integer.MIN_VALUE;
            this.f935k0 = Integer.MIN_VALUE;
            this.f937l0 = 0.5f;
            this.f945p0 = new e();
        }
    }
}
