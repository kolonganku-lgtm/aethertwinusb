package s2;

import g2.e;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<R> implements Serializable {
    public b(int i3) {
    }

    public String toString() {
        Objects.requireNonNull(c.f4828a);
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        e.c(string, "Reflection.renderLambdaToString(this)");
        return string;
    }
}
