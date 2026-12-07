package xyz.aethersx2.android;

import android.app.Activity;
import android.app.ProgressDialog;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class AndroidProgressCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f4969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ProgressDialog f4970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4971c;

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4972a = false;

        public b(AndroidProgressCallback androidProgressCallback, a aVar) {
        }
    }

    public AndroidProgressCallback(Activity activity) {
        this.f4969a = activity;
        ProgressDialog progressDialog = new ProgressDialog(activity);
        this.f4970b = progressDialog;
        progressDialog.setCancelable(false);
        this.f4970b.setCanceledOnTouchOutside(false);
        this.f4970b.setMessage(activity.getString(R.string.android_progress_callback_please_wait));
        this.f4970b.setProgressStyle(1);
        this.f4970b.setIndeterminate(false);
        this.f4970b.setMax(100);
        this.f4970b.setProgress(0);
        this.f4971c = System.currentTimeMillis();
    }

    public final void a() {
        if (!this.f4970b.isShowing() && System.currentTimeMillis() - this.f4971c >= 200) {
            this.f4970b.show();
        }
    }

    public void dismiss() {
        this.f4970b.dismiss();
    }

    public boolean modalConfirmation(String str) {
        b bVar = new b(this, null);
        this.f4969a.runOnUiThread(new e3.i(this, str, bVar));
        synchronized (bVar) {
            try {
                bVar.wait();
            } catch (InterruptedException unused) {
            }
        }
        return bVar.f4972a;
    }

    public void modalError(String str) {
        Object obj = new Object();
        this.f4969a.runOnUiThread(new e3.j(this, str, obj, 1));
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void modalInformation(String str) {
        Object obj = new Object();
        this.f4969a.runOnUiThread(new e3.j(this, str, obj, 0));
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void setProgressRange(int i3) {
        this.f4969a.runOnUiThread(new e3.g(this, i3, 0));
    }

    public void setProgressValue(int i3) {
        this.f4969a.runOnUiThread(new e3.g(this, i3, 1));
    }

    public void setStatusText(String str) {
        this.f4969a.runOnUiThread(new e3.h(this, str, 1));
    }

    public void setTitle(String str) {
        this.f4969a.runOnUiThread(new e3.h(this, str, 0));
    }
}
