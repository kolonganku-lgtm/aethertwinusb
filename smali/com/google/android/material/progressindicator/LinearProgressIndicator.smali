###### Class com.google.android.material.progressindicator.LinearProgressIndicator (com.google.android.material.progressindicator.LinearProgressIndicator)
.class public final Lcom/google/android/material/progressindicator/LinearProgressIndicator;
.super Lb2/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lb2/b<",
        "Lb2/o;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic p:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 6

    const v0, 0x7f1102b9

    const v1, 0x7f040254

    .line 1
    invoke-direct {p0, p1, p2, v1, v0}, Lb2/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getContext()Landroid/content/Context;

    move-result-object p1

    iget-object p2, p0, Lb2/b;->d:Lb2/c;

    check-cast p2, Lb2/o;

    .line 3
    new-instance v0, Lb2/i;

    new-instance v1, Lb2/j;

    invoke-direct {v1, p2}, Lb2/j;-><init>(Lb2/o;)V

    iget v2, p2, Lb2/o;->g:I

    if-nez v2, :cond_22

    new-instance v2, Lb2/l;

    invoke-direct {v2, p2}, Lb2/l;-><init>(Lb2/o;)V

    goto :goto_27

    :cond_22
    new-instance v2, Lb2/n;

    invoke-direct {v2, p1, p2}, Lb2/n;-><init>(Landroid/content/Context;Lb2/o;)V

    :goto_27
    invoke-direct {v0, p1, p2, v1, v2}, Lb2/i;-><init>(Landroid/content/Context;Lb2/c;Lb2/h;Lj/b;)V

    .line 4
    invoke-virtual {p0, v0}, Lb2/b;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 5
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getContext()Landroid/content/Context;

    move-result-object p1

    iget-object p2, p0, Lb2/b;->d:Lb2/c;

    check-cast p2, Lb2/o;

    .line 6
    new-instance v0, Lb2/d;

    new-instance v1, Lb2/j;

    invoke-direct {v1, p2}, Lb2/j;-><init>(Lb2/o;)V

    invoke-direct {v0, p1, p2, v1}, Lb2/d;-><init>(Landroid/content/Context;Lb2/c;Lb2/h;)V

    .line 7
    invoke-virtual {p0, v0}, Lb2/b;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method


# virtual methods
.method public b(IZ)V
    .registers 4

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    if-eqz v0, :cond_11

    check-cast v0, Lb2/o;

    iget v0, v0, Lb2/o;->g:I

    if-nez v0, :cond_11

    .line 2
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    if-eqz v0, :cond_11

    return-void

    .line 3
    :cond_11
    invoke-super {p0, p1, p2}, Lb2/b;->b(IZ)V

    return-void
.end method

.method public getIndeterminateAnimationType()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    check-cast v0, Lb2/o;

    iget v0, v0, Lb2/o;->g:I

    return v0
.end method

.method public getIndicatorDirection()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    check-cast v0, Lb2/o;

    iget v0, v0, Lb2/o;->h:I

    return v0
.end method

.method public onLayout(ZIIII)V
    .registers 6

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    .line 2
    iget-object p1, p0, Lb2/b;->d:Lb2/c;

    move-object p2, p1

    check-cast p2, Lb2/o;

    check-cast p1, Lb2/o;

    iget p1, p1, Lb2/o;->h:I

    const/4 p3, 0x1

    if-eq p1, p3, :cond_31

    .line 3
    sget-object p1, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result p1

    if-ne p1, p3, :cond_20

    .line 5
    iget-object p1, p0, Lb2/b;->d:Lb2/c;

    check-cast p1, Lb2/o;

    iget p1, p1, Lb2/o;->h:I

    const/4 p4, 0x2

    if-eq p1, p4, :cond_31

    .line 6
    :cond_20
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result p1

    if-nez p1, :cond_30

    .line 7
    iget-object p1, p0, Lb2/b;->d:Lb2/c;

    check-cast p1, Lb2/o;

    iget p1, p1, Lb2/o;->h:I

    const/4 p4, 0x3

    if-ne p1, p4, :cond_30

    goto :goto_31

    :cond_30
    const/4 p3, 0x0

    :cond_31
    :goto_31
    iput-boolean p3, p2, Lb2/o;->i:Z

    return-void
.end method

