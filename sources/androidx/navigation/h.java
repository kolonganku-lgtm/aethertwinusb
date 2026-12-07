package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f1690i = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<String> f1691a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, b> f1692b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Pattern f1693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Pattern f1697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1698h;

    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f1699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f1700e;

        public a(String str) {
            String[] strArrSplit = str.split("/", -1);
            this.f1699d = strArrSplit[0];
            this.f1700e = strArrSplit[1];
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int i3 = this.f1699d.equals(aVar.f1699d) ? 2 : 0;
            return this.f1700e.equals(aVar.f1700e) ? i3 + 1 : i3;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f1701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<String> f1702b = new ArrayList<>();
    }

    public h(String str, String str2, String str3) {
        this.f1693c = null;
        int iEnd = 0;
        this.f1694d = false;
        this.f1695e = false;
        this.f1697g = null;
        this.f1696f = str2;
        this.f1698h = str3;
        if (str != null) {
            Uri uri = Uri.parse(str);
            int i3 = 1;
            this.f1695e = uri.getQuery() != null;
            StringBuilder sb = new StringBuilder("^");
            if (!f1690i.matcher(str).find()) {
                sb.append("http[s]?://");
            }
            Pattern patternCompile = Pattern.compile("\\{(.+?)\\}");
            if (this.f1695e) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str);
                if (matcher.find()) {
                    a(str.substring(0, matcher.start()), sb, patternCompile);
                }
                this.f1694d = false;
                for (String str4 : uri.getQueryParameterNames()) {
                    StringBuilder sb2 = new StringBuilder();
                    String queryParameter = uri.getQueryParameter(str4);
                    Matcher matcher2 = patternCompile.matcher(queryParameter);
                    b bVar = new b();
                    while (matcher2.find()) {
                        bVar.f1702b.add(matcher2.group(i3));
                        sb2.append(Pattern.quote(queryParameter.substring(iEnd, matcher2.start())));
                        sb2.append("(.+?)?");
                        iEnd = matcher2.end();
                        i3 = 1;
                    }
                    if (iEnd < queryParameter.length()) {
                        sb2.append(Pattern.quote(queryParameter.substring(iEnd)));
                    }
                    bVar.f1701a = sb2.toString().replace(".*", "\\E.*\\Q");
                    this.f1692b.put(str4, bVar);
                    iEnd = 0;
                    i3 = 1;
                }
            } else {
                this.f1694d = a(str, sb, patternCompile);
            }
            this.f1693c = Pattern.compile(sb.toString().replace(".*", "\\E.*\\Q"), 2);
        }
        if (str3 != null) {
            if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(str3).matches()) {
                throw new IllegalArgumentException(b0.c.a("The given mimeType ", str3, " does not match to required \"type/subtype\" format"));
            }
            a aVar = new a(str3);
            StringBuilder sbA = android.support.v4.media.b.a("^(");
            sbA.append(aVar.f1699d);
            sbA.append("|[*]+)/(");
            sbA.append(aVar.f1700e);
            sbA.append("|[*]+)$");
            this.f1697g = Pattern.compile(sbA.toString().replace("*|[*]", "[\\s\\S]"));
        }
    }

    public final boolean a(String str, StringBuilder sb, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        boolean z3 = !str.contains(".*");
        int iEnd = 0;
        while (matcher.find()) {
            this.f1691a.add(matcher.group(1));
            sb.append(Pattern.quote(str.substring(iEnd, matcher.start())));
            sb.append("(.+?)");
            iEnd = matcher.end();
            z3 = false;
        }
        if (iEnd < str.length()) {
            sb.append(Pattern.quote(str.substring(iEnd)));
        }
        sb.append("($|(\\?(.)*))");
        return z3;
    }

    public final boolean b(Bundle bundle, String str, String str2, d dVar) {
        if (dVar == null) {
            bundle.putString(str, str2);
            return false;
        }
        o oVar = dVar.f1654a;
        try {
            oVar.d(bundle, str, oVar.e(str2));
            return false;
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
