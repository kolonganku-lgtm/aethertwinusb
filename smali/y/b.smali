###### Class y.b (y.b)
.class public final Ly/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly/b$c;
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final b:Ljava/lang/reflect/Field;

.field public static final c:Ljava/lang/reflect/Field;

.field public static final d:Ljava/lang/reflect/Method;

.field public static final e:Ljava/lang/reflect/Method;

.field public static final f:Ljava/lang/reflect/Method;

.field public static final g:Landroid/os/Handler;


# direct methods
.method public static constructor <clinit>()V
    .registers 9

    .line 1
    const-class v0, Landroid/app/Activity;

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v1, Ly/b;->g:Landroid/os/Handler;

    const/4 v1, 0x0

    :try_start_e
    const-string v2, "android.app.ActivityThread"

    .line 2
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2
    :try_end_14
    .catchall {:try_start_e .. :try_end_14} :catchall_15

    goto :goto_16

    :catchall_15
    move-object v2, v1

    .line 3
    :goto_16
    sput-object v2, Ly/b;->a:Ljava/lang/Class;

    const/4 v2, 0x1

    :try_start_19
    const-string v3, "mMainThread"

    .line 4
    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    .line 5
    invoke-virtual {v3, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_22
    .catchall {:try_start_19 .. :try_end_22} :catchall_23

    goto :goto_24

    :catchall_23
    move-object v3, v1

    .line 6
    :goto_24
    sput-object v3, Ly/b;->b:Ljava/lang/reflect/Field;

    :try_start_26
    const-string v3, "mToken"

    .line 7
    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    .line 8
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_2f
    .catchall {:try_start_26 .. :try_end_2f} :catchall_30

    goto :goto_31

    :catchall_30
    move-object v0, v1

    .line 9
    :goto_31
    sput-object v0, Ly/b;->c:Ljava/lang/reflect/Field;

    .line 10
    sget-object v0, Ly/b;->a:Ljava/lang/Class;

    const/4 v3, 0x3

    const-string v4, "performStopActivity"

    const/4 v5, 0x2

    const/4 v6, 0x0

    if-nez v0, :cond_3e

    :catchall_3c
    move-object v0, v1

    goto :goto_53

    :cond_3e
    :try_start_3e
    new-array v7, v3, [Ljava/lang/Class;

    .line 11
    const-class v8, Landroid/os/IBinder;

    aput-object v8, v7, v6

    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v2

    const-class v8, Ljava/lang/String;

    aput-object v8, v7, v5

    invoke-virtual {v0, v4, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 12
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Method;->setAccessible(Z)V
    :try_end_53
    .catchall {:try_start_3e .. :try_end_53} :catchall_3c

    .line 13
    :goto_53
    sput-object v0, Ly/b;->d:Ljava/lang/reflect/Method;

    .line 14
    sget-object v0, Ly/b;->a:Ljava/lang/Class;

    if-nez v0, :cond_5b

    :catchall_59
    move-object v0, v1

    goto :goto_6c

    :cond_5b
    :try_start_5b
    new-array v7, v5, [Ljava/lang/Class;

    .line 15
    const-class v8, Landroid/os/IBinder;

    aput-object v8, v7, v6

    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v2

    invoke-virtual {v0, v4, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Method;->setAccessible(Z)V
    :try_end_6c
    .catchall {:try_start_5b .. :try_end_6c} :catchall_59

    .line 17
    :goto_6c
    sput-object v0, Ly/b;->e:Ljava/lang/reflect/Method;

    .line 18
    sget-object v0, Ly/b;->a:Ljava/lang/Class;

    .line 19
    invoke-static {}, Ly/b;->a()Z

    move-result v4

    if-eqz v4, :cond_ad

    if-nez v0, :cond_79

    goto :goto_ad

    :cond_79
    :try_start_79
    const-string v4, "requestRelaunchActivity"

    const/16 v7, 0x9

    new-array v7, v7, [Ljava/lang/Class;

    .line 20
    const-class v8, Landroid/os/IBinder;

    aput-object v8, v7, v6

    const-class v6, Ljava/util/List;

    aput-object v6, v7, v2

    const-class v6, Ljava/util/List;

    aput-object v6, v7, v5

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v5, v7, v3

    const/4 v3, 0x4

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v7, v3

    const/4 v3, 0x5

    const-class v6, Landroid/content/res/Configuration;

    aput-object v6, v7, v3

    const/4 v3, 0x6

    const-class v6, Landroid/content/res/Configuration;

    aput-object v6, v7, v3

    const/4 v3, 0x7

    aput-object v5, v7, v3

    const/16 v3, 0x8

    aput-object v5, v7, v3

    invoke-virtual {v0, v4, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Method;->setAccessible(Z)V
    :try_end_ac
    .catchall {:try_start_79 .. :try_end_ac} :catchall_ad

    move-object v1, v0

    .line 22
    :catchall_ad
    :cond_ad
    :goto_ad
    sput-object v1, Ly/b;->f:Ljava/lang/reflect/Method;

    return-void
.end method

.method public static a()Z
    .registers 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-eq v0, v1, :cond_d

    const/16 v1, 0x1b

    if-ne v0, v1, :cond_b

    goto :goto_d

    :cond_b
    const/4 v0, 0x0

    goto :goto_e

    :cond_d
    :goto_d
    const/4 v0, 0x1

    :goto_e
    return v0
.end method

.method public static b(Landroid/app/Activity;)Z
    .registers 11

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x1

    const/16 v2, 0x1c

    if-lt v0, v2, :cond_b

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V

    return v1

    .line 3
    :cond_b
    invoke-static {}, Ly/b;->a()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_17

    sget-object v0, Ly/b;->f:Ljava/lang/reflect/Method;

    if-nez v0, :cond_17

    return v2

    .line 4
    :cond_17
    sget-object v0, Ly/b;->e:Ljava/lang/reflect/Method;

    if-nez v0, :cond_20

    sget-object v0, Ly/b;->d:Ljava/lang/reflect/Method;

    if-nez v0, :cond_20

    return v2

    .line 5
    :cond_20
    :try_start_20
    sget-object v0, Ly/b;->c:Ljava/lang/reflect/Field;

    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_29

    return v2

    .line 6
    :cond_29
    sget-object v3, Ly/b;->b:Ljava/lang/reflect/Field;

    invoke-virtual {v3, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_32

    return v2

    .line 7
    :cond_32
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v4

    .line 8
    new-instance v5, Ly/b$c;

    invoke-direct {v5, p0}, Ly/b$c;-><init>(Landroid/app/Activity;)V

    .line 9
    invoke-virtual {v4, v5}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 10
    sget-object v6, Ly/b;->g:Landroid/os/Handler;

    new-instance v7, Ly/b$a;

    invoke-direct {v7, v5, v0}, Ly/b$a;-><init>(Ly/b$c;Ljava/lang/Object;)V

    invoke-virtual {v6, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_48
    .catchall {:try_start_20 .. :try_end_48} :catchall_91

    .line 11
    :try_start_48
    invoke-static {}, Ly/b;->a()Z

    move-result v7

    if-eqz v7, :cond_79

    .line 12
    sget-object p0, Ly/b;->f:Ljava/lang/reflect/Method;

    const/16 v7, 0x9

    new-array v7, v7, [Ljava/lang/Object;

    aput-object v0, v7, v2

    const/4 v0, 0x0

    aput-object v0, v7, v1

    const/4 v8, 0x2

    aput-object v0, v7, v8

    const/4 v8, 0x3

    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    aput-object v9, v7, v8

    const/4 v8, 0x4

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    aput-object v9, v7, v8

    const/4 v8, 0x5

    aput-object v0, v7, v8

    const/4 v8, 0x6

    aput-object v0, v7, v8

    const/4 v0, 0x7

    aput-object v9, v7, v0

    const/16 v0, 0x8

    aput-object v9, v7, v0

    .line 14
    invoke-virtual {p0, v3, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7c

    .line 15
    :cond_79
    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V
    :try_end_7c
    .catchall {:try_start_48 .. :try_end_7c} :catchall_85

    .line 16
    :goto_7c
    :try_start_7c
    new-instance p0, Ly/b$b;

    invoke-direct {p0, v4, v5}, Ly/b$b;-><init>(Landroid/app/Application;Ly/b$c;)V

    invoke-virtual {v6, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return v1

    :catchall_85
    move-exception p0

    sget-object v0, Ly/b;->g:Landroid/os/Handler;

    new-instance v1, Ly/b$b;

    invoke-direct {v1, v4, v5}, Ly/b$b;-><init>(Landroid/app/Application;Ly/b$c;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    throw p0
    :try_end_91
    .catchall {:try_start_7c .. :try_end_91} :catchall_91

    :catchall_91
    return v2
.end method

###### Class y.b.a (y.b$a)
.class public Ly/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly/b;->b(Landroid/app/Activity;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Ly/b$c;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ly/b$c;Ljava/lang/Object;)V
    .registers 3

    .line 1
    iput-object p1, p0, Ly/b$a;->d:Ly/b$c;

    iput-object p2, p0, Ly/b$a;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Ly/b$a;->d:Ly/b$c;

    iget-object v1, p0, Ly/b$a;->e:Ljava/lang/Object;

    iput-object v1, v0, Ly/b$c;->a:Ljava/lang/Object;

    return-void
.end method

###### Class y.b.RunnableC0085b (y.b$b)
.class public Ly/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly/b;->b(Landroid/app/Activity;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroid/app/Application;

.field public final synthetic e:Ly/b$c;


# direct methods
.method public constructor <init>(Landroid/app/Application;Ly/b$c;)V
    .registers 3

    .line 1
    iput-object p1, p0, Ly/b$b;->d:Landroid/app/Application;

    iput-object p2, p0, Ly/b$b;->e:Ly/b$c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Ly/b$b;->d:Landroid/app/Application;

    iget-object v1, p0, Ly/b$b;->e:Ly/b$c;

    invoke-virtual {v0, v1}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void
.end method

###### Class y.b.c (y.b$c)
.class public final Ly/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Landroid/app/Activity;

.field public final c:I

.field public d:Z

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Ly/b$c;->d:Z

    .line 3
    iput-boolean v0, p0, Ly/b$c;->e:Z

    .line 4
    iput-boolean v0, p0, Ly/b$c;->f:Z

    .line 5
    iput-object p1, p0, Ly/b$c;->b:Landroid/app/Activity;

    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    iput p1, p0, Ly/b$c;->c:I

    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .registers 3

    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .registers 3

    .line 1
    iget-object v0, p0, Ly/b$c;->b:Landroid/app/Activity;

    if-ne v0, p1, :cond_a

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Ly/b$c;->b:Landroid/app/Activity;

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Ly/b$c;->e:Z

    :cond_a
    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .registers 7

    .line 1
    iget-boolean v0, p0, Ly/b$c;->e:Z

    if-eqz v0, :cond_42

    iget-boolean v0, p0, Ly/b$c;->f:Z

    if-nez v0, :cond_42

    iget-boolean v0, p0, Ly/b$c;->d:Z

    if-nez v0, :cond_42

    iget-object v0, p0, Ly/b$c;->a:Ljava/lang/Object;

    iget v1, p0, Ly/b$c;->c:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 2
    :try_start_12
    sget-object v4, Ly/b;->c:Ljava/lang/reflect/Field;

    invoke-virtual {v4, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_3b

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    if-eq v0, v1, :cond_21

    goto :goto_3b

    .line 4
    :cond_21
    sget-object v0, Ly/b;->b:Ljava/lang/reflect/Field;

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 5
    sget-object v0, Ly/b;->g:Landroid/os/Handler;

    new-instance v1, Ly/c;

    invoke-direct {v1, p1, v4}, Ly/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z
    :try_end_31
    .catchall {:try_start_12 .. :try_end_31} :catchall_33

    move v2, v3

    goto :goto_3b

    :catchall_33
    move-exception p1

    const-string v0, "ActivityRecreator"

    const-string v1, "Exception while fetching field values"

    .line 6
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_3b
    :goto_3b
    if-eqz v2, :cond_42

    .line 7
    iput-boolean v3, p0, Ly/b$c;->f:Z

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Ly/b$c;->a:Ljava/lang/Object;

    :cond_42
    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .registers 2

    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .registers 3

    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .registers 3

    .line 1
    iget-object v0, p0, Ly/b$c;->b:Landroid/app/Activity;

    if-ne v0, p1, :cond_7

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Ly/b$c;->d:Z

    :cond_7
    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .registers 2

    return-void
.end method
