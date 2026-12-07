package j;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import o.h;

/* JADX INFO: loaded from: classes.dex */
public class e extends b implements Menu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0.a f4158d;

    public e(Context context, d0.a aVar) {
        super(context);
        if (aVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f4158d = aVar;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return d(this.f4158d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i3, int i4, int i5, ComponentName componentName, Intent[] intentArr, Intent intent, int i6, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f4158d.addIntentOptions(i3, i4, i5, componentName, intentArr, intent, i6, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i7 = 0; i7 < length; i7++) {
                menuItemArr[i7] = d(menuItemArr2[i7]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return e(this.f4158d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        h<d0.b, MenuItem> hVar = this.f4145b;
        if (hVar != null) {
            hVar.clear();
        }
        h<d0.c, SubMenu> hVar2 = this.f4146c;
        if (hVar2 != null) {
            hVar2.clear();
        }
        this.f4158d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f4158d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i3) {
        return d(this.f4158d.findItem(i3));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i3) {
        return d(this.f4158d.getItem(i3));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f4158d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return this.f4158d.isShortcutKey(i3, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i3, int i4) {
        return this.f4158d.performIdentifierAction(i3, i4);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i3, KeyEvent keyEvent, int i4) {
        return this.f4158d.performShortcut(i3, keyEvent, i4);
    }

    @Override // android.view.Menu
    public void removeGroup(int i3) {
        if (this.f4145b != null) {
            int i4 = 0;
            while (true) {
                h<d0.b, MenuItem> hVar = this.f4145b;
                if (i4 >= hVar.f4451f) {
                    break;
                }
                if (hVar.p(i4).getGroupId() == i3) {
                    this.f4145b.q(i4);
                    i4--;
                }
                i4++;
            }
        }
        this.f4158d.removeGroup(i3);
    }

    @Override // android.view.Menu
    public void removeItem(int i3) {
        if (this.f4145b != null) {
            int i4 = 0;
            while (true) {
                h<d0.b, MenuItem> hVar = this.f4145b;
                if (i4 >= hVar.f4451f) {
                    break;
                }
                if (hVar.p(i4).getItemId() == i3) {
                    this.f4145b.q(i4);
                    break;
                }
                i4++;
            }
        }
        this.f4158d.removeItem(i3);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i3, boolean z3, boolean z4) {
        this.f4158d.setGroupCheckable(i3, z3, z4);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i3, boolean z3) {
        this.f4158d.setGroupEnabled(i3, z3);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i3, boolean z3) {
        this.f4158d.setGroupVisible(i3, z3);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z3) {
        this.f4158d.setQwertyMode(z3);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f4158d.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i3) {
        return d(this.f4158d.add(i3));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3) {
        return e(this.f4158d.addSubMenu(i3));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i4, int i5, CharSequence charSequence) {
        return d(this.f4158d.add(i3, i4, i5, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, CharSequence charSequence) {
        return e(this.f4158d.addSubMenu(i3, i4, i5, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i4, int i5, int i6) {
        return d(this.f4158d.add(i3, i4, i5, i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, int i6) {
        return e(this.f4158d.addSubMenu(i3, i4, i5, i6));
    }
}
