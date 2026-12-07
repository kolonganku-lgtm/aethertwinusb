###### Class z2.a (z2.a)
.class public final Lz2/a;
.super Lz2/b;
.source "SourceFile"


# instance fields
.field public volatile _immediate:Lz2/a;

.field public final e:Lz2/a;

.field public final f:Landroid/os/Handler;

.field public final g:Ljava/lang/String;

.field public final h:Z


# direct methods
.method public constructor <init>(Landroid/os/Handler;Ljava/lang/String;Z)V
    .registers 5

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lz2/b;-><init>(Lz1/q;)V

    iput-object p1, p0, Lz2/a;->f:Landroid/os/Handler;

    iput-object p2, p0, Lz2/a;->g:Ljava/lang/String;

    iput-boolean p3, p0, Lz2/a;->h:Z

    if-eqz p3, :cond_d

    move-object v0, p0

    .line 2
    :cond_d
    iput-object v0, p0, Lz2/a;->_immediate:Lz2/a;

    .line 3
    iget-object p3, p0, Lz2/a;->_immediate:Lz2/a;

    if-eqz p3, :cond_14

    goto :goto_1c

    .line 4
    :cond_14
    new-instance p3, Lz2/a;

    const/4 v0, 0x1

    invoke-direct {p3, p1, p2, v0}, Lz2/a;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    iput-object p3, p0, Lz2/a;->_immediate:Lz2/a;

    :goto_1c
    iput-object p3, p0, Lz2/a;->e:Lz2/a;

    return-void
.end method


# virtual methods
.method public c()Ly2/p;
    .registers 2

    .line 1
    iget-object v0, p0, Lz2/a;->e:Lz2/a;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 3

    .line 1
    instance-of v0, p1, Lz2/a;

    if-eqz v0, :cond_e

    check-cast p1, Lz2/a;

    iget-object p1, p1, Lz2/a;->f:Landroid/os/Handler;

    iget-object v0, p0, Lz2/a;->f:Landroid/os/Handler;

    if-ne p1, v0, :cond_e

    const/4 p1, 0x1

    goto :goto_f

    :cond_e
    const/4 p1, 0x0

    :goto_f
    return p1
.end method

.method public hashCode()I
    .registers 2

    .line 1
    iget-object v0, p0, Lz2/a;->f:Landroid/os/Handler;

    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    .line 1
    invoke-virtual {p0}, Ly2/p;->d()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    goto :goto_1c

    .line 2
    :cond_7
    iget-object v0, p0, Lz2/a;->g:Ljava/lang/String;

    if-eqz v0, :cond_c

    goto :goto_12

    :cond_c
    iget-object v0, p0, Lz2/a;->f:Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3
    :goto_12
    iget-boolean v1, p0, Lz2/a;->h:Z

    if-eqz v1, :cond_1c

    const-string v1, ".immediate"

    invoke-static {v0, v1}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1c
    :goto_1c
    return-object v0
.end method
