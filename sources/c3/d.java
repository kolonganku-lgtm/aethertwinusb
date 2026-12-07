package c3;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class d extends b implements l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f2616g;

    public d(c cVar, String str) {
        this.f2616g = cVar;
        this.f2615f = str;
        StringBuilder sb = new StringBuilder();
        sb.append('^');
        sb.append(Pattern.quote(str));
        sb.append('\\');
        h hVar = (h) cVar;
        sb.append(hVar.f2641g.f2637t);
        sb.append("[^");
        sb.append('\\');
        sb.append(hVar.f2641g.f2637t);
        sb.append("]+$");
        Pattern.compile(sb.toString());
    }

    @Override // c3.l
    public String f() {
        return this.f2615f;
    }
}
