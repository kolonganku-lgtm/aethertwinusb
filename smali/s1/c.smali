###### Class s1.c (s1.c)
.class public Ls1/c;
.super Landroid/widget/FrameLayout;
.source "SourceFile"

# interfaces
.implements Ls1/d;


# virtual methods
.method public a()V
    .registers 2

    const/4 v0, 0x0

    .line 1
    throw v0
.end method

.method public b()V
    .registers 2

    const/4 v0, 0x0

    .line 1
    throw v0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .registers 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingSuperCall"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public getCircularRevealOverlayDrawable()Landroid/graphics/drawable/Drawable;
    .registers 2

    const/4 v0, 0x0

    .line 1
    throw v0
.end method

.method public getCircularRevealScrimColor()I
    .registers 2

    const/4 v0, 0x0

    .line 1
    throw v0
.end method

.method public getRevealInfo()Ls1/d$e;
    .registers 2

    const/4 v0, 0x0

    .line 1
    throw v0
.end method

.method public isOpaque()Z
    .registers 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->isOpaque()Z

    move-result v0

    return v0
.end method

.method public setCircularRevealOverlayDrawable(Landroid/graphics/drawable/Drawable;)V
    .registers 2

    const/4 p1, 0x0

    .line 1
    throw p1
.end method

.method public setCircularRevealScrimColor(I)V
    .registers 2

    const/4 p1, 0x0

    .line 1
    throw p1
.end method

.method public setRevealInfo(Ls1/d$e;)V
    .registers 2

    const/4 p1, 0x0

    .line 1
    throw p1
.end method
