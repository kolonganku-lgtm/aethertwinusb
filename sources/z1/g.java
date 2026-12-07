package z1;

import android.content.Context;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public class g extends androidx.appcompat.view.menu.e {
    public g(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, CharSequence charSequence) {
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) a(i3, i4, i5, charSequence);
        i iVar = new i(this.f285a, this, gVar);
        gVar.f326o = iVar;
        iVar.setHeaderTitle(gVar.f316e);
        return iVar;
    }
}
