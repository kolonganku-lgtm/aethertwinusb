###### Class xyz.aethersx2.android.TouchscreenControllerDPadView (xyz.aethersx2.android.TouchscreenControllerDPadView)
.class public final Lxyz/aethersx2/android/TouchscreenControllerDPadView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final o:[I


# instance fields
.field public final d:[Landroid/graphics/drawable/Drawable;

.field public final e:[I

.field public final f:[Z

.field public g:Z

.field public h:I

.field public i:I

.field public j:I

.field public k:Ljava/lang/String;

.field public l:Z

.field public m:Z

.field public n:I


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x4

    new-array v0, v0, [I

    .line 1
    fill-array-data v0, :array_a

    sput-object v0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->o:[I

    return-void

    nop

    :array_a
    .array-data 4
        0x7f0800b6
        0x7f0800ae
        0x7f0800a3
        0x7f0800a7
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 6

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x4

    new-array p2, p1, [Landroid/graphics/drawable/Drawable;

    .line 2
    iput-object p2, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->d:[Landroid/graphics/drawable/Drawable;

    new-array p2, p1, [I

    .line 3
    fill-array-data p2, :array_3a

    iput-object p2, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->e:[I

    new-array p2, p1, [Z

    .line 4
    iput-object p2, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->f:[Z

    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    const/4 v0, -0x1

    .line 6
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->h:I

    .line 7
    iput p2, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->i:I

    .line 8
    iput p2, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->j:I

    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->l:Z

    .line 10
    iput-boolean p2, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->m:Z

    .line 11
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->n:I

    :goto_24
    if-ge p2, p1, :cond_39

    .line 12
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->d:[Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->o:[I

    aget v2, v2, p2

    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    aput-object v1, v0, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_24

    :cond_39
    return-void

    :array_3a
    .array-data 4
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data
.end method


# virtual methods
.method public final a(IIILandroid/graphics/Canvas;II)V
    .registers 10

    mul-int/2addr p2, p5

    add-int/2addr p5, p2

    mul-int/2addr p3, p6

    add-int/2addr p6, p3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->f:[Z

    aget-boolean v0, v0, p1

    if-eqz v0, :cond_1e

    const/4 v0, 0x1

    const/high16 v1, 0x41200000    # 10.0f

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    .line 3
    invoke-static {v0, v1, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v0

    float-to-int v0, v0

    sub-int/2addr p2, v0

    add-int/2addr p5, v0

    sub-int/2addr p3, v0

    add-int/2addr p6, v0

    .line 4
    :cond_1e
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->d:[Landroid/graphics/drawable/Drawable;

    aget-object p1, v0, p1

    .line 5
    invoke-virtual {p1, p2, p3, p5, p6}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 6
    invoke-virtual {p1, p4}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public b()V
    .registers 3

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    if-nez v0, :cond_d

    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->i:I

    if-nez v0, :cond_d

    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->j:I

    if-nez v0, :cond_d

    return-void

    :cond_d
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    const/4 v1, -0x1

    .line 3
    iput v1, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->h:I

    .line 4
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->i:I

    .line 5
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->j:I

    .line 6
    invoke-virtual {p0}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->c()V

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public final c()V
    .registers 14

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->i:I

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    const/4 v2, 0x0

    if-gez v0, :cond_b

    move v0, v2

    goto :goto_e

    :cond_b
    if-le v0, v1, :cond_e

    move v0, v1

    :cond_e
    :goto_e
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    const/4 v3, 0x3

    div-int/2addr v1, v3

    div-int/2addr v0, v1

    .line 2
    iget v1, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->j:I

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v4

    if-gez v1, :cond_1f

    move v1, v2

    goto :goto_22

    :cond_1f
    if-le v1, v4, :cond_22

    move v1, v4

    :cond_22
    :goto_22
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v4

    div-int/2addr v4, v3

    div-int/2addr v1, v4

    .line 3
    iget-object v4, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->f:[Z

    aget-boolean v5, v4, v2

    const/4 v6, 0x1

    .line 4
    aget-boolean v7, v4, v6

    const/4 v8, 0x2

    .line 5
    aget-boolean v9, v4, v8

    .line 6
    aget-boolean v10, v4, v3

    .line 7
    iget-boolean v11, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    if-eqz v11, :cond_3c

    if-nez v1, :cond_3c

    move v12, v6

    goto :goto_3d

    :cond_3c
    move v12, v2

    :goto_3d
    aput-boolean v12, v4, v2

    if-eqz v11, :cond_45

    if-lt v0, v8, :cond_45

    move v12, v6

    goto :goto_46

    :cond_45
    move v12, v2

    .line 8
    :goto_46
    aput-boolean v12, v4, v6

    if-eqz v11, :cond_4e

    if-lt v1, v8, :cond_4e

    move v1, v6

    goto :goto_4f

    :cond_4e
    move v1, v2

    .line 9
    :goto_4f
    aput-boolean v1, v4, v8

    if-eqz v11, :cond_57

    if-nez v0, :cond_57

    move v0, v6

    goto :goto_58

    :cond_57
    move v0, v2

    .line 10
    :goto_58
    aput-boolean v0, v4, v3

    move v0, v2

    :goto_5b
    const/4 v1, 0x4

    if-ge v0, v1, :cond_78

    .line 11
    iget-object v1, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->e:[I

    aget v4, v1, v0

    if-ltz v4, :cond_75

    .line 12
    iget v4, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->n:I

    aget v1, v1, v0

    .line 13
    iget-object v11, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->f:[Z

    aget-boolean v11, v11, v0

    if-eqz v11, :cond_71

    const/high16 v11, 0x3f800000    # 1.0f

    goto :goto_72

    :cond_71
    const/4 v11, 0x0

    .line 14
    :goto_72
    invoke-static {v4, v1, v11}, Lxyz/aethersx2/android/NativeLibrary;->setPadValue(IIF)V

    :cond_75
    add-int/lit8 v0, v0, 0x1

    goto :goto_5b

    .line 15
    :cond_78
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->m:Z

    if-eqz v0, :cond_bd

    .line 16
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->f:[Z

    aget-boolean v1, v0, v2

    const/16 v4, 0x8

    if-eq v5, v1, :cond_8e

    .line 17
    aget-boolean v0, v0, v2

    if-eqz v0, :cond_8a

    move v0, v6

    goto :goto_8b

    :cond_8a
    move v0, v4

    :goto_8b
    invoke-virtual {p0, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 18
    :cond_8e
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->f:[Z

    aget-boolean v1, v0, v6

    if-eq v7, v1, :cond_9e

    .line 19
    aget-boolean v0, v0, v6

    if-eqz v0, :cond_9a

    move v0, v6

    goto :goto_9b

    :cond_9a
    move v0, v4

    :goto_9b
    invoke-virtual {p0, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 20
    :cond_9e
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->f:[Z

    aget-boolean v1, v0, v8

    if-eq v9, v1, :cond_ae

    .line 21
    aget-boolean v0, v0, v8

    if-eqz v0, :cond_aa

    move v0, v6

    goto :goto_ab

    :cond_aa
    move v0, v4

    :goto_ab
    invoke-virtual {p0, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 22
    :cond_ae
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->f:[Z

    aget-boolean v1, v0, v3

    if-eq v10, v1, :cond_bd

    .line 23
    aget-boolean v0, v0, v3

    if-eqz v0, :cond_b9

    goto :goto_ba

    :cond_b9
    move v6, v4

    :goto_ba
    invoke-virtual {p0, v6}, Landroid/view/View;->performHapticFeedback(I)Z

    :cond_bd
    return-void
.end method

.method public getConfigName()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->k:Ljava/lang/String;

    return-object v0
.end method

.method public getDefaultVisibility()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->l:Z

    return v0
.end method

.method public getPointerId()I
    .registers 2

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->h:I

    return v0
.end method

.method public isPressed()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    return v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .registers 11

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    .line 4
    div-int/lit8 v0, v0, 0x3

    .line 5
    div-int/lit8 v1, v1, 0x3

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    move-object v2, p0

    move-object v6, p1

    move v7, v0

    move v8, v1

    .line 6
    invoke-virtual/range {v2 .. v8}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->a(IIILandroid/graphics/Canvas;II)V

    const/4 v3, 0x1

    const/4 v4, 0x2

    const/4 v5, 0x1

    .line 7
    invoke-virtual/range {v2 .. v8}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->a(IIILandroid/graphics/Canvas;II)V

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x2

    .line 8
    invoke-virtual/range {v2 .. v8}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->a(IIILandroid/graphics/Canvas;II)V

    const/4 v3, 0x3

    const/4 v4, 0x0

    const/4 v5, 0x1

    .line 9
    invoke-virtual/range {v2 .. v8}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->a(IIILandroid/graphics/Canvas;II)V

    return-void
.end method

.method public setConfigName(Ljava/lang/String;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->k:Ljava/lang/String;

    return-void
.end method

.method public setDefaultVisibility(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->l:Z

    return-void
.end method

.method public setHapticFeedback(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->m:Z

    return-void
.end method

.method public setPointerId(I)V
    .registers 2

    .line 1
    iput p1, p0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->h:I

    return-void
.end method
