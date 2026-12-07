package androidx.preference;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.fragment.app.l;
import androidx.fragment.app.q;
import androidx.lifecycle.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public DialogPreference f1806n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public CharSequence f1807o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public CharSequence f1808p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public CharSequence f1809q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public CharSequence f1810r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f1811s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public BitmapDrawable f1812t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1813u0;

    @Override // androidx.fragment.app.l, androidx.fragment.app.n
    public void N(Bundle bundle) {
        super.N(bundle);
        g gVarF = F();
        if (!(gVarF instanceof DialogPreference.a)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.a aVar = (DialogPreference.a) gVarF;
        String string = this.f1409i.getString("key");
        if (bundle != null) {
            this.f1807o0 = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.f1808p0 = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.f1809q0 = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.f1810r0 = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.f1811s0 = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.f1812t0 = new BitmapDrawable(z(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) aVar.g(string);
        this.f1806n0 = dialogPreference;
        this.f1807o0 = dialogPreference.R;
        this.f1808p0 = dialogPreference.U;
        this.f1809q0 = dialogPreference.V;
        this.f1810r0 = dialogPreference.S;
        this.f1811s0 = dialogPreference.W;
        Drawable drawable = dialogPreference.T;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            this.f1812t0 = (BitmapDrawable) drawable;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f1812t0 = new BitmapDrawable(z(), bitmapCreateBitmap);
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.n
    public void U(Bundle bundle) {
        super.U(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.f1807o0);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.f1808p0);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.f1809q0);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.f1810r0);
        bundle.putInt("PreferenceDialogFragment.layout", this.f1811s0);
        BitmapDrawable bitmapDrawable = this.f1812t0;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i3) {
        this.f1813u0 = i3;
    }

    @Override // androidx.fragment.app.l, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        x0(this.f1813u0 == -1);
    }

    @Override // androidx.fragment.app.l
    public Dialog s0(Bundle bundle) {
        q qVarJ = j();
        this.f1813u0 = -2;
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(qVarJ);
        CharSequence charSequence = this.f1807o0;
        AlertController.b bVar = aVar.f196a;
        bVar.f166d = charSequence;
        bVar.f165c = this.f1812t0;
        aVar.f(this.f1808p0, this);
        CharSequence charSequence2 = this.f1809q0;
        AlertController.b bVar2 = aVar.f196a;
        bVar2.f171i = charSequence2;
        bVar2.f172j = this;
        int i3 = this.f1811s0;
        View viewInflate = null;
        if (i3 != 0) {
            LayoutInflater layoutInflaterB0 = this.N;
            if (layoutInflaterB0 == null) {
                layoutInflaterB0 = b0(null);
            }
            viewInflate = layoutInflaterB0.inflate(i3, (ViewGroup) null);
        }
        if (viewInflate != null) {
            w0(viewInflate);
            aVar.f196a.f181s = viewInflate;
        } else {
            aVar.f196a.f168f = this.f1810r0;
        }
        y0(aVar);
        androidx.appcompat.app.d dVarA = aVar.a();
        if (this instanceof x0.a) {
            dVarA.getWindow().setSoftInputMode(5);
        }
        return dVarA;
    }

    public DialogPreference v0() {
        if (this.f1806n0 == null) {
            this.f1806n0 = (DialogPreference) ((DialogPreference.a) F()).g(this.f1409i.getString("key"));
        }
        return this.f1806n0;
    }

    public void w0(View view) {
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.f1810r0;
            int i3 = 8;
            if (!TextUtils.isEmpty(charSequence)) {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i3 = 0;
            }
            if (viewFindViewById.getVisibility() != i3) {
                viewFindViewById.setVisibility(i3);
            }
        }
    }

    public abstract void x0(boolean z3);

    public void y0(androidx.appcompat.app.d.a aVar) {
    }
}
