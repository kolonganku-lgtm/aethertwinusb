###### Class kotlinx.coroutines.internal.MainDispatcherFactory (kotlinx.coroutines.internal.MainDispatcherFactory)
.class public interface abstract Lkotlinx/coroutines/internal/MainDispatcherFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract createDispatcher(Ljava/util/List;)Ly2/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lkotlinx/coroutines/internal/MainDispatcherFactory;",
            ">;)",
            "Ly2/p;"
        }
    .end annotation
.end method

.method public abstract getLoadPriority()I
.end method

.method public abstract hintOnError()Ljava/lang/String;
.end method
