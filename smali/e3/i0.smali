###### Class e3.i0 (e3.i0)
.class public Le3/i0;
.super Ljava/lang/Thread;
.source "SourceFile"


# static fields
.field public static final synthetic i:I


# instance fields
.field public d:Lxyz/aethersx2/android/EmulationActivity;

.field public e:Ljava/lang/String;

.field public f:Z

.field public g:Z

.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/EmulationActivity;Ljava/lang/String;ZLjava/lang/String;)V
    .registers 11

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-string v3, "EmulationThread"

    const-wide/32 v4, 0x300000

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v5}, Ljava/lang/Thread;-><init>(Ljava/lang/ThreadGroup;Ljava/lang/Runnable;Ljava/lang/String;J)V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Le3/i0;->g:Z

    .line 3
    iput-object p1, p0, Le3/i0;->d:Lxyz/aethersx2/android/EmulationActivity;

    .line 4
    iput-object p2, p0, Le3/i0;->e:Ljava/lang/String;

    .line 5
    iput-boolean p3, p0, Le3/i0;->f:Z

    .line 6
    iput-object p4, p0, Le3/i0;->h:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    const/4 v0, -0x1

    .line 1
    :try_start_1
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_4} :catch_5

    goto :goto_1c

    :catch_5
    move-exception v0

    const-string v1, "EmulationThread"

    const-string v2, "Failed to set priority for emulation thread: "

    .line 2
    invoke-static {v2}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    :goto_1c
    iget-object v0, p0, Le3/i0;->d:Lxyz/aethersx2/android/EmulationActivity;

    iget-object v1, p0, Le3/i0;->e:Ljava/lang/String;

    iget-boolean v2, p0, Le3/i0;->f:Z

    iget-object v3, p0, Le3/i0;->h:Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, Lxyz/aethersx2/android/NativeLibrary;->runVMThread(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;)V

    const-string v0, "EmulationThread"

    const-string v1, "Emulation thread exiting."

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 5
    monitor-enter p0

    .line 6
    :try_start_2f
    iget-boolean v0, p0, Le3/i0;->g:Z

    if-eqz v0, :cond_3e

    .line 7
    iget-object v0, p0, Le3/i0;->d:Lxyz/aethersx2/android/EmulationActivity;

    .line 8
    new-instance v1, Le3/d0;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Le3/d0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    :cond_3e
    monitor-exit p0

    return-void

    :catchall_40
    move-exception v0

    monitor-exit p0
    :try_end_42
    .catchall {:try_start_2f .. :try_end_42} :catchall_40

    throw v0
.end method
