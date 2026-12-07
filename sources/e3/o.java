package e3;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public class o implements DialogInterface.OnKeyListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f3664d;

    public o(p pVar) {
        this.f3664d = pVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i3, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            return this.f3664d.onKeyDown(i3, keyEvent);
        }
        if (keyEvent.getAction() == 1) {
            return this.f3664d.onKeyUp(i3, keyEvent);
        }
        return false;
    }
}
