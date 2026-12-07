package androidx.activity.result;

/* JADX INFO: loaded from: classes.dex */
class ActivityResultRegistry$1 implements androidx.lifecycle.e {
    @Override // androidx.lifecycle.e
    public void g(androidx.lifecycle.g gVar, androidx.lifecycle.d.b bVar) {
        if (androidx.lifecycle.d.b.ON_START.equals(bVar) || androidx.lifecycle.d.b.ON_STOP.equals(bVar) || androidx.lifecycle.d.b.ON_DESTROY.equals(bVar)) {
            throw null;
        }
    }
}
