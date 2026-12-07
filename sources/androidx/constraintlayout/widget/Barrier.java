package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import u.e;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f894m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r.a f895n;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f895n.f4601t0;
    }

    public int getMargin() {
        return this.f895n.f4602u0;
    }

    public int getType() {
        return this.f893l;
    }

    @Override // androidx.constraintlayout.widget.a
    public void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.f895n = new r.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4881b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.f895n.f4601t0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.f895n.f4602u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f968g = this.f895n;
        k();
    }

    @Override // androidx.constraintlayout.widget.a
    public void j(r.e eVar, boolean z3) {
        int i3 = this.f893l;
        this.f894m = i3;
        if (z3) {
            if (i3 == 5) {
                this.f894m = 1;
            } else if (i3 == 6) {
                this.f894m = 0;
            }
        } else if (i3 == 5) {
            this.f894m = 0;
        } else if (i3 == 6) {
            this.f894m = 1;
        }
        if (eVar instanceof r.a) {
            ((r.a) eVar).f4600s0 = this.f894m;
        }
    }

    public void setAllowsGoneWidget(boolean z3) {
        this.f895n.f4601t0 = z3;
    }

    public void setDpMargin(int i3) {
        this.f895n.f4602u0 = (int) ((i3 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i3) {
        this.f895n.f4602u0 = i3;
    }

    public void setType(int i3) {
        this.f893l = i3;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
