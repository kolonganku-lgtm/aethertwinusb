package i0;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f4052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f4053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f4054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f4056e;

    public g(View view) {
        this.f4054c = view;
    }

    public boolean a(float f4, float f5, boolean z3) {
        ViewParent viewParentG;
        if (!this.f4055d || (viewParentG = g(0)) == null) {
            return false;
        }
        try {
            return viewParentG.onNestedFling(this.f4054c, f4, f5, z3);
        } catch (AbstractMethodError e4) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedFling", e4);
            return false;
        }
    }

    public boolean b(float f4, float f5) {
        ViewParent viewParentG;
        if (!this.f4055d || (viewParentG = g(0)) == null) {
            return false;
        }
        try {
            return viewParentG.onNestedPreFling(this.f4054c, f4, f5);
        } catch (AbstractMethodError e4) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedPreFling", e4);
            return false;
        }
    }

    public boolean c(int i3, int i4, int[] iArr, int[] iArr2, int i5) {
        ViewParent viewParentG;
        int i6;
        int i7;
        int[] iArr3;
        if (!this.f4055d || (viewParentG = g(i5)) == null) {
            return false;
        }
        if (i3 == 0 && i4 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f4054c.getLocationInWindow(iArr2);
            i6 = iArr2[0];
            i7 = iArr2[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr == null) {
            if (this.f4056e == null) {
                this.f4056e = new int[2];
            }
            iArr3 = this.f4056e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        View view = this.f4054c;
        if (viewParentG instanceof h) {
            ((h) viewParentG).n(view, i3, i4, iArr3, i5);
        } else if (i5 == 0) {
            try {
                viewParentG.onNestedPreScroll(view, i3, i4, iArr3);
            } catch (AbstractMethodError e4) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedPreScroll", e4);
            }
        }
        if (iArr2 != null) {
            this.f4054c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i6;
            iArr2[1] = iArr2[1] - i7;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public void d(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        f(i3, i4, i5, i6, null, i7, iArr2);
    }

    public boolean e(int i3, int i4, int i5, int i6, int[] iArr) {
        return f(i3, i4, i5, i6, iArr, 0, null);
    }

    public final boolean f(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        ViewParent viewParentG;
        int i8;
        int i9;
        int[] iArr3;
        if (!this.f4055d || (viewParentG = g(i7)) == null) {
            return false;
        }
        if (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f4054c.getLocationInWindow(iArr);
            i8 = iArr[0];
            i9 = iArr[1];
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (iArr2 == null) {
            if (this.f4056e == null) {
                this.f4056e = new int[2];
            }
            int[] iArr4 = this.f4056e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view = this.f4054c;
        if (viewParentG instanceof i) {
            ((i) viewParentG).k(view, i3, i4, i5, i6, i7, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i5;
            iArr3[1] = iArr3[1] + i6;
            if (viewParentG instanceof h) {
                ((h) viewParentG).l(view, i3, i4, i5, i6, i7);
            } else if (i7 == 0) {
                try {
                    viewParentG.onNestedScroll(view, i3, i4, i5, i6);
                } catch (AbstractMethodError e4) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedScroll", e4);
                }
            }
        }
        if (iArr != null) {
            this.f4054c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i8;
            iArr[1] = iArr[1] - i9;
        }
        return true;
    }

    public final ViewParent g(int i3) {
        if (i3 == 0) {
            return this.f4052a;
        }
        if (i3 != 1) {
            return null;
        }
        return this.f4053b;
    }

    public boolean h(int i3) {
        return g(i3) != null;
    }

    public boolean i(int i3, int i4) {
        boolean zOnStartNestedScroll;
        if (g(i4) != null) {
            return true;
        }
        if (this.f4055d) {
            View view = this.f4054c;
            for (ViewParent parent = this.f4054c.getParent(); parent != null; parent = parent.getParent()) {
                View view2 = this.f4054c;
                boolean z3 = parent instanceof h;
                if (z3) {
                    zOnStartNestedScroll = ((h) parent).o(view, view2, i3, i4);
                } else if (i4 == 0) {
                    try {
                        zOnStartNestedScroll = parent.onStartNestedScroll(view, view2, i3);
                    } catch (AbstractMethodError e4) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e4);
                        zOnStartNestedScroll = false;
                    }
                } else {
                    zOnStartNestedScroll = false;
                }
                if (zOnStartNestedScroll) {
                    if (i4 == 0) {
                        this.f4052a = parent;
                    } else if (i4 == 1) {
                        this.f4053b = parent;
                    }
                    View view3 = this.f4054c;
                    if (z3) {
                        ((h) parent).g(view, view3, i3, i4);
                    } else if (i4 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view, view3, i3);
                        } catch (AbstractMethodError e5) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e5);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    public void j(int i3) {
        ViewParent viewParentG = g(i3);
        if (viewParentG != null) {
            View view = this.f4054c;
            if (viewParentG instanceof h) {
                ((h) viewParentG).m(view, i3);
            } else if (i3 == 0) {
                try {
                    viewParentG.onStopNestedScroll(view);
                } catch (AbstractMethodError e4) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onStopNestedScroll", e4);
                }
            }
            if (i3 == 0) {
                this.f4052a = null;
            } else {
                if (i3 != 1) {
                    return;
                }
                this.f4053b = null;
            }
        }
    }
}
