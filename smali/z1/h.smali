###### Class z1.h (z1.h)
.class public Lz1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz1/h$h;,
        Lz1/h$d;,
        Lz1/h$f;,
        Lz1/h$g;,
        Lz1/h$e;,
        Lz1/h$c;,
        Lz1/h$b;,
        Lz1/h$j;,
        Lz1/h$k;,
        Lz1/h$i;,
        Lz1/h$l;
    }
.end annotation


# instance fields
.field public d:Lcom/google/android/material/internal/NavigationMenuView;

.field public e:Landroid/widget/LinearLayout;

.field public f:Landroidx/appcompat/view/menu/e;

.field public g:I

.field public h:Lz1/h$c;

.field public i:Landroid/view/LayoutInflater;

.field public j:I

.field public k:Z

.field public l:Landroid/content/res/ColorStateList;

.field public m:Landroid/content/res/ColorStateList;

.field public n:Landroid/graphics/drawable/Drawable;

.field public o:I

.field public p:I

.field public q:I

.field public r:Z

.field public s:Z

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public final x:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lz1/h;->s:Z

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lz1/h;->w:I

    .line 4
    new-instance v0, Lz1/h$a;

    invoke-direct {v0, p0}, Lz1/h$a;-><init>(Lz1/h;)V

    iput-object v0, p0, Lz1/h;->x:Landroid/view/View$OnClickListener;

    return-void
.end method


# virtual methods
.method public a(I)V
    .registers 2

    .line 1
    iput p1, p0, Lz1/h;->o:I

    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public b(Landroidx/appcompat/view/menu/e;Z)V
    .registers 3

    return-void
.end method

.method public c()I
    .registers 2

    .line 1
    iget v0, p0, Lz1/h;->g:I

    return v0
.end method

.method public d(Landroidx/appcompat/view/menu/e;Landroidx/appcompat/view/menu/g;)Z
    .registers 3

    const/4 p1, 0x0

    return p1
.end method

.method public e(I)V
    .registers 2

    .line 1
    iput p1, p0, Lz1/h;->p:I

    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public g(Landroidx/appcompat/view/menu/l;)Z
    .registers 2

    const/4 p1, 0x0

    return p1
.end method

.method public h()Z
    .registers 2

    const/4 v0, 0x0

    return v0
.end method

.method public i(Z)V
    .registers 3

    .line 1
    iget-object v0, p0, Lz1/h;->h:Lz1/h$c;

    if-eqz v0, :cond_6

    .line 2
    iput-boolean p1, v0, Lz1/h$c;->e:Z

    :cond_6
    return-void
.end method

