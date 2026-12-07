###### Class y2.k (y2.k)
.class public abstract Ly2/k;
.super Ly2/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly2/k$a;,
        Ly2/k$b;
    }
.end annotation


# static fields
.field public static final h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field public volatile _delayed:Ljava/lang/Object;

.field public volatile _isCompleted:I

.field public volatile _queue:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .registers 3

    const-class v0, Ljava/lang/Object;

    const-class v1, Ly2/k;

    const-string v2, "_queue"

    invoke-static {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v2

    sput-object v2, Ly2/k;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const-string v2, "_delayed"

    invoke-static {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v0

    sput-object v0, Ly2/k;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ly2/l;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Ly2/k;->_queue:Ljava/lang/Object;

    .line 3
    iput-object v0, p0, Ly2/k;->_delayed:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Ly2/k;->_isCompleted:I

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Runnable;)V
    .registers 3

    .line 1
    invoke-virtual {p0, p1}, Ly2/k;->g(Ljava/lang/Runnable;)Z

    move-result v0

    if-eqz v0, :cond_14

    .line 2
    invoke-virtual {p0}, Ly2/l;->e()Ljava/lang/Thread;

    move-result-object p1

    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    if-eq v0, p1, :cond_19

    .line 4
    invoke-static {p1}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    goto :goto_19

    .line 5
    :cond_14
    sget-object v0, Ly2/g;->k:Ly2/g;

    invoke-virtual {v0, p1}, Ly2/k;->f(Ljava/lang/Runnable;)V

    :cond_19
    :goto_19
    return-void
.end method

.method public final g(Ljava/lang/Runnable;)Z
    .registers 7

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Ly2/k;->_queue:Ljava/lang/Object;

    .line 2
    iget v1, p0, Ly2/k;->_isCompleted:I

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    return v2

    :cond_8
    const/4 v1, 0x1

    if-nez v0, :cond_15

    .line 3
    sget-object v0, Ly2/k;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const/4 v2, 0x0

    invoke-virtual {v0, p0, v2, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return v1

    .line 4
    :cond_15
    instance-of v3, v0, La3/d;

    if-eqz v3, :cond_34

    .line 5
    move-object v3, v0

    check-cast v3, La3/d;

    invoke-virtual {v3, p1}, La3/d;->a(Ljava/lang/Object;)I

    move-result v4

    if-eqz v4, :cond_33

    if-eq v4, v1, :cond_29

    const/4 v0, 0x2

    if-eq v4, v0, :cond_28

    goto :goto_0

    :cond_28
    return v2

    .line 6
    :cond_29
    sget-object v1, Ly2/k;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v3}, La3/d;->d()La3/d;

    move-result-object v2

    invoke-virtual {v1, p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    goto :goto_0

    :cond_33
    return v1

    .line 7
    :cond_34
    sget-object v3, Ly2/m;->b:Le/o;

    if-ne v0, v3, :cond_39

    return v2

    .line 8
    :cond_39
    new-instance v2, La3/d;

    const/16 v3, 0x8

    invoke-direct {v2, v3, v1}, La3/d;-><init>(IZ)V

    .line 9
    move-object v3, v0

    check-cast v3, Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, La3/d;->a(Ljava/lang/Object;)I

    .line 10
    invoke-virtual {v2, p1}, La3/d;->a(Ljava/lang/Object;)I

    .line 11
    sget-object v3, Ly2/k;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v3, p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return v1
.end method

.method public h()Z
    .registers 5

    .line 1
    iget-object v0, p0, Ly2/j;->g:La3/a;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_f

    .line 2
    iget v3, v0, La3/a;->b:I

    iget v0, v0, La3/a;->c:I

    if-ne v3, v0, :cond_d

    goto :goto_f

    :cond_d
    move v0, v2

    goto :goto_10

    :cond_f
    :goto_f
    move v0, v1

    :goto_10
    if-nez v0, :cond_13

    return v2

    .line 3
    :cond_13
    iget-object v0, p0, Ly2/k;->_delayed:Ljava/lang/Object;

    check-cast v0, Ly2/k$b;

    if-eqz v0, :cond_23

    .line 4
    iget v0, v0, La3/g;->_size:I

    if-nez v0, :cond_1f

    move v0, v1

    goto :goto_20

    :cond_1f
    move v0, v2

    :goto_20
    if-nez v0, :cond_23

    return v2

    .line 5
    :cond_23
    iget-object v0, p0, Ly2/k;->_queue:Ljava/lang/Object;

    if-nez v0, :cond_28

    goto :goto_39

    .line 6
    :cond_28
    instance-of v3, v0, La3/d;

    if-eqz v3, :cond_33

    check-cast v0, La3/d;

    invoke-virtual {v0}, La3/d;->c()Z

    move-result v1

    goto :goto_39

    .line 7
    :cond_33
    sget-object v3, Ly2/m;->b:Le/o;

    if-ne v0, v3, :cond_38

    goto :goto_39

    :cond_38
    move v1, v2

    :goto_39
    return v1
.end method

.method public i()J
    .registers 12

    .line 1
    invoke-virtual {p0}, Ly2/j;->d()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_9

    return-wide v1

    .line 2
    :cond_9
    iget-object v0, p0, Ly2/k;->_delayed:Ljava/lang/Object;

    check-cast v0, Ly2/k$b;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-eqz v0, :cond_4f

    .line 3
    iget v6, v0, La3/g;->_size:I

    if-nez v6, :cond_18

    move v6, v3

    goto :goto_19

    :cond_18
    move v6, v5

    :goto_19
    if-nez v6, :cond_4f

    .line 4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    .line 5
    :goto_1f
    monitor-enter v0

    .line 6
    :try_start_20
    invoke-virtual {v0}, La3/g;->a()La3/h;

    move-result-object v8

    if-eqz v8, :cond_45

    .line 7
    check-cast v8, Ly2/k$a;

    .line 8
    iget-wide v9, v8, Ly2/k$a;->e:J

    sub-long v9, v6, v9

    cmp-long v9, v9, v1

    if-ltz v9, :cond_32

    move v9, v3

    goto :goto_33

    :cond_32
    move v9, v5

    :goto_33
    if-eqz v9, :cond_3a

    .line 9
    invoke-virtual {p0, v8}, Ly2/k;->g(Ljava/lang/Runnable;)Z

    move-result v8

    goto :goto_3b

    :cond_3a
    move v8, v5

    :goto_3b
    if-eqz v8, :cond_42

    .line 10
    invoke-virtual {v0, v5}, La3/g;->b(I)La3/h;

    move-result-object v8
    :try_end_41
    .catchall {:try_start_20 .. :try_end_41} :catchall_4c

    goto :goto_43

    :cond_42
    move-object v8, v4

    .line 11
    :goto_43
    monitor-exit v0

    goto :goto_47

    .line 12
    :cond_45
    monitor-exit v0

    move-object v8, v4

    .line 13
    :goto_47
    check-cast v8, Ly2/k$a;

    if-eqz v8, :cond_4f

    goto :goto_1f

    :catchall_4c
    move-exception v1

    .line 14
    monitor-exit v0

    throw v1

    .line 15
    :cond_4f
    :goto_4f
    iget-object v0, p0, Ly2/k;->_queue:Ljava/lang/Object;

    if-nez v0, :cond_54

    goto :goto_81

    .line 16
    :cond_54
    instance-of v6, v0, La3/d;

    if-eqz v6, :cond_71

    .line 17
    move-object v6, v0

    check-cast v6, La3/d;

    invoke-virtual {v6}, La3/d;->e()Ljava/lang/Object;

    move-result-object v7

    .line 18
    sget-object v8, La3/d;->g:Le/o;

    if-eq v7, v8, :cond_67

    move-object v4, v7

    check-cast v4, Ljava/lang/Runnable;

    goto :goto_81

    .line 19
    :cond_67
    sget-object v7, Ly2/k;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v6}, La3/d;->d()La3/d;

    move-result-object v6

    invoke-virtual {v7, p0, v0, v6}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    goto :goto_4f

    .line 20
    :cond_71
    sget-object v6, Ly2/m;->b:Le/o;

    if-ne v0, v6, :cond_76

    goto :goto_81

    .line 21
    :cond_76
    sget-object v6, Ly2/k;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v6, p0, v0, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4f

    move-object v4, v0

    check-cast v4, Ljava/lang/Runnable;

    :goto_81
    if-eqz v4, :cond_87

    .line 22
    invoke-interface {v4}, Ljava/lang/Runnable;->run()V

    return-wide v1

    .line 23
    :cond_87
    iget-object v0, p0, Ly2/j;->g:La3/a;

    const-wide v6, 0x7fffffffffffffffL

    if-eqz v0, :cond_9d

    .line 24
    iget v4, v0, La3/a;->b:I

    iget v0, v0, La3/a;->c:I

    if-ne v4, v0, :cond_97

    goto :goto_98

    :cond_97
    move v3, v5

    :goto_98
    if-eqz v3, :cond_9b

    goto :goto_9d

    :cond_9b
    move-wide v3, v1

    goto :goto_9e

    :cond_9d
    :goto_9d
    move-wide v3, v6

    :goto_9e
    cmp-long v0, v3, v1

    if-nez v0, :cond_a3

    goto :goto_db

    .line 25
    :cond_a3
    iget-object v0, p0, Ly2/k;->_queue:Ljava/lang/Object;

    if-nez v0, :cond_a8

    goto :goto_b5

    .line 26
    :cond_a8
    instance-of v3, v0, La3/d;

    if-eqz v3, :cond_d6

    check-cast v0, La3/d;

    invoke-virtual {v0}, La3/d;->c()Z

    move-result v0

    if-nez v0, :cond_b5

    goto :goto_db

    .line 27
    :cond_b5
    :goto_b5
    iget-object v0, p0, Ly2/k;->_delayed:Ljava/lang/Object;

    check-cast v0, Ly2/k$b;

    if-eqz v0, :cond_da

    .line 28
    monitor-enter v0

    .line 29
    :try_start_bc
    invoke-virtual {v0}, La3/g;->a()La3/h;

    move-result-object v3
    :try_end_c0
    .catchall {:try_start_bc .. :try_end_c0} :catchall_d3

    monitor-exit v0

    .line 30
    check-cast v3, Ly2/k$a;

    if-eqz v3, :cond_da

    .line 31
    iget-wide v3, v3, Ly2/k$a;->e:J

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    sub-long/2addr v3, v5

    cmp-long v0, v3, v1

    if-gez v0, :cond_d1

    goto :goto_db

    :cond_d1
    move-wide v1, v3

    goto :goto_db

    :catchall_d3
    move-exception v1

    .line 32
    monitor-exit v0

    throw v1

    .line 33
    :cond_d6
    sget-object v3, Ly2/m;->b:Le/o;

    if-ne v0, v3, :cond_db

    :cond_da
    move-wide v1, v6

    :cond_db
    :goto_db
    return-wide v1
.end method

###### Class y2.k.a (y2.k$a)
.class public abstract Ly2/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Ljava/lang/Comparable;
.implements La3/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly2/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Runnable;",
        "Ljava/lang/Comparable<",
        "Ly2/k$a;",
        ">;",
        "La3/h;"
    }
