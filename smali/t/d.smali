###### Class t.d (t.d)
.class public Lt/d;
.super Landroidx/constraintlayout/widget/ConstraintLayout;
.source "SourceFile"

# interfaces
.implements Li0/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt/d$c;,
        Lt/d$b;,
        Lt/d$d;
    }
.end annotation


# static fields
.field public static final synthetic R:I


# instance fields
.field public A:F

.field public B:F

.field public C:J

.field public D:F

.field public E:Lt/d$c;

.field public F:Lt/b;

.field public G:Z

.field public H:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lt/c;",
            ">;"
        }
    .end annotation
.end field

.field public I:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lt/c;",
            ">;"
        }
    .end annotation
.end field

.field public J:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lt/d$c;",
            ">;"
        }
    .end annotation
.end field

.field public K:I

.field public L:F

.field public M:Z

.field public N:Lt/d$b;

.field public O:Z

.field public P:Lt/d$d;

.field public Q:Z

.field public v:F

.field public w:I

.field public x:I

.field public y:I

.field public z:F


# virtual methods
.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .registers 3

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lt/d;->s(Z)V

    .line 2
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public g(Landroid/view/View;Landroid/view/View;II)V
    .registers 5

    .line 1
    invoke-virtual {p0}, Lt/d;->getNanoTime()J

    return-void
.end method

