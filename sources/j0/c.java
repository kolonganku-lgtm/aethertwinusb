package j0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4182a;

    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f4183a;

        public a(c cVar) {
            this.f4183a = cVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
            j0.b bVarA = this.f4183a.a(i3);
            if (bVarA == null) {
                return null;
            }
            return bVarA.f4163a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i3) {
            Objects.requireNonNull(this.f4183a);
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i3, int i4, Bundle bundle) {
            return this.f4183a.c(i3, i4, bundle);
        }
    }

    public static class b extends a {
        public b(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i3) {
            j0.b bVarB = this.f4183a.b(i3);
            if (bVarB == null) {
                return null;
            }
            return bVarB.f4163a;
        }
    }

    /* JADX INFO: renamed from: j0.c$c, reason: collision with other inner class name */
    public static class C0058c extends b {
        public C0058c(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i3, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            Objects.requireNonNull(this.f4183a);
        }
    }

    public c() {
        this.f4182a = new C0058c(this);
    }

    public j0.b a(int i3) {
        return null;
    }

    public j0.b b(int i3) {
        return null;
    }

    public boolean c(int i3, int i4, Bundle bundle) {
        return false;
    }

    public c(Object obj) {
        this.f4182a = obj;
    }
}
