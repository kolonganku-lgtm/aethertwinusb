package e;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    public interface b {
        void a(boolean z3);
    }

    @Deprecated
    public static abstract class c {
        public abstract void a();
    }

    public boolean a() {
        return false;
    }

    public abstract boolean b();

    public abstract void c(boolean z3);

    public abstract int d();

    public abstract Context e();

    public boolean f() {
        return false;
    }

    public abstract void g(Configuration configuration);

    public void h() {
    }

    public abstract boolean i(int i3, KeyEvent keyEvent);

    public boolean j(KeyEvent keyEvent) {
        return false;
    }

    public boolean k() {
        return false;
    }

    public abstract void l(boolean z3);

    public abstract void m(boolean z3);

    public abstract void n(boolean z3);

    public abstract void o(int i3);

    public abstract void p(CharSequence charSequence);

    public i.a q(i.a.InterfaceC0053a interfaceC0053a) {
        return null;
    }

    /* JADX INFO: renamed from: e.a$a, reason: collision with other inner class name */
    public static class C0046a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3365a;

        public C0046a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3365a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.f3283b);
            this.f3365a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0046a(int i3, int i4) {
            super(i3, i4);
            this.f3365a = 0;
            this.f3365a = 8388627;
        }

        public C0046a(C0046a c0046a) {
            super((ViewGroup.MarginLayoutParams) c0046a);
            this.f3365a = 0;
            this.f3365a = c0046a.f3365a;
        }

        public C0046a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3365a = 0;
        }
    }
}
