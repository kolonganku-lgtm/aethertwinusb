package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.d;
import androidx.appcompat.widget.f;
import androidx.appcompat.widget.g;
import androidx.appcompat.widget.r;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import e.n;
import q1.a;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends n {
    @Override // e.n
    public d a(Context context, AttributeSet attributeSet) {
        return new k2.n(context, attributeSet);
    }

    @Override // e.n
    public f b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // e.n
    public g c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // e.n
    public r d(Context context, AttributeSet attributeSet) {
        return new c2.a(context, attributeSet);
    }

    @Override // e.n
    public a0 e(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
