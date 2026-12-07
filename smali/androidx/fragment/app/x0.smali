###### Class androidx.fragment.app.x0 (androidx.fragment.app.x0)
.class public abstract Landroidx/fragment/app/x0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/x0$c;,
        Landroidx/fragment/app/x0$d;
    }
.end annotation


# instance fields
.field public final a:Landroid/view/ViewGroup;

.field public final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/x0$d;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/x0$d;",
            ">;"
        }
    .end annotation
.end field

.field public d:Z

.field public e:Z


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/x0;->c:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/x0;->d:Z

    .line 5
    iput-boolean v0, p0, Landroidx/fragment/app/x0;->e:Z

    .line 6
    iput-object p1, p0, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    return-void
.end method

.method public static f(Landroid/view/ViewGroup;Landroidx/fragment/app/b0;)Landroidx/fragment/app/x0;
    .registers 2

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/b0;->L()Landroidx/fragment/app/y0;

    move-result-object p1

    .line 2
    invoke-static {p0, p1}, Landroidx/fragment/app/x0;->g(Landroid/view/ViewGroup;Landroidx/fragment/app/y0;)Landroidx/fragment/app/x0;

    move-result-object p0

    return-object p0
.end method

.method public static g(Landroid/view/ViewGroup;Landroidx/fragment/app/y0;)Landroidx/fragment/app/x0;
    .registers 5

    const v0, 0x7f0901ec

    .line 1
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    .line 2
    instance-of v2, v1, Landroidx/fragment/app/x0;

    if-eqz v2, :cond_e

    .line 3
    check-cast v1, Landroidx/fragment/app/x0;

    return-object v1

    .line 4
    :cond_e
    check-cast p1, Landroidx/fragment/app/b0$f;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    new-instance p1, Landroidx/fragment/app/c;

    invoke-direct {p1, p0}, Landroidx/fragment/app/c;-><init>(Landroid/view/ViewGroup;)V

    .line 6
    invoke-virtual {p0, v0, p1}, Landroid/view/ViewGroup;->setTag(ILjava/lang/Object;)V

    return-object p1
.end method


# virtual methods
.method public final a(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;Landroidx/fragment/app/h0;)V
    .registers 7

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    monitor-enter v0

    .line 2
    :try_start_3
    new-instance v1, Le0/a;

    invoke-direct {v1}, Le0/a;-><init>()V

    .line 3
    iget-object v2, p3, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 4
    invoke-virtual {p0, v2}, Landroidx/fragment/app/x0;->d(Landroidx/fragment/app/n;)Landroidx/fragment/app/x0$d;

    move-result-object v2

    if-eqz v2, :cond_15

    .line 5
    invoke-virtual {v2, p1, p2}, Landroidx/fragment/app/x0$d;->c(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;)V

    .line 6
    monitor-exit v0

    return-void

    .line 7
    :cond_15
    new-instance v2, Landroidx/fragment/app/x0$c;

    invoke-direct {v2, p1, p2, p3, v1}, Landroidx/fragment/app/x0$c;-><init>(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;Landroidx/fragment/app/h0;Le0/a;)V

    .line 8
    iget-object p1, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    new-instance p1, Landroidx/fragment/app/x0$a;

    invoke-direct {p1, p0, v2}, Landroidx/fragment/app/x0$a;-><init>(Landroidx/fragment/app/x0;Landroidx/fragment/app/x0$c;)V

    .line 10
    iget-object p2, v2, Landroidx/fragment/app/x0$d;->d:Ljava/util/List;

    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    new-instance p1, Landroidx/fragment/app/x0$b;

    invoke-direct {p1, p0, v2}, Landroidx/fragment/app/x0$b;-><init>(Landroidx/fragment/app/x0;Landroidx/fragment/app/x0$c;)V

    .line 12
    iget-object p2, v2, Landroidx/fragment/app/x0$d;->d:Ljava/util/List;

    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    monitor-exit v0

    return-void

    :catchall_35
    move-exception p1

    monitor-exit v0
    :try_end_37
    .catchall {:try_start_3 .. :try_end_37} :catchall_35

    throw p1
.end method

.method public abstract b(Ljava/util/List;Z)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/x0$d;",
            ">;Z)V"
        }
    .end annotation
.end method

