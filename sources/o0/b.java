package o0;

import android.graphics.Rect;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class b {

    public interface a<T> {
    }

    /* JADX INFO: renamed from: o0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0069b<T, V> {
    }

    public static class c<T> implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f4471a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f4472b = new Rect();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4473c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a<T> f4474d;

        public c(boolean z3, a<T> aVar) {
            this.f4473c = z3;
            this.f4474d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t3, T t4) {
            Rect rect = this.f4471a;
            Rect rect2 = this.f4472b;
            ((o0.a.C0068a) this.f4474d).a(t3, rect);
            ((o0.a.C0068a) this.f4474d).a(t4, rect2);
            int i3 = rect.top;
            int i4 = rect2.top;
            if (i3 < i4) {
                return -1;
            }
            if (i3 > i4) {
                return 1;
            }
            int i5 = rect.left;
            int i6 = rect2.left;
            if (i5 < i6) {
                return this.f4473c ? 1 : -1;
            }
            if (i5 > i6) {
                return this.f4473c ? -1 : 1;
            }
            int i7 = rect.bottom;
            int i8 = rect2.bottom;
            if (i7 < i8) {
                return -1;
            }
            if (i7 > i8) {
                return 1;
            }
            int i9 = rect.right;
            int i10 = rect2.right;
            if (i9 < i10) {
                return this.f4473c ? 1 : -1;
            }
            if (i9 > i10) {
                return this.f4473c ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    public static boolean a(int i3, Rect rect, Rect rect2, Rect rect3) {
        boolean z3;
        int i4;
        int i5;
        boolean zB = b(i3, rect, rect2);
        if (b(i3, rect, rect3) || !zB) {
            return false;
        }
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else if (rect.right <= rect3.left) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else if (rect.top >= rect3.bottom) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else if (rect.left >= rect3.right) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 || i3 == 17 || i3 == 66) {
            return true;
        }
        int iD = d(i3, rect, rect2);
        if (i3 == 17) {
            i4 = rect.left;
            i5 = rect3.left;
        } else if (i3 == 33) {
            i4 = rect.top;
            i5 = rect3.top;
        } else if (i3 == 66) {
            i4 = rect3.right;
            i5 = rect.right;
        } else {
            if (i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i4 = rect3.bottom;
            i5 = rect.bottom;
        }
        return iD < Math.max(1, i4 - i5);
    }

    public static boolean b(int i3, Rect rect, Rect rect2) {
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static boolean c(Rect rect, Rect rect2, int i3) {
        if (i3 == 17) {
            int i4 = rect.right;
            int i5 = rect2.right;
            return (i4 > i5 || rect.left >= i5) && rect.left > rect2.left;
        }
        if (i3 == 33) {
            int i6 = rect.bottom;
            int i7 = rect2.bottom;
            return (i6 > i7 || rect.top >= i7) && rect.top > rect2.top;
        }
        if (i3 == 66) {
            int i8 = rect.left;
            int i9 = rect2.left;
            return (i8 < i9 || rect.right <= i9) && rect.right < rect2.right;
        }
        if (i3 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i10 = rect.top;
        int i11 = rect2.top;
        return (i10 < i11 || rect.bottom <= i11) && rect.bottom < rect2.bottom;
    }

    public static int d(int i3, Rect rect, Rect rect2) {
        int i4;
        int i5;
        if (i3 == 17) {
            i4 = rect.left;
            i5 = rect2.right;
        } else if (i3 == 33) {
            i4 = rect.top;
            i5 = rect2.bottom;
        } else if (i3 == 66) {
            i4 = rect2.left;
            i5 = rect.right;
        } else {
            if (i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i4 = rect2.top;
            i5 = rect.bottom;
        }
        return Math.max(0, i4 - i5);
    }

    public static int e(int i3, Rect rect, Rect rect2) {
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }
}
