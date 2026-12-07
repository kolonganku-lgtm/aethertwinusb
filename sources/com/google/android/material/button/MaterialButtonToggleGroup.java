package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import g2.i;
import i0.o;
import i0.r;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;
import z1.p;
import z1.t;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f2766n = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<d> f2767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f2769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet<e> f2770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Comparator<MaterialButton> f2771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer[] f2772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2773j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2776m;

    public class a implements Comparator<MaterialButton> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            MaterialButton materialButton3 = materialButton;
            MaterialButton materialButton4 = materialButton2;
            int iCompareTo = Boolean.valueOf(materialButton3.isChecked()).compareTo(Boolean.valueOf(materialButton4.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton3.isPressed()).compareTo(Boolean.valueOf(materialButton4.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton3)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton4)));
        }
    }

    public class b extends i0.a {
        public b() {
        }

        @Override // i0.a
        public void d(View view, j0.b bVar) {
            this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            int i3 = MaterialButtonToggleGroup.f2766n;
            Objects.requireNonNull(materialButtonToggleGroup);
            int i4 = -1;
            if (view instanceof MaterialButton) {
                int i5 = 0;
                for (int i6 = 0; i6 < materialButtonToggleGroup.getChildCount(); i6++) {
                    if (materialButtonToggleGroup.getChildAt(i6) == view) {
                        i4 = i5;
                        break;
                    }
                    if ((materialButtonToggleGroup.getChildAt(i6) instanceof MaterialButton) && materialButtonToggleGroup.d(i6)) {
                        i5++;
                    }
                }
            }
            bVar.n(j0.b.c.a(0, 1, i4, 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    public class c implements MaterialButton.a {
        public c(a aVar) {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public void a(MaterialButton materialButton, boolean z3) {
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            if (materialButtonToggleGroup.f2773j) {
                return;
            }
            if (materialButtonToggleGroup.f2774k) {
                materialButtonToggleGroup.f2776m = z3 ? materialButton.getId() : -1;
            }
            if (MaterialButtonToggleGroup.this.f(materialButton.getId(), z3)) {
                MaterialButtonToggleGroup.this.b(materialButton.getId(), materialButton.isChecked());
            }
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final g2.c f2780e = new g2.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g2.c f2781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g2.c f2782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g2.c f2783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public g2.c f2784d;

        public d(g2.c cVar, g2.c cVar2, g2.c cVar3, g2.c cVar4) {
            this.f2781a = cVar;
            this.f2782b = cVar3;
            this.f2783c = cVar4;
            this.f2784d = cVar2;
        }
    }

    public interface e {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i3, boolean z3);
    }

    public class f implements MaterialButton.b {
        public f(a aVar) {
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(l2.a.a(context, attributeSet, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, R.attr.materialButtonToggleGroupStyle);
        this.f2767d = new ArrayList();
        this.f2768e = new c(null);
        this.f2769f = new f(null);
        this.f2770g = new LinkedHashSet<>();
        this.f2771h = new a();
        this.f2773j = false;
        TypedArray typedArrayD = p.d(getContext(), attributeSet, h1.a.f3947r, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayD.getBoolean(2, false));
        this.f2776m = typedArrayD.getResourceId(0, -1);
        this.f2775l = typedArrayD.getBoolean(1, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayD.recycle();
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        setImportantForAccessibility(1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (d(i3)) {
                return i3;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (d(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i3 = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if ((getChildAt(i4) instanceof MaterialButton) && d(i4)) {
                i3++;
            }
        }
        return i3;
    }

    private void setCheckedId(int i3) {
        this.f2776m = i3;
        b(i3, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.f2753g.add(this.f2768e);
        materialButton.setOnPressedChangeListenerInternal(this.f2769f);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i3 = firstVisibleChildIndex + 1; i3 < getChildCount(); i3++) {
            MaterialButton materialButtonC = c(i3);
            int iMin = Math.min(materialButtonC.getStrokeWidth(), c(i3 - 1).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButtonC.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(-iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
                layoutParams2.setMarginStart(0);
            }
            materialButtonC.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MaterialButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i3, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            f(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        i shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f2767d.add(new d(shapeAppearanceModel.f3870e, shapeAppearanceModel.f3873h, shapeAppearanceModel.f3871f, shapeAppearanceModel.f3872g));
        o.p(materialButton, new b());
    }

    public final void b(int i3, boolean z3) {
        Iterator<e> it = this.f2770g.iterator();
        while (it.hasNext()) {
            it.next().a(this, i3, z3);
        }
    }

    public final MaterialButton c(int i3) {
        return (MaterialButton) getChildAt(i3);
    }

    public final boolean d(int i3) {
        return getChildAt(i3).getVisibility() != 8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f2771h);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            treeMap.put(c(i3), Integer.valueOf(i3));
        }
        this.f2772i = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e(int i3, boolean z3) {
        View viewFindViewById = findViewById(i3);
        if (viewFindViewById instanceof MaterialButton) {
            this.f2773j = true;
            ((MaterialButton) viewFindViewById).setChecked(z3);
            this.f2773j = false;
        }
    }

    public final boolean f(int i3, boolean z3) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f2775l && checkedButtonIds.isEmpty()) {
            e(i3, true);
            this.f2776m = i3;
            return false;
        }
        if (z3 && this.f2774k) {
            checkedButtonIds.remove(Integer.valueOf(i3));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                e(iIntValue, false);
                b(iIntValue, false);
            }
        }
        return true;
    }

    public void g() {
        d dVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i3 = 0; i3 < childCount; i3++) {
            MaterialButton materialButtonC = c(i3);
            if (materialButtonC.getVisibility() != 8) {
                i shapeAppearanceModel = materialButtonC.getShapeAppearanceModel();
                Objects.requireNonNull(shapeAppearanceModel);
                i.b bVar = new i.b(shapeAppearanceModel);
                d dVar2 = this.f2767d.get(i3);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z3 = getOrientation() == 0;
                    if (i3 == firstVisibleChildIndex) {
                        if (!z3) {
                            g2.c cVar = dVar2.f2781a;
                            g2.c cVar2 = d.f2780e;
                            dVar = new d(cVar, cVar2, dVar2.f2782b, cVar2);
                        } else if (t.b(this)) {
                            g2.c cVar3 = d.f2780e;
                            dVar = new d(cVar3, cVar3, dVar2.f2782b, dVar2.f2783c);
                        } else {
                            g2.c cVar4 = dVar2.f2781a;
                            g2.c cVar5 = dVar2.f2784d;
                            g2.c cVar6 = d.f2780e;
                            dVar = new d(cVar4, cVar5, cVar6, cVar6);
                        }
                    } else if (i3 != lastVisibleChildIndex) {
                        dVar2 = null;
                    } else if (!z3) {
                        g2.c cVar7 = d.f2780e;
                        dVar = new d(cVar7, dVar2.f2784d, cVar7, dVar2.f2783c);
                    } else if (t.b(this)) {
                        g2.c cVar8 = dVar2.f2781a;
                        g2.c cVar9 = dVar2.f2784d;
                        g2.c cVar10 = d.f2780e;
                        dVar = new d(cVar8, cVar9, cVar10, cVar10);
                    } else {
                        g2.c cVar11 = d.f2780e;
                        dVar = new d(cVar11, cVar11, dVar2.f2782b, dVar2.f2783c);
                    }
                    dVar2 = dVar;
                }
                if (dVar2 == null) {
                    bVar.c(0.0f);
                } else {
                    bVar.f3882e = dVar2.f2781a;
                    bVar.f3885h = dVar2.f2784d;
                    bVar.f3883f = dVar2.f2782b;
                    bVar.f3884g = dVar2.f2783c;
                }
                materialButtonC.setShapeAppearanceModel(bVar.a());
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f2774k) {
            return this.f2776m;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            MaterialButton materialButtonC = c(i3);
            if (materialButtonC.isChecked()) {
                arrayList.add(Integer.valueOf(materialButtonC.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i3, int i4) {
        Integer[] numArr = this.f2772i;
        if (numArr != null && i4 < numArr.length) {
            return numArr[i4].intValue();
        }
        Log.w("MaterialButtonToggleGroup", "Child order wasn't updated");
        return i4;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        MaterialButton materialButton;
        super.onFinishInflate();
        int i3 = this.f2776m;
        if (i3 == -1 || (materialButton = (MaterialButton) findViewById(i3)) == null) {
            return;
        }
        materialButton.setChecked(true);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) j0.b.C0057b.a(1, getVisibleButtonCount(), false, this.f2774k ? 1 : 2).f4180a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        g();
        a();
        super.onMeasure(i3, i4);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.f2753g.remove(this.f2768e);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f2767d.remove(iIndexOfChild);
        }
        g();
        a();
    }

    public void setSelectionRequired(boolean z3) {
        this.f2775l = z3;
    }

    public void setSingleSelection(boolean z3) {
        if (this.f2774k != z3) {
            this.f2774k = z3;
            this.f2773j = true;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                MaterialButton materialButtonC = c(i3);
                materialButtonC.setChecked(false);
                b(materialButtonC.getId(), false);
            }
            this.f2773j = false;
            setCheckedId(-1);
        }
    }

    public void setSingleSelection(int i3) {
        setSingleSelection(getResources().getBoolean(i3));
    }
}
