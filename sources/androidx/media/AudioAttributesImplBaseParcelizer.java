package androidx.media;

import d1.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f1629a = aVar.k(audioAttributesImplBase.f1629a, 1);
        audioAttributesImplBase.f1630b = aVar.k(audioAttributesImplBase.f1630b, 2);
        audioAttributesImplBase.f1631c = aVar.k(audioAttributesImplBase.f1631c, 3);
        audioAttributesImplBase.f1632d = aVar.k(audioAttributesImplBase.f1632d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        Objects.requireNonNull(aVar);
        int i3 = audioAttributesImplBase.f1629a;
        aVar.p(1);
        aVar.t(i3);
        int i4 = audioAttributesImplBase.f1630b;
        aVar.p(2);
        aVar.t(i4);
        int i5 = audioAttributesImplBase.f1631c;
        aVar.p(3);
        aVar.t(i5);
        int i6 = audioAttributesImplBase.f1632d;
        aVar.p(4);
        aVar.t(i6);
    }
}
