###### Class androidx.fragment.app.o0 (androidx.fragment.app.o0)
.class public Landroidx/fragment/app/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroidx/fragment/app/n;

.field public final synthetic e:Landroidx/fragment/app/n;

.field public final synthetic f:Z

.field public final synthetic g:Lo/a;

.field public final synthetic h:Landroid/view/View;

.field public final synthetic i:Landroidx/fragment/app/s0;

.field public final synthetic j:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/n;Landroidx/fragment/app/n;ZLo/a;Landroid/view/View;Landroidx/fragment/app/s0;Landroid/graphics/Rect;)V
    .registers 8

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/o0;->d:Landroidx/fragment/app/n;

    iput-object p2, p0, Landroidx/fragment/app/o0;->e:Landroidx/fragment/app/n;

    iput-boolean p3, p0, Landroidx/fragment/app/o0;->f:Z

    iput-object p4, p0, Landroidx/fragment/app/o0;->g:Lo/a;

    iput-object p5, p0, Landroidx/fragment/app/o0;->h:Landroid/view/View;

    iput-object p6, p0, Landroidx/fragment/app/o0;->i:Landroidx/fragment/app/s0;

    iput-object p7, p0, Landroidx/fragment/app/o0;->j:Landroid/graphics/Rect;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/o0;->d:Landroidx/fragment/app/n;

    iget-object v1, p0, Landroidx/fragment/app/o0;->e:Landroidx/fragment/app/n;

    iget-boolean v2, p0, Landroidx/fragment/app/o0;->f:Z

    iget-object v3, p0, Landroidx/fragment/app/o0;->g:Lo/a;

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v3, v4}, Landroidx/fragment/app/q0;->c(Landroidx/fragment/app/n;Landroidx/fragment/app/n;ZLo/a;Z)V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/o0;->h:Landroid/view/View;

    if-eqz v0, :cond_17

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/o0;->i:Landroidx/fragment/app/s0;

    iget-object v2, p0, Landroidx/fragment/app/o0;->j:Landroid/graphics/Rect;

    invoke-virtual {v1, v0, v2}, Landroidx/fragment/app/s0;->j(Landroid/view/View;Landroid/graphics/Rect;)V

    :cond_17
    return-void
.end method
