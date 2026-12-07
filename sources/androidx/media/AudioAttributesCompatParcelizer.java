package androidx.media;

import d1.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Object objO = audioAttributesCompat.f1626a;
        if (aVar.i(1)) {
            objO = aVar.o();
        }
        audioAttributesCompat.f1626a = (AudioAttributesImpl) objO;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        Objects.requireNonNull(aVar);
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f1626a;
        aVar.p(1);
        aVar.w(audioAttributesImpl);
    }
}
