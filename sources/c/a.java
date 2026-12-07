package c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<I, O> {

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    public static final class C0031a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SuppressLint({"UnknownNullness"})
        public final T f2607a;

        public C0031a(@SuppressLint({"UnknownNullness"}) T t3) {
            this.f2607a = t3;
        }
    }

    public abstract Intent a(Context context, @SuppressLint({"UnknownNullness"}) I i3);

    public C0031a<O> b(Context context, @SuppressLint({"UnknownNullness"}) I i3) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract O c(int i3, Intent intent);
}