.method public j()Landroid/os/Parcelable;
    .registers 10

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 2
    iget-object v1, p0, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    if-eqz v1, :cond_18

    .line 3
    new-instance v1, Landroid/util/SparseArray;

    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 4
    iget-object v2, p0, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->saveHierarchyState(Landroid/util/SparseArray;)V

    const-string v2, "android:menu:list"

    .line 5
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 6
    :cond_18
    iget-object v1, p0, Lz1/h;->h:Lz1/h$c;

    if-eqz v1, :cond_71

    .line 7
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 9
    iget-object v3, v1, Lz1/h$c;->d:Landroidx/appcompat/view/menu/g;

    if-eqz v3, :cond_2f

    .line 10
    iget v3, v3, Landroidx/appcompat/view/menu/g;->a:I

    const-string v4, "android:menu:checked"

    .line 11
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 12
    :cond_2f
    new-instance v3, Landroid/util/SparseArray;

    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    const/4 v4, 0x0

    .line 13
    iget-object v5, v1, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    :goto_3b
    if-ge v4, v5, :cond_67

    .line 14
    iget-object v6, v1, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lz1/h$e;

    .line 15
    instance-of v7, v6, Lz1/h$g;

    if-eqz v7, :cond_64

    .line 16
    check-cast v6, Lz1/h$g;

    .line 17
    iget-object v6, v6, Lz1/h$g;->a:Landroidx/appcompat/view/menu/g;

    if-eqz v6, :cond_54

    .line 18
    invoke-virtual {v6}, Landroidx/appcompat/view/menu/g;->getActionView()Landroid/view/View;

    move-result-object v7

    goto :goto_55

    :cond_54
    const/4 v7, 0x0

    :goto_55
    if-eqz v7, :cond_64

    .line 19
    new-instance v8, Lz1/j;

    invoke-direct {v8}, Lz1/j;-><init>()V

    .line 20
    invoke-virtual {v7, v8}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 21
    iget v6, v6, Landroidx/appcompat/view/menu/g;->a:I

    .line 22
    invoke-virtual {v3, v6, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_64
    add-int/lit8 v4, v4, 0x1

    goto :goto_3b

    :cond_67
    const-string v1, "android:menu:action_views"

    .line 23
    invoke-virtual {v2, v1, v3}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    const-string v1, "android:menu:adapter"

    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 25
    :cond_71
    iget-object v1, p0, Lz1/h;->e:Landroid/widget/LinearLayout;

    if-eqz v1, :cond_84

    .line 26
    new-instance v1, Landroid/util/SparseArray;

    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 27
    iget-object v2, p0, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->saveHierarchyState(Landroid/util/SparseArray;)V

    const-string v2, "android:menu:header"

    .line 28
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    :cond_84
    return-object v0
.end method

.method public k(Z)V
    .registers 2

    .line 1
    iget-object p1, p0, Lz1/h;->h:Lz1/h$c;

    if-eqz p1, :cond_c

    .line 2
    invoke-virtual {p1}, Lz1/h$c;->n()V

    .line 3
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->b()V

    :cond_c
    return-void
.end method

.method public l(Landroid/content/Context;Landroidx/appcompat/view/menu/e;)V
    .registers 4

    .line 1
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    iput-object v0, p0, Lz1/h;->i:Landroid/view/LayoutInflater;

    .line 2
    iput-object p2, p0, Lz1/h;->f:Landroidx/appcompat/view/menu/e;

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p2, 0x7f07007e

    .line 4
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p1

    iput p1, p0, Lz1/h;->v:I

    return-void
.end method

.method public m(Landroid/os/Parcelable;)V
    .registers 10

    .line 1
    instance-of v0, p1, Landroid/os/Bundle;

    if-eqz v0, :cond_a0

    .line 2
    check-cast p1, Landroid/os/Bundle;

    const-string v0, "android:menu:list"

    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    move-result-object v0

    if-eqz v0, :cond_13

    .line 4
    iget-object v1, p0, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->restoreHierarchyState(Landroid/util/SparseArray;)V

    :cond_13
    const-string v0, "android:menu:adapter"

    .line 5
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_93

    .line 6
    iget-object v1, p0, Lz1/h;->h:Lz1/h$c;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x0

    const-string v3, "android:menu:checked"

    .line 7
    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v3

    if-eqz v3, :cond_57

    const/4 v4, 0x1

    .line 8
    iput-boolean v4, v1, Lz1/h$c;->e:Z

    .line 9
    iget-object v4, v1, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    move v5, v2

    :goto_33
    if-ge v5, v4, :cond_52

    .line 10
    iget-object v6, v1, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lz1/h$e;

    .line 11
    instance-of v7, v6, Lz1/h$g;

    if-eqz v7, :cond_4f

    .line 12
    check-cast v6, Lz1/h$g;

    .line 13
    iget-object v6, v6, Lz1/h$g;->a:Landroidx/appcompat/view/menu/g;

    if-eqz v6, :cond_4f

    .line 14
    iget v7, v6, Landroidx/appcompat/view/menu/g;->a:I

    if-ne v7, v3, :cond_4f

    .line 15
    invoke-virtual {v1, v6}, Lz1/h$c;->o(Landroidx/appcompat/view/menu/g;)V

    goto :goto_52

    :cond_4f
    add-int/lit8 v5, v5, 0x1

    goto :goto_33

    .line 16
    :cond_52
    :goto_52
    iput-boolean v2, v1, Lz1/h$c;->e:Z

    .line 17
    invoke-virtual {v1}, Lz1/h$c;->n()V

    :cond_57
    const-string v3, "android:menu:action_views"

    .line 18
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    move-result-object v0

    if-eqz v0, :cond_93

    .line 19
    iget-object v3, v1, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    :goto_65
    if-ge v2, v3, :cond_93

    .line 20
    iget-object v4, v1, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lz1/h$e;

    .line 21
    instance-of v5, v4, Lz1/h$g;

    if-nez v5, :cond_74

    goto :goto_90

    .line 22
    :cond_74
    check-cast v4, Lz1/h$g;

    .line 23
    iget-object v4, v4, Lz1/h$g;->a:Landroidx/appcompat/view/menu/g;

    if-nez v4, :cond_7b

    goto :goto_90

    .line 24
    :cond_7b
    invoke-virtual {v4}, Landroidx/appcompat/view/menu/g;->getActionView()Landroid/view/View;

    move-result-object v5

    if-nez v5, :cond_82

    goto :goto_90

    .line 25
    :cond_82
    iget v4, v4, Landroidx/appcompat/view/menu/g;->a:I

    .line 26
    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lz1/j;

    if-nez v4, :cond_8d

    goto :goto_90

    .line 27
    :cond_8d
    invoke-virtual {v5, v4}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    :goto_90
    add-int/lit8 v2, v2, 0x1

    goto :goto_65

    :cond_93
    const-string v0, "android:menu:header"

    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    move-result-object p1

    if-eqz p1, :cond_a0

    .line 29
    iget-object v0, p0, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->restoreHierarchyState(Landroid/util/SparseArray;)V

    :cond_a0
    return-void
.end method

.method public n(Landroidx/appcompat/view/menu/e;Landroidx/appcompat/view/menu/g;)Z
    .registers 3

    const/4 p1, 0x0

    return p1
.end method

.method public final o()V
    .registers 5

    .line 1
    iget-object v0, p0, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_10

    iget-boolean v0, p0, Lz1/h;->s:Z

    if-eqz v0, :cond_10

    .line 2
    iget v0, p0, Lz1/h;->u:I

    goto :goto_11

    :cond_10
    move v0, v1

    .line 3
    :goto_11
    iget-object v2, p0, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    invoke-virtual {v2}, Landroid/view/ViewGroup;->getPaddingBottom()I

    move-result v3

    invoke-virtual {v2, v1, v0, v1, v3}, Landroid/view/ViewGroup;->setPadding(IIII)V

    return-void
.end method

###### Class z1.h.a (z1.h$a)
.class public Lz1/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lz1/h;


# direct methods
.method public constructor <init>(Lz1/h;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lz1/h$a;->d:Lz1/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 6

    .line 1
    check-cast p1, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 2
    iget-object v0, p0, Lz1/h$a;->d:Lz1/h;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lz1/h;->i(Z)V

    .line 3
    invoke-virtual {p1}, Lcom/google/android/material/internal/NavigationMenuItemView;->getItemData()Landroidx/appcompat/view/menu/g;

    move-result-object p1

    .line 4
    iget-object v0, p0, Lz1/h$a;->d:Lz1/h;

    iget-object v2, v0, Lz1/h;->f:Landroidx/appcompat/view/menu/e;

    const/4 v3, 0x0

    invoke-virtual {v2, p1, v0, v3}, Landroidx/appcompat/view/menu/e;->r(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/i;I)Z

    move-result v0

    if-eqz p1, :cond_27

    .line 5
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/g;->isCheckable()Z

    move-result v2

    if-eqz v2, :cond_27

    if-eqz v0, :cond_27

    .line 6
    iget-object v0, p0, Lz1/h$a;->d:Lz1/h;

    iget-object v0, v0, Lz1/h;->h:Lz1/h$c;

    invoke-virtual {v0, p1}, Lz1/h$c;->o(Landroidx/appcompat/view/menu/g;)V

    goto :goto_28

    :cond_27
    move v1, v3

    .line 7
    :goto_28
    iget-object p1, p0, Lz1/h$a;->d:Lz1/h;

    invoke-virtual {p1, v3}, Lz1/h;->i(Z)V

    if-eqz v1, :cond_34

    .line 8
    iget-object p1, p0, Lz1/h$a;->d:Lz1/h;

    invoke-virtual {p1, v3}, Lz1/h;->k(Z)V

    :cond_34
    return-void
.end method

###### Class z1.h.b (z1.h$b)
.class public Lz1/h$b;
.super Lz1/h$l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Lz1/h$l;-><init>(Landroid/view/View;)V

    return-void
.end method

###### Class z1.h.c (z1.h$c)
.class public Lz1/h$c;
.super Landroidx/recyclerview/widget/RecyclerView$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$e<",
        "Lz1/h$l;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lz1/h$e;",
            ">;"
        }
    .end annotation
.end field

.field public d:Landroidx/appcompat/view/menu/g;

.field public e:Z

.field public final synthetic f:Lz1/h;


# direct methods
.method public constructor <init>(Lz1/h;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lz1/h$c;->f:Lz1/h;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lz1/h$c;->c:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {p0}, Lz1/h$c;->n()V

    return-void
.end method


# virtual methods
.method public c()I
    .registers 2

    .line 1
    iget-object v0, p0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public d(I)J
    .registers 4

    int-to-long v0, p1

    return-wide v0
.end method

.method public e(I)I
    .registers 3

    .line 1
    iget-object v0, p0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lz1/h$e;

    .line 2
    instance-of v0, p1, Lz1/h$f;

    if-eqz v0, :cond_e

    const/4 p1, 0x2

    return p1

    .line 3
    :cond_e
    instance-of v0, p1, Lz1/h$d;

    if-eqz v0, :cond_14

    const/4 p1, 0x3

    return p1

    .line 4
    :cond_14
    instance-of v0, p1, Lz1/h$g;

    if-eqz v0, :cond_26

    .line 5
    check-cast p1, Lz1/h$g;

    .line 6
    iget-object p1, p1, Lz1/h$g;->a:Landroidx/appcompat/view/menu/g;

    .line 7
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/g;->hasSubMenu()Z

    move-result p1

    if-eqz p1, :cond_24

    const/4 p1, 0x1

    return p1

    :cond_24
    const/4 p1, 0x0

    return p1

    .line 8
    :cond_26
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "Unknown item type."

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public g(Landroidx/recyclerview/widget/RecyclerView$b0;I)V
    .registers 6

    .line 1
    check-cast p1, Lz1/h$l;

    .line 2
    invoke-virtual {p0, p2}, Lz1/h$c;->e(I)I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_38

    const/4 v2, 0x1

    if-eq v0, v2, :cond_24

    const/4 v2, 0x2

    if-eq v0, v2, :cond_11

    goto/16 :goto_9e

    .line 3
    :cond_11
    iget-object v0, p0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lz1/h$f;

    .line 4
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$b0;->d:Landroid/view/View;

    .line 5
    iget v0, p2, Lz1/h$f;->a:I

    .line 6
    iget p2, p2, Lz1/h$f;->b:I

    .line 7
    invoke-virtual {p1, v1, v0, v1, p2}, Landroid/view/View;->setPadding(IIII)V

    goto/16 :goto_9e

    .line 8
    :cond_24
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$b0;->d:Landroid/view/View;

    check-cast p1, Landroid/widget/TextView;

    .line 9
    iget-object v0, p0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lz1/h$g;

    .line 10
    iget-object p2, p2, Lz1/h$g;->a:Landroidx/appcompat/view/menu/g;

    .line 11
    iget-object p2, p2, Landroidx/appcompat/view/menu/g;->e:Ljava/lang/CharSequence;

    .line 12
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_9e

    .line 13
    :cond_38
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$b0;->d:Landroid/view/View;

    check-cast p1, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 14
    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget-object v0, v0, Lz1/h;->m:Landroid/content/res/ColorStateList;

    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->setIconTintList(Landroid/content/res/ColorStateList;)V

    .line 15
    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget-boolean v2, v0, Lz1/h;->k:Z

    if-eqz v2, :cond_4e

    .line 16
    iget v0, v0, Lz1/h;->j:I

    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->setTextAppearance(I)V

    .line 17
    :cond_4e
    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget-object v0, v0, Lz1/h;->l:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_57

    .line 18
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 19
    :cond_57
    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget-object v0, v0, Lz1/h;->n:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_66

    .line 20
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_67

    :cond_66
    const/4 v0, 0x0

    .line 21
    :goto_67
    sget-object v2, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 23
    iget-object v0, p0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lz1/h$g;

    .line 24
    iget-boolean v0, p2, Lz1/h$g;->b:Z

    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->setNeedsEmptyIcon(Z)V

    .line 25
    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget v0, v0, Lz1/h;->o:I

    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->setHorizontalPadding(I)V

    .line 26
    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget v0, v0, Lz1/h;->p:I

    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->setIconPadding(I)V

    .line 27
    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget-boolean v2, v0, Lz1/h;->r:Z

    if-eqz v2, :cond_92

    .line 28
    iget v0, v0, Lz1/h;->q:I

    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->setIconSize(I)V

    .line 29
    :cond_92
    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    .line 30
    iget v0, v0, Lz1/h;->t:I

    .line 31
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->setMaxLines(I)V

    .line 32
    iget-object p2, p2, Lz1/h$g;->a:Landroidx/appcompat/view/menu/g;

    .line 33
    invoke-virtual {p1, p2, v1}, Lcom/google/android/material/internal/NavigationMenuItemView;->d(Landroidx/appcompat/view/menu/g;I)V

    :goto_9e
    return-void
.end method

.method public h(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$b0;
    .registers 5

    if-eqz p2, :cond_2b

    const/4 v0, 0x1

    if-eq p2, v0, :cond_21

    const/4 v0, 0x2

    if-eq p2, v0, :cond_17

    const/4 p1, 0x3

    if-eq p2, p1, :cond_d

    const/4 p1, 0x0

    goto :goto_37

    .line 1
    :cond_d
    new-instance p1, Lz1/h$b;

    iget-object p2, p0, Lz1/h$c;->f:Lz1/h;

    iget-object p2, p2, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-direct {p1, p2}, Lz1/h$b;-><init>(Landroid/view/View;)V

    goto :goto_37

    .line 2
    :cond_17
    new-instance p2, Lz1/h$j;

    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget-object v0, v0, Lz1/h;->i:Landroid/view/LayoutInflater;

    invoke-direct {p2, v0, p1}, Lz1/h$j;-><init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V

    goto :goto_36

    .line 3
    :cond_21
    new-instance p2, Lz1/h$k;

    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget-object v0, v0, Lz1/h;->i:Landroid/view/LayoutInflater;

    invoke-direct {p2, v0, p1}, Lz1/h$k;-><init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V

    goto :goto_36

    .line 4
    :cond_2b
    new-instance p2, Lz1/h$i;

    iget-object v0, p0, Lz1/h$c;->f:Lz1/h;

    iget-object v1, v0, Lz1/h;->i:Landroid/view/LayoutInflater;

    iget-object v0, v0, Lz1/h;->x:Landroid/view/View$OnClickListener;

    invoke-direct {p2, v1, p1, v0}, Lz1/h$i;-><init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/view/View$OnClickListener;)V

    :goto_36
    move-object p1, p2

    :goto_37
    return-object p1
.end method

.method public l(Landroidx/recyclerview/widget/RecyclerView$b0;)V
    .registers 3

    .line 1
    check-cast p1, Lz1/h$l;

    .line 2
    instance-of v0, p1, Lz1/h$i;

    if-eqz v0, :cond_17

    .line 3
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$b0;->d:Landroid/view/View;

    check-cast p1, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 4
    iget-object v0, p1, Lcom/google/android/material/internal/NavigationMenuItemView;->C:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_11

    .line 5
    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 6
    :cond_11
    iget-object p1, p1, Lcom/google/android/material/internal/NavigationMenuItemView;->B:Landroid/widget/CheckedTextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/widget/CheckedTextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    :cond_17
    return-void
.end method

.method public final n()V
    .registers 17

    move-object/from16 v0, p0

    .line 1
    iget-boolean v1, v0, Lz1/h$c;->e:Z

    if-eqz v1, :cond_7

    return-void

    :cond_7
    const/4 v1, 0x1

    .line 2
    iput-boolean v1, v0, Lz1/h$c;->e:Z

    .line 3
    iget-object v2, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 4
    iget-object v2, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    new-instance v3, Lz1/h$d;

    invoke-direct {v3}, Lz1/h$d;-><init>()V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v2, -0x1

    .line 5
    iget-object v3, v0, Lz1/h$c;->f:Lz1/h;

    iget-object v3, v3, Lz1/h;->f:Landroidx/appcompat/view/menu/e;

    invoke-virtual {v3}, Landroidx/appcompat/view/menu/e;->l()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    move v6, v5

    move v7, v6

    :goto_2a
    if-ge v5, v3, :cond_125

    .line 6
    iget-object v8, v0, Lz1/h$c;->f:Lz1/h;

    iget-object v8, v8, Lz1/h;->f:Landroidx/appcompat/view/menu/e;

    invoke-virtual {v8}, Landroidx/appcompat/view/menu/e;->l()Ljava/util/ArrayList;

    move-result-object v8

    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/appcompat/view/menu/g;

    .line 7
    invoke-virtual {v8}, Landroidx/appcompat/view/menu/g;->isChecked()Z

    move-result v9

    if-eqz v9, :cond_43

    .line 8
    invoke-virtual {v0, v8}, Lz1/h$c;->o(Landroidx/appcompat/view/menu/g;)V

    .line 9
    :cond_43
    invoke-virtual {v8}, Landroidx/appcompat/view/menu/g;->isCheckable()Z

    move-result v9

    if-eqz v9, :cond_4c

    .line 10
    invoke-virtual {v8, v4}, Landroidx/appcompat/view/menu/g;->k(Z)V

    .line 11
    :cond_4c
    invoke-virtual {v8}, Landroidx/appcompat/view/menu/g;->hasSubMenu()Z

    move-result v9

    if-eqz v9, :cond_ce

    .line 12
    iget-object v9, v8, Landroidx/appcompat/view/menu/g;->o:Landroidx/appcompat/view/menu/l;

    .line 13
    invoke-virtual {v9}, Landroidx/appcompat/view/menu/e;->hasVisibleItems()Z

    move-result v10

    if-eqz v10, :cond_120

    if-eqz v5, :cond_6a

    .line 14
    iget-object v10, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    new-instance v11, Lz1/h$f;

    iget-object v12, v0, Lz1/h$c;->f:Lz1/h;

    iget v12, v12, Lz1/h;->v:I

    invoke-direct {v11, v12, v4}, Lz1/h$f;-><init>(II)V

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    :cond_6a
    iget-object v10, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    new-instance v11, Lz1/h$g;

    invoke-direct {v11, v8}, Lz1/h$g;-><init>(Landroidx/appcompat/view/menu/g;)V

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    iget-object v10, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v10

    .line 17
    invoke-virtual {v9}, Landroidx/appcompat/view/menu/e;->size()I

    move-result v11

    move v12, v4

    move v13, v12

    :goto_80
    if-ge v12, v11, :cond_b7

    .line 18
    invoke-virtual {v9, v12}, Landroidx/appcompat/view/menu/e;->getItem(I)Landroid/view/MenuItem;

    move-result-object v14

    check-cast v14, Landroidx/appcompat/view/menu/g;

    .line 19
    invoke-virtual {v14}, Landroidx/appcompat/view/menu/g;->isVisible()Z

    move-result v15

    if-eqz v15, :cond_b3

    if-nez v13, :cond_97

    .line 20
    invoke-virtual {v14}, Landroidx/appcompat/view/menu/g;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v15

    if-eqz v15, :cond_97

    move v13, v1

    .line 21
    :cond_97
    invoke-virtual {v14}, Landroidx/appcompat/view/menu/g;->isCheckable()Z

    move-result v15

    if-eqz v15, :cond_a0

    .line 22
    invoke-virtual {v14, v4}, Landroidx/appcompat/view/menu/g;->k(Z)V

    .line 23
    :cond_a0
    invoke-virtual {v8}, Landroidx/appcompat/view/menu/g;->isChecked()Z

    move-result v15

    if-eqz v15, :cond_a9

    .line 24
    invoke-virtual {v0, v8}, Lz1/h$c;->o(Landroidx/appcompat/view/menu/g;)V

    .line 25
    :cond_a9
    iget-object v15, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    new-instance v4, Lz1/h$g;

    invoke-direct {v4, v14}, Lz1/h$g;-><init>(Landroidx/appcompat/view/menu/g;)V

    invoke-virtual {v15, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_b3
    add-int/lit8 v12, v12, 0x1

    const/4 v4, 0x0

    goto :goto_80

    :cond_b7
    if-eqz v13, :cond_120

    .line 26
    iget-object v4, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    :goto_bf
    if-ge v10, v4, :cond_120

    .line 27
    iget-object v8, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lz1/h$g;

    .line 28
    iput-boolean v1, v8, Lz1/h$g;->b:Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_bf

    .line 29
    :cond_ce
    iget v4, v8, Landroidx/appcompat/view/menu/g;->b:I

    if-eq v4, v2, :cond_f4

    .line 30
    iget-object v2, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v7

    .line 31
    invoke-virtual {v8}, Landroidx/appcompat/view/menu/g;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-eqz v2, :cond_e0

    move v6, v1

    goto :goto_e1

    :cond_e0
    const/4 v6, 0x0

    :goto_e1
    if-eqz v5, :cond_113

    add-int/lit8 v7, v7, 0x1

    .line 32
    iget-object v2, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    new-instance v9, Lz1/h$f;

    iget-object v10, v0, Lz1/h$c;->f:Lz1/h;

    iget v10, v10, Lz1/h;->v:I

    invoke-direct {v9, v10, v10}, Lz1/h$f;-><init>(II)V

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_113

    :cond_f4
    if-nez v6, :cond_113

    .line 33
    invoke-virtual {v8}, Landroidx/appcompat/view/menu/g;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-eqz v2, :cond_113

    .line 34
    iget-object v2, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    move v6, v7

    :goto_103
    if-ge v6, v2, :cond_112

    .line 35
    iget-object v9, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lz1/h$g;

    .line 36
    iput-boolean v1, v9, Lz1/h$g;->b:Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_103

    :cond_112
    move v6, v1

    .line 37
    :cond_113
    :goto_113
    new-instance v2, Lz1/h$g;

    invoke-direct {v2, v8}, Lz1/h$g;-><init>(Landroidx/appcompat/view/menu/g;)V

    .line 38
    iput-boolean v6, v2, Lz1/h$g;->b:Z

    .line 39
    iget-object v8, v0, Lz1/h$c;->c:Ljava/util/ArrayList;

    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v2, v4

    :cond_120
    add-int/lit8 v5, v5, 0x1

    const/4 v4, 0x0

    goto/16 :goto_2a

    :cond_125
    move v2, v4

    .line 40
    iput-boolean v2, v0, Lz1/h$c;->e:Z

    return-void
.end method

.method public o(Landroidx/appcompat/view/menu/g;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lz1/h$c;->d:Landroidx/appcompat/view/menu/g;

    if-eq v0, p1, :cond_19

    invoke-virtual {p1}, Landroidx/appcompat/view/menu/g;->isCheckable()Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_19

    .line 2
    :cond_b
    iget-object v0, p0, Lz1/h$c;->d:Landroidx/appcompat/view/menu/g;

    if-eqz v0, :cond_13

    const/4 v1, 0x0

    .line 3
    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/g;->setChecked(Z)Landroid/view/MenuItem;

    .line 4
    :cond_13
    iput-object p1, p0, Lz1/h$c;->d:Landroidx/appcompat/view/menu/g;

    const/4 v0, 0x1

    .line 5
    invoke-virtual {p1, v0}, Landroidx/appcompat/view/menu/g;->setChecked(Z)Landroid/view/MenuItem;

    :cond_19
    :goto_19
    return-void
.end method

###### Class z1.h.d (z1.h$d)
.class public Lz1/h$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz1/h$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class z1.h.e (z1.h$e)
.class public interface abstract Lz1/h$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "e"
.end annotation

###### Class z1.h.f (z1.h$f)
.class public Lz1/h$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz1/h$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method public constructor <init>(II)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lz1/h$f;->a:I

    .line 3
    iput p2, p0, Lz1/h$f;->b:I

    return-void
.end method

###### Class z1.h.g (z1.h$g)
.class public Lz1/h$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz1/h$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "g"
.end annotation


# instance fields
.field public final a:Landroidx/appcompat/view/menu/g;

.field public b:Z


# direct methods
.method public constructor <init>(Landroidx/appcompat/view/menu/g;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lz1/h$g;->a:Landroidx/appcompat/view/menu/g;

    return-void
.end method

###### Class z1.h.C0087h (z1.h$h)
.class public Lz1/h$h;
.super Landroidx/recyclerview/widget/z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic f:Lz1/h;


# direct methods
.method public constructor <init>(Lz1/h;Landroidx/recyclerview/widget/RecyclerView;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lz1/h$h;->f:Lz1/h;

    .line 2
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/z;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    return-void
.end method


# virtual methods
.method public d(Landroid/view/View;Lj0/b;)V
    .registers 7

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/z;->d(Landroid/view/View;Lj0/b;)V

    .line 2
    iget-object p1, p0, Lz1/h$h;->f:Lz1/h;

    iget-object p1, p1, Lz1/h;->h:Lz1/h$c;

    .line 3
    iget-object v0, p1, Lz1/h$c;->f:Lz1/h;

    iget-object v0, v0, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_15

    move v0, v1

    move v2, v0

    goto :goto_17

    :cond_15
    const/4 v0, 0x1

    move v2, v1

    .line 4
    :goto_17
    iget-object v3, p1, Lz1/h$c;->f:Lz1/h;

    iget-object v3, v3, Lz1/h;->h:Lz1/h$c;

    invoke-virtual {v3}, Lz1/h$c;->c()I

    move-result v3

    if-ge v2, v3, :cond_30

    .line 5
    iget-object v3, p1, Lz1/h$c;->f:Lz1/h;

    iget-object v3, v3, Lz1/h;->h:Lz1/h$c;

    invoke-virtual {v3, v2}, Lz1/h$c;->e(I)I

    move-result v3

    if-nez v3, :cond_2d

    add-int/lit8 v0, v0, 0x1

    :cond_2d
    add-int/lit8 v2, v2, 0x1

    goto :goto_17

    .line 6
    :cond_30
    invoke-static {v0, v1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    move-result-object p1

    .line 7
    iget-object p2, p2, Lj0/b;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    return-void
.end method

###### Class z1.h.i (z1.h$i)
.class public Lz1/h$i;
.super Lz1/h$l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "i"
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/view/View$OnClickListener;)V
    .registers 6

    const v0, 0x7f0c002a

    const/4 v1, 0x0

    .line 1
    invoke-virtual {p1, v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-direct {p0, p1}, Lz1/h$l;-><init>(Landroid/view/View;)V

    .line 2
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

###### Class z1.h.j (z1.h$j)
.class public Lz1/h$j;
.super Lz1/h$l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "j"
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V
    .registers 5

    const v0, 0x7f0c002c

    const/4 v1, 0x0

    .line 1
    invoke-virtual {p1, v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-direct {p0, p1}, Lz1/h$l;-><init>(Landroid/view/View;)V

    return-void
.end method

###### Class z1.h.k (z1.h$k)
.class public Lz1/h$k;
.super Lz1/h$l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "k"
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V
    .registers 5

    const v0, 0x7f0c002d

    const/4 v1, 0x0

    .line 1
    invoke-virtual {p1, v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-direct {p0, p1}, Lz1/h$l;-><init>(Landroid/view/View;)V

    return-void
.end method

###### Class z1.h.l (z1.h$l)
.class public abstract Lz1/h$l;
.super Landroidx/recyclerview/widget/RecyclerView$b0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "l"
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$b0;-><init>(Landroid/view/View;)V

    return-void
.end method
