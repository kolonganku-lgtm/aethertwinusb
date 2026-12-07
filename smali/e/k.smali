###### Class e.k (e.k)
.class public Le/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Le/h;


# direct methods
.method public constructor <init>(Le/h;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/k;->d:Le/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 1
    iget-object v0, p0, Le/k;->d:Le/h;

    iget-object v1, v0, Le/h;->t:Landroid/widget/PopupWindow;

    iget-object v0, v0, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    const/16 v2, 0x37

    const/4 v3, 0x0

    invoke-virtual {v1, v0, v2, v3, v3}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V

    .line 2
    iget-object v0, p0, Le/k;->d:Le/h;

    invoke-virtual {v0}, Le/h;->K()V

    .line 3
    iget-object v0, p0, Le/k;->d:Le/h;

    invoke-virtual {v0}, Le/h;->X()Z

    move-result v0

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz v0, :cond_47

    .line 4
    iget-object v0, p0, Le/k;->d:Le/h;

    iget-object v0, v0, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->setAlpha(F)V

    .line 5
    iget-object v0, p0, Le/k;->d:Le/h;

    iget-object v2, v0, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-static {v2}, Li0/o;->b(Landroid/view/View;)Li0/r;

    move-result-object v2

    invoke-virtual {v2, v1}, Li0/r;->a(F)Li0/r;

    iput-object v2, v0, Le/h;->v:Li0/r;

    .line 6
    iget-object v0, p0, Le/k;->d:Le/h;

    iget-object v0, v0, Le/h;->v:Li0/r;

    new-instance v1, Le/k$a;

    invoke-direct {v1, p0}, Le/k$a;-><init>(Le/k;)V

    .line 7
    iget-object v2, v0, Li0/r;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-eqz v2, :cond_55

    .line 8
    invoke-virtual {v0, v2, v1}, Li0/r;->e(Landroid/view/View;Li0/s;)V

    goto :goto_55

    .line 9
    :cond_47
    iget-object v0, p0, Le/k;->d:Le/h;

    iget-object v0, v0, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setAlpha(F)V

    .line 10
    iget-object v0, p0, Le/k;->d:Le/h;

    iget-object v0, v0, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, v3}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    :cond_55
    :goto_55
    return-void
.end method

###### Class e.k.a (e.k$a)
.class public Le/k$a;
.super Li0/t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/k;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Le/k;


# direct methods
.method public constructor <init>(Le/k;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/k$a;->a:Le/k;

    invoke-direct {p0}, Li0/t;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-object p1, p0, Le/k$a;->a:Le/k;

    iget-object p1, p1, Le/k;->d:Le/h;

    iget-object p1, p1, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setAlpha(F)V

    .line 2
    iget-object p1, p0, Le/k$a;->a:Le/k;

    iget-object p1, p1, Le/k;->d:Le/h;

    iget-object p1, p1, Le/h;->v:Li0/r;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Li0/r;->d(Li0/s;)Li0/r;

    .line 3
    iget-object p1, p0, Le/k$a;->a:Le/k;

    iget-object p1, p1, Le/k;->d:Le/h;

    iput-object v0, p1, Le/h;->v:Li0/r;

    return-void
.end method

.method public b(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-object p1, p0, Le/k$a;->a:Le/k;

    iget-object p1, p1, Le/k;->d:Le/h;

    iget-object p1, p1, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    return-void
.end method
