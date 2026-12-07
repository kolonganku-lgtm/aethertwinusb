###### Class y2.g (y2.g)
.class public final Ly2/g;
.super Ly2/k;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static volatile _thread:Ljava/lang/Thread;

.field public static volatile debugStatus:I

.field public static final j:J

.field public static final k:Ly2/g;


# direct methods
.method public static constructor <clinit>()V
    .registers 7

    .line 1
    new-instance v0, Ly2/g;

    invoke-direct {v0}, Ly2/g;-><init>()V

    sput-object v0, Ly2/g;->k:Ly2/g;

    const/4 v1, 0x1

    const/4 v2, 0x0

    .line 2
    iget-wide v3, v0, Ly2/j;->e:J

    invoke-virtual {v0, v2}, Ly2/j;->c(Z)J

    move-result-wide v5

    add-long/2addr v5, v3

    iput-wide v5, v0, Ly2/j;->e:J

    .line 3
    iput-boolean v1, v0, Ly2/j;->f:Z

    .line 4
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x3e8

    :try_start_18
    const-string v3, "kotlinx.coroutines.DefaultExecutor.keepAlive"

    .line 5
    invoke-static {v3, v1, v2}, Ljava/lang/Long;->getLong(Ljava/lang/String;J)Ljava/lang/Long;

    move-result-object v1
    :try_end_1e
    .catch Ljava/lang/SecurityException; {:try_start_18 .. :try_end_1e} :catch_1f

    goto :goto_23

    .line 6
    :catch_1f
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 7
    :goto_23
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    .line 8
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v0

    sput-wide v0, Ly2/g;->j:J

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ly2/k;-><init>()V

    return-void
.end method


