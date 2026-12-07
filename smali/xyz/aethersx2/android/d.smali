###### Class xyz.aethersx2.android.d (xyz.aethersx2.android.d)
.class public Lxyz/aethersx2/android/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/d$b;,
        Lxyz/aethersx2/android/d$c;
    }
.end annotation


# instance fields
.field public final a:Landroid/app/Activity;

.field public b:[Lxyz/aethersx2/android/GameListEntry;

.field public final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lxyz/aethersx2/android/d$c;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lxyz/aethersx2/android/GameListEntry;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/lang/String;

.field public g:Lxyz/aethersx2/android/GameListEntry$c;

.field public h:Z


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .registers 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lxyz/aethersx2/android/d;->c:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lxyz/aethersx2/android/d;->d:Ljava/util/ArrayList;

    .line 4
    new-instance v1, Landroid/util/LruCache;

    const/16 v2, 0x64

    invoke-direct {v1, v2}, Landroid/util/LruCache;-><init>(I)V

    iput-object v1, p0, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    .line 5
    iput-object v0, p0, Lxyz/aethersx2/android/d;->f:Ljava/lang/String;

    .line 6
    sget-object v0, Lxyz/aethersx2/android/GameListEntry$c;->d:Lxyz/aethersx2/android/GameListEntry$c;

    iput-object v0, p0, Lxyz/aethersx2/android/d;->g:Lxyz/aethersx2/android/GameListEntry$c;

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lxyz/aethersx2/android/d;->h:Z

    .line 8
    iput-object p1, p0, Lxyz/aethersx2/android/d;->a:Landroid/app/Activity;

    new-array p1, v0, [Lxyz/aethersx2/android/GameListEntry;

    .line 9
    iput-object p1, p0, Lxyz/aethersx2/android/d;->b:[Lxyz/aethersx2/android/GameListEntry;

    return-void
.end method


# virtual methods
.method public a()V
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/d;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_16

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lxyz/aethersx2/android/d$c;

    .line 2
    invoke-interface {v1}, Lxyz/aethersx2/android/d$c;->c()V

    goto :goto_6

    :cond_16
    return-void
.end method

.method public b(Lxyz/aethersx2/android/GameListEntry;Landroid/widget/ImageView;Z)V
    .registers 12

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    monitor-enter v0

    .line 2
    :try_start_3
    iget-object v1, p0, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Bitmap;

    .line 3
    monitor-exit v0
    :try_end_10
    .catchall {:try_start_3 .. :try_end_10} :catchall_5f

    if-eqz v1, :cond_16

    .line 4
    invoke-virtual {p2, v1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-void

    .line 5
    :cond_16
    iget-object v0, p0, Lxyz/aethersx2/android/d;->a:Landroid/app/Activity;

    invoke-virtual {p1, p3}, Lxyz/aethersx2/android/GameListEntry;->getTypeDrawableId(Z)I

    move-result v1

    sget-object v2, Lz/a;->a:Ljava/lang/Object;

    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 7
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 8
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getCoverPath()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_49

    if-eqz p3, :cond_48

    .line 9
    new-instance p3, Le3/q0;

    iget-object v3, p0, Lxyz/aethersx2/android/d;->a:Landroid/app/Activity;

    iget-object v4, p0, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object v6

    .line 10
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getTitle()Ljava/lang/String;

    move-result-object v7

    move-object v2, p3

    move-object v5, p2

    invoke-direct/range {v2 .. v7}, Le3/q0;-><init>(Landroid/content/Context;Landroid/util/LruCache;Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    new-array p2, v1, [Ljava/lang/Void;

    invoke-virtual {p3, p1, p2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    :cond_48
    return-void

    .line 11
    :cond_49
    new-instance p3, Le3/r0;

    iget-object v2, p0, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p2, v2, p1}, Le3/r0;-><init>(Landroid/widget/ImageView;Landroid/util/LruCache;Ljava/lang/String;)V

    sget-object p1, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    const/4 p2, 0x1

    new-array p2, p2, [Ljava/lang/String;

    aput-object v0, p2, v1

    invoke-virtual {p3, p1, p2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void

    :catchall_5f
    move-exception p1

    .line 12
    :try_start_60
    monitor-exit v0
    :try_end_61
    .catchall {:try_start_60 .. :try_end_61} :catchall_5f

    throw p1
.end method

.method public c(Z)V
    .registers 4

    .line 1
    new-instance v0, Lxyz/aethersx2/android/AndroidProgressCallback;

    iget-object v1, p0, Lxyz/aethersx2/android/d;->a:Landroid/app/Activity;

    invoke-direct {v0, v1}, Lxyz/aethersx2/android/AndroidProgressCallback;-><init>(Landroid/app/Activity;)V

    .line 2
    new-instance v1, Le3/m0;

    invoke-direct {v1, p0, p1, v0}, Le3/m0;-><init>(Lxyz/aethersx2/android/d;ZLxyz/aethersx2/android/AndroidProgressCallback;)V

    invoke-static {v1}, Landroid/os/AsyncTask;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final d()V
    .registers 9

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/d;->h:Z

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/d;->f:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_f

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_f

    const/4 v1, 0x1

    goto :goto_10

    :cond_f
    move v1, v2

    :goto_10
    if-nez v0, :cond_1f

    if-nez v1, :cond_1f

    .line 3
    iget-object v0, p0, Lxyz/aethersx2/android/d;->d:Ljava/util/ArrayList;

    if-eqz v0, :cond_1e

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lxyz/aethersx2/android/d;->d:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {p0}, Lxyz/aethersx2/android/d;->a()V

    :cond_1e
    return-void

    .line 6
    :cond_1f
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, Lxyz/aethersx2/android/d;->d:Ljava/util/ArrayList;

    .line 7
    iget-object v3, p0, Lxyz/aethersx2/android/d;->b:[Lxyz/aethersx2/android/GameListEntry;

    array-length v4, v3

    :goto_29
    if-ge v2, v4, :cond_4b

    aget-object v5, v3, v2

    if-eqz v0, :cond_38

    .line 8
    invoke-virtual {v5}, Lxyz/aethersx2/android/GameListEntry;->getType()Lxyz/aethersx2/android/GameListEntry$c;

    move-result-object v6

    iget-object v7, p0, Lxyz/aethersx2/android/d;->g:Lxyz/aethersx2/android/GameListEntry$c;

    if-eq v6, v7, :cond_38

    goto :goto_48

    :cond_38
    if-eqz v1, :cond_43

    .line 9
    iget-object v6, p0, Lxyz/aethersx2/android/d;->f:Ljava/lang/String;

    invoke-virtual {v5, v6}, Lxyz/aethersx2/android/GameListEntry;->titleMatchesForSearch(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_43

    goto :goto_48

    .line 10
    :cond_43
    iget-object v6, p0, Lxyz/aethersx2/android/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_48
    add-int/lit8 v2, v2, 0x1

    goto :goto_29

    .line 11
    :cond_4b
    invoke-virtual {p0}, Lxyz/aethersx2/android/d;->a()V

    return-void
.end method

###### Class xyz.aethersx2.android.d.a (xyz.aethersx2.android.d$a)
.class public synthetic Lxyz/aethersx2/android/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation

###### Class xyz.aethersx2.android.d.b (xyz.aethersx2.android.d$b)
.class public Lxyz/aethersx2/android/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lxyz/aethersx2/android/GameListEntry;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/d;Lxyz/aethersx2/android/d$a;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .registers 3

    .line 1
    check-cast p1, Lxyz/aethersx2/android/GameListEntry;

    check-cast p2, Lxyz/aethersx2/android/GameListEntry;

    .line 2
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getTitle()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Lxyz/aethersx2/android/GameListEntry;->getTitle()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

###### Class xyz.aethersx2.android.d.c (xyz.aethersx2.android.d$c)
.class public interface abstract Lxyz/aethersx2/android/d$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "c"
.end annotation


# virtual methods
.method public abstract c()V
.end method

###### Class e3.m0 (e3.m0)
.class public final synthetic Le3/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Lxyz/aethersx2/android/d;

.field public final synthetic e:Z

.field public final synthetic f:Lxyz/aethersx2/android/AndroidProgressCallback;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/d;ZLxyz/aethersx2/android/AndroidProgressCallback;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/m0;->d:Lxyz/aethersx2/android/d;

    iput-boolean p2, p0, Le3/m0;->e:Z

    iput-object p3, p0, Le3/m0;->f:Lxyz/aethersx2/android/AndroidProgressCallback;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 6

    iget-object v0, p0, Le3/m0;->d:Lxyz/aethersx2/android/d;

    iget-boolean v1, p0, Le3/m0;->e:Z

    iget-object v2, p0, Le3/m0;->f:Lxyz/aethersx2/android/AndroidProgressCallback;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    invoke-static {v1, v2}, Lxyz/aethersx2/android/NativeLibrary;->refreshGameList(ZLxyz/aethersx2/android/AndroidProgressCallback;)V

    .line 2
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getGameListEntries()[Lxyz/aethersx2/android/GameListEntry;

    move-result-object v1

    .line 3
    new-instance v3, Lxyz/aethersx2/android/d$b;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v4}, Lxyz/aethersx2/android/d$b;-><init>(Lxyz/aethersx2/android/d;Lxyz/aethersx2/android/d$a;)V

    invoke-static {v1, v3}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 4
    iget-object v3, v0, Lxyz/aethersx2/android/d;->a:Landroid/app/Activity;

    new-instance v4, Le3/i;

    invoke-direct {v4, v0, v2, v1}, Le3/i;-><init>(Lxyz/aethersx2/android/d;Lxyz/aethersx2/android/AndroidProgressCallback;[Lxyz/aethersx2/android/GameListEntry;)V

    invoke-virtual {v3, v4}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
