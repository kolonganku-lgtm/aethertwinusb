package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public boolean Z;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, a0.d.a(context, R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle), 0);
        this.Z = true;
    }

    @Override // androidx.preference.Preference
    public void u() {
        PreferenceManager.b onNavigateToScreenListener;
        if (this.f1780p != null || this.f1781q != null || U() == 0 || (onNavigateToScreenListener = this.f1769e.getOnNavigateToScreenListener()) == null) {
            return;
        }
        b bVar = (b) onNavigateToScreenListener;
        if (bVar.j() instanceof b.f) {
            ((b.f) bVar.j()).a(bVar, this);
        }
    }
}