.method public getConstraintSetIds()[I
    .registers 2

    const/4 v0, 0x0

    return-object v0
.end method

.method public getCurrentState()I
    .registers 2

    .line 1
    iget v0, p0, Lt/d;->x:I

    return v0
.end method

.method public getDefinedTransitions()Ljava/util/ArrayList;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lt/e$a;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public getDesignTool()Lt/b;
    .registers 2

    .line 1
    iget-object v0, p0, Lt/d;->F:Lt/b;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Lt/b;

    invoke-direct {v0, p0}, Lt/b;-><init>(Lt/d;)V

    iput-object v0, p0, Lt/d;->F:Lt/b;

    .line 3
    :cond_b
    iget-object v0, p0, Lt/d;->F:Lt/b;

    return-object v0
.end method

.method public getEndState()I
    .registers 2

    .line 1
    iget v0, p0, Lt/d;->y:I

    return v0
.end method

.method public getNanoTime()J
    .registers 3

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    return-wide v0
.end method

.method public getProgress()F
    .registers 2

    .line 1
    iget v0, p0, Lt/d;->B:F

    return v0
.end method

.method public getScene()Lt/e;
    .registers 2

    const/4 v0, 0x0

    return-object v0
.end method

.method public getStartState()I
    .registers 2

    .line 1
    iget v0, p0, Lt/d;->w:I

    return v0
.end method

.method public getTargetPosition()F
    .registers 2

    .line 1
    iget v0, p0, Lt/d;->D:F

    return v0
.end method

.method public getTransitionState()Landroid/os/Bundle;
    .registers 5

    .line 1
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Lt/d$b;

    invoke-direct {v0, p0}, Lt/d$b;-><init>(Lt/d;)V

    iput-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 3
    :cond_b
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 4
    iget-object v1, v0, Lt/d$b;->e:Lt/d;

    .line 5
    iget v2, v1, Lt/d;->y:I

    .line 6
    iput v2, v0, Lt/d$b;->d:I

    .line 7
    iget v2, v1, Lt/d;->w:I

    .line 8
    iput v2, v0, Lt/d$b;->c:I

    .line 9
    invoke-virtual {v1}, Lt/d;->getVelocity()F

    move-result v1

    iput v1, v0, Lt/d$b;->b:F

    .line 10
    iget-object v1, v0, Lt/d$b;->e:Lt/d;

    invoke-virtual {v1}, Lt/d;->getProgress()F

    move-result v1

    iput v1, v0, Lt/d$b;->a:F

    .line 11
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 13
    iget v2, v0, Lt/d$b;->a:F

    const-string v3, "motion.progress"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 14
    iget v2, v0, Lt/d$b;->b:F

    const-string v3, "motion.velocity"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 15
    iget v2, v0, Lt/d$b;->c:I

    const-string v3, "motion.StartState"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 16
    iget v0, v0, Lt/d$b;->d:I

    const-string v2, "motion.EndState"

    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    return-object v1
.end method

.method public getTransitionTimeMs()J
    .registers 3

    .line 1
    iget v0, p0, Lt/d;->z:F

    const/high16 v1, 0x447a0000    # 1000.0f

    mul-float/2addr v0, v1

    float-to-long v0, v0

    return-wide v0
.end method

.method public getVelocity()F
    .registers 2

    .line 1
    iget v0, p0, Lt/d;->v:F

    return v0
.end method

.method public i(I)V
    .registers 2

    const/4 p1, 0x0

    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Lu/b;

    return-void
.end method

.method public isAttachedToWindow()Z
    .registers 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    return v0
.end method

.method public k(Landroid/view/View;IIIII[I)V
    .registers 8

    if-nez p2, :cond_4

    if-eqz p3, :cond_10

    :cond_4
    const/4 p1, 0x0

    .line 1
    aget p2, p7, p1

    add-int/2addr p2, p4

    aput p2, p7, p1

    const/4 p1, 0x1

    .line 2
    aget p2, p7, p1

    add-int/2addr p2, p5

    aput p2, p7, p1

    :cond_10
    return-void
.end method

.method public l(Landroid/view/View;IIIII)V
    .registers 7

    return-void
.end method

.method public m(Landroid/view/View;I)V
    .registers 3

    return-void
.end method

.method public n(Landroid/view/View;II[II)V
    .registers 6

    return-void
.end method

.method public o(Landroid/view/View;Landroid/view/View;II)Z
    .registers 5

    const/4 p1, 0x0

    return p1
.end method

.method public onAttachedToWindow()V
    .registers 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getDisplay()Landroid/view/Display;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 3
    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    .line 4
    :cond_c
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    if-eqz v0, :cond_20

    .line 5
    iget-boolean v1, p0, Lt/d;->O:Z

    if-eqz v1, :cond_1d

    .line 6
    new-instance v0, Lt/d$a;

    invoke-direct {v0, p0}, Lt/d$a;-><init>(Lt/d;)V

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    goto :goto_20

    .line 7
    :cond_1d
    invoke-virtual {v0}, Lt/d$b;->a()V

    :cond_20
    :goto_20
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .registers 2

    const/4 p1, 0x0

    return p1
.end method

.method public onLayout(ZIIII)V
    .registers 7

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lt/d;->M:Z

    const/4 v0, 0x0

    .line 2
    :try_start_4
    invoke-super/range {p0 .. p5}, Landroidx/constraintlayout/widget/ConstraintLayout;->onLayout(ZIIII)V
    :try_end_7
    .catchall {:try_start_4 .. :try_end_7} :catchall_a

    .line 3
    iput-boolean v0, p0, Lt/d;->M:Z

    return-void

    :catchall_a
    move-exception p1

    iput-boolean v0, p0, Lt/d;->M:Z

    .line 4
    throw p1
.end method

.method public onMeasure(II)V
    .registers 3

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout;->onMeasure(II)V

    return-void
.end method

.method public onNestedFling(Landroid/view/View;FFZ)Z
    .registers 5

    const/4 p1, 0x0

    return p1
.end method

.method public onNestedPreFling(Landroid/view/View;FF)Z
    .registers 4

    const/4 p1, 0x0

    return p1
.end method

.method public onRtlPropertiesChanged(I)V
    .registers 2

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .registers 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public onViewAdded(Landroid/view/View;)V
    .registers 3

    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewAdded(Landroid/view/View;)V

    .line 2
    instance-of v0, p1, Lt/c;

    if-eqz v0, :cond_41

    .line 3
    check-cast p1, Lt/c;

    .line 4
    iget-object v0, p0, Lt/d;->J:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-nez v0, :cond_14

    .line 5
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lt/d;->J:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    :cond_14
    iget-object v0, p0, Lt/d;->J:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    iget-boolean v0, p1, Lt/c;->l:Z

    if-eqz v0, :cond_2d

    .line 8
    iget-object v0, p0, Lt/d;->H:Ljava/util/ArrayList;

    if-nez v0, :cond_28

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lt/d;->H:Ljava/util/ArrayList;

    .line 10
    :cond_28
    iget-object v0, p0, Lt/d;->H:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    :cond_2d
    iget-boolean v0, p1, Lt/c;->m:Z

    if-eqz v0, :cond_41

    .line 12
    iget-object v0, p0, Lt/d;->I:Ljava/util/ArrayList;

    if-nez v0, :cond_3c

    .line 13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lt/d;->I:Ljava/util/ArrayList;

    .line 14
    :cond_3c
    iget-object v0, p0, Lt/d;->I:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_41
    return-void
.end method

.method public onViewRemoved(Landroid/view/View;)V
    .registers 3

    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewRemoved(Landroid/view/View;)V

    .line 2
    iget-object v0, p0, Lt/d;->H:Ljava/util/ArrayList;

    if-eqz v0, :cond_a

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    :cond_a
    iget-object v0, p0, Lt/d;->I:Ljava/util/ArrayList;

    if-eqz v0, :cond_11

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_11
    return-void
.end method

.method public requestLayout()V
    .registers 3

    .line 1
    iget v0, p0, Lt/d;->x:I

    const/4 v1, -0x1

    .line 2
    invoke-super {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public s(Z)V
    .registers 19

    move-object/from16 v0, p0

    .line 1
    sget-object v1, Lt/d$d;->f:Lt/d$d;

    iget-wide v2, v0, Lt/d;->C:J

    const-wide/16 v4, -0x1

    cmp-long v2, v2, v4

    if-nez v2, :cond_12

    .line 2
    invoke-virtual/range {p0 .. p0}, Lt/d;->getNanoTime()J

    move-result-wide v2

    iput-wide v2, v0, Lt/d;->C:J

    .line 3
    :cond_12
    iget v2, v0, Lt/d;->B:F

    const/4 v3, 0x0

    cmpl-float v4, v2, v3

    const/4 v5, -0x1

    const/high16 v6, 0x3f800000    # 1.0f

    if-lez v4, :cond_22

    cmpg-float v4, v2, v6

    if-gez v4, :cond_22

    .line 4
    iput v5, v0, Lt/d;->x:I

    .line 5
    :cond_22
    iget-boolean v4, v0, Lt/d;->G:Z

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-nez v4, :cond_2a

    goto/16 :goto_fa

    .line 6
    :cond_2a
    iget v4, v0, Lt/d;->D:F

    sub-float/2addr v4, v2

    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    move-result v2

    .line 7
    invoke-virtual/range {p0 .. p0}, Lt/d;->getNanoTime()J

    move-result-wide v9

    .line 8
    iget-wide v11, v0, Lt/d;->C:J

    sub-long v11, v9, v11

    long-to-float v4, v11

    mul-float/2addr v4, v2

    const v11, 0x3089705f    # 1.0E-9f

    mul-float/2addr v4, v11

    iget v11, v0, Lt/d;->z:F

    div-float/2addr v4, v11

    .line 9
    iget v11, v0, Lt/d;->B:F

    add-float/2addr v11, v4

    cmpl-float v12, v2, v3

    if-lez v12, :cond_4f

    .line 10
    iget v13, v0, Lt/d;->D:F

    cmpl-float v13, v11, v13

    if-gez v13, :cond_59

    :cond_4f
    cmpg-float v13, v2, v3

    if-gtz v13, :cond_5b

    iget v13, v0, Lt/d;->D:F

    cmpg-float v13, v11, v13

    if-gtz v13, :cond_5b

    .line 11
    :cond_59
    iget v11, v0, Lt/d;->D:F

    .line 12
    :cond_5b
    iput v11, v0, Lt/d;->B:F

    .line 13
    iput v11, v0, Lt/d;->A:F

    .line 14
    iput-wide v9, v0, Lt/d;->C:J

    .line 15
    iput v4, v0, Lt/d;->v:F

    .line 16
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    const v9, 0x3727c5ac    # 1.0E-5f

    cmpl-float v4, v4, v9

    if-lez v4, :cond_73

    .line 17
    sget-object v4, Lt/d$d;->e:Lt/d$d;

    invoke-virtual {v0, v4}, Lt/d;->setState(Lt/d$d;)V

    :cond_73
    if-lez v12, :cond_7b

    .line 18
    iget v4, v0, Lt/d;->D:F

    cmpl-float v4, v11, v4

    if-gez v4, :cond_85

    :cond_7b
    cmpg-float v4, v2, v3

    if-gtz v4, :cond_87

    iget v4, v0, Lt/d;->D:F

    cmpg-float v4, v11, v4

    if-gtz v4, :cond_87

    .line 19
    :cond_85
    iget v11, v0, Lt/d;->D:F

    :cond_87
    cmpl-float v4, v11, v6

    if-gez v4, :cond_8f

    cmpg-float v9, v11, v3

    if-gtz v9, :cond_92

    .line 20
    :cond_8f
    invoke-virtual {v0, v1}, Lt/d;->setState(Lt/d$d;)V

    .line 21
    :cond_92
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v9

    .line 22
    iput-boolean v8, v0, Lt/d;->G:Z

    .line 23
    invoke-virtual/range {p0 .. p0}, Lt/d;->getNanoTime()J

    const/4 v10, 0x0

    if-gtz v9, :cond_12e

    if-lez v12, :cond_a6

    .line 24
    iget v9, v0, Lt/d;->D:F

    cmpl-float v9, v11, v9

    if-gez v9, :cond_b0

    :cond_a6
    cmpg-float v9, v2, v3

    if-gtz v9, :cond_b2

    iget v9, v0, Lt/d;->D:F

    cmpg-float v9, v11, v9

    if-gtz v9, :cond_b2

    :cond_b0
    move v9, v7

    goto :goto_b3

    :cond_b2
    move v9, v8

    .line 25
    :goto_b3
    iget-boolean v13, v0, Lt/d;->G:Z

    if-nez v13, :cond_bc

    if-eqz v9, :cond_bc

    .line 26
    invoke-virtual {v0, v1}, Lt/d;->setState(Lt/d$d;)V

    .line 27
    :cond_bc
    iget-boolean v13, v0, Lt/d;->G:Z

    xor-int/2addr v9, v7

    or-int/2addr v9, v13

    iput-boolean v9, v0, Lt/d;->G:Z

    cmpg-float v13, v11, v3

    if-gtz v13, :cond_d2

    .line 28
    iget v13, v0, Lt/d;->w:I

    if-eq v13, v5, :cond_d2

    .line 29
    iget v5, v0, Lt/d;->x:I

    if-ne v5, v13, :cond_cf

    goto :goto_d2

    .line 30
    :cond_cf
    iput v13, v0, Lt/d;->x:I

    .line 31
    throw v10

    :cond_d2
    :goto_d2
    float-to-double v13, v11

    const-wide/high16 v15, 0x3ff0000000000000L    # 1.0

    cmpl-double v5, v13, v15

    if-ltz v5, :cond_e3

    .line 32
    iget v5, v0, Lt/d;->x:I

    iget v13, v0, Lt/d;->y:I

    if-ne v5, v13, :cond_e0

    goto :goto_e3

    .line 33
    :cond_e0
    iput v13, v0, Lt/d;->x:I

    .line 34
    throw v10

    :cond_e3
    :goto_e3
    if-nez v9, :cond_f5

    if-lez v12, :cond_e9

    if-eqz v4, :cond_f1

    :cond_e9
    cmpg-float v2, v2, v3

    if-gez v2, :cond_f8

    cmpl-float v2, v11, v3

    if-nez v2, :cond_f8

    .line 35
    :cond_f1
    invoke-virtual {v0, v1}, Lt/d;->setState(Lt/d$d;)V

    goto :goto_f8

    .line 36
    :cond_f5
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->invalidate()V

    .line 37
    :cond_f8
    :goto_f8
    iget-boolean v1, v0, Lt/d;->G:Z

    .line 38
    :goto_fa
    iget v1, v0, Lt/d;->B:F

    cmpl-float v2, v1, v6

    if-ltz v2, :cond_10c

    .line 39
    iget v1, v0, Lt/d;->x:I

    iget v2, v0, Lt/d;->y:I

    if-eq v1, v2, :cond_107

    goto :goto_108

    :cond_107
    move v7, v8

    .line 40
    :goto_108
    iput v2, v0, Lt/d;->x:I

    :goto_10a
    move v8, v7

    goto :goto_11b

    :cond_10c
    cmpg-float v1, v1, v3

    if-gtz v1, :cond_11b

    .line 41
    iget v1, v0, Lt/d;->x:I

    iget v2, v0, Lt/d;->w:I

    if-eq v1, v2, :cond_117

    goto :goto_118

    :cond_117
    move v7, v8

    .line 42
    :goto_118
    iput v2, v0, Lt/d;->x:I

    goto :goto_10a

    .line 43
    :cond_11b
    :goto_11b
    iget-boolean v1, v0, Lt/d;->Q:Z

    or-int/2addr v1, v8

    iput-boolean v1, v0, Lt/d;->Q:Z

    if-eqz v8, :cond_129

    .line 44
    iget-boolean v1, v0, Lt/d;->M:Z

    if-nez v1, :cond_129

    .line 45
    invoke-virtual/range {p0 .. p0}, Lt/d;->requestLayout()V

    .line 46
    :cond_129
    iget v1, v0, Lt/d;->B:F

    iput v1, v0, Lt/d;->A:F

    return-void

    .line 47
    :cond_12e
    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 48
    throw v10
.end method

.method public setDebugMode(I)V
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->invalidate()V

    return-void
.end method

.method public setDelayedApplicationOfInitialState(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lt/d;->O:Z

    return-void
.end method

.method public setInteractionEnabled(Z)V
    .registers 2

    return-void
.end method

.method public setInterpolatedProgress(F)V
    .registers 2

    .line 1
    invoke-virtual {p0, p1}, Lt/d;->setProgress(F)V

    return-void
.end method

.method public setOnHide(F)V
    .registers 5

    .line 1
    iget-object v0, p0, Lt/d;->I:Ljava/util/ArrayList;

    if-eqz v0, :cond_19

    .line 2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_9
    if-ge v1, v0, :cond_19

    .line 3
    iget-object v2, p0, Lt/d;->I:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt/c;

    .line 4
    invoke-virtual {v2, p1}, Lt/c;->setProgress(F)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_9

    :cond_19
    return-void
.end method

.method public setOnShow(F)V
    .registers 5

    .line 1
    iget-object v0, p0, Lt/d;->H:Ljava/util/ArrayList;

    if-eqz v0, :cond_19

    .line 2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_9
    if-ge v1, v0, :cond_19

    .line 3
    iget-object v2, p0, Lt/d;->H:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt/c;

    .line 4
    invoke-virtual {v2, p1}, Lt/c;->setProgress(F)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_9

    :cond_19
    return-void
.end method

.method public setProgress(F)V
    .registers 9

    .line 1
    sget-object v0, Lt/d$d;->f:Lt/d$d;

    sget-object v1, Lt/d$d;->e:Lt/d$d;

    const/4 v2, 0x0

    cmpg-float v3, p1, v2

    const/high16 v4, 0x3f800000    # 1.0f

    if-ltz v3, :cond_f

    cmpl-float v5, p1, v4

    if-lez v5, :cond_16

    :cond_f
    const-string v5, "MotionLayout"

    const-string v6, "Warning! Progress is defined for values between 0.0 and 1.0 inclusive"

    .line 2
    invoke-static {v5, v6}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    :cond_16
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v5

    if-nez v5, :cond_2c

    .line 4
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    if-nez v0, :cond_27

    .line 5
    new-instance v0, Lt/d$b;

    invoke-direct {v0, p0}, Lt/d$b;-><init>(Lt/d;)V

    iput-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 6
    :cond_27
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 7
    iput p1, v0, Lt/d$b;->a:F

    return-void

    :cond_2c
    if-gtz v3, :cond_4b

    .line 8
    iget p1, p0, Lt/d;->B:F

    cmpl-float p1, p1, v4

    if-nez p1, :cond_3d

    iget p1, p0, Lt/d;->x:I

    iget v3, p0, Lt/d;->y:I

    if-ne p1, v3, :cond_3d

    .line 9
    invoke-virtual {p0, v1}, Lt/d;->setState(Lt/d$d;)V

    .line 10
    :cond_3d
    iget p1, p0, Lt/d;->w:I

    iput p1, p0, Lt/d;->x:I

    .line 11
    iget p1, p0, Lt/d;->B:F

    cmpl-float p1, p1, v2

    if-nez p1, :cond_72

    .line 12
    invoke-virtual {p0, v0}, Lt/d;->setState(Lt/d$d;)V

    goto :goto_72

    :cond_4b
    cmpl-float p1, p1, v4

    if-ltz p1, :cond_6c

    .line 13
    iget p1, p0, Lt/d;->B:F

    cmpl-float p1, p1, v2

    if-nez p1, :cond_5e

    iget p1, p0, Lt/d;->x:I

    iget v2, p0, Lt/d;->w:I

    if-ne p1, v2, :cond_5e

    .line 14
    invoke-virtual {p0, v1}, Lt/d;->setState(Lt/d$d;)V

    .line 15
    :cond_5e
    iget p1, p0, Lt/d;->y:I

    iput p1, p0, Lt/d;->x:I

    .line 16
    iget p1, p0, Lt/d;->B:F

    cmpl-float p1, p1, v4

    if-nez p1, :cond_72

    .line 17
    invoke-virtual {p0, v0}, Lt/d;->setState(Lt/d$d;)V

    goto :goto_72

    :cond_6c
    const/4 p1, -0x1

    .line 18
    iput p1, p0, Lt/d;->x:I

    .line 19
    invoke-virtual {p0, v1}, Lt/d;->setState(Lt/d$d;)V

    :cond_72
    :goto_72
    return-void
.end method

.method public setScene(Lt/e;)V
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->h()Z

    const/4 p1, 0x0

    throw p1
.end method

.method public setStartState(I)V
    .registers 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_18

    .line 2
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    if-nez v0, :cond_11

    .line 3
    new-instance v0, Lt/d$b;

    invoke-direct {v0, p0}, Lt/d$b;-><init>(Lt/d;)V

    iput-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 4
    :cond_11
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 5
    iput p1, v0, Lt/d$b;->c:I

    .line 6
    iput p1, v0, Lt/d$b;->d:I

    return-void

    .line 7
    :cond_18
    iput p1, p0, Lt/d;->x:I

    return-void
.end method

.method public setState(Lt/d$d;)V
    .registers 6

    .line 1
    sget-object v0, Lt/d$d;->f:Lt/d$d;

    if-ne p1, v0, :cond_a

    iget v1, p0, Lt/d;->x:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_a

    return-void

    .line 2
    :cond_a
    iget-object v1, p0, Lt/d;->P:Lt/d$d;

    .line 3
    iput-object p1, p0, Lt/d;->P:Lt/d$d;

    .line 4
    sget-object v2, Lt/d$d;->e:Lt/d$d;

    if-ne v1, v2, :cond_17

    if-ne p1, v2, :cond_17

    .line 5
    invoke-virtual {p0}, Lt/d;->t()V

    .line 6
    :cond_17
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_2a

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2a

    const/4 v2, 0x2

    if-eq v1, v2, :cond_24

    goto :goto_34

    :cond_24
    if-ne p1, v0, :cond_34

    .line 7
    invoke-virtual {p0}, Lt/d;->u()V

    goto :goto_34

    :cond_2a
    if-ne p1, v2, :cond_2f

    .line 8
    invoke-virtual {p0}, Lt/d;->t()V

    :cond_2f
    if-ne p1, v0, :cond_34

    .line 9
    invoke-virtual {p0}, Lt/d;->u()V

    :cond_34
    :goto_34
    return-void
.end method

.method public setTransition(I)V
    .registers 2

    return-void
.end method

.method public setTransition(Lt/e$a;)V
    .registers 2

    const/4 p1, 0x0

    .line 1
    throw p1
.end method

.method public setTransitionDuration(I)V
    .registers 3

    const-string p1, "MotionLayout"

    const-string v0, "MotionScene not defined"

    .line 1
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public setTransitionListener(Lt/d$c;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lt/d;->E:Lt/d$c;

    return-void
.end method

.method public setTransitionState(Landroid/os/Bundle;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Lt/d$b;

    invoke-direct {v0, p0}, Lt/d$b;-><init>(Lt/d;)V

    iput-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 3
    :cond_b
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "motion.progress"

    .line 4
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    move-result v1

    iput v1, v0, Lt/d$b;->a:F

    const-string v1, "motion.velocity"

    .line 5
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    move-result v1

    iput v1, v0, Lt/d$b;->b:F

    const-string v1, "motion.StartState"

    .line 6
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v1

    iput v1, v0, Lt/d$b;->c:I

    const-string v1, "motion.EndState"

    .line 7
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result p1

    iput p1, v0, Lt/d$b;->d:I

    .line 8
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p1

    if-eqz p1, :cond_3b

    .line 9
    iget-object p1, p0, Lt/d;->N:Lt/d$b;

    invoke-virtual {p1}, Lt/d$b;->a()V

    :cond_3b
    return-void
.end method

.method public final t()V
    .registers 6

    .line 1
    iget-object v0, p0, Lt/d;->E:Lt/d$c;

    if-nez v0, :cond_e

    iget-object v0, p0, Lt/d;->J:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-eqz v0, :cond_71

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_71

    .line 2
    :cond_e
    iget v0, p0, Lt/d;->L:F

    iget v1, p0, Lt/d;->A:F

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_71

    .line 3
    iget v0, p0, Lt/d;->K:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_42

    .line 4
    iget-object v0, p0, Lt/d;->E:Lt/d$c;

    if-eqz v0, :cond_26

    .line 5
    iget v2, p0, Lt/d;->w:I

    iget v3, p0, Lt/d;->y:I

    invoke-interface {v0, p0, v2, v3}, Lt/d$c;->a(Lt/d;II)V

    .line 6
    :cond_26
    iget-object v0, p0, Lt/d;->J:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-eqz v0, :cond_42

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_42

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt/d$c;

    .line 8
    iget v3, p0, Lt/d;->w:I

    iget v4, p0, Lt/d;->y:I

    invoke-interface {v2, p0, v3, v4}, Lt/d$c;->a(Lt/d;II)V

    goto :goto_2e

    .line 9
    :cond_42
    iput v1, p0, Lt/d;->K:I

    .line 10
    iget v0, p0, Lt/d;->A:F

    iput v0, p0, Lt/d;->L:F

    .line 11
    iget-object v1, p0, Lt/d;->E:Lt/d$c;

    if-eqz v1, :cond_53

    .line 12
    iget v2, p0, Lt/d;->w:I

    iget v3, p0, Lt/d;->y:I

    invoke-interface {v1, p0, v2, v3, v0}, Lt/d$c;->b(Lt/d;IIF)V

    .line 13
    :cond_53
    iget-object v0, p0, Lt/d;->J:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-eqz v0, :cond_71

    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_5b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_71

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lt/d$c;

    .line 15
    iget v2, p0, Lt/d;->w:I

    iget v3, p0, Lt/d;->y:I

    iget v4, p0, Lt/d;->A:F

    invoke-interface {v1, p0, v2, v3, v4}, Lt/d$c;->b(Lt/d;IIF)V

    goto :goto_5b

    :cond_71
    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget v2, p0, Lt/d;->w:I

    invoke-static {v0, v2}, Lt/a;->a(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "->"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lt/d;->y:I

    .line 3
    invoke-static {v0, v2}, Lt/a;->a(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " (pos:"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lt/d;->B:F

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, " Dpos/Dt:"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lt/d;->v:F

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u()V
    .registers 4

    .line 1
    iget-object v0, p0, Lt/d;->E:Lt/d$c;

    const/4 v1, 0x0

    if-nez v0, :cond_f

    iget-object v0, p0, Lt/d;->J:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-eqz v0, :cond_14

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    .line 2
    :cond_f
    iget v0, p0, Lt/d;->K:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_24

    .line 3
    :cond_14
    iget-object v0, p0, Lt/d;->E:Lt/d$c;

    if-nez v0, :cond_23

    iget-object v0, p0, Lt/d;->J:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-eqz v0, :cond_22

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_23

    :cond_22
    return-void

    .line 4
    :cond_23
    throw v1

    .line 5
    :cond_24
    iget v0, p0, Lt/d;->x:I

    iput v0, p0, Lt/d;->K:I

    .line 6
    throw v1
.end method

.method public v(FF)V
    .registers 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_18

    .line 2
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    if-nez v0, :cond_11

    .line 3
    new-instance v0, Lt/d$b;

    invoke-direct {v0, p0}, Lt/d$b;-><init>(Lt/d;)V

    iput-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 4
    :cond_11
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 5
    iput p1, v0, Lt/d$b;->a:F

    .line 6
    iput p2, v0, Lt/d$b;->b:F

    return-void

    .line 7
    :cond_18
    invoke-virtual {p0, p1}, Lt/d;->setProgress(F)V

    .line 8
    sget-object p1, Lt/d$d;->e:Lt/d$d;

    invoke-virtual {p0, p1}, Lt/d;->setState(Lt/d$d;)V

    .line 9
    iput p2, p0, Lt/d;->v:F

    return-void
.end method

.method public w(II)V
    .registers 4

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_17

    .line 2
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    if-nez v0, :cond_11

    .line 3
    new-instance v0, Lt/d$b;

    invoke-direct {v0, p0}, Lt/d$b;-><init>(Lt/d;)V

    iput-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 4
    :cond_11
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 5
    iput p1, v0, Lt/d$b;->c:I

    .line 6
    iput p2, v0, Lt/d$b;->d:I

    :cond_17
    return-void
.end method

.method public x(I)V
    .registers 6

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_16

    .line 2
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    if-nez v0, :cond_11

    .line 3
    new-instance v0, Lt/d$b;

    invoke-direct {v0, p0}, Lt/d$b;-><init>(Lt/d;)V

    iput-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 4
    :cond_11
    iget-object v0, p0, Lt/d;->N:Lt/d$b;

    .line 5
    iput p1, v0, Lt/d$b;->d:I

    return-void

    .line 6
    :cond_16
    iget v0, p0, Lt/d;->x:I

    if-ne v0, p1, :cond_1b

    goto :goto_31

    .line 7
    :cond_1b
    iget v1, p0, Lt/d;->w:I

    if-ne v1, p1, :cond_20

    goto :goto_31

    .line 8
    :cond_20
    iget v1, p0, Lt/d;->y:I

    if-ne v1, p1, :cond_25

    goto :goto_31

    .line 9
    :cond_25
    iput p1, p0, Lt/d;->y:I

    const/4 v1, 0x0

    const/4 v2, -0x1

    const/4 v3, 0x0

    if-eq v0, v2, :cond_32

    .line 10
    invoke-virtual {p0, v0, p1}, Lt/d;->w(II)V

    .line 11
    iput v1, p0, Lt/d;->B:F

    :goto_31
    return-void

    :cond_32
    const/high16 p1, 0x3f800000    # 1.0f

    .line 12
    iput p1, p0, Lt/d;->D:F

    .line 13
    iput v1, p0, Lt/d;->A:F

    .line 14
    iput v1, p0, Lt/d;->B:F

    .line 15
    invoke-virtual {p0}, Lt/d;->getNanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Lt/d;->C:J

    .line 16
    invoke-virtual {p0}, Lt/d;->getNanoTime()J

    .line 17
    throw v3
.end method

###### Class t.d.a (t.d$a)
.class public Lt/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt/d;->onAttachedToWindow()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lt/d;


# direct methods
.method public constructor <init>(Lt/d;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lt/d$a;->d:Lt/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .line 1
    iget-object v0, p0, Lt/d$a;->d:Lt/d;

    .line 2
    iget-object v0, v0, Lt/d;->N:Lt/d$b;

    .line 3
    invoke-virtual {v0}, Lt/d$b;->a()V

    return-void
.end method

###### Class t.d.b (t.d$b)
.class public Lt/d$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:F

.field public b:F

.field public c:I

.field public d:I

.field public final synthetic e:Lt/d;


# direct methods
.method public constructor <init>(Lt/d;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lt/d$b;->e:Lt/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 2
    iput p1, p0, Lt/d$b;->a:F

    .line 3
    iput p1, p0, Lt/d$b;->b:F

    const/4 p1, -0x1

    .line 4
    iput p1, p0, Lt/d$b;->c:I

    .line 5
    iput p1, p0, Lt/d$b;->d:I

    return-void
.end method


# virtual methods
.method public a()V
    .registers 9

    .line 1
    sget-object v0, Lt/d$d;->d:Lt/d$d;

    iget v1, p0, Lt/d$b;->c:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_b

    iget v3, p0, Lt/d$b;->d:I

    if-eq v3, v2, :cond_eb

    :cond_b
    if-ne v1, v2, :cond_16

    .line 2
    iget-object v1, p0, Lt/d$b;->e:Lt/d;

    iget v3, p0, Lt/d$b;->d:I

    invoke-virtual {v1, v3}, Lt/d;->x(I)V

    goto/16 :goto_e6

    .line 3
    :cond_16
    iget v3, p0, Lt/d$b;->d:I

    if-ne v3, v2, :cond_e1

    .line 4
    iget-object v3, p0, Lt/d$b;->e:Lt/d;

    .line 5
    invoke-virtual {v3, v0}, Lt/d;->setState(Lt/d$d;)V

    .line 6
    iput v1, v3, Lt/d;->x:I

    .line 7
    iput v2, v3, Lt/d;->w:I

    .line 8
    iput v2, v3, Lt/d;->y:I

    .line 9
    iget-object v3, v3, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Lu/b;

    if-eqz v3, :cond_e6

    int-to-float v4, v2

    .line 10
    iget v5, v3, Lu/b;->b:I

    if-ne v5, v1, :cond_86

    if-ne v1, v2, :cond_3a

    .line 11
    iget-object v1, v3, Lu/b;->d:Landroid/util/SparseArray;

    const/4 v5, 0x0

    invoke-virtual {v1, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/b$a;

    goto :goto_42

    .line 12
    :cond_3a
    iget-object v1, v3, Lu/b;->d:Landroid/util/SparseArray;

    invoke-virtual {v1, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/b$a;

    .line 13
    :goto_42
    iget v5, v3, Lu/b;->c:I

    if-eq v5, v2, :cond_56

    .line 14
    iget-object v6, v1, Lu/b$a;->b:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu/b$b;

    invoke-virtual {v5, v4, v4}, Lu/b$b;->a(FF)Z

    move-result v5

    if-eqz v5, :cond_56

    goto/16 :goto_e6

    .line 15
    :cond_56
    invoke-virtual {v1, v4, v4}, Lu/b$a;->a(FF)I

    move-result v4

    .line 16
    iget v5, v3, Lu/b;->c:I

    if-ne v5, v4, :cond_60

    goto/16 :goto_e6

    :cond_60
    if-ne v4, v2, :cond_64

    const/4 v5, 0x0

    goto :goto_6e

    .line 17
    :cond_64
    iget-object v5, v1, Lu/b$a;->b:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu/b$b;

    iget-object v5, v5, Lu/b$b;->f:Landroidx/constraintlayout/widget/b;

    :goto_6e
    if-ne v4, v2, :cond_71

    goto :goto_7b

    .line 19
    :cond_71
    iget-object v1, v1, Lu/b$a;->b:Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/b$b;

    iget v1, v1, Lu/b$b;->e:I

    :goto_7b
    if-nez v5, :cond_7e

    goto :goto_e6

    .line 21
    :cond_7e
    iput v4, v3, Lu/b;->c:I

    .line 22
    iget-object v1, v3, Lu/b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v5, v1}, Landroidx/constraintlayout/widget/b;->a(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    goto :goto_e6

    .line 23
    :cond_86
    iput v1, v3, Lu/b;->b:I

    .line 24
    iget-object v5, v3, Lu/b;->d:Landroid/util/SparseArray;

    invoke-virtual {v5, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu/b$a;

    .line 25
    invoke-virtual {v5, v4, v4}, Lu/b$a;->a(FF)I

    move-result v6

    if-ne v6, v2, :cond_99

    .line 26
    iget-object v7, v5, Lu/b$a;->d:Landroidx/constraintlayout/widget/b;

    goto :goto_a3

    :cond_99
    iget-object v7, v5, Lu/b$a;->b:Ljava/util/ArrayList;

    .line 27
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lu/b$b;

    iget-object v7, v7, Lu/b$b;->f:Landroidx/constraintlayout/widget/b;

    :goto_a3
    if-ne v6, v2, :cond_a6

    goto :goto_b0

    .line 28
    :cond_a6
    iget-object v5, v5, Lu/b$a;->b:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu/b$b;

    iget v5, v5, Lu/b$b;->e:I

    :goto_b0
    if-nez v7, :cond_d9

    .line 30
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "NO Constraint set found ! id="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", dim ="

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "ConstraintLayoutStates"

    invoke-static {v3, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_e6

    .line 31
    :cond_d9
    iput v6, v3, Lu/b;->c:I

    .line 32
    iget-object v1, v3, Lu/b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v7, v1}, Landroidx/constraintlayout/widget/b;->a(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    goto :goto_e6

    .line 33
    :cond_e1
    iget-object v4, p0, Lt/d$b;->e:Lt/d;

    invoke-virtual {v4, v1, v3}, Lt/d;->w(II)V

    .line 34
    :cond_e6
    :goto_e6
    iget-object v1, p0, Lt/d$b;->e:Lt/d;

    invoke-virtual {v1, v0}, Lt/d;->setState(Lt/d$d;)V

    .line 35
    :cond_eb
    iget v0, p0, Lt/d$b;->b:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_104

    .line 36
    iget v0, p0, Lt/d$b;->a:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_fc

    return-void

    .line 37
    :cond_fc
    iget-object v0, p0, Lt/d$b;->e:Lt/d;

    iget v1, p0, Lt/d$b;->a:F

    invoke-virtual {v0, v1}, Lt/d;->setProgress(F)V

    return-void

    .line 38
    :cond_104
    iget-object v0, p0, Lt/d$b;->e:Lt/d;

    iget v1, p0, Lt/d$b;->a:F

    iget v3, p0, Lt/d$b;->b:F

    invoke-virtual {v0, v1, v3}, Lt/d;->v(FF)V

    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 39
    iput v0, p0, Lt/d$b;->a:F

    .line 40
    iput v0, p0, Lt/d$b;->b:F

    .line 41
    iput v2, p0, Lt/d$b;->c:I

    .line 42
    iput v2, p0, Lt/d$b;->d:I

    return-void
.end method

###### Class t.d.c (t.d$c)
.class public interface abstract Lt/d$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "c"
.end annotation


# virtual methods
.method public abstract a(Lt/d;II)V
.end method

.method public abstract b(Lt/d;IIF)V
.end method

###### Class t.d.EnumC0079d (t.d$d)
.class public final enum Lt/d$d;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lt/d$d;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum d:Lt/d$d;

.field public static final enum e:Lt/d$d;

.field public static final enum f:Lt/d$d;

.field public static final synthetic g:[Lt/d$d;


# direct methods
.method public static constructor <clinit>()V
    .registers 9

    .line 1
    new-instance v0, Lt/d$d;

    const-string v1, "UNDEFINED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lt/d$d;-><init>(Ljava/lang/String;I)V

    .line 2
    new-instance v1, Lt/d$d;

    const-string v3, "SETUP"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lt/d$d;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lt/d$d;->d:Lt/d$d;

    .line 3
    new-instance v3, Lt/d$d;

    const-string v5, "MOVING"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lt/d$d;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lt/d$d;->e:Lt/d$d;

    .line 4
    new-instance v5, Lt/d$d;

    const-string v7, "FINISHED"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lt/d$d;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lt/d$d;->f:Lt/d$d;

    const/4 v7, 0x4

    new-array v7, v7, [Lt/d$d;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    .line 5
    sput-object v7, Lt/d$d;->g:[Lt/d$d;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lt/d$d;
    .registers 2

    .line 1
    const-class v0, Lt/d$d;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lt/d$d;

    return-object p0
.end method

.method public static values()[Lt/d$d;
    .registers 1

    .line 1
    sget-object v0, Lt/d$d;->g:[Lt/d$d;

    invoke-virtual {v0}, [Lt/d$d;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lt/d$d;

    return-object v0
.end method
