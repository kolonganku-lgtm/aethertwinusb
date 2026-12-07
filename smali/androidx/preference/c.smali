###### Class androidx.preference.c (androidx.preference.c)
.class public Landroidx/preference/c;
.super Landroidx/recyclerview/widget/RecyclerView$e;
.source "SourceFile"

# interfaces
.implements Landroidx/preference/Preference$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/preference/c$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$e<",
        "Lx0/h;",
        ">;",
        "Landroidx/preference/Preference$c;"
    }
.end annotation


# instance fields
.field public c:Landroidx/preference/PreferenceGroup;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/preference/Preference;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/preference/Preference;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/preference/c$b;",
            ">;"
        }
    .end annotation
.end field

.field public g:Landroid/os/Handler;

.field public h:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroidx/preference/PreferenceGroup;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    .line 2
    new-instance v0, Landroidx/preference/c$a;

    invoke-direct {v0, p0}, Landroidx/preference/c$a;-><init>(Landroidx/preference/c;)V

    iput-object v0, p0, Landroidx/preference/c;->h:Ljava/lang/Runnable;

    .line 3
    iput-object p1, p0, Landroidx/preference/c;->c:Landroidx/preference/PreferenceGroup;

    .line 4
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Landroidx/preference/c;->g:Landroid/os/Handler;

    .line 5
    iget-object p1, p0, Landroidx/preference/c;->c:Landroidx/preference/PreferenceGroup;

    .line 6
    iput-object p0, p1, Landroidx/preference/Preference;->K:Landroidx/preference/Preference$c;

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/preference/c;->d:Ljava/util/List;

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/preference/c;->e:Ljava/util/List;

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/preference/c;->f:Ljava/util/List;

    .line 10
    iget-object p1, p0, Landroidx/preference/c;->c:Landroidx/preference/PreferenceGroup;

    instance-of v0, p1, Landroidx/preference/PreferenceScreen;

    if-eqz v0, :cond_3a

    .line 11
    check-cast p1, Landroidx/preference/PreferenceScreen;

    .line 12
    iget-boolean p1, p1, Landroidx/preference/PreferenceScreen;->Z:Z

    .line 13
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$e;->m(Z)V

    goto :goto_3e

    :cond_3a
    const/4 p1, 0x1

    .line 14
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$e;->m(Z)V

    .line 15
    :goto_3e
    invoke-virtual {p0}, Landroidx/preference/c;->r()V

    return-void
.end method


# virtual methods
.method public c()I
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/preference/c;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public d(I)J
    .registers 4

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$e;->b:Z

    if-nez v0, :cond_7

    const-wide/16 v0, -0x1

    return-wide v0

    .line 2
    :cond_7
    invoke-virtual {p0, p1}, Landroidx/preference/c;->p(I)Landroidx/preference/Preference;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/preference/Preference;->d()J

    move-result-wide v0

    return-wide v0
.end method

.method public e(I)I
    .registers 4

    .line 1
    invoke-virtual {p0, p1}, Landroidx/preference/c;->p(I)Landroidx/preference/Preference;

    move-result-object p1

    .line 2
    new-instance v0, Landroidx/preference/c$b;

    invoke-direct {v0, p1}, Landroidx/preference/c$b;-><init>(Landroidx/preference/Preference;)V

    .line 3
    iget-object p1, p0, Landroidx/preference/c;->f:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result p1

    const/4 v1, -0x1

    if-eq p1, v1, :cond_13

    return p1

    .line 4
    :cond_13
    iget-object p1, p0, Landroidx/preference/c;->f:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    .line 5
    iget-object v1, p0, Landroidx/preference/c;->f:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return p1
.end method

.method public g(Landroidx/recyclerview/widget/RecyclerView$b0;I)V
    .registers 3

    .line 1
    check-cast p1, Lx0/h;

    .line 2
    invoke-virtual {p0, p2}, Landroidx/preference/c;->p(I)Landroidx/preference/Preference;

    move-result-object p2

    .line 3
    invoke-virtual {p2, p1}, Landroidx/preference/Preference;->t(Lx0/h;)V

    return-void
