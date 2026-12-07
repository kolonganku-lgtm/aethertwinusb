package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class g0 extends ListView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Field f668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f671m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f672n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l0.c f673o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f674p;

    public static class a extends g.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f675e;

        public a(Drawable drawable) {
            super(drawable);
            this.f675e = true;
        }

        @Override // g.a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f675e) {
                this.f3787d.draw(canvas);
            }
        }

        @Override // g.a, android.graphics.drawable.Drawable
        public void setHotspot(float f4, float f5) {
            if (this.f675e) {
                this.f3787d.setHotspot(f4, f5);
            }
        }

        @Override // g.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i3, int i4, int i5, int i6) {
            if (this.f675e) {
                this.f3787d.setHotspotBounds(i3, i4, i5, i6);
            }
        }

        @Override // g.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f675e) {
                return this.f3787d.setState(iArr);
            }
            return false;
        }

        @Override // g.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z3, boolean z4) {
            if (this.f675e) {
                return super.setVisible(z3, z4);
            }
            return false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0 g0Var = g0.this;
            g0Var.f674p = null;
            g0Var.drawableStateChanged();
        }
    }

    public g0(Context context, boolean z3) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f662d = new Rect();
        this.f663e = 0;
        this.f664f = 0;
        this.f665g = 0;
        this.f666h = 0;
        this.f671m = z3;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f668j = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
        }
    }

    private void setSelectorEnabled(boolean z3) {
        a aVar = this.f669k;
        if (aVar != null) {
            aVar.f675e = z3;
        }
    }

    public int a(int i3, int i4, int i5) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        View view = null;
        while (i6 < count) {
            int itemViewType = adapter.getItemViewType(i6);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = adapter.getView(i6, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i9 = layoutParams.height;
            view.measure(i3, i9 > 0 ? View.MeasureSpec.makeMeasureSpec(i9, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i6 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i4) {
                return (i5 < 0 || i6 <= i5 || i8 <= 0 || measuredHeight == i4) ? i4 : i8;
            }
            if (i5 >= 0 && i6 >= i5) {
                i8 = measuredHeight;
            }
            i6++;
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:67:0x012a  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0144  */
    /* JADX WARN: Code duplicated, block: B:73:0x0148  */
    /* JADX WARN: Code duplicated, block: B:75:0x015a  */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0162  */
    public boolean b(MotionEvent motionEvent, int i3) {
        boolean z3;
        View childAt;
        View childAt2;
        l0.c cVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z4 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z3 = true;
            } else if (actionMasked != 3) {
                z3 = true;
                z4 = false;
            } else {
                z3 = false;
                z4 = false;
            }
            if (z3 || z4) {
                this.f672n = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f667i - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z3) {
                if (this.f673o == null) {
                    this.f673o = new l0.c(this);
                }
                l0.c cVar2 = this.f673o;
                boolean z5 = cVar2.f4321s;
                cVar2.f4321s = true;
                cVar2.onTouch(this, motionEvent);
            } else {
                cVar = this.f673o;
                if (cVar != null) {
                    if (cVar.f4321s) {
                        cVar.d();
                    }
                    cVar.f4321s = false;
                }
            }
            return z3;
        }
        z3 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i3);
        if (iFindPointerIndex < 0) {
            z3 = false;
            z4 = false;
        } else {
            int x3 = (int) motionEvent.getX(iFindPointerIndex);
            int y3 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x3, y3);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f4 = x3;
                float f5 = y3;
                this.f672n = true;
                drawableHotspotChanged(f4, f5);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i4 = this.f667i;
                if (i4 != -1 && (childAt = getChildAt(i4 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f667i = iPointToPosition;
                childAt3.drawableHotspotChanged(f4 - childAt3.getLeft(), f5 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z6 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z6) {
                    selector.setVisible(false, false);
                }
                Rect rect = this.f662d;
                rect.set(childAt3.getLeft(), childAt3.getTop(), childAt3.getRight(), childAt3.getBottom());
                rect.left -= this.f663e;
                rect.top -= this.f664f;
                rect.right += this.f665g;
                rect.bottom += this.f666h;
                try {
                    boolean z7 = this.f668j.getBoolean(this);
                    if (childAt3.isEnabled() != z7) {
                        this.f668j.set(this, Boolean.valueOf(!z7));
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                } catch (IllegalAccessException e4) {
                    e4.printStackTrace();
                }
                if (z6) {
                    Rect rect2 = this.f662d;
                    float fExactCenterX = rect2.exactCenterX();
                    float fExactCenterY = rect2.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f4, f5);
                }
                setSelectorEnabled(false);
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z4 = false;
                z3 = true;
            }
        }
        if (z3) {
            this.f672n = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f667i - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f672n = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f667i - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z3) {
            if (this.f673o == null) {
                this.f673o = new l0.c(this);
            }
            l0.c cVar3 = this.f673o;
            boolean z8 = cVar3.f4321s;
            cVar3.f4321s = true;
            cVar3.onTouch(this, motionEvent);
        } else {
            cVar = this.f673o;
            if (cVar != null) {
                if (cVar.f4321s) {
                    cVar.d();
                }
                cVar.f4321s = false;
            }
        }
        return z3;
    }

    public final void c() {
        Drawable selector = getSelector();
        if (selector != null && this.f672n && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Drawable selector;
        if (!this.f662d.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.f662d);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f674p != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f671m || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f671m || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f671m || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f671m && this.f670l) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f674p = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f674p == null) {
            b bVar = new b();
            this.f674p = bVar;
            post(bVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                c();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f667i = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.f674p;
        if (bVar != null) {
            g0 g0Var = g0.this;
            g0Var.f674p = null;
            g0Var.removeCallbacks(bVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z3) {
        this.f670l = z3;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        a aVar = drawable != null ? new a(drawable) : null;
        this.f669k = aVar;
        super.setSelector(aVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f663e = rect.left;
        this.f664f = rect.top;
        this.f665g = rect.right;
        this.f666h = rect.bottom;
    }
}
