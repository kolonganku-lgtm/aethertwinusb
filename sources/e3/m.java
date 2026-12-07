package e3;

import android.content.DialogInterface;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f3649e;

    public /* synthetic */ m(p pVar, int i3) {
        this.f3648d = i3;
        this.f3649e = pVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f3648d) {
            case 0:
                this.f3649e.dismiss();
                break;
            case 1:
                p pVar = this.f3649e;
                pVar.f3669f = null;
                pVar.c();
                pVar.dismiss();
                break;
            default:
                p pVar2 = this.f3649e;
                pVar2.f3669f = pVar2.getContext().getResources().getStringArray(R.array.controller_sensor_binding_values)[i3];
                pVar2.c();
                pVar2.dismiss();
                break;
        }
    }
}
