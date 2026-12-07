###### Class xyz.aethersx2.android.SaveStateManagerActivity (xyz.aethersx2.android.SaveStateManagerActivity)
.class public Lxyz/aethersx2/android/SaveStateManagerActivity;
.super Le/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/SaveStateManagerActivity$a;,
        Lxyz/aethersx2/android/SaveStateManagerActivity$b;
    }
.end annotation


# static fields
.field public static final synthetic s:I


# instance fields
.field public q:Landroidx/appcompat/widget/x;

.field public r:Lxyz/aethersx2/android/SaveStateManagerActivity$a;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Le/e;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .registers 5

    const/4 v0, 0x1

    if-eq p1, v0, :cond_7

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/q;->onActivityResult(IILandroid/content/Intent;)V

    return-void

    .line 2
    :cond_7
    invoke-virtual {p0}, Lxyz/aethersx2/android/SaveStateManagerActivity;->u()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .registers 5

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/q;->onCreate(Landroid/os/Bundle;)V

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    const v0, 0x7f0c0020

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 3
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const v0, 0x7f0901b3

    .line 4
    invoke-static {p1, v0}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v1, :cond_70

    .line 5
    new-instance v0, Landroidx/appcompat/widget/x;

    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-direct {v0, p1, v1}, Landroidx/appcompat/widget/x;-><init>(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 6
    iput-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->q:Landroidx/appcompat/widget/x;

    .line 7
    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 8
    invoke-virtual {p0, p1}, Le/e;->setContentView(Landroid/view/View;)V

    .line 9
    iget-object p1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->q:Landroidx/appcompat/widget/x;

    .line 10
    iget-object p1, p1, Landroidx/appcompat/widget/x;->a:Ljava/lang/Object;

    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 11
    new-instance v0, Le3/s;

    invoke-direct {v0, p0}, Le3/s;-><init>(Lxyz/aethersx2/android/SaveStateManagerActivity;)V

    invoke-virtual {p1, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$h;)V

    .line 12
    invoke-virtual {p0}, Le/e;->s()Le/a;

    move-result-object p1

    const/4 v0, 0x1

    if-eqz p1, :cond_41

    .line 13
    invoke-virtual {p1, v0}, Le/a;->m(Z)V

    .line 14
    :cond_41
    new-instance p1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;

    invoke-direct {p1, p0}, Lxyz/aethersx2/android/SaveStateManagerActivity$a;-><init>(Lxyz/aethersx2/android/SaveStateManagerActivity;)V

    iput-object p1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->r:Lxyz/aethersx2/android/SaveStateManagerActivity$a;

    .line 15
    iget-object p1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->q:Landroidx/appcompat/widget/x;

    iget-object p1, p1, Landroidx/appcompat/widget/x;->b:Ljava/lang/Object;

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 16
    invoke-direct {v1, v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(IZ)V

    .line 17
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 18
    iget-object p1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->q:Landroidx/appcompat/widget/x;

    iget-object p1, p1, Landroidx/appcompat/widget/x;->b:Ljava/lang/Object;

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Landroidx/recyclerview/widget/l;

    invoke-direct {v0}, Landroidx/recyclerview/widget/l;-><init>()V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$j;)V

    .line 19
    iget-object p1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->q:Landroidx/appcompat/widget/x;

    iget-object p1, p1, Landroidx/appcompat/widget/x;->b:Ljava/lang/Object;

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->r:Lxyz/aethersx2/android/SaveStateManagerActivity$a;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    return-void

    .line 20
    :cond_70
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    .line 21
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Missing required view with ID: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;)Z
    .registers 4

    .line 1
    invoke-virtual {p0}, Le/e;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    const v1, 0x7f0d0004

    invoke-virtual {v0, v1, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const/4 p1, 0x1

    return p1
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .registers 5

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const/4 v1, 0x1

    const v2, 0x102002c

    if-ne v0, v2, :cond_e

    .line 2
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    return v1

    .line 3
    :cond_e
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v2, 0x7f09015d

    if-ne v0, v2, :cond_1b

    .line 4
    invoke-virtual {p0}, Lxyz/aethersx2/android/SaveStateManagerActivity;->u()V

    return v1

    .line 5
    :cond_1b
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public final u()V
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->q:Landroidx/appcompat/widget/x;

    .line 2
    iget-object v0, v0, Landroidx/appcompat/widget/x;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x1

    .line 3
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 4
    iget-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->r:Lxyz/aethersx2/android/SaveStateManagerActivity$a;

    .line 5
    invoke-virtual {v0}, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->n()Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->e:Ljava/util/List;

    .line 6
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->b()V

    .line 7
    iget-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity;->q:Landroidx/appcompat/widget/x;

    .line 8
    iget-object v0, v0, Landroidx/appcompat/widget/x;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    return-void
.end method

###### Class xyz.aethersx2.android.SaveStateManagerActivity.a (xyz.aethersx2.android.SaveStateManagerActivity$a)
.class public Lxyz/aethersx2/android/SaveStateManagerActivity$a;
.super Landroidx/recyclerview/widget/RecyclerView$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SaveStateManagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$e<",
        "Lxyz/aethersx2/android/SaveStateManagerActivity$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Lxyz/aethersx2/android/SaveStateManagerActivity;

.field public final d:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lxyz/aethersx2/android/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/SaveStateManagerActivity;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    .line 2
    new-instance v0, Landroid/util/LruCache;

    const/16 v1, 0x64

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->d:Landroid/util/LruCache;

    .line 3
    iput-object p1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    .line 4
    invoke-virtual {p0}, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->n()Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->e:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public c()I
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public g(Landroidx/recyclerview/widget/RecyclerView$b0;I)V
    .registers 13

    .line 1
    check-cast p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->e:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lxyz/aethersx2/android/h;

    if-nez p2, :cond_e

    goto/16 :goto_a0

    .line 3
    :cond_e
    iget-object v0, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->w:Landroid/widget/ImageView;

    iget-object v1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    const v2, 0x7f0800bf

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 4
    iget-object v0, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->w:Landroid/widget/ImageView;

    monitor-enter v0

    .line 5
    :try_start_1f
    iget-object v1, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->w:Landroid/widget/ImageView;

    .line 6
    iget-object v2, p2, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    .line 7
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setTag(Ljava/lang/Object;)V

    .line 8
    iget-object v1, p2, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_42

    .line 9
    new-instance v1, Lxyz/aethersx2/android/h$b;

    iget-object v4, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->w:Landroid/widget/ImageView;

    iget-object v5, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->d:Landroid/util/LruCache;

    .line 10
    iget-object v6, p2, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    .line 11
    invoke-direct {v1, v4, v5, v6}, Lxyz/aethersx2/android/h$b;-><init>(Landroid/widget/ImageView;Landroid/util/LruCache;Ljava/lang/String;)V

    sget-object v4, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    new-array v5, v3, [Ljava/lang/String;

    .line 12
    iget-object v6, p2, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    aput-object v6, v5, v2

    .line 13
    invoke-virtual {v1, v4, v5}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 14
    :cond_42
    monitor-exit v0
    :try_end_43
    .catchall {:try_start_1f .. :try_end_43} :catchall_a1

    .line 15
    invoke-virtual {p2}, Lxyz/aethersx2/android/h;->b()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4e

    .line 16
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->lookupGameNameBySerial(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_50

    :cond_4e
    const-string v1, "Unknown Game"

    :goto_50
    const-string v4, "%.2f MB"

    new-array v5, v3, [Ljava/lang/Object;

    .line 17
    iget-wide v6, p2, Lxyz/aethersx2/android/h;->b:J

    long-to-double v6, v6

    const-wide/high16 v8, 0x4130000000000000L    # 1048576.0

    div-double/2addr v6, v8

    .line 18
    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    aput-object v6, v5, v2

    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    .line 19
    iget-object v5, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->x:Landroid/widget/TextView;

    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    iget-object v1, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->y:Landroid/widget/TextView;

    const-string v5, "%s %s (%s)"

    const/4 v6, 0x3

    new-array v6, v6, [Ljava/lang/Object;

    if-eqz v0, :cond_73

    goto :goto_75

    :cond_73
    const-string v0, "UNKNOWN"

    :goto_75
    aput-object v0, v6, v2

    .line 21
    iget-object v0, p2, Lxyz/aethersx2/android/h;->e:Ljava/lang/String;

    aput-object v0, v6, v3

    const/4 v0, 0x2

    aput-object v4, v6, v0

    .line 22
    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 23
    iget-object v0, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->z:Landroid/widget/TextView;

    .line 24
    iget-object v1, p2, Lxyz/aethersx2/android/h;->f:Ljava/lang/String;

    .line 25
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    iget-object v0, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->A:Landroid/widget/Button;

    new-instance v1, Le3/d1;

    invoke-direct {v1, p0, p2, v2}, Le3/d1;-><init>(Lxyz/aethersx2/android/SaveStateManagerActivity$a;Lxyz/aethersx2/android/h;I)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    iget-object p1, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->B:Landroid/widget/Button;

    new-instance v0, Le3/d1;

    invoke-direct {v0, p0, p2, v3}, Le3/d1;-><init>(Lxyz/aethersx2/android/SaveStateManagerActivity$a;Lxyz/aethersx2/android/h;I)V

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :goto_a0
    return-void

    :catchall_a1
    move-exception p1

    .line 28
    :try_start_a2
    monitor-exit v0
    :try_end_a3
    .catchall {:try_start_a2 .. :try_end_a3} :catchall_a1

    throw p1
.end method

.method public h(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$b0;
    .registers 6

    .line 1
    new-instance p2, Lxyz/aethersx2/android/SaveStateManagerActivity$b;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0c004d

    const/4 v2, 0x0

    .line 2
    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-direct {p2, p1}, Lxyz/aethersx2/android/SaveStateManagerActivity$b;-><init>(Landroid/view/View;)V

    return-object p2
.end method

.method public final n()Ljava/util/List;
    .registers 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lxyz/aethersx2/android/h;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    sget-object v2, Lxyz/aethersx2/android/h;->g:Ljava/util/regex/Pattern;

    .line 2
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const/4 v3, 0x0

    const/4 v4, 0x2

    .line 3
    invoke-static {v3, v4}, Ljava/text/DateFormat;->getDateTimeInstance(II)Ljava/text/DateFormat;

    move-result-object v4

    .line 4
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getSaveStateDirectory()Ljava/nio/file/Path;

    move-result-object v5

    .line 5
    invoke-interface {v5}, Ljava/nio/file/Path;->toFile()Ljava/io/File;

    move-result-object v5

    if-eqz v5, :cond_86

    .line 6
    invoke-virtual {v5}, Ljava/io/File;->isDirectory()Z

    move-result v6

    if-eqz v6, :cond_86

    .line 7
    invoke-virtual {v5}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v5

    array-length v6, v5

    move v7, v3

    :goto_27
    if-ge v7, v6, :cond_86

    aget-object v8, v5, v7

    .line 8
    invoke-virtual {v8}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v9

    .line 9
    sget-object v10, Lxyz/aethersx2/android/h;->g:Ljava/util/regex/Pattern;

    invoke-virtual {v10, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v9

    .line 10
    invoke-virtual {v9}, Ljava/util/regex/Matcher;->matches()Z

    move-result v10

    if-nez v10, :cond_3c

    goto :goto_83

    :cond_3c
    const/4 v10, 0x3

    .line 11
    :try_start_3d
    invoke-virtual {v9, v10}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v11

    if-lez v11, :cond_5c

    const v9, 0x7f100123

    const/4 v10, 0x1

    new-array v10, v10, [Ljava/lang/Object;

    .line 12
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    aput-object v12, v10, v3

    invoke-virtual {v1, v9, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    goto :goto_63

    :cond_5c
    const v9, 0x7f100125

    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    :goto_63
    move-object/from16 v17, v9

    .line 13
    invoke-virtual {v8}, Ljava/io/File;->lastModified()J

    move-result-wide v14

    .line 14
    new-instance v9, Ljava/util/Date;

    invoke-direct {v9, v14, v15}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v4, v9}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v18

    .line 15
    new-instance v9, Lxyz/aethersx2/android/h;

    invoke-virtual {v8}, Ljava/io/File;->length()J

    move-result-wide v12

    invoke-virtual {v8}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v16

    move-object v10, v9

    invoke-direct/range {v10 .. v18}, Lxyz/aethersx2/android/h;-><init>(IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_83
    .catch Ljava/lang/NumberFormatException; {:try_start_3d .. :try_end_83} :catch_83

    :catch_83
    :goto_83
    add-int/lit8 v7, v7, 0x1

    goto :goto_27

    .line 16
    :cond_86
    sget-object v1, Le3/e1;->a:Le3/e1;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->sort(Ljava/util/Comparator;)V

    return-object v2
.end method

###### Class e3.d1 (e3.d1)
.class public final synthetic Le3/d1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/SaveStateManagerActivity$a;

.field public final synthetic f:Lxyz/aethersx2/android/h;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/SaveStateManagerActivity$a;Lxyz/aethersx2/android/h;I)V
    .registers 4

    iput p3, p0, Le3/d1;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/d1;->e:Lxyz/aethersx2/android/SaveStateManagerActivity$a;

    iput-object p2, p0, Le3/d1;->f:Lxyz/aethersx2/android/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 8

    iget p1, p0, Le3/d1;->d:I

    packed-switch p1, :pswitch_data_b6

    goto :goto_38

    :pswitch_6
    iget-object p1, p0, Le3/d1;->e:Lxyz/aethersx2/android/SaveStateManagerActivity$a;

    iget-object v0, p0, Le3/d1;->f:Lxyz/aethersx2/android/h;

    .line 1
    new-instance v1, Landroidx/appcompat/app/d$a;

    iget-object v2, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    invoke-direct {v1, v2}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    const v2, 0x7f100040

    .line 2
    invoke-virtual {v1, v2}, Landroidx/appcompat/app/d$a;->h(I)Landroidx/appcompat/app/d$a;

    const v2, 0x7f10003f

    .line 3
    invoke-virtual {v1, v2}, Landroidx/appcompat/app/d$a;->b(I)Landroidx/appcompat/app/d$a;

    .line 4
    new-instance v2, Le3/l;

    invoke-direct {v2, p1, v0}, Le3/l;-><init>(Lxyz/aethersx2/android/SaveStateManagerActivity$a;Lxyz/aethersx2/android/h;)V

    const p1, 0x7f10005f

    invoke-virtual {v1, p1, v2}, Landroidx/appcompat/app/d$a;->e(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 5
    sget-object p1, Le3/d;->u:Le3/d;

    const v0, 0x7f10005b

    invoke-virtual {v1, v0, p1}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 6
    invoke-virtual {v1}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void

    .line 7
    :goto_38
    iget-object p1, p0, Le3/d1;->e:Lxyz/aethersx2/android/SaveStateManagerActivity$a;

    iget-object v0, p0, Le3/d1;->f:Lxyz/aethersx2/android/h;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-virtual {v0}, Lxyz/aethersx2/android/h;->b()Ljava/lang/String;

    move-result-object v1

    .line 9
    iget-object v2, v0, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/String;

    invoke-static {v2, v4}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object v2

    invoke-interface {v2}, Ljava/nio/file/Path;->getFileName()Ljava/nio/file/Path;

    move-result-object v2

    invoke-interface {v2}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object v2

    .line 10
    sget-object v4, Lxyz/aethersx2/android/h;->g:Ljava/util/regex/Pattern;

    invoke-virtual {v4, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    .line 11
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    move-result v4

    if-nez v4, :cond_61

    goto :goto_6c

    :cond_61
    const/4 v4, 0x2

    .line 12
    :try_start_62
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0x10

    invoke-static {v2, v4}, Ljava/lang/Integer;->parseUnsignedInt(Ljava/lang/String;I)I

    move-result v3
    :try_end_6c
    .catch Ljava/lang/NumberFormatException; {:try_start_62 .. :try_end_6c} :catch_6c

    .line 13
    :catch_6c
    :goto_6c
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    const/4 v4, 0x1

    if-nez v2, :cond_a8

    if-nez v3, :cond_76

    goto :goto_a8

    .line 14
    :cond_76
    invoke-static {v1, v3}, Lxyz/aethersx2/android/NativeLibrary;->getPathForSerialAndCRC(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_8d

    .line 16
    iget-object p1, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    const v0, 0x7f100126

    invoke-static {p1, v0, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_b4

    .line 17
    :cond_8d
    new-instance v2, Landroid/content/Intent;

    iget-object v3, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    const-class v5, Lxyz/aethersx2/android/EmulationActivity;

    invoke-direct {v2, v3, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v3, "bootPath"

    .line 18
    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    iget-object v0, v0, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    const-string v1, "saveStatePath"

    .line 20
    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    iget-object p1, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    invoke-virtual {p1, v2, v4}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    goto :goto_b4

    .line 22
    :cond_a8
    :goto_a8
    iget-object p1, p1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    const v0, 0x7f100127

    invoke-static {p1, v0, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_b4
    return-void

    nop

    :pswitch_data_b6
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method

###### Class e3.e1 (e3.e1)
.class public final synthetic Le3/e1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# static fields
.field public static final synthetic a:Le3/e1;


# direct methods
.method public static synthetic constructor <clinit>()V
    .registers 1

    new-instance v0, Le3/e1;

    invoke-direct {v0}, Le3/e1;-><init>()V

    sput-object v0, Le3/e1;->a:Le3/e1;

    return-void
.end method

.method public synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .registers 5

    check-cast p1, Lxyz/aethersx2/android/h;

    check-cast p2, Lxyz/aethersx2/android/h;

    .line 1
    iget-wide v0, p2, Lxyz/aethersx2/android/h;->c:J

    iget-wide p1, p1, Lxyz/aethersx2/android/h;->c:J

    sub-long/2addr v0, p1

    const-wide/16 p1, 0x0

    cmp-long p1, v0, p1

    if-gez p1, :cond_11

    const/4 p1, -0x1

    goto :goto_16

    :cond_11
    if-lez p1, :cond_15

    const/4 p1, 0x1

    goto :goto_16

    :cond_15
    const/4 p1, 0x0

    :goto_16
    return p1
.end method

###### Class xyz.aethersx2.android.SaveStateManagerActivity.b (xyz.aethersx2.android.SaveStateManagerActivity$b)
.class public Lxyz/aethersx2/android/SaveStateManagerActivity$b;
.super Landroidx/recyclerview/widget/RecyclerView$b0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SaveStateManagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final A:Landroid/widget/Button;

.field public final B:Landroid/widget/Button;

.field public final w:Landroid/widget/ImageView;

.field public final x:Landroid/widget/TextView;

.field public final y:Landroid/widget/TextView;

.field public final z:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$b0;-><init>(Landroid/view/View;)V

    const v0, 0x7f0901c2

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->w:Landroid/widget/ImageView;

    const v0, 0x7f090230

    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->x:Landroid/widget/TextView;

    const v0, 0x7f0901e5

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->y:Landroid/widget/TextView;

    const v0, 0x7f0900c0

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->z:Landroid/widget/TextView;

    const v0, 0x7f0900c7

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->A:Landroid/widget/Button;

    const v0, 0x7f09013f

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    iput-object p1, p0, Lxyz/aethersx2/android/SaveStateManagerActivity$b;->B:Landroid/widget/Button;

    return-void
.end method
