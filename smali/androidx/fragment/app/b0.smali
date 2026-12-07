###### Class androidx.fragment.app.b0 (androidx.fragment.app.b0)
.class public abstract Landroidx/fragment/app/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/b0$j;,
        Landroidx/fragment/app/b0$l;,
        Landroidx/fragment/app/b0$o;,
        Landroidx/fragment/app/b0$n;,
        Landroidx/fragment/app/b0$m;,
        Landroidx/fragment/app/b0$k;
    }
.end annotation


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public D:Z

.field public E:Z

.field public F:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/a;",
            ">;"
        }
    .end annotation
.end field

.field public G:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public H:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/n;",
            ">;"
        }
    .end annotation
.end field

.field public I:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b0$o;",
            ">;"
        }
    .end annotation
.end field

.field public J:Landroidx/fragment/app/e0;

.field public K:Ljava/lang/Runnable;

.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/b0$m;",
            ">;"
        }
    .end annotation
.end field

.field public b:Z

.field public final c:Landroidx/fragment/app/i0;

.field public d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/a;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/n;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Landroidx/fragment/app/z;

.field public g:Landroidx/activity/OnBackPressedDispatcher;

.field public final h:Landroidx/activity/e;

.field public final i:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/fragment/app/n;",
            "Ljava/util/HashSet<",
            "Le0/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final m:Landroidx/fragment/app/q0$a;

.field public final n:Landroidx/fragment/app/a0;

.field public final o:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/fragment/app/f0;",
            ">;"
        }
    .end annotation
.end field

.field public p:I

.field public q:Landroidx/fragment/app/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/fragment/app/y<",
            "*>;"
        }
    .end annotation
.end field

.field public r:Landroidx/fragment/app/v;

.field public s:Landroidx/fragment/app/n;

.field public t:Landroidx/fragment/app/n;

.field public u:Landroidx/fragment/app/x;

.field public v:Landroidx/fragment/app/y0;

.field public w:Landroidx/activity/result/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/c<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field

.field public x:Landroidx/activity/result/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/c<",
            "Landroidx/activity/result/g;",
            ">;"
        }
    .end annotation
.end field

.field public y:Landroidx/activity/result/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/c<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public z:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/fragment/app/b0$l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    .line 3
    new-instance v0, Landroidx/fragment/app/i0;

    invoke-direct {v0}, Landroidx/fragment/app/i0;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 4
    new-instance v0, Landroidx/fragment/app/z;

    invoke-direct {v0, p0}, Landroidx/fragment/app/z;-><init>(Landroidx/fragment/app/b0;)V

    iput-object v0, p0, Landroidx/fragment/app/b0;->f:Landroidx/fragment/app/z;

    .line 5
    new-instance v0, Landroidx/fragment/app/b0$c;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Landroidx/fragment/app/b0$c;-><init>(Landroidx/fragment/app/b0;Z)V

    iput-object v0, p0, Landroidx/fragment/app/b0;->h:Landroidx/activity/e;

    .line 6
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/b0;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/b0;->j:Ljava/util/Map;

    .line 9
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/b0;->k:Ljava/util/Map;

    .line 11
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    .line 13
    new-instance v0, Landroidx/fragment/app/b0$d;

    invoke-direct {v0, p0}, Landroidx/fragment/app/b0$d;-><init>(Landroidx/fragment/app/b0;)V

    iput-object v0, p0, Landroidx/fragment/app/b0;->m:Landroidx/fragment/app/q0$a;

    .line 14
    new-instance v0, Landroidx/fragment/app/a0;

    invoke-direct {v0, p0}, Landroidx/fragment/app/a0;-><init>(Landroidx/fragment/app/b0;)V

    iput-object v0, p0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    .line 15
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/b0;->o:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v0, -0x1

    .line 16
    iput v0, p0, Landroidx/fragment/app/b0;->p:I

    .line 17
    new-instance v0, Landroidx/fragment/app/b0$e;

    invoke-direct {v0, p0}, Landroidx/fragment/app/b0$e;-><init>(Landroidx/fragment/app/b0;)V

    iput-object v0, p0, Landroidx/fragment/app/b0;->u:Landroidx/fragment/app/x;

    .line 18
    new-instance v0, Landroidx/fragment/app/b0$f;

    invoke-direct {v0, p0}, Landroidx/fragment/app/b0$f;-><init>(Landroidx/fragment/app/b0;)V

    iput-object v0, p0, Landroidx/fragment/app/b0;->v:Landroidx/fragment/app/y0;

    .line 19
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/b0;->z:Ljava/util/ArrayDeque;

    .line 20
    new-instance v0, Landroidx/fragment/app/b0$g;

    invoke-direct {v0, p0}, Landroidx/fragment/app/b0$g;-><init>(Landroidx/fragment/app/b0;)V

    iput-object v0, p0, Landroidx/fragment/app/b0;->K:Ljava/lang/Runnable;

    return-void
.end method

