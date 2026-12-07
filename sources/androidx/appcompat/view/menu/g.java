package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d0.b {
    public i0.b A;
    public MenuItem.OnActionExpandListener B;
    public ContextMenu.ContextMenuInfo D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f319h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f321j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f323l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e f325n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l f326o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f327p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f328q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f329r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f336y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f337z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f320i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f322k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f324m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f330s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f331t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f332u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f333v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f334w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f335x = 16;
    public boolean C = false;

    public class a implements i0.b.a {
        public a() {
        }
    }

    public g(e eVar, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7) {
        this.f336y = 0;
        this.f325n = eVar;
        this.f312a = i4;
        this.f313b = i3;
        this.f314c = i5;
        this.f315d = i6;
        this.f316e = charSequence;
        this.f336y = i7;
    }

    public static void c(StringBuilder sb, int i3, int i4, String str) {
        if ((i3 & i4) == i4) {
            sb.append(str);
        }
    }

    @Override // d0.b
    public i0.b a() {
        return this.A;
    }

    @Override // d0.b
    public d0.b b(i0.b bVar) {
        i0.b bVar2 = this.A;
        if (bVar2 != null) {
            bVar2.f4036a = null;
        }
        this.f337z = null;
        this.A = bVar;
        this.f325n.p(true);
        i0.b bVar3 = this.A;
        if (bVar3 != null) {
            bVar3.h(new a());
        }
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f336y & 8) == 0) {
            return false;
        }
        if (this.f337z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f325n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f334w && (this.f332u || this.f333v)) {
            drawable = drawable.mutate();
            if (this.f332u) {
                drawable.setTintList(this.f330s);
            }
            if (this.f333v) {
                drawable.setTintMode(this.f331t);
            }
            this.f334w = false;
        }
        return drawable;
    }

    public char e() {
        return this.f325n.n() ? this.f321j : this.f319h;
    }

    @Override // d0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!f()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f325n.f(this);
        }
        return false;
    }

    public boolean f() {
        i0.b bVar;
        if ((this.f336y & 8) == 0) {
            return false;
        }
        if (this.f337z == null && (bVar = this.A) != null) {
            this.f337z = bVar.d(this);
        }
        return this.f337z != null;
    }

    public boolean g() {
        return (this.f335x & 32) == 32;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // d0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f337z;
        if (view != null) {
            return view;
        }
        i0.b bVar = this.A;
        if (bVar == null) {
            return null;
        }
        View viewD = bVar.d(this);
        this.f337z = viewD;
        return viewD;
    }

    @Override // d0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f322k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f321j;
    }

    @Override // d0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f328q;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f313b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f323l;
        if (drawable != null) {
            return d(drawable);
        }
        int i3 = this.f324m;
        if (i3 == 0) {
            return null;
        }
        Drawable drawableA = f.a.a(this.f325n.f285a, i3);
        this.f324m = 0;
        this.f323l = drawableA;
        return d(drawableA);
    }

    @Override // d0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f330s;
    }

    @Override // d0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f331t;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f318g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f312a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.D;
    }

    @Override // d0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f320i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f319h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f314c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f326o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f316e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f317f;
        return charSequence != null ? charSequence : this.f316e;
    }

    @Override // d0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f329r;
    }

    public boolean h() {
        return (this.f335x & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f326o != null;
    }

    public d0.b i(View view) {
        int i3;
        this.f337z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i3 = this.f312a) > 0) {
            view.setId(i3);
        }
        e eVar = this.f325n;
        eVar.f295k = true;
        eVar.p(true);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f335x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f335x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f335x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        i0.b bVar = this.A;
        if (bVar == null || !bVar.g()) {
            return (this.f335x & 8) == 0;
        }
        return (this.f335x & 8) == 0 && this.A.b();
    }

    public void j(boolean z3) {
        int i3 = this.f335x;
        int i4 = (z3 ? 2 : 0) | (i3 & (-3));
        this.f335x = i4;
        if (i3 != i4) {
            this.f325n.p(false);
        }
    }

    public void k(boolean z3) {
        this.f335x = (z3 ? 4 : 0) | (this.f335x & (-5));
    }

    public void l(boolean z3) {
        if (z3) {
            this.f335x |= 32;
        } else {
            this.f335x &= -33;
        }
    }

    public boolean m(boolean z3) {
        int i3 = this.f335x;
        int i4 = (z3 ? 0 : 8) | (i3 & (-9));
        this.f335x = i4;
        return i3 != i4;
    }

    public boolean n() {
        return this.f325n.o() && e() != 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // d0.b, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        i(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c4) {
        if (this.f321j == c4) {
            return this;
        }
        this.f321j = Character.toLowerCase(c4);
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z3) {
        int i3 = this.f335x;
        int i4 = (z3 ? 1 : 0) | (i3 & (-2));
        this.f335x = i4;
        if (i3 != i4) {
            this.f325n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z3) {
        if ((this.f335x & 4) != 0) {
            e eVar = this.f325n;
            Objects.requireNonNull(eVar);
            int groupId = getGroupId();
            int size = eVar.f290f.size();
            eVar.y();
            for (int i3 = 0; i3 < size; i3++) {
                g gVar = eVar.f290f.get(i3);
                if (gVar.f313b == groupId && gVar.h() && gVar.isCheckable()) {
                    gVar.j(gVar == this);
                }
            }
            eVar.x();
        } else {
            j(z3);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f328q = charSequence;
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z3) {
        if (z3) {
            this.f335x |= 16;
        } else {
            this.f335x &= -17;
        }
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f324m = 0;
        this.f323l = drawable;
        this.f334w = true;
        this.f325n.p(false);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f330s = colorStateList;
        this.f332u = true;
        this.f334w = true;
        this.f325n.p(false);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f331t = mode;
        this.f333v = true;
        this.f334w = true;
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f318g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c4) {
        if (this.f319h == c4) {
            return this;
        }
        this.f319h = c4;
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f327p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c4, char c5) {
        this.f319h = c4;
        this.f321j = Character.toLowerCase(c5);
        this.f325n.p(false);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public void setShowAsAction(int i3) {
        int i4 = i3 & 3;
        if (i4 != 0 && i4 != 1 && i4 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f336y = i3;
        e eVar = this.f325n;
        eVar.f295k = true;
        eVar.p(true);
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i3) {
        setShowAsAction(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f316e = charSequence;
        this.f325n.p(false);
        l lVar = this.f326o;
        if (lVar != null) {
            lVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f317f = charSequence;
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f329r = charSequence;
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z3) {
        if (m(z3)) {
            e eVar = this.f325n;
            eVar.f292h = true;
            eVar.p(true);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f316e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setActionView(int i3) {
        Context context = this.f325n.f285a;
        i(LayoutInflater.from(context).inflate(i3, (ViewGroup) new LinearLayout(context), false));
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public d0.b setContentDescription(CharSequence charSequence) {
        this.f328q = charSequence;
        this.f325n.p(false);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public d0.b setTooltipText(CharSequence charSequence) {
        this.f329r = charSequence;
        this.f325n.p(false);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c4, int i3) {
        if (this.f321j == c4 && this.f322k == i3) {
            return this;
        }
        this.f321j = Character.toLowerCase(c4);
        this.f322k = KeyEvent.normalizeMetaState(i3);
        this.f325n.p(false);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c4, int i3) {
        if (this.f319h == c4 && this.f320i == i3) {
            return this;
        }
        this.f319h = c4;
        this.f320i = KeyEvent.normalizeMetaState(i3);
        this.f325n.p(false);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setShortcut(char c4, char c5, int i3, int i4) {
        this.f319h = c4;
        this.f320i = KeyEvent.normalizeMetaState(i3);
        this.f321j = Character.toLowerCase(c5);
        this.f322k = KeyEvent.normalizeMetaState(i4);
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i3) {
        this.f323l = null;
        this.f324m = i3;
        this.f334w = true;
        this.f325n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i3) {
        setTitle(this.f325n.f285a.getString(i3));
        return this;
    }
}
