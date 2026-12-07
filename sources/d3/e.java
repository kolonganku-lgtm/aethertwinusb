package d3;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c3.g f3347a = c3.g.f2620z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3348b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PrintWriter f3349c;

    @Override // d3.c
    public void a(String str) {
        c3.g gVar = this.f3347a;
        if (gVar.f2621d && ((!this.f3348b || gVar.f2630m) && str != null && str.length() != 0)) {
            for (String str2 : str.split(this.f3347a.f2632o)) {
                this.f3349c.print('#');
                this.f3349c.print(str2);
                this.f3349c.print(this.f3347a.f2632o);
            }
            if (this.f3348b) {
                this.f3349c.print(this.f3347a.f2632o);
            }
        }
        this.f3348b = false;
    }

    public void b() {
        this.f3349c.print(this.f3347a.f2632o);
    }

    public void c(String str, String str2) {
        c3.g gVar = this.f3347a;
        if (gVar.f2638u) {
            if (gVar.f2622e || str2 != null) {
                PrintWriter printWriter = this.f3349c;
                if (gVar.f2624g) {
                    str = b.f3345b.a(str);
                }
                printWriter.print(str);
                this.f3349c.print('=');
            }
            if (str2 != null) {
                PrintWriter printWriter2 = this.f3349c;
                c3.g gVar2 = this.f3347a;
                printWriter2.print((!gVar2.f2624g || gVar2.f2625h) ? str2 : b.f3345b.a(str2));
            }
            c3.g gVar3 = this.f3347a;
            if (gVar3.f2622e || str2 != null) {
                this.f3349c.print(gVar3.f2632o);
            }
        } else {
            if (str2 == null && gVar.f2622e) {
                str2 = "";
            }
            if (str2 != null) {
                PrintWriter printWriter3 = this.f3349c;
                if (gVar.f2624g) {
                    str = b.f3345b.a(str);
                }
                printWriter3.print(str);
                this.f3349c.print(' ');
                this.f3349c.print('=');
                this.f3349c.print(' ');
                PrintWriter printWriter4 = this.f3349c;
                c3.g gVar4 = this.f3347a;
                if (gVar4.f2624g && !gVar4.f2625h) {
                    str2 = b.f3345b.a(str2);
                }
                printWriter4.print(str2);
                this.f3349c.print(this.f3347a.f2632o);
            }
        }
        this.f3348b = false;
    }

    public void d(String str) {
        this.f3348b = false;
        c3.g gVar = this.f3347a;
        if (gVar.f2628k && str.equals(gVar.f2629l)) {
            return;
        }
        this.f3349c.print('[');
        PrintWriter printWriter = this.f3349c;
        if (this.f3347a.f2624g) {
            str = b.f3345b.a(str);
        }
        printWriter.print(str);
        this.f3349c.print(']');
        this.f3349c.print(this.f3347a.f2632o);
    }
}
