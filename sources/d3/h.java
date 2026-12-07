package d3;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PushbackInputStream;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class h extends Reader {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Charset f3359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InputStreamReader f3360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PushbackInputStream f3361f;

    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        UTF32BE("UTF-32BE", new byte[]{0, 0, -2, -1}),
        /* JADX INFO: Fake field, exist only in values array */
        UTF32LE("UTF-32LE", new byte[]{-1, -2, 0, 0}),
        /* JADX INFO: Fake field, exist only in values array */
        UTF16BE("UTF-16BE", new byte[]{-2, -1}),
        /* JADX INFO: Fake field, exist only in values array */
        UTF16LE("UTF-16LE", new byte[]{-1, -2}),
        /* JADX INFO: Fake field, exist only in values array */
        UTF8("UTF-8", new byte[]{-17, -69, -65});


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f3363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Charset f3364e;

        a(String str, byte[] bArr) {
            try {
                this.f3364e = Charset.forName(str);
            } catch (Exception unused) {
                this.f3364e = null;
            }
            this.f3363d = bArr;
        }
    }

    public h(InputStream inputStream, Charset charset) {
        this.f3361f = new PushbackInputStream(inputStream, 4);
        this.f3359d = charset;
    }

    public void a() throws IOException {
        a aVar;
        Charset charset;
        int length;
        if (this.f3360e != null) {
            return;
        }
        byte[] bArr = new byte[4];
        int i3 = this.f3361f.read(bArr, 0, 4);
        a[] aVarArrValues = a.values();
        int length2 = aVarArrValues.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length2) {
                aVar = null;
                break;
            }
            aVar = aVarArrValues[i4];
            boolean z3 = true;
            if (aVar.f3364e != null) {
                int i5 = 0;
                while (true) {
                    byte[] bArr2 = aVar.f3363d;
                    if (i5 >= bArr2.length) {
                        break;
                    }
                    if (bArr[i5] != bArr2[i5]) {
                        z3 = false;
                        break;
                    }
                    i5++;
                }
                if (z3) {
                    break;
                }
            }
            i4++;
        }
        if (aVar == null) {
            charset = this.f3359d;
            length = i3;
        } else {
            charset = aVar.f3364e;
            length = 4 - aVar.f3363d.length;
        }
        if (length > 0) {
            this.f3361f.unread(bArr, i3 - length, length);
        }
        this.f3360e = new InputStreamReader(this.f3361f, charset);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a();
        this.f3360e.close();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        a();
        return this.f3360e.read(cArr, i3, i4);
    }
}
