###### Class b2.b (b2.b)
.class public abstract Lb2/b;
.super Landroid/widget/ProgressBar;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lb2/c;",
        ">",
        "Landroid/widget/ProgressBar;"
    }
.end annotation


# instance fields
.field public d:Lb2/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
        }
    .end annotation
.end field

.field public e:I

.field public f:Z

.field public g:Z

.field public final h:I

.field public i:Lb2/a;

.field public j:Z

.field public k:I

.field public final l:Ljava/lang/Runnable;

.field public final m:Ljava/lang/Runnable;

.field public final n:Lc1/a;

.field public final o:Lc1/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .registers 13

    const v0, 0x7f1102db

    .line 1
    invoke-static {p1, p2, p3, v0}, Ll2/a;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lb2/b;->j:Z

    const/4 v0, 0x4

    .line 3
    iput v0, p0, Lb2/b;->k:I

    .line 4
    new-instance v0, Lb2/b$a;

    invoke-direct {v0, p0}, Lb2/b$a;-><init>(Lb2/b;)V

    iput-object v0, p0, Lb2/b;->l:Ljava/lang/Runnable;

    .line 5
    new-instance v0, Lb2/b$b;

    invoke-direct {v0, p0}, Lb2/b$b;-><init>(Lb2/b;)V

    iput-object v0, p0, Lb2/b;->m:Ljava/lang/Runnable;

    .line 6
    new-instance v0, Lb2/b$c;

    invoke-direct {v0, p0}, Lb2/b$c;-><init>(Lb2/b;)V

    iput-object v0, p0, Lb2/b;->n:Lc1/a;

    .line 7
    new-instance v0, Lb2/b$d;

    invoke-direct {v0, p0}, Lb2/b$d;-><init>(Lb2/b;)V

    iput-object v0, p0, Lb2/b;->o:Lc1/a;

    .line 8
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 9
    new-instance v1, Lb2/o;

    invoke-direct {v1, v0, p2}, Lb2/o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    iput-object v1, p0, Lb2/b;->d:Lb2/c;

    .line 11
    sget-object v7, Lh1/a;->d:[I

    new-array v6, p1, [I

    .line 12
    invoke-static {v0, p2, p3, p4}, Lz1/p;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    move-object v1, v0

    move-object v2, p2

    move-object v3, v7

    move v4, p3

    move v5, p4

    .line 13
    invoke-static/range {v1 .. v6}, Lz1/p;->b(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 14
    invoke-virtual {v0, p2, v7, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x5

    const/4 p3, -0x1

    .line 15
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    const/4 p2, 0x3

    .line 16
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    const/16 p3, 0x3e8

    .line 17
    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, Lb2/b;->h:I

    .line 18
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 19
    new-instance p1, Lb2/a;

    invoke-direct {p1}, Lb2/a;-><init>()V

    iput-object p1, p0, Lb2/b;->i:Lb2/a;

    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Lb2/b;->g:Z

    return-void
.end method

.method private getCurrentDrawingDelegate()Lb2/h;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb2/h<",
            "TS;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_15

    .line 2
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    if-nez v0, :cond_e

    goto :goto_14

    .line 3
    :cond_e
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    .line 4
    iget-object v1, v0, Lb2/i;->o:Lb2/h;

    :goto_14
    return-object v1

    .line 5
    :cond_15
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    if-nez v0, :cond_1c

    goto :goto_22

    :cond_1c
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    .line 6
    iget-object v1, v0, Lb2/d;->o:Lb2/h;

    :goto_22
    return-object v1
.end method


# virtual methods
.method public a(Z)V
    .registers 5

    .line 1
    iget-boolean v0, p0, Lb2/b;->g:Z

    if-nez v0, :cond_5

    return-void

    .line 2
    :cond_5
    invoke-virtual {p0}, Lb2/b;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lb2/g;

    .line 3
    invoke-virtual {p0}, Lb2/b;->c()Z

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, p1}, Lb2/g;->h(ZZZ)Z

    return-void
.end method

.method public b(IZ)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    if-eqz v0, :cond_45

    .line 2
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    if-eqz v0, :cond_57

    .line 3
    iput p1, p0, Lb2/b;->e:I

    .line 4
    iput-boolean p2, p0, Lb2/b;->f:Z

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lb2/b;->j:Z

    .line 6
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result p1

    if-eqz p1, :cond_3b

    iget-object p1, p0, Lb2/b;->i:Lb2/a;

    .line 7
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p2

    .line 8
    invoke-virtual {p1, p2}, Lb2/a;->a(Landroid/content/ContentResolver;)F

    move-result p1

    const/4 p2, 0x0

    cmpl-float p1, p1, p2

    if-nez p1, :cond_31

    goto :goto_3b

    .line 9
    :cond_31
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object p1

    .line 10
    iget-object p1, p1, Lb2/i;->p:Lj/b;

    .line 11
    invoke-virtual {p1}, Lj/b;->h()V

    goto :goto_57

    .line 12
    :cond_3b
    :goto_3b
    iget-object p1, p0, Lb2/b;->n:Lc1/a;

    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc1/a;->a(Landroid/graphics/drawable/Drawable;)V

    goto :goto_57

    .line 13
    :cond_45
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 14
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object p1

    if-eqz p1, :cond_57

    if-nez p2, :cond_57

    .line 15
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object p1

    invoke-virtual {p1}, Lb2/d;->jumpToCurrentState()V

    :cond_57
    :goto_57
    return-void
.end method

.method public c()Z
    .registers 5

    .line 1
    sget-object v0, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_33

    .line 3
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getWindowVisibility()I

    move-result v0

    if-nez v0, :cond_33

    move-object v0, p0

    .line 4
    :goto_11
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-eqz v3, :cond_18

    goto :goto_26

    .line 5
    :cond_18
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-nez v0, :cond_28

    .line 6
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getWindowVisibility()I

    move-result v0

    if-nez v0, :cond_26

    :goto_24
    move v0, v1

    goto :goto_2d

    :cond_26
    :goto_26
    move v0, v2

    goto :goto_2d

    .line 7
    :cond_28
    instance-of v3, v0, Landroid/view/View;

    if-nez v3, :cond_30

    goto :goto_24

    :goto_2d
    if-eqz v0, :cond_33

    goto :goto_34

    .line 8
    :cond_30
    check-cast v0, Landroid/view/View;

    goto :goto_11

    :cond_33
    move v1, v2

    :goto_34
    return v1
.end method

.method public getCurrentDrawable()Landroid/graphics/drawable/Drawable;
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    goto :goto_f

    :cond_b
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    :goto_f
    return-object v0
.end method

.method public getHideAnimationBehavior()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget v0, v0, Lb2/c;->f:I

    return v0
.end method

.method public bridge synthetic getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;
    .registers 2

    .line 1
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    return-object v0
.end method

.method public getIndeterminateDrawable()Lb2/i;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb2/i<",
            "TS;>;"
        }
    .end annotation

    .line 2
    invoke-super {p0}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lb2/i;

    return-object v0
.end method

.method public getIndicatorColor()[I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget-object v0, v0, Lb2/c;->c:[I

    return-object v0
.end method

.method public bridge synthetic getProgressDrawable()Landroid/graphics/drawable/Drawable;
    .registers 2

    .line 1
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    return-object v0
.end method

.method public getProgressDrawable()Lb2/d;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb2/d<",
            "TS;>;"
        }
    .end annotation

    .line 2
    invoke-super {p0}, Landroid/widget/ProgressBar;->getProgressDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lb2/d;

    return-object v0
.end method

.method public getShowAnimationBehavior()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget v0, v0, Lb2/c;->e:I

    return v0
.end method

.method public getTrackColor()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget v0, v0, Lb2/c;->d:I

    return v0
.end method

.method public getTrackCornerRadius()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget v0, v0, Lb2/c;->b:I

    return v0
.end method

.method public getTrackThickness()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget v0, v0, Lb2/c;->a:I

    return v0
.end method

.method public invalidate()V
    .registers 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->invalidate()V

    .line 2
    invoke-virtual {p0}, Lb2/b;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {p0}, Lb2/b;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_10
    return-void
.end method

.method public onAttachedToWindow()V
    .registers 3

    .line 1
    invoke-super {p0}, Landroid/widget/ProgressBar;->onAttachedToWindow()V

    .line 2
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    if-eqz v0, :cond_1a

    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    if-eqz v0, :cond_1a

    .line 3
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    .line 4
    iget-object v0, v0, Lb2/i;->p:Lj/b;

    .line 5
    iget-object v1, p0, Lb2/b;->n:Lc1/a;

    .line 6
    invoke-virtual {v0, v1}, Lj/b;->g(Lc1/a;)V

    .line 7
    :cond_1a
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    if-eqz v0, :cond_29

    .line 8
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    iget-object v1, p0, Lb2/b;->o:Lc1/a;

    invoke-virtual {v0, v1}, Lb2/g;->g(Lc1/a;)V

    .line 9
    :cond_29
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    if-eqz v0, :cond_38

    .line 10
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    iget-object v1, p0, Lb2/b;->o:Lc1/a;

    invoke-virtual {v0, v1}, Lb2/g;->g(Lc1/a;)V

    .line 11
    :cond_38
    invoke-virtual {p0}, Lb2/b;->c()Z

    move-result v0

    if-eqz v0, :cond_49

    .line 12
    iget v0, p0, Lb2/b;->h:I

    if-lez v0, :cond_45

    .line 13
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    :cond_45
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    :cond_49
    return-void
.end method

.method public onDetachedFromWindow()V
    .registers 3

    .line 1
    iget-object v0, p0, Lb2/b;->m:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Landroid/widget/ProgressBar;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 2
    iget-object v0, p0, Lb2/b;->l:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Landroid/widget/ProgressBar;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 3
    invoke-virtual {p0}, Lb2/b;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lb2/g;

    invoke-virtual {v0}, Lb2/g;->d()Z

    .line 4
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    if-eqz v0, :cond_2b

    .line 5
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    iget-object v1, p0, Lb2/b;->o:Lc1/a;

    invoke-virtual {v0, v1}, Lb2/g;->j(Lc1/a;)Z

    .line 6
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    .line 7
    iget-object v0, v0, Lb2/i;->p:Lj/b;

    .line 8
    invoke-virtual {v0}, Lj/b;->j()V

    .line 9
    :cond_2b
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    if-eqz v0, :cond_3a

    .line 10
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    iget-object v1, p0, Lb2/b;->o:Lc1/a;

    invoke-virtual {v0, v1}, Lb2/g;->j(Lc1/a;)Z

    .line 11
    :cond_3a
    invoke-super {p0}, Landroid/widget/ProgressBar;->onDetachedFromWindow()V

    return-void
.end method

.method public declared-synchronized onDraw(Landroid/graphics/Canvas;)V
    .registers 7

    monitor-enter p0

    .line 1
    :try_start_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    move-result v0

    .line 2
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingLeft()I

    move-result v1

    if-nez v1, :cond_11

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingTop()I

    move-result v1

    if-eqz v1, :cond_1e

    .line 3
    :cond_11
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingLeft()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingTop()I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 4
    :cond_1e
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingRight()I

    move-result v1

    if-nez v1, :cond_2a

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingBottom()I

    move-result v1

    if-eqz v1, :cond_4a

    .line 5
    :cond_2a
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingLeft()I

    move-result v2

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingRight()I

    move-result v3

    add-int/2addr v2, v3

    sub-int/2addr v1, v2

    .line 6
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getHeight()I

    move-result v2

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingTop()I

    move-result v3

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingBottom()I

    move-result v4

    add-int/2addr v3, v4

    sub-int/2addr v2, v3

    const/4 v3, 0x0

    .line 7
    invoke-virtual {p1, v3, v3, v1, v2}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 8
    :cond_4a
    invoke-virtual {p0}, Lb2/b;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 9
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_54
    .catchall {:try_start_1 .. :try_end_54} :catchall_56

    .line 10
    monitor-exit p0

    return-void

    :catchall_56
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized onMeasure(II)V
    .registers 4

    monitor-enter p0

    .line 1
    :try_start_1
    invoke-super {p0, p1, p2}, Landroid/widget/ProgressBar;->onMeasure(II)V

    .line 2
    invoke-direct {p0}, Lb2/b;->getCurrentDrawingDelegate()Lb2/h;

    move-result-object p1
    :try_end_8
    .catchall {:try_start_1 .. :try_end_8} :catchall_2a

    if-nez p1, :cond_c

    .line 3
    monitor-exit p0

    return-void

    .line 4
    :cond_c
    :try_start_c
    invoke-virtual {p1}, Lb2/h;->c()I

    move-result p1

    .line 5
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getMeasuredWidth()I

    move-result p2

    if-gez p1, :cond_1b

    .line 6
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getMeasuredHeight()I

    move-result p1

    goto :goto_25

    .line 7
    :cond_1b
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingTop()I

    move-result v0

    add-int/2addr p1, v0

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingBottom()I

    move-result v0

    add-int/2addr p1, v0

    .line 8
    :goto_25
    invoke-virtual {p0, p2, p1}, Landroid/widget/ProgressBar;->setMeasuredDimension(II)V
    :try_end_28
    .catchall {:try_start_c .. :try_end_28} :catchall_2a

    .line 9
    monitor-exit p0

    return-void

    :catchall_2a
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
    .registers 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    if-nez p2, :cond_7

    const/4 p1, 0x1

    goto :goto_8

    :cond_7
    const/4 p1, 0x0

    .line 2
    :goto_8
    invoke-virtual {p0, p1}, Lb2/b;->a(Z)V

    return-void
.end method

.method public onWindowVisibilityChanged(I)V
    .registers 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lb2/b;->a(Z)V

    return-void
.end method

.method public setAnimatorDurationScaleProvider(Lb2/a;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lb2/b;->i:Lb2/a;

    .line 2
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 3
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v0

    iput-object p1, v0, Lb2/g;->f:Lb2/a;

    .line 4
    :cond_e
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    if-eqz v0, :cond_1a

    .line 5
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v0

    iput-object p1, v0, Lb2/g;->f:Lb2/a;

    :cond_1a
    return-void
.end method

.method public setHideAnimationBehavior(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iput p1, v0, Lb2/c;->f:I

    .line 2
    invoke-virtual {p0}, Lb2/b;->invalidate()V

    return-void
.end method

.method public declared-synchronized setIndeterminate(Z)V
    .registers 4

    monitor-enter p0

    .line 1
    :try_start_1
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0
    :try_end_5
    .catchall {:try_start_1 .. :try_end_5} :catchall_3c

    if-ne p1, v0, :cond_9

    .line 2
    monitor-exit p0

    return-void

    .line 3
    :cond_9
    :try_start_9
    invoke-virtual {p0}, Lb2/b;->c()Z

    move-result v0

    if-eqz v0, :cond_1a

    if-nez p1, :cond_12

    goto :goto_1a

    .line 4
    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot switch to indeterminate mode while the progress indicator is visible."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 5
    :cond_1a
    :goto_1a
    invoke-virtual {p0}, Lb2/b;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lb2/g;

    if-eqz v0, :cond_25

    .line 6
    invoke-virtual {v0}, Lb2/g;->d()Z

    .line 7
    :cond_25
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 8
    invoke-virtual {p0}, Lb2/b;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    check-cast p1, Lb2/g;

    const/4 v0, 0x0

    if-eqz p1, :cond_38

    .line 9
    invoke-virtual {p0}, Lb2/b;->c()Z

    move-result v1

    invoke-virtual {p1, v1, v0, v0}, Lb2/g;->h(ZZZ)Z

    .line 10
    :cond_38
    iput-boolean v0, p0, Lb2/b;->j:Z
    :try_end_3a
    .catchall {:try_start_9 .. :try_end_3a} :catchall_3c

    .line 11
    monitor-exit p0

    return-void

    :catchall_3c
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V
    .registers 3

    if-nez p1, :cond_7

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    .line 2
    :cond_7
    instance-of v0, p1, Lb2/i;

    if-eqz v0, :cond_15

    .line 3
    move-object v0, p1

    check-cast v0, Lb2/g;

    invoke-virtual {v0}, Lb2/g;->d()Z

    .line 4
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    .line 5
    :cond_15
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot set framework drawable as indeterminate drawable."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public varargs setIndicatorColor([I)V
    .registers 6

    .line 1
    array-length v0, p1

    if-nez v0, :cond_15

    const/4 p1, 0x1

    new-array p1, p1, [I

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getContext()Landroid/content/Context;

    move-result-object v1

    const v2, 0x7f0400e0

    const/4 v3, -0x1

    invoke-static {v1, v2, v3}, Lu0/a;->c(Landroid/content/Context;II)I

    move-result v1

    aput v1, p1, v0

    .line 3
    :cond_15
    invoke-virtual {p0}, Lb2/b;->getIndicatorColor()[I

    move-result-object v0

    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([I[I)Z

    move-result v0

    if-nez v0, :cond_2f

    .line 4
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iput-object p1, v0, Lb2/c;->c:[I

    .line 5
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object p1

    .line 6
    iget-object p1, p1, Lb2/i;->p:Lj/b;

    .line 7
    invoke-virtual {p1}, Lj/b;->f()V

    .line 8
    invoke-virtual {p0}, Lb2/b;->invalidate()V

    :cond_2f
    return-void
.end method

.method public declared-synchronized setProgress(I)V
    .registers 3

    monitor-enter p0

    .line 1
    :try_start_1
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0
    :try_end_5
    .catchall {:try_start_1 .. :try_end_5} :catchall_f

    if-eqz v0, :cond_9

    .line 2
    monitor-exit p0

    return-void

    :cond_9
    const/4 v0, 0x0

    .line 3
    :try_start_a
    invoke-virtual {p0, p1, v0}, Lb2/b;->b(IZ)V
    :try_end_d
    .catchall {:try_start_a .. :try_end_d} :catchall_f

    .line 4
    monitor-exit p0

    return-void

    :catchall_f
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public setProgressDrawable(Landroid/graphics/drawable/Drawable;)V
    .registers 4

    if-nez p1, :cond_7

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    .line 2
    :cond_7
    instance-of v0, p1, Lb2/d;

    if-eqz v0, :cond_27

    .line 3
    check-cast p1, Lb2/d;

    .line 4
    invoke-virtual {p1}, Lb2/g;->d()Z

    .line 5
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getProgress()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getMax()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    const v1, 0x461c4000    # 10000.0f

    mul-float/2addr v0, v1

    float-to-int v0, v0

    .line 7
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    return-void

    .line 8
    :cond_27
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot set framework drawable as progress drawable."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setShowAnimationBehavior(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iput p1, v0, Lb2/c;->e:I

    .line 2
    invoke-virtual {p0}, Lb2/b;->invalidate()V

    return-void
.end method

.method public setTrackColor(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget v1, v0, Lb2/c;->d:I

    if-eq v1, p1, :cond_b

    .line 2
    iput p1, v0, Lb2/c;->d:I

    .line 3
    invoke-virtual {p0}, Lb2/b;->invalidate()V

    :cond_b
    return-void
.end method

.method public setTrackCornerRadius(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget v1, v0, Lb2/c;->b:I

    if-eq v1, p1, :cond_10

    .line 2
    iget v1, v0, Lb2/c;->a:I

    div-int/lit8 v1, v1, 0x2

    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, v0, Lb2/c;->b:I

    :cond_10
    return-void
.end method

.method public setTrackThickness(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    iget v1, v0, Lb2/c;->a:I

    if-eq v1, p1, :cond_b

    .line 2
    iput p1, v0, Lb2/c;->a:I

    .line 3
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->requestLayout()V

    :cond_b
    return-void
.end method

.method public setVisibilityAfterHide(I)V
    .registers 3

    if-eqz p1, :cond_12

    const/4 v0, 0x4

    if-eq p1, v0, :cond_12

    const/16 v0, 0x8

    if-ne p1, v0, :cond_a

    goto :goto_12

    .line 1
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The component\'s visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 2
    :cond_12
    :goto_12
    iput p1, p0, Lb2/b;->k:I

    return-void
.end method

###### Class b2.b.a (b2.b$a)
.class public Lb2/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lb2/b;


# direct methods
.method public constructor <init>(Lb2/b;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lb2/b$a;->d:Lb2/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Lb2/b$a;->d:Lb2/b;

    .line 2
    iget v1, v0, Lb2/b;->h:I

    if-lez v1, :cond_9

    .line 3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    :cond_9
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    return-void
.end method

###### Class b2.b.RunnableC0029b (b2.b$b)
.class public Lb2/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lb2/b;


# direct methods
.method public constructor <init>(Lb2/b;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lb2/b$b;->d:Lb2/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 1
    iget-object v0, p0, Lb2/b$b;->d:Lb2/b;

    .line 2
    invoke-virtual {v0}, Lb2/b;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    check-cast v1, Lb2/g;

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 3
    invoke-virtual {v1, v2, v2, v3}, Lb2/g;->h(ZZZ)Z

    .line 4
    invoke-virtual {v0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v1

    if-eqz v1, :cond_1d

    invoke-virtual {v0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v1

    if-nez v1, :cond_2e

    .line 5
    :cond_1d
    invoke-virtual {v0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v1

    if-eqz v1, :cond_2d

    invoke-virtual {v0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v1

    if-nez v1, :cond_2e

    :cond_2d
    move v2, v3

    :cond_2e
    if-eqz v2, :cond_34

    const/4 v1, 0x4

    .line 6
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 7
    :cond_34
    iget-object v0, p0, Lb2/b$b;->d:Lb2/b;

    .line 8
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

###### Class b2.b.c (b2.b$c)
.class public Lb2/b$c;
.super Lc1/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb2/b;


# direct methods
.method public constructor <init>(Lb2/b;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lb2/b$c;->a:Lb2/b;

    invoke-direct {p0}, Lc1/a;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/drawable/Drawable;)V
    .registers 4

    .line 1
    iget-object p1, p0, Lb2/b$c;->a:Lb2/b;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lb2/b;->setIndeterminate(Z)V

    .line 2
    iget-object p1, p0, Lb2/b$c;->a:Lb2/b;

    invoke-virtual {p1, v0, v0}, Lb2/b;->b(IZ)V

    .line 3
    iget-object p1, p0, Lb2/b$c;->a:Lb2/b;

    .line 4
    iget v0, p1, Lb2/b;->e:I

    .line 5
    iget-boolean v1, p1, Lb2/b;->f:Z

    .line 6
    invoke-virtual {p1, v0, v1}, Lb2/b;->b(IZ)V

    return-void
.end method

###### Class b2.b.d (b2.b$d)
.class public Lb2/b$d;
.super Lc1/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb2/b;


# direct methods
.method public constructor <init>(Lb2/b;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lb2/b$d;->a:Lb2/b;

    invoke-direct {p0}, Lc1/a;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/drawable/Drawable;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lb2/b$d;->a:Lb2/b;

    .line 2
    iget-boolean v0, p1, Lb2/b;->j:Z

    if-nez v0, :cond_b

    .line 3
    iget v0, p1, Lb2/b;->k:I

    .line 4
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    :cond_b
    return-void
.end method
