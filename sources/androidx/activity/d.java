package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IntentSender.SendIntentException f110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.b f111f;

    public d(ComponentActivity.b bVar, int i3, IntentSender.SendIntentException sendIntentException) {
        this.f111f = bVar;
        this.f109d = i3;
        this.f110e = sendIntentException;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f111f.a(this.f109d, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f110e));
    }
}
