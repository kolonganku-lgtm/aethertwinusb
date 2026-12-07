package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.Checkable;
import android.widget.ImageButton;
import androidx.appcompat.widget.l;
import i0.o;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends l implements Checkable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3017i = {R.attr.state_checked};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3020h;

    public static class a extends n0.a {
        public static final Parcelable.Creator<a> CREATOR = new C0038a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f3021f;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$a$a, reason: collision with other inner class name */
        public static class C0038a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new a[i3];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // n0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f4394d, i3);
            parcel.writeInt(this.f3021f ? 1 : 0);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3021f = parcel.readInt() == 1;
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, xyz.aethersx2.custom.R.attr.imageButtonStyle);
        this.f3019g = true;
        this.f3020h = true;
        o.p(this, new z1.a(this));
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f3018f;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i3) {
        if (!this.f3018f) {
            return super.onCreateDrawableState(i3);
        }
        int[] iArr = f3017i;
        return ImageButton.mergeDrawableStates(super.onCreateDrawableState(i3 + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f4394d);
        setChecked(aVar.f3021f);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f3021f = this.f3018f;
        return aVar;
    }

    public void setCheckable(boolean z3) {
        if (this.f3019g != z3) {
            this.f3019g = z3;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z3) {
        if (!this.f3019g || this.f3018f == z3) {
            return;
        }
        this.f3018f = z3;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z3) {
        this.f3020h = z3;
    }

    @Override // android.view.View
    public void setPressed(boolean z3) {
        if (this.f3020h) {
            super.setPressed(z3);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f3018f);
    }
}