.method public onSizeChanged(IIII)V
    .registers 5

    .line 1
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingLeft()I

    move-result p3

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingRight()I

    move-result p4

    add-int/2addr p4, p3

    sub-int/2addr p1, p4

    .line 2
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingTop()I

    move-result p3

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getPaddingBottom()I

    move-result p4

    add-int/2addr p4, p3

    sub-int/2addr p2, p4

    .line 3
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object p3

    const/4 p4, 0x0

    if-eqz p3, :cond_1e

    .line 4
    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 5
    :cond_1e
    invoke-virtual {p0}, Lb2/b;->getProgressDrawable()Lb2/d;

    move-result-object p3

    if-eqz p3, :cond_27

    .line 6
    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    :cond_27
    return-void
.end method

.method public setIndeterminateAnimationType(I)V
    .registers 5

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    check-cast v0, Lb2/o;

    iget v0, v0, Lb2/o;->g:I

    if-ne v0, p1, :cond_9

    return-void

    .line 2
    :cond_9
    invoke-virtual {p0}, Lb2/b;->c()Z

    move-result v0

    if-eqz v0, :cond_1e

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    if-nez v0, :cond_16

    goto :goto_1e

    .line 3
    :cond_16
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 4
    :cond_1e
    :goto_1e
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    check-cast v0, Lb2/o;

    iput p1, v0, Lb2/o;->g:I

    .line 5
    invoke-virtual {v0}, Lb2/o;->a()V

    if-nez p1, :cond_3b

    .line 6
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object p1

    new-instance v0, Lb2/l;

    iget-object v1, p0, Lb2/b;->d:Lb2/c;

    check-cast v1, Lb2/o;

    invoke-direct {v0, v1}, Lb2/l;-><init>(Lb2/o;)V

    .line 7
    iput-object v0, p1, Lb2/i;->p:Lj/b;

    .line 8
    iput-object p1, v0, Lj/b;->a:Ljava/lang/Object;

    goto :goto_50

    .line 9
    :cond_3b
    invoke-virtual {p0}, Lb2/b;->getIndeterminateDrawable()Lb2/i;

    move-result-object p1

    new-instance v0, Lb2/n;

    .line 10
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lb2/b;->d:Lb2/c;

    check-cast v2, Lb2/o;

    invoke-direct {v0, v1, v2}, Lb2/n;-><init>(Landroid/content/Context;Lb2/o;)V

    .line 11
    iput-object v0, p1, Lb2/i;->p:Lj/b;

    .line 12
    iput-object p1, v0, Lj/b;->a:Ljava/lang/Object;

    .line 13
    :goto_50
    invoke-virtual {p0}, Lb2/b;->invalidate()V

    return-void
.end method

.method public varargs setIndicatorColor([I)V
    .registers 2

    .line 1
    invoke-super {p0, p1}, Lb2/b;->setIndicatorColor([I)V

    .line 2
    iget-object p1, p0, Lb2/b;->d:Lb2/c;

    check-cast p1, Lb2/o;

    invoke-virtual {p1}, Lb2/o;->a()V

    return-void
.end method

.method public setIndicatorDirection(I)V
    .registers 6

    .line 1
    iget-object v0, p0, Lb2/b;->d:Lb2/c;

    move-object v1, v0

    check-cast v1, Lb2/o;

    iput p1, v1, Lb2/o;->h:I

    .line 2
    check-cast v0, Lb2/o;

    const/4 v1, 0x1

    if-eq p1, v1, :cond_28

    .line 3
    sget-object v2, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result v2

    if-ne v2, v1, :cond_1d

    .line 5
    iget-object v2, p0, Lb2/b;->d:Lb2/c;

    check-cast v2, Lb2/o;

    iget v2, v2, Lb2/o;->h:I

    const/4 v3, 0x2

    if-eq v2, v3, :cond_28

    .line 6
    :cond_1d
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result v2

    if-nez v2, :cond_27

    const/4 v2, 0x3

    if-ne p1, v2, :cond_27

    goto :goto_28

    :cond_27
    const/4 v1, 0x0

    .line 7
    :cond_28
    :goto_28
    iput-boolean v1, v0, Lb2/o;->i:Z

    .line 8
    invoke-virtual {p0}, Lb2/b;->invalidate()V

    return-void
.end method

.method public setTrackCornerRadius(I)V
    .registers 2

    .line 1
    invoke-super {p0, p1}, Lb2/b;->setTrackCornerRadius(I)V

    .line 2
    iget-object p1, p0, Lb2/b;->d:Lb2/c;

    check-cast p1, Lb2/o;

    invoke-virtual {p1}, Lb2/o;->a()V

    .line 3
    invoke-virtual {p0}, Lb2/b;->invalidate()V

    return-void
.end method