.method public c()V
    .registers 8

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/x0;->e:Z

    if-eqz v0, :cond_5

    return-void

    .line 2
    :cond_5
    iget-object v0, p0, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    sget-object v1, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_16

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/x0;->e()V

    .line 5
    iput-boolean v1, p0, Landroidx/fragment/app/x0;->d:Z

    return-void

    .line 6
    :cond_16
    iget-object v0, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    monitor-enter v0

    .line 7
    :try_start_19
    iget-object v2, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_96

    .line 8
    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Landroidx/fragment/app/x0;->c:Ljava/util/ArrayList;

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 9
    iget-object v3, p0, Landroidx/fragment/app/x0;->c:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 10
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_31
    :goto_31
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_67

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/x0$d;

    const/4 v4, 0x2

    .line 11
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v4

    if-eqz v4, :cond_5a

    const-string v4, "FragmentManager"

    .line 12
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "SpecialEffectsController: Cancelling operation "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    :cond_5a
    invoke-virtual {v3}, Landroidx/fragment/app/x0$d;->a()V

    .line 14
    iget-boolean v4, v3, Landroidx/fragment/app/x0$d;->g:Z

    if-nez v4, :cond_31

    .line 15
    iget-object v4, p0, Landroidx/fragment/app/x0;->c:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_31

    .line 16
    :cond_67
    invoke-virtual {p0}, Landroidx/fragment/app/x0;->i()V

    .line 17
    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 18
    iget-object v3, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 19
    iget-object v3, p0, Landroidx/fragment/app/x0;->c:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 20
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_7f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/fragment/app/x0$d;

    .line 21
    invoke-virtual {v4}, Landroidx/fragment/app/x0$d;->d()V

    goto :goto_7f

    .line 22
    :cond_8f
    iget-boolean v3, p0, Landroidx/fragment/app/x0;->d:Z

    invoke-virtual {p0, v2, v3}, Landroidx/fragment/app/x0;->b(Ljava/util/List;Z)V

    .line 23
    iput-boolean v1, p0, Landroidx/fragment/app/x0;->d:Z

    .line 24
    :cond_96
    monitor-exit v0

    return-void

    :catchall_98
    move-exception v1

    monitor-exit v0
    :try_end_9a
    .catchall {:try_start_19 .. :try_end_9a} :catchall_98

    throw v1
.end method

.method public final d(Landroidx/fragment/app/n;)Landroidx/fragment/app/x0$d;
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/x0$d;

    .line 2
    iget-object v2, v1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 3
    invoke-virtual {v2, p1}, Landroidx/fragment/app/n;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 4
    iget-boolean v2, v1, Landroidx/fragment/app/x0$d;->f:Z

    if-nez v2, :cond_6

    return-object v1

    :cond_1f
    const/4 p1, 0x0

    return-object p1
.end method

