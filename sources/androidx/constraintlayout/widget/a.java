package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;
import r.h;
import u.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends View {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View[] f971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashMap<Integer, String> f972k;

    public a(Context context) {
        super(context);
        this.f965d = new int[32];
        this.f971j = null;
        this.f972k = new HashMap<>();
        this.f967f = context;
        i(null);
    }

    public final void c(String str) {
        if (str == null || str.length() == 0 || this.f967f == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int identifier = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objC = constraintLayout.c(0, strTrim);
            if (objC instanceof Integer) {
                identifier = ((Integer) objC).intValue();
            }
        }
        if (identifier == 0 && constraintLayout != null) {
            identifier = h(constraintLayout, strTrim);
        }
        if (identifier == 0) {
            try {
                identifier = u.d.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (identifier == 0) {
            identifier = this.f967f.getResources().getIdentifier(strTrim, "id", this.f967f.getPackageName());
        }
        if (identifier != 0) {
            this.f972k.put(Integer.valueOf(identifier), strTrim);
            d(identifier);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    public final void d(int i3) {
        if (i3 == getId()) {
            return;
        }
        int i4 = this.f966e + 1;
        int[] iArr = this.f965d;
        if (i4 > iArr.length) {
            this.f965d = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f965d;
        int i5 = this.f966e;
        iArr2[i5] = i3;
        this.f966e = i5 + 1;
    }

    public final void e(String str) {
        if (str == null || str.length() == 0 || this.f967f == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.a) && strTrim.equals(((ConstraintLayout.a) layoutParams).X)) {
                if (childAt.getId() == -1) {
                    StringBuilder sbA = android.support.v4.media.b.a("to use ConstraintTag view ");
                    sbA.append(childAt.getClass().getSimpleName());
                    sbA.append(" must have an ID");
                    Log.w("ConstraintHelper", sbA.toString());
                } else {
                    d(childAt.getId());
                }
            }
        }
    }

    public void f(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i3 = 0; i3 < this.f966e; i3++) {
            View viewD = constraintLayout.d(this.f965d[i3]);
            if (viewD != null) {
                viewD.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewD.setTranslationZ(viewD.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void g(ConstraintLayout constraintLayout) {
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f965d, this.f966e);
    }

    public final int h(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || (resources = this.f967f.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            if (childAt.getId() != -1) {
                String resourceEntryName = null;
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public void i(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4881b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 35) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f969h = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f970i = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void j(r.e eVar, boolean z3) {
    }

    public void k() {
        if (this.f968g == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.a) {
            ((ConstraintLayout.a) layoutParams).f945p0 = (r.e) this.f968g;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f969h;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f970i;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f969h = str;
        if (str == null) {
            return;
        }
        int i3 = 0;
        this.f966e = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i3);
            if (iIndexOf == -1) {
                c(str.substring(i3));
                return;
            } else {
                c(str.substring(i3, iIndexOf));
                i3 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f970i = str;
        if (str == null) {
            return;
        }
        int i3 = 0;
        this.f966e = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i3);
            if (iIndexOf == -1) {
                e(str.substring(i3));
                return;
            } else {
                e(str.substring(i3, iIndexOf));
                i3 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f969h = null;
        this.f966e = 0;
        for (int i3 : iArr) {
            d(i3);
        }
    }

    @Override // android.view.View
    public void setTag(int i3, Object obj) {
        super.setTag(i3, obj);
        if (obj == null && this.f969h == null) {
            d(i3);
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f965d = new int[32];
        this.f971j = null;
        this.f972k = new HashMap<>();
        this.f967f = context;
        i(attributeSet);
    }
}
