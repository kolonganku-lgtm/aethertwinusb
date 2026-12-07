package kotlinx.coroutines.internal;

import java.util.List;
import y2.p;

/* JADX INFO: loaded from: classes.dex */
public interface MainDispatcherFactory {
    p createDispatcher(List<? extends MainDispatcherFactory> list);

    int getLoadPriority();

    String hintOnError();
}
