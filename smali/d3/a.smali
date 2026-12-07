###### Class d3.a (d3.a)
.class public abstract Ld3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/c;


# instance fields
.field public a:Lc3/l;

.field public b:Z

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .registers 3

    .line 1
    iget-object v0, p0, Ld3/a;->c:Ljava/lang/String;

    if-eqz v0, :cond_e

    iget-boolean v0, p0, Ld3/a;->b:Z

    if-eqz v0, :cond_e

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Ld3/a;->b:Z

    .line 3
    invoke-virtual {p0}, Ld3/a;->d()V

    .line 4
    :cond_e
    iput-object p1, p0, Ld3/a;->c:Ljava/lang/String;

    return-void
.end method

.method public b()V
    .registers 2

    .line 1
    iget-object v0, p0, Ld3/a;->c:Ljava/lang/String;

    if-eqz v0, :cond_b

    iget-boolean v0, p0, Ld3/a;->b:Z

    if-eqz v0, :cond_b

    .line 2
    invoke-virtual {p0}, Ld3/a;->d()V

    :cond_b
    return-void
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Ld3/a;->b:Z

    .line 2
    move-object v0, p0

    check-cast v0, Ld3/d;

    .line 3
    iget-object v1, v0, Ld3/d;->d:Lc3/h;

    .line 4
    iget-object v1, v1, Lc3/h;->g:Lc3/g;

    .line 5
    iget-boolean v1, v1, Lc3/g;->r:Z

    if-eqz v1, :cond_14

    .line 6
    iget-object v1, p0, Ld3/a;->a:Lc3/l;

    invoke-interface {v1, p1, p2}, Lc3/j;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_19

    .line 7
    :cond_14
    iget-object v1, p0, Ld3/a;->a:Lc3/l;

    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :goto_19
    iget-object p2, p0, Ld3/a;->c:Ljava/lang/String;

    if-eqz p2, :cond_2d

    .line 9
    iget-object v1, p0, Ld3/a;->a:Lc3/l;

    .line 10
    iget-object v0, v0, Ld3/d;->d:Lc3/h;

    .line 11
    iget-object v0, v0, Lc3/h;->g:Lc3/g;

    .line 12
    iget-boolean v0, v0, Lc3/g;->d:Z

    if-eqz v0, :cond_2a

    .line 13
    invoke-interface {v1, p1, p2}, Lc3/e;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    :cond_2a
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Ld3/a;->c:Ljava/lang/String;

    :cond_2d
    return-void
.end method

.method public final d()V
    .registers 3

    .line 1
    move-object v0, p0

    check-cast v0, Ld3/d;

    .line 2
    iget-object v0, v0, Ld3/d;->d:Lc3/h;

    .line 3
    iget-object v1, v0, Lc3/h;->g:Lc3/g;

    .line 4
    iget-boolean v1, v1, Lc3/g;->d:Z

    if-eqz v1, :cond_f

    .line 5
    iget-object v1, p0, Ld3/a;->c:Ljava/lang/String;

    .line 6
    iput-object v1, v0, Lc3/c;->f:Ljava/lang/String;

    :cond_f
    return-void
.end method

.method public e()V
    .registers 2

    .line 1
    move-object v0, p0

    check-cast v0, Ld3/d;

    .line 2
    iget-object v0, v0, Ld3/d;->d:Lc3/h;

    .line 3
    iget-object v0, v0, Lc3/h;->g:Lc3/g;

    .line 4
    iget-boolean v0, v0, Lc3/g;->m:Z

    if-eqz v0, :cond_e

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Ld3/a;->b:Z

    :cond_e
    return-void
.end method

.method public f(Ljava/lang/String;)V
    .registers 5

    .line 1
    move-object v0, p0

    check-cast v0, Ld3/d;

    .line 2
    iget-object v1, v0, Ld3/d;->d:Lc3/h;

    .line 3
    iget-object v2, v1, Lc3/h;->g:Lc3/g;

    .line 4
    iget-boolean v2, v2, Lc3/g;->s:Z

    if-eqz v2, :cond_12

    .line 5
    invoke-virtual {v1, p1}, Lc3/c;->k(Ljava/lang/String;)Lc3/l;

    move-result-object v1

    iput-object v1, p0, Ld3/a;->a:Lc3/l;

    goto :goto_22

    .line 6
    :cond_12
    invoke-virtual {v1, p1}, Lc3/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc3/l;

    if-nez v1, :cond_20

    .line 7
    iget-object v1, v0, Ld3/d;->d:Lc3/h;

    .line 8
    invoke-virtual {v1, p1}, Lc3/c;->k(Ljava/lang/String;)Lc3/l;

    move-result-object v1

    :cond_20
    iput-object v1, p0, Ld3/a;->a:Lc3/l;

    .line 9
    :goto_22
    iget-object v1, p0, Ld3/a;->c:Ljava/lang/String;

    if-eqz v1, :cond_3c

    .line 10
    iget-boolean v2, p0, Ld3/a;->b:Z

    if-eqz v2, :cond_2e

    .line 11
    invoke-virtual {p0}, Ld3/a;->d()V

    goto :goto_39

    .line 12
    :cond_2e
    iget-object v0, v0, Ld3/d;->d:Lc3/h;

    .line 13
    iget-object v2, v0, Lc3/h;->g:Lc3/g;

    .line 14
    iget-boolean v2, v2, Lc3/g;->d:Z

    if-eqz v2, :cond_39

    .line 15
    invoke-virtual {v0, p1, v1}, Lc3/f;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    :cond_39
    :goto_39
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Ld3/a;->c:Ljava/lang/String;

    :cond_3c
    const/4 p1, 0x0

    .line 17
    iput-boolean p1, p0, Ld3/a;->b:Z

    return-void
.end method
