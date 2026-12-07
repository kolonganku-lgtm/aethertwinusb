package o0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import i0.o;
import i0.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import o.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends i0.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rect f4457n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final o0.b.a<j0.b> f4458o = new C0068a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final o0.b.InterfaceC0069b<i<j0.b>, j0.b> f4459p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f4464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f4465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f4466j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4460d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f4461e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f4462f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f4463g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4467k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4468l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4469m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: o0.a$a, reason: collision with other inner class name */
    public class C0068a implements o0.b.a<j0.b> {
        public void a(Object obj, Rect rect) {
            ((j0.b) obj).f4163a.getBoundsInParent(rect);
        }
    }

    public class b implements o0.b.InterfaceC0069b<i<j0.b>, j0.b> {
    }

    public class c extends j0.c {
        public c() {
        }

        @Override // j0.c
        public j0.b a(int i3) {
            return new j0.b(AccessibilityNodeInfo.obtain(a.this.o(i3).f4163a));
        }

        @Override // j0.c
        public j0.b b(int i3) {
            int i4 = i3 == 2 ? a.this.f4467k : a.this.f4468l;
            if (i4 == Integer.MIN_VALUE) {
                return null;
            }
            return new j0.b(AccessibilityNodeInfo.obtain(a.this.o(i4).f4163a));
        }

        @Override // j0.c
        public boolean c(int i3, int i4, Bundle bundle) {
            int i5;
            a aVar = a.this;
            if (i3 == -1) {
                View view = aVar.f4465i;
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                return view.performAccessibilityAction(i4, bundle);
            }
            boolean z3 = true;
            if (i4 == 1) {
                return aVar.t(i3);
            }
            if (i4 == 2) {
                return aVar.k(i3);
            }
            if (i4 != 64) {
                return i4 != 128 ? aVar.p(i3, i4, bundle) : aVar.j(i3);
            }
            if (aVar.f4464h.isEnabled() && aVar.f4464h.isTouchExplorationEnabled() && (i5 = aVar.f4467k) != i3) {
                if (i5 != Integer.MIN_VALUE) {
                    aVar.j(i5);
                }
                aVar.f4467k = i3;
                aVar.f4465i.invalidate();
                aVar.u(i3, 32768);
            } else {
                z3 = false;
            }
            return z3;
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f4465i = view;
        this.f4464h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // i0.a
    public j0.c b(View view) {
        if (this.f4466j == null) {
            this.f4466j = new c();
        }
        return this.f4466j;
    }

    @Override // i0.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f4033a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // i0.a
    public void d(View view, j0.b bVar) {
        this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
        q(bVar);
    }

    public final boolean j(int i3) {
        if (this.f4467k != i3) {
            return false;
        }
        this.f4467k = Integer.MIN_VALUE;
        this.f4465i.invalidate();
        u(i3, 65536);
        return true;
    }

    public final boolean k(int i3) {
        if (this.f4468l != i3) {
            return false;
        }
        this.f4468l = Integer.MIN_VALUE;
        s(i3, false);
        u(i3, 8);
        return true;
    }

    public final j0.b l(int i3) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        j0.b bVar = new j0.b(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        accessibilityNodeInfoObtain.setClassName("android.view.View");
        Rect rect = f4457n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        bVar.o(this.f4465i);
        r(i3, bVar);
        if (bVar.i() == null && bVar.g() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.getBoundsInParent(this.f4461e);
        if (this.f4461e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iD = bVar.d();
        if ((iD & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iD & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(this.f4465i.getContext().getPackageName());
        View view = this.f4465i;
        bVar.f4165c = i3;
        accessibilityNodeInfoObtain.setSource(view, i3);
        boolean z3 = false;
        if (this.f4467k == i3) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            accessibilityNodeInfoObtain.addAction(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            accessibilityNodeInfoObtain.addAction(64);
        }
        boolean z4 = this.f4468l == i3;
        if (z4) {
            accessibilityNodeInfoObtain.addAction(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            accessibilityNodeInfoObtain.addAction(1);
        }
        accessibilityNodeInfoObtain.setFocused(z4);
        this.f4465i.getLocationOnScreen(this.f4463g);
        accessibilityNodeInfoObtain.getBoundsInScreen(this.f4460d);
        if (this.f4460d.equals(rect)) {
            accessibilityNodeInfoObtain.getBoundsInParent(this.f4460d);
            if (bVar.f4164b != -1) {
                j0.b bVar2 = new j0.b(AccessibilityNodeInfo.obtain());
                for (int i4 = bVar.f4164b; i4 != -1; i4 = bVar2.f4164b) {
                    View view2 = this.f4465i;
                    bVar2.f4164b = -1;
                    bVar2.f4163a.setParent(view2, -1);
                    bVar2.f4163a.setBoundsInParent(f4457n);
                    r(i4, bVar2);
                    bVar2.f4163a.getBoundsInParent(this.f4461e);
                    Rect rect2 = this.f4460d;
                    Rect rect3 = this.f4461e;
                    rect2.offset(rect3.left, rect3.top);
                }
                bVar2.f4163a.recycle();
            }
            this.f4460d.offset(this.f4463g[0] - this.f4465i.getScrollX(), this.f4463g[1] - this.f4465i.getScrollY());
        }
        if (this.f4465i.getLocalVisibleRect(this.f4462f)) {
            this.f4462f.offset(this.f4463g[0] - this.f4465i.getScrollX(), this.f4463g[1] - this.f4465i.getScrollY());
            if (this.f4460d.intersect(this.f4462f)) {
                bVar.f4163a.setBoundsInScreen(this.f4460d);
                Rect rect4 = this.f4460d;
                if (rect4 != null && !rect4.isEmpty() && this.f4465i.getWindowVisibility() == 0) {
                    Object parent = this.f4465i.getParent();
                    while (true) {
                        if (!(parent instanceof View)) {
                            if (parent == null) {
                                break;
                            }
                            z3 = true;
                            break;
                        }
                        View view3 = (View) parent;
                        if (view3.getAlpha() <= 0.0f || view3.getVisibility() != 0) {
                            break;
                        }
                        parent = view3.getParent();
                    }
                }
                if (z3) {
                    bVar.f4163a.setVisibleToUser(true);
                }
            }
        }
        return bVar;
    }

    public abstract void m(List<Integer> list);

    /* JADX WARN: Code duplicated, block: B:95:0x01ad  */
    public final boolean n(int i3, Rect rect) {
        Object obj;
        j0.b bVar;
        int iF;
        boolean z3;
        ArrayList arrayList = new ArrayList();
        m(arrayList);
        i iVar = new i();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iVar.g(((Integer) arrayList.get(i4)).intValue(), l(((Integer) arrayList.get(i4)).intValue()));
        }
        int i5 = this.f4468l;
        j0.b bVar2 = i5 == Integer.MIN_VALUE ? null : (j0.b) iVar.d(i5);
        int i6 = -1;
        if (i3 == 1 || i3 == 2) {
            View view = this.f4465i;
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            boolean z4 = view.getLayoutDirection() == 1;
            o0.b.InterfaceC0069b<i<j0.b>, j0.b> interfaceC0069b = f4459p;
            o0.b.a<j0.b> aVar = f4458o;
            Objects.requireNonNull((b) interfaceC0069b);
            int iH = iVar.h();
            ArrayList arrayList2 = new ArrayList(iH);
            for (int i7 = 0; i7 < iH; i7++) {
                if (iVar.f4453d) {
                    iVar.c();
                }
                arrayList2.add((j0.b) iVar.f4455f[i7]);
            }
            Collections.sort(arrayList2, new o0.b.c(z4, aVar));
            if (i3 == 1) {
                int size = arrayList2.size();
                if (bVar2 != null) {
                    size = arrayList2.indexOf(bVar2);
                }
                int i8 = size - 1;
                if (i8 >= 0) {
                    obj = arrayList2.get(i8);
                } else {
                    obj = null;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (bVar2 == null ? -1 : arrayList2.lastIndexOf(bVar2)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            bVar = (j0.b) obj;
        } else {
            if (i3 != 17 && i3 != 33 && i3 != 66 && i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i9 = this.f4468l;
            if (i9 != Integer.MIN_VALUE) {
                o(i9).f4163a.getBoundsInParent(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                View view2 = this.f4465i;
                int width = view2.getWidth();
                int height = view2.getHeight();
                if (i3 == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i3 == 33) {
                    rect2.set(0, height, width, height);
                } else if (i3 == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            o0.b.InterfaceC0069b<i<j0.b>, j0.b> interfaceC0069b2 = f4459p;
            o0.b.a<j0.b> aVar2 = f4458o;
            Rect rect3 = new Rect(rect2);
            if (i3 == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i3 == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i3 == 66) {
                rect3.offset(-(rect2.width() + 1), 0);
            } else {
                if (i3 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                rect3.offset(0, -(rect2.height() + 1));
            }
            Objects.requireNonNull((b) interfaceC0069b2);
            int iH2 = iVar.h();
            Rect rect4 = new Rect();
            bVar = null;
            for (int i10 = 0; i10 < iH2; i10++) {
                if (iVar.f4453d) {
                    iVar.c();
                }
                j0.b bVar3 = (j0.b) iVar.f4455f[i10];
                if (bVar3 != bVar2) {
                    ((C0068a) aVar2).a(bVar3, rect4);
                    if (o0.b.c(rect2, rect4, i3)) {
                        if (o0.b.c(rect2, rect3, i3) && !o0.b.a(i3, rect2, rect4, rect3)) {
                            if (!o0.b.a(i3, rect2, rect3, rect4)) {
                                int iD = o0.b.d(i3, rect2, rect4);
                                int iE = o0.b.e(i3, rect2, rect4);
                                int i11 = (iE * iE) + (iD * 13 * iD);
                                int iD2 = o0.b.d(i3, rect2, rect3);
                                int iE2 = o0.b.e(i3, rect2, rect3);
                                if (i11 < (iE2 * iE2) + (iD2 * 13 * iD2)) {
                                }
                            }
                            z3 = false;
                        }
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        rect3.set(rect4);
                        bVar = bVar3;
                    }
                }
            }
        }
        j0.b bVar4 = bVar;
        if (bVar4 == null) {
            iF = Integer.MIN_VALUE;
        } else {
            if (iVar.f4453d) {
                iVar.c();
            }
            for (int i12 = 0; i12 < iVar.f4456g; i12++) {
                if (iVar.f4455f[i12] == bVar4) {
                    i6 = i12;
                    break;
                }
            }
            iF = iVar.f(i6);
        }
        return t(iF);
    }

    public j0.b o(int i3) {
        if (i3 != -1) {
            return l(i3);
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.f4465i);
        j0.b bVar = new j0.b(accessibilityNodeInfoObtain);
        View view = this.f4465i;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        m(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            bVar.f4163a.addChild(this.f4465i, ((Integer) arrayList.get(i4)).intValue());
        }
        return bVar;
    }

    public abstract boolean p(int i3, int i4, Bundle bundle);

    public void q(j0.b bVar) {
    }

    public abstract void r(int i3, j0.b bVar);

    public void s(int i3, boolean z3) {
    }

    public final boolean t(int i3) {
        int i4;
        if ((!this.f4465i.isFocused() && !this.f4465i.requestFocus()) || (i4 = this.f4468l) == i3) {
            return false;
        }
        if (i4 != Integer.MIN_VALUE) {
            k(i4);
        }
        if (i3 == Integer.MIN_VALUE) {
            return false;
        }
        this.f4468l = i3;
        s(i3, true);
        u(i3, 8);
        return true;
    }

    public final boolean u(int i3, int i4) {
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i3 == Integer.MIN_VALUE || !this.f4464h.isEnabled() || (parent = this.f4465i.getParent()) == null) {
            return false;
        }
        if (i3 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i4);
            j0.b bVarO = o(i3);
            accessibilityEventObtain.getText().add(bVarO.i());
            accessibilityEventObtain.setContentDescription(bVarO.g());
            accessibilityEventObtain.setScrollable(bVarO.f4163a.isScrollable());
            accessibilityEventObtain.setPassword(bVarO.f4163a.isPassword());
            accessibilityEventObtain.setEnabled(bVarO.j());
            accessibilityEventObtain.setChecked(bVarO.f4163a.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(bVarO.e());
            accessibilityEventObtain.setSource(this.f4465i, i3);
            accessibilityEventObtain.setPackageName(this.f4465i.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i4);
            this.f4465i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        return parent.requestSendAccessibilityEvent(this.f4465i, accessibilityEventObtain);
    }

    public final void v(int i3) {
        int i4 = this.f4469m;
        if (i4 == i3) {
            return;
        }
        this.f4469m = i3;
        u(i3, 128);
        u(i4, 256);
    }
}
