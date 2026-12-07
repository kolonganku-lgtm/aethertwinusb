###### Class androidx.fragment.app.a0 (androidx.fragment.app.a0)
.class public Landroidx/fragment/app/a0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/a0$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/fragment/app/a0$a;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 3
    iput-object p1, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    return-void
.end method


# virtual methods
.method public a(Landroidx/fragment/app/n;Landroid/os/Bundle;Z)V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, p2, v1}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/n;Landroid/os/Bundle;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/a0$a;

    if-eqz p3, :cond_28

    .line 7
    iget-boolean v0, p2, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v0, :cond_16

    .line 8
    :cond_28
    iget-object p2, p2, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public b(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 5
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_17

    .line 6
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 7
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->b(Landroidx/fragment/app/n;Z)V

    .line 9
    :cond_17
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1d
    :goto_1d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_35

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_2f

    .line 10
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_1d

    .line 11
    :cond_2f
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1d

    :cond_35
    return-void
.end method

.method public c(Landroidx/fragment/app/n;Landroid/os/Bundle;Z)V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, p2, v1}, Landroidx/fragment/app/a0;->c(Landroidx/fragment/app/n;Landroid/os/Bundle;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/a0$a;

    if-eqz p3, :cond_28

    .line 7
    iget-boolean v0, p2, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v0, :cond_16

    .line 8
    :cond_28
    iget-object p2, p2, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public d(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->d(Landroidx/fragment/app/n;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_28

    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_16

    .line 8
    :cond_28
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public e(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->e(Landroidx/fragment/app/n;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_28

    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_16

    .line 8
    :cond_28
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public f(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->f(Landroidx/fragment/app/n;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_28

    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_16

    .line 8
    :cond_28
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public g(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 5
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_17

    .line 6
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 7
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->g(Landroidx/fragment/app/n;Z)V

    .line 9
    :cond_17
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1d
    :goto_1d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_35

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_2f

    .line 10
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_1d

    .line 11
    :cond_2f
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1d

    :cond_35
    return-void
.end method

.method public h(Landroidx/fragment/app/n;Landroid/os/Bundle;Z)V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, p2, v1}, Landroidx/fragment/app/a0;->h(Landroidx/fragment/app/n;Landroid/os/Bundle;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/a0$a;

    if-eqz p3, :cond_28

    .line 7
    iget-boolean v0, p2, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v0, :cond_16

    .line 8
    :cond_28
    iget-object p2, p2, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public i(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->i(Landroidx/fragment/app/n;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_28

    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_16

    .line 8
    :cond_28
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public j(Landroidx/fragment/app/n;Landroid/os/Bundle;Z)V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, p2, v1}, Landroidx/fragment/app/a0;->j(Landroidx/fragment/app/n;Landroid/os/Bundle;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/a0$a;

    if-eqz p3, :cond_28

    .line 7
    iget-boolean v0, p2, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v0, :cond_16

    .line 8
    :cond_28
    iget-object p2, p2, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public k(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->k(Landroidx/fragment/app/n;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_28

    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_16

    .line 8
    :cond_28
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public l(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->l(Landroidx/fragment/app/n;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_28

    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_16

    .line 8
    :cond_28
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

.method public m(Landroidx/fragment/app/n;Landroid/view/View;Landroid/os/Bundle;Z)V
    .registers 11

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/fragment/app/a0;->m(Landroidx/fragment/app/n;Landroid/view/View;Landroid/os/Bundle;Z)V

    .line 6
    :cond_10
    iget-object p3, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_16
    :goto_16
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_61

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p4, :cond_28

    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_16

    .line 8
    :cond_28
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    iget-object v1, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    check-cast v0, Landroidx/viewpager2/adapter/b;

    .line 9
    iget-object v2, v0, Landroidx/viewpager2/adapter/b;->a:Landroidx/fragment/app/n;

    if-ne p1, v2, :cond_16

    .line 10
    iget-object v1, v1, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    .line 11
    iget-object v2, v1, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    monitor-enter v2

    const/4 v3, 0x0

    .line 12
    :try_start_38
    iget-object v4, v1, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v4

    :goto_3e
    if-ge v3, v4, :cond_55

    .line 13
    iget-object v5, v1, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v5, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/fragment/app/a0$a;

    iget-object v5, v5, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    if-ne v5, v0, :cond_52

    .line 14
    iget-object v1, v1, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_55

    :cond_52
    add-int/lit8 v3, v3, 0x1

    goto :goto_3e

    .line 15
    :cond_55
    :goto_55
    monitor-exit v2
    :try_end_56
    .catchall {:try_start_38 .. :try_end_56} :catchall_5e

    .line 16
    iget-object v1, v0, Landroidx/viewpager2/adapter/b;->c:Landroidx/viewpager2/adapter/FragmentStateAdapter;

    iget-object v0, v0, Landroidx/viewpager2/adapter/b;->b:Landroid/widget/FrameLayout;

    invoke-virtual {v1, p2, v0}, Landroidx/viewpager2/adapter/FragmentStateAdapter;->n(Landroid/view/View;Landroid/widget/FrameLayout;)V

    goto :goto_16

    :catchall_5e
    move-exception p1

    .line 17
    :try_start_5f
    monitor-exit v2
    :try_end_60
    .catchall {:try_start_5f .. :try_end_60} :catchall_5e

    throw p1

    :cond_61
    return-void
.end method

.method public n(Landroidx/fragment/app/n;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/a0;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->n(Landroidx/fragment/app/n;Z)V

    .line 6
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/a0;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_16
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/a0$a;

    if-eqz p2, :cond_28

    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/a0$a;->b:Z

    if-eqz v1, :cond_16

    .line 8
    :cond_28
    iget-object v0, v0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2e
    return-void
.end method

###### Class androidx.fragment.app.a0.a (androidx.fragment.app.a0$a)
.class public final Landroidx/fragment/app/a0$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Landroidx/fragment/app/b0$k;

.field public final b:Z


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0$k;Z)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/fragment/app/a0$a;->a:Landroidx/fragment/app/b0$k;

    .line 3
    iput-boolean p2, p0, Landroidx/fragment/app/a0$a;->b:Z

    return-void
.end method
