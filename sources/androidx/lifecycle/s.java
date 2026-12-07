package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, o> f1624a = new HashMap<>();

    public final void a() {
        for (o oVar : this.f1624a.values()) {
            Map<String, Object> map = oVar.f1623a;
            if (map != null) {
                synchronized (map) {
                    for (Object obj : oVar.f1623a.values()) {
                        if (obj instanceof Closeable) {
                            try {
                                ((Closeable) obj).close();
                            } catch (IOException e4) {
                                throw new RuntimeException(e4);
                            }
                        }
                    }
                }
            }
            oVar.a();
        }
        this.f1624a.clear();
    }
}
