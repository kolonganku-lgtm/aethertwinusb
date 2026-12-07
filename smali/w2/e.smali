###### Class w2.e (w2.e)
.class public Lw2/e;
.super Lz1/q;
.source "SourceFile"


# direct methods
.method public static final v(Ljava/util/Iterator;)Lw2/b;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Iterator<",
            "+TT;>;)",
            "Lw2/b<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "$this$asSequence"

    invoke-static {p0, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lw2/d;

    invoke-direct {v0, p0}, Lw2/d;-><init>(Ljava/util/Iterator;)V

    const-string p0, "$this$constrainOnce"

    .line 2
    invoke-static {v0, p0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    instance-of p0, v0, Lw2/a;

    if-eqz p0, :cond_16

    check-cast v0, Lw2/a;

    goto :goto_1c

    :cond_16
    new-instance p0, Lw2/a;

    invoke-direct {p0, v0}, Lw2/a;-><init>(Lw2/b;)V

    move-object v0, p0

    :goto_1c
    return-object v0
.end method
