package c3;

import java.io.Serializable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class g implements Cloneable, Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f2618x = c("line.separator", "\n");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Charset f2619y = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final g f2620z = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2621d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Charset f2627j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2630m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f2632o;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public char f2637t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2639v;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2622e = a("emptyOption", false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2623f = a("emptySection", false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2628k = a("globalSection", false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f2629l = c("org.ini4j.config.globalSectionName", "?");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2631n = a("include", false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2633p = a("lowerCaseOption", false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2634q = a("lowerCaseSection", false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2635r = a("multiOption", true);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2636s = a("multiSection", false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2638u = a("strictOperator", false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2640w = a("unnamedSection", false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2624g = a("escape", true);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2625h = a("escapeKey", false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2626i = a("escapeNewline", true);

    public g() {
        String strB = b("org.ini4j.config.pathSeparator");
        this.f2637t = strB != null ? strB.charAt(0) : '/';
        this.f2639v = a("tree", true);
        a("propertyFirstUpper", false);
        this.f2632o = c("org.ini4j.config.lineSeparator", f2618x);
        Charset charset = f2619y;
        String strB2 = b("org.ini4j.config.fileEncoding");
        this.f2627j = strB2 != null ? Charset.forName(strB2) : charset;
        this.f2621d = a("comment", true);
        this.f2630m = a("headerComment", true);
    }

    public static String b(String str) {
        return c(str, null);
    }

    public static String c(String str, String str2) {
        String property;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        return property == null ? str2 : property;
    }

    public final boolean a(String str, boolean z3) {
        String strB = b("org.ini4j.config." + str);
        return strB == null ? z3 : Boolean.parseBoolean(strB);
    }

    public Object clone() {
        try {
            return (g) super.clone();
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }
}
