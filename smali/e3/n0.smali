###### Class e3.n0 (e3.n0)
.class public Le3/n0;
.super Landroidx/fragment/app/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/n0$b;
    }
.end annotation


# static fields
.field public static final synthetic Z:I


# instance fields
.field public X:Le3/n0$b;

.field public Y:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/n;-><init>()V

    return-void
.end method

.method public static r0(Landroid/content/Context;Ljava/lang/String;Z)V
    .registers 3

    .line 1
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    if-eqz p2, :cond_9

    const-string p2, "GameList/RecursivePaths"

    goto :goto_b

    :cond_9
    const-string p2, "GameList/Paths"

    .line 2
    :goto_b
    invoke-static {p0, p2, p1}, Lxyz/aethersx2/android/PreferenceHelpers;->addToStringList(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;)Z

    .line 3
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "Added path \'"

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\' to game list search directories"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "GameDirectoriesActivity"

    invoke-static {p1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public static s0(Landroid/content/Context;Ljava/lang/String;Z)V
    .registers 3

    .line 1
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    if-eqz p2, :cond_9

    const-string p2, "GameList/RecursivePaths"

    goto :goto_b

    :cond_9
    const-string p2, "GameList/Paths"

    .line 2
    :goto_b
    invoke-static {p0, p2, p1}, Lxyz/aethersx2/android/PreferenceHelpers;->removeFromStringList(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;)Z

    .line 3
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "Removed path \'"

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\' from game list search directories"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "GameDirectoriesActivity"

    invoke-static {p1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method


# virtual methods
.method public K(IILandroid/content/Intent;)V
    .registers 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/n;->K(IILandroid/content/Intent;)V

    const/4 v0, 0x1

    if-eq p1, v0, :cond_7

    goto :goto_43

    :cond_7
    const/4 p1, -0x1

    if-ne p2, p1, :cond_43

    .line 2
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    if-nez p1, :cond_11

    goto :goto_43

    .line 3
    :cond_11
    :try_start_11
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p1, p2, v0}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V
    :try_end_20
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_20} :catch_21

    goto :goto_33

    :catch_21
    move-exception p1

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p2

    const v1, 0x7f10007a

    invoke-static {p2, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p2

    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    .line 5
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    .line 6
    :goto_33
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p3}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2, v0}, Le3/n0;->r0(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 7
    iget-object p1, p0, Le3/n0;->X:Le3/n0$b;

    invoke-virtual {p1}, Le3/n0$b;->n()V

    :cond_43
    :goto_43
    return-void
.end method

.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 5

    const p3, 0x7f0c0039

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public X(Landroid/view/View;Landroid/os/Bundle;)V
    .registers 6

    .line 1
    new-instance p2, Le3/n0$b;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p2, p0, v0}, Le3/n0$b;-><init>(Le3/n0;Landroid/content/Context;)V

    iput-object p2, p0, Le3/n0;->X:Le3/n0$b;

    const p2, 0x7f0901b3

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p2, p0, Le3/n0;->Y:Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    iget-object v0, p0, Le3/n0;->X:Le3/n0$b;

    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    .line 4
    iget-object p2, p0, Le3/n0;->Y:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 5
    iget-object p2, p0, Le3/n0;->Y:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Landroidx/recyclerview/widget/m;

    invoke-virtual {p2}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/m;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$l;)V

    const p2, 0x7f0900ef

    .line 6
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance p2, Le3/n;

    invoke-direct {p2, p0}, Le3/n;-><init>(Le3/n0;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

###### Class e3.n0.a (e3.n0$a)
.class public synthetic Le3/n0$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/n0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation

###### Class e3.n0.b (e3.n0$b)
.class public Le3/n0$b;
.super Landroidx/recyclerview/widget/RecyclerView$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/n0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/n0$b$c;,
        Le3/n0$b$b;,
        Le3/n0$b$a;
    }
.end annotation


# instance fields
.field public c:Landroid/content/Context;