.method public static N(I)Z
    .registers 2

    const-string v0, "FragmentManager"

    .line 1
    invoke-static {v0, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p0

    if-eqz p0, :cond_a

    const/4 p0, 0x1

    goto :goto_b

    :cond_a
    const/4 p0, 0x0

    :goto_b
    return p0
.end method


# virtual methods
.method public A(Landroidx/fragment/app/b0$m;Z)V
    .registers 5

    if-nez p2, :cond_29

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-nez v0, :cond_1a

    .line 2
    iget-boolean p1, p0, Landroidx/fragment/app/b0;->D:Z

    if-eqz p1, :cond_12

    .line 3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "FragmentManager has been destroyed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 4
    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "FragmentManager has not been attached to a host."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 5
    :cond_1a
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->R()Z

    move-result v0

    if-nez v0, :cond_21

    goto :goto_29

    .line 6
    :cond_21
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Can not perform this action after onSaveInstanceState"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 7
    :cond_29
    :goto_29
    iget-object v0, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    monitor-enter v0

    .line 8
    :try_start_2c
    iget-object v1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-nez v1, :cond_3c

    if-eqz p2, :cond_34

    .line 9
    monitor-exit v0

    return-void

    .line 10
    :cond_34
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Activity has been destroyed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_3c
    iget-object p2, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->b0()V

    .line 13
    monitor-exit v0

    return-void

    :catchall_46
    move-exception p1

    monitor-exit v0
    :try_end_48
    .catchall {:try_start_2c .. :try_end_48} :catchall_46

    throw p1
.end method

.method public final B(Z)V
    .registers 4

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/b0;->b:Z

    if-nez v0, :cond_64

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-nez v0, :cond_1c

    .line 3
    iget-boolean p1, p0, Landroidx/fragment/app/b0;->D:Z

    if-eqz p1, :cond_14

    .line 4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "FragmentManager has been destroyed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 5
    :cond_14
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "FragmentManager has not been attached to a host."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_1c
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 7
    iget-object v1, v1, Landroidx/fragment/app/y;->f:Landroid/os/Handler;

    .line 8
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    if-ne v0, v1, :cond_5c

    if-nez p1, :cond_3b

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->R()Z

    move-result p1

    if-nez p1, :cond_33

    goto :goto_3b

    .line 10
    :cond_33
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Can not perform this action after onSaveInstanceState"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_3b
    :goto_3b
    iget-object p1, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    if-nez p1, :cond_4d

    .line 12
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    .line 13
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/b0;->G:Ljava/util/ArrayList;

    :cond_4d
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Landroidx/fragment/app/b0;->b:Z

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 15
    :try_start_52
    invoke-virtual {p0, v0, v0}, Landroidx/fragment/app/b0;->F(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_55
    .catchall {:try_start_52 .. :try_end_55} :catchall_58

    .line 16
    iput-boolean p1, p0, Landroidx/fragment/app/b0;->b:Z

    return-void

    :catchall_58
    move-exception v0

    iput-boolean p1, p0, Landroidx/fragment/app/b0;->b:Z

    .line 17
    throw v0

    .line 18
    :cond_5c
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Must be called from main thread of fragment host"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 19
    :cond_64
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "FragmentManager is already executing transactions"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public C(Z)Z
    .registers 11

    .line 1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->B(Z)V

    const/4 p1, 0x0

    const/4 v0, 0x1

    move v1, p1

    .line 2
    :goto_6
    iget-object v2, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    iget-object v3, p0, Landroidx/fragment/app/b0;->G:Ljava/util/ArrayList;

    .line 3
    iget-object v4, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    monitor-enter v4

    .line 4
    :try_start_d
    iget-object v5, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_18

    .line 5
    monitor-exit v4

    move v7, p1

    goto :goto_41

    .line 6
    :cond_18
    iget-object v5, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    move v6, p1

    move v7, v6

    :goto_20
    if-ge v6, v5, :cond_32

    .line 7
    iget-object v8, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/fragment/app/b0$m;

    invoke-interface {v8, v2, v3}, Landroidx/fragment/app/b0$m;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    move-result v8

    or-int/2addr v7, v8

    add-int/lit8 v6, v6, 0x1

    goto :goto_20

    .line 8
    :cond_32
    iget-object v2, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 9
    iget-object v2, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 10
    iget-object v2, v2, Landroidx/fragment/app/y;->f:Landroid/os/Handler;

    .line 11
    iget-object v3, p0, Landroidx/fragment/app/b0;->K:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    monitor-exit v4
    :try_end_41
    .catchall {:try_start_d .. :try_end_41} :catchall_62

    :goto_41
    if-eqz v7, :cond_56

    .line 13
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->b:Z

    .line 14
    :try_start_45
    iget-object v1, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    iget-object v2, p0, Landroidx/fragment/app/b0;->G:Ljava/util/ArrayList;

    invoke-virtual {p0, v1, v2}, Landroidx/fragment/app/b0;->Y(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_4c
    .catchall {:try_start_45 .. :try_end_4c} :catchall_51

    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->e()V

    move v1, v0

    goto :goto_6

    :catchall_51
    move-exception p1

    invoke-virtual {p0}, Landroidx/fragment/app/b0;->e()V

    .line 16
    throw p1

    .line 17
    :cond_56
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->j0()V

    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->x()V

    .line 19
    iget-object p1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {p1}, Landroidx/fragment/app/i0;->b()V

    return v1

    :catchall_62
    move-exception p1

    .line 20
    :try_start_63
    monitor-exit v4
    :try_end_64
    .catchall {:try_start_63 .. :try_end_64} :catchall_62

    throw p1
.end method

.method public D(Landroidx/fragment/app/b0$m;Z)V
    .registers 4

    if-eqz p2, :cond_b

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-eqz v0, :cond_a

    iget-boolean v0, p0, Landroidx/fragment/app/b0;->D:Z

    if-eqz v0, :cond_b

    :cond_a
    return-void

    .line 2
    :cond_b
    invoke-virtual {p0, p2}, Landroidx/fragment/app/b0;->B(Z)V

    .line 3
    iget-object p2, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    iget-object v0, p0, Landroidx/fragment/app/b0;->G:Ljava/util/ArrayList;

    check-cast p1, Landroidx/fragment/app/a;

    invoke-virtual {p1, p2, v0}, Landroidx/fragment/app/a;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/fragment/app/b0;->b:Z

    .line 5
    :try_start_1a
    iget-object p1, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    iget-object p2, p0, Landroidx/fragment/app/b0;->G:Ljava/util/ArrayList;

    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/b0;->Y(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_21
    .catchall {:try_start_1a .. :try_end_21} :catchall_30

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->e()V

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->j0()V

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->x()V

    .line 9
    iget-object p1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {p1}, Landroidx/fragment/app/i0;->b()V

    return-void

    :catchall_30
    move-exception p1

    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->e()V

    .line 11
    throw p1
.end method

.method public final E(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V
    .registers 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;II)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    .line 1
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/fragment/app/a;

    iget-boolean v5, v5, Landroidx/fragment/app/j0;->p:Z

    .line 2
    iget-object v6, v0, Landroidx/fragment/app/b0;->H:Ljava/util/ArrayList;

    if-nez v6, :cond_1e

    .line 3
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, v0, Landroidx/fragment/app/b0;->H:Ljava/util/ArrayList;

    goto :goto_21

    .line 4
    :cond_1e
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    .line 5
    :goto_21
    iget-object v6, v0, Landroidx/fragment/app/b0;->H:Ljava/util/ArrayList;

    iget-object v7, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v7}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 6
    iget-object v6, v0, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    move v8, v3

    const/4 v9, 0x0

    :goto_30
    const/4 v11, 0x1

    if-ge v8, v4, :cond_171

    .line 7
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroidx/fragment/app/a;

    .line 8
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Boolean;

    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    const/4 v15, 0x3

    if-nez v13, :cond_126

    .line 9
    iget-object v13, v0, Landroidx/fragment/app/b0;->H:Ljava/util/ArrayList;

    const/4 v7, 0x0

    .line 10
    :goto_49
    iget-object v14, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v14

    if-ge v7, v14, :cond_15f

    .line 11
    iget-object v14, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v14, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroidx/fragment/app/j0$a;

    .line 12
    iget v10, v14, Landroidx/fragment/app/j0$a;->a:I

    if-eq v10, v11, :cond_117

    const/4 v11, 0x2

    const/16 v3, 0x9

    if-eq v10, v11, :cond_9c

    if-eq v10, v15, :cond_83

    const/4 v11, 0x6

    if-eq v10, v11, :cond_83

    const/4 v11, 0x7

    if-eq v10, v11, :cond_80

    const/16 v11, 0x8

    if-eq v10, v11, :cond_70

    goto/16 :goto_10e

    .line 13
    :cond_70
    iget-object v10, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    new-instance v11, Landroidx/fragment/app/j0$a;

    invoke-direct {v11, v3, v6}, Landroidx/fragment/app/j0$a;-><init>(ILandroidx/fragment/app/n;)V

    invoke-virtual {v10, v7, v11}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    add-int/lit8 v7, v7, 0x1

    .line 14
    iget-object v6, v14, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    goto/16 :goto_10e

    :cond_80
    const/4 v2, 0x1

    goto/16 :goto_118

    .line 15
    :cond_83
    iget-object v10, v14, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 16
    iget-object v10, v14, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    if-ne v10, v6, :cond_10e

    .line 17
    iget-object v6, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    new-instance v11, Landroidx/fragment/app/j0$a;

    invoke-direct {v11, v3, v10}, Landroidx/fragment/app/j0$a;-><init>(ILandroidx/fragment/app/n;)V

    invoke-virtual {v6, v7, v11}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    add-int/lit8 v7, v7, 0x1

    const/4 v2, 0x1

    const/4 v6, 0x0

    goto/16 :goto_11d

    .line 18
    :cond_9c
    iget-object v10, v14, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    .line 19
    iget v11, v10, Landroidx/fragment/app/n;->z:I

    .line 20
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v17

    const/16 v16, -0x1

    add-int/lit8 v17, v17, -0x1

    move/from16 v15, v17

    const/16 v17, 0x0

    :goto_ac
    if-ltz v15, :cond_105

    .line 21
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v3, v18

    check-cast v3, Landroidx/fragment/app/n;

    .line 22
    iget v2, v3, Landroidx/fragment/app/n;->z:I

    if-ne v2, v11, :cond_fa

    if-ne v3, v10, :cond_c1

    move/from16 v18, v11

    const/16 v17, 0x1

    goto :goto_fc

    :cond_c1
    if-ne v3, v6, :cond_d5

    .line 23
    iget-object v2, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    new-instance v6, Landroidx/fragment/app/j0$a;

    move/from16 v18, v11

    const/16 v11, 0x9

    invoke-direct {v6, v11, v3}, Landroidx/fragment/app/j0$a;-><init>(ILandroidx/fragment/app/n;)V

    invoke-virtual {v2, v7, v6}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    add-int/lit8 v7, v7, 0x1

    const/4 v6, 0x0

    goto :goto_d9

    :cond_d5
    move/from16 v18, v11

    const/16 v11, 0x9

    .line 24
    :goto_d9
    new-instance v2, Landroidx/fragment/app/j0$a;

    const/4 v11, 0x3

    invoke-direct {v2, v11, v3}, Landroidx/fragment/app/j0$a;-><init>(ILandroidx/fragment/app/n;)V

    .line 25
    iget v11, v14, Landroidx/fragment/app/j0$a;->c:I

    iput v11, v2, Landroidx/fragment/app/j0$a;->c:I

    .line 26
    iget v11, v14, Landroidx/fragment/app/j0$a;->e:I

    iput v11, v2, Landroidx/fragment/app/j0$a;->e:I

    .line 27
    iget v11, v14, Landroidx/fragment/app/j0$a;->d:I

    iput v11, v2, Landroidx/fragment/app/j0$a;->d:I

    .line 28
    iget v11, v14, Landroidx/fragment/app/j0$a;->f:I

    iput v11, v2, Landroidx/fragment/app/j0$a;->f:I

    .line 29
    iget-object v11, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v11, v7, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 30
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v2, 0x1

    add-int/2addr v7, v2

    goto :goto_fc

    :cond_fa
    move/from16 v18, v11

    :goto_fc
    add-int/lit8 v15, v15, -0x1

    move-object/from16 v2, p2

    move/from16 v11, v18

    const/16 v3, 0x9

    goto :goto_ac

    :cond_105
    if-eqz v17, :cond_110

    .line 31
    iget-object v2, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    add-int/lit8 v7, v7, -0x1

    :cond_10e
    :goto_10e
    const/4 v2, 0x1

    goto :goto_11d

    :cond_110
    const/4 v2, 0x1

    .line 32
    iput v2, v14, Landroidx/fragment/app/j0$a;->a:I

    .line 33
    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_11d

    :cond_117
    move v2, v11

    .line 34
    :goto_118
    iget-object v3, v14, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_11d
    add-int/2addr v7, v2

    move/from16 v3, p3

    move v11, v2

    const/4 v15, 0x3

    move-object/from16 v2, p2

    goto/16 :goto_49

    :cond_126
    move v2, v11

    .line 35
    iget-object v3, v0, Landroidx/fragment/app/b0;->H:Ljava/util/ArrayList;

    .line 36
    iget-object v7, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    sub-int/2addr v7, v2

    :goto_130
    if-ltz v7, :cond_15f

    .line 37
    iget-object v10, v12, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroidx/fragment/app/j0$a;

    .line 38
    iget v11, v10, Landroidx/fragment/app/j0$a;->a:I

    if-eq v11, v2, :cond_155

    const/4 v2, 0x3

    if-eq v11, v2, :cond_14f

    packed-switch v11, :pswitch_data_2b8

    goto :goto_15b

    .line 39
    :pswitch_145
    iget-object v11, v10, Landroidx/fragment/app/j0$a;->g:Landroidx/lifecycle/d$c;

    iput-object v11, v10, Landroidx/fragment/app/j0$a;->h:Landroidx/lifecycle/d$c;

    goto :goto_15b

    .line 40
    :pswitch_14a
    iget-object v6, v10, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    goto :goto_15b

    :pswitch_14d
    const/4 v6, 0x0

    goto :goto_15b

    .line 41
    :cond_14f
    :pswitch_14f
    iget-object v10, v10, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_15b

    :cond_155
    const/4 v2, 0x3

    .line 42
    :pswitch_156
    iget-object v10, v10, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :goto_15b
    add-int/lit8 v7, v7, -0x1

    const/4 v2, 0x1

    goto :goto_130

    :cond_15f
    if-nez v9, :cond_168

    .line 43
    iget-boolean v2, v12, Landroidx/fragment/app/j0;->g:Z

    if-eqz v2, :cond_166

    goto :goto_168

    :cond_166
    const/4 v9, 0x0

    goto :goto_169

    :cond_168
    :goto_168
    const/4 v9, 0x1

    :goto_169
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v2, p2

    move/from16 v3, p3

    goto/16 :goto_30

    .line 44
    :cond_171
    iget-object v2, v0, Landroidx/fragment/app/b0;->H:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    if-nez v5, :cond_1ae

    .line 45
    iget v2, v0, Landroidx/fragment/app/b0;->p:I

    const/4 v3, 0x1

    if-lt v2, v3, :cond_1ae

    move/from16 v2, p3

    :goto_17f
    if-ge v2, v4, :cond_1ae

    .line 46
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/a;

    .line 47
    iget-object v3, v3, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_18d
    :goto_18d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1ab

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/fragment/app/j0$a;

    .line 48
    iget-object v5, v5, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    if-eqz v5, :cond_18d

    .line 49
    iget-object v6, v5, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v6, :cond_18d

    .line 50
    invoke-virtual {v0, v5}, Landroidx/fragment/app/b0;->h(Landroidx/fragment/app/n;)Landroidx/fragment/app/h0;

    move-result-object v5

    .line 51
    iget-object v6, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v6, v5}, Landroidx/fragment/app/i0;->j(Landroidx/fragment/app/h0;)V

    goto :goto_18d

    :cond_1ab
    add-int/lit8 v2, v2, 0x1

    goto :goto_17f

    :cond_1ae
    move/from16 v2, p3

    :goto_1b0
    if-ge v2, v4, :cond_1df

    .line 52
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/a;

    move-object/from16 v5, p2

    .line 53
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_1d5

    const/4 v6, -0x1

    .line 54
    invoke-virtual {v3, v6}, Landroidx/fragment/app/a;->h(I)V

    add-int/lit8 v6, v4, -0x1

    if-ne v2, v6, :cond_1d0

    const/4 v6, 0x1

    goto :goto_1d1

    :cond_1d0
    const/4 v6, 0x0

    .line 55
    :goto_1d1
    invoke-virtual {v3, v6}, Landroidx/fragment/app/a;->l(Z)V

    goto :goto_1dc

    :cond_1d5
    const/4 v6, 0x1

    .line 56
    invoke-virtual {v3, v6}, Landroidx/fragment/app/a;->h(I)V

    .line 57
    invoke-virtual {v3}, Landroidx/fragment/app/a;->k()V

    :goto_1dc
    add-int/lit8 v2, v2, 0x1

    goto :goto_1b0

    :cond_1df
    move-object/from16 v5, p2

    add-int/lit8 v2, v4, -0x1

    .line 58
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    move/from16 v3, p3

    :goto_1ef
    if-ge v3, v4, :cond_23a

    .line 59
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/fragment/app/a;

    if-eqz v2, :cond_219

    .line 60
    iget-object v7, v6, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v8, 0x1

    sub-int/2addr v7, v8

    :goto_201
    if-ltz v7, :cond_237

    .line 61
    iget-object v8, v6, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/fragment/app/j0$a;

    .line 62
    iget-object v8, v8, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    if-eqz v8, :cond_216

    .line 63
    invoke-virtual {v0, v8}, Landroidx/fragment/app/b0;->h(Landroidx/fragment/app/n;)Landroidx/fragment/app/h0;

    move-result-object v8

    .line 64
    invoke-virtual {v8}, Landroidx/fragment/app/h0;->k()V

    :cond_216
    add-int/lit8 v7, v7, -0x1

    goto :goto_201

    .line 65
    :cond_219
    iget-object v6, v6, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_21f
    :goto_21f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_237

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/fragment/app/j0$a;

    .line 66
    iget-object v7, v7, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    if-eqz v7, :cond_21f

    .line 67
    invoke-virtual {v0, v7}, Landroidx/fragment/app/b0;->h(Landroidx/fragment/app/n;)Landroidx/fragment/app/h0;

    move-result-object v7

    .line 68
    invoke-virtual {v7}, Landroidx/fragment/app/h0;->k()V

    goto :goto_21f

    :cond_237
    add-int/lit8 v3, v3, 0x1

    goto :goto_1ef

    .line 69
    :cond_23a
    iget v3, v0, Landroidx/fragment/app/b0;->p:I

    const/4 v6, 0x1

    invoke-virtual {v0, v3, v6}, Landroidx/fragment/app/b0;->S(IZ)V

    .line 70
    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    move/from16 v6, p3

    :goto_247
    if-ge v6, v4, :cond_278

    .line 71
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/fragment/app/a;

    .line 72
    iget-object v7, v7, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_255
    :goto_255
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_275

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/fragment/app/j0$a;

    .line 73
    iget-object v8, v8, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    if-eqz v8, :cond_255

    .line 74
    iget-object v8, v8, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    if-eqz v8, :cond_255

    .line 75
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/b0;->L()Landroidx/fragment/app/y0;

    move-result-object v9

    .line 76
    invoke-static {v8, v9}, Landroidx/fragment/app/x0;->g(Landroid/view/ViewGroup;Landroidx/fragment/app/y0;)Landroidx/fragment/app/x0;

    move-result-object v8

    .line 77
    invoke-virtual {v3, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_255

    :cond_275
    add-int/lit8 v6, v6, 0x1

    goto :goto_247

    .line 78
    :cond_278
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_27c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_291

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/fragment/app/x0;

    .line 79
    iput-boolean v2, v6, Landroidx/fragment/app/x0;->d:Z

    .line 80
    invoke-virtual {v6}, Landroidx/fragment/app/x0;->h()V

    .line 81
    invoke-virtual {v6}, Landroidx/fragment/app/x0;->c()V

    goto :goto_27c

    :cond_291
    move/from16 v2, p3

    :goto_293
    if-ge v2, v4, :cond_2b6

    .line 82
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/a;

    .line 83
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_2af

    .line 84
    iget v6, v3, Landroidx/fragment/app/a;->s:I

    if-ltz v6, :cond_2af

    const/4 v6, -0x1

    .line 85
    iput v6, v3, Landroidx/fragment/app/a;->s:I

    goto :goto_2b0

    :cond_2af
    const/4 v6, -0x1

    .line 86
    :goto_2b0
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_293

    :cond_2b6
    return-void

    nop

    :pswitch_data_2b8
    .packed-switch 0x6
        :pswitch_14f
        :pswitch_156
        :pswitch_14d
        :pswitch_14a
        :pswitch_145
    .end packed-switch
.end method

.method public final F(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->I:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-nez v0, :cond_7

    move v0, v1

    goto :goto_b

    :cond_7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_b
    move v2, v1

    :goto_c
    if-ge v2, v0, :cond_93

    .line 2
    iget-object v3, p0, Landroidx/fragment/app/b0;->I:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/b0$o;

    const/4 v4, 0x1

    const/4 v5, -0x1

    if-eqz p1, :cond_47

    .line 3
    iget-boolean v6, v3, Landroidx/fragment/app/b0$o;->a:Z

    if-nez v6, :cond_47

    .line 4
    iget-object v6, v3, Landroidx/fragment/app/b0$o;->b:Landroidx/fragment/app/a;

    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v6

    if-eq v6, v5, :cond_47

    if-eqz p2, :cond_47

    .line 5
    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_47

    .line 6
    iget-object v5, p0, Landroidx/fragment/app/b0;->I:Ljava/util/ArrayList;

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    add-int/lit8 v2, v2, -0x1

    add-int/lit8 v0, v0, -0x1

    .line 7
    iget-object v5, v3, Landroidx/fragment/app/b0$o;->b:Landroidx/fragment/app/a;

    iget-object v6, v5, Landroidx/fragment/app/a;->q:Landroidx/fragment/app/b0;

    iget-boolean v3, v3, Landroidx/fragment/app/b0$o;->a:Z

    invoke-virtual {v6, v5, v3, v1, v1}, Landroidx/fragment/app/b0;->g(Landroidx/fragment/app/a;ZZZ)V

    goto :goto_90

    .line 8
    :cond_47
    iget v6, v3, Landroidx/fragment/app/b0$o;->c:I

    if-nez v6, :cond_4d

    move v6, v4

    goto :goto_4e

    :cond_4d
    move v6, v1

    :goto_4e
    if-nez v6, :cond_5e

    if-eqz p1, :cond_90

    .line 9
    iget-object v6, v3, Landroidx/fragment/app/b0$o;->b:Landroidx/fragment/app/a;

    .line 10
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-virtual {v6, p1, v1, v7}, Landroidx/fragment/app/a;->n(Ljava/util/ArrayList;II)Z

    move-result v6

    if-eqz v6, :cond_90

    .line 11
    :cond_5e
    iget-object v6, p0, Landroidx/fragment/app/b0;->I:Ljava/util/ArrayList;

    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    add-int/lit8 v2, v2, -0x1

    add-int/lit8 v0, v0, -0x1

    if-eqz p1, :cond_8d

    .line 12
    iget-boolean v6, v3, Landroidx/fragment/app/b0$o;->a:Z

    if-nez v6, :cond_8d

    iget-object v6, v3, Landroidx/fragment/app/b0$o;->b:Landroidx/fragment/app/a;

    .line 13
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v6

    if-eq v6, v5, :cond_8d

    if-eqz p2, :cond_8d

    .line 14
    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_8d

    .line 15
    iget-object v5, v3, Landroidx/fragment/app/b0$o;->b:Landroidx/fragment/app/a;

    iget-object v6, v5, Landroidx/fragment/app/a;->q:Landroidx/fragment/app/b0;

    iget-boolean v3, v3, Landroidx/fragment/app/b0$o;->a:Z

    invoke-virtual {v6, v5, v3, v1, v1}, Landroidx/fragment/app/b0;->g(Landroidx/fragment/app/a;ZZZ)V

    goto :goto_90

    .line 16
    :cond_8d
    invoke-virtual {v3}, Landroidx/fragment/app/b0$o;->a()V

    :cond_90
    :goto_90
    add-int/2addr v2, v4

    goto/16 :goto_c

    :cond_93
    return-void
.end method

.method public G(Ljava/lang/String;)Landroidx/fragment/app/n;
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/i0;->d(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object p1

    return-object p1
.end method

.method public H(I)Landroidx/fragment/app/n;
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 2
    iget-object v1, v0, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :cond_a
    add-int/lit8 v1, v1, -0x1

    if-ltz v1, :cond_1f

    .line 3
    iget-object v2, v0, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/n;

    if-eqz v2, :cond_a

    .line 4
    iget v3, v2, Landroidx/fragment/app/n;->y:I

    if-ne v3, p1, :cond_a

    goto :goto_41

    .line 5
    :cond_1f
    iget-object v0, v0, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_40

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/h0;

    if-eqz v1, :cond_2b

    .line 6
    iget-object v2, v1, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 7
    iget v1, v2, Landroidx/fragment/app/n;->y:I

    if-ne v1, p1, :cond_2b

    goto :goto_41

    :cond_40
    const/4 v2, 0x0

    :goto_41
    return-object v2
.end method

.method public I(Ljava/lang/String;)Landroidx/fragment/app/n;
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_28

    .line 2
    iget-object v1, v0, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :cond_f
    add-int/lit8 v1, v1, -0x1

    if-ltz v1, :cond_28

    .line 3
    iget-object v2, v0, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/n;

    if-eqz v2, :cond_f

    .line 4
    iget-object v3, v2, Landroidx/fragment/app/n;->A:Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_f

    goto :goto_50

    :cond_28
    if-eqz p1, :cond_4f

    .line 5
    iget-object v0, v0, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_36
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/h0;

    if-eqz v1, :cond_36

    .line 6
    iget-object v2, v1, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 7
    iget-object v1, v2, Landroidx/fragment/app/n;->A:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_36

    goto :goto_50

    :cond_4f
    const/4 v2, 0x0

    :goto_50
    return-object v2
.end method

.method public final J(Landroidx/fragment/app/n;)Landroid/view/ViewGroup;
    .registers 4

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    if-eqz v0, :cond_5

    return-object v0

    .line 2
    :cond_5
    iget v0, p1, Landroidx/fragment/app/n;->z:I

    const/4 v1, 0x0

    if-gtz v0, :cond_b

    return-object v1

    .line 3
    :cond_b
    iget-object v0, p0, Landroidx/fragment/app/b0;->r:Landroidx/fragment/app/v;

    invoke-virtual {v0}, Landroidx/fragment/app/v;->g()Z

    move-result v0

    if-eqz v0, :cond_22

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/b0;->r:Landroidx/fragment/app/v;

    iget p1, p1, Landroidx/fragment/app/n;->z:I

    invoke-virtual {v0, p1}, Landroidx/fragment/app/v;->c(I)Landroid/view/View;

    move-result-object p1

    .line 5
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_22

    .line 6
    check-cast p1, Landroid/view/ViewGroup;

    return-object p1

    :cond_22
    return-object v1
.end method

.method public K()Landroidx/fragment/app/x;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_b

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    invoke-virtual {v0}, Landroidx/fragment/app/b0;->K()Landroidx/fragment/app/x;

    move-result-object v0

    return-object v0

    .line 3
    :cond_b
    iget-object v0, p0, Landroidx/fragment/app/b0;->u:Landroidx/fragment/app/x;

    return-object v0
.end method

.method public L()Landroidx/fragment/app/y0;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz v0, :cond_b

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    invoke-virtual {v0}, Landroidx/fragment/app/b0;->L()Landroidx/fragment/app/y0;

    move-result-object v0

    return-object v0

    .line 3
    :cond_b
    iget-object v0, p0, Landroidx/fragment/app/b0;->v:Landroidx/fragment/app/y0;

    return-object v0
.end method

.method public M(Landroidx/fragment/app/n;)V
    .registers 4

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_1d

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "hide: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    :cond_1d
    iget-boolean v0, p1, Landroidx/fragment/app/n;->B:Z

    if-nez v0, :cond_2c

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p1, Landroidx/fragment/app/n;->B:Z

    .line 4
    iget-boolean v1, p1, Landroidx/fragment/app/n;->L:Z

    xor-int/2addr v0, v1

    iput-boolean v0, p1, Landroidx/fragment/app/n;->L:Z

    .line 5
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->f0(Landroidx/fragment/app/n;)V

    :cond_2c
    return-void
.end method

.method public final O(Landroidx/fragment/app/n;)Z
    .registers 7

    .line 1
    iget-object p1, p1, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    .line 2
    iget-object v0, p1, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->g()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    :cond_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_26

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/n;

    if-eqz v3, :cond_23

    .line 3
    invoke-virtual {p1, v3}, Landroidx/fragment/app/b0;->O(Landroidx/fragment/app/n;)Z

    move-result v2

    :cond_23
    if-eqz v2, :cond_10

    move v1, v4

    :cond_26
    return v1
.end method

.method public P(Landroidx/fragment/app/n;)Z
    .registers 4

    const/4 v0, 0x1

    if-nez p1, :cond_4

    return v0

    .line 1
    :cond_4
    iget-boolean v1, p1, Landroidx/fragment/app/n;->E:Z

    if-eqz v1, :cond_15

    iget-object v1, p1, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v1, :cond_16

    iget-object p1, p1, Landroidx/fragment/app/n;->x:Landroidx/fragment/app/n;

    .line 2
    invoke-virtual {v1, p1}, Landroidx/fragment/app/b0;->P(Landroidx/fragment/app/n;)Z

    move-result p1

    if-eqz p1, :cond_15

    goto :goto_16

    :cond_15
    const/4 v0, 0x0

    :cond_16
    :goto_16
    return v0
.end method

.method public Q(Landroidx/fragment/app/n;)Z
    .registers 5

    const/4 v0, 0x1

    if-nez p1, :cond_4

    return v0

    .line 1
    :cond_4
    iget-object v1, p1, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    .line 2
    iget-object v2, v1, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    .line 3
    invoke-virtual {p1, v2}, Landroidx/fragment/app/n;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_17

    iget-object p1, v1, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    .line 4
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->Q(Landroidx/fragment/app/n;)Z

    move-result p1

    if-eqz p1, :cond_17

    goto :goto_18

    :cond_17
    const/4 v0, 0x0

    :goto_18
    return v0
.end method

.method public R()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/b0;->B:Z

    if-nez v0, :cond_b

    iget-boolean v0, p0, Landroidx/fragment/app/b0;->C:Z

    if-eqz v0, :cond_9

    goto :goto_b

    :cond_9
    const/4 v0, 0x0

    goto :goto_c

    :cond_b
    :goto_b
    const/4 v0, 0x1

    :goto_c
    return v0
.end method

.method public S(IZ)V
    .registers 7

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-nez v0, :cond_10

    const/4 v0, -0x1

    if-ne p1, v0, :cond_8

    goto :goto_10

    .line 2
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "No activity"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_10
    :goto_10
    if-nez p2, :cond_17

    .line 3
    iget p2, p0, Landroidx/fragment/app/b0;->p:I

    if-ne p1, p2, :cond_17

    return-void

    .line 4
    :cond_17
    iput p1, p0, Landroidx/fragment/app/b0;->p:I

    .line 5
    iget-object p1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 6
    iget-object p2, p1, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast p2, Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_23
    :goto_23
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_41

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/n;

    .line 7
    iget-object v1, p1, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    iget-object v0, v0, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/h0;

    if-eqz v0, :cond_23

    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/h0;->k()V

    goto :goto_23

    .line 9
    :cond_41
    iget-object p2, p1, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/HashMap;

    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_4d
    :goto_4d
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_72

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/h0;

    if-eqz v0, :cond_4d

    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/h0;->k()V

    .line 11
    iget-object v2, v0, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 12
    iget-boolean v3, v2, Landroidx/fragment/app/n;->o:Z

    if-eqz v3, :cond_6c

    invoke-virtual {v2}, Landroidx/fragment/app/n;->H()Z

    move-result v2

    if-nez v2, :cond_6c

    const/4 v1, 0x1

    :cond_6c
    if-eqz v1, :cond_4d

    .line 13
    invoke-virtual {p1, v0}, Landroidx/fragment/app/i0;->k(Landroidx/fragment/app/h0;)V

    goto :goto_4d

    .line 14
    :cond_72
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->h0()V

    .line 15
    iget-boolean p1, p0, Landroidx/fragment/app/b0;->A:Z

    if-eqz p1, :cond_87

    iget-object p1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-eqz p1, :cond_87

    iget p2, p0, Landroidx/fragment/app/b0;->p:I

    const/4 v0, 0x7

    if-ne p2, v0, :cond_87

    .line 16
    invoke-virtual {p1}, Landroidx/fragment/app/y;->m()V

    .line 17
    iput-boolean v1, p0, Landroidx/fragment/app/b0;->A:Z

    :cond_87
    return-void
.end method

.method public T(Landroidx/fragment/app/n;I)V
    .registers 19

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    .line 1
    iget-object v1, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    iget-object v2, v7, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroidx/fragment/app/i0;->h(Ljava/lang/String;)Landroidx/fragment/app/h0;

    move-result-object v1

    const/4 v8, 0x1

    if-nez v1, :cond_1a

    .line 2
    new-instance v1, Landroidx/fragment/app/h0;

    iget-object v2, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    iget-object v3, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-direct {v1, v2, v3, v7}, Landroidx/fragment/app/h0;-><init>(Landroidx/fragment/app/a0;Landroidx/fragment/app/i0;Landroidx/fragment/app/n;)V

    .line 3
    iput v8, v1, Landroidx/fragment/app/h0;->e:I

    :cond_1a
    move-object v9, v1

    .line 4
    iget-boolean v1, v7, Landroidx/fragment/app/n;->p:Z

    const/4 v10, 0x2

    if-eqz v1, :cond_2f

    iget-boolean v1, v7, Landroidx/fragment/app/n;->q:Z

    if-eqz v1, :cond_2f

    iget v1, v7, Landroidx/fragment/app/n;->d:I

    if-ne v1, v10, :cond_2f

    move/from16 v1, p2

    .line 5
    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    move-result v1

    goto :goto_31

    :cond_2f
    move/from16 v1, p2

    .line 6
    :goto_31
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->d()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v11

    .line 7
    iget v1, v7, Landroidx/fragment/app/n;->d:I

    const/4 v12, 0x3

    const-string v13, "FragmentManager"

    const/4 v2, -0x1

    const/4 v3, 0x5

    const/4 v4, 0x4

    if-gt v1, v11, :cond_85

    if-ge v1, v11, :cond_50

    .line 8
    iget-object v1, v0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_50

    .line 9
    invoke-virtual/range {p0 .. p1}, Landroidx/fragment/app/b0;->d(Landroidx/fragment/app/n;)V

    .line 10
    :cond_50
    iget v1, v7, Landroidx/fragment/app/n;->d:I

    if-eq v1, v2, :cond_60

    if-eqz v1, :cond_65

    if-eq v1, v8, :cond_6a

    if-eq v1, v10, :cond_74

    if-eq v1, v4, :cond_79

    if-eq v1, v3, :cond_7e

    goto/16 :goto_1bc

    :cond_60
    if-le v11, v2, :cond_65

    .line 11
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->c()V

    :cond_65
    if-lez v11, :cond_6a

    .line 12
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->e()V

    :cond_6a
    if-le v11, v2, :cond_6f

    .line 13
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->j()V

    :cond_6f
    if-le v11, v8, :cond_74

    .line 14
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->f()V

    :cond_74
    if-le v11, v10, :cond_79

    .line 15
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->a()V

    :cond_79
    if-le v11, v4, :cond_7e

    .line 16
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->q()V

    :cond_7e
    if-le v11, v3, :cond_1bc

    .line 17
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->n()V

    goto/16 :goto_1bc

    :cond_85
    if-le v1, v11, :cond_1bc

    if-eqz v1, :cond_1b5

    if-eq v1, v8, :cond_1a5

    if-eq v1, v10, :cond_cf

    if-eq v1, v4, :cond_a0

    if-eq v1, v3, :cond_9b

    const/4 v5, 0x7

    if-eq v1, v5, :cond_96

    goto/16 :goto_1bc

    :cond_96
    if-ge v11, v5, :cond_9b

    .line 18
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->l()V

    :cond_9b
    if-ge v11, v3, :cond_a0

    .line 19
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->r()V

    :cond_a0
    if-ge v11, v4, :cond_cf

    .line 20
    invoke-static {v12}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v1

    if-eqz v1, :cond_bc

    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "movefrom ACTIVITY_CREATED: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v13, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    :cond_bc
    iget-object v1, v7, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-eqz v1, :cond_cf

    .line 23
    iget-object v1, v0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    invoke-virtual {v1, v7}, Landroidx/fragment/app/y;->l(Landroidx/fragment/app/n;)Z

    move-result v1

    if-eqz v1, :cond_cf

    iget-object v1, v7, Landroidx/fragment/app/n;->f:Landroid/util/SparseArray;

    if-nez v1, :cond_cf

    .line 24
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->p()V

    :cond_cf
    if-ge v11, v10, :cond_1a5

    const/4 v1, 0x0

    .line 25
    iget-object v3, v7, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-eqz v3, :cond_198

    iget-object v4, v7, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    if-eqz v4, :cond_198

    .line 26
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 27
    iget-object v3, v7, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->clearAnimation()V

    .line 28
    invoke-virtual/range {p1 .. p1}, Landroidx/fragment/app/n;->J()Z

    move-result v3

    if-nez v3, :cond_198

    .line 29
    iget v3, v0, Landroidx/fragment/app/b0;->p:I

    const/4 v4, 0x0

    if-le v3, v2, :cond_10c

    iget-boolean v2, v0, Landroidx/fragment/app/b0;->D:Z

    if-nez v2, :cond_10c

    iget-object v2, v7, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 30
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v2

    if-nez v2, :cond_10c

    iget v2, v7, Landroidx/fragment/app/n;->M:F

    cmpl-float v2, v2, v4

    if-ltz v2, :cond_10c

    .line 31
    iget-object v1, v0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 32
    iget-object v1, v1, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    const/4 v2, 0x0

    .line 33
    invoke-virtual/range {p1 .. p1}, Landroidx/fragment/app/n;->v()Z

    move-result v3

    .line 34
    invoke-static {v1, v7, v2, v3}, Landroidx/fragment/app/u;->a(Landroid/content/Context;Landroidx/fragment/app/n;ZZ)Landroidx/fragment/app/u$a;

    move-result-object v1

    .line 35
    :cond_10c
    iput v4, v7, Landroidx/fragment/app/n;->M:F

    .line 36
    iget-object v14, v7, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    .line 37
    iget-object v15, v7, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-eqz v1, :cond_166

    .line 38
    iget-object v2, v0, Landroidx/fragment/app/b0;->m:Landroidx/fragment/app/q0$a;

    .line 39
    invoke-virtual {v14, v15}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    .line 40
    new-instance v6, Le0/a;

    invoke-direct {v6}, Le0/a;-><init>()V

    .line 41
    new-instance v3, Landroidx/fragment/app/r;

    invoke-direct {v3, v7}, Landroidx/fragment/app/r;-><init>(Landroidx/fragment/app/n;)V

    invoke-virtual {v6, v3}, Le0/a;->b(Le0/a$a;)V

    .line 42
    move-object v5, v2

    check-cast v5, Landroidx/fragment/app/b0$d;

    invoke-virtual {v5, v7, v6}, Landroidx/fragment/app/b0$d;->b(Landroidx/fragment/app/n;Le0/a;)V

    .line 43
    iget-object v2, v1, Landroidx/fragment/app/u$a;->a:Landroid/view/animation/Animation;

    if-eqz v2, :cond_14a

    .line 44
    new-instance v2, Landroidx/fragment/app/u$b;

    iget-object v1, v1, Landroidx/fragment/app/u$a;->a:Landroid/view/animation/Animation;

    invoke-direct {v2, v1, v14, v15}, Landroidx/fragment/app/u$b;-><init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 45
    iget-object v1, v7, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v7, v1}, Landroidx/fragment/app/n;->h0(Landroid/view/View;)V

    .line 46
    new-instance v1, Landroidx/fragment/app/s;

    invoke-direct {v1, v14, v7, v5, v6}, Landroidx/fragment/app/s;-><init>(Landroid/view/ViewGroup;Landroidx/fragment/app/n;Landroidx/fragment/app/q0$a;Le0/a;)V

    invoke-virtual {v2, v1}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 47
    iget-object v1, v7, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    goto :goto_166

    .line 48
    :cond_14a
    iget-object v4, v1, Landroidx/fragment/app/u$a;->b:Landroid/animation/Animator;

    .line 49
    invoke-virtual {v7, v4}, Landroidx/fragment/app/n;->j0(Landroid/animation/Animator;)V

    .line 50
    new-instance v3, Landroidx/fragment/app/t;

    move-object v1, v3

    move-object v2, v14

    move-object v12, v3

    move-object v3, v15

    move-object v8, v4

    move-object/from16 v4, p1

    invoke-direct/range {v1 .. v6}, Landroidx/fragment/app/t;-><init>(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/fragment/app/n;Landroidx/fragment/app/q0$a;Le0/a;)V

    invoke-virtual {v8, v12}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 51
    iget-object v1, v7, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {v8, v1}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    .line 52
    invoke-virtual {v8}, Landroid/animation/Animator;->start()V

    .line 53
    :cond_166
    :goto_166
    invoke-virtual {v14, v15}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 54
    invoke-static {v10}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v1

    if-eqz v1, :cond_193

    .line 55
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Removing view "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " for fragment "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " from container "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v13, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    :cond_193
    iget-object v1, v7, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    if-eq v14, v1, :cond_198

    return-void

    .line 57
    :cond_198
    iget-object v1, v0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1a3

    .line 58
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->h()V

    :cond_1a3
    const/4 v1, 0x1

    goto :goto_1a6

    :cond_1a5
    move v1, v8

    :goto_1a6
    if-ge v11, v1, :cond_1b5

    .line 59
    iget-object v2, v0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {v2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_1b2

    move v8, v1

    goto :goto_1b6

    .line 60
    :cond_1b2
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->g()V

    :cond_1b5
    move v8, v11

    :goto_1b6
    if-gez v8, :cond_1bb

    .line 61
    invoke-virtual {v9}, Landroidx/fragment/app/h0;->i()V

    :cond_1bb
    move v11, v8

    .line 62
    :cond_1bc
    :goto_1bc
    iget v1, v7, Landroidx/fragment/app/n;->d:I

    if-eq v1, v11, :cond_1ef

    const/4 v1, 0x3

    .line 63
    invoke-static {v1}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v1

    if-eqz v1, :cond_1ed

    .line 64
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "moveToState: Fragment state for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " not updated inline; expected state "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " found "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v7, Landroidx/fragment/app/n;->d:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v13, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 65
    :cond_1ed
    iput v11, v7, Landroidx/fragment/app/n;->d:I

    :cond_1ef
    return-void
.end method

.method public U()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-nez v0, :cond_5

    return-void

    :cond_5
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->B:Z

    .line 3
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->C:Z

    .line 4
    iget-object v1, p0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 5
    iput-boolean v0, v1, Landroidx/fragment/app/e0;->g:Z

    .line 6
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_18
    :goto_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/n;

    if-eqz v1, :cond_18

    .line 7
    iget-object v1, v1, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v1}, Landroidx/fragment/app/b0;->U()V

    goto :goto_18

    :cond_2c
    return-void
.end method

.method public V()Z
    .registers 9

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->C(Z)Z

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->B(Z)V

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    if-eqz v1, :cond_17

    .line 4
    invoke-virtual {v1}, Landroidx/fragment/app/n;->l()Landroidx/fragment/app/b0;

    move-result-object v1

    .line 5
    invoke-virtual {v1}, Landroidx/fragment/app/b0;->V()Z

    move-result v1

    if-eqz v1, :cond_17

    goto :goto_43

    .line 6
    :cond_17
    iget-object v3, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    iget-object v4, p0, Landroidx/fragment/app/b0;->G:Ljava/util/ArrayList;

    const/4 v5, 0x0

    const/4 v6, -0x1

    const/4 v7, 0x0

    move-object v2, p0

    invoke-virtual/range {v2 .. v7}, Landroidx/fragment/app/b0;->W(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z

    move-result v1

    if-eqz v1, :cond_37

    .line 7
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->b:Z

    .line 8
    :try_start_27
    iget-object v0, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    iget-object v2, p0, Landroidx/fragment/app/b0;->G:Ljava/util/ArrayList;

    invoke-virtual {p0, v0, v2}, Landroidx/fragment/app/b0;->Y(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_2e
    .catchall {:try_start_27 .. :try_end_2e} :catchall_32

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->e()V

    goto :goto_37

    :catchall_32
    move-exception v0

    invoke-virtual {p0}, Landroidx/fragment/app/b0;->e()V

    .line 10
    throw v0

    .line 11
    :cond_37
    :goto_37
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->j0()V

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->x()V

    .line 13
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->b()V

    move v0, v1

    :goto_43
    return v0
.end method

.method public W(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            "II)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    :cond_6
    const/4 v2, 0x1

    if-nez p3, :cond_27

    if-gez p4, :cond_27

    and-int/lit8 v3, p5, 0x1

    if-nez v3, :cond_27

    .line 2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p3

    sub-int/2addr p3, v2

    if-gez p3, :cond_17

    return v1

    .line 3
    :cond_17
    iget-object p4, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_97

    :cond_27
    const/4 v3, -0x1

    if-nez p3, :cond_2c

    if-ltz p4, :cond_73

    .line 5
    :cond_2c
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    sub-int/2addr v0, v2

    :goto_31
    if-ltz v0, :cond_50

    .line 6
    iget-object v4, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/fragment/app/a;

    if-eqz p3, :cond_46

    .line 7
    iget-object v5, v4, Landroidx/fragment/app/j0;->i:Ljava/lang/String;

    .line 8
    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_46

    goto :goto_50

    :cond_46
    if-ltz p4, :cond_4d

    .line 9
    iget v4, v4, Landroidx/fragment/app/a;->s:I

    if-ne p4, v4, :cond_4d

    goto :goto_50

    :cond_4d
    add-int/lit8 v0, v0, -0x1

    goto :goto_31

    :cond_50
    :goto_50
    if-gez v0, :cond_53

    return v1

    :cond_53
    and-int/2addr p5, v2

    if-eqz p5, :cond_72

    :cond_56
    :goto_56
    add-int/2addr v0, v3

    if-ltz v0, :cond_72

    .line 10
    iget-object p5, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {p5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Landroidx/fragment/app/a;

    if-eqz p3, :cond_6b

    .line 11
    iget-object v4, p5, Landroidx/fragment/app/j0;->i:Ljava/lang/String;

    .line 12
    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_56

    :cond_6b
    if-ltz p4, :cond_72

    iget p5, p5, Landroidx/fragment/app/a;->s:I

    if-ne p4, p5, :cond_72

    goto :goto_56

    :cond_72
    move v3, v0

    .line 13
    :cond_73
    iget-object p3, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result p3

    sub-int/2addr p3, v2

    if-ne v3, p3, :cond_7d

    return v1

    .line 14
    :cond_7d
    iget-object p3, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result p3

    sub-int/2addr p3, v2

    :goto_84
    if-le p3, v3, :cond_97

    .line 15
    iget-object p4, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p4

    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    sget-object p4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p3, p3, -0x1

    goto :goto_84

    :cond_97
    :goto_97
    return v2
.end method

.method public X(Landroidx/fragment/app/n;)V
    .registers 5

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_27

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "remove: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " nesting="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Landroidx/fragment/app/n;->t:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    :cond_27
    invoke-virtual {p1}, Landroidx/fragment/app/n;->H()Z

    move-result v0

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    .line 4
    iget-boolean v2, p1, Landroidx/fragment/app/n;->C:Z

    if-eqz v2, :cond_33

    if-eqz v0, :cond_45

    .line 5
    :cond_33
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/i0;->l(Landroidx/fragment/app/n;)V

    .line 6
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->O(Landroidx/fragment/app/n;)Z

    move-result v0

    if-eqz v0, :cond_40

    .line 7
    iput-boolean v1, p0, Landroidx/fragment/app/b0;->A:Z

    .line 8
    :cond_40
    iput-boolean v1, p1, Landroidx/fragment/app/n;->o:Z

    .line 9
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->f0(Landroidx/fragment/app/n;)V

    :cond_45
    return-void
.end method

.method public final Y(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    .line 2
    :cond_7
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ne v0, v1, :cond_62

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/b0;->F(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 4
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_1a
    if-ge v1, v0, :cond_5c

    .line 5
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/a;

    iget-boolean v3, v3, Landroidx/fragment/app/j0;->p:Z

    if-nez v3, :cond_59

    if-eq v2, v1, :cond_2b

    .line 6
    invoke-virtual {p0, p1, p2, v2, v1}, Landroidx/fragment/app/b0;->E(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    :cond_2b
    add-int/lit8 v2, v1, 0x1

    .line 7
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_54

    :goto_39
    if-ge v2, v0, :cond_54

    .line 8
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_54

    .line 9
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/a;

    iget-boolean v3, v3, Landroidx/fragment/app/j0;->p:Z

    if-nez v3, :cond_54

    add-int/lit8 v2, v2, 0x1

    goto :goto_39

    .line 10
    :cond_54
    invoke-virtual {p0, p1, p2, v1, v2}, Landroidx/fragment/app/b0;->E(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    add-int/lit8 v1, v2, -0x1

    :cond_59
    add-int/lit8 v1, v1, 0x1

    goto :goto_1a

    :cond_5c
    if-eq v2, v0, :cond_61

    .line 11
    invoke-virtual {p0, p1, p2, v2, v0}, Landroidx/fragment/app/b0;->E(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    :cond_61
    return-void

    .line 12
    :cond_62
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Internal error with the back stack records"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public Z(Landroid/os/Parcelable;)V
    .registers 20

    move-object/from16 v0, p0

    if-nez p1, :cond_5

    return-void

    .line 1
    :cond_5
    move-object/from16 v1, p1

    check-cast v1, Landroidx/fragment/app/d0;

    .line 2
    iget-object v2, v1, Landroidx/fragment/app/d0;->d:Ljava/util/ArrayList;

    if-nez v2, :cond_e

    return-void

    .line 3
    :cond_e
    iget-object v2, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 4
    iget-object v2, v2, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 5
    iget-object v2, v1, Landroidx/fragment/app/d0;->d:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1d
    :goto_1d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const-string v4, "): "

    const/4 v5, 0x2

    const-string v6, "FragmentManager"

    if-eqz v3, :cond_b1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v12, v3

    check-cast v12, Landroidx/fragment/app/g0;

    if-eqz v12, :cond_1d

    .line 6
    iget-object v3, v0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    iget-object v7, v12, Landroidx/fragment/app/g0;->e:Ljava/lang/String;

    .line 7
    iget-object v3, v3, Landroidx/fragment/app/e0;->b:Ljava/util/HashMap;

    invoke-virtual {v3, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/n;

    if-eqz v3, :cond_63

    .line 8
    invoke-static {v5}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v7

    if-eqz v7, :cond_59

    .line 9
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "restoreSaveState: re-attaching retained "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    :cond_59
    new-instance v7, Landroidx/fragment/app/h0;

    iget-object v8, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    iget-object v9, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-direct {v7, v8, v9, v3, v12}, Landroidx/fragment/app/h0;-><init>(Landroidx/fragment/app/a0;Landroidx/fragment/app/i0;Landroidx/fragment/app/n;Landroidx/fragment/app/g0;)V

    goto :goto_79

    .line 11
    :cond_63
    new-instance v3, Landroidx/fragment/app/h0;

    iget-object v8, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    iget-object v9, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    iget-object v7, v0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 12
    iget-object v7, v7, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    .line 13
    invoke-virtual {v7}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v10

    .line 14
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/b0;->K()Landroidx/fragment/app/x;

    move-result-object v11

    move-object v7, v3

    invoke-direct/range {v7 .. v12}, Landroidx/fragment/app/h0;-><init>(Landroidx/fragment/app/a0;Landroidx/fragment/app/i0;Ljava/lang/ClassLoader;Landroidx/fragment/app/x;Landroidx/fragment/app/g0;)V

    .line 15
    :goto_79
    iget-object v3, v7, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 16
    iput-object v0, v3, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    .line 17
    invoke-static {v5}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v5

    if-eqz v5, :cond_9b

    const-string v5, "restoreSaveState: active ("

    .line 18
    invoke-static {v5}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget-object v8, v3, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v6, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    :cond_9b
    iget-object v3, v0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 20
    iget-object v3, v3, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    .line 21
    invoke-virtual {v3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-virtual {v7, v3}, Landroidx/fragment/app/h0;->m(Ljava/lang/ClassLoader;)V

    .line 22
    iget-object v3, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v3, v7}, Landroidx/fragment/app/i0;->j(Landroidx/fragment/app/h0;)V

    .line 23
    iget v3, v0, Landroidx/fragment/app/b0;->p:I

    .line 24
    iput v3, v7, Landroidx/fragment/app/h0;->e:I

    goto/16 :goto_1d

    .line 25
    :cond_b1
    iget-object v2, v0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    new-instance v3, Ljava/util/ArrayList;

    iget-object v2, v2, Landroidx/fragment/app/e0;->b:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 27
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_c5
    :goto_c5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v7, 0x1

    if-eqz v3, :cond_11b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/n;

    .line 28
    iget-object v8, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    iget-object v9, v3, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v8, v9}, Landroidx/fragment/app/i0;->c(Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_c5

    .line 29
    invoke-static {v5}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v8

    if-eqz v8, :cond_100

    .line 30
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Discarding retained Fragment "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v9, " that was not found in the set of active Fragments "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v9, v1, Landroidx/fragment/app/d0;->d:Ljava/util/ArrayList;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    :cond_100
    iget-object v8, v0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    invoke-virtual {v8, v3}, Landroidx/fragment/app/e0;->b(Landroidx/fragment/app/n;)V

    .line 32
    iput-object v0, v3, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    .line 33
    new-instance v8, Landroidx/fragment/app/h0;

    iget-object v9, v0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    iget-object v10, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-direct {v8, v9, v10, v3}, Landroidx/fragment/app/h0;-><init>(Landroidx/fragment/app/a0;Landroidx/fragment/app/i0;Landroidx/fragment/app/n;)V

    .line 34
    iput v7, v8, Landroidx/fragment/app/h0;->e:I

    .line 35
    invoke-virtual {v8}, Landroidx/fragment/app/h0;->k()V

    .line 36
    iput-boolean v7, v3, Landroidx/fragment/app/n;->o:Z

    .line 37
    invoke-virtual {v8}, Landroidx/fragment/app/h0;->k()V

    goto :goto_c5

    .line 38
    :cond_11b
    iget-object v2, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    iget-object v3, v1, Landroidx/fragment/app/d0;->e:Ljava/util/ArrayList;

    .line 39
    iget-object v8, v2, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v8, Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    if-eqz v3, :cond_170

    .line 40
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_12c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_170

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 41
    invoke-virtual {v2, v8}, Landroidx/fragment/app/i0;->d(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v9

    if-eqz v9, :cond_162

    .line 42
    invoke-static {v5}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v10

    if-eqz v10, :cond_15e

    .line 43
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "restoreSaveState: added ("

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    :cond_15e
    invoke-virtual {v2, v9}, Landroidx/fragment/app/i0;->a(Landroidx/fragment/app/n;)V

    goto :goto_12c

    .line 45
    :cond_162
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "No instantiated fragment for ("

    const-string v3, ")"

    invoke-static {v2, v8, v3}, Lb0/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 46
    :cond_170
    iget-object v2, v1, Landroidx/fragment/app/d0;->f:[Landroidx/fragment/app/b;

    const/4 v3, 0x0

    const/4 v8, 0x0

    if-eqz v2, :cond_29c

    .line 47
    new-instance v2, Ljava/util/ArrayList;

    iget-object v9, v1, Landroidx/fragment/app/d0;->f:[Landroidx/fragment/app/b;

    array-length v9, v9

    invoke-direct {v2, v9}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v2, v0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    move v2, v8

    .line 48
    :goto_181
    iget-object v9, v1, Landroidx/fragment/app/d0;->f:[Landroidx/fragment/app/b;

    array-length v10, v9

    if-ge v2, v10, :cond_29e

    .line 49
    aget-object v9, v9, v2

    invoke-static {v9}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    new-instance v10, Landroidx/fragment/app/a;

    invoke-direct {v10, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    move v11, v8

    move v12, v11

    .line 51
    :goto_192
    iget-object v13, v9, Landroidx/fragment/app/b;->d:[I

    array-length v14, v13

    if-ge v11, v14, :cond_229

    .line 52
    new-instance v14, Landroidx/fragment/app/j0$a;

    invoke-direct {v14}, Landroidx/fragment/app/j0$a;-><init>()V

    add-int/lit8 v15, v11, 0x1

    .line 53
    aget v11, v13, v11

    iput v11, v14, Landroidx/fragment/app/j0$a;->a:I

    .line 54
    invoke-static {v5}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v11

    if-eqz v11, :cond_1d0

    .line 55
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "Instantiate "

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v13, " op #"

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v13, " base fragment #"

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v13, v9, Landroidx/fragment/app/b;->d:[I

    aget v13, v13, v15

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v6, v11}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    :cond_1d0
    iget-object v11, v9, Landroidx/fragment/app/b;->e:Ljava/util/ArrayList;

    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    if-eqz v11, :cond_1e3

    .line 57
    iget-object v3, v0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v3, v11}, Landroidx/fragment/app/i0;->d(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v3

    .line 58
    iput-object v3, v14, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    goto :goto_1e5

    .line 59
    :cond_1e3
    iput-object v3, v14, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    .line 60
    :goto_1e5
    invoke-static {}, Landroidx/lifecycle/d$c;->values()[Landroidx/lifecycle/d$c;

    move-result-object v3

    iget-object v11, v9, Landroidx/fragment/app/b;->f:[I

    aget v11, v11, v12

    aget-object v3, v3, v11

    iput-object v3, v14, Landroidx/fragment/app/j0$a;->g:Landroidx/lifecycle/d$c;

    .line 61
    invoke-static {}, Landroidx/lifecycle/d$c;->values()[Landroidx/lifecycle/d$c;

    move-result-object v3

    iget-object v11, v9, Landroidx/fragment/app/b;->g:[I

    aget v11, v11, v12

    aget-object v3, v3, v11

    iput-object v3, v14, Landroidx/fragment/app/j0$a;->h:Landroidx/lifecycle/d$c;

    .line 62
    iget-object v3, v9, Landroidx/fragment/app/b;->d:[I

    add-int/lit8 v11, v15, 0x1

    aget v13, v3, v15

    iput v13, v14, Landroidx/fragment/app/j0$a;->c:I

    add-int/lit8 v15, v11, 0x1

    .line 63
    aget v11, v3, v11

    iput v11, v14, Landroidx/fragment/app/j0$a;->d:I

    add-int/lit8 v16, v15, 0x1

    .line 64
    aget v15, v3, v15

    iput v15, v14, Landroidx/fragment/app/j0$a;->e:I

    add-int/lit8 v17, v16, 0x1

    .line 65
    aget v3, v3, v16

    iput v3, v14, Landroidx/fragment/app/j0$a;->f:I

    .line 66
    iput v13, v10, Landroidx/fragment/app/j0;->b:I

    .line 67
    iput v11, v10, Landroidx/fragment/app/j0;->c:I

    .line 68
    iput v15, v10, Landroidx/fragment/app/j0;->d:I

    .line 69
    iput v3, v10, Landroidx/fragment/app/j0;->e:I

    .line 70
    invoke-virtual {v10, v14}, Landroidx/fragment/app/j0;->b(Landroidx/fragment/app/j0$a;)V

    add-int/lit8 v12, v12, 0x1

    const/4 v3, 0x0

    move/from16 v11, v17

    goto/16 :goto_192

    .line 71
    :cond_229
    iget v3, v9, Landroidx/fragment/app/b;->h:I

    iput v3, v10, Landroidx/fragment/app/j0;->f:I

    .line 72
    iget-object v3, v9, Landroidx/fragment/app/b;->i:Ljava/lang/String;

    iput-object v3, v10, Landroidx/fragment/app/j0;->i:Ljava/lang/String;

    .line 73
    iget v3, v9, Landroidx/fragment/app/b;->j:I

    iput v3, v10, Landroidx/fragment/app/a;->s:I

    .line 74
    iput-boolean v7, v10, Landroidx/fragment/app/j0;->g:Z

    .line 75
    iget v3, v9, Landroidx/fragment/app/b;->k:I

    iput v3, v10, Landroidx/fragment/app/j0;->j:I

    .line 76
    iget-object v3, v9, Landroidx/fragment/app/b;->l:Ljava/lang/CharSequence;

    iput-object v3, v10, Landroidx/fragment/app/j0;->k:Ljava/lang/CharSequence;

    .line 77
    iget v3, v9, Landroidx/fragment/app/b;->m:I

    iput v3, v10, Landroidx/fragment/app/j0;->l:I

    .line 78
    iget-object v3, v9, Landroidx/fragment/app/b;->n:Ljava/lang/CharSequence;

    iput-object v3, v10, Landroidx/fragment/app/j0;->m:Ljava/lang/CharSequence;

    .line 79
    iget-object v3, v9, Landroidx/fragment/app/b;->o:Ljava/util/ArrayList;

    iput-object v3, v10, Landroidx/fragment/app/j0;->n:Ljava/util/ArrayList;

    .line 80
    iget-object v3, v9, Landroidx/fragment/app/b;->p:Ljava/util/ArrayList;

    iput-object v3, v10, Landroidx/fragment/app/j0;->o:Ljava/util/ArrayList;

    .line 81
    iget-boolean v3, v9, Landroidx/fragment/app/b;->q:Z

    iput-boolean v3, v10, Landroidx/fragment/app/j0;->p:Z

    .line 82
    invoke-virtual {v10, v7}, Landroidx/fragment/app/a;->h(I)V

    .line 83
    invoke-static {v5}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v3

    if-eqz v3, :cond_292

    .line 84
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "restoreAllState: back stack #"

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, " (index "

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v9, v10, Landroidx/fragment/app/a;->s:I

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v6, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 85
    new-instance v3, Landroidx/fragment/app/w0;

    invoke-direct {v3, v6}, Landroidx/fragment/app/w0;-><init>(Ljava/lang/String;)V

    .line 86
    new-instance v9, Ljava/io/PrintWriter;

    invoke-direct {v9, v3}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    const-string v3, "  "

    .line 87
    invoke-virtual {v10, v3, v9, v8}, Landroidx/fragment/app/a;->j(Ljava/lang/String;Ljava/io/PrintWriter;Z)V

    .line 88
    invoke-virtual {v9}, Ljava/io/PrintWriter;->close()V

    .line 89
    :cond_292
    iget-object v3, v0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    const/4 v3, 0x0

    goto/16 :goto_181

    .line 90
    :cond_29c
    iput-object v3, v0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    .line 91
    :cond_29e
    iget-object v2, v0, Landroidx/fragment/app/b0;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    iget v3, v1, Landroidx/fragment/app/d0;->g:I

    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 92
    iget-object v2, v1, Landroidx/fragment/app/d0;->h:Ljava/lang/String;

    if-eqz v2, :cond_2b2

    .line 93
    invoke-virtual {v0, v2}, Landroidx/fragment/app/b0;->G(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v2

    iput-object v2, v0, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    .line 94
    invoke-virtual {v0, v2}, Landroidx/fragment/app/b0;->t(Landroidx/fragment/app/n;)V

    .line 95
    :cond_2b2
    iget-object v2, v1, Landroidx/fragment/app/d0;->i:Ljava/util/ArrayList;

    if-eqz v2, :cond_2db

    .line 96
    :goto_2b6
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v8, v3, :cond_2db

    .line 97
    iget-object v3, v1, Landroidx/fragment/app/d0;->j:Ljava/util/ArrayList;

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/os/Bundle;

    .line 98
    iget-object v4, v0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 99
    iget-object v4, v4, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    .line 100
    invoke-virtual {v4}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 101
    iget-object v4, v0, Landroidx/fragment/app/b0;->j:Ljava/util/Map;

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v8, v8, 0x1

    goto :goto_2b6

    .line 102
    :cond_2db
    new-instance v2, Ljava/util/ArrayDeque;

    iget-object v1, v1, Landroidx/fragment/app/d0;->k:Ljava/util/ArrayList;

    invoke-direct {v2, v1}, Ljava/util/ArrayDeque;-><init>(Ljava/util/Collection;)V

    iput-object v2, v0, Landroidx/fragment/app/b0;->z:Ljava/util/ArrayDeque;

    return-void
.end method

.method public a(Landroidx/fragment/app/n;)Landroidx/fragment/app/h0;
    .registers 5

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_1d

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "add: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    :cond_1d
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->h(Landroidx/fragment/app/n;)Landroidx/fragment/app/h0;

    move-result-object v0

    .line 3
    iput-object p0, p1, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    .line 4
    iget-object v1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v1, v0}, Landroidx/fragment/app/i0;->j(Landroidx/fragment/app/h0;)V

    .line 5
    iget-boolean v1, p1, Landroidx/fragment/app/n;->C:Z

    if-nez v1, :cond_43

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v1, p1}, Landroidx/fragment/app/i0;->a(Landroidx/fragment/app/n;)V

    const/4 v1, 0x0

    .line 7
    iput-boolean v1, p1, Landroidx/fragment/app/n;->o:Z

    .line 8
    iget-object v2, p1, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-nez v2, :cond_3a

    .line 9
    iput-boolean v1, p1, Landroidx/fragment/app/n;->L:Z

    .line 10
    :cond_3a
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->O(Landroidx/fragment/app/n;)Z

    move-result p1

    if-eqz p1, :cond_43

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Landroidx/fragment/app/b0;->A:Z

    :cond_43
    return-object v0
.end method

.method public a0()Landroid/os/Parcelable;
    .registers 12

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->f()Ljava/util/Set;

    move-result-object v0

    .line 2
    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_21

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/x0;

    .line 3
    iget-boolean v3, v1, Landroidx/fragment/app/x0;->e:Z

    if-eqz v3, :cond_a

    .line 4
    iput-boolean v2, v1, Landroidx/fragment/app/x0;->e:Z

    .line 5
    invoke-virtual {v1}, Landroidx/fragment/app/x0;->c()V

    goto :goto_a

    .line 6
    :cond_21
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->z()V

    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->C(Z)Z

    .line 8
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->B:Z

    .line 9
    iget-object v1, p0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 10
    iput-boolean v0, v1, Landroidx/fragment/app/e0;->g:Z

    .line 11
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    new-instance v1, Ljava/util/ArrayList;

    iget-object v3, v0, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    iget-object v0, v0, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4c
    :goto_4c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x2

    if-eqz v3, :cond_c9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/h0;

    if-eqz v3, :cond_4c

    .line 14
    iget-object v5, v3, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 15
    new-instance v6, Landroidx/fragment/app/g0;

    invoke-direct {v6, v5}, Landroidx/fragment/app/g0;-><init>(Landroidx/fragment/app/n;)V

    .line 16
    iget-object v7, v3, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    iget v8, v7, Landroidx/fragment/app/n;->d:I

    const/4 v9, -0x1

    if-le v8, v9, :cond_9b

    iget-object v8, v6, Landroidx/fragment/app/g0;->p:Landroid/os/Bundle;

    if-nez v8, :cond_9b

    .line 17
    invoke-virtual {v3}, Landroidx/fragment/app/h0;->o()Landroid/os/Bundle;

    move-result-object v7

    iput-object v7, v6, Landroidx/fragment/app/g0;->p:Landroid/os/Bundle;

    .line 18
    iget-object v8, v3, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    iget-object v8, v8, Landroidx/fragment/app/n;->k:Ljava/lang/String;

    if-eqz v8, :cond_9f

    if-nez v7, :cond_82

    .line 19
    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    iput-object v7, v6, Landroidx/fragment/app/g0;->p:Landroid/os/Bundle;

    .line 20
    :cond_82
    iget-object v7, v6, Landroidx/fragment/app/g0;->p:Landroid/os/Bundle;

    iget-object v8, v3, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    iget-object v8, v8, Landroidx/fragment/app/n;->k:Ljava/lang/String;

    const-string v9, "android:target_state"

    invoke-virtual {v7, v9, v8}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    iget-object v3, v3, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    iget v3, v3, Landroidx/fragment/app/n;->l:I

    if-eqz v3, :cond_9f

    .line 22
    iget-object v7, v6, Landroidx/fragment/app/g0;->p:Landroid/os/Bundle;

    const-string v8, "android:target_req_state"

    invoke-virtual {v7, v8, v3}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    goto :goto_9f

    .line 23
    :cond_9b
    iget-object v3, v7, Landroidx/fragment/app/n;->e:Landroid/os/Bundle;

    iput-object v3, v6, Landroidx/fragment/app/g0;->p:Landroid/os/Bundle;

    .line 24
    :cond_9f
    :goto_9f
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v3

    if-eqz v3, :cond_4c

    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Saved state of "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ": "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v6, Landroidx/fragment/app/g0;->p:Landroid/os/Bundle;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "FragmentManager"

    invoke-static {v4, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4c

    .line 27
    :cond_c9
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_de

    .line 28
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_dd

    const-string v0, "FragmentManager"

    const-string v1, "saveAllState: no fragments!"

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_dd
    return-object v3

    .line 29
    :cond_de
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 30
    iget-object v5, v0, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v5, Ljava/util/ArrayList;

    monitor-enter v5

    .line 31
    :try_start_e5
    iget-object v6, v0, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_f2

    .line 32
    monitor-exit v5

    move-object v6, v3

    goto :goto_140

    .line 33
    :cond_f2
    new-instance v6, Ljava/util/ArrayList;

    iget-object v7, v0, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v7, Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    iget-object v0, v0, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_107
    :goto_107
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_13f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/fragment/app/n;

    .line 35
    iget-object v8, v7, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v8

    if-eqz v8, :cond_107

    const-string v8, "FragmentManager"

    .line 37
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "saveAllState: adding fragment ("

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v10, v7, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "): "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v8, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_107

    .line 38
    :cond_13f
    monitor-exit v5
    :try_end_140
    .catchall {:try_start_e5 .. :try_end_140} :catchall_1c5

    .line 39
    :goto_140
    iget-object v0, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    if-eqz v0, :cond_18a

    .line 40
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_18a

    .line 41
    new-array v3, v0, [Landroidx/fragment/app/b;

    :goto_14c
    if-ge v2, v0, :cond_18a

    .line 42
    new-instance v5, Landroidx/fragment/app/b;

    iget-object v7, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/fragment/app/a;

    invoke-direct {v5, v7}, Landroidx/fragment/app/b;-><init>(Landroidx/fragment/app/a;)V

    aput-object v5, v3, v2

    .line 43
    invoke-static {v4}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v5

    if-eqz v5, :cond_187

    const-string v5, "FragmentManager"

    .line 44
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "saveAllState: adding back stack #"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v8, ": "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    .line 46
    invoke-static {v5, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_187
    add-int/lit8 v2, v2, 0x1

    goto :goto_14c

    .line 47
    :cond_18a
    new-instance v0, Landroidx/fragment/app/d0;

    invoke-direct {v0}, Landroidx/fragment/app/d0;-><init>()V

    .line 48
    iput-object v1, v0, Landroidx/fragment/app/d0;->d:Ljava/util/ArrayList;

    .line 49
    iput-object v6, v0, Landroidx/fragment/app/d0;->e:Ljava/util/ArrayList;

    .line 50
    iput-object v3, v0, Landroidx/fragment/app/d0;->f:[Landroidx/fragment/app/b;

    .line 51
    iget-object v1, p0, Landroidx/fragment/app/b0;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v1

    iput v1, v0, Landroidx/fragment/app/d0;->g:I

    .line 52
    iget-object v1, p0, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    if-eqz v1, :cond_1a5

    .line 53
    iget-object v1, v1, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    iput-object v1, v0, Landroidx/fragment/app/d0;->h:Ljava/lang/String;

    .line 54
    :cond_1a5
    iget-object v1, v0, Landroidx/fragment/app/d0;->i:Ljava/util/ArrayList;

    iget-object v2, p0, Landroidx/fragment/app/b0;->j:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 55
    iget-object v1, v0, Landroidx/fragment/app/d0;->j:Ljava/util/ArrayList;

    iget-object v2, p0, Landroidx/fragment/app/b0;->j:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 56
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Landroidx/fragment/app/b0;->z:Ljava/util/ArrayDeque;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Landroidx/fragment/app/d0;->k:Ljava/util/ArrayList;

    return-object v0

    :catchall_1c5
    move-exception v0

    .line 57
    :try_start_1c6
    monitor-exit v5
    :try_end_1c7
    .catchall {:try_start_1c6 .. :try_end_1c7} :catchall_1c5

    throw v0
.end method

.method public b(Landroidx/fragment/app/y;Landroidx/fragment/app/v;Landroidx/fragment/app/n;)V
    .registers 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SyntheticAccessor"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/y<",
            "*>;",
            "Landroidx/fragment/app/v;",
            "Landroidx/fragment/app/n;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-nez v0, :cond_13a

    .line 2
    iput-object p1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 3
    iput-object p2, p0, Landroidx/fragment/app/b0;->r:Landroidx/fragment/app/v;

    .line 4
    iput-object p3, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz p3, :cond_17

    .line 5
    new-instance p2, Landroidx/fragment/app/b0$h;

    invoke-direct {p2, p0, p3}, Landroidx/fragment/app/b0$h;-><init>(Landroidx/fragment/app/b0;Landroidx/fragment/app/n;)V

    .line 6
    iget-object v0, p0, Landroidx/fragment/app/b0;->o:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_23

    .line 7
    :cond_17
    instance-of p2, p1, Landroidx/fragment/app/f0;

    if-eqz p2, :cond_23

    .line 8
    move-object p2, p1

    check-cast p2, Landroidx/fragment/app/f0;

    .line 9
    iget-object v0, p0, Landroidx/fragment/app/b0;->o:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    :cond_23
    :goto_23
    iget-object p2, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz p2, :cond_2a

    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->j0()V

    .line 12
    :cond_2a
    instance-of p2, p1, Landroidx/activity/f;

    if-eqz p2, :cond_3f

    .line 13
    move-object p2, p1

    check-cast p2, Landroidx/activity/f;

    .line 14
    invoke-interface {p2}, Landroidx/activity/f;->d()Landroidx/activity/OnBackPressedDispatcher;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/b0;->g:Landroidx/activity/OnBackPressedDispatcher;

    if-eqz p3, :cond_3a

    move-object p2, p3

    .line 15
    :cond_3a
    iget-object v1, p0, Landroidx/fragment/app/b0;->h:Landroidx/activity/e;

    invoke-virtual {v0, p2, v1}, Landroidx/activity/OnBackPressedDispatcher;->a(Landroidx/lifecycle/g;Landroidx/activity/e;)V

    :cond_3f
    if-eqz p3, :cond_62

    .line 16
    iget-object p1, p3, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    .line 17
    iget-object p1, p1, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 18
    iget-object p2, p1, Landroidx/fragment/app/e0;->c:Ljava/util/HashMap;

    iget-object v0, p3, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/e0;

    if-nez p2, :cond_5f

    .line 19
    new-instance p2, Landroidx/fragment/app/e0;

    iget-boolean v0, p1, Landroidx/fragment/app/e0;->e:Z

    invoke-direct {p2, v0}, Landroidx/fragment/app/e0;-><init>(Z)V

    .line 20
    iget-object p1, p1, Landroidx/fragment/app/e0;->c:Ljava/util/HashMap;

    iget-object v0, p3, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {p1, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    :cond_5f
    iput-object p2, p0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    goto :goto_c5

    .line 22
    :cond_62
    instance-of p2, p1, Landroidx/lifecycle/t;

    if-eqz p2, :cond_bd

    .line 23
    check-cast p1, Landroidx/lifecycle/t;

    invoke-interface {p1}, Landroidx/lifecycle/t;->f()Landroidx/lifecycle/s;

    move-result-object p1

    .line 24
    sget-object p2, Landroidx/fragment/app/e0;->h:Landroidx/lifecycle/p;

    .line 25
    const-class v0, Landroidx/fragment/app/e0;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_b5

    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 27
    invoke-static {v2, v1}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 28
    iget-object v2, p1, Landroidx/lifecycle/s;->a:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/lifecycle/o;

    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_91

    .line 30
    instance-of p1, p2, Landroidx/lifecycle/r;

    if-eqz p1, :cond_b0

    .line 31
    check-cast p2, Landroidx/lifecycle/r;

    goto :goto_b0

    .line 32
    :cond_91
    instance-of v2, p2, Landroidx/lifecycle/q;

    if-eqz v2, :cond_9c

    .line 33
    check-cast p2, Landroidx/lifecycle/q;

    invoke-virtual {p2, v1, v0}, Landroidx/lifecycle/q;->b(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/o;

    move-result-object p2

    goto :goto_a2

    .line 34
    :cond_9c
    check-cast p2, Landroidx/fragment/app/e0$a;

    invoke-virtual {p2, v0}, Landroidx/fragment/app/e0$a;->a(Ljava/lang/Class;)Landroidx/lifecycle/o;

    move-result-object p2

    :goto_a2
    move-object v2, p2

    .line 35
    iget-object p1, p1, Landroidx/lifecycle/s;->a:Ljava/util/HashMap;

    invoke-virtual {p1, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/o;

    if-eqz p1, :cond_b0

    .line 36
    invoke-virtual {p1}, Landroidx/lifecycle/o;->a()V

    .line 37
    :cond_b0
    :goto_b0
    check-cast v2, Landroidx/fragment/app/e0;

    .line 38
    iput-object v2, p0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    goto :goto_c5

    .line 39
    :cond_b5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Local and anonymous classes can not be ViewModels"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 40
    :cond_bd
    new-instance p1, Landroidx/fragment/app/e0;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Landroidx/fragment/app/e0;-><init>(Z)V

    iput-object p1, p0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 41
    :goto_c5
    iget-object p1, p0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    invoke-virtual {p0}, Landroidx/fragment/app/b0;->R()Z

    move-result p2

    .line 42
    iput-boolean p2, p1, Landroidx/fragment/app/e0;->g:Z

    .line 43
    iget-object p1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    iget-object p2, p0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 44
    iput-object p2, p1, Landroidx/fragment/app/i0;->d:Ljava/lang/Object;

    .line 45
    iget-object p1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    instance-of p2, p1, Landroidx/activity/result/f;

    if-eqz p2, :cond_139

    .line 46
    check-cast p1, Landroidx/activity/result/f;

    .line 47
    invoke-interface {p1}, Landroidx/activity/result/f;->h()Landroidx/activity/result/e;

    move-result-object p1

    if-eqz p3, :cond_ef

    .line 48
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p3, p3, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    const-string v0, ":"

    invoke-static {p2, p3, v0}, Landroidx/activity/b;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_f1

    :cond_ef
    const-string p2, ""

    :goto_f1
    const-string p3, "FragmentManager:"

    .line 49
    invoke-static {p3, p2}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string p3, "StartActivityForResult"

    .line 50
    invoke-static {p2, p3}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    new-instance v0, Lc/c;

    invoke-direct {v0}, Lc/c;-><init>()V

    new-instance v1, Landroidx/fragment/app/b0$i;

    invoke-direct {v1, p0}, Landroidx/fragment/app/b0$i;-><init>(Landroidx/fragment/app/b0;)V

    invoke-virtual {p1, p3, v0, v1}, Landroidx/activity/result/e;->b(Ljava/lang/String;Lc/a;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    move-result-object p3

    iput-object p3, p0, Landroidx/fragment/app/b0;->w:Landroidx/activity/result/c;

    const-string p3, "StartIntentSenderForResult"

    .line 51
    invoke-static {p2, p3}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    new-instance v0, Landroidx/fragment/app/b0$j;

    invoke-direct {v0}, Landroidx/fragment/app/b0$j;-><init>()V

    new-instance v1, Landroidx/fragment/app/b0$a;

    invoke-direct {v1, p0}, Landroidx/fragment/app/b0$a;-><init>(Landroidx/fragment/app/b0;)V

    invoke-virtual {p1, p3, v0, v1}, Landroidx/activity/result/e;->b(Ljava/lang/String;Lc/a;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    move-result-object p3

    iput-object p3, p0, Landroidx/fragment/app/b0;->x:Landroidx/activity/result/c;

    const-string p3, "RequestPermissions"

    .line 52
    invoke-static {p2, p3}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    new-instance p3, Lc/b;

    invoke-direct {p3}, Lc/b;-><init>()V

    new-instance v0, Landroidx/fragment/app/b0$b;

    invoke-direct {v0, p0}, Landroidx/fragment/app/b0$b;-><init>(Landroidx/fragment/app/b0;)V

    invoke-virtual {p1, p2, p3, v0}, Landroidx/activity/result/e;->b(Ljava/lang/String;Lc/a;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/b0;->y:Landroidx/activity/result/c;

    :cond_139
    return-void

    .line 53
    :cond_13a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Already attached"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public b0()V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    monitor-enter v0

    .line 2
    :try_start_3
    iget-object v1, p0, Landroidx/fragment/app/b0;->I:Ljava/util/ArrayList;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_11

    .line 3
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_11

    move v1, v3

    goto :goto_12

    :cond_11
    move v1, v2

    .line 4
    :goto_12
    iget-object v4, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ne v4, v3, :cond_1b

    move v2, v3

    :cond_1b
    if-nez v1, :cond_1f

    if-eqz v2, :cond_34

    .line 5
    :cond_1f
    iget-object v1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 6
    iget-object v1, v1, Landroidx/fragment/app/y;->f:Landroid/os/Handler;

    .line 7
    iget-object v2, p0, Landroidx/fragment/app/b0;->K:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    iget-object v1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 9
    iget-object v1, v1, Landroidx/fragment/app/y;->f:Landroid/os/Handler;

    .line 10
    iget-object v2, p0, Landroidx/fragment/app/b0;->K:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->j0()V

    .line 12
    :cond_34
    monitor-exit v0

    return-void

    :catchall_36
    move-exception v1

    monitor-exit v0
    :try_end_38
    .catchall {:try_start_3 .. :try_end_38} :catchall_36

    throw v1
.end method

.method public c(Landroidx/fragment/app/n;)V
    .registers 6

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v1

    const-string v2, "FragmentManager"

    if-eqz v1, :cond_1d

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "attach: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    :cond_1d
    iget-boolean v1, p1, Landroidx/fragment/app/n;->C:Z

    if-eqz v1, :cond_50

    const/4 v1, 0x0

    .line 3
    iput-boolean v1, p1, Landroidx/fragment/app/n;->C:Z

    .line 4
    iget-boolean v1, p1, Landroidx/fragment/app/n;->n:Z

    if-nez v1, :cond_50

    .line 5
    iget-object v1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v1, p1}, Landroidx/fragment/app/i0;->a(Landroidx/fragment/app/n;)V

    .line 6
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_47

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "add from attach: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 7
    :cond_47
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->O(Landroidx/fragment/app/n;)Z

    move-result p1

    if-eqz p1, :cond_50

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Landroidx/fragment/app/b0;->A:Z

    :cond_50
    return-void
.end method

.method public c0(Landroidx/fragment/app/n;Z)V
    .registers 4

    .line 1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->J(Landroidx/fragment/app/n;)Landroid/view/ViewGroup;

    move-result-object p1

    if-eqz p1, :cond_11

    .line 2
    instance-of v0, p1, Landroidx/fragment/app/FragmentContainerView;

    if-eqz v0, :cond_11

    .line 3
    check-cast p1, Landroidx/fragment/app/FragmentContainerView;

    xor-int/lit8 p2, p2, 0x1

    invoke-virtual {p1, p2}, Landroidx/fragment/app/FragmentContainerView;->setDrawDisappearingViewsLast(Z)V

    :cond_11
    return-void
.end method

.method public final d(Landroidx/fragment/app/n;)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashSet;

    if-eqz v0, :cond_29

    .line 2
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le0/a;

    .line 3
    invoke-virtual {v2}, Le0/a;->a()V

    goto :goto_e

    .line 4
    :cond_1e
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 5
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->i(Landroidx/fragment/app/n;)V

    .line 6
    iget-object v0, p0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_29
    return-void
.end method

.method public d0(Landroidx/fragment/app/n;Landroidx/lifecycle/d$c;)V
    .registers 5

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->G(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/fragment/app/n;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_17

    iget-object v0, p1, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-eqz v0, :cond_14

    iget-object v0, p1, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-ne v0, p0, :cond_17

    .line 2
    :cond_14
    iput-object p2, p1, Landroidx/fragment/app/n;->P:Landroidx/lifecycle/d$c;

    return-void

    .line 3
    :cond_17
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Fragment "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not an active fragment of FragmentManager "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final e()V
    .registers 2

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->b:Z

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/b0;->G:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/b0;->F:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public e0(Landroidx/fragment/app/n;)V
    .registers 5

    if-eqz p1, :cond_36

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->G(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/fragment/app/n;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_17

    iget-object v0, p1, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-eqz v0, :cond_36

    iget-object v0, p1, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-ne v0, p0, :cond_17

    goto :goto_36

    .line 2
    :cond_17
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Fragment "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not an active fragment of FragmentManager "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_36
    :goto_36
    iget-object v0, p0, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    .line 4
    iput-object p1, p0, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    .line 5
    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->t(Landroidx/fragment/app/n;)V

    .line 6
    iget-object p1, p0, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->t(Landroidx/fragment/app/n;)V

    return-void
.end method

.method public final f()Ljava/util/Set;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/fragment/app/x0;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 2
    iget-object v1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v1}, Landroidx/fragment/app/i0;->f()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_11
    :goto_11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/h0;

    .line 3
    iget-object v2, v2, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 4
    iget-object v2, v2, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    if-eqz v2, :cond_11

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->L()Landroidx/fragment/app/y0;

    move-result-object v3

    .line 6
    invoke-static {v2, v3}, Landroidx/fragment/app/x0;->g(Landroid/view/ViewGroup;Landroidx/fragment/app/y0;)Landroidx/fragment/app/x0;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_2f
    return-object v0
.end method

.method public final f0(Landroidx/fragment/app/n;)V
    .registers 5

    .line 1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->J(Landroidx/fragment/app/n;)Landroid/view/ViewGroup;

    move-result-object v0

    if-eqz v0, :cond_34

    .line 2
    invoke-virtual {p1}, Landroidx/fragment/app/n;->n()I

    move-result v1

    invoke-virtual {p1}, Landroidx/fragment/app/n;->q()I

    move-result v2

    add-int/2addr v2, v1

    invoke-virtual {p1}, Landroidx/fragment/app/n;->w()I

    move-result v1

    add-int/2addr v1, v2

    invoke-virtual {p1}, Landroidx/fragment/app/n;->x()I

    move-result v2

    add-int/2addr v2, v1

    if-lez v2, :cond_34

    const v1, 0x7f090250

    .line 3
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_27

    .line 4
    invoke-virtual {v0, v1, p1}, Landroid/view/ViewGroup;->setTag(ILjava/lang/Object;)V

    .line 5
    :cond_27
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/n;

    .line 6
    invoke-virtual {p1}, Landroidx/fragment/app/n;->v()Z

    move-result p1

    invoke-virtual {v0, p1}, Landroidx/fragment/app/n;->o0(Z)V

    :cond_34
    return-void
.end method

.method public g(Landroidx/fragment/app/a;ZZZ)V
    .registers 14

    if-eqz p2, :cond_6

    .line 1
    invoke-virtual {p1, p4}, Landroidx/fragment/app/a;->l(Z)V

    goto :goto_9

    .line 2
    :cond_6
    invoke-virtual {p1}, Landroidx/fragment/app/a;->k()V

    .line 3
    :goto_9
    new-instance v2, Ljava/util/ArrayList;

    const/4 v8, 0x1

    invoke-direct {v2, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz p3, :cond_32

    .line 7
    iget p1, p0, Landroidx/fragment/app/b0;->p:I

    if-lt p1, v8, :cond_32

    .line 8
    iget-object p1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 9
    iget-object v0, p1, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    .line 10
    iget-object v1, p0, Landroidx/fragment/app/b0;->r:Landroidx/fragment/app/v;

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x1

    iget-object v7, p0, Landroidx/fragment/app/b0;->m:Landroidx/fragment/app/q0$a;

    invoke-static/range {v0 .. v7}, Landroidx/fragment/app/q0;->p(Landroid/content/Context;Landroidx/fragment/app/v;Ljava/util/ArrayList;Ljava/util/ArrayList;IIZLandroidx/fragment/app/q0$a;)V

    :cond_32
    if-eqz p4, :cond_39

    .line 11
    iget p1, p0, Landroidx/fragment/app/b0;->p:I

    invoke-virtual {p0, p1, v8}, Landroidx/fragment/app/b0;->S(IZ)V

    .line 12
    :cond_39
    iget-object p1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {p1}, Landroidx/fragment/app/i0;->g()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_45
    :goto_45
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_56

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/n;

    if-eqz p2, :cond_45

    .line 13
    iget-object p2, p2, Landroidx/fragment/app/n;->H:Landroid/view/View;

    goto :goto_45

    :cond_56
    return-void
.end method

.method public g0(Landroidx/fragment/app/n;)V
    .registers 4

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_1d

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "show: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    :cond_1d
    iget-boolean v0, p1, Landroidx/fragment/app/n;->B:Z

    if-eqz v0, :cond_2a

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p1, Landroidx/fragment/app/n;->B:Z

    .line 4
    iget-boolean v0, p1, Landroidx/fragment/app/n;->L:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p1, Landroidx/fragment/app/n;->L:Z

    :cond_2a
    return-void
.end method

.method public h(Landroidx/fragment/app/n;)Landroidx/fragment/app/h0;
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    iget-object v1, p1, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroidx/fragment/app/i0;->h(Ljava/lang/String;)Landroidx/fragment/app/h0;

    move-result-object v0

    if-eqz v0, :cond_b

    return-object v0

    .line 2
    :cond_b
    new-instance v0, Landroidx/fragment/app/h0;

    iget-object v1, p0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    iget-object v2, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-direct {v0, v1, v2, p1}, Landroidx/fragment/app/h0;-><init>(Landroidx/fragment/app/a0;Landroidx/fragment/app/i0;Landroidx/fragment/app/n;)V

    .line 3
    iget-object p1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 4
    iget-object p1, p1, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/fragment/app/h0;->m(Ljava/lang/ClassLoader;)V

    .line 6
    iget p1, p0, Landroidx/fragment/app/b0;->p:I

    .line 7
    iput p1, v0, Landroidx/fragment/app/h0;->e:I

    return-object v0
.end method

.method public final h0()V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->f()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_c
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/h0;

    .line 2
    iget-object v2, v1, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 3
    iget-boolean v3, v2, Landroidx/fragment/app/n;->I:Z

    if-eqz v3, :cond_c

    .line 4
    iget-boolean v3, p0, Landroidx/fragment/app/b0;->b:Z

    if-eqz v3, :cond_26

    const/4 v1, 0x1

    .line 5
    iput-boolean v1, p0, Landroidx/fragment/app/b0;->E:Z

    goto :goto_c

    :cond_26
    const/4 v3, 0x0

    .line 6
    iput-boolean v3, v2, Landroidx/fragment/app/n;->I:Z

    .line 7
    invoke-virtual {v1}, Landroidx/fragment/app/h0;->k()V

    goto :goto_c

    :cond_2d
    return-void
.end method

.method public final i(Landroidx/fragment/app/n;)V
    .registers 5

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/n;->a0()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/b0;->n:Landroidx/fragment/app/a0;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a0;->n(Landroidx/fragment/app/n;Z)V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p1, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    .line 4
    iput-object v0, p1, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 5
    iput-object v0, p1, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    .line 6
    iget-object v2, p1, Landroidx/fragment/app/n;->S:Landroidx/lifecycle/k;

    invoke-virtual {v2, v0}, Landroidx/lifecycle/k;->h(Ljava/lang/Object;)V

    .line 7
    iput-boolean v1, p1, Landroidx/fragment/app/n;->q:Z

    return-void
.end method

.method public final i0(Ljava/lang/RuntimeException;)V
    .registers 9

    .line 1
    invoke-virtual {p1}, Ljava/lang/RuntimeException;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "Activity state:"

    .line 2
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    new-instance v0, Landroidx/fragment/app/w0;

    invoke-direct {v0, v1}, Landroidx/fragment/app/w0;-><init>(Ljava/lang/String;)V

    .line 4
    new-instance v2, Ljava/io/PrintWriter;

    invoke-direct {v2, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 5
    iget-object v0, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    const-string v3, "Failed dumping state"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-string v6, "  "

    if-eqz v0, :cond_2d

    :try_start_22
    new-array v4, v4, [Ljava/lang/String;

    .line 6
    invoke-virtual {v0, v6, v5, v2, v4}, Landroidx/fragment/app/y;->i(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    :try_end_27
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_27} :catch_28

    goto :goto_37

    :catch_28
    move-exception v0

    .line 7
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_37

    :cond_2d
    :try_start_2d
    new-array v0, v4, [Ljava/lang/String;

    .line 8
    invoke-virtual {p0, v6, v5, v2, v0}, Landroidx/fragment/app/b0;->y(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    :try_end_32
    .catch Ljava/lang/Exception; {:try_start_2d .. :try_end_32} :catch_33

    goto :goto_37

    :catch_33
    move-exception v0

    .line 9
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 10
    :goto_37
    throw p1
.end method

.method public j(Landroidx/fragment/app/n;)V
    .registers 6

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v1

    const-string v2, "FragmentManager"

    if-eqz v1, :cond_1d

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "detach: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    :cond_1d
    iget-boolean v1, p1, Landroidx/fragment/app/n;->C:Z

    if-nez v1, :cond_52

    const/4 v1, 0x1

    .line 3
    iput-boolean v1, p1, Landroidx/fragment/app/n;->C:Z

    .line 4
    iget-boolean v3, p1, Landroidx/fragment/app/n;->n:Z

    if-eqz v3, :cond_52

    .line 5
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_42

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "remove from detach: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    :cond_42
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/i0;->l(Landroidx/fragment/app/n;)V

    .line 7
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->O(Landroidx/fragment/app/n;)Z

    move-result v0

    if-eqz v0, :cond_4f

    .line 8
    iput-boolean v1, p0, Landroidx/fragment/app/b0;->A:Z

    .line 9
    :cond_4f
    invoke-virtual {p0, p1}, Landroidx/fragment/app/b0;->f0(Landroidx/fragment/app/n;)V

    :cond_52
    return-void
.end method

.method public final j0()V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    monitor-enter v0

    .line 2
    :try_start_3
    iget-object v1, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_12

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/b0;->h:Landroidx/activity/e;

    .line 4
    iput-boolean v2, v1, Landroidx/activity/e;->a:Z

    .line 5
    monitor-exit v0

    return-void

    .line 6
    :cond_12
    monitor-exit v0
    :try_end_13
    .catchall {:try_start_3 .. :try_end_13} :catchall_2f

    .line 7
    iget-object v0, p0, Landroidx/fragment/app/b0;->h:Landroidx/activity/e;

    .line 8
    iget-object v1, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    const/4 v3, 0x0

    if-eqz v1, :cond_1f

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    goto :goto_20

    :cond_1f
    move v1, v3

    :goto_20
    if-lez v1, :cond_2b

    .line 9
    iget-object v1, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    .line 10
    invoke-virtual {p0, v1}, Landroidx/fragment/app/b0;->Q(Landroidx/fragment/app/n;)Z

    move-result v1

    if-eqz v1, :cond_2b

    goto :goto_2c

    :cond_2b
    move v2, v3

    .line 11
    :goto_2c
    iput-boolean v2, v0, Landroidx/activity/e;->a:Z

    return-void

    :catchall_2f
    move-exception v1

    .line 12
    :try_start_30
    monitor-exit v0
    :try_end_31
    .catchall {:try_start_30 .. :try_end_31} :catchall_2f

    throw v1
.end method

.method public k(Landroid/content/res/Configuration;)V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_21

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/n;

    if-eqz v1, :cond_a

    .line 2
    invoke-virtual {v1, p1}, Landroidx/fragment/app/n;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 3
    iget-object v1, v1, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v1, p1}, Landroidx/fragment/app/b0;->k(Landroid/content/res/Configuration;)V

    goto :goto_a

    :cond_21
    return-void
.end method

.method public l(Landroid/view/MenuItem;)Z
    .registers 7

    .line 1
    iget v0, p0, Landroidx/fragment/app/b0;->p:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ge v0, v1, :cond_7

    return v2

    .line 2
    :cond_7
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/n;

    if-eqz v3, :cond_11

    .line 3
    iget-boolean v4, v3, Landroidx/fragment/app/n;->B:Z

    if-nez v4, :cond_2a

    .line 4
    iget-object v3, v3, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v3, p1}, Landroidx/fragment/app/b0;->l(Landroid/view/MenuItem;)Z

    move-result v3

    goto :goto_2b

    :cond_2a
    move v3, v2

    :goto_2b
    if-eqz v3, :cond_11

    return v1

    :cond_2e
    return v2
.end method

.method public m()V
    .registers 3

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->B:Z

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->C:Z

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 4
    iput-boolean v0, v1, Landroidx/fragment/app/e0;->g:Z

    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->w(I)V

    return-void
.end method

.method public n(Landroid/view/Menu;Landroid/view/MenuInflater;)Z
    .registers 10

    .line 1
    iget v0, p0, Landroidx/fragment/app/b0;->p:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ge v0, v1, :cond_7

    return v2

    :cond_7
    const/4 v0, 0x0

    .line 2
    iget-object v3, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v3}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move v4, v2

    :cond_13
    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_42

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/fragment/app/n;

    if-eqz v5, :cond_13

    .line 3
    invoke-virtual {p0, v5}, Landroidx/fragment/app/b0;->P(Landroidx/fragment/app/n;)Z

    move-result v6

    if-eqz v6, :cond_13

    .line 4
    iget-boolean v6, v5, Landroidx/fragment/app/n;->B:Z

    if-nez v6, :cond_33

    .line 5
    iget-object v6, v5, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v6, p1, p2}, Landroidx/fragment/app/b0;->n(Landroid/view/Menu;Landroid/view/MenuInflater;)Z

    move-result v6

    or-int/2addr v6, v2

    goto :goto_34

    :cond_33
    move v6, v2

    :goto_34
    if-eqz v6, :cond_13

    if-nez v0, :cond_3d

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    :cond_3d
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v4, v1

    goto :goto_13

    .line 8
    :cond_42
    iget-object p1, p0, Landroidx/fragment/app/b0;->e:Ljava/util/ArrayList;

    if-eqz p1, :cond_64

    .line 9
    :goto_46
    iget-object p1, p0, Landroidx/fragment/app/b0;->e:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-ge v2, p1, :cond_64

    .line 10
    iget-object p1, p0, Landroidx/fragment/app/b0;->e:Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/n;

    if-eqz v0, :cond_5e

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_61

    .line 12
    :cond_5e
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_61
    add-int/lit8 v2, v2, 0x1

    goto :goto_46

    .line 13
    :cond_64
    iput-object v0, p0, Landroidx/fragment/app/b0;->e:Ljava/util/ArrayList;

    return v4
.end method

.method public o()V
    .registers 3

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->D:Z

    .line 2
    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->C(Z)Z

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->z()V

    const/4 v0, -0x1

    .line 4
    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->w(I)V

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 6
    iput-object v0, p0, Landroidx/fragment/app/b0;->r:Landroidx/fragment/app/v;

    .line 7
    iput-object v0, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    .line 8
    iget-object v1, p0, Landroidx/fragment/app/b0;->g:Landroidx/activity/OnBackPressedDispatcher;

    if-eqz v1, :cond_1f

    .line 9
    iget-object v1, p0, Landroidx/fragment/app/b0;->h:Landroidx/activity/e;

    invoke-virtual {v1}, Landroidx/activity/e;->b()V

    .line 10
    iput-object v0, p0, Landroidx/fragment/app/b0;->g:Landroidx/activity/OnBackPressedDispatcher;

    .line 11
    :cond_1f
    iget-object v0, p0, Landroidx/fragment/app/b0;->w:Landroidx/activity/result/c;

    if-eqz v0, :cond_30

    .line 12
    invoke-virtual {v0}, Landroidx/activity/result/c;->a()V

    .line 13
    iget-object v0, p0, Landroidx/fragment/app/b0;->x:Landroidx/activity/result/c;

    invoke-virtual {v0}, Landroidx/activity/result/c;->a()V

    .line 14
    iget-object v0, p0, Landroidx/fragment/app/b0;->y:Landroidx/activity/result/c;

    invoke-virtual {v0}, Landroidx/activity/result/c;->a()V

    :cond_30
    return-void
.end method

.method public p()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/n;

    if-eqz v1, :cond_a

    .line 2
    invoke-virtual {v1}, Landroidx/fragment/app/n;->c0()V

    goto :goto_a

    :cond_1c
    return-void
.end method

.method public q(Z)V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/n;

    if-eqz v1, :cond_a

    .line 2
    iget-object v1, v1, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v1, p1}, Landroidx/fragment/app/b0;->q(Z)V

    goto :goto_a

    :cond_1e
    return-void
.end method

.method public r(Landroid/view/MenuItem;)Z
    .registers 7

    .line 1
    iget v0, p0, Landroidx/fragment/app/b0;->p:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ge v0, v1, :cond_7

    return v2

    .line 2
    :cond_7
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/n;

    if-eqz v3, :cond_11

    .line 3
    iget-boolean v4, v3, Landroidx/fragment/app/n;->B:Z

    if-nez v4, :cond_2a

    .line 4
    iget-object v3, v3, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v3, p1}, Landroidx/fragment/app/b0;->r(Landroid/view/MenuItem;)Z

    move-result v3

    goto :goto_2b

    :cond_2a
    move v3, v2

    :goto_2b
    if-eqz v3, :cond_11

    return v1

    :cond_2e
    return v2
.end method

.method public s(Landroid/view/Menu;)V
    .registers 5

    .line 1
    iget v0, p0, Landroidx/fragment/app/b0;->p:I

    const/4 v1, 0x1

    if-ge v0, v1, :cond_6

    return-void

    .line 2
    :cond_6
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_10
    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_28

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/n;

    if-eqz v1, :cond_10

    .line 3
    iget-boolean v2, v1, Landroidx/fragment/app/n;->B:Z

    if-nez v2, :cond_10

    .line 4
    iget-object v1, v1, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v1, p1}, Landroidx/fragment/app/b0;->s(Landroid/view/Menu;)V

    goto :goto_10

    :cond_28
    return-void
.end method

.method public final t(Landroidx/fragment/app/n;)V
    .registers 4

    if-eqz p1, :cond_31

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->G(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/fragment/app/n;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    .line 2
    iget-object v0, p1, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/b0;->Q(Landroidx/fragment/app/n;)Z

    move-result v0

    .line 3
    iget-object v1, p1, Landroidx/fragment/app/n;->m:Ljava/lang/Boolean;

    if-eqz v1, :cond_1e

    .line 4
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eq v1, v0, :cond_31

    .line 5
    :cond_1e
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, p1, Landroidx/fragment/app/n;->m:Ljava/lang/Boolean;

    .line 6
    invoke-virtual {p1, v0}, Landroidx/fragment/app/n;->T(Z)V

    .line 7
    iget-object p1, p1, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    .line 8
    invoke-virtual {p1}, Landroidx/fragment/app/b0;->j0()V

    .line 9
    iget-object v0, p1, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    invoke-virtual {p1, v0}, Landroidx/fragment/app/b0;->t(Landroidx/fragment/app/n;)V

    :cond_31
    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x80

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "FragmentManager{"

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " in "

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    iget-object v1, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    const-string v2, "}"

    const-string v3, "{"

    if-eqz v1, :cond_43

    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    iget-object v1, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_6b

    .line 11
    :cond_43
    iget-object v1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    if-eqz v1, :cond_66

    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    iget-object v1, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_6b

    :cond_66
    const-string v1, "null"

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_6b
    const-string v1, "}}"

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(Z)V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/n;

    if-eqz v1, :cond_a

    .line 2
    iget-object v1, v1, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v1, p1}, Landroidx/fragment/app/b0;->u(Z)V

    goto :goto_a

    :cond_1e
    return-void
.end method

.method public v(Landroid/view/Menu;)Z
    .registers 7

    .line 1
    iget v0, p0, Landroidx/fragment/app/b0;->p:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ge v0, v2, :cond_7

    return v1

    .line 2
    :cond_7
    iget-object v0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_11
    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/n;

    if-eqz v3, :cond_11

    .line 3
    invoke-virtual {p0, v3}, Landroidx/fragment/app/b0;->P(Landroidx/fragment/app/n;)Z

    move-result v4

    if-eqz v4, :cond_11

    invoke-virtual {v3, p1}, Landroidx/fragment/app/n;->d0(Landroid/view/Menu;)Z

    move-result v3

    if-eqz v3, :cond_11

    move v1, v2

    goto :goto_11

    :cond_2d
    return v1
.end method

.method public final w(I)V
    .registers 6

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 1
    :try_start_2
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->b:Z

    .line 2
    iget-object v2, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 3
    iget-object v2, v2, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_12
    :goto_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_23

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/h0;

    if-eqz v3, :cond_12

    .line 4
    iput p1, v3, Landroidx/fragment/app/h0;->e:I

    goto :goto_12

    .line 5
    :cond_23
    invoke-virtual {p0, p1, v1}, Landroidx/fragment/app/b0;->S(IZ)V

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->f()Ljava/util/Set;

    move-result-object p1

    .line 7
    check-cast p1, Ljava/util/HashSet;

    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_30
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_40

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/x0;

    .line 8
    invoke-virtual {v2}, Landroidx/fragment/app/x0;->e()V
    :try_end_3f
    .catchall {:try_start_2 .. :try_end_3f} :catchall_46

    goto :goto_30

    .line 9
    :cond_40
    iput-boolean v1, p0, Landroidx/fragment/app/b0;->b:Z

    .line 10
    invoke-virtual {p0, v0}, Landroidx/fragment/app/b0;->C(Z)Z

    return-void

    :catchall_46
    move-exception p1

    .line 11
    iput-boolean v1, p0, Landroidx/fragment/app/b0;->b:Z

    .line 12
    throw p1
.end method

.method public final x()V
    .registers 2

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/b0;->E:Z

    if-eqz v0, :cond_a

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/b0;->E:Z

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->h0()V

    :cond_a
    return-void
.end method

.method public y(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .registers 13

    const-string v0, "    "

    .line 1
    invoke-static {p1, v0}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "    "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 4
    iget-object v3, v1, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->isEmpty()Z

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_274

    .line 5
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v3, "Active Fragments:"

    .line 6
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 7
    iget-object v3, v1, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_274

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/fragment/app/h0;

    .line 8
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    if-eqz v5, :cond_26d

    .line 9
    iget-object v5, v5, Landroidx/fragment/app/h0;->c:Landroidx/fragment/app/n;

    .line 10
    invoke-virtual {p3, v5}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 11
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mFragmentId=#"

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 13
    iget v6, v5, Landroidx/fragment/app/n;->y:I

    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, " mContainerId=#"

    .line 14
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 15
    iget v6, v5, Landroidx/fragment/app/n;->z:I

    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, " mTag="

    .line 16
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object v6, v5, Landroidx/fragment/app/n;->A:Ljava/lang/String;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 17
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mState="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget v6, v5, Landroidx/fragment/app/n;->d:I

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(I)V

    const-string v6, " mWho="

    .line 18
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object v6, v5, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, " mBackStackNesting="

    .line 19
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget v6, v5, Landroidx/fragment/app/n;->t:I

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(I)V

    .line 20
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mAdded="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->n:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Z)V

    const-string v6, " mRemoving="

    .line 21
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->o:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Z)V

    const-string v6, " mFromLayout="

    .line 22
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->p:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Z)V

    const-string v6, " mInLayout="

    .line 23
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->q:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Z)V

    .line 24
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mHidden="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->B:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Z)V

    const-string v6, " mDetached="

    .line 25
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->C:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Z)V

    const-string v6, " mMenuVisible="

    .line 26
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->E:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Z)V

    const-string v6, " mHasMenu="

    .line 27
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->println(Z)V

    .line 28
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mRetainInstance="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->D:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Z)V

    const-string v6, " mUserVisibleHint="

    .line 29
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean v6, v5, Landroidx/fragment/app/n;->J:Z

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Z)V

    .line 30
    iget-object v6, v5, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v6, :cond_11a

    .line 31
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mFragmentManager="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 32
    iget-object v6, v5, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 33
    :cond_11a
    iget-object v6, v5, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-eqz v6, :cond_12b

    .line 34
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mHost="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 35
    iget-object v6, v5, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 36
    :cond_12b
    iget-object v6, v5, Landroidx/fragment/app/n;->x:Landroidx/fragment/app/n;

    if-eqz v6, :cond_13c

    .line 37
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mParentFragment="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 38
    iget-object v6, v5, Landroidx/fragment/app/n;->x:Landroidx/fragment/app/n;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 39
    :cond_13c
    iget-object v6, v5, Landroidx/fragment/app/n;->i:Landroid/os/Bundle;

    if-eqz v6, :cond_14d

    .line 40
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mArguments="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object v6, v5, Landroidx/fragment/app/n;->i:Landroid/os/Bundle;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 41
    :cond_14d
    iget-object v6, v5, Landroidx/fragment/app/n;->e:Landroid/os/Bundle;

    if-eqz v6, :cond_15e

    .line 42
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mSavedFragmentState="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 43
    iget-object v6, v5, Landroidx/fragment/app/n;->e:Landroid/os/Bundle;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 44
    :cond_15e
    iget-object v6, v5, Landroidx/fragment/app/n;->f:Landroid/util/SparseArray;

    if-eqz v6, :cond_16f

    .line 45
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mSavedViewState="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 46
    iget-object v6, v5, Landroidx/fragment/app/n;->f:Landroid/util/SparseArray;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 47
    :cond_16f
    iget-object v6, v5, Landroidx/fragment/app/n;->g:Landroid/os/Bundle;

    if-eqz v6, :cond_180

    .line 48
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mSavedViewRegistryState="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 49
    iget-object v6, v5, Landroidx/fragment/app/n;->g:Landroid/os/Bundle;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 50
    :cond_180
    invoke-virtual {v5}, Landroidx/fragment/app/n;->F()Landroidx/fragment/app/n;

    move-result-object v6

    if-eqz v6, :cond_19b

    .line 51
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v7, "mTarget="

    invoke-virtual {p3, v7}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/Object;)V

    const-string v6, " mTargetRequestCode="

    .line 52
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 53
    iget v6, v5, Landroidx/fragment/app/n;->l:I

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(I)V

    .line 54
    :cond_19b
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mPopDirection="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/fragment/app/n;->v()Z

    move-result v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Z)V

    .line 55
    invoke-virtual {v5}, Landroidx/fragment/app/n;->n()I

    move-result v6

    if-eqz v6, :cond_1bf

    .line 56
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "getEnterAnim="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/fragment/app/n;->n()I

    move-result v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(I)V

    .line 57
    :cond_1bf
    invoke-virtual {v5}, Landroidx/fragment/app/n;->q()I

    move-result v6

    if-eqz v6, :cond_1d4

    .line 58
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "getExitAnim="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/fragment/app/n;->q()I

    move-result v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(I)V

    .line 59
    :cond_1d4
    invoke-virtual {v5}, Landroidx/fragment/app/n;->w()I

    move-result v6

    if-eqz v6, :cond_1e9

    .line 60
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "getPopEnterAnim="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 61
    invoke-virtual {v5}, Landroidx/fragment/app/n;->w()I

    move-result v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(I)V

    .line 62
    :cond_1e9
    invoke-virtual {v5}, Landroidx/fragment/app/n;->x()I

    move-result v6

    if-eqz v6, :cond_1fe

    .line 63
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "getPopExitAnim="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/fragment/app/n;->x()I

    move-result v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(I)V

    .line 64
    :cond_1fe
    iget-object v6, v5, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    if-eqz v6, :cond_20f

    .line 65
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mContainer="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object v6, v5, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 66
    :cond_20f
    iget-object v6, v5, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-eqz v6, :cond_220

    .line 67
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mView="

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object v6, v5, Landroidx/fragment/app/n;->H:Landroid/view/View;

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 68
    :cond_220
    invoke-virtual {v5}, Landroidx/fragment/app/n;->k()Landroid/view/View;

    move-result-object v6

    if-eqz v6, :cond_235

    .line 69
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v6, "mAnimatingAway="

    .line 70
    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 71
    invoke-virtual {v5}, Landroidx/fragment/app/n;->k()Landroid/view/View;

    move-result-object v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 72
    :cond_235
    invoke-virtual {v5}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v6

    if-eqz v6, :cond_242

    .line 73
    invoke-static {v5}, Lv0/a;->b(Landroidx/lifecycle/g;)Lv0/a;

    move-result-object v6

    invoke-virtual {v6, v2, p2, p3, p4}, Lv0/a;->a(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 74
    :cond_242
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 75
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Child "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, v5, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, ":"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p3, v6}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 76
    iget-object v5, v5, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    const-string v6, "  "

    invoke-static {v2, v6}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6, p2, p3, p4}, Landroidx/fragment/app/b0;->y(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    goto/16 :goto_3b

    :cond_26d
    const-string v5, "null"

    .line 77
    invoke-virtual {p3, v5}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    goto/16 :goto_3b

    .line 78
    :cond_274
    iget-object p2, v1, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast p2, Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_2ad

    .line 79
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p4, "Added Fragments:"

    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    move p4, v4

    :goto_287
    if-ge p4, p2, :cond_2ad

    .line 80
    iget-object v2, v1, Landroidx/fragment/app/i0;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/n;

    .line 81
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v3, "  #"

    .line 82
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 83
    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->print(I)V

    const-string v3, ": "

    .line 84
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 85
    invoke-virtual {v2}, Landroidx/fragment/app/n;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    add-int/lit8 p4, p4, 0x1

    goto :goto_287

    .line 86
    :cond_2ad
    iget-object p2, p0, Landroidx/fragment/app/b0;->e:Ljava/util/ArrayList;

    if-eqz p2, :cond_2e4

    .line 87
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_2e4

    .line 88
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p4, "Fragments Created Menus:"

    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    move p4, v4

    :goto_2c0
    if-ge p4, p2, :cond_2e4

    .line 89
    iget-object v1, p0, Landroidx/fragment/app/b0;->e:Ljava/util/ArrayList;

    invoke-virtual {v1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/n;

    .line 90
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v2, "  #"

    .line 91
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 92
    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->print(I)V

    const-string v2, ": "

    .line 93
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 94
    invoke-virtual {v1}, Landroidx/fragment/app/n;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    add-int/lit8 p4, p4, 0x1

    goto :goto_2c0

    .line 95
    :cond_2e4
    iget-object p2, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    if-eqz p2, :cond_31f

    .line 96
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_31f

    .line 97
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p4, "Back Stack:"

    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    move p4, v4

    :goto_2f7
    if-ge p4, p2, :cond_31f

    .line 98
    iget-object v1, p0, Landroidx/fragment/app/b0;->d:Ljava/util/ArrayList;

    invoke-virtual {v1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/a;

    .line 99
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v2, "  #"

    .line 100
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 101
    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->print(I)V

    const-string v2, ": "

    .line 102
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 103
    invoke-virtual {v1}, Landroidx/fragment/app/a;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    const/4 v2, 0x1

    .line 104
    invoke-virtual {v1, v0, p3, v2}, Landroidx/fragment/app/a;->j(Ljava/lang/String;Ljava/io/PrintWriter;Z)V

    add-int/lit8 p4, p4, 0x1

    goto :goto_2f7

    .line 105
    :cond_31f
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 106
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "Back Stack Index: "

    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p4, p0, Landroidx/fragment/app/b0;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p4

    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 107
    iget-object p2, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    monitor-enter p2

    .line 108
    :try_start_33f
    iget-object p4, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    move-result p4

    if-lez p4, :cond_36f

    .line 109
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v0, "Pending Actions:"

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    :goto_34f
    if-ge v4, p4, :cond_36f

    .line 110
    iget-object v0, p0, Landroidx/fragment/app/b0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/b0$m;

    .line 111
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v1, "  #"

    .line 112
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 113
    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->print(I)V

    const-string v1, ": "

    .line 114
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 115
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_34f

    .line 116
    :cond_36f
    monitor-exit p2
    :try_end_370
    .catchall {:try_start_33f .. :try_end_370} :catchall_3e0

    .line 117
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "FragmentManager misc state:"

    .line 118
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 119
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "  mHost="

    .line 120
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 121
    iget-object p2, p0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 122
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "  mContainer="

    .line 123
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 124
    iget-object p2, p0, Landroidx/fragment/app/b0;->r:Landroidx/fragment/app/v;

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 125
    iget-object p2, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    if-eqz p2, :cond_3a3

    .line 126
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "  mParent="

    .line 127
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 128
    iget-object p2, p0, Landroidx/fragment/app/b0;->s:Landroidx/fragment/app/n;

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 129
    :cond_3a3
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "  mCurState="

    .line 130
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 131
    iget p2, p0, Landroidx/fragment/app/b0;->p:I

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(I)V

    const-string p2, " mStateSaved="

    .line 132
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 133
    iget-boolean p2, p0, Landroidx/fragment/app/b0;->B:Z

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    const-string p2, " mStopped="

    .line 134
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 135
    iget-boolean p2, p0, Landroidx/fragment/app/b0;->C:Z

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    const-string p2, " mDestroyed="

    .line 136
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 137
    iget-boolean p2, p0, Landroidx/fragment/app/b0;->D:Z

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Z)V

    .line 138
    iget-boolean p2, p0, Landroidx/fragment/app/b0;->A:Z

    if-eqz p2, :cond_3df

    .line 139
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p1, "  mNeedMenuInvalidate="

    .line 140
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 141
    iget-boolean p1, p0, Landroidx/fragment/app/b0;->A:Z

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->println(Z)V

    :cond_3df
    return-void

    :catchall_3e0
    move-exception p1

    .line 142
    :try_start_3e1
    monitor-exit p2
    :try_end_3e2
    .catchall {:try_start_3e1 .. :try_end_3e2} :catchall_3e0

    throw p1
.end method

.method public final z()V
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/b0;->f()Ljava/util/Set;

    move-result-object v0

    .line 2
    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/x0;

    .line 3
    invoke-virtual {v1}, Landroidx/fragment/app/x0;->e()V

    goto :goto_a

    :cond_1a
    return-void
.end method

###### Class androidx.fragment.app.b0.a (androidx.fragment.app.b0$a)
.class public Landroidx/fragment/app/b0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/activity/result/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/b0;->b(Landroidx/fragment/app/y;Landroidx/fragment/app/v;Landroidx/fragment/app/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/activity/result/b<",
        "Landroidx/activity/result/a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/b0$a;->a:Landroidx/fragment/app/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .registers 6

    .line 1
    check-cast p1, Landroidx/activity/result/a;

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/b0$a;->a:Landroidx/fragment/app/b0;

    iget-object v0, v0, Landroidx/fragment/app/b0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/b0$l;

    const-string v1, "FragmentManager"

    if-nez v0, :cond_25

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "No IntentSenders were started for "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4f

    .line 4
    :cond_25
    iget-object v2, v0, Landroidx/fragment/app/b0$l;->d:Ljava/lang/String;

    .line 5
    iget v0, v0, Landroidx/fragment/app/b0$l;->e:I

    .line 6
    iget-object v3, p0, Landroidx/fragment/app/b0$a;->a:Landroidx/fragment/app/b0;

    .line 7
    iget-object v3, v3, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 8
    invoke-virtual {v3, v2}, Landroidx/fragment/app/i0;->e(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v3

    if-nez v3, :cond_48

    .line 9
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Intent Sender result delivered for unknown Fragment "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4f

    .line 10
    :cond_48
    iget v1, p1, Landroidx/activity/result/a;->d:I

    .line 11
    iget-object p1, p1, Landroidx/activity/result/a;->e:Landroid/content/Intent;

    .line 12
    invoke-virtual {v3, v0, v1, p1}, Landroidx/fragment/app/n;->K(IILandroid/content/Intent;)V

    :goto_4f
    return-void
.end method

###### Class androidx.fragment.app.b0.b (androidx.fragment.app.b0$b)
.class public Landroidx/fragment/app/b0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/activity/result/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/b0;->b(Landroidx/fragment/app/y;Landroidx/fragment/app/v;Landroidx/fragment/app/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/activity/result/b<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/lang/Boolean;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/b0$b;->a:Landroidx/fragment/app/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .registers 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SyntheticAccessor"
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/String;

    invoke-interface {v0, v2}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    new-array p1, p1, [I

    move v2, v1

    .line 5
    :goto_1f
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_39

    .line 6
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_33

    move v3, v1

    goto :goto_34

    :cond_33
    const/4 v3, -0x1

    .line 7
    :goto_34
    aput v3, p1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1f

    .line 8
    :cond_39
    iget-object p1, p0, Landroidx/fragment/app/b0$b;->a:Landroidx/fragment/app/b0;

    iget-object p1, p1, Landroidx/fragment/app/b0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/b0$l;

    const-string v0, "FragmentManager"

    if-nez p1, :cond_5c

    .line 9
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "No permissions were requested for "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_7c

    .line 10
    :cond_5c
    iget-object p1, p1, Landroidx/fragment/app/b0$l;->d:Ljava/lang/String;

    .line 11
    iget-object v1, p0, Landroidx/fragment/app/b0$b;->a:Landroidx/fragment/app/b0;

    .line 12
    iget-object v1, v1, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 13
    invoke-virtual {v1, p1}, Landroidx/fragment/app/i0;->e(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v1

    if-nez v1, :cond_7c

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Permission request result delivered for unknown Fragment "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_7c
    :goto_7c
    return-void
.end method

###### Class androidx.fragment.app.b0.c (androidx.fragment.app.b0$c)
.class public Landroidx/fragment/app/b0$c;
.super Landroidx/activity/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic c:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;Z)V
    .registers 3

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/b0$c;->c:Landroidx/fragment/app/b0;

    invoke-direct {p0, p2}, Landroidx/activity/e;-><init>(Z)V

    return-void
.end method


# virtual methods
.method public a()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0$c;->c:Landroidx/fragment/app/b0;

    const/4 v1, 0x1

    .line 2
    invoke-virtual {v0, v1}, Landroidx/fragment/app/b0;->C(Z)Z

    .line 3
    iget-object v1, v0, Landroidx/fragment/app/b0;->h:Landroidx/activity/e;

    .line 4
    iget-boolean v1, v1, Landroidx/activity/e;->a:Z

    if-eqz v1, :cond_10

    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/b0;->V()Z

    goto :goto_15

    .line 6
    :cond_10
    iget-object v0, v0, Landroidx/fragment/app/b0;->g:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->b()V

    :goto_15
    return-void
.end method

###### Class androidx.fragment.app.b0.d (androidx.fragment.app.b0$d)
.class public Landroidx/fragment/app/b0$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/fragment/app/q0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/b0$d;->a:Landroidx/fragment/app/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/fragment/app/n;Le0/a;)V
    .registers 5

    .line 1
    monitor-enter p2

    .line 2
    :try_start_1
    iget-boolean v0, p2, Le0/a;->a:Z

    monitor-exit p2
    :try_end_4
    .catchall {:try_start_1 .. :try_end_4} :catchall_31

    if-nez v0, :cond_30

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/b0$d;->a:Landroidx/fragment/app/b0;

    .line 4
    iget-object v1, v0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/HashSet;

    if-eqz v1, :cond_30

    .line 5
    invoke-virtual {v1, p2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_30

    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_30

    .line 6
    iget-object p2, v0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    iget p2, p1, Landroidx/fragment/app/n;->d:I

    const/4 v1, 0x5

    if-ge p2, v1, :cond_30

    .line 8
    invoke-virtual {v0, p1}, Landroidx/fragment/app/b0;->i(Landroidx/fragment/app/n;)V

    .line 9
    iget p2, v0, Landroidx/fragment/app/b0;->p:I

    invoke-virtual {v0, p1, p2}, Landroidx/fragment/app/b0;->T(Landroidx/fragment/app/n;I)V

    :cond_30
    return-void

    :catchall_31
    move-exception p1

    .line 10
    :try_start_32
    monitor-exit p2
    :try_end_33
    .catchall {:try_start_32 .. :try_end_33} :catchall_31

    throw p1
.end method

.method public b(Landroidx/fragment/app/n;Le0/a;)V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0$d;->a:Landroidx/fragment/app/b0;

    .line 2
    iget-object v1, v0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_14

    .line 3
    iget-object v1, v0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    :cond_14
    iget-object v0, v0, Landroidx/fragment/app/b0;->l:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/HashSet;

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void
.end method

###### Class androidx.fragment.app.b0.e (androidx.fragment.app.b0$e)
.class public Landroidx/fragment/app/b0$e;
.super Landroidx/fragment/app/x;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/b0$e;->b:Landroidx/fragment/app/b0;

    invoke-direct {p0}, Landroidx/fragment/app/x;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroidx/fragment/app/n;
    .registers 7

    .line 1
    iget-object p1, p0, Landroidx/fragment/app/b0$e;->b:Landroidx/fragment/app/b0;

    .line 2
    iget-object p1, p1, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    .line 3
    iget-object v0, p1, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    sget-object p1, Landroidx/fragment/app/n;->W:Ljava/lang/Object;

    const-string p1, ": make sure class name exists, is public, and has an empty constructor that is public"

    const-string v1, "Unable to instantiate fragment "

    .line 6
    :try_start_f
    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    .line 7
    invoke-static {v0, p2}, Landroidx/fragment/app/x;->c(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    .line 8
    invoke-virtual {v0, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/n;
    :try_end_26
    .catch Ljava/lang/InstantiationException; {:try_start_f .. :try_end_26} :catch_4c
    .catch Ljava/lang/IllegalAccessException; {:try_start_f .. :try_end_26} :catch_41
    .catch Ljava/lang/NoSuchMethodException; {:try_start_f .. :try_end_26} :catch_34
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_f .. :try_end_26} :catch_27

    return-object v0

    :catch_27
    move-exception p1

    .line 9
    new-instance v0, Landroidx/fragment/app/n$c;

    const-string v2, ": calling Fragment constructor caused an exception"

    invoke-static {v1, p2, v2}, Lb0/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2, p1}, Landroidx/fragment/app/n$c;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw v0

    :catch_34
    move-exception p1

    .line 10
    new-instance v0, Landroidx/fragment/app/n$c;

    const-string v2, ": could not find Fragment constructor"

    invoke-static {v1, p2, v2}, Lb0/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2, p1}, Landroidx/fragment/app/n$c;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw v0

    :catch_41
    move-exception v0

    .line 11
    new-instance v2, Landroidx/fragment/app/n$c;

    invoke-static {v1, p2, p1}, Lb0/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1, v0}, Landroidx/fragment/app/n$c;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw v2

    :catch_4c
    move-exception v0

    .line 12
    new-instance v2, Landroidx/fragment/app/n$c;

    invoke-static {v1, p2, p1}, Lb0/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1, v0}, Landroidx/fragment/app/n$c;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw v2
.end method

###### Class androidx.fragment.app.b0.f (androidx.fragment.app.b0$f)
.class public Landroidx/fragment/app/b0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/fragment/app/y0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class androidx.fragment.app.b0.g (androidx.fragment.app.b0$g)
.class public Landroidx/fragment/app/b0$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/b0$g;->d:Landroidx/fragment/app/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0$g;->d:Landroidx/fragment/app/b0;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/fragment/app/b0;->C(Z)Z

    return-void
.end method

###### Class androidx.fragment.app.b0.h (androidx.fragment.app.b0$h)
.class public Landroidx/fragment/app/b0$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/fragment/app/f0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/b0;->b(Landroidx/fragment/app/y;Landroidx/fragment/app/v;Landroidx/fragment/app/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroidx/fragment/app/n;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;Landroidx/fragment/app/n;)V
    .registers 3

    .line 1
    iput-object p2, p0, Landroidx/fragment/app/b0$h;->d:Landroidx/fragment/app/n;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Landroidx/fragment/app/b0;Landroidx/fragment/app/n;)V
    .registers 3

    .line 1
    iget-object p1, p0, Landroidx/fragment/app/b0$h;->d:Landroidx/fragment/app/n;

    invoke-virtual {p1, p2}, Landroidx/fragment/app/n;->M(Landroidx/fragment/app/n;)V

    return-void
.end method

###### Class androidx.fragment.app.b0.i (androidx.fragment.app.b0$i)
.class public Landroidx/fragment/app/b0$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/activity/result/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/b0;->b(Landroidx/fragment/app/y;Landroidx/fragment/app/v;Landroidx/fragment/app/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/activity/result/b<",
        "Landroidx/activity/result/a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/b0$i;->a:Landroidx/fragment/app/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .registers 6

    .line 1
    check-cast p1, Landroidx/activity/result/a;

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/b0$i;->a:Landroidx/fragment/app/b0;

    iget-object v0, v0, Landroidx/fragment/app/b0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/b0$l;

    const-string v1, "FragmentManager"

    if-nez v0, :cond_25

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "No Activities were started for result for "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4f

    .line 4
    :cond_25
    iget-object v2, v0, Landroidx/fragment/app/b0$l;->d:Ljava/lang/String;

    .line 5
    iget v0, v0, Landroidx/fragment/app/b0$l;->e:I

    .line 6
    iget-object v3, p0, Landroidx/fragment/app/b0$i;->a:Landroidx/fragment/app/b0;

    .line 7
    iget-object v3, v3, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    .line 8
    invoke-virtual {v3, v2}, Landroidx/fragment/app/i0;->e(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v3

    if-nez v3, :cond_48

    .line 9
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Activity result delivered for unknown Fragment "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4f

    .line 10
    :cond_48
    iget v1, p1, Landroidx/activity/result/a;->d:I

    .line 11
    iget-object p1, p1, Landroidx/activity/result/a;->e:Landroid/content/Intent;

    .line 12
    invoke-virtual {v3, v0, v1, p1}, Landroidx/fragment/app/n;->K(IILandroid/content/Intent;)V

    :goto_4f
    return-void
.end method

###### Class androidx.fragment.app.b0.j (androidx.fragment.app.b0$j)
.class public Landroidx/fragment/app/b0$j;
.super Lc/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "j"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/a<",
        "Landroidx/activity/result/g;",
        "Landroidx/activity/result/a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Lc/a;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent;
    .registers 7

    .line 1
    check-cast p2, Landroidx/activity/result/g;

    .line 2
    new-instance p1, Landroid/content/Intent;

    const-string v0, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 3
    iget-object v0, p2, Landroidx/activity/result/g;->e:Landroid/content/Intent;

    if-eqz v0, :cond_31

    const-string v1, "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"

    .line 4
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    if-eqz v2, :cond_31

    .line 5
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    const/4 v1, 0x0

    const-string v2, "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE"

    .line 7
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_31

    .line 8
    iget-object v0, p2, Landroidx/activity/result/g;->d:Landroid/content/IntentSender;

    const/4 v1, 0x0

    .line 9
    iget v2, p2, Landroidx/activity/result/g;->g:I

    .line 10
    iget p2, p2, Landroidx/activity/result/g;->f:I

    .line 11
    new-instance v3, Landroidx/activity/result/g;

    invoke-direct {v3, v0, v1, p2, v2}, Landroidx/activity/result/g;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    move-object p2, v3

    :cond_31
    const-string v0, "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST"

    .line 12
    invoke-virtual {p1, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    const/4 p2, 0x2

    .line 13
    invoke-static {p2}, Landroidx/fragment/app/b0;->N(I)Z

    move-result p2

    if-eqz p2, :cond_53

    .line 14
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "CreateIntent created the following intent: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "FragmentManager"

    invoke-static {v0, p2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_53
    return-object p1
.end method

.method public c(ILandroid/content/Intent;)Ljava/lang/Object;
    .registers 4

    .line 1
    new-instance v0, Landroidx/activity/result/a;

    invoke-direct {v0, p1, p2}, Landroidx/activity/result/a;-><init>(ILandroid/content/Intent;)V

    return-object v0
.end method

###### Class androidx.fragment.app.b0.k (androidx.fragment.app.b0$k)
.class public abstract Landroidx/fragment/app/b0$k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "k"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class androidx.fragment.app.b0.l (androidx.fragment.app.b0$l)
.class public Landroidx/fragment/app/b0$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "BanParcelableUsage"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "l"
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/fragment/app/b0$l;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public d:Ljava/lang/String;

.field public e:I


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Landroidx/fragment/app/b0$l$a;

    invoke-direct {v0}, Landroidx/fragment/app/b0$l$a;-><init>()V

    sput-object v0, Landroidx/fragment/app/b0$l;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .registers 3

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/b0$l;->d:Ljava/lang/String;

    .line 6
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    iput p1, p0, Landroidx/fragment/app/b0$l;->e:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/fragment/app/b0$l;->d:Ljava/lang/String;

    .line 3
    iput p2, p0, Landroidx/fragment/app/b0$l;->e:I

    return-void
.end method


# virtual methods
.method public describeContents()I
    .registers 2

    const/4 v0, 0x0

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .registers 3

    .line 1
    iget-object p2, p0, Landroidx/fragment/app/b0$l;->d:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 2
    iget p2, p0, Landroidx/fragment/app/b0$l;->e:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void
.end method

###### Class androidx.fragment.app.b0.l.a (androidx.fragment.app.b0$l$a)
.class public Landroidx/fragment/app/b0$l$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0$l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Landroidx/fragment/app/b0$l;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .registers 3

    .line 1
    new-instance v0, Landroidx/fragment/app/b0$l;

    invoke-direct {v0, p1}, Landroidx/fragment/app/b0$l;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public newArray(I)[Ljava/lang/Object;
    .registers 2

    .line 1
    new-array p1, p1, [Landroidx/fragment/app/b0$l;

    return-object p1
.end method

###### Class androidx.fragment.app.b0.m (androidx.fragment.app.b0$m)
.class public interface abstract Landroidx/fragment/app/b0$m;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "m"
.end annotation


# virtual methods
.method public abstract a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation
.end method

###### Class androidx.fragment.app.b0.n (androidx.fragment.app.b0$n)
.class public Landroidx/fragment/app/b0$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/fragment/app/b0$m;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:I

.field public final synthetic d:Landroidx/fragment/app/b0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/b0;Ljava/lang/String;II)V
    .registers 5

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/b0$n;->d:Landroidx/fragment/app/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Landroidx/fragment/app/b0$n;->a:Ljava/lang/String;

    .line 3
    iput p3, p0, Landroidx/fragment/app/b0$n;->b:I

    .line 4
    iput p4, p0, Landroidx/fragment/app/b0$n;->c:I

    return-void
.end method


# virtual methods
.method public a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/b0$n;->d:Landroidx/fragment/app/b0;

    iget-object v0, v0, Landroidx/fragment/app/b0;->t:Landroidx/fragment/app/n;

    if-eqz v0, :cond_1a

    iget v1, p0, Landroidx/fragment/app/b0$n;->b:I

    if-gez v1, :cond_1a

    iget-object v1, p0, Landroidx/fragment/app/b0$n;->a:Ljava/lang/String;

    if-nez v1, :cond_1a

    .line 2
    invoke-virtual {v0}, Landroidx/fragment/app/n;->l()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/b0;->V()Z

    move-result v0

    if-eqz v0, :cond_1a

    const/4 p1, 0x0

    return p1

    .line 4
    :cond_1a
    iget-object v0, p0, Landroidx/fragment/app/b0$n;->d:Landroidx/fragment/app/b0;

    iget-object v3, p0, Landroidx/fragment/app/b0$n;->a:Ljava/lang/String;

    iget v4, p0, Landroidx/fragment/app/b0$n;->b:I

    iget v5, p0, Landroidx/fragment/app/b0$n;->c:I

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v5}, Landroidx/fragment/app/b0;->W(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z

    move-result p1

    return p1
.end method

###### Class androidx.fragment.app.b0.o (androidx.fragment.app.b0$o)
.class public Landroidx/fragment/app/b0$o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/fragment/app/n$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "o"
.end annotation


# instance fields
.field public final a:Z

.field public final b:Landroidx/fragment/app/a;

.field public c:I


# virtual methods
.method public a()V
    .registers 6

    .line 1
    iget v0, p0, Landroidx/fragment/app/b0$o;->c:I

    const/4 v1, 0x1

    if-lez v0, :cond_7

    move v0, v1

    goto :goto_8

    :cond_7
    const/4 v0, 0x0

    .line 2
    :goto_8
    iget-object v2, p0, Landroidx/fragment/app/b0$o;->b:Landroidx/fragment/app/a;

    iget-object v2, v2, Landroidx/fragment/app/a;->q:Landroidx/fragment/app/b0;

    .line 3
    iget-object v2, v2, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {v2}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object v2

    .line 4
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_16
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_27

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/n;

    const/4 v4, 0x0

    .line 5
    invoke-virtual {v3, v4}, Landroidx/fragment/app/n;->n0(Landroidx/fragment/app/n$e;)V

    goto :goto_16

    .line 6
    :cond_27
    iget-object v2, p0, Landroidx/fragment/app/b0$o;->b:Landroidx/fragment/app/a;

    iget-object v3, v2, Landroidx/fragment/app/a;->q:Landroidx/fragment/app/b0;

    iget-boolean v4, p0, Landroidx/fragment/app/b0$o;->a:Z

    xor-int/2addr v0, v1

    invoke-virtual {v3, v2, v4, v0, v1}, Landroidx/fragment/app/b0;->g(Landroidx/fragment/app/a;ZZZ)V

    return-void
.end method
