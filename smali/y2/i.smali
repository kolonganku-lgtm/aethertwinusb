###### Class y2.i (y2.i)
.class public final Ly2/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    sget-boolean v0, Ly2/b;->a:Z

    if-eqz v0, :cond_7

    sget-object v0, Lb3/b;->k:Lb3/b;

    goto :goto_9

    :cond_7
    sget-object v0, Ly2/a;->f:Ly2/a;

    .line 2
    :goto_9
    sget-object v0, Ly2/r;->e:Ly2/r;

    .line 3
    sget-object v0, Lb3/b;->k:Lb3/b;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