.method public e()V
    .registers 10

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    sget-object v1, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 2
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    monitor-enter v1

    .line 4
    :try_start_b
    invoke-virtual {p0}, Landroidx/fragment/app/x0;->i()V

    .line 5
    iget-object v2, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_14
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_24

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/x0$d;

    .line 6
    invoke-virtual {v3}, Landroidx/fragment/app/x0$d;->d()V

    goto :goto_14

    .line 7
    :cond_24
    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Landroidx/fragment/app/x0;->c:Ljava/util/ArrayList;

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 8
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x2

    if-eqz v3, :cond_81

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/x0$d;

    .line 9
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v4

    if-eqz v4, :cond_7d

    const-string v4, "FragmentManager"

    .line 10
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "SpecialEffectsController: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v0, :cond_53

    const-string v6, ""

    goto :goto_6b

    .line 11
    :cond_53
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Container "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, p0, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, " is not attached to window. "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    :goto_6b
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "Cancelling running operation "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 12
    invoke-static {v4, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    :cond_7d
    invoke-virtual {v3}, Landroidx/fragment/app/x0$d;->a()V

    goto :goto_2f

    .line 14
    :cond_81
    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 15
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_8c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_dd

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/x0$d;

    .line 16
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v5

    if-eqz v5, :cond_d9

    const-string v5, "FragmentManager"

    .line 17
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "SpecialEffectsController: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v0, :cond_af

    const-string v7, ""

    goto :goto_c7

    .line 18
    :cond_af
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Container "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, p0, Landroidx/fragment/app/x0;->a:Landroid/view/ViewGroup;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v8, " is not attached to window. "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    :goto_c7
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "Cancelling pending operation "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 19
    invoke-static {v5, v6}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    :cond_d9
    invoke-virtual {v3}, Landroidx/fragment/app/x0$d;->a()V

    goto :goto_8c

    .line 21
    :cond_dd
    monitor-exit v1

    return-void

    :catchall_df
    move-exception v0

    monitor-exit v1
    :try_end_e1
    .catchall {:try_start_b .. :try_end_e1} :catchall_df

    throw v0
.end method

.method public h()V
    .registers 7

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    monitor-enter v0

    .line 2
    :try_start_3
    invoke-virtual {p0}, Landroidx/fragment/app/x0;->i()V

    const/4 v1, 0x0

    .line 3
    iput-boolean v1, p0, Landroidx/fragment/app/x0;->e:Z

    .line 4
    iget-object v1, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    :goto_11
    if-ltz v1, :cond_37

    .line 5
    iget-object v2, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/x0$d;

    .line 6
    iget-object v3, v2, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 7
    iget-object v3, v3, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-static {v3}, Landroidx/fragment/app/x0$d$c;->c(Landroid/view/View;)Landroidx/fragment/app/x0$d$c;

    move-result-object v3

    .line 8
    iget-object v4, v2, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 9
    sget-object v5, Landroidx/fragment/app/x0$d$c;->e:Landroidx/fragment/app/x0$d$c;

    if-ne v4, v5, :cond_34

    if-eq v3, v5, :cond_34

    .line 10
    iget-object v1, v2, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 11
    invoke-virtual {v1}, Landroidx/fragment/app/n;->I()Z

    move-result v1

    iput-boolean v1, p0, Landroidx/fragment/app/x0;->e:Z

    goto :goto_37

    :cond_34
    add-int/lit8 v1, v1, -0x1

    goto :goto_11

    .line 12
    :cond_37
    :goto_37
    monitor-exit v0

    return-void

    :catchall_39
    move-exception v1

    monitor-exit v0
    :try_end_3b
    .catchall {:try_start_3 .. :try_end_3b} :catchall_39

    throw v1
.end method

.method public final i()V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/x0$d;

    .line 2
    iget-object v2, v1, Landroidx/fragment/app/x0$d;->b:Landroidx/fragment/app/x0$d$b;

    .line 3
    sget-object v3, Landroidx/fragment/app/x0$d$b;->e:Landroidx/fragment/app/x0$d$b;

    if-ne v2, v3, :cond_6

    .line 4
    iget-object v2, v1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 5
    invoke-virtual {v2}, Landroidx/fragment/app/n;->g0()Landroid/view/View;

    move-result-object v2

    .line 6
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v2

    invoke-static {v2}, Landroidx/fragment/app/x0$d$c;->b(I)Landroidx/fragment/app/x0$d$c;

    move-result-object v2

    .line 7
    sget-object v3, Landroidx/fragment/app/x0$d$b;->d:Landroidx/fragment/app/x0$d$b;

    invoke-virtual {v1, v2, v3}, Landroidx/fragment/app/x0$d;->c(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;)V

    goto :goto_6

    :cond_2c
    return-void
.end method

###### Class androidx.fragment.app.x0.a (androidx.fragment.app.x0$a)
.class public Landroidx/fragment/app/x0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/x0;->a(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;Landroidx/fragment/app/h0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroidx/fragment/app/x0$c;

.field public final synthetic e:Landroidx/fragment/app/x0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x0;Landroidx/fragment/app/x0$c;)V
    .registers 3

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/x0$a;->e:Landroidx/fragment/app/x0;

    iput-object p2, p0, Landroidx/fragment/app/x0$a;->d:Landroidx/fragment/app/x0$c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0$a;->e:Landroidx/fragment/app/x0;

    iget-object v0, v0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/fragment/app/x0$a;->d:Landroidx/fragment/app/x0$c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_17

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/x0$a;->d:Landroidx/fragment/app/x0$c;

    .line 3
    iget-object v1, v0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 5
    iget-object v0, v0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroidx/fragment/app/x0$d$c;->a(Landroid/view/View;)V

    :cond_17
    return-void
.end method

###### Class androidx.fragment.app.x0.b (androidx.fragment.app.x0$b)
.class public Landroidx/fragment/app/x0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/x0;->a(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;Landroidx/fragment/app/h0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroidx/fragment/app/x0$c;

.field public final synthetic e:Landroidx/fragment/app/x0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x0;Landroidx/fragment/app/x0$c;)V
    .registers 3

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/x0$b;->e:Landroidx/fragment/app/x0;

    iput-object p2, p0, Landroidx/fragment/app/x0$b;->d:Landroidx/fragment/app/x0$c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0$b;->e:Landroidx/fragment/app/x0;

    iget-object v0, v0, Landroidx/fragment/app/x0;->b:Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/fragment/app/x0$b;->d:Landroidx/fragment/app/x0$c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/x0$b;->e:Landroidx/fragment/app/x0;

    iget-object v0, v0, Landroidx/fragment/app/x0;->c:Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/fragment/app/x0$b;->d:Landroidx/fragment/app/x0$c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

###### Class androidx.fragment.app.x0.c (androidx.fragment.app.x0$c)
.class public Landroidx/fragment/app/x0$c;
.super Landroidx/fragment/app/x0$d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/x0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final h:Landroidx/fragment/app/h0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;Landroidx/fragment/app/h0;Le0/a;)V
    .registers 6

    .line 1
    iget-object v0, p3, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 2
    invoke-direct {p0, p1, p2, v0, p4}, Landroidx/fragment/app/x0$d;-><init>(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;Landroidx/fragment/app/n;Le0/a;)V

    .line 3
    iput-object p3, p0, Landroidx/fragment/app/x0$c;->h:Landroidx/fragment/app/h0;

    return-void
