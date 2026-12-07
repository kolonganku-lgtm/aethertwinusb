###### Class x0.g (x0.g)
.class public Lx0/g;
.super Landroidx/recyclerview/widget/z;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final f:Landroidx/recyclerview/widget/RecyclerView;

.field public final g:Li0/a;

.field public final h:Li0/a;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/z;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 2
    iget-object v0, p0, Landroidx/recyclerview/widget/z;->e:Landroidx/recyclerview/widget/z$a;

    .line 3
    iput-object v0, p0, Lx0/g;->g:Li0/a;

    .line 4
    new-instance v0, Lx0/g$a;

    invoke-direct {v0, p0}, Lx0/g$a;-><init>(Lx0/g;)V

    iput-object v0, p0, Lx0/g;->h:Li0/a;

    .line 5
    iput-object p1, p0, Lx0/g;->f:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method


# virtual methods
.method public j()Li0/a;
    .registers 2

    .line 1
    iget-object v0, p0, Lx0/g;->h:Li0/a;

    return-object v0
.end method

###### Class x0.g.a (x0.g$a)
.class public Lx0/g$a;
.super Li0/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx0/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lx0/g;


# direct methods
.method public constructor <init>(Lx0/g;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lx0/g$a;->d:Lx0/g;

    invoke-direct {p0}, Li0/a;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Landroid/view/View;Lj0/b;)V
    .registers 5

    .line 1
    iget-object v0, p0, Lx0/g$a;->d:Lx0/g;

    iget-object v0, v0, Lx0/g;->g:Li0/a;

    invoke-virtual {v0, p1, p2}, Li0/a;->d(Landroid/view/View;Lj0/b;)V

    .line 2
    iget-object v0, p0, Lx0/g$a;->d:Lx0/g;

    iget-object v0, v0, Lx0/g;->f:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->K(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$b0;

    move-result-object p1

    if-eqz p1, :cond_19

    .line 4
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$b0;->e()I

    move-result p1

    goto :goto_1a

    :cond_19
    const/4 p1, -0x1

    .line 5
    :goto_1a
    iget-object v0, p0, Lx0/g$a;->d:Lx0/g;

    iget-object v0, v0, Lx0/g;->f:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$e;

    move-result-object v0

    .line 6
    instance-of v1, v0, Landroidx/preference/c;

    if-nez v1, :cond_27

    return-void

    .line 7
    :cond_27
    check-cast v0, Landroidx/preference/c;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/preference/c;->p(I)Landroidx/preference/Preference;

    move-result-object p1

    if-nez p1, :cond_30

    return-void

    .line 9
    :cond_30
    invoke-virtual {p1, p2}, Landroidx/preference/Preference;->y(Lj0/b;)V

    return-void
.end method

.method public g(Landroid/view/View;ILandroid/os/Bundle;)Z
    .registers 5

    .line 1
    iget-object v0, p0, Lx0/g$a;->d:Lx0/g;

    iget-object v0, v0, Lx0/g;->g:Li0/a;

    invoke-virtual {v0, p1, p2, p3}, Li0/a;->g(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method
