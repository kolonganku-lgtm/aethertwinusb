package androidx.media;

import android.media.AudioAttributes;
import d1.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f1627a = (AudioAttributes) aVar.m(audioAttributesImplApi21.f1627a, 1);
        audioAttributesImplApi21.f1628b = aVar.k(audioAttributesImplApi21.f1628b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, a aVar) {
        Objects.requireNonNull(aVar);
        AudioAttributes audioAttributes = audioAttributesImplApi21.f1627a;
        aVar.p(1);
        aVar.u(audioAttributes);
        int i3 = audioAttributesImplApi21.f1628b;
        aVar.p(2);
        aVar.t(i3);
    }
}