.end method


# virtual methods
.method public b()V
    .registers 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/x0$d;->b()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/x0$c;->h:Landroidx/fragment/app/h0;

    invoke-virtual {v0}, Landroidx/fragment/app/h0;->k()V

    return-void
.end method

.method public d()V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0$d;->b:Landroidx/fragment/app/x0$d$b;

    .line 2
    sget-object v1, Landroidx/fragment/app/x0$d$b;->e:Landroidx/fragment/app/x0$d$b;

    if-ne v0, v1, :cond_70

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/x0$c;->h:Landroidx/fragment/app/h0;

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 5
    iget-object v1, v0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_3d

    .line 6
    invoke-virtual {v0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object v2

    iput-object v1, v2, Landroidx/fragment/app/n$b;->o:Landroid/view/View;

    const/4 v2, 0x2

    .line 7
    invoke-static {v2}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v2

    if-eqz v2, :cond_3d

    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "requestFocus: Saved focused view "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " for Fragment "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "FragmentManager"

    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    :cond_3d
    iget-object v1, p0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 10
    invoke-virtual {v1}, Landroidx/fragment/app/n;->g0()Landroid/view/View;

    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_52

    .line 12
    iget-object v2, p0, Landroidx/fragment/app/x0$c;->h:Landroidx/fragment/app/h0;

    invoke-virtual {v2}, Landroidx/fragment/app/h0;->b()V

    .line 13
    invoke-virtual {v1, v3}, Landroid/view/View;->setAlpha(F)V

    .line 14
    :cond_52
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    move-result v2

    cmpl-float v2, v2, v3

    if-nez v2, :cond_64

    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    move-result v2

    if-nez v2, :cond_64

    const/4 v2, 0x4

    .line 15
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 16
    :cond_64
    iget-object v0, v0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_6b

    const/high16 v0, 0x3f800000    # 1.0f

    goto :goto_6d

    .line 17
    :cond_6b
    iget v0, v0, Landroidx/fragment/app/n$b;->n:F

    .line 18
    :goto_6d
    invoke-virtual {v1, v0}, Landroid/view/View;->setAlpha(F)V

    :cond_70
    return-void
.end method

###### Class androidx.fragment.app.x0.d (androidx.fragment.app.x0$d)
.class public Landroidx/fragment/app/x0$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/x0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/x0$d$b;,
        Landroidx/fragment/app/x0$d$c;
    }
.end annotation


# instance fields
.field public a:Landroidx/fragment/app/x0$d$c;

.field public b:Landroidx/fragment/app/x0$d$b;

.field public final c:Landroidx/fragment/app/n;

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Le0/a;",
            ">;"
        }
    .end annotation
