package xyz.aethersx2.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.appcompat.app.AlertController;
import androidx.preference.Preference;
import e3.l;
import java.util.ArrayList;
import java.util.Arrays;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class MemoryCardNamePreference extends Preference {
    public int R;
    public boolean S;

    public static class a implements Preference.g<MemoryCardNamePreference> {
        @Override // androidx.preference.Preference.g
        public CharSequence a(Preference preference) {
            MemoryCardNamePreference memoryCardNamePreference = (MemoryCardNamePreference) preference;
            String strS = memoryCardNamePreference.S();
            if (memoryCardNamePreference.S && strS == null) {
                return memoryCardNamePreference.f1768d.getString(R.string.game_properties_use_global_setting);
            }
            if (TextUtils.isEmpty(strS)) {
                return memoryCardNamePreference.f1768d.getString(R.string.memory_card_empty_slot);
            }
            MemoryCardInfo memoryCardInfo = NativeLibrary.getMemoryCardInfo(memoryCardNamePreference.S());
            return memoryCardInfo == null ? memoryCardNamePreference.f1768d.getString(R.string.memory_card_unknown_file) : memoryCardInfo.getDescription(memoryCardNamePreference.f1768d);
        }
    }

    public MemoryCardNamePreference(Context context) {
        super(context);
        this.R = 0;
        this.S = false;
        I(false);
        this.P = new a();
        o();
        T(0);
    }

    public static final String R(int i3) {
        return String.format("MemoryCards/Slot%d_Filename", Integer.valueOf(i3));
    }

    public final String S() {
        x0.e eVarJ = j();
        if (eVarJ != null) {
            return eVarJ.c(this.f1779o, null);
        }
        SharedPreferences sharedPreferencesK = k();
        if (sharedPreferencesK != null) {
            return sharedPreferencesK.getString(this.f1779o, null);
        }
        return null;
    }

    public void T(int i3) {
        this.R = i3;
        J(R(i3));
    }

    @Override // androidx.preference.Preference
    public void t(x0.h hVar) {
        super.t(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f A[SYNTHETIC] */
    @Override // androidx.preference.Preference
    public void u() {
        SharedPreferences sharedPreferencesK;
        boolean z3;
        int i3;
        MemoryCardInfo[] availableMemoryCards = NativeLibrary.getAvailableMemoryCards(true);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strS = S();
        int size = -1;
        if (this.S) {
            size = strS == null ? arrayList.size() : -1;
            arrayList.add(null);
            arrayList2.add(this.f1768d.getString(R.string.game_properties_use_global_setting));
        }
        if (size < 0 && TextUtils.isEmpty(strS)) {
            size = arrayList.size();
        }
        arrayList.add("");
        arrayList2.add(this.f1768d.getString(R.string.memory_card_empty_slot));
        if (availableMemoryCards != null) {
            Arrays.sort(availableMemoryCards);
            for (MemoryCardInfo memoryCardInfo : availableMemoryCards) {
                String name = memoryCardInfo.getName();
                x0.e eVarJ = j();
                if (eVarJ != null) {
                    int i4 = 1;
                    while (true) {
                        if (i4 > 2) {
                            sharedPreferencesK = k();
                            if (sharedPreferencesK != null) {
                                i3 = 1;
                                while (true) {
                                    if (i3 <= 2) {
                                        if (i3 == this.R || !TextUtils.equals(sharedPreferencesK.getString(R(i3), null), name)) {
                                            i3++;
                                        }
                                    }
                                }
                            }
                            z3 = false;
                        } else if (i4 == this.R || !TextUtils.equals(eVarJ.c(R(i4), null), name)) {
                            i4++;
                        }
                        z3 = true;
                    }
                } else {
                    sharedPreferencesK = k();
                    if (sharedPreferencesK != null) {
                        i3 = 1;
                        while (true) {
                            if (i3 <= 2) {
                                if (i3 == this.R) {
                                    z3 = true;
                                }
                                i3++;
                            }
                        }
                    }
                    z3 = false;
                }
                if (!z3) {
                    if (TextUtils.equals(strS, memoryCardInfo.getName())) {
                        size = arrayList.size();
                    }
                    arrayList.add(memoryCardInfo.getName());
                    arrayList2.add(memoryCardInfo.getDescription(this.f1768d));
                }
            }
        }
        String[] strArr = new String[arrayList2.size()];
        arrayList2.toArray(strArr);
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this.f1768d);
        String string = this.f1768d.getString(R.string.memory_card_select_title, Integer.valueOf(this.R));
        AlertController.b bVar = aVar.f196a;
        bVar.f166d = string;
        l lVar = new l(this, arrayList);
        bVar.f178p = strArr;
        bVar.f180r = lVar;
        bVar.f185w = size;
        bVar.f184v = true;
        aVar.a();
        aVar.a().show();
    }
}