.end method

.method public h(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$b0;
    .registers 8

    .line 1
    iget-object v0, p0, Landroidx/preference/c;->f:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/preference/c$b;

    .line 2
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    .line 3
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Lx0/i;->a:[I

    const/4 v3, 0x0

    invoke-virtual {v1, v3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v1

    const/4 v2, 0x0

    .line 4
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    if-nez v3, :cond_2d

    .line 5
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v3

    const v4, 0x1080062

    invoke-static {v3, v4}, Lf/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    .line 6
    :cond_2d
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 7
    iget v1, p2, Landroidx/preference/c$b;->a:I

    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-nez v1, :cond_41

    .line 9
    sget-object v1, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 10
    invoke-virtual {p1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_41
    const v1, 0x1020018

    .line 11
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_59

    .line 12
    iget p2, p2, Landroidx/preference/c$b;->b:I

    if-eqz p2, :cond_54

    .line 13
    invoke-virtual {v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    goto :goto_59

    :cond_54
    const/16 p2, 0x8

    .line 14
    invoke-virtual {v1, p2}, Landroid/view/ViewGroup;->setVisibility(I)V

    .line 15
    :cond_59
    :goto_59
    new-instance p2, Lx0/h;

    invoke-direct {p2, p1}, Lx0/h;-><init>(Landroid/view/View;)V

    return-object p2
.end method

.method public final n(Landroidx/preference/PreferenceGroup;)Ljava/util/List;
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/preference/PreferenceGroup;",
            ")",
            "Ljava/util/List<",
            "Landroidx/preference/Preference;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_10
    if-ge v3, v2, :cond_80

    .line 4
    invoke-virtual {p1, v3}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v5

    .line 5
    iget-boolean v6, v5, Landroidx/preference/Preference;->A:Z

    if-nez v6, :cond_1b

    goto :goto_7d

    .line 6
    :cond_1b
    invoke-virtual {p0, p1}, Landroidx/preference/c;->q(Landroidx/preference/PreferenceGroup;)Z

    move-result v6

    if-eqz v6, :cond_2a

    .line 7
    iget v6, p1, Landroidx/preference/PreferenceGroup;->X:I

    if-ge v4, v6, :cond_26

    goto :goto_2a

    .line 8
    :cond_26
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2d

    .line 9
    :cond_2a
    :goto_2a
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    :goto_2d
    instance-of v6, v5, Landroidx/preference/PreferenceGroup;

    if-nez v6, :cond_34

    add-int/lit8 v4, v4, 0x1

    goto :goto_7d

    .line 11
    :cond_34
    check-cast v5, Landroidx/preference/PreferenceGroup;

    .line 12
    instance-of v6, v5, Landroidx/preference/PreferenceScreen;

    xor-int/lit8 v6, v6, 0x1

    if-nez v6, :cond_3d

    goto :goto_7d

    .line 13
    :cond_3d
    invoke-virtual {p0, p1}, Landroidx/preference/c;->q(Landroidx/preference/PreferenceGroup;)Z

    move-result v6

    if-eqz v6, :cond_52

    invoke-virtual {p0, v5}, Landroidx/preference/c;->q(Landroidx/preference/PreferenceGroup;)Z

    move-result v6

    if-nez v6, :cond_4a

    goto :goto_52

    .line 14
    :cond_4a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Nesting an expandable group inside of another expandable group is not supported!"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_52
    :goto_52
    invoke-virtual {p0, v5}, Landroidx/preference/c;->n(Landroidx/preference/PreferenceGroup;)Ljava/util/List;

    move-result-object v5

    .line 16
    check-cast v5, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_5c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7d

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/preference/Preference;

    .line 17
    invoke-virtual {p0, p1}, Landroidx/preference/c;->q(Landroidx/preference/PreferenceGroup;)Z

    move-result v7

    if-eqz v7, :cond_77

    .line 18
    iget v7, p1, Landroidx/preference/PreferenceGroup;->X:I

    if-ge v4, v7, :cond_73

    goto :goto_77

    .line 19
    :cond_73
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7a

    .line 20
    :cond_77
    :goto_77
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_7a
    add-int/lit8 v4, v4, 0x1

    goto :goto_5c

    :cond_7d
    :goto_7d
    add-int/lit8 v3, v3, 0x1

    goto :goto_10

    .line 21
    :cond_80
    invoke-virtual {p0, p1}, Landroidx/preference/c;->q(Landroidx/preference/PreferenceGroup;)Z

    move-result v2

    if-eqz v2, :cond_9d

    .line 22
    iget v2, p1, Landroidx/preference/PreferenceGroup;->X:I

    if-le v4, v2, :cond_9d

    .line 23
    new-instance v2, Lx0/b;

    .line 24
    iget-object v3, p1, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 25
    iget-wide v4, p1, Landroidx/preference/Preference;->f:J

    .line 26
    invoke-direct {v2, v3, v1, v4, v5}, Lx0/b;-><init>(Landroid/content/Context;Ljava/util/List;J)V

    .line 27
    new-instance v1, Landroidx/preference/d;

    invoke-direct {v1, p0, p1}, Landroidx/preference/d;-><init>(Landroidx/preference/c;Landroidx/preference/PreferenceGroup;)V

    .line 28
    iput-object v1, v2, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 29
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_9d
    return-object v0
.end method

.method public final o(Ljava/util/List;Landroidx/preference/PreferenceGroup;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/preference/Preference;",
            ">;",
            "Landroidx/preference/PreferenceGroup;",
            ")V"
        }
    .end annotation

    .line 1
    monitor-enter p2

    .line 2
    :try_start_1
    iget-object v0, p2, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 3
    monitor-exit p2
    :try_end_7
    .catchall {:try_start_1 .. :try_end_7} :catchall_3d

    .line 4
    invoke-virtual {p2}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v0

    const/4 v1, 0x0

    :goto_c
    if-ge v1, v0, :cond_3c

    .line 5
    invoke-virtual {p2, v1}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v2

    .line 6
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    new-instance v3, Landroidx/preference/c$b;

    invoke-direct {v3, v2}, Landroidx/preference/c$b;-><init>(Landroidx/preference/Preference;)V

    .line 8
    iget-object v4, p0, Landroidx/preference/c;->f:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_27

    .line 9
    iget-object v4, p0, Landroidx/preference/c;->f:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    :cond_27
    instance-of v3, v2, Landroidx/preference/PreferenceGroup;

    if-eqz v3, :cond_37

    .line 11
    move-object v3, v2

    check-cast v3, Landroidx/preference/PreferenceGroup;

    .line 12
    instance-of v4, v3, Landroidx/preference/PreferenceScreen;

    xor-int/lit8 v4, v4, 0x1

    if-eqz v4, :cond_37

    .line 13
    invoke-virtual {p0, p1, v3}, Landroidx/preference/c;->o(Ljava/util/List;Landroidx/preference/PreferenceGroup;)V

    .line 14
    :cond_37
    iput-object p0, v2, Landroidx/preference/Preference;->K:Landroidx/preference/Preference$c;

    add-int/lit8 v1, v1, 0x1

    goto :goto_c

    :cond_3c
    return-void

    :catchall_3d
    move-exception p1

    .line 15
    :try_start_3e
    monitor-exit p2
    :try_end_3f
    .catchall {:try_start_3e .. :try_end_3f} :catchall_3d

    throw p1
.end method

.method public p(I)Landroidx/preference/Preference;
    .registers 3

    if-ltz p1, :cond_12

    .line 1
    invoke-virtual {p0}, Landroidx/preference/c;->c()I

    move-result v0

    if-lt p1, v0, :cond_9

    goto :goto_12

    .line 2
    :cond_9
    iget-object v0, p0, Landroidx/preference/c;->e:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/preference/Preference;

    return-object p1

    :cond_12
    :goto_12
    const/4 p1, 0x0

    return-object p1
.end method

.method public final q(Landroidx/preference/PreferenceGroup;)Z
    .registers 3

    .line 1
    iget p1, p1, Landroidx/preference/PreferenceGroup;->X:I

    const v0, 0x7fffffff

    if-eq p1, v0, :cond_9

    const/4 p1, 0x1

    goto :goto_a

    :cond_9
    const/4 p1, 0x0

    :goto_a
    return p1
.end method

.method public r()V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/preference/c;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_16

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/preference/Preference;

    const/4 v2, 0x0

    .line 2
    iput-object v2, v1, Landroidx/preference/Preference;->K:Landroidx/preference/Preference$c;

    goto :goto_6

    .line 3
    :cond_16
    iget-object v0, p0, Landroidx/preference/c;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 4
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Landroidx/preference/c;->d:Ljava/util/List;

    .line 5
    iget-object v0, p0, Landroidx/preference/c;->c:Landroidx/preference/PreferenceGroup;

    invoke-virtual {p0, v1, v0}, Landroidx/preference/c;->o(Ljava/util/List;Landroidx/preference/PreferenceGroup;)V

    .line 6
    iget-object v0, p0, Landroidx/preference/c;->c:Landroidx/preference/PreferenceGroup;

    invoke-virtual {p0, v0}, Landroidx/preference/c;->n(Landroidx/preference/PreferenceGroup;)Ljava/util/List;

    move-result-object v0

    .line 7
    iput-object v0, p0, Landroidx/preference/c;->e:Ljava/util/List;

    .line 8
    iget-object v0, p0, Landroidx/preference/c;->c:Landroidx/preference/PreferenceGroup;

    .line 9
    iget-object v0, v0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    if-eqz v0, :cond_39

    .line 10
    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getPreferenceComparisonCallback()Landroidx/preference/PreferenceManager$d;

    .line 11
    :cond_39
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->b()V

    .line 12
    iget-object v0, p0, Landroidx/preference/c;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_44
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_54

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/preference/Preference;

    .line 13
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_44

    :cond_54
    return-void
.end method

###### Class androidx.preference.c.a (androidx.preference.c$a)
.class public Landroidx/preference/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroidx/preference/c;


# direct methods
.method public constructor <init>(Landroidx/preference/c;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/preference/c$a;->d:Landroidx/preference/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/preference/c$a;->d:Landroidx/preference/c;

    invoke-virtual {v0}, Landroidx/preference/c;->r()V

    return-void
.end method

###### Class androidx.preference.c.b (androidx.preference.c$b)
.class public Landroidx/preference/c$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/preference/Preference;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Landroidx/preference/c$b;->c:Ljava/lang/String;

    .line 3
    iget v0, p1, Landroidx/preference/Preference;->I:I

    .line 4
    iput v0, p0, Landroidx/preference/c$b;->a:I

    .line 5
    iget p1, p1, Landroidx/preference/Preference;->J:I

    .line 6
    iput p1, p0, Landroidx/preference/c$b;->b:I

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .registers 5

    .line 1
    instance-of v0, p1, Landroidx/preference/c$b;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    .line 2
    :cond_6
    check-cast p1, Landroidx/preference/c$b;

    .line 3
    iget v0, p0, Landroidx/preference/c$b;->a:I

    iget v2, p1, Landroidx/preference/c$b;->a:I

    if-ne v0, v2, :cond_1f

    iget v0, p0, Landroidx/preference/c$b;->b:I

    iget v2, p1, Landroidx/preference/c$b;->b:I

    if-ne v0, v2, :cond_1f

    iget-object v0, p0, Landroidx/preference/c$b;->c:Ljava/lang/String;

    iget-object p1, p1, Landroidx/preference/c$b;->c:Ljava/lang/String;

    .line 4
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1f

    const/4 v1, 0x1

    :cond_1f
    return v1
.end method

.method public hashCode()I
    .registers 3

    .line 1
    iget v0, p0, Landroidx/preference/c$b;->a:I

    const/16 v1, 0x20f

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    .line 2
    iget v0, p0, Landroidx/preference/c$b;->b:I

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    .line 3
    iget-object v0, p0, Landroidx/preference/c$b;->c:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method