# virtual methods
.method public e()Ljava/lang/Thread;
    .registers 3

    .line 1
    sget-object v0, Ly2/g;->_thread:Ljava/lang/Thread;

    if-eqz v0, :cond_5

    goto :goto_1c

    .line 2
    :cond_5
    monitor-enter p0

    .line 3
    :try_start_6
    sget-object v0, Ly2/g;->_thread:Ljava/lang/Thread;

    if-eqz v0, :cond_b

    goto :goto_1b

    :cond_b
    new-instance v0, Ljava/lang/Thread;

    const-string v1, "kotlinx.coroutines.DefaultExecutor"

    invoke-direct {v0, p0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 4
    sput-object v0, Ly2/g;->_thread:Ljava/lang/Thread;

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V
    :try_end_1b
    .catchall {:try_start_6 .. :try_end_1b} :catchall_1d

    .line 7
    :goto_1b
    monitor-exit p0

    :goto_1c
    return-object v0

    :catchall_1d
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized j()V
    .registers 2

    monitor-enter p0

    .line 1
    :try_start_1
    invoke-virtual {p0}, Ly2/g;->k()Z

    move-result v0
    :try_end_5
    .catchall {:try_start_1 .. :try_end_5} :catchall_16

    if-nez v0, :cond_9

    monitor-exit p0

    return-void

    :cond_9
    const/4 v0, 0x3

    .line 2
    :try_start_a
    sput v0, Ly2/g;->debugStatus:I

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Ly2/k;->_queue:Ljava/lang/Object;

    .line 4
    iput-object v0, p0, Ly2/k;->_delayed:Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_14
    .catchall {:try_start_a .. :try_end_14} :catchall_16

    .line 6
    monitor-exit p0

    return-void

    :catchall_16
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final k()Z
    .registers 3

    .line 1
    sget v0, Ly2/g;->debugStatus:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_b

    const/4 v1, 0x3

    if-ne v0, v1, :cond_9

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

.method public run()V
    .registers 13

    .line 1
    sget-object v0, Ly2/q;->b:Ly2/q;

    .line 2
    sget-object v0, Ly2/q;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v0, p0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    const/4 v0, 0x0

    .line 3
    :try_start_8
    monitor-enter p0
    :try_end_9
    .catchall {:try_start_8 .. :try_end_9} :catchall_84

    .line 4
    :try_start_9
    invoke-virtual {p0}, Ly2/g;->k()Z

    move-result v1
    :try_end_d
    .catchall {:try_start_9 .. :try_end_d} :catchall_81

    if-eqz v1, :cond_12

    const/4 v1, 0x0

    :try_start_10
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_10 .. :try_end_11} :catchall_84

    goto :goto_19

    :cond_12
    const/4 v1, 0x1

    .line 5
    :try_start_13
    sput v1, Ly2/g;->debugStatus:I

    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_18
    .catchall {:try_start_13 .. :try_end_18} :catchall_81

    .line 7
    :try_start_18
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_18 .. :try_end_19} :catchall_84

    :goto_19
    if-nez v1, :cond_2a

    .line 8
    sput-object v0, Ly2/g;->_thread:Ljava/lang/Thread;

    .line 9
    invoke-virtual {p0}, Ly2/g;->j()V

    .line 10
    invoke-virtual {p0}, Ly2/k;->h()Z

    move-result v0

    if-nez v0, :cond_29

    invoke-virtual {p0}, Ly2/g;->e()Ljava/lang/Thread;

    :cond_29
    return-void

    :cond_2a
    const-wide v1, 0x7fffffffffffffffL

    move-wide v3, v1

    .line 11
    :cond_30
    :goto_30
    :try_start_30
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 12
    invoke-virtual {p0}, Ly2/k;->i()J

    move-result-wide v5

    cmp-long v7, v5, v1

    const-wide/16 v8, 0x0

    if-nez v7, :cond_63

    .line 13
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v10

    cmp-long v7, v3, v1

    if-nez v7, :cond_48

    .line 14
    sget-wide v3, Ly2/g;->j:J
    :try_end_47
    .catchall {:try_start_30 .. :try_end_47} :catchall_84

    add-long/2addr v3, v10

    :cond_48
    sub-long v10, v3, v10

    cmp-long v7, v10, v8

    if-gtz v7, :cond_5d

    .line 15
    sput-object v0, Ly2/g;->_thread:Ljava/lang/Thread;

    .line 16
    invoke-virtual {p0}, Ly2/g;->j()V

    .line 17
    invoke-virtual {p0}, Ly2/k;->h()Z

    move-result v0

    if-nez v0, :cond_5c

    invoke-virtual {p0}, Ly2/g;->e()Ljava/lang/Thread;

    :cond_5c
    return-void

    :cond_5d
    cmp-long v7, v5, v10

    if-lez v7, :cond_64

    move-wide v5, v10

    goto :goto_64

    :cond_63
    move-wide v3, v1

    :cond_64
    :goto_64
    cmp-long v7, v5, v8

    if-lez v7, :cond_30

    .line 18
    :try_start_68
    invoke-virtual {p0}, Ly2/g;->k()Z

    move-result v7
    :try_end_6c
    .catchall {:try_start_68 .. :try_end_6c} :catchall_84

    if-eqz v7, :cond_7d

    .line 19
    sput-object v0, Ly2/g;->_thread:Ljava/lang/Thread;

    .line 20
    invoke-virtual {p0}, Ly2/g;->j()V

    .line 21
    invoke-virtual {p0}, Ly2/k;->h()Z

    move-result v0

    if-nez v0, :cond_7c

    invoke-virtual {p0}, Ly2/g;->e()Ljava/lang/Thread;

    :cond_7c
    return-void

    .line 22
    :cond_7d
    :try_start_7d
    invoke-static {p0, v5, v6}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(Ljava/lang/Object;J)V

    goto :goto_30

    :catchall_81
    move-exception v1

    .line 23
    monitor-exit p0

    throw v1
    :try_end_84
    .catchall {:try_start_7d .. :try_end_84} :catchall_84

    :catchall_84
    move-exception v1

    .line 24
    sput-object v0, Ly2/g;->_thread:Ljava/lang/Thread;

    .line 25
    invoke-virtual {p0}, Ly2/g;->j()V

    .line 26
    invoke-virtual {p0}, Ly2/k;->h()Z

    move-result v0

    if-nez v0, :cond_93

    invoke-virtual {p0}, Ly2/g;->e()Ljava/lang/Thread;

    :cond_93
    throw v1
.end method
