###### Class y2.h (y2.h)
.class public abstract Ly2/h;
.super Lb3/h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lb3/h;"
    }
.end annotation


# virtual methods
.method public abstract a()Lp2/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lp2/d<",
            "TT;>;"
        }
    .end annotation
.end method

.method public final b(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    .registers 6

    if-eqz p2, :cond_5

    .line 1
    invoke-static {p1, p2}, Lz1/q;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 2
    :cond_5
    new-instance p2, Ly2/f;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Fatal exception in coroutines machinery for "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ". "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "Please read KDoc to \'handleFatalException\' method and report this incident to maintainers"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3
    invoke-static {p1}, Lg2/e;->b(Ljava/lang/Object;)V

    .line 4
    invoke-direct {p2, v0, p1}, Ly2/f;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    invoke-virtual {p0}, Ly2/h;->a()Lp2/d;

    move-result-object p1

    invoke-interface {p1}, Lp2/d;->g()Lp2/f;

    move-result-object p1

    .line 6
    :try_start_30
    sget v0, Lkotlinx/coroutines/CoroutineExceptionHandler;->a:I

    sget-object v0, Lkotlinx/coroutines/CoroutineExceptionHandler$a;->a:Lkotlinx/coroutines/CoroutineExceptionHandler$a;

    invoke-interface {p1, v0}, Lp2/f;->get(Lp2/f$b;)Lp2/f$a;

    move-result-object v0

    check-cast v0, Lkotlinx/coroutines/CoroutineExceptionHandler;

    if-eqz v0, :cond_40

    .line 7
    invoke-interface {v0, p1, p2}, Lkotlinx/coroutines/CoroutineExceptionHandler;->handleException(Lp2/f;Ljava/lang/Throwable;)V
    :try_end_3f
    .catchall {:try_start_30 .. :try_end_3f} :catchall_44

    goto :goto_56

    .line 8
    :cond_40
    invoke-static {p1, p2}, Ly2/e;->a(Lp2/f;Ljava/lang/Throwable;)V

    goto :goto_56

    :catchall_44
    move-exception v0

    if-ne p2, v0, :cond_48

    goto :goto_53

    .line 9
    :cond_48
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Exception while trying to handle coroutine exception"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    invoke-static {v1, p2}, Lz1/q;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    move-object p2, v1

    .line 11
    :goto_53
    invoke-static {p1, p2}, Ly2/e;->a(Lp2/f;Ljava/lang/Throwable;)V

    :goto_56
    return-void
.end method

.method public final run()V
    .registers 4

    .line 1
    iget-object v0, p0, Lb3/h;->e:Lb3/i;

    .line 2
    :try_start_2
    invoke-virtual {p0}, Ly2/h;->a()Lp2/d;

    move-result-object v1

    if-nez v1, :cond_10

    new-instance v1, Ljava/lang/NullPointerException;

    const-string v2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>"

    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_10
    check-cast v1, La3/b;

    const/4 v1, 0x0

    .line 3
    throw v1
    :try_end_14
    .catchall {:try_start_2 .. :try_end_14} :catchall_14

    :catchall_14
    move-exception v1

    .line 4
    :try_start_15
    invoke-interface {v0}, Lb3/i;->b()V

    sget-object v0, Ln2/b;->a:Ln2/b;
    :try_end_1a
    .catchall {:try_start_15 .. :try_end_1a} :catchall_1b

    goto :goto_20

    :catchall_1b
    move-exception v0

    invoke-static {v0}, Lz1/q;->e(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    .line 5
    :goto_20
    invoke-static {v0}, Ln2/a;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-virtual {p0, v1, v0}, Ly2/h;->b(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    return-void
.end method
