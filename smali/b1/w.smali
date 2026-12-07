###### Class b1.w (b1.w)
.class public Lb1/w;
.super Lb1/j;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroid/view/ViewGroup;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:Lb1/x;


# direct methods
.method public constructor <init>(Lb1/x;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V
    .registers 5

    .line 1
    iput-object p1, p0, Lb1/w;->d:Lb1/x;

    iput-object p2, p0, Lb1/w;->a:Landroid/view/ViewGroup;

    iput-object p3, p0, Lb1/w;->b:Landroid/view/View;

    iput-object p4, p0, Lb1/w;->c:Landroid/view/View;

    invoke-direct {p0}, Lb1/j;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lb1/g;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lb1/w;->b:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    if-nez p1, :cond_14

    .line 2
    iget-object p1, p0, Lb1/w;->a:Landroid/view/ViewGroup;

    .line 3
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    move-result-object p1

    .line 4
    iget-object v0, p0, Lb1/w;->b:Landroid/view/View;

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    goto :goto_19

    .line 6
    :cond_14
    iget-object p1, p0, Lb1/w;->d:Lb1/x;

    invoke-virtual {p1}, Lb1/g;->d()V

    :goto_19
    return-void
.end method

.method public d(Lb1/g;)V
    .registers 5

    .line 1
    iget-object v0, p0, Lb1/w;->c:Landroid/view/View;

    const v1, 0x7f0901be

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 2
    iget-object v0, p0, Lb1/w;->a:Landroid/view/ViewGroup;

    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lb1/w;->b:Landroid/view/View;

    .line 5
    invoke-virtual {v0, v1}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 6
    invoke-virtual {p1, p0}, Lb1/g;->w(Lb1/g$d;)Lb1/g;

    return-void
.end method

.method public e(Lb1/g;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lb1/w;->a:Landroid/view/ViewGroup;

    .line 2
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lb1/w;->b:Landroid/view/View;

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    return-void
.end method