.end annotation


# instance fields
.field public d:Ljava/lang/Object;

.field public e:J


# virtual methods
.method public a(I)V
    .registers 2

    return-void
.end method

.method public b(La3/g;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La3/g<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly2/k$a;->d:Ljava/lang/Object;

    .line 2
    sget-object v1, Ly2/m;->a:Le/o;

    if-eq v0, v1, :cond_8

    const/4 v0, 0x1

    goto :goto_9

    :cond_8
    const/4 v0, 0x0

    :goto_9
    if-eqz v0, :cond_e

    .line 3
    iput-object p1, p0, Ly2/k$a;->d:Ljava/lang/Object;

    return-void

    .line 4
    :cond_e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Failed requirement."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public compareTo(Ljava/lang/Object;)I
    .registers 6

    .line 1
    check-cast p1, Ly2/k$a;

    .line 2
    iget-wide v0, p0, Ly2/k$a;->e:J

    iget-wide v2, p1, Ly2/k$a;->e:J

    sub-long/2addr v0, v2

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-lez p1, :cond_f

    const/4 p1, 0x1

    goto :goto_14

    :cond_f
    if-gez p1, :cond_13

    const/4 p1, -0x1

    goto :goto_14

    :cond_13
    const/4 p1, 0x0

    :goto_14
    return p1
.end method

.method public toString()Ljava/lang/String;
    .registers 4

    const-string v0, "Delayed[nanos="

    .line 1
    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v1, p0, Ly2/k$a;->e:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class y2.k.b (y2.k$b)
.class public final Ly2/k$b;
.super La3/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly2/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "La3/g<",
        "Ly2/k$a;",
        ">;"
    }
.end annotation
