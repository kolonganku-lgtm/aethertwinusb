package androidx.preference;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d implements Preference.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PreferenceGroup f1835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f1836b;

    public d(c cVar, PreferenceGroup preferenceGroup) {
        this.f1836b = cVar;
        this.f1835a = preferenceGroup;
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        this.f1835a.X(Integer.MAX_VALUE);
        c cVar = this.f1836b;
        cVar.f1829g.removeCallbacks(cVar.f1830h);
        cVar.f1829g.post(cVar.f1830h);
        Objects.requireNonNull(this.f1835a);
        return true;
    }
}
