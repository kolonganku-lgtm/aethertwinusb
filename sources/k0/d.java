package k0;

import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4215a;

    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputContentInfo f4216a;

        public a(Object obj) {
            this.f4216a = (InputContentInfo) obj;
        }

        public Object a() {
            return this.f4216a;
        }

        public void b() {
            this.f4216a.requestPermission();
        }
    }

    public interface b {
    }

    public d(b bVar) {
        this.f4215a = bVar;
    }
}
