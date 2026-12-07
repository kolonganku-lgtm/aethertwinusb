package c3;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;
import z1.q;

/* JADX INFO: loaded from: classes.dex */
public class h extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f2641g = g.f2620z;

    public void n(File file) throws IOException {
        String strTrim;
        String strTrim2;
        URL url = file.toURI().toURL();
        g gVar = this.f2641g;
        d3.f fVar = (d3.f) q.h(d3.f.class);
        fVar.f3351b = gVar;
        d3.d dVar = (d3.d) q.h(d3.d.class);
        dVar.f3346d = this;
        d3.g gVar2 = new d3.g(url, dVar, fVar.f3350a, fVar.f3351b);
        dVar.e();
        String strTrim3 = null;
        for (String strC = gVar2.c(); strC != null; strC = gVar2.c()) {
            if (strC.charAt(0) == '[') {
                if (strTrim3 != null) {
                    dVar.f3341a = null;
                }
                if (strC.charAt(strC.length() - 1) != ']') {
                    fVar.b(strC, gVar2.a());
                    throw null;
                }
                strTrim3 = strC.substring(1, strC.length() - 1).trim();
                if (fVar.f3351b.f2624g) {
                    strTrim3 = d3.b.f3345b.b(strTrim3);
                }
                if (strTrim3.length() == 0 && !fVar.f3351b.f2640w) {
                    fVar.b(strC, gVar2.a());
                    throw null;
                }
                if (fVar.f3351b.f2634q) {
                    strTrim3 = strTrim3.toLowerCase(Locale.getDefault());
                }
                dVar.f(strTrim3);
            } else {
                if (strTrim3 == null) {
                    g gVar3 = fVar.f3351b;
                    if (!gVar3.f2628k) {
                        fVar.b(strC, gVar2.a());
                        throw null;
                    }
                    strTrim3 = gVar3.f2629l;
                    dVar.f(strTrim3);
                }
                int iA = gVar2.a();
                int iA2 = fVar.a(strC);
                if (iA2 >= 0) {
                    String strSubstring = strC.substring(0, iA2);
                    if (fVar.f3351b.f2624g) {
                        strSubstring = d3.b.f3345b.b(strSubstring);
                    }
                    strTrim = strSubstring.trim();
                    String strSubstring2 = strC.substring(iA2 + 1);
                    g gVar4 = fVar.f3351b;
                    if (gVar4.f2624g && !gVar4.f2625h) {
                        strSubstring2 = d3.b.f3345b.b(strSubstring2);
                    }
                    strTrim2 = strSubstring2.trim();
                } else {
                    if (!fVar.f3351b.f2622e) {
                        fVar.b(strC, iA);
                        throw null;
                    }
                    strTrim = strC;
                    strTrim2 = null;
                }
                if (strTrim.length() == 0) {
                    fVar.b(strC, iA);
                    throw null;
                }
                if (fVar.f3351b.f2633p) {
                    strTrim = strTrim.toLowerCase(Locale.getDefault());
                }
                dVar.c(strTrim, strTrim2);
            }
        }
        if (strTrim3 != null) {
            dVar.f3341a = null;
        }
        dVar.b();
    }

    public void o(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        Writer outputStreamWriter = new OutputStreamWriter(fileOutputStream, this.f2641g.f2627j);
        g gVar = this.f2641g;
        d3.e eVar = (d3.e) q.h(d3.e.class);
        eVar.f3349c = outputStreamWriter instanceof PrintWriter ? (PrintWriter) outputStreamWriter : new PrintWriter(outputStreamWriter);
        eVar.f3347a = gVar;
        eVar.a(this.f2614f);
        for (l lVar : (ArrayList) values()) {
            if (this.f2641g.f2623f || lVar.size() != 0) {
                eVar.a(g(lVar.f()));
                eVar.d(lVar.f());
                for (String str : lVar.keySet()) {
                    eVar.a(lVar.g(str));
                    int iB = lVar.b(str);
                    for (int i3 = 0; i3 < iB; i3++) {
                        if (this.f2641g.f2635r || i3 == lVar.b(str) - 1) {
                            eVar.c(str, lVar.c(str, i3));
                        }
                    }
                }
                eVar.b();
            }
        }
        eVar.f3349c.flush();
        fileOutputStream.close();
    }
}
