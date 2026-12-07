package t;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.constraintlayout.widget.a implements d.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View[] f4833o;

    @Override // t.d.c
    public void a(d dVar, int i3, int i4) {
    }

    @Override // t.d.c
    public void b(d dVar, int i3, int i4, float f4) {
    }

    public float getProgress() {
        return this.f4832n;
    }

    @Override // androidx.constraintlayout.widget.a
    public void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.e.f4887h);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 1) {
                    this.f4830l = typedArrayObtainStyledAttributes.getBoolean(index, this.f4830l);
                } else if (index == 0) {
                    this.f4831m = typedArrayObtainStyledAttributes.getBoolean(index, this.f4831m);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f4) {
        this.f4832n = f4;
        int i3 = 0;
        if (this.f966e <= 0) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            int childCount = viewGroup.getChildCount();
            while (i3 < childCount) {
                boolean z3 = viewGroup.getChildAt(i3) instanceof c;
                i3++;
            }
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
        View[] viewArr = this.f971j;
        if (viewArr == null || viewArr.length != this.f966e) {
            this.f971j = new View[this.f966e];
        }
        for (int i4 = 0; i4 < this.f966e; i4++) {
            this.f971j[i4] = constraintLayout.d(this.f965d[i4]);
        }
        this.f4833o = this.f971j;
        while (i3 < this.f966e) {
            View view = this.f4833o[i3];
            i3++;
        }
    }
}
