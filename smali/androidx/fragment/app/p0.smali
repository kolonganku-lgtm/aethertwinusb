###### Class androidx.fragment.app.p0 (androidx.fragment.app.p0)
.class public Landroidx/fragment/app/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroidx/fragment/app/s0;

.field public final synthetic e:Lo/a;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Landroidx/fragment/app/q0$b;

.field public final synthetic h:Ljava/util/ArrayList;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Landroidx/fragment/app/n;

.field public final synthetic k:Landroidx/fragment/app/n;

.field public final synthetic l:Z

.field public final synthetic m:Ljava/util/ArrayList;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/s0;Lo/a;Ljava/lang/Object;Landroidx/fragment/app/q0$b;Ljava/util/ArrayList;Landroid/view/View;Landroidx/fragment/app/n;Landroidx/fragment/app/n;ZLjava/util/ArrayList;Ljava/lang/Object;Landroid/graphics/Rect;)V
    .registers 13

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/p0;->d:Landroidx/fragment/app/s0;

    iput-object p2, p0, Landroidx/fragment/app/p0;->e:Lo/a;

    iput-object p3, p0, Landroidx/fragment/app/p0;->f:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/fragment/app/p0;->g:Landroidx/fragment/app/q0$b;

    iput-object p5, p0, Landroidx/fragment/app/p0;->h:Ljava/util/ArrayList;

    iput-object p6, p0, Landroidx/fragment/app/p0;->i:Landroid/view/View;

    iput-object p7, p0, Landroidx/fragment/app/p0;->j:Landroidx/fragment/app/n;

    iput-object p8, p0, Landroidx/fragment/app/p0;->k:Landroidx/fragment/app/n;

    iput-boolean p9, p0, Landroidx/fragment/app/p0;->l:Z

    iput-object p10, p0, Landroidx/fragment/app/p0;->m:Ljava/util/ArrayList;

    iput-object p11, p0, Landroidx/fragment/app/p0;->n:Ljava/lang/Object;

    iput-object p12, p0, Landroidx/fragment/app/p0;->o:Landroid/graphics/Rect;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/p0;->d:Landroidx/fragment/app/s0;

    iget-object v1, p0, Landroidx/fragment/app/p0;->e:Lo/a;

    iget-object v2, p0, Landroidx/fragment/app/p0;->f:Ljava/lang/Object;

    iget-object v3, p0, Landroidx/fragment/app/p0;->g:Landroidx/fragment/app/q0$b;

    invoke-static {v0, v1, v2, v3}, Landroidx/fragment/app/q0;->e(Landroidx/fragment/app/s0;Lo/a;Ljava/lang/Object;Landroidx/fragment/app/q0$b;)Lo/a;

    move-result-object v0

    if-eqz v0, :cond_1e

    .line 2
    iget-object v1, p0, Landroidx/fragment/app/p0;->h:Ljava/util/ArrayList;

    invoke-virtual {v0}, Lo/a;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/p0;->h:Ljava/util/ArrayList;

    iget-object v2, p0, Landroidx/fragment/app/p0;->i:Landroid/view/View;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    :cond_1e
    iget-object v1, p0, Landroidx/fragment/app/p0;->j:Landroidx/fragment/app/n;

    iget-object v2, p0, Landroidx/fragment/app/p0;->k:Landroidx/fragment/app/n;

    iget-boolean v3, p0, Landroidx/fragment/app/p0;->l:Z

    const/4 v4, 0x0

    invoke-static {v1, v2, v3, v0, v4}, Landroidx/fragment/app/q0;->c(Landroidx/fragment/app/n;Landroidx/fragment/app/n;ZLo/a;Z)V

    .line 5
    iget-object v1, p0, Landroidx/fragment/app/p0;->f:Ljava/lang/Object;

    if-eqz v1, :cond_48

    .line 6
    iget-object v2, p0, Landroidx/fragment/app/p0;->d:Landroidx/fragment/app/s0;

    iget-object v3, p0, Landroidx/fragment/app/p0;->m:Ljava/util/ArrayList;

    iget-object v4, p0, Landroidx/fragment/app/p0;->h:Ljava/util/ArrayList;

    invoke-virtual {v2, v1, v3, v4}, Landroidx/fragment/app/s0;->x(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 7
    iget-object v1, p0, Landroidx/fragment/app/p0;->g:Landroidx/fragment/app/q0$b;

    iget-object v2, p0, Landroidx/fragment/app/p0;->n:Ljava/lang/Object;

    iget-boolean v3, p0, Landroidx/fragment/app/p0;->l:Z

    invoke-static {v0, v1, v2, v3}, Landroidx/fragment/app/q0;->k(Lo/a;Landroidx/fragment/app/q0$b;Ljava/lang/Object;Z)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_48

    .line 8
    iget-object v1, p0, Landroidx/fragment/app/p0;->d:Landroidx/fragment/app/s0;

    iget-object v2, p0, Landroidx/fragment/app/p0;->o:Landroid/graphics/Rect;

    invoke-virtual {v1, v0, v2}, Landroidx/fragment/app/s0;->j(Landroid/view/View;Landroid/graphics/Rect;)V

    :cond_48
    return-void
.end method
