###### Class androidx.constraintlayout.widget.c (androidx.constraintlayout.widget.c)
.class public Landroidx/constraintlayout/widget/c;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/widget/c$a;
    }
.end annotation


# instance fields
.field public d:Landroidx/constraintlayout/widget/b;


# virtual methods
.method public generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .registers 3

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/c$a;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroidx/constraintlayout/widget/c$a;-><init>(II)V

    return-object v0
.end method

.method public generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .registers 4

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/c$a;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Landroidx/constraintlayout/widget/c$a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .registers 3

    .line 2
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    invoke-direct {v0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout$a;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public getConstraintSet()Landroidx/constraintlayout/widget/b;
    .registers 10

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/c;->d:Landroidx/constraintlayout/widget/b;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Landroidx/constraintlayout/widget/b;

    invoke-direct {v0}, Landroidx/constraintlayout/widget/b;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/c;->d:Landroidx/constraintlayout/widget/b;

    .line 3
    :cond_b
    iget-object v0, p0, Landroidx/constraintlayout/widget/c;->d:Landroidx/constraintlayout/widget/b;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    .line 5
    iget-object v2, v0, Landroidx/constraintlayout/widget/b;->c:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    const/4 v2, 0x0

    :goto_1a
    if-ge v2, v1, :cond_93

    .line 6
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    .line 7
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, Landroidx/constraintlayout/widget/c$a;

    .line 8
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v5

    .line 9
    iget-boolean v6, v0, Landroidx/constraintlayout/widget/b;->b:Z

    if-eqz v6, :cond_3a

    const/4 v6, -0x1

    if-eq v5, v6, :cond_32

    goto :goto_3a

    .line 10
    :cond_32
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "All children of ConstraintLayout must have ids to use ConstraintSet"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 11
    :cond_3a
    :goto_3a
    iget-object v6, v0, Landroidx/constraintlayout/widget/b;->c:Ljava/util/HashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_54

    .line 12
    iget-object v6, v0, Landroidx/constraintlayout/widget/b;->c:Ljava/util/HashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-instance v8, Landroidx/constraintlayout/widget/b$a;

    invoke-direct {v8}, Landroidx/constraintlayout/widget/b$a;-><init>()V

    invoke-virtual {v6, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    :cond_54
    iget-object v6, v0, Landroidx/constraintlayout/widget/b;->c:Ljava/util/HashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/constraintlayout/widget/b$a;

    if-nez v6, :cond_63

    goto :goto_90

    .line 14
    :cond_63
    instance-of v7, v3, Landroidx/constraintlayout/widget/a;

    if-eqz v7, :cond_8d

    .line 15
    check-cast v3, Landroidx/constraintlayout/widget/a;

    .line 16
    invoke-virtual {v6, v5, v4}, Landroidx/constraintlayout/widget/b$a;->c(ILandroidx/constraintlayout/widget/c$a;)V

    .line 17
    instance-of v7, v3, Landroidx/constraintlayout/widget/Barrier;

    if-eqz v7, :cond_8d

    .line 18
    iget-object v7, v6, Landroidx/constraintlayout/widget/b$a;->d:Landroidx/constraintlayout/widget/b$b;

    const/4 v8, 0x1

    iput v8, v7, Landroidx/constraintlayout/widget/b$b;->h0:I

    .line 19
    check-cast v3, Landroidx/constraintlayout/widget/Barrier;

    .line 20
    invoke-virtual {v3}, Landroidx/constraintlayout/widget/Barrier;->getType()I

    move-result v8

    iput v8, v7, Landroidx/constraintlayout/widget/b$b;->f0:I

    .line 21
    iget-object v7, v6, Landroidx/constraintlayout/widget/b$a;->d:Landroidx/constraintlayout/widget/b$b;

    invoke-virtual {v3}, Landroidx/constraintlayout/widget/a;->getReferencedIds()[I

    move-result-object v8

    iput-object v8, v7, Landroidx/constraintlayout/widget/b$b;->i0:[I

    .line 22
    iget-object v7, v6, Landroidx/constraintlayout/widget/b$a;->d:Landroidx/constraintlayout/widget/b$b;

    invoke-virtual {v3}, Landroidx/constraintlayout/widget/Barrier;->getMargin()I

    move-result v3

    iput v3, v7, Landroidx/constraintlayout/widget/b$b;->g0:I

    .line 23
    :cond_8d
    invoke-virtual {v6, v5, v4}, Landroidx/constraintlayout/widget/b$a;->c(ILandroidx/constraintlayout/widget/c$a;)V

    :goto_90
    add-int/lit8 v2, v2, 0x1

    goto :goto_1a

    .line 24
    :cond_93
    iget-object v0, p0, Landroidx/constraintlayout/widget/c;->d:Landroidx/constraintlayout/widget/b;

    return-object v0
.end method

.method public onLayout(ZIIII)V
    .registers 6

    return-void
.end method

###### Class androidx.constraintlayout.widget.c.a (androidx.constraintlayout.widget.c$a)
.class public Landroidx/constraintlayout/widget/c$a;
.super Landroidx/constraintlayout/widget/ConstraintLayout$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public A0:F

.field public B0:F

.field public C0:F

.field public q0:F

.field public r0:Z

.field public s0:F

.field public t0:F

.field public u0:F

.field public v0:F

.field public w0:F

.field public x0:F

.field public y0:F

.field public z0:F


# direct methods
.method public constructor <init>(II)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$a;-><init>(II)V

    const/high16 p1, 0x3f800000    # 1.0f

    .line 2
    iput p1, p0, Landroidx/constraintlayout/widget/c$a;->q0:F

    const/4 p2, 0x0

    .line 3
    iput-boolean p2, p0, Landroidx/constraintlayout/widget/c$a;->r0:Z

    const/4 p2, 0x0

    .line 4
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->s0:F

    .line 5
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->t0:F

    .line 6
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->u0:F

    .line 7
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->v0:F

    .line 8
    iput p1, p0, Landroidx/constraintlayout/widget/c$a;->w0:F

    .line 9
    iput p1, p0, Landroidx/constraintlayout/widget/c$a;->x0:F

    .line 10
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->y0:F

    .line 11
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->z0:F

    .line 12
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->A0:F

    .line 13
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->B0:F

    .line 14
    iput p2, p0, Landroidx/constraintlayout/widget/c$a;->C0:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 6

    .line 15
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/high16 v0, 0x3f800000    # 1.0f

    .line 16
    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->q0:F

    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/c$a;->r0:Z

    const/4 v2, 0x0

    .line 18
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->s0:F

    .line 19
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->t0:F

    .line 20
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->u0:F

    .line 21
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->v0:F

    .line 22
    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->w0:F

    .line 23
    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->x0:F

    .line 24
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->y0:F

    .line 25
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->z0:F

    .line 26
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->A0:F

    .line 27
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->B0:F

    .line 28
    iput v2, p0, Landroidx/constraintlayout/widget/c$a;->C0:F

    .line 29
    sget-object v0, Lu/e;->d:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    :goto_2b
    if-ge v1, p2, :cond_d7

    .line 31
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v0

    const/16 v2, 0xf

    if-ne v0, v2, :cond_3f

    .line 32
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->q0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->q0:F

    goto/16 :goto_d3

    :cond_3f
    const/16 v2, 0x1c

    if-ne v0, v2, :cond_50

    .line 33
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->s0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->s0:F

    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/c$a;->r0:Z

    goto/16 :goto_d3

    :cond_50
    const/16 v2, 0x17

    if-ne v0, v2, :cond_5e

    .line 35
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->u0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->u0:F

    goto/16 :goto_d3

    :cond_5e
    const/16 v2, 0x18

    if-ne v0, v2, :cond_6c

    .line 36
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->v0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->v0:F

    goto/16 :goto_d3

    :cond_6c
    const/16 v2, 0x16

    if-ne v0, v2, :cond_79

    .line 37
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->t0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->t0:F

    goto :goto_d3

    :cond_79
    const/16 v2, 0x14

    if-ne v0, v2, :cond_86

    .line 38
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->w0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->w0:F

    goto :goto_d3

    :cond_86
    const/16 v2, 0x15

    if-ne v0, v2, :cond_93

    .line 39
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->x0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->x0:F

    goto :goto_d3

    :cond_93
    const/16 v2, 0x10

    if-ne v0, v2, :cond_a0

    .line 40
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->y0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->y0:F

    goto :goto_d3

    :cond_a0
    const/16 v2, 0x11

    if-ne v0, v2, :cond_ad

    .line 41
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->z0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->z0:F

    goto :goto_d3

    :cond_ad
    const/16 v2, 0x12

    if-ne v0, v2, :cond_ba

    .line 42
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->A0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->A0:F

    goto :goto_d3

    :cond_ba
    const/16 v2, 0x13

    if-ne v0, v2, :cond_c7

    .line 43
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->B0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->B0:F

    goto :goto_d3

    :cond_c7
    const/16 v2, 0x1b

    if-ne v0, v2, :cond_d3

    .line 44
    iget v2, p0, Landroidx/constraintlayout/widget/c$a;->C0:F

    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/widget/c$a;->C0:F

    :cond_d3
    :goto_d3
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_2b

    .line 45
    :cond_d7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method
