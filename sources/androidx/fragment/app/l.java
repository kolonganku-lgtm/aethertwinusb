package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.b0.n;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class l extends n implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler X;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f1387g0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Dialog f1389i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f1390j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f1391k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f1392l0;
    public Runnable Y = new a();
    public DialogInterface.OnCancelListener Z = new b();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public DialogInterface.OnDismissListener f1381a0 = new c();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1382b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1383c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f1384d0 = true;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f1385e0 = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f1386f0 = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public androidx.lifecycle.l<androidx.lifecycle.g> f1388h0 = new d();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f1393m0 = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            l lVar = l.this;
            lVar.f1381a0.onDismiss(lVar.f1389i0);
        }
    }

    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            l lVar = l.this;
            Dialog dialog = lVar.f1389i0;
            if (dialog != null) {
                lVar.onCancel(dialog);
            }
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            l lVar = l.this;
            Dialog dialog = lVar.f1389i0;
            if (dialog != null) {
                lVar.onDismiss(dialog);
            }
        }
    }

    public class d implements androidx.lifecycle.l<androidx.lifecycle.g> {
        public d() {
        }
    }

    public class e extends v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f1398a;

        public e(v vVar) {
            this.f1398a = vVar;
        }

        @Override // androidx.fragment.app.v
        public View c(int i3) {
            if (this.f1398a.g()) {
                return this.f1398a.c(i3);
            }
            Dialog dialog = l.this.f1389i0;
            if (dialog != null) {
                return dialog.findViewById(i3);
            }
            return null;
        }

        @Override // androidx.fragment.app.v
        public boolean g() {
            return this.f1398a.g() || l.this.f1393m0;
        }
    }

    @Override // androidx.fragment.app.n
    public void L(Context context) {
        super.L(context);
        this.S.d(this.f1388h0);
        if (this.f1392l0) {
            return;
        }
        this.f1391k0 = false;
    }

    @Override // androidx.fragment.app.n
    public void N(Bundle bundle) {
        super.N(bundle);
        this.X = new Handler();
        this.f1385e0 = this.f1426z == 0;
        if (bundle != null) {
            this.f1382b0 = bundle.getInt("android:style", 0);
            this.f1383c0 = bundle.getInt("android:theme", 0);
            this.f1384d0 = bundle.getBoolean("android:cancelable", true);
            this.f1385e0 = bundle.getBoolean("android:showsDialog", this.f1385e0);
            this.f1386f0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.n
    public void P() {
        this.F = true;
        Dialog dialog = this.f1389i0;
        if (dialog != null) {
            this.f1390j0 = true;
            dialog.setOnDismissListener(null);
            this.f1389i0.dismiss();
            if (!this.f1391k0) {
                onDismiss(this.f1389i0);
            }
            this.f1389i0 = null;
            this.f1393m0 = false;
        }
    }

    @Override // androidx.fragment.app.n
    public void Q() {
        this.F = true;
        if (!this.f1392l0 && !this.f1391k0) {
            this.f1391k0 = true;
        }
        this.S.g(this.f1388h0);
    }

    @Override // androidx.fragment.app.n
    public LayoutInflater R(Bundle bundle) {
        LayoutInflater layoutInflaterR = super.R(bundle);
        boolean z3 = this.f1385e0;
        if (!z3 || this.f1387g0) {
            if (b0.N(2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (this.f1385e0) {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                } else {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                }
            }
            return layoutInflaterR;
        }
        if (z3 && !this.f1393m0) {
            try {
                this.f1387g0 = true;
                Dialog dialogS0 = s0(bundle);
                this.f1389i0 = dialogS0;
                if (this.f1385e0) {
                    int i3 = this.f1382b0;
                    if (i3 == 1 || i3 == 2) {
                        dialogS0.requestWindowFeature(1);
                    } else if (i3 == 3) {
                        Window window = dialogS0.getWindow();
                        if (window != null) {
                            window.addFlags(24);
                        }
                        dialogS0.requestWindowFeature(1);
                    }
                    Context contextM = m();
                    if (contextM instanceof Activity) {
                        this.f1389i0.setOwnerActivity((Activity) contextM);
                    }
                    this.f1389i0.setCancelable(this.f1384d0);
                    this.f1389i0.setOnCancelListener(this.Z);
                    this.f1389i0.setOnDismissListener(this.f1381a0);
                    this.f1393m0 = true;
                } else {
                    this.f1389i0 = null;
                }
                this.f1387g0 = false;
            } catch (Throwable th) {
                this.f1387g0 = false;
                throw th;
            }
        }
        if (b0.N(2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f1389i0;
        return dialog != null ? layoutInflaterR.cloneInContext(dialog.getContext()) : layoutInflaterR;
    }

    @Override // androidx.fragment.app.n
    public void U(Bundle bundle) {
        Dialog dialog = this.f1389i0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i3 = this.f1382b0;
        if (i3 != 0) {
            bundle.putInt("android:style", i3);
        }
        int i4 = this.f1383c0;
        if (i4 != 0) {
            bundle.putInt("android:theme", i4);
        }
        boolean z3 = this.f1384d0;
        if (!z3) {
            bundle.putBoolean("android:cancelable", z3);
        }
        boolean z4 = this.f1385e0;
        if (!z4) {
            bundle.putBoolean("android:showsDialog", z4);
        }
        int i5 = this.f1386f0;
        if (i5 != -1) {
            bundle.putInt("android:backStackId", i5);
        }
    }

    @Override // androidx.fragment.app.n
    public void V() {
        this.F = true;
        Dialog dialog = this.f1389i0;
        if (dialog != null) {
            this.f1390j0 = false;
            dialog.show();
            View decorView = this.f1389i0.getWindow().getDecorView();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // androidx.fragment.app.n
    public void W() {
        this.F = true;
        Dialog dialog = this.f1389i0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.n
    public void Y(Bundle bundle) {
        Bundle bundle2;
        this.F = true;
        if (this.f1389i0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1389i0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.n
    public void Z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.Z(layoutInflater, viewGroup, bundle);
        if (this.H != null || this.f1389i0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1389i0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.n
    public v h() {
        return new e(new n.a());
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f1390j0) {
            return;
        }
        if (b0.N(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        r0(true, true);
    }

    public final void r0(boolean z3, boolean z4) {
        if (this.f1391k0) {
            return;
        }
        this.f1391k0 = true;
        this.f1392l0 = false;
        Dialog dialog = this.f1389i0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f1389i0.dismiss();
            if (!z4) {
                if (Looper.myLooper() == this.X.getLooper()) {
                    onDismiss(this.f1389i0);
                } else {
                    this.X.post(this.Y);
                }
            }
        }
        this.f1390j0 = true;
        if (this.f1386f0 < 0) {
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(u());
            aVar.o(this);
            if (z3) {
                aVar.i(true);
                return;
            } else {
                aVar.d();
                return;
            }
        }
        b0 b0VarU = u();
        int i3 = this.f1386f0;
        if (i3 >= 0) {
            b0VarU.A(b0VarU.new n(null, i3, 1), false);
            this.f1386f0 = -1;
        } else {
            throw new IllegalArgumentException("Bad id: " + i3);
        }
    }

    public Dialog s0(Bundle bundle) {
        if (b0.N(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(f0(), this.f1383c0);
    }

    public final Dialog t0() {
        Dialog dialog = this.f1389i0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void u0(b0 b0Var, String str) {
        this.f1391k0 = false;
        this.f1392l0 = true;
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(b0Var);
        aVar.f(0, this, str, 1);
        aVar.d();
    }
}
