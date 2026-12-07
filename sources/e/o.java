package e;

import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Deque<WeakReference<XmlPullParser>> f3449b;

    /* JADX WARN: Multi-variable type inference failed */
    public o(String str) {
        this.f3448a = 4;
        this.f3449b = str;
    }

    public String toString() {
        switch (this.f3448a) {
            case 4:
                return (String) this.f3449b;
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Deque<java.lang.ref.WeakReference<org.xmlpull.v1.XmlPullParser>>, java.util.HashMap] */
    public o(int i3) {
        this.f3448a = i3;
        if (i3 != 1) {
            this.f3449b = new ArrayDeque();
        } else {
            this.f3449b = new HashMap();
        }
    }
}
