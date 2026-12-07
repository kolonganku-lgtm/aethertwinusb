package c;

import android.content.Context;
import android.content.Intent;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a<String[], Map<String, Boolean>> {
    @Override // c.a
    public Intent a(Context context, String[] strArr) {
        return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
    }

    @Override // c.a
    public a.C0031a<Map<String, Boolean>> b(Context context, String[] strArr) {
        String[] strArr2 = strArr;
        if (strArr2 == null || strArr2.length == 0) {
            return new a.C0031a<>(Collections.emptyMap());
        }
        o.a aVar = new o.a();
        boolean z3 = true;
        for (String str : strArr2) {
            boolean z4 = z.a.a(context, str) == 0;
            aVar.put(str, Boolean.valueOf(z4));
            if (!z4) {
                z3 = false;
            }
        }
        if (z3) {
            return new a.C0031a<>(aVar);
        }
        return null;
    }

    @Override // c.a
    public Map<String, Boolean> c(int i3, Intent intent) {
        if (i3 != -1) {
            return Collections.emptyMap();
        }
        if (intent == null) {
            return Collections.emptyMap();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        int length = stringArrayExtra.length;
        for (int i4 = 0; i4 < length; i4++) {
            map.put(stringArrayExtra[i4], Boolean.valueOf(intArrayExtra[i4] == 0));
        }
        return map;
    }
}
