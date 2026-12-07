###### Class i.e (i.e)
.class public Li/e;
.super Landroid/view/ActionMode;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li/e$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Li/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Li/a;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroid/view/ActionMode;-><init>()V

    .line 2
    iput-object p1, p0, Li/e;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Li/e;->b:Li/a;

    return-void
.end method


# virtual methods
.method public finish()V
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0}, Li/a;->c()V

    return-void
.end method

.method public getCustomView()Landroid/view/View;
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0}, Li/a;->d()Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method public getMenu()Landroid/view/Menu;
    .registers 4

    .line 1
    new-instance v0, Lj/e;

    iget-object v1, p0, Li/e;->a:Landroid/content/Context;

    iget-object v2, p0, Li/e;->b:Li/a;

    invoke-virtual {v2}, Li/a;->e()Landroid/view/Menu;

    move-result-object v2

    check-cast v2, Ld0/a;

    invoke-direct {v0, v1, v2}, Lj/e;-><init>(Landroid/content/Context;Ld0/a;)V

    return-object v0
.end method

.method public getMenuInflater()Landroid/view/MenuInflater;
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0}, Li/a;->f()Landroid/view/MenuInflater;

    move-result-object v0

    return-object v0
.end method

.method public getSubtitle()Ljava/lang/CharSequence;
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0}, Li/a;->g()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public getTag()Ljava/lang/Object;
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    .line 2
    iget-object v0, v0, Li/a;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0}, Li/a;->h()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public getTitleOptionalHint()Z
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    .line 2
    iget-boolean v0, v0, Li/a;->e:Z

    return v0
.end method

.method public invalidate()V
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0}, Li/a;->i()V

    return-void
.end method

.method public isTitleOptional()Z
    .registers 2

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0}, Li/a;->j()Z

    move-result v0

    return v0
.end method

.method public setCustomView(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0, p1}, Li/a;->k(Landroid/view/View;)V

    return-void
.end method

.method public setSubtitle(I)V
    .registers 3

    .line 2
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0, p1}, Li/a;->l(I)V

    return-void
.end method

.method public setSubtitle(Ljava/lang/CharSequence;)V
    .registers 3

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0, p1}, Li/a;->m(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setTag(Ljava/lang/Object;)V
    .registers 3

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    .line 2
    iput-object p1, v0, Li/a;->d:Ljava/lang/Object;

    return-void
.end method

.method public setTitle(I)V
    .registers 3

    .line 2
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0, p1}, Li/a;->n(I)V

    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .registers 3

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0, p1}, Li/a;->o(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setTitleOptionalHint(Z)V
    .registers 3

    .line 1
    iget-object v0, p0, Li/e;->b:Li/a;

    invoke-virtual {v0, p1}, Li/a;->p(Z)V

    return-void
.end method

###### Class i.e.a (i.e$a)
.class public Li/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/view/ActionMode$Callback;

.field public final b:Landroid/content/Context;

.field public final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Li/e;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lo/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo/h<",
            "Landroid/view/Menu;",
            "Landroid/view/Menu;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/ActionMode$Callback;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Li/e$a;->b:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Li/e$a;->a:Landroid/view/ActionMode$Callback;

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Li/e$a;->c:Ljava/util/ArrayList;

    .line 5
    new-instance p1, Lo/h;

    invoke-direct {p1}, Lo/h;-><init>()V

    iput-object p1, p0, Li/e$a;->d:Lo/h;

    return-void
.end method


# virtual methods
.method public a(Li/a;Landroid/view/Menu;)Z
    .registers 4

    .line 1
    iget-object v0, p0, Li/e$a;->a:Landroid/view/ActionMode$Callback;

    invoke-virtual {p0, p1}, Li/e$a;->e(Li/a;)Landroid/view/ActionMode;

    move-result-object p1

    .line 2
    invoke-virtual {p0, p2}, Li/e$a;->f(Landroid/view/Menu;)Landroid/view/Menu;

    move-result-object p2

    .line 3
    invoke-interface {v0, p1, p2}, Landroid/view/ActionMode$Callback;->onPrepareActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public b(Li/a;Landroid/view/MenuItem;)Z
    .registers 6

    .line 1
    iget-object v0, p0, Li/e$a;->a:Landroid/view/ActionMode$Callback;

    invoke-virtual {p0, p1}, Li/e$a;->e(Li/a;)Landroid/view/ActionMode;

    move-result-object p1

    new-instance v1, Lj/c;

    iget-object v2, p0, Li/e$a;->b:Landroid/content/Context;

    check-cast p2, Ld0/b;

    invoke-direct {v1, v2, p2}, Lj/c;-><init>(Landroid/content/Context;Ld0/b;)V

    invoke-interface {v0, p1, v1}, Landroid/view/ActionMode$Callback;->onActionItemClicked(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public c(Li/a;)V
    .registers 3

    .line 1
    iget-object v0, p0, Li/e$a;->a:Landroid/view/ActionMode$Callback;

    invoke-virtual {p0, p1}, Li/e$a;->e(Li/a;)Landroid/view/ActionMode;

    move-result-object p1

    invoke-interface {v0, p1}, Landroid/view/ActionMode$Callback;->onDestroyActionMode(Landroid/view/ActionMode;)V

    return-void
.end method

.method public d(Li/a;Landroid/view/Menu;)Z
    .registers 4

    .line 1
    iget-object v0, p0, Li/e$a;->a:Landroid/view/ActionMode$Callback;

    invoke-virtual {p0, p1}, Li/e$a;->e(Li/a;)Landroid/view/ActionMode;

    move-result-object p1

    .line 2
    invoke-virtual {p0, p2}, Li/e$a;->f(Landroid/view/Menu;)Landroid/view/Menu;

    move-result-object p2

    .line 3
    invoke-interface {v0, p1, p2}, Landroid/view/ActionMode$Callback;->onCreateActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public e(Li/a;)Landroid/view/ActionMode;
    .registers 6

    .line 1
    iget-object v0, p0, Li/e$a;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_7
    if-ge v1, v0, :cond_1b

    .line 2
    iget-object v2, p0, Li/e$a;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Li/e;

    if-eqz v2, :cond_18

    .line 3
    iget-object v3, v2, Li/e;->b:Li/a;

    if-ne v3, p1, :cond_18

    return-object v2

    :cond_18
    add-int/lit8 v1, v1, 0x1

    goto :goto_7

    .line 4
    :cond_1b
    new-instance v0, Li/e;

    iget-object v1, p0, Li/e$a;->b:Landroid/content/Context;

    invoke-direct {v0, v1, p1}, Li/e;-><init>(Landroid/content/Context;Li/a;)V

    .line 5
    iget-object p1, p0, Li/e$a;->c:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public final f(Landroid/view/Menu;)Landroid/view/Menu;
    .registers 5

    .line 1
    iget-object v0, p0, Li/e$a;->d:Lo/h;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, v1}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 3
    check-cast v0, Landroid/view/Menu;

    if-nez v0, :cond_1a

    .line 4
    new-instance v0, Lj/e;

    iget-object v1, p0, Li/e$a;->b:Landroid/content/Context;

    move-object v2, p1

    check-cast v2, Ld0/a;

    invoke-direct {v0, v1, v2}, Lj/e;-><init>(Landroid/content/Context;Ld0/a;)V

    .line 5
    iget-object v1, p0, Li/e$a;->d:Lo/h;

    invoke-virtual {v1, p1, v0}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1a
    return-object v0
.end method
