###### Class xyz.aethersx2.android.c (xyz.aethersx2.android.c)
.class public Lxyz/aethersx2/android/c;
.super Landroidx/fragment/app/n;
.source "SourceFile"

# interfaces
.implements Lxyz/aethersx2/android/d$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/c$a;,
        Lxyz/aethersx2/android/c$b;
    }
.end annotation


# instance fields
.field public final X:Lxyz/aethersx2/android/MainActivity;

.field public Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public Z:Landroidx/recyclerview/widget/RecyclerView;

.field public a0:Lxyz/aethersx2/android/c$a;

.field public b0:Landroidx/recyclerview/widget/GridLayoutManager;

.field public c0:Landroidx/recyclerview/widget/GridLayoutManager;

.field public d0:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/MainActivity;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/n;-><init>()V

    const v0, 0x7f0c0037

    .line 2
    iput v0, p0, Landroidx/fragment/app/n;->U:I

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lxyz/aethersx2/android/c;->d0:Landroid/graphics/drawable/Drawable;

    .line 4
    iput-object p1, p0, Lxyz/aethersx2/android/c;->X:Lxyz/aethersx2/android/MainActivity;

    return-void
.end method


# virtual methods
.method public P()V
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/c;->X:Lxyz/aethersx2/android/MainActivity;

    .line 3
    iget-object v0, v0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 4
    iget-object v0, v0, Lxyz/aethersx2/android/d;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public X(Landroid/view/View;Landroid/os/Bundle;)V
    .registers 5

    .line 1
    new-instance p2, Lxyz/aethersx2/android/c$a;

    iget-object v0, p0, Lxyz/aethersx2/android/c;->X:Lxyz/aethersx2/android/MainActivity;

    .line 2
    iget-object v1, v0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 3
    invoke-direct {p2, v0, v1}, Lxyz/aethersx2/android/c$a;-><init>(Lxyz/aethersx2/android/MainActivity;Lxyz/aethersx2/android/d;)V

    iput-object p2, p0, Lxyz/aethersx2/android/c;->a0:Lxyz/aethersx2/android/c$a;

    .line 4
    iget-object p2, p0, Lxyz/aethersx2/android/c;->X:Lxyz/aethersx2/android/MainActivity;

    .line 5
    iget-object p2, p2, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 6
    iget-object p2, p2, Lxyz/aethersx2/android/d;->c:Ljava/util/ArrayList;

    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const p2, 0x7f09010b

    .line 7
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p2, p0, Lxyz/aethersx2/android/c;->Z:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    iget-object v0, p0, Lxyz/aethersx2/android/c;->a0:Lxyz/aethersx2/android/c$a;

    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    .line 9
    iget-object p2, p0, Lxyz/aethersx2/android/c;->Z:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, p0, Lxyz/aethersx2/android/c;->d0:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 10
    new-instance p2, Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x2

    invoke-direct {p2, v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    iput-object p2, p0, Lxyz/aethersx2/android/c;->b0:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 11
    new-instance p2, Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x4

    invoke-direct {p2, v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    iput-object p2, p0, Lxyz/aethersx2/android/c;->c0:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    invoke-virtual {p0}, Lxyz/aethersx2/android/c;->r0()V

    const p2, 0x7f090209

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    iput-object p1, p0, Lxyz/aethersx2/android/c;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 14
    new-instance p2, Le3/s;

    invoke-direct {p2, p0}, Le3/s;-><init>(Lxyz/aethersx2/android/c;)V

    invoke-virtual {p1, p2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$h;)V

    return-void
.end method

.method public c()V
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/c;->a0:Lxyz/aethersx2/android/c$a;

    .line 2
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->b()V

    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .registers 2

    const/4 p1, 0x1

    .line 1
    iput-boolean p1, p0, Landroidx/fragment/app/n;->F:Z

    .line 2
    invoke-virtual {p0}, Lxyz/aethersx2/android/c;->r0()V

    return-void
.end method

.method public final r0()V
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_19

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/c;->Z:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Lxyz/aethersx2/android/c;->b0:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    goto :goto_20

    .line 3
    :cond_19
    iget-object v0, p0, Lxyz/aethersx2/android/c;->Z:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Lxyz/aethersx2/android/c;->c0:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    :goto_20
    return-void
.end method

###### Class xyz.aethersx2.android.c.a (xyz.aethersx2.android.c$a)
.class public Lxyz/aethersx2/android/c$a;
.super Landroidx/recyclerview/widget/RecyclerView$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$e<",
        "Lxyz/aethersx2/android/c$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Lxyz/aethersx2/android/MainActivity;

.field public final d:Landroid/view/LayoutInflater;

.field public final e:Lxyz/aethersx2/android/d;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/MainActivity;Lxyz/aethersx2/android/d;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/c$a;->c:Lxyz/aethersx2/android/MainActivity;

    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/c$a;->d:Landroid/view/LayoutInflater;

    .line 4
    iput-object p2, p0, Lxyz/aethersx2/android/c$a;->e:Lxyz/aethersx2/android/d;

    return-void
.end method


# virtual methods
.method public c()I
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/c$a;->e:Lxyz/aethersx2/android/d;

    .line 2
    iget-object v1, v0, Lxyz/aethersx2/android/d;->d:Ljava/util/ArrayList;

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    goto :goto_e

    :cond_b
    iget-object v0, v0, Lxyz/aethersx2/android/d;->b:[Lxyz/aethersx2/android/GameListEntry;

    array-length v0, v0

    :goto_e
    return v0
.end method

.method public e(I)I
    .registers 2

    const p1, 0x7f0c0046

    return p1
.end method

.method public g(Landroidx/recyclerview/widget/RecyclerView$b0;I)V
    .registers 5

    .line 1
    check-cast p1, Lxyz/aethersx2/android/c$b;

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/c$a;->e:Lxyz/aethersx2/android/d;

    .line 3
    iget-object v1, v0, Lxyz/aethersx2/android/d;->d:Ljava/util/ArrayList;

    if-eqz v1, :cond_f

    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lxyz/aethersx2/android/GameListEntry;

    goto :goto_13

    :cond_f
    iget-object v1, v0, Lxyz/aethersx2/android/d;->b:[Lxyz/aethersx2/android/GameListEntry;

    aget-object p2, v1, p2

    .line 4
    :goto_13
    iput-object p2, p1, Lxyz/aethersx2/android/c$b;->y:Lxyz/aethersx2/android/GameListEntry;

    .line 5
    iget-object p1, p1, Lxyz/aethersx2/android/c$b;->x:Landroid/widget/ImageView;

    const/4 v1, 0x1

    invoke-virtual {v0, p2, p1, v1}, Lxyz/aethersx2/android/d;->b(Lxyz/aethersx2/android/GameListEntry;Landroid/widget/ImageView;Z)V

    return-void
.end method

.method public h(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$b0;
    .registers 7

    .line 1
    new-instance p2, Lxyz/aethersx2/android/c$b;

    iget-object v0, p0, Lxyz/aethersx2/android/c$a;->c:Lxyz/aethersx2/android/MainActivity;

    iget-object v1, p0, Lxyz/aethersx2/android/c$a;->d:Landroid/view/LayoutInflater;

    const v2, 0x7f0c0046

    const/4 v3, 0x0

    invoke-virtual {v1, v2, p1, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-direct {p2, v0, p1}, Lxyz/aethersx2/android/c$b;-><init>(Lxyz/aethersx2/android/MainActivity;Landroid/view/View;)V

    return-object p2
.end method

###### Class xyz.aethersx2.android.c.b (xyz.aethersx2.android.c$b)
.class public Lxyz/aethersx2/android/c$b;
.super Landroidx/recyclerview/widget/RecyclerView$b0;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final w:Lxyz/aethersx2/android/MainActivity;

.field public final x:Landroid/widget/ImageView;

.field public y:Lxyz/aethersx2/android/GameListEntry;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/MainActivity;Landroid/view/View;)V
    .registers 3

    .line 1
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$b0;-><init>(Landroid/view/View;)V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/c$b;->w:Lxyz/aethersx2/android/MainActivity;

    const p1, 0x7f090128

    .line 3
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    iput-object p1, p0, Lxyz/aethersx2/android/c$b;->x:Landroid/widget/ImageView;

    .line 4
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 5
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 6

    .line 1
    iget-object p1, p0, Lxyz/aethersx2/android/c$b;->w:Lxyz/aethersx2/android/MainActivity;

    iget-object v0, p0, Lxyz/aethersx2/android/c$b;->y:Lxyz/aethersx2/android/GameListEntry;

    invoke-virtual {v0}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lxyz/aethersx2/android/c$b;->w:Lxyz/aethersx2/android/MainActivity;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-static {v1}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "UI/SaveStateOnExit"

    const/4 v3, 0x1

    .line 3
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 4
    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/MainActivity;->C(Ljava/lang/String;)V

    return-void
.end method

.method public onLongClick(Landroid/view/View;)Z
    .registers 4

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/c$b;->w:Lxyz/aethersx2/android/MainActivity;

    iget-object v1, p0, Lxyz/aethersx2/android/c$b;->y:Lxyz/aethersx2/android/GameListEntry;

    invoke-virtual {v0, p1, v1}, Lxyz/aethersx2/android/MainActivity;->y(Landroid/view/View;Lxyz/aethersx2/android/GameListEntry;)V

    const/4 p1, 0x1

    return p1
.end method
