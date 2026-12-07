package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r<S> extends x<S> {
    public int Y;
    public d<S> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.google.android.material.datepicker.a f2920a0;

    public class a extends w<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.w
        public void a(S s3) {
            Iterator<w<S>> it = r.this.X.iterator();
            while (it.hasNext()) {
                it.next().a(s3);
            }
        }
    }

    @Override // androidx.fragment.app.n
    public void N(Bundle bundle) {
        super.N(bundle);
        if (bundle == null) {
            bundle = this.f1409i;
        }
        this.Y = bundle.getInt("THEME_RES_ID_KEY");
        this.Z = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f2920a0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.n
    public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.Z.e(layoutInflater.cloneInContext(new ContextThemeWrapper(m(), this.Y)), viewGroup, bundle, this.f2920a0, new a());
    }

    @Override // androidx.fragment.app.n
    public void U(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Y);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.Z);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f2920a0);
    }
}
