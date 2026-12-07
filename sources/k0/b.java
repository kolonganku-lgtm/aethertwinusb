package k0;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.appcompat.widget.t;

/* JADX INFO: loaded from: classes.dex */
public class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f4214a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InputConnection inputConnection, boolean z3, c cVar) {
        super(inputConnection, z3);
        this.f4214a = cVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i3, Bundle bundle) {
        if (((t) this.f4214a).a(inputContentInfo == null ? null : new d(new d.a(inputContentInfo)), i3, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i3, bundle);
    }
}
