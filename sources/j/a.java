package j;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class a implements d0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f4128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f4129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f4130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f4131d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f4133f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f4135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f4136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f4137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f4138k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4132e = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4134g = 4096;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4139l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f4140m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4141n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4142o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4143p = 16;

    public a(Context context, int i3, int i4, int i5, CharSequence charSequence) {
        this.f4136i = context;
        this.f4128a = charSequence;
    }

    @Override // d0.b
    public i0.b a() {
        return null;
    }

    @Override // d0.b
    public d0.b b(i0.b bVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f4135h;
        if (drawable != null) {
            if (this.f4141n || this.f4142o) {
                this.f4135h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f4135h = drawableMutate;
                if (this.f4141n) {
                    drawableMutate.setTintList(this.f4139l);
                }
                if (this.f4142o) {
                    this.f4135h.setTintMode(this.f4140m);
                }
            }
        }
    }

    @Override // d0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // d0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // d0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // d0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f4134g;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f4133f;
    }

    @Override // d0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f4137j;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f4135h;
    }

    @Override // d0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f4139l;
    }

    @Override // d0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f4140m;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f4130c;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // d0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f4132e;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f4131d;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f4128a;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f4129b;
        return charSequence != null ? charSequence : this.f4128a;
    }

    @Override // d0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f4138k;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // d0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f4143p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f4143p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f4143p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f4143p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c4) {
        this.f4133f = Character.toLowerCase(c4);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z3) {
        this.f4143p = (z3 ? 1 : 0) | (this.f4143p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z3) {
        this.f4143p = (z3 ? 2 : 0) | (this.f4143p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f4137j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z3) {
        this.f4143p = (z3 ? 16 : 0) | (this.f4143p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f4135h = drawable;
        c();
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f4139l = colorStateList;
        this.f4141n = true;
        c();
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f4140m = mode;
        this.f4142o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f4130c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c4) {
        this.f4131d = c4;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c4, char c5) {
        this.f4131d = c4;
        this.f4133f = Character.toLowerCase(c5);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public void setShowAsAction(int i3) {
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i3) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f4128a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f4129b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f4138k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z3) {
        this.f4143p = (this.f4143p & 8) | (z3 ? 0 : 8);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setActionView(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c4, int i3) {
        this.f4133f = Character.toLowerCase(c4);
        this.f4134g = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public d0.b setContentDescription(CharSequence charSequence) {
        this.f4137j = charSequence;
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c4, int i3) {
        this.f4131d = c4;
        this.f4132e = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i3) {
        this.f4128a = this.f4136i.getResources().getString(i3);
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public d0.b setTooltipText(CharSequence charSequence) {
        this.f4138k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i3) {
        Context context = this.f4136i;
        Object obj = z.a.f5284a;
        this.f4135h = context.getDrawable(i3);
        c();
        return this;
    }

    @Override // d0.b, android.view.MenuItem
    public MenuItem setShortcut(char c4, char c5, int i3, int i4) {
        this.f4131d = c4;
        this.f4132e = KeyEvent.normalizeMetaState(i3);
        this.f4133f = Character.toLowerCase(c5);
        this.f4134g = KeyEvent.normalizeMetaState(i4);
        return this;
    }
}
