package d3;

import java.io.IOException;
import java.io.LineNumberReader;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public URL f3353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f3354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c3.g f3356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f3357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LineNumberReader f3358f;

    public g(URL url, c cVar, String str, c3.g gVar) {
        this.f3358f = new LineNumberReader(new h(url.openStream(), gVar.f2627j));
        this.f3357e = cVar;
        this.f3355c = str;
        this.f3356d = gVar;
        this.f3353a = url;
    }

    public int a() {
        g gVar = this.f3354b;
        return gVar == null ? this.f3358f.getLineNumber() : gVar.a();
    }

    public final void b(StringBuilder sb) {
        if (sb.length() != 0) {
            sb.deleteCharAt(sb.length() - 1);
            this.f3357e.a(sb.toString());
            sb.delete(0, sb.length());
        }
    }

    public String c() throws IOException {
        String line;
        String strC;
        g gVar = this.f3354b;
        if (gVar != null) {
            String strC2 = gVar.c();
            if (strC2 != null) {
                return strC2;
            }
            this.f3354b = null;
            return c();
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            line = this.f3358f.readLine();
            if (line == null) {
                break;
            }
            String strTrim = line.trim();
            if (strTrim.length() == 0) {
                b(sb);
            } else {
                if (this.f3355c.indexOf(strTrim.charAt(0)) < 0 || sb2.length() != 0) {
                    b(sb);
                    if (this.f3356d.f2626i) {
                        int i3 = 0;
                        for (int length = strTrim.length() - 1; length >= 0 && strTrim.charAt(length) == '\\'; length--) {
                            i3++;
                        }
                        if ((i3 & 1) != 0) {
                            sb2.append(strTrim.subSequence(0, strTrim.length() - 1));
                        }
                    }
                    sb2.append(strTrim);
                    line = sb2.toString();
                    break;
                }
                sb.append(strTrim.substring(1));
                sb.append(this.f3356d.f2632o);
            }
        }
        if (line == null && sb.length() != 0) {
            b(sb);
        }
        if (line == null) {
            this.f3358f.close();
            return line;
        }
        if (!this.f3356d.f2631n || line.length() <= 2 || line.charAt(0) != '<' || line.charAt(line.length() - 1) != '>') {
            return line;
        }
        String strTrim2 = line.substring(1, line.length() - 1).trim();
        boolean z3 = strTrim2.charAt(0) == '?';
        if (z3) {
            strTrim2 = strTrim2.substring(1).trim();
        }
        URL url = this.f3353a == null ? new URL(strTrim2) : new URL(this.f3353a, strTrim2);
        if (z3) {
            try {
                this.f3354b = new g(url, this.f3357e, this.f3355c, this.f3356d);
            } catch (IOException unused) {
            } finally {
                c();
            }
        } else {
            this.f3354b = new g(url, this.f3357e, this.f3355c, this.f3356d);
            strC = c();
        }
        return strC;
    }
}
