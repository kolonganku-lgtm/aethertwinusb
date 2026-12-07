package e3;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class s0 extends x0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c3.h f3692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3693c = false;

    public s0(String str) {
        this.f3691a = str;
        g();
    }

    public static String e(String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        return (iLastIndexOf < 0 || iLastIndexOf >= str.length() + (-1)) ? str : str.substring(iLastIndexOf + 1);
    }

    public static String f(String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf >= 0) {
            return str.substring(0, iLastIndexOf);
        }
        return null;
    }

    @Override // x0.e
    public float a(String str, float f4) {
        String strL = this.f3692b.l(f(str), e(str));
        if (strL == null) {
            return f4;
        }
        try {
            return Float.parseFloat(strL);
        } catch (NumberFormatException unused) {
            return f4;
        }
    }

    @Override // x0.e
    public int b(String str, int i3) {
        String strL = this.f3692b.l(f(str), e(str));
        if (strL == null) {
            return i3;
        }
        try {
            return Integer.parseInt(strL);
        } catch (NumberFormatException unused) {
            return i3;
        }
    }

    @Override // x0.e
    public String c(String str, String str2) {
        String strL = this.f3692b.l(f(str), e(str));
        return strL != null ? strL : str2;
    }

    @Override // x0.e
    public void d(String str, String str2) {
        String strF = f(str);
        String strE = e(str);
        if (TextUtils.isEmpty(str2)) {
            c3.l lVar = this.f3692b.get(strF);
            if (lVar != null) {
                lVar.remove(strE);
            }
        } else {
            this.f3692b.m(strF, strE, str2);
        }
        h();
    }

    public void g() {
        this.f3693c = false;
        c3.h hVar = new c3.h();
        this.f3692b = hVar;
        hVar.f2641g.f2624g = false;
        try {
            File file = new File(this.f3691a);
            if (file.exists()) {
                this.f3692b.n(file);
            }
        } catch (c3.i e4) {
            e4.printStackTrace();
            this.f3693c = true;
        } catch (IOException e5) {
            e5.printStackTrace();
            this.f3693c = true;
        }
    }

    public final void h() {
        try {
            this.f3692b.o(new File(this.f3691a));
        } catch (IOException e4) {
            e4.printStackTrace();
            this.f3693c = true;
        }
    }
}
