###### Class xyz.aethersx2.android.TouchscreenControllerAxisView (xyz.aethersx2.android.TouchscreenControllerAxisView)
.class public final Lxyz/aethersx2/android/TouchscreenControllerAxisView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public d:Landroid/graphics/drawable/Drawable;

.field public e:Landroid/graphics/drawable/Drawable;

.field public f:Z

.field public g:I

.field public h:F

.field public i:F

.field public j:I

.field public k:I

.field public l:Ljava/lang/String;

.field public m:Z

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:I

.field public s:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->f:Z

    const/4 p2, -0x1

    .line 3
    iput p2, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->g:I

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    .line 5
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    .line 6
    iput p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->j:I

    .line 7
    iput p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->k:I

    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->m:Z

    .line 9
    iput p2, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->n:I

    .line 10
    iput p2, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->o:I

    .line 11
    iput p2, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->p:I

    .line 12
    iput p2, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->q:I

    .line 13
    iput p2, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->r:I

    .line 14
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->s:Z

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const p2, 0x7f08009e

    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->d:Landroid/graphics/drawable/Drawable;

    .line 16
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const p2, 0x7f0800a0

    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->e:Landroid/graphics/drawable/Drawable;

    .line 18
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    return-void
.end method


# virtual methods
.method public a()V
    .registers 3

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->f:Z

    const/4 v1, 0x0

    if-nez v0, :cond_12

    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    cmpl-float v0, v0, v1

    if-nez v0, :cond_12

    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    cmpl-float v0, v0, v1

    if-nez v0, :cond_12

    return-void

    :cond_12
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->f:Z

    .line 3
    iput v1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    .line 4
    iput v1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    .line 5
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->j:I

    .line 6
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->k:I

    const/4 v0, -0x1

    .line 7
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->g:I

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    invoke-virtual {p0}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->b()V

    return-void
.end method

.method public final b()V
    .registers 8

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->o:I

    const v1, -0x41570a3d    # -0.33f

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    if-ltz v0, :cond_24

    .line 2
    iget v4, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->n:I

    .line 3
    iget-boolean v5, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->s:Z

    if-eqz v5, :cond_18

    iget v5, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    invoke-static {v5, v3}, Ljava/lang/Math;->min(FF)F

    move-result v5

    neg-float v5, v5

    goto :goto_21

    .line 4
    :cond_18
    iget v5, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    cmpg-float v5, v5, v1

    if-gtz v5, :cond_20

    move v5, v2

    goto :goto_21

    :cond_20
    move v5, v3

    .line 5
    :goto_21
    invoke-static {v4, v0, v5}, Lxyz/aethersx2/android/NativeLibrary;->setPadValue(IIF)V

    .line 6
    :cond_24
    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->p:I

    const v4, 0x3ea8f5c3    # 0.33f

    if-ltz v0, :cond_44

    .line 7
    iget v5, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->n:I

    .line 8
    iget-boolean v6, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->s:Z

    if-eqz v6, :cond_38

    iget v6, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    invoke-static {v6, v3}, Ljava/lang/Math;->max(FF)F

    move-result v6

    goto :goto_41

    .line 9
    :cond_38
    iget v6, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    cmpl-float v6, v6, v4

    if-ltz v6, :cond_40

    move v6, v2

    goto :goto_41

    :cond_40
    move v6, v3

    .line 10
    :goto_41
    invoke-static {v5, v0, v6}, Lxyz/aethersx2/android/NativeLibrary;->setPadValue(IIF)V

    .line 11
    :cond_44
    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->q:I

    if-ltz v0, :cond_62

    .line 12
    iget v5, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->n:I

    .line 13
    iget-boolean v6, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->s:Z

    if-eqz v6, :cond_56

    iget v1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    move-result v1

    neg-float v1, v1

    goto :goto_5f

    .line 14
    :cond_56
    iget v6, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    cmpg-float v1, v6, v1

    if-gtz v1, :cond_5e

    move v1, v2

    goto :goto_5f

    :cond_5e
    move v1, v3

    .line 15
    :goto_5f
    invoke-static {v5, v0, v1}, Lxyz/aethersx2/android/NativeLibrary;->setPadValue(IIF)V

    .line 16
    :cond_62
    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->r:I

    if-ltz v0, :cond_7e

    .line 17
    iget v1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->n:I

    .line 18
    iget-boolean v5, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->s:Z

    if-eqz v5, :cond_73

    iget v2, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v2

    goto :goto_7b

    .line 19
    :cond_73
    iget v5, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    cmpl-float v4, v5, v4

    if-ltz v4, :cond_7a

    goto :goto_7b

    :cond_7a
    move v2, v3

    .line 20
    :goto_7b
    invoke-static {v1, v0, v2}, Lxyz/aethersx2/android/NativeLibrary;->setPadValue(IIF)V

    :cond_7e
    return-void
.end method

.method public getConfigName()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->l:Ljava/lang/String;

    return-object v0
.end method

.method public getDefaultVisibility()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->m:Z

    return v0
.end method

.method public getPointerId()I
    .registers 2

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->g:I

    return v0
.end method

.method public isPressed()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->f:Z

    return v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .registers 9

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v0

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v1

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v3

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v4

    sub-int/2addr v4, v0

    sub-int/2addr v4, v2

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    sub-int/2addr v2, v1

    sub-int/2addr v2, v3

    .line 8
    iget-object v3, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->d:Landroid/graphics/drawable/Drawable;

    add-int v5, v0, v4

    add-int v6, v1, v2

    invoke-virtual {v3, v0, v1, v5, v6}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 9
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    mul-int/lit8 v4, v4, 0x3

    .line 10
    div-int/lit8 v4, v4, 0x5

    mul-int/lit8 v2, v2, 0x3

    .line 11
    div-int/lit8 v2, v2, 0x5

    .line 12
    div-int/lit8 v4, v4, 0x2

    .line 13
    div-int/lit8 v2, v2, 0x2

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    .line 16
    iget v3, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->j:I

    add-int/2addr v0, v3

    .line 17
    iget v3, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->k:I

    add-int/2addr v1, v3

    .line 18
    iget-object v3, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->e:Landroid/graphics/drawable/Drawable;

    sub-int v5, v0, v4

    sub-int v6, v1, v2

    add-int/2addr v0, v4

    add-int/2addr v1, v2

    .line 19
    invoke-virtual {v3, v5, v6, v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 20
    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public setConfigName(Ljava/lang/String;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->l:Ljava/lang/String;

    return-void
.end method

.method public setDefaultVisibility(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->m:Z

    return-void
.end method

.method public setPointerId(I)V
    .registers 2

    .line 1
    iput p1, p0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->g:I

    return-void
.end method
