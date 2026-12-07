###### Class b3.a (b3.a)
.class public final Lb3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb3/a$a;
    }
.end annotation


# static fields
.field public static final k:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

.field public static final l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

.field public static final m:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

.field public static final n:Le/o;


# instance fields
.field public volatile _isTerminated:I

.field public volatile controlState:J

.field public final d:Lb3/d;

.field public final e:Lb3/d;

.field public final f:Ljava/util/concurrent/atomic/AtomicReferenceArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReferenceArray<",
            "Lb3/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public final g:I

.field public final h:I

.field public final i:J

.field public final j:Ljava/lang/String;

.field public volatile parkedWorkersStack:J


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Le/o;

    const-string v1, "NOT_IN_STACK"

    invoke-direct {v0, v1}, Le/o;-><init>(Ljava/lang/String;)V

    sput-object v0, Lb3/a;->n:Le/o;

    const-class v0, Lb3/a;

    const-string v1, "parkedWorkersStack"

    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    move-result-object v0

    sput-object v0, Lb3/a;->k:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    const-class v0, Lb3/a;

    const-string v1, "controlState"

    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    move-result-object v0

    sput-object v0, Lb3/a;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    const-class v0, Lb3/a;

    const-string v1, "_isTerminated"

    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    move-result-object v0

    sput-object v0, Lb3/a;->m:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    return-void
.end method

.method public constructor <init>(IIJLjava/lang/String;)V
    .registers 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lb3/a;->g:I

    iput p2, p0, Lb3/a;->h:I

    iput-wide p3, p0, Lb3/a;->i:J

    iput-object p5, p0, Lb3/a;->j:Ljava/lang/String;

    const/4 p5, 0x0

    const/4 v0, 0x1

    if-lt p1, v0, :cond_11

    move v1, v0

    goto :goto_12

    :cond_11
    move v1, p5

    :goto_12
    if-eqz v1, :cond_b2

    if-lt p2, p1, :cond_18

    move v1, v0

    goto :goto_19

    :cond_18
    move v1, p5

    :goto_19
    const-string v2, "Max pool size "

    if-eqz v1, :cond_91

    const v1, 0x1ffffe

    if-gt p2, v1, :cond_24

    move v1, v0

    goto :goto_25

    :cond_24
    move v1, p5

    :goto_25
    if-eqz v1, :cond_73

    const-wide/16 v1, 0x0

    cmp-long v3, p3, v1

    if-lez v3, :cond_2f

    move v3, v0

    goto :goto_30

    :cond_2f
    move v3, p5

    :goto_30
    if-eqz v3, :cond_53

    .line 2
    new-instance p3, Lb3/d;

    invoke-direct {p3}, Lb3/d;-><init>()V

    iput-object p3, p0, Lb3/a;->d:Lb3/d;

    .line 3
    new-instance p3, Lb3/d;

    invoke-direct {p3}, Lb3/d;-><init>()V

    iput-object p3, p0, Lb3/a;->e:Lb3/d;

    .line 4
    iput-wide v1, p0, Lb3/a;->parkedWorkersStack:J

    .line 5
    new-instance p3, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    add-int/2addr p2, v0

    invoke-direct {p3, p2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;-><init>(I)V

    iput-object p3, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    int-to-long p1, p1

    const/16 p3, 0x2a

    shl-long/2addr p1, p3

    .line 6
    iput-wide p1, p0, Lb3/a;->controlState:J

    .line 7
    iput p5, p0, Lb3/a;->_isTerminated:I

    return-void

    .line 8
    :cond_53
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "Idle worker keep alive time "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, " must be positive"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 9
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 10
    :cond_73
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " should not exceed maximal supported number of threads 2097150"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 11
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 12
    :cond_91
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " should be greater than or equals to core pool size "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 13
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 14
    :cond_b2
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Core pool size "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " should be at least 1"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 15
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final a()I
    .registers 11

    .line 1
    iget-object v0, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 2
    monitor-enter v0

    .line 3
    :try_start_3
    iget v1, p0, Lb3/a;->_isTerminated:I
    :try_end_5
    .catchall {:try_start_3 .. :try_end_5} :catchall_78

    if-eqz v1, :cond_a

    const/4 v1, -0x1

    .line 4
    monitor-exit v0

    return v1

    .line 5
    :cond_a
    :try_start_a
    iget-wide v1, p0, Lb3/a;->controlState:J

    const-wide/32 v3, 0x1fffff

    and-long v5, v1, v3

    long-to-int v5, v5

    const-wide v6, 0x3ffffe00000L

    and-long/2addr v1, v6

    const/16 v6, 0x15

    shr-long/2addr v1, v6

    long-to-int v1, v1

    sub-int v1, v5, v1

    const/4 v2, 0x0

    if-gez v1, :cond_22

    move v1, v2

    .line 6
    :cond_22
    iget v6, p0, Lb3/a;->g:I
    :try_end_24
    .catchall {:try_start_a .. :try_end_24} :catchall_78

    if-lt v1, v6, :cond_28

    monitor-exit v0

    return v2

    .line 7
    :cond_28
    :try_start_28
    iget v6, p0, Lb3/a;->h:I
    :try_end_2a
    .catchall {:try_start_28 .. :try_end_2a} :catchall_78

    if-lt v5, v6, :cond_2e

    monitor-exit v0

    return v2

    .line 8
    :cond_2e
    :try_start_2e
    iget-wide v5, p0, Lb3/a;->controlState:J

    and-long/2addr v5, v3

    long-to-int v5, v5

    const/4 v6, 0x1

    add-int/2addr v5, v6

    if-lez v5, :cond_40

    .line 9
    iget-object v7, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v7, v5}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v7

    if-nez v7, :cond_40

    move v7, v6

    goto :goto_41

    :cond_40
    move v7, v2

    :goto_41
    if-eqz v7, :cond_6c

    .line 10
    new-instance v7, Lb3/a$a;

    invoke-direct {v7, p0, v5}, Lb3/a$a;-><init>(Lb3/a;I)V

    .line 11
    iget-object v8, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v8, v5, v7}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 12
    sget-object v8, Lb3/a;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v8, p0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->incrementAndGet(Ljava/lang/Object;)J

    move-result-wide v8

    and-long/2addr v3, v8

    long-to-int v3, v3

    if-ne v5, v3, :cond_58

    move v2, v6

    :cond_58
    if-eqz v2, :cond_60

    .line 13
    invoke-virtual {v7}, Ljava/lang/Thread;->start()V
    :try_end_5d
    .catchall {:try_start_2e .. :try_end_5d} :catchall_78

    add-int/2addr v1, v6

    .line 14
    monitor-exit v0

    return v1

    :cond_60
    :try_start_60
    const-string v1, "Failed requirement."

    .line 15
    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_6c
    const-string v1, "Failed requirement."

    .line 16
    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_78
    .catchall {:try_start_60 .. :try_end_78} :catchall_78

    :catchall_78
    move-exception v1

    .line 17
    monitor-exit v0

    throw v1
