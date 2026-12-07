package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.i0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f1704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f1706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f1707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<h> f1708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o.i<c> f1709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashMap<String, d> f1710k;

    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final i f1711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f1712e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f1713f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f1714g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f1715h;

        public a(i iVar, Bundle bundle, boolean z3, boolean z4, int i3) {
            this.f1711d = iVar;
            this.f1712e = bundle;
            this.f1713f = z3;
            this.f1714g = z4;
            this.f1715h = i3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            boolean z3 = this.f1713f;
            if (z3 && !aVar.f1713f) {
                return 1;
            }
            if (!z3 && aVar.f1713f) {
                return -1;
            }
            Bundle bundle = this.f1712e;
            if (bundle != null && aVar.f1712e == null) {
                return 1;
            }
            if (bundle == null && aVar.f1712e != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size() - aVar.f1712e.size();
                if (size > 0) {
                    return 1;
                }
                if (size < 0) {
                    return -1;
                }
            }
            boolean z4 = this.f1714g;
            if (z4 && !aVar.f1714g) {
                return 1;
            }
            if (z4 || !aVar.f1714g) {
                return this.f1715h - aVar.f1715h;
            }
            return -1;
        }
    }

    static {
        new HashMap();
    }

    public i(q<? extends i> qVar) {
        this.f1703d = r.b(qVar.getClass());
    }

    public static String b(Context context, int i3) {
        if (i3 <= 16777215) {
            return Integer.toString(i3);
        }
        try {
            return context.getResources().getResourceName(i3);
        } catch (Resources.NotFoundException unused) {
            return Integer.toString(i3);
        }
    }

    public Bundle a(Bundle bundle) {
        HashMap<String, d> map;
        if (bundle == null && ((map = this.f1710k) == null || map.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        HashMap<String, d> map2 = this.f1710k;
        if (map2 != null) {
            for (Map.Entry<String, d> entry : map2.entrySet()) {
                d value = entry.getValue();
                String key = entry.getKey();
                if (value.f1656c) {
                    value.f1654a.d(bundle2, key, value.f1657d);
                }
            }
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            HashMap<String, d> map3 = this.f1710k;
            if (map3 != null) {
                for (Map.Entry<String, d> entry2 : map3.entrySet()) {
                    d value2 = entry2.getValue();
                    String key2 = entry2.getKey();
                    boolean z3 = false;
                    if (value2.f1655b || !bundle2.containsKey(key2) || bundle2.get(key2) != null) {
                        try {
                            value2.f1654a.a(bundle2, key2);
                            z3 = true;
                        } catch (ClassCastException unused) {
                        }
                    }
                    if (!z3) {
                        StringBuilder sbA = android.support.v4.media.b.a("Wrong argument type for '");
                        sbA.append(entry2.getKey());
                        sbA.append("' in argument bundle. ");
                        sbA.append(entry2.getValue().f1654a.b());
                        sbA.append(" expected.");
                        throw new IllegalArgumentException(sbA.toString());
                    }
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a c(i0 i0Var) {
        Bundle bundle;
        Bundle bundle2;
        Matcher matcher;
        Uri uri;
        Matcher matcher2;
        ArrayList<h> arrayList = this.f1708i;
        Bundle bundle3 = null;
        if (arrayList == null) {
            return null;
        }
        a aVar = null;
        for (h hVar : arrayList) {
            Uri uri2 = (Uri) i0Var.f1349b;
            if (uri2 != null) {
                HashMap<String, d> map = this.f1710k;
                Map mapEmptyMap = map == null ? Collections.emptyMap() : Collections.unmodifiableMap(map);
                Matcher matcher3 = hVar.f1693c.matcher(uri2.toString());
                if (!matcher3.matches()) {
                    bundle2 = bundle3;
                    break;
                }
                bundle2 = new Bundle();
                int size = hVar.f1691a.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        if (!hVar.f1695e) {
                            break;
                        }
                        for (String str : hVar.f1692b.keySet()) {
                            h.b bVar = hVar.f1692b.get(str);
                            String queryParameter = uri2.getQueryParameter(str);
                            if (queryParameter != null) {
                                matcher2 = Pattern.compile(bVar.f1701a).matcher(queryParameter);
                                if (!matcher2.matches()) {
                                    matcher = matcher2;
                                }
                            } else {
                                matcher = bundle3;
                            }
                            matcher = matcher2;
                            int i4 = 0;
                            while (true) {
                                if (i4 < bVar.f1702b.size()) {
                                    String strDecode = matcher != 0 ? Uri.decode(matcher.group(i4 + 1)) : bundle3;
                                    String str2 = bVar.f1702b.get(i4);
                                    d dVar = (d) mapEmptyMap.get(str2);
                                    if (strDecode != null) {
                                        uri = uri2;
                                        if (!strDecode.replaceAll("[{}]", "").equals(str2) && hVar.b(bundle2, str2, strDecode, dVar)) {
                                            bundle2 = null;
                                            break;
                                        }
                                    } else {
                                        uri = uri2;
                                    }
                                    i4++;
                                    uri2 = uri;
                                    bundle3 = null;
                                }
                            }
                        }
                        break;
                    }
                    String str3 = hVar.f1691a.get(i3);
                    i3++;
                    if (hVar.b(bundle2, str3, Uri.decode(matcher3.group(i3)), (d) mapEmptyMap.get(str3))) {
                    }
                    bundle2 = bundle3;
                    break;
                }
                bundle = bundle2;
            } else {
                bundle = null;
            }
            String str4 = (String) i0Var.f1350c;
            boolean z3 = str4 != null && str4.equals(hVar.f1696f);
            String str5 = (String) i0Var.f1351d;
            int iCompareTo = str5 != null ? (hVar.f1698h == null || !hVar.f1697g.matcher(str5).matches()) ? -1 : new h.a(hVar.f1698h).compareTo(new h.a(str5)) : -1;
            if (bundle != null || z3 || iCompareTo > -1) {
                a aVar2 = new a(this, bundle, hVar.f1694d, z3, iCompareTo);
                if (aVar == null || aVar2.compareTo(aVar) > 0) {
                    aVar = aVar2;
                }
            }
            bundle3 = null;
        }
        return aVar;
    }

    public void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, w0.a.f4917e);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        this.f1705f = resourceId;
        this.f1706g = null;
        this.f1706g = b(context, resourceId);
        this.f1707h = typedArrayObtainAttributes.getText(0);
        typedArrayObtainAttributes.recycle();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String str = this.f1706g;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(this.f1705f));
        } else {
            sb.append(str);
        }
        sb.append(")");
        if (this.f1707h != null) {
            sb.append(" label=");
            sb.append(this.f1707h);
        }
        return sb.toString();
    }
}
