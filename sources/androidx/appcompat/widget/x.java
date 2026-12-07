package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f856b;

    public x(SwipeRefreshLayout swipeRefreshLayout, RecyclerView recyclerView) {
        this.f855a = swipeRefreshLayout;
        this.f856b = recyclerView;
    }

    public TextClassifier a() {
        Object obj = this.f856b;
        if (((TextClassifier) obj) != null) {
            return (TextClassifier) obj;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) ((TextView) this.f855a).getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public x(TextView textView) {
        this.f855a = textView;
    }
}