.end method

.method public final b(Ljava/lang/Runnable;Lb3/i;)Lb3/h;
    .registers 6

    .line 1
    sget-object v0, Lb3/k;->e:Lb3/l;

    check-cast v0, Lb3/f;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    .line 3
    instance-of v2, p1, Lb3/h;

    if-eqz v2, :cond_16

    .line 4
    check-cast p1, Lb3/h;

    iput-wide v0, p1, Lb3/h;->d:J

    .line 5
    iput-object p2, p1, Lb3/h;->e:Lb3/i;

    return-object p1

    .line 6
    :cond_16
    new-instance v2, Lb3/j;

    invoke-direct {v2, p1, v0, v1, p2}, Lb3/j;-><init>(Ljava/lang/Runnable;JLb3/i;)V

    return-object v2
.end method

.method public final c()Lb3/a$a;
    .registers 4

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    instance-of v1, v0, Lb3/a$a;

    const/4 v2, 0x0

    if-nez v1, :cond_a

    move-object v0, v2

    :cond_a
    check-cast v0, Lb3/a$a;

    if-eqz v0, :cond_17

    .line 2
    iget-object v1, v0, Lb3/a$a;->j:Lb3/a;

    invoke-static {v1, p0}, Lg2/e;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_17

    move-object v2, v0

    :cond_17
    return-object v2
.end method

