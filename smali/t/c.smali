###### Class t.c (t.c)
.class public Lt/c;
.super Landroidx/constraintlayout/widget/a;
.source "SourceFile"

# interfaces
.implements Lt/d$c;


# instance fields
.field public l:Z

.field public m:Z

.field public n:F

.field public o:[Landroid/view/View;


# virtual methods
.method public a(Lt/d;II)V
    .registers 4

    return-void
.end method

.method public b(Lt/d;IIF)V
    .registers 5

    return-void
.end method

.method public getProgress()F
    .registers 2

    .line 1
    iget v0, p0, Lt/c;->n:F

    return v0
.end method

.method public i(Landroid/util/AttributeSet;)V
    .registers 6

    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/a;->i(Landroid/util/AttributeSet;)V

    if-eqz p1, :cond_36

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lu/e;->h:[I

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_14
    if-ge v1, v0, :cond_33

    .line 4
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_26

    .line 5
    iget-boolean v3, p0, Lt/c;->l:Z

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    iput-boolean v2, p0, Lt/c;->l:Z

    goto :goto_30

    :cond_26
    if-nez v2, :cond_30

    .line 6
    iget-boolean v3, p0, Lt/c;->m:Z

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    iput-boolean v2, p0, Lt/c;->m:Z

    :cond_30
    :goto_30
    add-int/lit8 v1, v1, 0x1

    goto :goto_14

    .line 7
    :cond_33
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_36
    return-void
.end method

.method public setProgress(F)V
    .registers 6

    .line 1
    iput p1, p0, Lt/c;->n:F

    .line 2
    iget p1, p0, Landroidx/constraintlayout/widget/a;->e:I

    const/4 v0, 0x0

    if-lez p1, :cond_3f

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 4
    iget-object v1, p0, Landroidx/constraintlayout/widget/a;->j:[Landroid/view/View;

    if-eqz v1, :cond_16

    array-length v1, v1

    iget v2, p0, Landroidx/constraintlayout/widget/a;->e:I

    if-eq v1, v2, :cond_1c

    .line 5
    :cond_16
    iget v1, p0, Landroidx/constraintlayout/widget/a;->e:I

    new-array v1, v1, [Landroid/view/View;

    iput-object v1, p0, Landroidx/constraintlayout/widget/a;->j:[Landroid/view/View;

    :cond_1c
    move v1, v0

    .line 6
    :goto_1d
    iget v2, p0, Landroidx/constraintlayout/widget/a;->e:I

    if-ge v1, v2, :cond_30

    .line 7
    iget-object v2, p0, Landroidx/constraintlayout/widget/a;->d:[I

    aget v2, v2, v1

    .line 8
    iget-object v3, p0, Landroidx/constraintlayout/widget/a;->j:[Landroid/view/View;

    invoke-virtual {p1, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(I)Landroid/view/View;

    move-result-object v2

    aput-object v2, v3, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1d

    .line 9
    :cond_30
    iget-object p1, p0, Landroidx/constraintlayout/widget/a;->j:[Landroid/view/View;

    .line 10
    iput-object p1, p0, Lt/c;->o:[Landroid/view/View;

    .line 11
    :goto_34
    iget p1, p0, Landroidx/constraintlayout/widget/a;->e:I

    if-ge v0, p1, :cond_54

    .line 12
    iget-object p1, p0, Lt/c;->o:[Landroid/view/View;

    aget-object p1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_34

    .line 13
    :cond_3f
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    .line 14
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    :goto_49
    if-ge v0, v1, :cond_54

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 16
    instance-of v2, v2, Lt/c;

    add-int/lit8 v0, v0, 0x1

    goto :goto_49

    :cond_54
    return-void
.end method
