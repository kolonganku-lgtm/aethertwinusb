package e3;

import android.content.Intent;
import androidx.preference.Preference;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import java.util.Objects;
import xyz.aethersx2.android.CreateMemoryCardActivity;
import xyz.aethersx2.android.MainActivity;
import xyz.aethersx2.android.SaveStateManagerActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements com.google.android.material.tabs.c.b, SwipeRefreshLayout.h, NavigationView.a, Preference.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3689a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3690b;

    public /* synthetic */ s(MainActivity mainActivity) {
        this.f3690b = mainActivity;
    }

    public /* synthetic */ s(SaveStateManagerActivity saveStateManagerActivity) {
        this.f3690b = saveStateManagerActivity;
    }

    public /* synthetic */ s(xyz.aethersx2.android.b bVar) {
        this.f3690b = bVar;
    }

    public /* synthetic */ s(xyz.aethersx2.android.c cVar) {
        this.f3690b = cVar;
    }

    public /* synthetic */ s(xyz.aethersx2.android.e eVar) {
        this.f3690b = eVar;
    }

    public /* synthetic */ s(xyz.aethersx2.android.i.b bVar) {
        this.f3690b = bVar;
    }

    public /* synthetic */ s(xyz.aethersx2.android.i.c cVar) {
        this.f3690b = cVar;
    }

    public /* synthetic */ s(xyz.aethersx2.android.i iVar) {
        this.f3690b = iVar;
    }

    @Override // com.google.android.material.tabs.c.b
    public void a(TabLayout.f fVar, int i3) {
        switch (this.f3689a) {
            case 0:
                xyz.aethersx2.android.b bVar = (xyz.aethersx2.android.b) this.f3690b;
                int i4 = xyz.aethersx2.android.b.f5126d0;
                Objects.requireNonNull(bVar);
                if (i3 == 0) {
                    fVar.a(R.string.controller_settings_tab_touchscreen);
                } else if (i3 > 2) {
                    fVar.a(R.string.controller_settings_tab_hotkeys);
                } else {
                    fVar.b(bVar.E(R.string.controller_settings_tab_port, Integer.valueOf(i3)));
                }
                break;
            default:
                xyz.aethersx2.android.i iVar = (xyz.aethersx2.android.i) this.f3690b;
                int i5 = xyz.aethersx2.android.i.Z;
                fVar.b(iVar.z().getStringArray(R.array.settings_tabs)[i3]);
                break;
        }
    }

    @Override // androidx.preference.Preference.e
    public boolean b(Preference preference) {
        switch (this.f3689a) {
            case 6:
                xyz.aethersx2.android.i.b bVar = (xyz.aethersx2.android.i.b) this.f3690b;
                int i3 = xyz.aethersx2.android.i.b.f5196h0;
                Objects.requireNonNull(bVar);
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.setType("*/*");
                intent.addCategory("android.intent.category.OPENABLE");
                bVar.q0(intent, bVar.f5197f0);
                break;
            default:
                xyz.aethersx2.android.i.c cVar = (xyz.aethersx2.android.i.c) this.f3690b;
                int i4 = xyz.aethersx2.android.i.c.f5199f0;
                Objects.requireNonNull(cVar);
                cVar.q0(new Intent(cVar.j(), (Class<?>) CreateMemoryCardActivity.class), 1);
                break;
        }
        return true;
    }
}