.method public close()V
    .registers 10

    .line 1
    sget-object v0, Lb3/a;->m:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result v0

    if-nez v0, :cond_c

    goto/16 :goto_9b

    .line 2
    :cond_c
    invoke-virtual {p0}, Lb3/a;->c()Lb3/a$a;

    move-result-object v0

    .line 3
    iget-object v3, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 4
    monitor-enter v3

    .line 5
    :try_start_13
    iget-wide v4, p0, Lb3/a;->controlState:J
    :try_end_15
    .catchall {:try_start_13 .. :try_end_15} :catchall_9c

    const-wide/32 v6, 0x1fffff

    and-long/2addr v4, v6

    long-to-int v4, v4

    monitor-exit v3

    if-gt v2, v4, :cond_63

    move v3, v2

    .line 6
    :goto_1e
    iget-object v5, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v5, v3}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lg2/e;->b(Ljava/lang/Object;)V

    check-cast v5, Lb3/a$a;

    if-eq v5, v0, :cond_5e

    .line 7
    :goto_2b
    invoke-virtual {v5}, Ljava/lang/Thread;->isAlive()Z

    move-result v6

    if-eqz v6, :cond_3a

    .line 8
    invoke-static {v5}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    const-wide/16 v6, 0x2710

    .line 9
    invoke-virtual {v5, v6, v7}, Ljava/lang/Thread;->join(J)V

    goto :goto_2b

    .line 10
    :cond_3a
    iget-object v5, v5, Lb3/a$a;->d:Lb3/m;

    iget-object v6, p0, Lb3/a;->e:Lb3/d;

    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    sget-object v7, Lb3/m;->b:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const/4 v8, 0x0

    invoke-virtual {v7, v5, v8}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->getAndSet(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lb3/h;

    if-eqz v7, :cond_4f

    invoke-virtual {v6, v7}, La3/c;->a(Ljava/lang/Object;)Z

    .line 12
    :cond_4f
    :goto_4f
    invoke-virtual {v5}, Lb3/m;->f()Lb3/h;

    move-result-object v7

    if-eqz v7, :cond_5a

    .line 13
    invoke-virtual {v6, v7}, La3/c;->a(Ljava/lang/Object;)Z

    move v7, v2

    goto :goto_5b

    :cond_5a
    move v7, v1

    :goto_5b
    if-eqz v7, :cond_5e

    goto :goto_4f

    :cond_5e
    if-eq v3, v4, :cond_63

    add-int/lit8 v3, v3, 0x1

    goto :goto_1e

    .line 14
    :cond_63
    iget-object v1, p0, Lb3/a;->e:Lb3/d;

    invoke-virtual {v1}, La3/c;->b()V

    .line 15
    iget-object v1, p0, Lb3/a;->d:Lb3/d;

    invoke-virtual {v1}, La3/c;->b()V

    :goto_6d
    if-eqz v0, :cond_76

    .line 16
    invoke-virtual {v0, v2}, Lb3/a$a;->a(Z)Lb3/h;

    move-result-object v1

    if-eqz v1, :cond_76

    goto :goto_7e

    .line 17
    :cond_76
    iget-object v1, p0, Lb3/a;->d:Lb3/d;

    invoke-virtual {v1}, La3/c;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb3/h;

    :goto_7e
    if-eqz v1, :cond_81

    goto :goto_89

    .line 18
    :cond_81
    iget-object v1, p0, Lb3/a;->e:Lb3/d;

    invoke-virtual {v1}, La3/c;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb3/h;

    :goto_89
    if-eqz v1, :cond_8f

    .line 19
    invoke-virtual {p0, v1}, Lb3/a;->g(Lb3/h;)V

    goto :goto_6d

    :cond_8f
    if-eqz v0, :cond_95

    const/4 v1, 0x5

    .line 20
    invoke-virtual {v0, v1}, Lb3/a$a;->e(I)Z

    :cond_95
    const-wide/16 v0, 0x0

    .line 21
    iput-wide v0, p0, Lb3/a;->parkedWorkersStack:J

    .line 22
    iput-wide v0, p0, Lb3/a;->controlState:J

    :goto_9b
    return-void

    :catchall_9c
    move-exception v0

    .line 23
    monitor-exit v3

    throw v0
.end method

.method public final d(Ljava/lang/Runnable;Lb3/i;Z)V
    .registers 8

    .line 1
    invoke-virtual {p0, p1, p2}, Lb3/a;->b(Ljava/lang/Runnable;Lb3/i;)Lb3/h;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Lb3/a;->c()Lb3/a$a;

    move-result-object p2

    const/4 v0, 0x1

    if-nez p2, :cond_c

    goto :goto_1f

    .line 3
    :cond_c
    iget v1, p2, Lb3/a$a;->e:I

    const/4 v2, 0x5

    if-ne v1, v2, :cond_12

    goto :goto_1f

    .line 4
    :cond_12
    iget-object v1, p1, Lb3/h;->e:Lb3/i;

    invoke-interface {v1}, Lb3/i;->a()I

    move-result v1

    if-nez v1, :cond_21

    .line 5
    iget v1, p2, Lb3/a$a;->e:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_21

    :goto_1f
    move-object v1, p1

    goto :goto_29

    .line 6
    :cond_21
    iput-boolean v0, p2, Lb3/a$a;->i:Z

    .line 7
    iget-object v1, p2, Lb3/a$a;->d:Lb3/m;

    invoke-virtual {v1, p1, p3}, Lb3/m;->a(Lb3/h;Z)Lb3/h;

    move-result-object v1

    :goto_29
    const/4 v2, 0x0

    if-eqz v1, :cond_5c

    .line 8
    iget-object v3, v1, Lb3/h;->e:Lb3/i;

    invoke-interface {v3}, Lb3/i;->a()I

    move-result v3

    if-ne v3, v0, :cond_36

    move v3, v0

    goto :goto_37

    :cond_36
    move v3, v2

    :goto_37
    if-eqz v3, :cond_40

    .line 9
    iget-object v3, p0, Lb3/a;->e:Lb3/d;

    invoke-virtual {v3, v1}, La3/c;->a(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_46

    .line 10
    :cond_40
    iget-object v3, p0, Lb3/a;->d:Lb3/d;

    invoke-virtual {v3, v1}, La3/c;->a(Ljava/lang/Object;)Z

    move-result v1

    :goto_46
    if-eqz v1, :cond_49

    goto :goto_5c

    .line 11
    :cond_49
    new-instance p1, Ljava/util/concurrent/RejectedExecutionException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p3, p0, Lb3/a;->j:Ljava/lang/String;

    const-string v0, " was terminated"

    invoke-static {p2, p3, v0}, Landroidx/activity/b;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/util/concurrent/RejectedExecutionException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5c
    :goto_5c
    if-eqz p3, :cond_61

    if-eqz p2, :cond_61

    goto :goto_62

    :cond_61
    move v0, v2

    .line 12
    :goto_62
    iget-object p1, p1, Lb3/h;->e:Lb3/i;

    invoke-interface {p1}, Lb3/i;->a()I

    move-result p1

    if-nez p1, :cond_71

    if-eqz v0, :cond_6d

    return-void

    .line 13
    :cond_6d
    invoke-virtual {p0}, Lb3/a;->h()V

    goto :goto_8e

    .line 14
    :cond_71
    sget-object p1, Lb3/a;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    const-wide/32 p2, 0x200000

    invoke-virtual {p1, p0, p2, p3}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->addAndGet(Ljava/lang/Object;J)J

    move-result-wide p1

    if-eqz v0, :cond_7d

    goto :goto_8e

    .line 15
    :cond_7d
    invoke-virtual {p0}, Lb3/a;->j()Z

    move-result p3

    if-eqz p3, :cond_84

    goto :goto_8e

    .line 16
    :cond_84
    invoke-virtual {p0, p1, p2}, Lb3/a;->i(J)Z

    move-result p1

    if-eqz p1, :cond_8b

    goto :goto_8e

    .line 17
    :cond_8b
    invoke-virtual {p0}, Lb3/a;->j()Z

    :goto_8e
    return-void
.end method

.method public final e(Lb3/a$a;)I
    .registers 3

    .line 1
    iget-object p1, p1, Lb3/a$a;->nextParkedWorker:Ljava/lang/Object;

    .line 2
    :goto_2
    sget-object v0, Lb3/a;->n:Le/o;

    if-ne p1, v0, :cond_8

    const/4 p1, -0x1

    return p1

    :cond_8
    if-nez p1, :cond_c

    const/4 p1, 0x0

    return p1

    .line 3
    :cond_c
    check-cast p1, Lb3/a$a;

    .line 4
    iget v0, p1, Lb3/a$a;->indexInArray:I

    if-eqz v0, :cond_13

    return v0

    .line 5
    :cond_13
    iget-object p1, p1, Lb3/a$a;->nextParkedWorker:Ljava/lang/Object;

    goto :goto_2
.end method

.method public execute(Ljava/lang/Runnable;)V
    .registers 4

    .line 1
    sget-object v0, Lb3/g;->d:Lb3/g;

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v0, v1}, Lb3/a;->d(Ljava/lang/Runnable;Lb3/i;Z)V

    return-void
.end method

.method public final f(Lb3/a$a;II)V
    .registers 12

    .line 1
    :cond_0
    :goto_0
    iget-wide v2, p0, Lb3/a;->parkedWorkersStack:J

    const-wide/32 v0, 0x1fffff

    and-long/2addr v0, v2

    long-to-int v0, v0

    const-wide/32 v4, 0x200000

    add-long/2addr v4, v2

    const-wide/32 v6, -0x200000

    and-long/2addr v4, v6

    if-ne v0, p2, :cond_19

    if-nez p3, :cond_18

    .line 2
    invoke-virtual {p0, p1}, Lb3/a;->e(Lb3/a$a;)I

    move-result v0

    goto :goto_19

    :cond_18
    move v0, p3

    :cond_19
    :goto_19
    if-gez v0, :cond_1c

    goto :goto_0

    .line 3
    :cond_1c
    sget-object v1, Lb3/a;->k:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    int-to-long v6, v0

    or-long/2addr v4, v6

    move-object v0, v1

    move-object v1, p0

    invoke-virtual/range {v0 .. v5}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->compareAndSet(Ljava/lang/Object;JJ)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void
.end method

.method public final g(Lb3/h;)V
    .registers 4

    .line 1
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V
    :try_end_3
    .catchall {:try_start_0 .. :try_end_3} :catchall_4

    goto :goto_10

    :catchall_4
    move-exception p1

    .line 2
    :try_start_5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v1

    invoke-interface {v1, v0, p1}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    :try_end_10
    .catchall {:try_start_5 .. :try_end_10} :catchall_11

    :goto_10
    return-void

    :catchall_11
    move-exception p1

    .line 4
    throw p1
.end method

.method public final h()V
    .registers 3

    .line 1
    invoke-virtual {p0}, Lb3/a;->j()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    .line 2
    :cond_7
    iget-wide v0, p0, Lb3/a;->controlState:J

    invoke-virtual {p0, v0, v1}, Lb3/a;->i(J)Z

    move-result v0

    if-eqz v0, :cond_10

    return-void

    .line 3
    :cond_10
    invoke-virtual {p0}, Lb3/a;->j()Z

    return-void
.end method

.method public final i(J)Z
    .registers 6

    const-wide/32 v0, 0x1fffff

    and-long/2addr v0, p1

    long-to-int v0, v0

    const-wide v1, 0x3ffffe00000L

    and-long/2addr p1, v1

    const/16 v1, 0x15

    shr-long/2addr p1, v1

    long-to-int p1, p1

    sub-int/2addr v0, p1

    const/4 p1, 0x0

    if-gez v0, :cond_14

    move v0, p1

    .line 1
    :cond_14
    iget p2, p0, Lb3/a;->g:I

    if-ge v0, p2, :cond_29

    .line 2
    invoke-virtual {p0}, Lb3/a;->a()I

    move-result p2

    const/4 v0, 0x1

    if-ne p2, v0, :cond_26

    .line 3
    iget v1, p0, Lb3/a;->g:I

    if-le v1, v0, :cond_26

    invoke-virtual {p0}, Lb3/a;->a()I

    :cond_26
    if-lez p2, :cond_29

    return v0

    :cond_29
    return p1
.end method

.method public final j()Z
    .registers 10

    .line 1
    :cond_0
    :goto_0
    iget-wide v2, p0, Lb3/a;->parkedWorkersStack:J

    const-wide/32 v0, 0x1fffff

    and-long/2addr v0, v2

    long-to-int v0, v0

    .line 2
    iget-object v1, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lb3/a$a;

    if-eqz v6, :cond_33

    const-wide/32 v0, 0x200000

    add-long/2addr v0, v2

    const-wide/32 v4, -0x200000

    and-long/2addr v0, v4

    .line 3
    invoke-virtual {p0, v6}, Lb3/a;->e(Lb3/a$a;)I

    move-result v4

    if-gez v4, :cond_21

    goto :goto_0

    .line 4
    :cond_21
    sget-object v5, Lb3/a;->k:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    int-to-long v7, v4

    or-long/2addr v7, v0

    move-object v0, v5

    move-object v1, p0

    move-wide v4, v7

    invoke-virtual/range {v0 .. v5}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->compareAndSet(Ljava/lang/Object;JJ)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lb3/a;->n:Le/o;

    .line 6
    iput-object v0, v6, Lb3/a$a;->nextParkedWorker:Ljava/lang/Object;

    goto :goto_34

    :cond_33
    const/4 v6, 0x0

    :goto_34
    const/4 v0, 0x0

    if-eqz v6, :cond_44

    .line 7
    sget-object v1, Lb3/a$a;->k:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    const/4 v2, -0x1

    invoke-virtual {v1, v6, v2, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 8
    invoke-static {v6}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    const/4 v0, 0x1

    :cond_44
    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 13

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    iget-object v1, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    move v8, v2

    move v4, v3

    move v5, v4

    move v6, v5

    move v7, v6

    :goto_12
    if-ge v8, v1, :cond_94

    .line 3
    iget-object v9, p0, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v9, v8}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lb3/a$a;

    if-eqz v9, :cond_90

    .line 4
    iget-object v10, v9, Lb3/a$a;->d:Lb3/m;

    invoke-virtual {v10}, Lb3/m;->d()I

    move-result v10

    .line 5
    iget v9, v9, Lb3/a$a;->e:I

    invoke-static {v9}, Lp/g;->a(I)I

    move-result v9

    if-eqz v9, :cond_76

    if-eq v9, v2, :cond_5b

    const/4 v11, 0x2

    if-eq v9, v11, :cond_58

    const/4 v11, 0x3

    if-eq v9, v11, :cond_3b

    const/4 v10, 0x4

    if-eq v9, v10, :cond_38

    goto :goto_90

    :cond_38
    add-int/lit8 v7, v7, 0x1

    goto :goto_90

    :cond_3b
    add-int/lit8 v6, v6, 0x1

    if-lez v10, :cond_90

    .line 6
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "d"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_90

    :cond_58
    add-int/lit8 v5, v5, 0x1

    goto :goto_90

    :cond_5b
    add-int/lit8 v4, v4, 0x1

    .line 7
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "b"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_90

    :cond_76
    add-int/lit8 v3, v3, 0x1

    .line 8
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "c"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_90
    :goto_90
    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_12

    .line 9
    :cond_94
    iget-wide v1, p0, Lb3/a;->controlState:J

    .line 10
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v9, p0, Lb3/a;->j:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v9, 0x40

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lz1/q;->k(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v9, 0x5b

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v9, "Pool Size {"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, "core = "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    iget v9, p0, Lb3/a;->g:I

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, ", "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "max = "

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    iget v10, p0, Lb3/a;->h:I

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, "}, "

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, "Worker States {"

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, "CPU = "

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "blocking = "

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "parked = "

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "dormant = "

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "terminated = "

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "running workers queues = "

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "global CPU queue size = "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    iget-object v0, p0, Lb3/a;->d:Lb3/d;

    invoke-virtual {v0}, La3/c;->c()I

    move-result v0

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "global blocking queue size = "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget-object v0, p0, Lb3/a;->e:Lb3/d;

    invoke-virtual {v0}, La3/c;->c()I

    move-result v0

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "Control State {"

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "created workers= "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-wide/32 v3, 0x1fffff

    and-long/2addr v3, v1

    long-to-int v0, v3

    .line 21
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "blocking tasks = "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-wide v3, 0x3ffffe00000L

    and-long/2addr v3, v1

    const/16 v0, 0x15

    shr-long/2addr v3, v0

    long-to-int v0, v3

    .line 22
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "CPUs acquired = "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    iget v0, p0, Lb3/a;->g:I

    const-wide v3, 0x7ffffc0000000000L

    and-long/2addr v1, v3

    const/16 v3, 0x2a

    shr-long/2addr v1, v3

    long-to-int v1, v1

    sub-int/2addr v0, v1

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "}]"

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class b3.a.C0030a (b3.a$a)
.class public final Lb3/a$a;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# static fields
.field public static final k:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final d:Lb3/m;

.field public e:I

.field public f:J

.field public g:J

.field public h:I

.field public i:Z

.field public volatile indexInArray:I

.field public final synthetic j:Lb3/a;

.field public volatile nextParkedWorker:Ljava/lang/Object;

.field public volatile workerCtl:I


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    const-class v0, Lb3/a$a;

    const-string v1, "workerCtl"

    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    move-result-object v0

    sput-object v0, Lb3/a$a;->k:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    return-void
.end method

.method public constructor <init>(Lb3/a;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb3/a$a;->j:Lb3/a;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 3
    new-instance p1, Lb3/m;

    invoke-direct {p1}, Lb3/m;-><init>()V

    iput-object p1, p0, Lb3/a$a;->d:Lb3/m;

    const/4 p1, 0x4

    .line 4
    iput p1, p0, Lb3/a$a;->e:I

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lb3/a$a;->workerCtl:I

    .line 6
    sget-object p1, Lb3/a;->n:Le/o;

    iput-object p1, p0, Lb3/a$a;->nextParkedWorker:Ljava/lang/Object;

    .line 7
    sget-object p1, Lt2/c;->b:Lt2/c$a;

    invoke-virtual {p1}, Lt2/c$a;->a()I

    move-result p1

    iput p1, p0, Lb3/a$a;->h:I

    .line 8
    invoke-virtual {p0, p2}, Lb3/a$a;->d(I)V

    return-void
.end method


# virtual methods
.method public final a(Z)Lb3/h;
    .registers 11

    .line 1
    iget v0, p0, Lb3/a$a;->e:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_7

    goto :goto_2e

    .line 2
    :cond_7
    iget-object v0, p0, Lb3/a$a;->j:Lb3/a;

    .line 3
    :cond_9
    iget-wide v5, v0, Lb3/a;->controlState:J

    const-wide v3, 0x7ffffc0000000000L

    and-long/2addr v3, v5

    const/16 v7, 0x2a

    shr-long/2addr v3, v7

    long-to-int v3, v3

    if-nez v3, :cond_19

    move v0, v2

    goto :goto_2a

    :cond_19
    const-wide v3, 0x40000000000L

    sub-long v7, v5, v3

    .line 4
    sget-object v3, Lb3/a;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    move-object v4, v0

    invoke-virtual/range {v3 .. v8}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->compareAndSet(Ljava/lang/Object;JJ)Z

    move-result v3

    if-eqz v3, :cond_9

    move v0, v1

    :goto_2a
    if-eqz v0, :cond_30

    .line 5
    iput v1, p0, Lb3/a$a;->e:I

    :goto_2e
    move v0, v1

    goto :goto_31

    :cond_30
    move v0, v2

    :goto_31
    if-eqz v0, :cond_6a

    if-eqz p1, :cond_5e

    .line 6
    iget-object p1, p0, Lb3/a$a;->j:Lb3/a;

    iget p1, p1, Lb3/a;->g:I

    mul-int/lit8 p1, p1, 0x2

    invoke-virtual {p0, p1}, Lb3/a$a;->b(I)I

    move-result p1

    if-nez p1, :cond_42

    goto :goto_43

    :cond_42
    move v1, v2

    :goto_43
    if-eqz v1, :cond_4c

    .line 7
    invoke-virtual {p0}, Lb3/a$a;->c()Lb3/h;

    move-result-object p1

    if-eqz p1, :cond_4c

    goto :goto_69

    .line 8
    :cond_4c
    iget-object p1, p0, Lb3/a$a;->d:Lb3/m;

    invoke-virtual {p1}, Lb3/m;->e()Lb3/h;

    move-result-object p1

    if-eqz p1, :cond_55

    goto :goto_69

    :cond_55
    if-nez v1, :cond_65

    .line 9
    invoke-virtual {p0}, Lb3/a$a;->c()Lb3/h;

    move-result-object p1

    if-eqz p1, :cond_65

    goto :goto_69

    .line 10
    :cond_5e
    invoke-virtual {p0}, Lb3/a$a;->c()Lb3/h;

    move-result-object p1

    if-eqz p1, :cond_65

    goto :goto_69

    .line 11
    :cond_65
    invoke-virtual {p0, v2}, Lb3/a$a;->f(Z)Lb3/h;

    move-result-object p1

    :goto_69
    return-object p1

    :cond_6a
    if-eqz p1, :cond_80

    .line 12
    iget-object p1, p0, Lb3/a$a;->d:Lb3/m;

    invoke-virtual {p1}, Lb3/m;->e()Lb3/h;

    move-result-object p1

    if-eqz p1, :cond_75

    goto :goto_8a

    :cond_75
    iget-object p1, p0, Lb3/a$a;->j:Lb3/a;

    iget-object p1, p1, Lb3/a;->e:Lb3/d;

    invoke-virtual {p1}, La3/c;->d()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb3/h;

    goto :goto_8a

    .line 13
    :cond_80
    iget-object p1, p0, Lb3/a$a;->j:Lb3/a;

    iget-object p1, p1, Lb3/a;->e:Lb3/d;

    invoke-virtual {p1}, La3/c;->d()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb3/h;

    :goto_8a
    if-eqz p1, :cond_8d

    goto :goto_91

    .line 14
    :cond_8d
    invoke-virtual {p0, v1}, Lb3/a$a;->f(Z)Lb3/h;

    move-result-object p1

    :goto_91
    return-object p1
.end method

.method public final b(I)I
    .registers 5

    .line 1
    iget v0, p0, Lb3/a$a;->h:I

    shl-int/lit8 v1, v0, 0xd

    xor-int/2addr v0, v1

    shr-int/lit8 v1, v0, 0x11

    xor-int/2addr v0, v1

    shl-int/lit8 v1, v0, 0x5

    xor-int/2addr v0, v1

    .line 2
    iput v0, p0, Lb3/a$a;->h:I

    add-int/lit8 v1, p1, -0x1

    and-int v2, v1, p1

    if-nez v2, :cond_16

    and-int p1, v0, v1

    return p1

    :cond_16
    const v1, 0x7fffffff

    and-int/2addr v0, v1

    .line 3
    rem-int/2addr v0, p1

    return v0
.end method

.method public final c()Lb3/h;
    .registers 2

    const/4 v0, 0x2

    .line 1
    invoke-virtual {p0, v0}, Lb3/a$a;->b(I)I

    move-result v0

    if-nez v0, :cond_1f

    .line 2
    iget-object v0, p0, Lb3/a$a;->j:Lb3/a;

    iget-object v0, v0, Lb3/a;->d:Lb3/d;

    invoke-virtual {v0}, La3/c;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb3/h;

    if-eqz v0, :cond_14

    return-object v0

    .line 3
    :cond_14
    iget-object v0, p0, Lb3/a$a;->j:Lb3/a;

    iget-object v0, v0, Lb3/a;->e:Lb3/d;

    invoke-virtual {v0}, La3/c;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb3/h;

    return-object v0

    .line 4
    :cond_1f
    iget-object v0, p0, Lb3/a$a;->j:Lb3/a;

    iget-object v0, v0, Lb3/a;->e:Lb3/d;

    invoke-virtual {v0}, La3/c;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb3/h;

    if-eqz v0, :cond_2c

    return-object v0

    .line 5
    :cond_2c
    iget-object v0, p0, Lb3/a$a;->j:Lb3/a;

    iget-object v0, v0, Lb3/a;->d:Lb3/d;

    invoke-virtual {v0}, La3/c;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb3/h;

    return-object v0
.end method

.method public final d(I)V
    .registers 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lb3/a$a;->j:Lb3/a;

    iget-object v1, v1, Lb3/a;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "-worker-"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez p1, :cond_16

    const-string v1, "TERMINATED"

    goto :goto_1a

    :cond_16
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    :goto_1a
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 2
    iput p1, p0, Lb3/a$a;->indexInArray:I

    return-void
.end method

.method public final e(I)Z
    .registers 8

    .line 1
    iget v0, p0, Lb3/a$a;->e:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_6

    goto :goto_7

    :cond_6
    const/4 v1, 0x0

    :goto_7
    if-eqz v1, :cond_15

    .line 2
    iget-object v2, p0, Lb3/a$a;->j:Lb3/a;

    .line 3
    sget-object v3, Lb3/a;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    const-wide v4, 0x40000000000L

    invoke-virtual {v3, v2, v4, v5}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->addAndGet(Ljava/lang/Object;J)J

    :cond_15
    if-eq v0, p1, :cond_19

    .line 4
    iput p1, p0, Lb3/a$a;->e:I

    :cond_19
    return v1
.end method

.method public final f(Z)Lb3/h;
    .registers 18

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lb3/a$a;->j:Lb3/a;

    .line 2
    iget-wide v1, v1, Lb3/a;->controlState:J

    const-wide/32 v3, 0x1fffff

    and-long/2addr v1, v3

    long-to-int v1, v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-ge v1, v2, :cond_10

    return-object v3

    .line 3
    :cond_10
    invoke-virtual {v0, v1}, Lb3/a$a;->b(I)I

    move-result v2

    const/4 v7, 0x0

    const-wide v8, 0x7fffffffffffffffL

    :goto_1a
    if-ge v7, v1, :cond_ad

    const/4 v12, 0x1

    add-int/2addr v2, v12

    if-le v2, v1, :cond_21

    move v2, v12

    .line 4
    :cond_21
    iget-object v13, v0, Lb3/a$a;->j:Lb3/a;

    iget-object v13, v13, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v13, v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lb3/a$a;

    if-eqz v13, :cond_a8

    if-eq v13, v0, :cond_a8

    if-eqz p1, :cond_77

    .line 5
    iget-object v4, v0, Lb3/a$a;->d:Lb3/m;

    iget-object v5, v13, Lb3/a$a;->d:Lb3/m;

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget v13, v5, Lb3/m;->consumerIndex:I

    .line 7
    iget v10, v5, Lb3/m;->producerIndex:I

    .line 8
    iget-object v11, v5, Lb3/m;->a:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    :goto_3e
    if-eq v13, v10, :cond_71

    and-int/lit8 v14, v13, 0x7f

    .line 9
    iget v15, v5, Lb3/m;->blockingTasksInBuffer:I

    if-nez v15, :cond_47

    goto :goto_71

    .line 10
    :cond_47
    invoke-virtual {v11, v14}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lb3/h;

    if-eqz v15, :cond_6e

    .line 11
    iget-object v6, v15, Lb3/h;->e:Lb3/i;

    invoke-interface {v6}, Lb3/i;->a()I

    move-result v6

    if-ne v6, v12, :cond_59

    move v6, v12

    goto :goto_5a

    :cond_59
    const/4 v6, 0x0

    :goto_5a
    if-eqz v6, :cond_6e

    .line 12
    invoke-virtual {v11, v14, v15, v3}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->compareAndSet(ILjava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6e

    .line 13
    sget-object v6, Lb3/m;->e:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v6, v5}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I

    const/4 v5, 0x0

    .line 14
    invoke-virtual {v4, v15, v5}, Lb3/m;->a(Lb3/h;Z)Lb3/h;

    const-wide/16 v4, -0x1

    goto :goto_75

    :cond_6e
    add-int/lit8 v13, v13, 0x1

    goto :goto_3e

    .line 15
    :cond_71
    :goto_71
    invoke-virtual {v4, v5, v12}, Lb3/m;->g(Lb3/m;Z)J

    move-result-wide v4

    :goto_75
    const/4 v10, 0x0

    goto :goto_90

    .line 16
    :cond_77
    iget-object v4, v0, Lb3/a$a;->d:Lb3/m;

    iget-object v5, v13, Lb3/a$a;->d:Lb3/m;

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    invoke-virtual {v5}, Lb3/m;->f()Lb3/h;

    move-result-object v6

    if-eqz v6, :cond_8b

    const/4 v10, 0x0

    .line 18
    invoke-virtual {v4, v6, v10}, Lb3/m;->a(Lb3/h;Z)Lb3/h;

    const-wide/16 v4, -0x1

    goto :goto_90

    :cond_8b
    const/4 v10, 0x0

    .line 19
    invoke-virtual {v4, v5, v10}, Lb3/m;->g(Lb3/m;Z)J

    move-result-wide v4

    :goto_90
    const-wide/16 v11, -0x1

    cmp-long v6, v4, v11

    if-nez v6, :cond_9d

    .line 20
    iget-object v1, v0, Lb3/a$a;->d:Lb3/m;

    invoke-virtual {v1}, Lb3/m;->e()Lb3/h;

    move-result-object v1

    return-object v1

    :cond_9d
    const-wide/16 v11, 0x0

    cmp-long v6, v4, v11

    if-lez v6, :cond_a9

    .line 21
    invoke-static {v8, v9, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v8

    goto :goto_a9

    :cond_a8
    const/4 v10, 0x0

    :cond_a9
    :goto_a9
    add-int/lit8 v7, v7, 0x1

    goto/16 :goto_1a

    :cond_ad
    const-wide v4, 0x7fffffffffffffffL

    const-wide/16 v11, 0x0

    cmp-long v1, v8, v4

    if-eqz v1, :cond_b9

    goto :goto_ba

    :cond_b9
    move-wide v8, v11

    .line 22
    :goto_ba
    iput-wide v8, v0, Lb3/a$a;->g:J

    return-object v3
.end method

.method public run()V
    .registers 21

    move-object/from16 v1, p0

    :cond_2
    :goto_2
    const/4 v0, 0x0

    move v2, v0

    .line 1
    :cond_4
    :goto_4
    iget-object v3, v1, Lb3/a$a;->j:Lb3/a;

    .line 2
    iget v3, v3, Lb3/a;->_isTerminated:I

    const/4 v4, 0x5

    if-nez v3, :cond_15b

    .line 3
    iget v3, v1, Lb3/a$a;->e:I

    if-eq v3, v4, :cond_15b

    .line 4
    iget-boolean v3, v1, Lb3/a$a;->i:Z

    invoke-virtual {v1, v3}, Lb3/a$a;->a(Z)Lb3/h;

    move-result-object v3

    const-wide/16 v5, 0x0

    const-wide/32 v7, -0x200000

    const/4 v9, 0x3

    if-eqz v3, :cond_53

    .line 5
    iput-wide v5, v1, Lb3/a$a;->g:J

    const/4 v0, 0x2

    .line 6
    iget-object v2, v3, Lb3/h;->e:Lb3/i;

    invoke-interface {v2}, Lb3/i;->a()I

    move-result v2

    .line 7
    iput-wide v5, v1, Lb3/a$a;->f:J

    .line 8
    iget v5, v1, Lb3/a$a;->e:I

    if-ne v5, v9, :cond_2e

    .line 9
    iput v0, v1, Lb3/a$a;->e:I

    :cond_2e
    if-nez v2, :cond_31

    goto :goto_3c

    .line 10
    :cond_31
    invoke-virtual {v1, v0}, Lb3/a$a;->e(I)Z

    move-result v0

    if-eqz v0, :cond_3c

    .line 11
    iget-object v0, v1, Lb3/a$a;->j:Lb3/a;

    invoke-virtual {v0}, Lb3/a;->h()V

    .line 12
    :cond_3c
    :goto_3c
    iget-object v0, v1, Lb3/a$a;->j:Lb3/a;

    invoke-virtual {v0, v3}, Lb3/a;->g(Lb3/h;)V

    if-nez v2, :cond_44

    goto :goto_2

    .line 13
    :cond_44
    iget-object v0, v1, Lb3/a$a;->j:Lb3/a;

    .line 14
    sget-object v2, Lb3/a;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v2, v0, v7, v8}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->addAndGet(Ljava/lang/Object;J)J

    .line 15
    iget v0, v1, Lb3/a$a;->e:I

    if-eq v0, v4, :cond_2

    const/4 v0, 0x4

    .line 16
    iput v0, v1, Lb3/a$a;->e:I

    goto :goto_2

    .line 17
    :cond_53
    iput-boolean v0, v1, Lb3/a$a;->i:Z

    .line 18
    iget-wide v10, v1, Lb3/a$a;->g:J

    cmp-long v3, v10, v5

    const/4 v10, 0x1

    if-eqz v3, :cond_6e

    if-nez v2, :cond_60

    move v2, v10

    goto :goto_4

    .line 19
    :cond_60
    invoke-virtual {v1, v9}, Lb3/a$a;->e(I)Z

    .line 20
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 21
    iget-wide v2, v1, Lb3/a$a;->g:J

    invoke-static {v2, v3}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(J)V

    .line 22
    iput-wide v5, v1, Lb3/a$a;->g:J

    goto :goto_2

    .line 23
    :cond_6e
    iget-object v3, v1, Lb3/a$a;->nextParkedWorker:Ljava/lang/Object;

    sget-object v11, Lb3/a;->n:Le/o;

    if-eq v3, v11, :cond_76

    move v3, v10

    goto :goto_77

    :cond_76
    move v3, v0

    :goto_77
    const-wide/32 v12, 0x1fffff

    if-nez v3, :cond_af

    .line 24
    iget-object v3, v1, Lb3/a$a;->j:Lb3/a;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    iget-object v4, v1, Lb3/a$a;->nextParkedWorker:Ljava/lang/Object;

    if-eq v4, v11, :cond_87

    goto/16 :goto_4

    .line 26
    :cond_87
    :goto_87
    iget-wide v4, v3, Lb3/a;->parkedWorkersStack:J

    and-long v9, v4, v12

    long-to-int v6, v9

    const-wide/32 v9, 0x200000

    add-long/2addr v9, v4

    and-long/2addr v9, v7

    .line 27
    iget v11, v1, Lb3/a$a;->indexInArray:I

    .line 28
    iget-object v14, v3, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v14, v6}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 29
    iput-object v6, v1, Lb3/a$a;->nextParkedWorker:Ljava/lang/Object;

    .line 30
    sget-object v14, Lb3/a;->k:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    int-to-long v7, v11

    or-long v18, v9, v7

    move-object v15, v3

    move-wide/from16 v16, v4

    invoke-virtual/range {v14 .. v19}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->compareAndSet(Ljava/lang/Object;JJ)Z

    move-result v4

    if-eqz v4, :cond_ab

    goto/16 :goto_4

    :cond_ab
    const-wide/32 v7, -0x200000

    goto :goto_87

    :cond_af
    const/4 v3, -0x1

    .line 31
    iput v3, v1, Lb3/a$a;->workerCtl:I

    .line 32
    :cond_b2
    :goto_b2
    iget-object v7, v1, Lb3/a$a;->nextParkedWorker:Ljava/lang/Object;

    sget-object v8, Lb3/a;->n:Le/o;

    if-eq v7, v8, :cond_ba

    move v7, v10

    goto :goto_bb

    :cond_ba
    move v7, v0

    :goto_bb
    if-eqz v7, :cond_4

    .line 33
    iget-object v7, v1, Lb3/a$a;->j:Lb3/a;

    .line 34
    iget v7, v7, Lb3/a;->_isTerminated:I

    if-nez v7, :cond_4

    .line 35
    iget v7, v1, Lb3/a$a;->e:I

    if-ne v7, v4, :cond_c9

    goto/16 :goto_4

    .line 36
    :cond_c9
    invoke-virtual {v1, v9}, Lb3/a$a;->e(I)Z

    .line 37
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 38
    iget-wide v7, v1, Lb3/a$a;->f:J

    cmp-long v7, v7, v5

    if-nez v7, :cond_e0

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v7

    iget-object v11, v1, Lb3/a$a;->j:Lb3/a;

    iget-wide v14, v11, Lb3/a;->i:J

    add-long/2addr v7, v14

    iput-wide v7, v1, Lb3/a$a;->f:J

    .line 39
    :cond_e0
    iget-object v7, v1, Lb3/a$a;->j:Lb3/a;

    iget-wide v7, v7, Lb3/a;->i:J

    invoke-static {v7, v8}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(J)V

    .line 40
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v7

    iget-wide v14, v1, Lb3/a$a;->f:J

    sub-long/2addr v7, v14

    cmp-long v7, v7, v5

    if-ltz v7, :cond_b2

    .line 41
    iput-wide v5, v1, Lb3/a$a;->f:J

    .line 42
    iget-object v7, v1, Lb3/a$a;->j:Lb3/a;

    iget-object v7, v7, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 43
    monitor-enter v7

    .line 44
    :try_start_f9
    iget-object v8, v1, Lb3/a$a;->j:Lb3/a;

    .line 45
    iget v8, v8, Lb3/a;->_isTerminated:I
    :try_end_fd
    .catchall {:try_start_f9 .. :try_end_fd} :catchall_158

    if-eqz v8, :cond_101

    .line 46
    monitor-exit v7

    goto :goto_b2

    .line 47
    :cond_101
    :try_start_101
    iget-object v8, v1, Lb3/a$a;->j:Lb3/a;

    .line 48
    iget-wide v14, v8, Lb3/a;->controlState:J

    and-long/2addr v14, v12

    long-to-int v8, v14

    .line 49
    iget-object v11, v1, Lb3/a$a;->j:Lb3/a;

    iget v11, v11, Lb3/a;->g:I
    :try_end_10b
    .catchall {:try_start_101 .. :try_end_10b} :catchall_158

    if-gt v8, v11, :cond_10f

    monitor-exit v7

    goto :goto_b2

    .line 50
    :cond_10f
    :try_start_10f
    sget-object v8, Lb3/a$a;->k:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v8, v1, v3, v10}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result v8
    :try_end_115
    .catchall {:try_start_10f .. :try_end_115} :catchall_158

    if-nez v8, :cond_119

    monitor-exit v7

    goto :goto_b2

    .line 51
    :cond_119
    :try_start_119
    iget v8, v1, Lb3/a$a;->indexInArray:I

    .line 52
    invoke-virtual {v1, v0}, Lb3/a$a;->d(I)V

    .line 53
    iget-object v11, v1, Lb3/a$a;->j:Lb3/a;

    invoke-virtual {v11, v1, v8, v0}, Lb3/a;->f(Lb3/a$a;II)V

    .line 54
    iget-object v11, v1, Lb3/a$a;->j:Lb3/a;

    .line 55
    sget-object v14, Lb3/a;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v14, v11}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndDecrement(Ljava/lang/Object;)J

    move-result-wide v14

    and-long/2addr v14, v12

    long-to-int v11, v14

    if-eq v11, v8, :cond_14b

    .line 56
    iget-object v14, v1, Lb3/a$a;->j:Lb3/a;

    iget-object v14, v14, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v14, v11}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v14

    invoke-static {v14}, Lg2/e;->b(Ljava/lang/Object;)V

    check-cast v14, Lb3/a$a;

    .line 57
    iget-object v15, v1, Lb3/a$a;->j:Lb3/a;

    iget-object v15, v15, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    invoke-virtual {v15, v8, v14}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 58
    invoke-virtual {v14, v8}, Lb3/a$a;->d(I)V

    .line 59
    iget-object v15, v1, Lb3/a$a;->j:Lb3/a;

    invoke-virtual {v15, v14, v11, v8}, Lb3/a;->f(Lb3/a$a;II)V

    .line 60
    :cond_14b
    iget-object v8, v1, Lb3/a$a;->j:Lb3/a;

    iget-object v8, v8, Lb3/a;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    const/4 v14, 0x0

    invoke-virtual {v8, v11, v14}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V
    :try_end_153
    .catchall {:try_start_119 .. :try_end_153} :catchall_158

    .line 61
    monitor-exit v7

    .line 62
    iput v4, v1, Lb3/a$a;->e:I

    goto/16 :goto_b2

    :catchall_158
    move-exception v0

    .line 63
    monitor-exit v7

    throw v0

    .line 64
    :cond_15b
    invoke-virtual {v1, v4}, Lb3/a$a;->e(I)Z

    return-void
.end method
