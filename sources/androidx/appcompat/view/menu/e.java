package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e implements d0.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f284y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<g> f290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<g> f291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<g> f293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<g> f294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f295k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f297m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f298n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f299o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g f306v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f308x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f296l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f300p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f301q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f302r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f303s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList<g> f304t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CopyOnWriteArrayList<WeakReference<i>> f305u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f307w = false;

    public interface a {
        void a(e eVar);

        boolean b(e eVar, MenuItem menuItem);
    }

    public interface b {
        boolean b(g gVar);
    }

    public e(Context context) {
        boolean zShouldShowMenuShortcutsWhenKeyboardPresent;
        boolean z3 = false;
        this.f285a = context;
        Resources resources = context.getResources();
        this.f286b = resources;
        this.f290f = new ArrayList<>();
        this.f291g = new ArrayList<>();
        this.f292h = true;
        this.f293i = new ArrayList<>();
        this.f294j = new ArrayList<>();
        this.f295k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                zShouldShowMenuShortcutsWhenKeyboardPresent = viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zShouldShowMenuShortcutsWhenKeyboardPresent = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zShouldShowMenuShortcutsWhenKeyboardPresent) {
                z3 = true;
            }
        }
        this.f288d = z3;
    }

    public MenuItem a(int i3, int i4, int i5, CharSequence charSequence) {
        int i6;
        int i7 = ((-65536) & i5) >> 16;
        if (i7 >= 0) {
            int[] iArr = f284y;
            if (i7 < iArr.length) {
                int i8 = (iArr[i7] << 16) | (65535 & i5);
                g gVar = new g(this, i3, i4, i5, i8, charSequence, this.f296l);
                ArrayList<g> arrayList = this.f290f;
                int size = arrayList.size();
                do {
                    size--;
                    if (size < 0) {
                        i6 = 0;
                    }
                    arrayList.add(i6, gVar);
                    p(true);
                    return gVar;
                } while (arrayList.get(size).f315d > i8);
                i6 = size + 1;
                arrayList.add(i6, gVar);
                p(true);
                return gVar;
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i3, int i4, int i5, ComponentName componentName, Intent[] intentArr, Intent intent, int i6, MenuItem[] menuItemArr) {
        int i7;
        PackageManager packageManager = this.f285a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i6 & 1) == 0) {
            removeGroup(i3);
        }
        for (int i8 = 0; i8 < size; i8++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i8);
            int i9 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i9 < 0 ? intent : intentArr[i9]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            g gVar = (g) a(i3, i4, i5, resolveInfo.loadLabel(packageManager));
            gVar.setIcon(resolveInfo.loadIcon(packageManager));
            gVar.setIntent(intent2);
            if (menuItemArr != null && (i7 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i7] = gVar;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(i iVar, Context context) {
        this.f305u.add(new WeakReference<>(iVar));
        iVar.l(context, this);
        this.f295k = true;
    }

    public final void c(boolean z3) {
        if (this.f303s) {
            return;
        }
        this.f303s = true;
        for (WeakReference<i> weakReference : this.f305u) {
            i iVar = weakReference.get();
            if (iVar == null) {
                this.f305u.remove(weakReference);
            } else {
                iVar.b(this, z3);
            }
        }
        this.f303s = false;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f306v;
        if (gVar != null) {
            d(gVar);
        }
        this.f290f.clear();
        p(true);
    }

    public void clearHeader() {
        this.f298n = null;
        this.f297m = null;
        this.f299o = null;
        p(false);
    }

    @Override // android.view.Menu
    public void close() {
        c(true);
    }

    public boolean d(g gVar) {
        boolean zN = false;
        if (!this.f305u.isEmpty() && this.f306v == gVar) {
            y();
            for (WeakReference<i> weakReference : this.f305u) {
                i iVar = weakReference.get();
                if (iVar != null) {
                    zN = iVar.n(this, gVar);
                    if (zN) {
                        break;
                    }
                } else {
                    this.f305u.remove(weakReference);
                }
            }
            x();
            if (zN) {
                this.f306v = null;
            }
        }
        return zN;
    }

    public boolean e(e eVar, MenuItem menuItem) {
        a aVar = this.f289e;
        return aVar != null && aVar.b(eVar, menuItem);
    }

    public boolean f(g gVar) {
        boolean zD = false;
        if (this.f305u.isEmpty()) {
            return false;
        }
        y();
        for (WeakReference<i> weakReference : this.f305u) {
            i iVar = weakReference.get();
            if (iVar != null) {
                zD = iVar.d(this, gVar);
                if (zD) {
                    break;
                }
            } else {
                this.f305u.remove(weakReference);
            }
        }
        x();
        if (zD) {
            this.f306v = gVar;
        }
        return zD;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i3) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            g gVar = this.f290f.get(i4);
            if (gVar.f312a == i3) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (menuItemFindItem = gVar.f326o.findItem(i3)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public g g(int i3, KeyEvent keyEvent) {
        ArrayList<g> arrayList = this.f304t;
        arrayList.clear();
        h(arrayList, i3, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zN = n();
        for (int i4 = 0; i4 < size; i4++) {
            g gVar = arrayList.get(i4);
            char c4 = zN ? gVar.f321j : gVar.f319h;
            char[] cArr = keyData.meta;
            if ((c4 == cArr[0] && (metaState & 2) == 0) || ((c4 == cArr[2] && (metaState & 2) != 0) || (zN && c4 == '\b' && i3 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i3) {
        return this.f290f.get(i3);
    }

    public void h(List<g> list, int i3, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i3 == 67) {
            int size = this.f290f.size();
            for (int i4 = 0; i4 < size; i4++) {
                g gVar = this.f290f.get(i4);
                if (gVar.hasSubMenu()) {
                    gVar.f326o.h(list, i3, keyEvent);
                }
                char c4 = zN ? gVar.f321j : gVar.f319h;
                if (((modifiers & 69647) == ((zN ? gVar.f322k : gVar.f320i) & 69647)) && c4 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c4 == cArr[0] || c4 == cArr[2] || (zN && c4 == '\b' && i3 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f308x) {
            return true;
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f290f.get(i3).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void i() {
        ArrayList<g> arrayListL = l();
        if (this.f295k) {
            boolean zH = false;
            for (WeakReference<i> weakReference : this.f305u) {
                i iVar = weakReference.get();
                if (iVar == null) {
                    this.f305u.remove(weakReference);
                } else {
                    zH |= iVar.h();
                }
            }
            if (zH) {
                this.f293i.clear();
                this.f294j.clear();
                int size = arrayListL.size();
                for (int i3 = 0; i3 < size; i3++) {
                    g gVar = arrayListL.get(i3);
                    if (gVar.g()) {
                        this.f293i.add(gVar);
                    } else {
                        this.f294j.add(gVar);
                    }
                }
            } else {
                this.f293i.clear();
                this.f294j.clear();
                this.f294j.addAll(l());
            }
            this.f295k = false;
        }
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return g(i3, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public e k() {
        return this;
    }

    public ArrayList<g> l() {
        if (!this.f292h) {
            return this.f291g;
        }
        this.f291g.clear();
        int size = this.f290f.size();
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = this.f290f.get(i3);
            if (gVar.isVisible()) {
                this.f291g.add(gVar);
            }
        }
        this.f292h = false;
        this.f295k = true;
        return this.f291g;
    }

    public boolean m() {
        return this.f307w;
    }

    public boolean n() {
        return this.f287c;
    }

    public boolean o() {
        return this.f288d;
    }

    public void p(boolean z3) {
        if (this.f300p) {
            this.f301q = true;
            if (z3) {
                this.f302r = true;
                return;
            }
            return;
        }
        if (z3) {
            this.f292h = true;
            this.f295k = true;
        }
        if (this.f305u.isEmpty()) {
            return;
        }
        y();
        for (WeakReference<i> weakReference : this.f305u) {
            i iVar = weakReference.get();
            if (iVar == null) {
                this.f305u.remove(weakReference);
            } else {
                iVar.k(z3);
            }
        }
        x();
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i3, int i4) {
        return q(findItem(i3), i4);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i3, KeyEvent keyEvent, int i4) {
        g gVarG = g(i3, keyEvent);
        boolean zR = gVarG != null ? r(gVarG, null, i4) : false;
        if ((i4 & 2) != 0) {
            c(true);
        }
        return zR;
    }

    public boolean q(MenuItem menuItem, int i3) {
        return r(menuItem, null, i3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX WARN: Code duplicated, block: B:32:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0077  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00aa A[SYNTHETIC] */
    public boolean r(MenuItem menuItem, i iVar, int i3) {
        i0.b bVar;
        boolean zExpandActionView;
        i0.b bVar2;
        boolean z3;
        l lVar;
        i iVar2;
        g gVar = (g) menuItem;
        boolean zG = false;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = gVar.f327p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(gVar)) {
            e eVar = gVar.f325n;
            if (eVar.e(eVar, gVar)) {
                zExpandActionView = true;
            } else {
                Intent intent = gVar.f318g;
                if (intent != null) {
                    try {
                        gVar.f325n.f285a.startActivity(intent);
                    } catch (ActivityNotFoundException e4) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e4);
                        bVar = gVar.A;
                        if (bVar == null) {
                        }
                        zExpandActionView = false;
                        bVar2 = gVar.A;
                        if (bVar2 == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (gVar.f()) {
                            zExpandActionView |= gVar.expandActionView();
                            if (zExpandActionView) {
                                c(true);
                            }
                        } else if (gVar.hasSubMenu()) {
                            if ((i3 & 4) == 0) {
                                c(false);
                            }
                            if (!gVar.hasSubMenu()) {
                                l lVar2 = new l(this.f285a, this, gVar);
                                gVar.f326o = lVar2;
                                lVar2.setHeaderTitle(gVar.f316e);
                            }
                            lVar = gVar.f326o;
                            if (z3) {
                                bVar2.f(lVar);
                            }
                            if (!this.f305u.isEmpty()) {
                                if (iVar != null) {
                                }
                                for (WeakReference<i> weakReference : this.f305u) {
                                    iVar2 = weakReference.get();
                                    if (iVar2 == null) {
                                        this.f305u.remove(weakReference);
                                    } else if (!zG) {
                                        zG = iVar2.g(lVar);
                                    }
                                }
                            }
                            zExpandActionView |= zG;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        } else {
                            if ((i3 & 4) == 0) {
                                c(false);
                            }
                            if (!gVar.hasSubMenu()) {
                                l lVar3 = new l(this.f285a, this, gVar);
                                gVar.f326o = lVar3;
                                lVar3.setHeaderTitle(gVar.f316e);
                            }
                            lVar = gVar.f326o;
                            if (z3) {
                                bVar2.f(lVar);
                            }
                            if (!this.f305u.isEmpty()) {
                                zG = iVar != null ? iVar.g(lVar) : false;
                                while (r8.hasNext()) {
                                    iVar2 = weakReference.get();
                                    if (iVar2 == null) {
                                        this.f305u.remove(weakReference);
                                    } else if (!zG) {
                                        zG = iVar2.g(lVar);
                                    }
                                }
                            }
                            zExpandActionView |= zG;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        }
                        return zExpandActionView;
                    }
                    zExpandActionView = true;
                } else {
                    bVar = gVar.A;
                    if (bVar == null && bVar.e()) {
                        zExpandActionView = true;
                    } else {
                        zExpandActionView = false;
                    }
                }
            }
        } else {
            zExpandActionView = true;
        }
        bVar2 = gVar.A;
        if (bVar2 == null && bVar2.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (gVar.f()) {
            zExpandActionView |= gVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (gVar.hasSubMenu() || z3) {
            if ((i3 & 4) == 0) {
                c(false);
            }
            if (!gVar.hasSubMenu()) {
                l lVar4 = new l(this.f285a, this, gVar);
                gVar.f326o = lVar4;
                lVar4.setHeaderTitle(gVar.f316e);
            }
            lVar = gVar.f326o;
            if (z3) {
                bVar2.f(lVar);
            }
            if (!this.f305u.isEmpty()) {
                if (iVar != null) {
                }
                while (r8.hasNext()) {
                    iVar2 = weakReference.get();
                    if (iVar2 == null) {
                        this.f305u.remove(weakReference);
                    } else if (!zG) {
                        zG = iVar2.g(lVar);
                    }
                }
            }
            zExpandActionView |= zG;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i3 & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public void removeGroup(int i3) {
        int size = size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (this.f290f.get(i4).f313b == i3) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            int size2 = this.f290f.size() - i4;
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                if (i5 >= size2 || this.f290f.get(i4).f313b != i3) {
                    break;
                }
                s(i4, false);
                i5 = i6;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i3) {
        int size = size();
        int i4 = 0;
        while (i4 < size) {
            if (this.f290f.get(i4).f312a == i3) {
                s(i4, true);
            }
            i4++;
        }
        i4 = -1;
        s(i4, true);
    }

    public final void s(int i3, boolean z3) {
        if (i3 < 0 || i3 >= this.f290f.size()) {
            return;
        }
        this.f290f.remove(i3);
        if (z3) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i3, boolean z3, boolean z4) {
        int size = this.f290f.size();
        for (int i4 = 0; i4 < size; i4++) {
            g gVar = this.f290f.get(i4);
            if (gVar.f313b == i3) {
                gVar.k(z4);
                gVar.setCheckable(z3);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z3) {
        this.f307w = z3;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i3, boolean z3) {
        int size = this.f290f.size();
        for (int i4 = 0; i4 < size; i4++) {
            g gVar = this.f290f.get(i4);
            if (gVar.f313b == i3) {
                gVar.setEnabled(z3);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i3, boolean z3) {
        int size = this.f290f.size();
        boolean z4 = false;
        for (int i4 = 0; i4 < size; i4++) {
            g gVar = this.f290f.get(i4);
            if (gVar.f313b == i3 && gVar.m(z3)) {
                z4 = true;
            }
        }
        if (z4) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z3) {
        this.f287c = z3;
        p(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f290f.size();
    }

    public void t(i iVar) {
        for (WeakReference<i> weakReference : this.f305u) {
            i iVar2 = weakReference.get();
            if (iVar2 == null || iVar2 == iVar) {
                this.f305u.remove(weakReference);
            }
        }
    }

    public void u(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((l) item.getSubMenu()).u(bundle);
            }
        }
        int i4 = bundle.getInt("android:menu:expandedactionview");
        if (i4 <= 0 || (menuItemFindItem = findItem(i4)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void v(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((l) item.getSubMenu()).v(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void w(int i3, CharSequence charSequence, int i4, Drawable drawable, View view) {
        Resources resources = this.f286b;
        if (view != null) {
            this.f299o = view;
            this.f297m = null;
            this.f298n = null;
        } else {
            if (i3 > 0) {
                this.f297m = resources.getText(i3);
            } else if (charSequence != null) {
                this.f297m = charSequence;
            }
            if (i4 > 0) {
                Context context = this.f285a;
                Object obj = z.a.f5284a;
                this.f298n = context.getDrawable(i4);
            } else if (drawable != null) {
                this.f298n = drawable;
            }
            this.f299o = null;
        }
        p(false);
    }

    public void x() {
        this.f300p = false;
        if (this.f301q) {
            this.f301q = false;
            p(this.f302r);
        }
    }

    public void y() {
        if (this.f300p) {
            return;
        }
        this.f300p = true;
        this.f301q = false;
        this.f302r = false;
    }

    @Override // android.view.Menu
    public MenuItem add(int i3) {
        return a(0, 0, 0, this.f286b.getString(i3));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3) {
        return addSubMenu(0, 0, 0, this.f286b.getString(i3));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i4, int i5, CharSequence charSequence) {
        return a(i3, i4, i5, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, CharSequence charSequence) {
        g gVar = (g) a(i3, i4, i5, charSequence);
        l lVar = new l(this.f285a, this, gVar);
        gVar.f326o = lVar;
        lVar.setHeaderTitle(gVar.f316e);
        return lVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i4, int i5, int i6) {
        return a(i3, i4, i5, this.f286b.getString(i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i4, int i5, int i6) {
        return addSubMenu(i3, i4, i5, this.f286b.getString(i6));
    }
}
