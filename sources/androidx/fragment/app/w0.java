package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends Writer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public StringBuilder f1534e = new StringBuilder(128);

    public w0(String str) {
        this.f1533d = str;
    }

    public final void a() {
        if (this.f1534e.length() > 0) {
            Log.d(this.f1533d, this.f1534e.toString());
            StringBuilder sb = this.f1534e;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            char c4 = cArr[i3 + i5];
            if (c4 == '\n') {
                a();
            } else {
                this.f1534e.append(c4);
            }
        }
    }
}
