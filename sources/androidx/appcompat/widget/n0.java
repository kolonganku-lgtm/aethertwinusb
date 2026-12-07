package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class n0 extends l0 implements m0 {
    public static Method F;
    public m0 E;

    public static class a extends g0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f759q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f760r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public m0 f761s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public MenuItem f762t;

        public a(Context context, boolean z3) {
            super(context, z3);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f759q = 21;
                this.f760r = 22;
            } else {
                this.f759q = 22;
                this.f760r = 21;
            }
        }

        @Override // androidx.appcompat.widget.g0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int headersCount;
            androidx.appcompat.view.menu.d dVar;
            int iPointToPosition;
            int i3;
            if (this.f761s != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    dVar = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    headersCount = 0;
                    dVar = (androidx.appcompat.view.menu.d) adapter;
                }
                androidx.appcompat.view.menu.g item = null;
                if (motionEvent.getAction() != 10 && (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i3 = iPointToPosition - headersCount) >= 0 && i3 < dVar.getCount()) {
                    item = dVar.getItem(i3);
                }
                MenuItem menuItem = this.f762t;
                if (menuItem != item) {
                    androidx.appcompat.view.menu.e eVar = dVar.f278d;
                    if (menuItem != null) {
                        this.f761s.k(eVar, menuItem);
                    }
                    this.f762t = item;
                    if (item != null) {
                        this.f761s.g(eVar, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i3, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i3 == this.f759q) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i3 != this.f760r) {
                return super.onKeyDown(i3, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (androidx.appcompat.view.menu.d) adapter).f278d.c(false);
            return true;
        }

        public void setHoverListener(m0 m0Var) {
            this.f761s = m0Var;
        }

        @Override // androidx.appcompat.widget.g0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                F = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public n0(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, null, i3, i4);
    }

    @Override // androidx.appcompat.widget.m0
    public void g(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        m0 m0Var = this.E;
        if (m0Var != null) {
            m0Var.g(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.m0
    public void k(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        m0 m0Var = this.E;
        if (m0Var != null) {
            m0Var.k(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.l0
    public g0 q(Context context, boolean z3) {
        a aVar = new a(context, z3);
        aVar.setHoverListener(this);
        return aVar;
    }
}
