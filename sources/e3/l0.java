package e3;

import java.nio.file.Path;
import xyz.aethersx2.android.NativeLibrary;

/* JADX INFO: loaded from: classes.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3647e;

    public l0(String str, String str2, String str3, int i3, String str4) {
        this.f3643a = str;
        this.f3644b = str2;
        this.f3645c = str3;
        this.f3647e = i3;
        this.f3646d = str4;
    }

    public Path a() {
        int i3 = this.f3647e;
        if (i3 != 0) {
            return NativeLibrary.getPnachPath(i3);
        }
        return null;
    }

    public boolean b() {
        return (this.f3647e == 0 || this.f3644b == null) ? false : true;
    }
}
