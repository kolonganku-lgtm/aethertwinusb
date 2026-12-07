###### Class n.a (n.a)
.class public Ln/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln/c;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ln/b;)Ln/d;
    .registers 2

    .line 1
    check-cast p1, Landroidx/cardview/widget/CardView$a;

    .line 2
    iget-object p1, p1, Landroidx/cardview/widget/CardView$a;->a:Landroid/graphics/drawable/Drawable;

    .line 3
    check-cast p1, Ln/d;

    return-object p1
.end method

.method public b(Ln/b;)F
    .registers 2

    .line 1
    invoke-virtual {p0, p1}, Ln/a;->a(Ln/b;)Ln/d;

    move-result-object p1

    .line 2
    iget p1, p1, Ln/d;->e:F

    return p1
.end method

.method public c(Ln/b;)F
    .registers 2

    .line 1
    invoke-virtual {p0, p1}, Ln/a;->a(Ln/b;)Ln/d;

    move-result-object p1

    .line 2
    iget p1, p1, Ln/d;->a:F

    return p1
.end method

.method public d(Ln/b;F)V
    .registers 8

    .line 1
    invoke-virtual {p0, p1}, Ln/a;->a(Ln/b;)Ln/d;

    move-result-object v0

    .line 2
    move-object v1, p1

    check-cast v1, Landroidx/cardview/widget/CardView$a;

    .line 3
    iget-object v2, v1, Landroidx/cardview/widget/CardView$a;->b:Landroidx/cardview/widget/CardView;

    invoke-virtual {v2}, Landroidx/cardview/widget/CardView;->getUseCompatPadding()Z

    move-result v2

    .line 4
    invoke-virtual {v1}, Landroidx/cardview/widget/CardView$a;->a()Z

    move-result v3

    .line 5
    iget v4, v0, Ln/d;->e:F

    cmpl-float v4, p2, v4

    if-nez v4, :cond_20

    iget-boolean v4, v0, Ln/d;->f:Z

    if-ne v4, v2, :cond_20

    iget-boolean v4, v0, Ln/d;->g:Z

    if-ne v4, v3, :cond_20

    goto :goto_2d

    .line 6
    :cond_20
    iput p2, v0, Ln/d;->e:F

    .line 7
    iput-boolean v2, v0, Ln/d;->f:Z

    .line 8
    iput-boolean v3, v0, Ln/d;->g:Z

    const/4 p2, 0x0

    .line 9
    invoke-virtual {v0, p2}, Ln/d;->c(Landroid/graphics/Rect;)V

    .line 10
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 11
    :goto_2d
    iget-object p2, v1, Landroidx/cardview/widget/CardView$a;->b:Landroidx/cardview/widget/CardView;

    invoke-virtual {p2}, Landroidx/cardview/widget/CardView;->getUseCompatPadding()Z

    move-result p2

    if-nez p2, :cond_3a

    const/4 p1, 0x0

    .line 12
    invoke-virtual {v1, p1, p1, p1, p1}, Landroidx/cardview/widget/CardView$a;->b(IIII)V

    goto :goto_65

    .line 13
    :cond_3a
    invoke-virtual {p0, p1}, Ln/a;->a(Ln/b;)Ln/d;

    move-result-object p2

    .line 14
    iget p2, p2, Ln/d;->e:F

    .line 15
    invoke-virtual {p0, p1}, Ln/a;->a(Ln/b;)Ln/d;

    move-result-object p1

    .line 16
    iget p1, p1, Ln/d;->a:F

    .line 17
    invoke-virtual {v1}, Landroidx/cardview/widget/CardView$a;->a()Z

    move-result v0

    invoke-static {p2, p1, v0}, Ln/e;->a(FFZ)F

    move-result v0

    float-to-double v2, v0

    .line 18
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v2

    double-to-int v0, v2

    .line 19
    invoke-virtual {v1}, Landroidx/cardview/widget/CardView$a;->a()Z

    move-result v2

    invoke-static {p2, p1, v2}, Ln/e;->b(FFZ)F

    move-result p1

    float-to-double p1, p1

    .line 20
    invoke-static {p1, p2}, Ljava/lang/Math;->ceil(D)D

    move-result-wide p1

    double-to-int p1, p1

    .line 21
    invoke-virtual {v1, v0, p1, v0, p1}, Landroidx/cardview/widget/CardView$a;->b(IIII)V

    :goto_65
    return-void
.end method
