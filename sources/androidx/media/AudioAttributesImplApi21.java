package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.support.v4.media.b;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f1627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1628b = -1;

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f1627a.equals(((AudioAttributesImplApi21) obj).f1627a);
        }
        return false;
    }

    public int hashCode() {
        return this.f1627a.hashCode();
    }

    public String toString() {
        StringBuilder sbA = b.a("AudioAttributesCompat: audioattributes=");
        sbA.append(this.f1627a);
        return sbA.toString();
    }
}
