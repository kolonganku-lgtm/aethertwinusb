package e;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class m extends Dialog implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f3436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0.e.a f3437e;

    public class a implements i0.e.a {
        public a() {
        }

        @Override // i0.e.a
        public boolean i(KeyEvent keyEvent) {
            return m.this.b(keyEvent);
        }
    }

    public m(Context context, int i3) {
        int i4;
        if (i3 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i4 = typedValue.resourceId;
        } else {
            i4 = i3;
        }
        super(context, i4);
        this.f3437e = new a();
        g gVarA = a();
        if (i3 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i3 = typedValue2.resourceId;
        }
        gVarA.A(i3);
        gVarA.m(null);
    }

    public g a() {
        if (this.f3436d == null) {
            int i3 = g.f3371d;
            this.f3436d = new h(getContext(), getWindow(), this, this);
        }
        return this.f3436d;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().c(view, layoutParams);
    }

    public boolean b(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // e.f
    public void c(i.a aVar) {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        a().n();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return i0.e.b(this.f3437e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i3) {
        return (T) a().f(i3);
    }

    @Override // e.f
    public void g(i.a aVar) {
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        a().k();
    }

    @Override // e.f
    public i.a j(i.a.InterfaceC0053a interfaceC0053a) {
        return null;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        a().j();
        super.onCreate(bundle);
        a().m(bundle);
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        a().s();
    }

    @Override // android.app.Dialog
    public void setContentView(int i3) {
        a().v(i3);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().B(charSequence);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        a().w(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().x(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i3) {
        super.setTitle(i3);
        a().B(getContext().getString(i3));
    }
}