.end field

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;Landroidx/fragment/app/n;Le0/a;)V
    .registers 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/x0$d;->d:Ljava/util/List;

    .line 3
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/x0$d;->e:Ljava/util/HashSet;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/x0$d;->f:Z

    .line 5
    iput-boolean v0, p0, Landroidx/fragment/app/x0$d;->g:Z

    .line 6
    iput-object p1, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 7
    iput-object p2, p0, Landroidx/fragment/app/x0$d;->b:Landroidx/fragment/app/x0$d$b;

    .line 8
    iput-object p3, p0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 9
    new-instance p1, Landroidx/fragment/app/x0$d$a;

    invoke-direct {p1, p0}, Landroidx/fragment/app/x0$d$a;-><init>(Landroidx/fragment/app/x0$d;)V

    invoke-virtual {p4, p1}, Le0/a;->b(Le0/a$a;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .registers 3

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/x0$d;->f:Z

    if-eqz v0, :cond_5

    return-void

    :cond_5
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/x0$d;->f:Z

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/x0$d;->e:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_14

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/x0$d;->b()V

    goto :goto_2f

    .line 5
    :cond_14
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/fragment/app/x0$d;->e:Ljava/util/HashSet;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Le0/a;

    .line 7
    invoke-virtual {v1}, Le0/a;->a()V

    goto :goto_1f

    :cond_2f
    :goto_2f
    return-void
.end method

.method public b()V
    .registers 3

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/x0$d;->g:Z

    if-eqz v0, :cond_5

    return-void

    :cond_5
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_27

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "SpecialEffectsController: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " has called complete."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_27
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/x0$d;->g:Z

    .line 5
    iget-object v0, p0, Landroidx/fragment/app/x0$d;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_30
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_40

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Runnable;

    .line 6
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    goto :goto_30

    :cond_40
    return-void
.end method

.method public final c(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;)V
    .registers 8

    .line 1
    sget-object v0, Landroidx/fragment/app/x0$d$c;->d:Landroidx/fragment/app/x0$d$c;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    const-string v1, " mFinalState = "

    const-string v2, "SpecialEffectsController: For fragment "

    const-string v3, "FragmentManager"

    const/4 v4, 0x2

    if-eqz p2, :cond_7c

    const/4 p1, 0x1

    if-eq p2, p1, :cond_4a

    if-eq p2, v4, :cond_16

    goto/16 :goto_ad

    .line 2
    :cond_16
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result p1

    if-eqz p1, :cond_43

    .line 3
    invoke-static {v2}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object p2, p0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " -> REMOVED. mLifecycleImpact  = "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Landroidx/fragment/app/x0$d;->b:Landroidx/fragment/app/x0$d$b;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " to REMOVING."

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    :cond_43
    iput-object v0, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 5
    sget-object p1, Landroidx/fragment/app/x0$d$b;->f:Landroidx/fragment/app/x0$d$b;

    iput-object p1, p0, Landroidx/fragment/app/x0$d;->b:Landroidx/fragment/app/x0$d$b;

    goto :goto_ad

    .line 6
    :cond_4a
    iget-object p1, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    if-ne p1, v0, :cond_ad

    .line 7
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result p1

    if-eqz p1, :cond_73

    .line 8
    invoke-static {v2}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object p2, p0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Landroidx/fragment/app/x0$d;->b:Landroidx/fragment/app/x0$d$b;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " to ADDING."

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    :cond_73
    sget-object p1, Landroidx/fragment/app/x0$d$c;->e:Landroidx/fragment/app/x0$d$c;

    iput-object p1, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    .line 10
    sget-object p1, Landroidx/fragment/app/x0$d$b;->e:Landroidx/fragment/app/x0$d$b;

    iput-object p1, p0, Landroidx/fragment/app/x0$d;->b:Landroidx/fragment/app/x0$d$b;

    goto :goto_ad

    .line 11
    :cond_7c
    iget-object p2, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    if-eq p2, v0, :cond_ad

    .line 12
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result p2

    if-eqz p2, :cond_ab

    .line 13
    invoke-static {v2}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    iget-object v0, p0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " -> "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ". "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v3, p2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    :cond_ab
    iput-object p1, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    :cond_ad
    :goto_ad
    return-void
.end method

.method public d()V
    .registers 1

    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Operation "

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "{"

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "} "

    .line 5
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "mFinalState = "

    .line 7
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    iget-object v3, p0, Landroidx/fragment/app/x0$d;->a:Landroidx/fragment/app/x0$d$c;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "mLifecycleImpact = "

    .line 11
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    iget-object v3, p0, Landroidx/fragment/app/x0$d;->b:Landroidx/fragment/app/x0$d$b;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "mFragment = "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    iget-object v1, p0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class androidx.fragment.app.x0.d.a (androidx.fragment.app.x0$d$a)
.class public Landroidx/fragment/app/x0$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le0/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/x0$d;-><init>(Landroidx/fragment/app/x0$d$c;Landroidx/fragment/app/x0$d$b;Landroidx/fragment/app/n;Le0/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/x0$d;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x0$d;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/x0$d$a;->a:Landroidx/fragment/app/x0$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/x0$d$a;->a:Landroidx/fragment/app/x0$d;

    invoke-virtual {v0}, Landroidx/fragment/app/x0$d;->a()V

    return-void
.end method

###### Class androidx.fragment.app.x0.d.b (androidx.fragment.app.x0$d$b)
.class public final enum Landroidx/fragment/app/x0$d$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/x0$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/fragment/app/x0$d$b;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum d:Landroidx/fragment/app/x0$d$b;

.field public static final enum e:Landroidx/fragment/app/x0$d$b;

.field public static final enum f:Landroidx/fragment/app/x0$d$b;

.field public static final synthetic g:[Landroidx/fragment/app/x0$d$b;


# direct methods
.method public static constructor <clinit>()V
    .registers 7

    .line 1
    new-instance v0, Landroidx/fragment/app/x0$d$b;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/fragment/app/x0$d$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/fragment/app/x0$d$b;->d:Landroidx/fragment/app/x0$d$b;

    .line 2
    new-instance v1, Landroidx/fragment/app/x0$d$b;

    const-string v3, "ADDING"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Landroidx/fragment/app/x0$d$b;-><init>(Ljava/lang/String;I)V

    sput-object v1, Landroidx/fragment/app/x0$d$b;->e:Landroidx/fragment/app/x0$d$b;

    .line 3
    new-instance v3, Landroidx/fragment/app/x0$d$b;

    const-string v5, "REMOVING"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Landroidx/fragment/app/x0$d$b;-><init>(Ljava/lang/String;I)V

    sput-object v3, Landroidx/fragment/app/x0$d$b;->f:Landroidx/fragment/app/x0$d$b;

    const/4 v5, 0x3

    new-array v5, v5, [Landroidx/fragment/app/x0$d$b;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    .line 4
    sput-object v5, Landroidx/fragment/app/x0$d$b;->g:[Landroidx/fragment/app/x0$d$b;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/fragment/app/x0$d$b;
    .registers 2

    .line 1
    const-class v0, Landroidx/fragment/app/x0$d$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Landroidx/fragment/app/x0$d$b;

    return-object p0
.end method

.method public static values()[Landroidx/fragment/app/x0$d$b;
    .registers 1

    .line 1
    sget-object v0, Landroidx/fragment/app/x0$d$b;->g:[Landroidx/fragment/app/x0$d$b;

    invoke-virtual {v0}, [Landroidx/fragment/app/x0$d$b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroidx/fragment/app/x0$d$b;

    return-object v0
.end method

###### Class androidx.fragment.app.x0.d.c (androidx.fragment.app.x0$d$c)
.class public final enum Landroidx/fragment/app/x0$d$c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/x0$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/fragment/app/x0$d$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum d:Landroidx/fragment/app/x0$d$c;

.field public static final enum e:Landroidx/fragment/app/x0$d$c;

.field public static final enum f:Landroidx/fragment/app/x0$d$c;

.field public static final enum g:Landroidx/fragment/app/x0$d$c;

.field public static final synthetic h:[Landroidx/fragment/app/x0$d$c;


# direct methods
.method public static constructor <clinit>()V
    .registers 9

    .line 1
    new-instance v0, Landroidx/fragment/app/x0$d$c;

    const-string v1, "REMOVED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/fragment/app/x0$d$c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/fragment/app/x0$d$c;->d:Landroidx/fragment/app/x0$d$c;

    .line 2
    new-instance v1, Landroidx/fragment/app/x0$d$c;

    const-string v3, "VISIBLE"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Landroidx/fragment/app/x0$d$c;-><init>(Ljava/lang/String;I)V

    sput-object v1, Landroidx/fragment/app/x0$d$c;->e:Landroidx/fragment/app/x0$d$c;

    .line 3
    new-instance v3, Landroidx/fragment/app/x0$d$c;

    const-string v5, "GONE"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Landroidx/fragment/app/x0$d$c;-><init>(Ljava/lang/String;I)V

    sput-object v3, Landroidx/fragment/app/x0$d$c;->f:Landroidx/fragment/app/x0$d$c;

    .line 4
    new-instance v5, Landroidx/fragment/app/x0$d$c;

    const-string v7, "INVISIBLE"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Landroidx/fragment/app/x0$d$c;-><init>(Ljava/lang/String;I)V

    sput-object v5, Landroidx/fragment/app/x0$d$c;->g:Landroidx/fragment/app/x0$d$c;

    const/4 v7, 0x4

    new-array v7, v7, [Landroidx/fragment/app/x0$d$c;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    .line 5
    sput-object v7, Landroidx/fragment/app/x0$d$c;->h:[Landroidx/fragment/app/x0$d$c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static b(I)Landroidx/fragment/app/x0$d$c;
    .registers 4

    if-eqz p0, :cond_26

    const/4 v0, 0x4

    if-eq p0, v0, :cond_23

    const/16 v0, 0x8

    if-ne p0, v0, :cond_c

    .line 1
    sget-object p0, Landroidx/fragment/app/x0$d$c;->f:Landroidx/fragment/app/x0$d$c;

    return-object p0

    .line 2
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unknown visibility "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_23
    sget-object p0, Landroidx/fragment/app/x0$d$c;->g:Landroidx/fragment/app/x0$d$c;

    return-object p0

    .line 4
    :cond_26
    sget-object p0, Landroidx/fragment/app/x0$d$c;->e:Landroidx/fragment/app/x0$d$c;

    return-object p0
.end method

.method public static c(Landroid/view/View;)Landroidx/fragment/app/x0$d$c;
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-nez v0, :cond_12

    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_12

    .line 2
    sget-object p0, Landroidx/fragment/app/x0$d$c;->g:Landroidx/fragment/app/x0$d$c;

    return-object p0

    .line 3
    :cond_12
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result p0

    invoke-static {p0}, Landroidx/fragment/app/x0$d$c;->b(I)Landroidx/fragment/app/x0$d$c;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/fragment/app/x0$d$c;
    .registers 2

    .line 1
    const-class v0, Landroidx/fragment/app/x0$d$c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Landroidx/fragment/app/x0$d$c;

    return-object p0
.end method

.method public static values()[Landroidx/fragment/app/x0$d$c;
    .registers 1

    .line 1
    sget-object v0, Landroidx/fragment/app/x0$d$c;->h:[Landroidx/fragment/app/x0$d$c;

    invoke-virtual {v0}, [Landroidx/fragment/app/x0$d$c;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroidx/fragment/app/x0$d$c;

    return-object v0
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .registers 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const-string v1, "FragmentManager"

    const/4 v2, 0x2

    if-eqz v0, :cond_7c

    const/4 v3, 0x1

    const-string v4, "SpecialEffectsController: Setting view "

    if-eq v0, v3, :cond_5a

    if-eq v0, v2, :cond_37

    const/4 v3, 0x3

    if-eq v0, v3, :cond_15

    goto/16 :goto_a9

    .line 2
    :cond_15
    invoke-static {v2}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_32

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " to INVISIBLE"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_32
    const/4 v0, 0x4

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    goto :goto_a9

    .line 5
    :cond_37
    invoke-static {v2}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_54

    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " to GONE"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_54
    const/16 v0, 0x8

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    goto :goto_a9

    .line 8
    :cond_5a
    invoke-static {v2}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_77

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " to VISIBLE"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_77
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    goto :goto_a9

    .line 11
    :cond_7c
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_a9

    .line 12
    invoke-static {v2}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v2

    if-eqz v2, :cond_a6

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "SpecialEffectsController: Removing view "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " from container "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    :cond_a6
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_a9
    :goto_a9
    return-void
.end method