.field public d:[Le3/n0$b$a;

.field public final synthetic e:Le3/n0;


# direct methods
.method public constructor <init>(Le3/n0;Landroid/content/Context;)V
    .registers 3

    .line 1
    iput-object p1, p0, Le3/n0$b;->e:Le3/n0;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    .line 2
    iput-object p2, p0, Le3/n0$b;->c:Landroid/content/Context;

    .line 3
    invoke-virtual {p0}, Le3/n0$b;->n()V

    return-void
.end method


# virtual methods
.method public c()I
    .registers 2

    .line 1
    iget-object v0, p0, Le3/n0$b;->d:[Le3/n0$b$a;

    array-length v0, v0

    return v0
.end method

.method public d(I)J
    .registers 4

    .line 1
    iget-object v0, p0, Le3/n0$b;->d:[Le3/n0$b$a;

    aget-object p1, v0, p1

    .line 2
    iget-object p1, p1, Le3/n0$b$a;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result p1

    int-to-long v0, p1

    return-wide v0
.end method

.method public e(I)I
    .registers 2

    const p1, 0x7f0c0045

    return p1
.end method

.method public g(Landroidx/recyclerview/widget/RecyclerView$b0;I)V
    .registers 4

    .line 1
    check-cast p1, Le3/n0$b$c;

    iget-object v0, p0, Le3/n0$b;->d:[Le3/n0$b$a;

    aget-object p2, v0, p2

    .line 2
    iput-object p2, p1, Le3/n0$b$c;->w:Le3/n0$b$a;

    .line 3
    invoke-virtual {p1}, Le3/n0$b$c;->w()V

    return-void
.end method

.method public h(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$b0;
    .registers 5

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    .line 2
    new-instance p2, Le3/n0$b$c;

    invoke-direct {p2, p0, p1}, Le3/n0$b$c;-><init>(Le3/n0$b;Landroid/view/View;)V

    return-object p2
.end method

.method public n()V
    .registers 8

    .line 1
    iget-object v0, p0, Le3/n0$b;->c:Landroid/content/Context;

    invoke-static {v0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    :try_start_c
    const-string v3, "GameList/Paths"

    .line 3
    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object v3

    if-eqz v3, :cond_2e

    .line 4
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_18
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 5
    new-instance v5, Le3/n0$b$a;

    const/4 v6, 0x0

    invoke-direct {v5, p0, v4, v6}, Le3/n0$b$a;-><init>(Le3/n0$b;Ljava/lang/String;Z)V

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2d
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_2d} :catch_2e

    goto :goto_18

    :catch_2e
    :cond_2e
    :try_start_2e
    const-string v3, "GameList/RecursivePaths"

    .line 6
    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    if-eqz v0, :cond_50

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_50

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 8
    new-instance v4, Le3/n0$b$a;

    const/4 v5, 0x1

    invoke-direct {v4, p0, v3, v5}, Le3/n0$b$a;-><init>(Le3/n0$b;Ljava/lang/String;Z)V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4f
    .catch Ljava/lang/Exception; {:try_start_2e .. :try_end_4f} :catch_50

    goto :goto_3a

    .line 9
    :catch_50
    :cond_50
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v0, v0, [Le3/n0$b$a;

    iput-object v0, p0, Le3/n0$b;->d:[Le3/n0$b$a;

    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 11
    iget-object v0, p0, Le3/n0$b;->d:[Le3/n0$b$a;

    new-instance v1, Le3/n0$b$b;

    invoke-direct {v1, p0, v2}, Le3/n0$b$b;-><init>(Le3/n0$b;Le3/n0$a;)V

    invoke-static {v0, v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 12
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->b()V

    return-void
.end method

###### Class e3.n0.b.a (e3.n0$b$a)
.class public Le3/n0$b$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/n0$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Z


# direct methods
.method public constructor <init>(Le3/n0$b;Ljava/lang/String;Z)V
    .registers 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Le3/n0$b$a;->a:Ljava/lang/String;

    .line 3
    iput-boolean p3, p0, Le3/n0$b$a;->b:Z

    return-void
.end method

###### Class e3.n0.b.C0050b (e3.n0$b$b)
.class public Le3/n0$b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/n0$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Le3/n0$b$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Le3/n0$b;Le3/n0$a;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .registers 3

    .line 1
    check-cast p1, Le3/n0$b$a;

    check-cast p2, Le3/n0$b$a;

    .line 2
    iget-object p1, p1, Le3/n0$b$a;->a:Ljava/lang/String;

    iget-object p2, p2, Le3/n0$b$a;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

###### Class e3.n0.b.c (e3.n0$b$c)
.class public Le3/n0$b$c;
.super Landroidx/recyclerview/widget/RecyclerView$b0;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/n0$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public A:Landroid/widget/ImageButton;

.field public final synthetic B:Le3/n0$b;

.field public w:Le3/n0$b$a;

.field public x:Landroid/widget/TextView;

.field public y:Landroid/widget/TextView;

.field public z:Landroid/widget/ImageButton;


# direct methods
.method public constructor <init>(Le3/n0$b;Landroid/view/View;)V
    .registers 3

    .line 1
    iput-object p1, p0, Le3/n0$b$c;->B:Le3/n0$b;

    .line 2
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$b0;-><init>(Landroid/view/View;)V

    const p1, 0x7f0901a3

    .line 3
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Le3/n0$b$c;->x:Landroid/widget/TextView;

    const p1, 0x7f0901b2

    .line 4
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Le3/n0$b$c;->y:Landroid/widget/TextView;

    const p1, 0x7f090234

    .line 5
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageButton;

    iput-object p1, p0, Le3/n0$b$c;->z:Landroid/widget/ImageButton;

    .line 6
    invoke-virtual {p1, p0}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f0901b4

    .line 7
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageButton;

    iput-object p1, p0, Le3/n0$b$c;->A:Landroid/widget/ImageButton;

    .line 8
    invoke-virtual {p1, p0}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 1
    iget-object v0, p0, Le3/n0$b$c;->z:Landroid/widget/ImageButton;

    if-ne v0, p1, :cond_26

    .line 2
    iget-object p1, p0, Le3/n0$b$c;->B:Le3/n0$b;

    .line 3
    iget-object p1, p1, Le3/n0$b;->c:Landroid/content/Context;

    .line 4
    iget-object v0, p0, Le3/n0$b$c;->w:Le3/n0$b$a;

    .line 5
    iget-object v1, v0, Le3/n0$b$a;->a:Ljava/lang/String;

    .line 6
    iget-boolean v0, v0, Le3/n0$b$a;->b:Z

    .line 7
    invoke-static {p1, v1, v0}, Le3/n0;->s0(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 8
    iget-object p1, p0, Le3/n0$b$c;->w:Le3/n0$b$a;

    .line 9
    iget-boolean v0, p1, Le3/n0$b$a;->b:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p1, Le3/n0$b$a;->b:Z

    .line 10
    iget-object v1, p0, Le3/n0$b$c;->B:Le3/n0$b;

    .line 11
    iget-object v1, v1, Le3/n0$b;->c:Landroid/content/Context;

    .line 12
    iget-object p1, p1, Le3/n0$b$a;->a:Ljava/lang/String;

    .line 13
    invoke-static {v1, p1, v0}, Le3/n0;->r0(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 14
    invoke-virtual {p0}, Le3/n0$b$c;->w()V

    goto :goto_3c

    .line 15
    :cond_26
    iget-object v0, p0, Le3/n0$b$c;->A:Landroid/widget/ImageButton;

    if-ne v0, p1, :cond_3c

    .line 16
    iget-object p1, p0, Le3/n0$b$c;->B:Le3/n0$b;

    .line 17
    iget-object p1, p1, Le3/n0$b;->c:Landroid/content/Context;

    .line 18
    iget-object v0, p0, Le3/n0$b$c;->w:Le3/n0$b$a;

    .line 19
    iget-object v1, v0, Le3/n0$b$a;->a:Ljava/lang/String;

    .line 20
    iget-boolean v0, v0, Le3/n0$b$a;->b:Z

    .line 21
    invoke-static {p1, v1, v0}, Le3/n0;->s0(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 22
    iget-object p1, p0, Le3/n0$b$c;->B:Le3/n0$b;

    invoke-virtual {p1}, Le3/n0$b;->n()V

    :cond_3c
    :goto_3c
    return-void
.end method

.method public final w()V
    .registers 4

    .line 1
    iget-object v0, p0, Le3/n0$b$c;->x:Landroid/widget/TextView;

    iget-object v1, p0, Le3/n0$b$c;->w:Le3/n0$b$a;

    .line 2
    iget-object v1, v1, Le3/n0$b$a;->a:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    iget-object v0, p0, Le3/n0$b$c;->y:Landroid/widget/TextView;

    iget-object v1, p0, Le3/n0$b$c;->B:Le3/n0$b;

    iget-object v1, v1, Le3/n0$b;->e:Le3/n0;

    iget-object v2, p0, Le3/n0$b$c;->w:Le3/n0$b$a;

    .line 5
    iget-boolean v2, v2, Le3/n0$b$a;->b:Z

    if-eqz v2, :cond_19

    const v2, 0x7f100076

    goto :goto_1c

    :cond_19
    const v2, 0x7f100075

    .line 6
    :goto_1c
    invoke-virtual {v1, v2}, Landroidx/fragment/app/n;->D(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    iget-object v0, p0, Le3/n0$b$c;->z:Landroid/widget/ImageButton;

    iget-object v1, p0, Le3/n0$b$c;->B:Le3/n0$b;

    iget-object v1, v1, Le3/n0$b;->e:Le3/n0;

    invoke-virtual {v1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Le3/n0$b$c;->w:Le3/n0$b$a;

    .line 8
    iget-boolean v2, v2, Le3/n0$b$a;->b:Z

    if-eqz v2, :cond_37

    const v2, 0x7f08007b

    goto :goto_3a

    :cond_37
    const v2, 0x7f08007c

    .line 9
    :goto_3a
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method
