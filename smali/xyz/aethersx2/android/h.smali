###### Class xyz.aethersx2.android.h (xyz.aethersx2.android.h)
.class public Lxyz/aethersx2/android/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/h$a;,
        Lxyz/aethersx2/android/h$b;
    }
.end annotation


# static fields
.field public static final g:Ljava/util/regex/Pattern;


# instance fields
.field public final a:I

.field public final b:J

.field public final c:J

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    const-string v0, "^([^ ]+) \\(([A-Fa-f0-9]{8})\\).([0-9]{2})\\.p2s$"

    .line 1
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lxyz/aethersx2/android/h;->g:Ljava/util/regex/Pattern;

    return-void
.end method

.method public constructor <init>(IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lxyz/aethersx2/android/h;->a:I

    .line 3
    iput-wide p2, p0, Lxyz/aethersx2/android/h;->b:J

    .line 4
    iput-wide p4, p0, Lxyz/aethersx2/android/h;->c:J

    .line 5
    iput-object p6, p0, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    .line 6
    iput-object p7, p0, Lxyz/aethersx2/android/h;->e:Ljava/lang/String;

    .line 7
    iput-object p8, p0, Lxyz/aethersx2/android/h;->f:Ljava/lang/String;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;IZ)Ljava/util/List;
    .registers 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "IZ)",
            "Ljava/util/List<",
            "Lxyz/aethersx2/android/h;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    const/4 v3, 0x2

    .line 2
    invoke-static {v2, v3}, Ljava/text/DateFormat;->getDateTimeInstance(II)Ljava/text/DateFormat;

    move-result-object v3

    move v13, v2

    :goto_e
    const/16 v4, 0xa

    if-gt v13, v4, :cond_7f

    move-object/from16 v14, p1

    move/from16 v15, p2

    .line 3
    invoke-static {v14, v15, v13}, Lxyz/aethersx2/android/NativeLibrary;->getSaveStatePath(Ljava/lang/String;II)Ljava/nio/file/Path;

    move-result-object v4

    invoke-interface {v4}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object v10

    .line 4
    new-instance v4, Ljava/io/File;

    invoke-direct {v4, v10}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v5

    if-lez v13, :cond_3a

    const v6, 0x7f100123

    const/4 v7, 0x1

    new-array v7, v7, [Ljava/lang/Object;

    .line 6
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    aput-object v8, v7, v2

    invoke-virtual {v0, v6, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    goto :goto_41

    :cond_3a
    const v6, 0x7f100125

    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    :goto_41
    move-object v11, v6

    if-nez v5, :cond_60

    if-eqz p3, :cond_7b

    .line 7
    new-instance v12, Lxyz/aethersx2/android/h;

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const v4, 0x7f100124

    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v16

    move-object v4, v12

    move v5, v13

    move-object v2, v12

    move-object/from16 v12, v16

    invoke-direct/range {v4 .. v12}, Lxyz/aethersx2/android/h;-><init>(IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7b

    .line 8
    :cond_60
    invoke-virtual {v4}, Ljava/io/File;->lastModified()J

    move-result-wide v8

    .line 9
    new-instance v2, Ljava/util/Date;

    invoke-direct {v2, v8, v9}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v3, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v12

    .line 10
    new-instance v2, Lxyz/aethersx2/android/h;

    invoke-virtual {v4}, Ljava/io/File;->length()J

    move-result-wide v6

    move-object v4, v2

    move v5, v13

    invoke-direct/range {v4 .. v12}, Lxyz/aethersx2/android/h;-><init>(IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7b
    :goto_7b
    add-int/lit8 v13, v13, 0x1

    const/4 v2, 0x0

    goto :goto_e

    :cond_7f
    return-object v1
.end method

.method public static c(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .registers 4

    const/4 v0, 0x0

    .line 1
    :try_start_1
    new-instance v1, Ljava/util/zip/ZipFile;

    invoke-direct {v1, p0}, Ljava/util/zip/ZipFile;-><init>(Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_6} :catch_41

    :try_start_6
    const-string p0, "Screenshot.png"

    .line 2
    invoke-virtual {v1, p0}, Ljava/util/zip/ZipFile;->getEntry(Ljava/lang/String;)Ljava/util/zip/ZipEntry;

    move-result-object p0
    :try_end_c
    .catchall {:try_start_6 .. :try_end_c} :catchall_37

    if-nez p0, :cond_12

    .line 3
    :try_start_e
    invoke-virtual {v1}, Ljava/util/zip/ZipFile;->close()V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_11} :catch_41

    return-object v0

    .line 4
    :cond_12
    :try_start_12
    invoke-virtual {v1, p0}, Ljava/util/zip/ZipFile;->getInputStream(Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;

    move-result-object p0
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_16} :catch_2f
    .catchall {:try_start_12 .. :try_end_16} :catchall_37

    .line 5
    :try_start_16
    invoke-static {p0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v2
    :try_end_1a
    .catchall {:try_start_16 .. :try_end_1a} :catchall_23

    if-eqz p0, :cond_1f

    .line 6
    :try_start_1c
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1f} :catch_2f
    .catchall {:try_start_1c .. :try_end_1f} :catchall_37

    .line 7
    :cond_1f
    :try_start_1f
    invoke-virtual {v1}, Ljava/util/zip/ZipFile;->close()V
    :try_end_22
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_22} :catch_41

    return-object v2

    :catchall_23
    move-exception v2

    if-eqz p0, :cond_2e

    .line 8
    :try_start_26
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_29
    .catchall {:try_start_26 .. :try_end_29} :catchall_2a

    goto :goto_2e

    :catchall_2a
    move-exception p0

    :try_start_2b
    invoke-virtual {v2, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_2e
    :goto_2e
    throw v2
    :try_end_2f
    .catch Ljava/lang/Exception; {:try_start_2b .. :try_end_2f} :catch_2f
    .catchall {:try_start_2b .. :try_end_2f} :catchall_37

    :catch_2f
    move-exception p0

    .line 9
    :try_start_30
    invoke-virtual {p0}, Ljava/lang/Exception;->printStackTrace()V
    :try_end_33
    .catchall {:try_start_30 .. :try_end_33} :catchall_37

    .line 10
    :try_start_33
    invoke-virtual {v1}, Ljava/util/zip/ZipFile;->close()V
    :try_end_36
    .catch Ljava/lang/Exception; {:try_start_33 .. :try_end_36} :catch_41

    return-object v0

    :catchall_37
    move-exception p0

    .line 11
    :try_start_38
    invoke-virtual {v1}, Ljava/util/zip/ZipFile;->close()V
    :try_end_3b
    .catchall {:try_start_38 .. :try_end_3b} :catchall_3c

    goto :goto_40

    :catchall_3c
    move-exception v1

    :try_start_3d
    invoke-virtual {p0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_40
    throw p0
    :try_end_41
    .catch Ljava/lang/Exception; {:try_start_3d .. :try_end_41} :catch_41

    :catch_41
    move-exception p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/Exception;->printStackTrace()V

    return-object v0
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/String;

    invoke-static {v0, v1}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object v0

    invoke-interface {v0}, Ljava/nio/file/Path;->getFileName()Ljava/nio/file/Path;

    move-result-object v0

    invoke-interface {v0}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object v0

    .line 2
    sget-object v1, Lxyz/aethersx2/android/h;->g:Ljava/util/regex/Pattern;

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    move-result v1

    if-nez v1, :cond_1f

    const/4 v0, 0x0

    return-object v0

    :cond_1f
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class xyz.aethersx2.android.h.a (xyz.aethersx2.android.h$a)
.class public Lxyz/aethersx2/android/h$a;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lxyz/aethersx2/android/h;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lxyz/aethersx2/android/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    new-instance v0, Landroid/util/LruCache;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lxyz/aethersx2/android/h$a;->f:Landroid/util/LruCache;

    .line 3
    iput-object p1, p0, Lxyz/aethersx2/android/h$a;->d:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Lxyz/aethersx2/android/h$a;->e:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public getCount()I
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/h$a;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/h$a;->e:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getItemId(I)J
    .registers 4

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .registers 11

    const/4 v0, 0x0

    if-nez p2, :cond_10

    .line 1
    iget-object p2, p0, Lxyz/aethersx2/android/h$a;->d:Landroid/content/Context;

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v1, 0x7f0c004c

    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    .line 2
    :cond_10
    iget-object p3, p0, Lxyz/aethersx2/android/h$a;->e:Ljava/util/List;

    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lxyz/aethersx2/android/h;

    iget-object p3, p0, Lxyz/aethersx2/android/h$a;->d:Landroid/content/Context;

    iget-object v1, p0, Lxyz/aethersx2/android/h$a;->f:Landroid/util/LruCache;

    sget-object v2, Lxyz/aethersx2/android/h;->g:Ljava/util/regex/Pattern;

    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const v2, 0x7f090127

    .line 4
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    const v3, 0x7f090205

    .line 5
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    const v4, 0x7f09022f

    .line 6
    invoke-virtual {p2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/TextView;

    const v5, 0x7f0800bf

    .line 7
    invoke-virtual {p3, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    invoke-virtual {v2, p3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 8
    monitor-enter v2

    .line 9
    :try_start_47
    iget-object p3, p1, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    invoke-virtual {v2, p3}, Landroid/widget/ImageView;->setTag(Ljava/lang/Object;)V

    .line 10
    iget-object p3, p1, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    if-eqz p3, :cond_63

    .line 11
    new-instance p3, Lxyz/aethersx2/android/h$b;

    iget-object v5, p1, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    invoke-direct {p3, v2, v1, v5}, Lxyz/aethersx2/android/h$b;-><init>(Landroid/widget/ImageView;Landroid/util/LruCache;Ljava/lang/String;)V

    sget-object v1, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/String;

    iget-object v6, p1, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    aput-object v6, v5, v0

    .line 12
    invoke-virtual {p3, v1, v5}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 13
    :cond_63
    monitor-exit v2
    :try_end_64
    .catchall {:try_start_47 .. :try_end_64} :catchall_6f

    .line 14
    iget-object p3, p1, Lxyz/aethersx2/android/h;->e:Ljava/lang/String;

    invoke-virtual {v3, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    iget-object p1, p1, Lxyz/aethersx2/android/h;->f:Ljava/lang/String;

    invoke-virtual {v4, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-object p2

    :catchall_6f
    move-exception p1

    .line 16
    :try_start_70
    monitor-exit v2
    :try_end_71
    .catchall {:try_start_70 .. :try_end_71} :catchall_6f

    throw p1
.end method

###### Class xyz.aethersx2.android.h.b (xyz.aethersx2.android.h$b)
.class public Lxyz/aethersx2/android/h$b;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/String;",
        "Ljava/lang/Void;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/ImageView;",
            ">;"
        }
    .end annotation
.end field

.field public b:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Landroid/util/LruCache;Ljava/lang/String;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/ImageView;",
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lxyz/aethersx2/android/h$b;->a:Ljava/lang/ref/WeakReference;

    .line 3
    iput-object p2, p0, Lxyz/aethersx2/android/h$b;->b:Landroid/util/LruCache;

    .line 4
    iput-object p3, p0, Lxyz/aethersx2/android/h$b;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    check-cast p1, [Ljava/lang/String;

    .line 2
    iget-object p1, p0, Lxyz/aethersx2/android/h$b;->b:Landroid/util/LruCache;

    if-nez p1, :cond_d

    .line 3
    iget-object p1, p0, Lxyz/aethersx2/android/h$b;->c:Ljava/lang/String;

    invoke-static {p1}, Lxyz/aethersx2/android/h;->c(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p1

    goto :goto_42

    .line 4
    :cond_d
    monitor-enter p1

    .line 5
    :try_start_e
    iget-object v0, p0, Lxyz/aethersx2/android/h$b;->b:Landroid/util/LruCache;

    iget-object v1, p0, Lxyz/aethersx2/android/h$b;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    if-eqz v0, :cond_1d

    .line 6
    monitor-exit p1

    move-object p1, v0

    goto :goto_42

    .line 7
    :cond_1d
    monitor-exit p1
    :try_end_1e
    .catchall {:try_start_e .. :try_end_1e} :catchall_46

    .line 8
    iget-object p1, p0, Lxyz/aethersx2/android/h$b;->c:Ljava/lang/String;

    invoke-static {p1}, Lxyz/aethersx2/android/h;->c(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p1

    if-nez p1, :cond_28

    const/4 p1, 0x0

    goto :goto_42

    .line 9
    :cond_28
    iget-object v0, p0, Lxyz/aethersx2/android/h$b;->b:Landroid/util/LruCache;

    monitor-enter v0

    .line 10
    :try_start_2b
    iget-object v1, p0, Lxyz/aethersx2/android/h$b;->b:Landroid/util/LruCache;

    iget-object v2, p0, Lxyz/aethersx2/android/h$b;->c:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Bitmap;

    if-eqz v1, :cond_3a

    .line 11
    monitor-exit v0

    move-object p1, v1

    goto :goto_42

    .line 12
    :cond_3a
    iget-object v1, p0, Lxyz/aethersx2/android/h$b;->b:Landroid/util/LruCache;

    iget-object v2, p0, Lxyz/aethersx2/android/h$b;->c:Ljava/lang/String;

    invoke-virtual {v1, v2, p1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    monitor-exit v0

    :goto_42
    return-object p1

    :catchall_43
    move-exception p1

    monitor-exit v0
    :try_end_45
    .catchall {:try_start_2b .. :try_end_45} :catchall_43

    throw p1

    :catchall_46
    move-exception v0

    .line 14
    :try_start_47
    monitor-exit p1
    :try_end_48
    .catchall {:try_start_47 .. :try_end_48} :catchall_46

    throw v0
.end method

.method public onPostExecute(Ljava/lang/Object;)V
    .registers 5

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    if-nez p1, :cond_5

    goto :goto_24

    .line 2
    :cond_5
    iget-object v0, p0, Lxyz/aethersx2/android/h$b;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    if-eqz v0, :cond_24

    .line 3
    monitor-enter v0

    .line 4
    :try_start_10
    iget-object v1, p0, Lxyz/aethersx2/android/h$b;->c:Ljava/lang/String;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getTag()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f

    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 6
    :cond_1f
    monitor-exit v0

    goto :goto_24

    :catchall_21
    move-exception p1

    monitor-exit v0
    :try_end_23
    .catchall {:try_start_10 .. :try_end_23} :catchall_21

    throw p1

    :cond_24
    :goto_24
    return-void
.end method
