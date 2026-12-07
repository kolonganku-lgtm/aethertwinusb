package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, i.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.app.d f310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f311f;

    public f(e eVar) {
        this.f309d = eVar;
    }

    @Override // androidx.appcompat.view.menu.i.a
    public void b(e eVar, boolean z3) {
        androidx.appcompat.app.d dVar;
        if ((z3 || eVar == this.f309d) && (dVar = this.f310e) != null) {
            dVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.i.a
    public boolean c(e eVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i3) {
        this.f309d.q(((c.a) this.f311f.a()).getItem(i3), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        c cVar = this.f311f;
        e eVar = this.f309d;
        i.a aVar = cVar.f274h;
        if (aVar != null) {
            aVar.b(eVar, true);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i3, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i3 == 82 || i3 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f310e.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f310e.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f309d.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f309d.performShortcut(i3, keyEvent, 0);
    }
}
