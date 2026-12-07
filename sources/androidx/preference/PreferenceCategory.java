package androidx.preference;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import x0.h;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, a0.d.a(context, R.attr.preferenceCategoryStyle, android.R.attr.preferenceCategoryStyle), 0);
    }

    @Override // androidx.preference.Preference
    public boolean O() {
        return !super.n();
    }

    @Override // androidx.preference.Preference
    public boolean n() {
        return false;
    }

    @Override // androidx.preference.Preference
    public void t(h hVar) {
        super.t(hVar);
        if (Build.VERSION.SDK_INT >= 28) {
            hVar.f1937d.setAccessibilityHeading(true);
        }
    }

    @Override // androidx.preference.Preference
    @Deprecated
    public void y(j0.b bVar) {
        if (Build.VERSION.SDK_INT < 28) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = bVar.f4163a.getCollectionItemInfo();
            j0.b.c cVar = collectionItemInfo != null ? new j0.b.c(collectionItemInfo) : null;
            if (cVar == null) {
                return;
            }
            bVar.n(j0.b.c.a(((AccessibilityNodeInfo.CollectionItemInfo) cVar.f4181a).getRowIndex(), ((AccessibilityNodeInfo.CollectionItemInfo) cVar.f4181a).getRowSpan(), ((AccessibilityNodeInfo.CollectionItemInfo) cVar.f4181a).getColumnIndex(), ((AccessibilityNodeInfo.CollectionItemInfo) cVar.f4181a).getColumnSpan(), true, ((AccessibilityNodeInfo.CollectionItemInfo) cVar.f4181a).isSelected()));
        }
    }
}
