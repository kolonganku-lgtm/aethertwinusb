###### Class androidx.constraintlayout.widget.ConstraintLayout (androidx.constraintlayout.widget.ConstraintLayout)
.class public Landroidx/constraintlayout/widget/ConstraintLayout;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/widget/ConstraintLayout$a;,
        Landroidx/constraintlayout/widget/ConstraintLayout$b;
    }
.end annotation


# static fields
.field public static u:Lu/f;


# instance fields
.field public d:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/widget/a;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lr/f;

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Z

.field public l:I

.field public m:Landroidx/constraintlayout/widget/b;

.field public n:Lu/b;

.field public o:I

.field public p:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public q:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lr/e;",
            ">;"
        }
    .end annotation
.end field

.field public r:Landroidx/constraintlayout/widget/ConstraintLayout$b;

.field public s:I

.field public t:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    .line 4
    new-instance p1, Lr/f;

    invoke-direct {p1}, Lr/f;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 6
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    const v0, 0x7fffffff

    .line 7
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    .line 8
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    const/16 v0, 0x101

    .line 10
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Landroidx/constraintlayout/widget/b;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Lu/b;

    const/4 v0, -0x1

    .line 13
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->o:I

    .line 14
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:Ljava/util/HashMap;

    .line 15
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->q:Landroid/util/SparseArray;

    .line 16
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$b;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 17
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->s:I

    .line 18
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->t:I

    .line 19
    invoke-virtual {p0, p2, p1, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->f(Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .registers 5

    .line 20
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 21
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    .line 22
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    .line 23
    new-instance p1, Lr/f;

    invoke-direct {p1}, Lr/f;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    const/4 p1, 0x0

    .line 24
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 25
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    const v0, 0x7fffffff

    .line 26
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    .line 27
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    const/4 v0, 0x1

    .line 28
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    const/16 v0, 0x101

    .line 29
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    const/4 v0, 0x0

    .line 30
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Landroidx/constraintlayout/widget/b;

    .line 31
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Lu/b;

    const/4 v0, -0x1

    .line 32
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->o:I

    .line 33
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:Ljava/util/HashMap;

    .line 34
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->q:Landroid/util/SparseArray;

    .line 35
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/ConstraintLayout$b;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 36
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->s:I

    .line 37
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->t:I

    .line 38
    invoke-virtual {p0, p2, p3, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->f(Landroid/util/AttributeSet;II)V

    return-void
.end method

.method private getPaddingWidth()I
    .registers 5

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingLeft()I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingRight()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/2addr v2, v0

    .line 2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingStart()I

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingEnd()I

    move-result v3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    add-int/2addr v1, v0

    if-lez v1, :cond_26

    move v2, v1

    :cond_26
    return v2
.end method

.method public static getSharedValues()Lu/f;
    .registers 1

    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->u:Lu/f;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Lu/f;

    invoke-direct {v0}, Lu/f;-><init>()V

    sput-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->u:Lu/f;

    .line 3
    :cond_b
    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->u:Lu/f;

    return-object v0
.end method


# virtual methods
.method public b()Landroidx/constraintlayout/widget/ConstraintLayout$a;
    .registers 3

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroidx/constraintlayout/widget/ConstraintLayout$a;-><init>(II)V

    return-object v0
.end method

.method public c(ILjava/lang/Object;)Ljava/lang/Object;
    .registers 3

    if-nez p1, :cond_19

    .line 1
    instance-of p1, p2, Ljava/lang/String;

    if-eqz p1, :cond_19

    .line 2
    check-cast p2, Ljava/lang/String;

    .line 3
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:Ljava/util/HashMap;

    if-eqz p1, :cond_19

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_19

    .line 4
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_19
    const/4 p1, 0x0

    return-object p1
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .registers 2

    .line 1
    instance-of p1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    return p1
.end method

.method public d(I)Landroid/view/View;
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    return-object p1
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .registers 22

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    const/4 v2, 0x0

    if-eqz v1, :cond_1e

    .line 2
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_1e

    move v3, v2

    :goto_e
    if-ge v3, v1, :cond_1e

    .line 3
    iget-object v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/constraintlayout/widget/a;

    .line 4
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_e

    .line 5
    :cond_1e
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 6
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->isInEditMode()Z

    move-result v1

    if-eqz v1, :cond_db

    .line 7
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getWidth()I

    move-result v1

    int-to-float v1, v1

    .line 8
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getHeight()I

    move-result v3

    int-to-float v3, v3

    const/high16 v4, 0x44870000    # 1080.0f

    const/high16 v5, 0x44f00000    # 1920.0f

    .line 9
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v6

    move v7, v2

    :goto_3a
    if-ge v7, v6, :cond_db

    .line 10
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v8

    .line 11
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    move-result v9

    const/16 v10, 0x8

    if-ne v9, v10, :cond_4a

    goto/16 :goto_d7

    .line 12
    :cond_4a
    invoke-virtual {v8}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v8

    if-eqz v8, :cond_d7

    .line 13
    instance-of v9, v8, Ljava/lang/String;

    if-eqz v9, :cond_d7

    .line 14
    check-cast v8, Ljava/lang/String;

    const-string v9, ","

    .line 15
    invoke-virtual {v8, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v8

    .line 16
    array-length v9, v8

    const/4 v10, 0x4

    if-ne v9, v10, :cond_d7

    .line 17
    aget-object v9, v8, v2

    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v9

    const/4 v10, 0x1

    .line 18
    aget-object v10, v8, v10

    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v10

    const/4 v11, 0x2

    .line 19
    aget-object v11, v8, v11

    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v11

    const/4 v12, 0x3

    .line 20
    aget-object v8, v8, v12

    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v8

    int-to-float v9, v9

    div-float/2addr v9, v4

    mul-float/2addr v9, v1

    float-to-int v9, v9

    int-to-float v10, v10

    div-float/2addr v10, v5

    mul-float/2addr v10, v3

    float-to-int v10, v10

    int-to-float v11, v11

    div-float/2addr v11, v4

    mul-float/2addr v11, v1

    float-to-int v11, v11

    int-to-float v8, v8

    div-float/2addr v8, v5

    mul-float/2addr v8, v3

    float-to-int v8, v8

    .line 21
    new-instance v15, Landroid/graphics/Paint;

    invoke-direct {v15}, Landroid/graphics/Paint;-><init>()V

    const/high16 v12, -0x10000

    .line 22
    invoke-virtual {v15, v12}, Landroid/graphics/Paint;->setColor(I)V

    int-to-float v14, v9

    int-to-float v13, v10

    add-int/2addr v9, v11

    int-to-float v9, v9

    move-object/from16 v12, p1

    move v11, v13

    move v13, v14

    move/from16 v18, v14

    move v14, v11

    move-object/from16 v19, v15

    move v15, v9

    move/from16 v16, v11

    move-object/from16 v17, v19

    .line 23
    invoke-virtual/range {v12 .. v17}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    add-int/2addr v10, v8

    int-to-float v8, v10

    move v13, v9

    move/from16 v16, v8

    .line 24
    invoke-virtual/range {v12 .. v17}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move v14, v8

    move/from16 v15, v18

    .line 25
    invoke-virtual/range {v12 .. v17}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move/from16 v13, v18

    move/from16 v16, v11

    .line 26
    invoke-virtual/range {v12 .. v17}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    const v10, -0xff0100

    move-object/from16 v15, v19

    .line 27
    invoke-virtual {v15, v10}, Landroid/graphics/Paint;->setColor(I)V

    move v14, v11

    move-object v10, v15

    move v15, v9

    move/from16 v16, v8

    move-object/from16 v17, v10

    .line 28
    invoke-virtual/range {v12 .. v17}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move v14, v8

    move/from16 v16, v11

    .line 29
    invoke-virtual/range {v12 .. v17}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :cond_d7
    :goto_d7
    add-int/lit8 v7, v7, 0x1

    goto/16 :goto_3a

    :cond_db
    return-void
.end method

.method public final e(Landroid/view/View;)Lr/e;
    .registers 3

    if-ne p1, p0, :cond_5

    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    return-object p1

    :cond_5
    if-eqz p1, :cond_34

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    if-eqz v0, :cond_18

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    iget-object p1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    return-object p1

    .line 4
    :cond_18
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    if-eqz v0, :cond_34

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    iget-object p1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    return-object p1

    :cond_34
    const/4 p1, 0x0

    return-object p1
.end method

.method public final f(Landroid/util/AttributeSet;II)V
    .registers 9

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 2
    iput-object p0, v0, Lr/e;->g0:Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 4
    iput-object v1, v0, Lr/f;->u0:Ls/b$b;

    .line 5
    iget-object v0, v0, Lr/f;->s0:Ls/f;

    .line 6
    iput-object v1, v0, Ls/f;->f:Ls/b$b;

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getId()I

    move-result v1

    invoke-virtual {v0, v1, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Landroidx/constraintlayout/widget/b;

    if-eqz p1, :cond_a3

    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Lu/e;->b:[I

    invoke-virtual {v1, p1, v2, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    const/4 p3, 0x0

    move v1, p3

    :goto_2a
    if-ge v1, p2, :cond_a0

    .line 11
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v2

    const/16 v3, 0x10

    if-ne v2, v3, :cond_3d

    .line 12
    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    goto :goto_9d

    :cond_3d
    const/16 v3, 0x11

    if-ne v2, v3, :cond_4a

    .line 13
    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    goto :goto_9d

    :cond_4a
    const/16 v3, 0xe

    if-ne v2, v3, :cond_57

    .line 14
    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    goto :goto_9d

    :cond_57
    const/16 v3, 0xf

    if-ne v2, v3, :cond_64

    .line 15
    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    goto :goto_9d

    :cond_64
    const/16 v3, 0x70

    if-ne v2, v3, :cond_71

    .line 16
    iget v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    goto :goto_9d

    :cond_71
    const/16 v3, 0x37

    if-ne v2, v3, :cond_82

    .line 17
    invoke-virtual {p1, v2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    if-eqz v2, :cond_9d

    .line 18
    :try_start_7b
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->i(I)V
    :try_end_7e
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_7b .. :try_end_7e} :catch_7f

    goto :goto_9d

    .line 19
    :catch_7f
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Lu/b;

    goto :goto_9d

    :cond_82
    const/16 v3, 0x22

    if-ne v2, v3, :cond_9d

    .line 20
    invoke-virtual {p1, v2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    .line 21
    :try_start_8a
    new-instance v3, Landroidx/constraintlayout/widget/b;

    invoke-direct {v3}, Landroidx/constraintlayout/widget/b;-><init>()V

    iput-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Landroidx/constraintlayout/widget/b;

    .line 22
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v3, v4, v2}, Landroidx/constraintlayout/widget/b;->f(Landroid/content/Context;I)V
    :try_end_98
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_8a .. :try_end_98} :catch_99

    goto :goto_9b

    .line 23
    :catch_99
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Landroidx/constraintlayout/widget/b;

    .line 24
    :goto_9b
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->o:I

    :cond_9d
    :goto_9d
    add-int/lit8 v1, v1, 0x1

    goto :goto_2a

    .line 25
    :cond_a0
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 26
    :cond_a3
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    invoke-virtual {p1, p2}, Lr/f;->b0(I)V

    return-void
.end method

.method public forceLayout()V
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    .line 2
    invoke-super {p0}, Landroid/view/View;->forceLayout()V

    return-void
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->b()Landroidx/constraintlayout/widget/ConstraintLayout$a;

    move-result-object v0

    return-object v0
.end method

.method public generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .registers 4

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Landroidx/constraintlayout/widget/ConstraintLayout$a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .registers 3

    .line 2
    new-instance v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    invoke-direct {v0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout$a;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public getMaxHeight()I
    .registers 2

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    return v0
.end method

.method public getMaxWidth()I
    .registers 2

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    return v0
.end method

.method public getMinHeight()I
    .registers 2

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    return v0
.end method

.method public getMinWidth()I
    .registers 2

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    return v0
.end method

.method public getOptimizationLevel()I
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 2
    iget v0, v0, Lr/f;->D0:I

    return v0
.end method

.method public h()Z
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    const/high16 v1, 0x400000

    and-int/2addr v0, v1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_13

    move v0, v2

    goto :goto_14

    :cond_13
    move v0, v1

    :goto_14
    if-eqz v0, :cond_1d

    .line 2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getLayoutDirection()I

    move-result v0

    if-ne v2, v0, :cond_1d

    move v1, v2

    :cond_1d
    return v1
.end method

.method public i(I)V
    .registers 4

    .line 1
    new-instance v0, Lu/b;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p0, p1}, Lu/b;-><init>(Landroid/content/Context;Landroidx/constraintlayout/widget/ConstraintLayout;I)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Lu/b;

    return-void
.end method

.method public j(IIIIZZ)V
    .registers 9

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout$b;

    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->e:I

    .line 2
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d:I

    add-int/2addr p3, v0

    add-int/2addr p4, v1

    const/4 v0, 0x0

    .line 3
    invoke-static {p3, p1, v0}, Landroid/view/ViewGroup;->resolveSizeAndState(III)I

    move-result p1

    .line 4
    invoke-static {p4, p2, v0}, Landroid/view/ViewGroup;->resolveSizeAndState(III)I

    move-result p2

    const p3, 0xffffff

    and-int/2addr p1, p3

    and-int/2addr p2, p3

    .line 5
    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    invoke-static {p3, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    .line 6
    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    const/high16 p3, 0x1000000

    if-eqz p5, :cond_27

    or-int/2addr p1, p3

    :cond_27
    if-eqz p6, :cond_2a

    or-int/2addr p2, p3

    .line 7
    :cond_2a
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->setMeasuredDimension(II)V

    return-void
.end method

.method public onLayout(ZIIII)V
    .registers 11

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    .line 2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->isInEditMode()Z

    move-result p2

    const/4 p3, 0x0

    move p4, p3

    :goto_a
    if-ge p4, p1, :cond_5a

    .line 3
    invoke-virtual {p0, p4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p5

    .line 4
    invoke-virtual {p5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 5
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    .line 6
    invoke-virtual {p5}, Landroid/view/View;->getVisibility()I

    move-result v2

    const/16 v3, 0x8

    if-ne v2, v3, :cond_2b

    iget-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    if-nez v2, :cond_2b

    iget-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d0:Z

    if-nez v2, :cond_2b

    if-nez p2, :cond_2b

    goto :goto_57

    .line 7
    :cond_2b
    iget-boolean v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e0:Z

    if-eqz v0, :cond_30

    goto :goto_57

    .line 8
    :cond_30
    invoke-virtual {v1}, Lr/e;->s()I

    move-result v0

    .line 9
    invoke-virtual {v1}, Lr/e;->t()I

    move-result v2

    .line 10
    invoke-virtual {v1}, Lr/e;->r()I

    move-result v3

    add-int/2addr v3, v0

    .line 11
    invoke-virtual {v1}, Lr/e;->l()I

    move-result v1

    add-int/2addr v1, v2

    .line 12
    invoke-virtual {p5, v0, v2, v3, v1}, Landroid/view/View;->layout(IIII)V

    .line 13
    instance-of v4, p5, Landroidx/constraintlayout/widget/d;

    if-eqz v4, :cond_57

    .line 14
    check-cast p5, Landroidx/constraintlayout/widget/d;

    .line 15
    invoke-virtual {p5}, Landroidx/constraintlayout/widget/d;->getContent()Landroid/view/View;

    move-result-object p5

    if-eqz p5, :cond_57

    .line 16
    invoke-virtual {p5, p3}, Landroid/view/View;->setVisibility(I)V

    .line 17
    invoke-virtual {p5, v0, v2, v3, v1}, Landroid/view/View;->layout(IIII)V

    :cond_57
    :goto_57
    add-int/lit8 p4, p4, 0x1

    goto :goto_a

    .line 18
    :cond_5a
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_72

    :goto_62
    if-ge p3, p1, :cond_72

    .line 19
    iget-object p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/constraintlayout/widget/a;

    .line 20
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 p3, p3, 0x1

    goto :goto_62

    :cond_72
    return-void
.end method

.method public onMeasure(II)V
    .registers 31

    move-object/from16 v7, p0

    move/from16 v1, p1

    move/from16 v2, p2

    .line 1
    iget-boolean v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v0, :cond_23

    .line 2
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    move v5, v4

    :goto_11
    if-ge v5, v0, :cond_23

    .line 3
    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    .line 4
    invoke-virtual {v6}, Landroid/view/View;->isLayoutRequested()Z

    move-result v6

    if-eqz v6, :cond_20

    .line 5
    iput-boolean v3, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    goto :goto_23

    :cond_20
    add-int/lit8 v5, v5, 0x1

    goto :goto_11

    .line 6
    :cond_23
    :goto_23
    iput v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->s:I

    .line 7
    iput v2, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->t:I

    .line 8
    iget-object v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->h()Z

    move-result v5

    .line 9
    iput-boolean v5, v0, Lr/f;->v0:Z

    .line 10
    iget-boolean v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    if-eqz v0, :cond_42

    .line 11
    iput-boolean v4, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    .line 12
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->r()Z

    move-result v0

    if-eqz v0, :cond_42

    .line 13
    iget-object v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 14
    iget-object v5, v0, Lr/f;->r0:Ls/b;

    invoke-virtual {v5, v0}, Ls/b;->c(Lr/f;)V

    .line 15
    :cond_42
    iget-object v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    iget v5, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    .line 16
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v6

    .line 17
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v8

    .line 18
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v9

    .line 19
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v10

    .line 20
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getPaddingTop()I

    move-result v11

    invoke-static {v4, v11}, Ljava/lang/Math;->max(II)I

    move-result v11

    .line 21
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getPaddingBottom()I

    move-result v12

    invoke-static {v4, v12}, Ljava/lang/Math;->max(II)I

    move-result v12

    add-int v13, v11, v12

    .line 22
    invoke-direct/range {p0 .. p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getPaddingWidth()I

    move-result v14

    .line 23
    iget-object v15, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 24
    iput v11, v15, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b:I

    .line 25
    iput v12, v15, Landroidx/constraintlayout/widget/ConstraintLayout$b;->c:I

    .line 26
    iput v14, v15, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d:I

    .line 27
    iput v13, v15, Landroidx/constraintlayout/widget/ConstraintLayout$b;->e:I

    .line 28
    iput v1, v15, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f:I

    .line 29
    iput v2, v15, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g:I

    .line 30
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getPaddingStart()I

    move-result v12

    invoke-static {v4, v12}, Ljava/lang/Math;->max(II)I

    move-result v12

    .line 31
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getPaddingEnd()I

    move-result v15

    invoke-static {v4, v15}, Ljava/lang/Math;->max(II)I

    move-result v15

    if-gtz v12, :cond_98

    if-lez v15, :cond_8f

    goto :goto_98

    .line 32
    :cond_8f
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getPaddingLeft()I

    move-result v12

    invoke-static {v4, v12}, Ljava/lang/Math;->max(II)I

    move-result v12

    goto :goto_9f

    .line 33
    :cond_98
    :goto_98
    invoke-virtual/range {p0 .. p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->h()Z

    move-result v16

    if-eqz v16, :cond_9f

    move v12, v15

    :cond_9f
    :goto_9f
    sub-int/2addr v8, v14

    sub-int/2addr v10, v13

    .line 34
    iget-object v13, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout$b;

    iget v14, v13, Landroidx/constraintlayout/widget/ConstraintLayout$b;->e:I

    .line 35
    iget v13, v13, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d:I

    .line 36
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v15

    const/high16 v3, -0x80000000

    const/high16 v4, 0x40000000    # 2.0f

    if-eq v6, v3, :cond_d0

    if-eqz v6, :cond_c2

    if-eq v6, v4, :cond_b8

    const/4 v3, 0x1

    const/4 v4, 0x0

    goto :goto_de

    .line 37
    :cond_b8
    iget v4, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    sub-int/2addr v4, v13

    invoke-static {v4, v8}, Ljava/lang/Math;->min(II)I

    move-result v4

    move v1, v3

    const/4 v3, 0x1

    goto :goto_e0

    :cond_c2
    if-nez v15, :cond_ce

    .line 38
    iget v4, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    const/4 v3, 0x0

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v17

    move/from16 v3, v17

    goto :goto_dc

    :cond_ce
    const/4 v3, 0x0

    goto :goto_dc

    :cond_d0
    const/4 v3, 0x0

    if-nez v15, :cond_db

    .line 39
    iget v4, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    move v3, v4

    goto :goto_dc

    :cond_db
    move v3, v8

    :goto_dc
    move v4, v3

    const/4 v3, 0x2

    :goto_de
    const/high16 v1, -0x80000000

    :goto_e0
    if-eq v9, v1, :cond_103

    if-eqz v9, :cond_f5

    const/high16 v1, 0x40000000    # 2.0f

    if-eq v9, v1, :cond_eb

    const/4 v1, 0x1

    const/4 v15, 0x0

    goto :goto_10f

    .line 40
    :cond_eb
    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    sub-int/2addr v1, v14

    invoke-static {v1, v10}, Ljava/lang/Math;->min(II)I

    move-result v1

    move v15, v1

    const/4 v1, 0x1

    goto :goto_10f

    :cond_f5
    if-nez v15, :cond_101

    .line 41
    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    const/4 v15, 0x0

    invoke-static {v15, v1}, Ljava/lang/Math;->max(II)I

    move-result v17

    move/from16 v15, v17

    goto :goto_10e

    :cond_101
    const/4 v15, 0x0

    goto :goto_10e

    :cond_103
    const/4 v1, 0x0

    if-nez v15, :cond_10d

    .line 42
    iget v15, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    invoke-static {v1, v15}, Ljava/lang/Math;->max(II)I

    move-result v15

    goto :goto_10e

    :cond_10d
    move v15, v10

    :goto_10e
    const/4 v1, 0x2

    .line 43
    :goto_10f
    invoke-virtual {v0}, Lr/e;->r()I

    move-result v2

    if-ne v4, v2, :cond_121

    invoke-virtual {v0}, Lr/e;->l()I

    move-result v2

    if-eq v15, v2, :cond_11c

    goto :goto_121

    :cond_11c
    move/from16 v18, v10

    const/4 v2, 0x0

    const/4 v10, 0x1

    goto :goto_129

    .line 44
    :cond_121
    :goto_121
    iget-object v2, v0, Lr/f;->s0:Ls/f;

    move/from16 v18, v10

    const/4 v10, 0x1

    .line 45
    iput-boolean v10, v2, Ls/f;->c:Z

    const/4 v2, 0x0

    .line 46
    :goto_129
    iput v2, v0, Lr/e;->Z:I

    .line 47
    iput v2, v0, Lr/e;->a0:I

    .line 48
    iget v10, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    sub-int/2addr v10, v13

    move/from16 v19, v8

    .line 49
    iget-object v8, v0, Lr/e;->B:[I

    aput v10, v8, v2

    .line 50
    iget v10, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    sub-int/2addr v10, v14

    const/16 v16, 0x1

    .line 51
    aput v10, v8, v16

    .line 52
    invoke-virtual {v0, v2}, Lr/e;->L(I)V

    .line 53
    invoke-virtual {v0, v2}, Lr/e;->K(I)V

    .line 54
    iget-object v8, v0, Lr/e;->T:[I

    aput v3, v8, v2

    .line 55
    invoke-virtual {v0, v4}, Lr/e;->N(I)V

    .line 56
    iget-object v2, v0, Lr/e;->T:[I

    aput v1, v2, v16

    .line 57
    invoke-virtual {v0, v15}, Lr/e;->I(I)V

    .line 58
    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    sub-int/2addr v1, v13

    invoke-virtual {v0, v1}, Lr/e;->L(I)V

    .line 59
    iget v1, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    sub-int/2addr v1, v14

    invoke-virtual {v0, v1}, Lr/e;->K(I)V

    .line 60
    iput v12, v0, Lr/f;->x0:I

    .line 61
    iput v11, v0, Lr/f;->y0:I

    .line 62
    iget-object v1, v0, Lr/f;->r0:Ls/b;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    sget-object v2, Lr/d$a;->g:Lr/d$a;

    sget-object v3, Lr/d$a;->f:Lr/d$a;

    const/4 v4, 0x3

    iget-object v8, v0, Lr/f;->u0:Ls/b$b;

    .line 64
    iget-object v10, v0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v10

    .line 65
    invoke-virtual {v0}, Lr/e;->r()I

    move-result v11

    .line 66
    invoke-virtual {v0}, Lr/e;->l()I

    move-result v12

    const/16 v13, 0x80

    .line 67
    invoke-static {v5, v13}, Lr/j;->b(II)Z

    move-result v13

    const/16 v14, 0x40

    if-nez v13, :cond_18e

    .line 68
    invoke-static {v5, v14}, Lr/j;->b(II)Z

    move-result v5

    if-eqz v5, :cond_18c

    goto :goto_18e

    :cond_18c
    const/4 v5, 0x0

    goto :goto_18f

    :cond_18e
    :goto_18e
    const/4 v5, 0x1

    :goto_18f
    if-eqz v5, :cond_1ee

    const/4 v14, 0x0

    :goto_192
    if-ge v14, v10, :cond_1ee

    .line 69
    iget-object v15, v0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v15, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lr/e;

    move/from16 v22, v5

    .line 70
    invoke-virtual {v15}, Lr/e;->m()I

    move-result v5

    if-ne v5, v4, :cond_1a6

    const/4 v5, 0x1

    goto :goto_1a7

    :cond_1a6
    const/4 v5, 0x0

    .line 71
    :goto_1a7
    invoke-virtual {v15}, Lr/e;->q()I

    move-result v7

    if-ne v7, v4, :cond_1af

    const/4 v7, 0x1

    goto :goto_1b0

    :cond_1af
    const/4 v7, 0x0

    :goto_1b0
    if-eqz v5, :cond_1bd

    if-eqz v7, :cond_1bd

    .line 72
    iget v5, v15, Lr/e;->X:F

    const/4 v7, 0x0

    cmpl-float v5, v5, v7

    if-lez v5, :cond_1bd

    const/4 v5, 0x1

    goto :goto_1be

    :cond_1bd
    const/4 v5, 0x0

    .line 73
    :goto_1be
    invoke-virtual {v15}, Lr/e;->x()Z

    move-result v7

    if-eqz v7, :cond_1c7

    if-eqz v5, :cond_1c7

    goto :goto_1e9

    .line 74
    :cond_1c7
    invoke-virtual {v15}, Lr/e;->y()Z

    move-result v7

    if-eqz v7, :cond_1d0

    if-eqz v5, :cond_1d0

    goto :goto_1e9

    .line 75
    :cond_1d0
    instance-of v5, v15, Lr/k;

    if-eqz v5, :cond_1d5

    goto :goto_1e9

    .line 76
    :cond_1d5
    invoke-virtual {v15}, Lr/e;->x()Z

    move-result v5

    if-nez v5, :cond_1e9

    .line 77
    invoke-virtual {v15}, Lr/e;->y()Z

    move-result v5

    if-eqz v5, :cond_1e2

    goto :goto_1e9

    :cond_1e2
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v7, p0

    move/from16 v5, v22

    goto :goto_192

    :cond_1e9
    :goto_1e9
    const/high16 v5, 0x40000000    # 2.0f

    const/16 v22, 0x0

    goto :goto_1f2

    :cond_1ee
    move/from16 v22, v5

    const/high16 v5, 0x40000000    # 2.0f

    :goto_1f2
    if-ne v6, v5, :cond_1f6

    if-eq v9, v5, :cond_1f8

    :cond_1f6
    if-eqz v13, :cond_1fa

    :cond_1f8
    const/4 v5, 0x1

    goto :goto_1fb

    :cond_1fa
    const/4 v5, 0x0

    :goto_1fb
    and-int v5, v22, v5

    if-eqz v5, :cond_4ac

    .line 78
    iget-object v7, v0, Lr/e;->B:[I

    const/4 v14, 0x0

    aget v7, v7, v14

    move/from16 v14, v19

    .line 79
    invoke-static {v7, v14}, Ljava/lang/Math;->min(II)I

    move-result v7

    .line 80
    iget-object v14, v0, Lr/e;->B:[I

    const/4 v15, 0x1

    aget v14, v14, v15

    move/from16 v15, v18

    .line 81
    invoke-static {v14, v15}, Ljava/lang/Math;->min(II)I

    move-result v14

    const/high16 v15, 0x40000000    # 2.0f

    if-ne v6, v15, :cond_225

    .line 82
    invoke-virtual {v0}, Lr/e;->r()I

    move-result v4

    if-eq v4, v7, :cond_225

    .line 83
    invoke-virtual {v0, v7}, Lr/e;->N(I)V

    .line 84
    invoke-virtual {v0}, Lr/f;->Y()V

    :cond_225
    if-ne v9, v15, :cond_233

    .line 85
    invoke-virtual {v0}, Lr/e;->l()I

    move-result v4

    if-eq v4, v14, :cond_233

    .line 86
    invoke-virtual {v0, v14}, Lr/e;->I(I)V

    .line 87
    invoke-virtual {v0}, Lr/f;->Y()V

    :cond_233
    if-ne v6, v15, :cond_3fe

    if-ne v9, v15, :cond_3fe

    .line 88
    iget-object v4, v0, Lr/f;->s0:Ls/f;

    const/4 v14, 0x1

    and-int/2addr v13, v14

    .line 89
    iget-boolean v14, v4, Ls/f;->b:Z

    if-nez v14, :cond_246

    iget-boolean v14, v4, Ls/f;->c:Z

    if-eqz v14, :cond_244

    goto :goto_246

    :cond_244
    const/4 v14, 0x0

    goto :goto_283

    .line 90
    :cond_246
    :goto_246
    iget-object v14, v4, Ls/f;->a:Lr/f;

    iget-object v14, v14, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_24e
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_26b

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lr/e;

    .line 91
    invoke-virtual {v15}, Lr/e;->h()V

    const/4 v7, 0x0

    .line 92
    iput-boolean v7, v15, Lr/e;->a:Z

    .line 93
    iget-object v7, v15, Lr/e;->d:Ls/m;

    invoke-virtual {v7}, Ls/m;->n()V

    .line 94
    iget-object v7, v15, Lr/e;->e:Ls/o;

    invoke-virtual {v7}, Ls/o;->m()V

    goto :goto_24e

    .line 95
    :cond_26b
    iget-object v7, v4, Ls/f;->a:Lr/f;

    invoke-virtual {v7}, Lr/e;->h()V

    .line 96
    iget-object v7, v4, Ls/f;->a:Lr/f;

    const/4 v14, 0x0

    iput-boolean v14, v7, Lr/e;->a:Z

    .line 97
    iget-object v7, v7, Lr/e;->d:Ls/m;

    invoke-virtual {v7}, Ls/m;->n()V

    .line 98
    iget-object v7, v4, Ls/f;->a:Lr/f;

    iget-object v7, v7, Lr/e;->e:Ls/o;

    invoke-virtual {v7}, Ls/o;->m()V

    .line 99
    iput-boolean v14, v4, Ls/f;->c:Z

    .line 100
    :goto_283
    iget-object v7, v4, Ls/f;->d:Lr/f;

    invoke-virtual {v4, v7}, Ls/f;->b(Lr/f;)Z

    .line 101
    iget-object v7, v4, Ls/f;->a:Lr/f;

    .line 102
    iput v14, v7, Lr/e;->Z:I

    .line 103
    iput v14, v7, Lr/e;->a0:I

    .line 104
    invoke-virtual {v7, v14}, Lr/e;->k(I)I

    move-result v7

    .line 105
    iget-object v14, v4, Ls/f;->a:Lr/f;

    const/4 v15, 0x1

    invoke-virtual {v14, v15}, Lr/e;->k(I)I

    move-result v14

    .line 106
    iget-boolean v15, v4, Ls/f;->b:Z

    if-eqz v15, :cond_2a0

    .line 107
    invoke-virtual {v4}, Ls/f;->c()V

    .line 108
    :cond_2a0
    iget-object v15, v4, Ls/f;->a:Lr/f;

    invoke-virtual {v15}, Lr/e;->s()I

    move-result v15

    move/from16 v22, v5

    .line 109
    iget-object v5, v4, Ls/f;->a:Lr/f;

    invoke-virtual {v5}, Lr/e;->t()I

    move-result v5

    move-object/from16 v23, v2

    .line 110
    iget-object v2, v4, Ls/f;->a:Lr/f;

    iget-object v2, v2, Lr/e;->d:Ls/m;

    iget-object v2, v2, Ls/q;->h:Ls/g;

    invoke-virtual {v2, v15}, Ls/g;->c(I)V

    .line 111
    iget-object v2, v4, Ls/f;->a:Lr/f;

    iget-object v2, v2, Lr/e;->e:Ls/o;

    iget-object v2, v2, Ls/q;->h:Ls/g;

    invoke-virtual {v2, v5}, Ls/g;->c(I)V

    .line 112
    invoke-virtual {v4}, Ls/f;->g()V

    const/4 v2, 0x2

    if-eq v7, v2, :cond_2d0

    if-ne v14, v2, :cond_2cb

    goto :goto_2d0

    :cond_2cb
    move-object/from16 v24, v3

    move-object/from16 v25, v8

    goto :goto_336

    :cond_2d0
    :goto_2d0
    if-eqz v13, :cond_2eb

    .line 113
    iget-object v2, v4, Ls/f;->e:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2d8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v24

    if-eqz v24, :cond_2eb

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Ls/q;

    .line 114
    invoke-virtual/range {v24 .. v24}, Ls/q;->k()Z

    move-result v24

    if-nez v24, :cond_2d8

    const/4 v13, 0x0

    :cond_2eb
    if-eqz v13, :cond_312

    const/4 v2, 0x2

    if-ne v7, v2, :cond_312

    .line 115
    iget-object v2, v4, Ls/f;->a:Lr/f;

    move-object/from16 v24, v3

    .line 116
    iget-object v3, v2, Lr/e;->T:[I

    move-object/from16 v25, v8

    const/4 v8, 0x0

    const/16 v16, 0x1

    aput v16, v3, v8

    .line 117
    invoke-virtual {v4, v2, v8}, Ls/f;->d(Lr/f;I)I

    move-result v3

    invoke-virtual {v2, v3}, Lr/e;->N(I)V

    .line 118
    iget-object v2, v4, Ls/f;->a:Lr/f;

    iget-object v3, v2, Lr/e;->d:Ls/m;

    iget-object v3, v3, Ls/q;->e:Ls/h;

    invoke-virtual {v2}, Lr/e;->r()I

    move-result v2

    invoke-virtual {v3, v2}, Ls/h;->c(I)V

    goto :goto_316

    :cond_312
    move-object/from16 v24, v3

    move-object/from16 v25, v8

    :goto_316
    if-eqz v13, :cond_336

    const/4 v2, 0x2

    if-ne v14, v2, :cond_336

    .line 119
    iget-object v2, v4, Ls/f;->a:Lr/f;

    .line 120
    iget-object v3, v2, Lr/e;->T:[I

    const/4 v8, 0x1

    aput v8, v3, v8

    .line 121
    invoke-virtual {v4, v2, v8}, Ls/f;->d(Lr/f;I)I

    move-result v3

    invoke-virtual {v2, v3}, Lr/e;->I(I)V

    .line 122
    iget-object v2, v4, Ls/f;->a:Lr/f;

    iget-object v3, v2, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->e:Ls/h;

    invoke-virtual {v2}, Lr/e;->l()I

    move-result v2

    invoke-virtual {v3, v2}, Ls/h;->c(I)V

    .line 123
    :cond_336
    :goto_336
    iget-object v2, v4, Ls/f;->a:Lr/f;

    iget-object v3, v2, Lr/e;->T:[I

    const/4 v8, 0x0

    aget v13, v3, v8

    move/from16 v26, v11

    const/4 v11, 0x1

    if-eq v13, v11, :cond_34a

    aget v3, v3, v8

    const/4 v8, 0x4

    if-ne v3, v8, :cond_348

    goto :goto_34a

    :cond_348
    const/4 v2, 0x0

    goto :goto_38f

    .line 124
    :cond_34a
    :goto_34a
    invoke-virtual {v2}, Lr/e;->r()I

    move-result v2

    add-int/2addr v2, v15

    .line 125
    iget-object v3, v4, Ls/f;->a:Lr/f;

    iget-object v3, v3, Lr/e;->d:Ls/m;

    iget-object v3, v3, Ls/q;->i:Ls/g;

    invoke-virtual {v3, v2}, Ls/g;->c(I)V

    .line 126
    iget-object v3, v4, Ls/f;->a:Lr/f;

    iget-object v3, v3, Lr/e;->d:Ls/m;

    iget-object v3, v3, Ls/q;->e:Ls/h;

    sub-int/2addr v2, v15

    invoke-virtual {v3, v2}, Ls/h;->c(I)V

    .line 127
    invoke-virtual {v4}, Ls/f;->g()V

    .line 128
    iget-object v2, v4, Ls/f;->a:Lr/f;

    iget-object v3, v2, Lr/e;->T:[I

    const/4 v8, 0x1

    aget v11, v3, v8

    if-eq v11, v8, :cond_373

    aget v3, v3, v8

    const/4 v8, 0x4

    if-ne v3, v8, :cond_38b

    .line 129
    :cond_373
    invoke-virtual {v2}, Lr/e;->l()I

    move-result v2

    add-int/2addr v2, v5

    .line 130
    iget-object v3, v4, Ls/f;->a:Lr/f;

    iget-object v3, v3, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->i:Ls/g;

    invoke-virtual {v3, v2}, Ls/g;->c(I)V

    .line 131
    iget-object v3, v4, Ls/f;->a:Lr/f;

    iget-object v3, v3, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->e:Ls/h;

    sub-int/2addr v2, v5

    invoke-virtual {v3, v2}, Ls/h;->c(I)V

    .line 132
    :cond_38b
    invoke-virtual {v4}, Ls/f;->g()V

    const/4 v2, 0x1

    .line 133
    :goto_38f
    iget-object v3, v4, Ls/f;->e:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_395
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3b0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ls/q;

    .line 134
    iget-object v8, v5, Ls/q;->b:Lr/e;

    iget-object v11, v4, Ls/f;->a:Lr/f;

    if-ne v8, v11, :cond_3ac

    iget-boolean v8, v5, Ls/q;->g:Z

    if-nez v8, :cond_3ac

    goto :goto_395

    .line 135
    :cond_3ac
    invoke-virtual {v5}, Ls/q;->e()V

    goto :goto_395

    .line 136
    :cond_3b0
    iget-object v3, v4, Ls/f;->e:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3b6
    :goto_3b6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3ed

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ls/q;

    if-nez v2, :cond_3cb

    .line 137
    iget-object v8, v5, Ls/q;->b:Lr/e;

    iget-object v11, v4, Ls/f;->a:Lr/f;

    if-ne v8, v11, :cond_3cb

    goto :goto_3b6

    .line 138
    :cond_3cb
    iget-object v8, v5, Ls/q;->h:Ls/g;

    iget-boolean v8, v8, Ls/g;->j:Z

    if-nez v8, :cond_3d2

    goto :goto_3eb

    .line 139
    :cond_3d2
    iget-object v8, v5, Ls/q;->i:Ls/g;

    iget-boolean v8, v8, Ls/g;->j:Z

    if-nez v8, :cond_3dd

    instance-of v8, v5, Ls/k;

    if-nez v8, :cond_3dd

    goto :goto_3eb

    .line 140
    :cond_3dd
    iget-object v8, v5, Ls/q;->e:Ls/h;

    iget-boolean v8, v8, Ls/g;->j:Z

    if-nez v8, :cond_3b6

    instance-of v8, v5, Ls/c;

    if-nez v8, :cond_3b6

    instance-of v5, v5, Ls/k;

    if-nez v5, :cond_3b6

    :goto_3eb
    const/4 v2, 0x0

    goto :goto_3ee

    :cond_3ed
    const/4 v2, 0x1

    .line 141
    :goto_3ee
    iget-object v3, v4, Ls/f;->a:Lr/f;

    invoke-virtual {v3, v7}, Lr/e;->J(I)V

    .line 142
    iget-object v3, v4, Ls/f;->a:Lr/f;

    invoke-virtual {v3, v14}, Lr/e;->M(I)V

    move v3, v2

    const/high16 v2, 0x40000000    # 2.0f

    const/4 v5, 0x2

    goto/16 :goto_49c

    :cond_3fe
    move-object/from16 v23, v2

    move-object/from16 v24, v3

    move/from16 v22, v5

    move-object/from16 v25, v8

    move/from16 v26, v11

    .line 143
    iget-object v2, v0, Lr/f;->s0:Ls/f;

    .line 144
    iget-boolean v3, v2, Ls/f;->b:Z

    if-eqz v3, :cond_465

    .line 145
    iget-object v3, v2, Ls/f;->a:Lr/f;

    iget-object v3, v3, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_416
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_43f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lr/e;

    .line 146
    invoke-virtual {v4}, Lr/e;->h()V

    const/4 v5, 0x0

    .line 147
    iput-boolean v5, v4, Lr/e;->a:Z

    .line 148
    iget-object v7, v4, Lr/e;->d:Ls/m;

    iget-object v8, v7, Ls/q;->e:Ls/h;

    iput-boolean v5, v8, Ls/g;->j:Z

    .line 149
    iput-boolean v5, v7, Ls/q;->g:Z

    .line 150
    invoke-virtual {v7}, Ls/m;->n()V

    .line 151
    iget-object v4, v4, Lr/e;->e:Ls/o;

    iget-object v7, v4, Ls/q;->e:Ls/h;

    iput-boolean v5, v7, Ls/g;->j:Z

    .line 152
    iput-boolean v5, v4, Ls/q;->g:Z

    .line 153
    invoke-virtual {v4}, Ls/o;->m()V

    goto :goto_416

    :cond_43f
    const/4 v5, 0x0

    .line 154
    iget-object v3, v2, Ls/f;->a:Lr/f;

    invoke-virtual {v3}, Lr/e;->h()V

    .line 155
    iget-object v3, v2, Ls/f;->a:Lr/f;

    iput-boolean v5, v3, Lr/e;->a:Z

    .line 156
    iget-object v3, v3, Lr/e;->d:Ls/m;

    iget-object v4, v3, Ls/q;->e:Ls/h;

    iput-boolean v5, v4, Ls/g;->j:Z

    .line 157
    iput-boolean v5, v3, Ls/q;->g:Z

    .line 158
    invoke-virtual {v3}, Ls/m;->n()V

    .line 159
    iget-object v3, v2, Ls/f;->a:Lr/f;

    iget-object v3, v3, Lr/e;->e:Ls/o;

    iget-object v4, v3, Ls/q;->e:Ls/h;

    iput-boolean v5, v4, Ls/g;->j:Z

    .line 160
    iput-boolean v5, v3, Ls/q;->g:Z

    .line 161
    invoke-virtual {v3}, Ls/o;->m()V

    .line 162
    invoke-virtual {v2}, Ls/f;->c()V

    goto :goto_466

    :cond_465
    const/4 v5, 0x0

    .line 163
    :goto_466
    iget-object v3, v2, Ls/f;->d:Lr/f;

    invoke-virtual {v2, v3}, Ls/f;->b(Lr/f;)Z

    .line 164
    iget-object v3, v2, Ls/f;->a:Lr/f;

    .line 165
    iput v5, v3, Lr/e;->Z:I

    .line 166
    iput v5, v3, Lr/e;->a0:I

    .line 167
    iget-object v3, v3, Lr/e;->d:Ls/m;

    iget-object v3, v3, Ls/q;->h:Ls/g;

    invoke-virtual {v3, v5}, Ls/g;->c(I)V

    .line 168
    iget-object v2, v2, Ls/f;->a:Lr/f;

    iget-object v2, v2, Lr/e;->e:Ls/o;

    iget-object v2, v2, Ls/q;->h:Ls/g;

    invoke-virtual {v2, v5}, Ls/g;->c(I)V

    const/high16 v2, 0x40000000    # 2.0f

    if-ne v6, v2, :cond_490

    .line 169
    invoke-virtual {v0, v13, v5}, Lr/f;->X(ZI)Z

    move-result v3

    const/4 v4, 0x1

    and-int/lit8 v16, v3, 0x1

    move v5, v4

    move/from16 v3, v16

    goto :goto_493

    :cond_490
    const/4 v4, 0x1

    move v3, v4

    const/4 v5, 0x0

    :goto_493
    if-ne v9, v2, :cond_49c

    .line 170
    invoke-virtual {v0, v13, v4}, Lr/f;->X(ZI)Z

    move-result v7

    and-int/2addr v3, v7

    add-int/lit8 v5, v5, 0x1

    :cond_49c
    :goto_49c
    if-eqz v3, :cond_4b8

    if-ne v6, v2, :cond_4a2

    const/4 v4, 0x1

    goto :goto_4a3

    :cond_4a2
    const/4 v4, 0x0

    :goto_4a3
    if-ne v9, v2, :cond_4a7

    const/4 v2, 0x1

    goto :goto_4a8

    :cond_4a7
    const/4 v2, 0x0

    .line 171
    :goto_4a8
    invoke-virtual {v0, v4, v2}, Lr/f;->O(ZZ)V

    goto :goto_4b8

    :cond_4ac
    move-object/from16 v23, v2

    move-object/from16 v24, v3

    move/from16 v22, v5

    move-object/from16 v25, v8

    move/from16 v26, v11

    const/4 v3, 0x0

    const/4 v5, 0x0

    :cond_4b8
    :goto_4b8
    if-eqz v3, :cond_4c2

    const/4 v2, 0x2

    if-eq v5, v2, :cond_4be

    goto :goto_4c2

    :cond_4be
    :goto_4be
    move-object/from16 v7, p0

    goto/16 :goto_7bf

    .line 172
    :cond_4c2
    :goto_4c2
    iget v2, v0, Lr/f;->D0:I

    const/16 v3, 0x8

    if-lez v10, :cond_5e2

    .line 173
    iget-object v4, v0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/16 v5, 0x40

    .line 174
    invoke-virtual {v0, v5}, Lr/f;->a0(I)Z

    move-result v5

    .line 175
    iget-object v6, v0, Lr/f;->u0:Ls/b$b;

    const/4 v7, 0x0

    :goto_4d7
    if-ge v7, v4, :cond_568

    .line 176
    iget-object v8, v0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lr/e;

    .line 177
    instance-of v9, v8, Lr/g;

    if-eqz v9, :cond_4e6

    goto :goto_506

    .line 178
    :cond_4e6
    instance-of v9, v8, Lr/a;

    if-eqz v9, :cond_4eb

    goto :goto_506

    .line 179
    :cond_4eb
    iget-boolean v9, v8, Lr/e;->F:Z

    if-eqz v9, :cond_4f0

    goto :goto_506

    :cond_4f0
    if-eqz v5, :cond_509

    .line 180
    iget-object v9, v8, Lr/e;->d:Ls/m;

    if-eqz v9, :cond_509

    iget-object v11, v8, Lr/e;->e:Ls/o;

    if-eqz v11, :cond_509

    iget-object v9, v9, Ls/q;->e:Ls/h;

    iget-boolean v9, v9, Ls/g;->j:Z

    if-eqz v9, :cond_509

    iget-object v9, v11, Ls/q;->e:Ls/h;

    iget-boolean v9, v9, Ls/g;->j:Z

    if-eqz v9, :cond_509

    :goto_506
    const/4 v9, 0x3

    const/4 v13, 0x0

    goto :goto_564

    :cond_509
    const/4 v9, 0x0

    .line 181
    invoke-virtual {v8, v9}, Lr/e;->k(I)I

    move-result v11

    const/4 v9, 0x1

    .line 182
    invoke-virtual {v8, v9}, Lr/e;->k(I)I

    move-result v13

    const/4 v14, 0x3

    if-ne v11, v14, :cond_522

    .line 183
    iget v15, v8, Lr/e;->q:I

    if-eq v15, v9, :cond_522

    if-ne v13, v14, :cond_522

    iget v14, v8, Lr/e;->r:I

    if-eq v14, v9, :cond_522

    move v14, v9

    goto :goto_523

    :cond_522
    const/4 v14, 0x0

    :goto_523
    if-nez v14, :cond_55b

    .line 184
    invoke-virtual {v0, v9}, Lr/f;->a0(I)Z

    move-result v15

    if-eqz v15, :cond_55b

    instance-of v9, v8, Lr/k;

    if-nez v9, :cond_55b

    const/4 v9, 0x3

    if-ne v11, v9, :cond_53f

    .line 185
    iget v15, v8, Lr/e;->q:I

    if-nez v15, :cond_53f

    if-eq v13, v9, :cond_53f

    .line 186
    invoke-virtual {v8}, Lr/e;->x()Z

    move-result v15

    if-nez v15, :cond_53f

    const/4 v14, 0x1

    :cond_53f
    if-ne v13, v9, :cond_54e

    .line 187
    iget v15, v8, Lr/e;->r:I

    if-nez v15, :cond_54e

    if-eq v11, v9, :cond_54e

    .line 188
    invoke-virtual {v8}, Lr/e;->x()Z

    move-result v15

    if-nez v15, :cond_54e

    const/4 v14, 0x1

    :cond_54e
    if-eq v11, v9, :cond_552

    if-ne v13, v9, :cond_55c

    .line 189
    :cond_552
    iget v11, v8, Lr/e;->X:F

    const/4 v13, 0x0

    cmpl-float v11, v11, v13

    if-lez v11, :cond_55d

    const/4 v14, 0x1

    goto :goto_55d

    :cond_55b
    const/4 v9, 0x3

    :cond_55c
    const/4 v13, 0x0

    :cond_55d
    :goto_55d
    if-eqz v14, :cond_560

    goto :goto_564

    :cond_560
    const/4 v11, 0x0

    .line 190
    invoke-virtual {v1, v6, v8, v11}, Ls/b;->a(Ls/b$b;Lr/e;I)Z

    :goto_564
    add-int/lit8 v7, v7, 0x1

    goto/16 :goto_4d7

    .line 191
    :cond_568
    check-cast v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 192
    iget-object v4, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    const/4 v5, 0x0

    :goto_571
    if-ge v5, v4, :cond_5c5

    .line 193
    iget-object v7, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v7

    .line 194
    instance-of v8, v7, Landroidx/constraintlayout/widget/d;

    if-eqz v8, :cond_5c2

    .line 195
    check-cast v7, Landroidx/constraintlayout/widget/d;

    .line 196
    iget-object v8, v7, Landroidx/constraintlayout/widget/d;->e:Landroid/view/View;

    if-nez v8, :cond_584

    goto :goto_5c2

    .line 197
    :cond_584
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v8

    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 198
    iget-object v7, v7, Landroidx/constraintlayout/widget/d;->e:Landroid/view/View;

    .line 199
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v7

    check-cast v7, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 200
    iget-object v9, v7, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    const/4 v11, 0x0

    .line 201
    iput v11, v9, Lr/e;->h0:I

    .line 202
    iget-object v9, v8, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    invoke-virtual {v9}, Lr/e;->m()I

    move-result v9

    const/4 v11, 0x1

    if-eq v9, v11, :cond_5ab

    .line 203
    iget-object v9, v8, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    iget-object v13, v7, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    invoke-virtual {v13}, Lr/e;->r()I

    move-result v13

    invoke-virtual {v9, v13}, Lr/e;->N(I)V

    .line 204
    :cond_5ab
    iget-object v9, v8, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    invoke-virtual {v9}, Lr/e;->q()I

    move-result v9

    if-eq v9, v11, :cond_5be

    .line 205
    iget-object v8, v8, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    iget-object v9, v7, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    invoke-virtual {v9}, Lr/e;->l()I

    move-result v9

    invoke-virtual {v8, v9}, Lr/e;->I(I)V

    .line 206
    :cond_5be
    iget-object v7, v7, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    .line 207
    iput v3, v7, Lr/e;->h0:I

    :cond_5c2
    :goto_5c2
    add-int/lit8 v5, v5, 0x1

    goto :goto_571

    .line 208
    :cond_5c5
    iget-object v4, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 209
    iget-object v4, v4, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    .line 210
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-lez v4, :cond_5e2

    const/4 v5, 0x0

    :goto_5d0
    if-ge v5, v4, :cond_5e2

    .line 211
    iget-object v7, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 212
    iget-object v7, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    .line 213
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/constraintlayout/widget/a;

    .line 214
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v5, v5, 0x1

    goto :goto_5d0

    .line 215
    :cond_5e2
    invoke-virtual {v1, v0}, Ls/b;->c(Lr/f;)V

    .line 216
    iget-object v4, v1, Ls/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    move/from16 v5, v26

    if-lez v10, :cond_5f3

    const/4 v6, 0x0

    .line 217
    invoke-virtual {v1, v0, v6, v5, v12}, Ls/b;->b(Lr/f;III)V

    :cond_5f3
    if-lez v4, :cond_7b9

    .line 218
    invoke-virtual {v0}, Lr/e;->m()I

    move-result v6

    const/4 v7, 0x2

    if-ne v6, v7, :cond_5fe

    const/4 v6, 0x1

    goto :goto_5ff

    :cond_5fe
    const/4 v6, 0x0

    .line 219
    :goto_5ff
    invoke-virtual {v0}, Lr/e;->q()I

    move-result v8

    if-ne v8, v7, :cond_607

    const/4 v7, 0x1

    goto :goto_608

    :cond_607
    const/4 v7, 0x0

    .line 220
    :goto_608
    invoke-virtual {v0}, Lr/e;->r()I

    move-result v8

    iget-object v9, v1, Ls/b;->c:Lr/f;

    .line 221
    iget v9, v9, Lr/e;->c0:I

    .line 222
    invoke-static {v8, v9}, Ljava/lang/Math;->max(II)I

    move-result v8

    .line 223
    invoke-virtual {v0}, Lr/e;->l()I

    move-result v9

    iget-object v10, v1, Ls/b;->c:Lr/f;

    .line 224
    iget v10, v10, Lr/e;->d0:I

    .line 225
    invoke-static {v9, v10}, Ljava/lang/Math;->max(II)I

    move-result v9

    move v10, v8

    move v11, v9

    const/4 v8, 0x0

    const/4 v9, 0x0

    :goto_624
    if-ge v8, v4, :cond_6bf

    .line 226
    iget-object v13, v1, Ls/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lr/e;

    .line 227
    instance-of v14, v13, Lr/k;

    if-nez v14, :cond_63d

    move/from16 v18, v2

    move-object/from16 v15, v23

    move-object/from16 v14, v24

    move-object/from16 v3, v25

    const/4 v2, 0x0

    goto/16 :goto_6b1

    .line 228
    :cond_63d
    invoke-virtual {v13}, Lr/e;->r()I

    move-result v14

    .line 229
    invoke-virtual {v13}, Lr/e;->l()I

    move-result v15

    move/from16 v18, v2

    move-object/from16 v3, v25

    const/4 v2, 0x1

    .line 230
    invoke-virtual {v1, v3, v13, v2}, Ls/b;->a(Ls/b$b;Lr/e;I)Z

    move-result v19

    or-int v2, v9, v19

    .line 231
    invoke-virtual {v13}, Lr/e;->r()I

    move-result v9

    move/from16 v19, v2

    .line 232
    invoke-virtual {v13}, Lr/e;->l()I

    move-result v2

    if-eq v9, v14, :cond_681

    .line 233
    invoke-virtual {v13, v9}, Lr/e;->N(I)V

    if-eqz v6, :cond_67c

    .line 234
    invoke-virtual {v13}, Lr/e;->p()I

    move-result v9

    if-le v9, v10, :cond_67c

    .line 235
    invoke-virtual {v13}, Lr/e;->p()I

    move-result v9

    move-object/from16 v14, v24

    .line 236
    invoke-virtual {v13, v14}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v19

    invoke-virtual/range {v19 .. v19}, Lr/d;->d()I

    move-result v19

    add-int v9, v19, v9

    .line 237
    invoke-static {v10, v9}, Ljava/lang/Math;->max(II)I

    move-result v10

    goto :goto_67e

    :cond_67c
    move-object/from16 v14, v24

    :goto_67e
    const/16 v19, 0x1

    goto :goto_683

    :cond_681
    move-object/from16 v14, v24

    :goto_683
    if-eq v2, v15, :cond_6aa

    .line 238
    invoke-virtual {v13, v2}, Lr/e;->I(I)V

    if-eqz v7, :cond_6a5

    .line 239
    invoke-virtual {v13}, Lr/e;->j()I

    move-result v2

    if-le v2, v11, :cond_6a5

    .line 240
    invoke-virtual {v13}, Lr/e;->j()I

    move-result v2

    move-object/from16 v15, v23

    .line 241
    invoke-virtual {v13, v15}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v9

    invoke-virtual {v9}, Lr/d;->d()I

    move-result v9

    add-int/2addr v9, v2

    .line 242
    invoke-static {v11, v9}, Ljava/lang/Math;->max(II)I

    move-result v2

    move v11, v2

    goto :goto_6a7

    :cond_6a5
    move-object/from16 v15, v23

    :goto_6a7
    const/16 v19, 0x1

    goto :goto_6ac

    :cond_6aa
    move-object/from16 v15, v23

    .line 243
    :goto_6ac
    check-cast v13, Lr/k;

    const/4 v2, 0x0

    or-int/lit8 v9, v19, 0x0

    :goto_6b1
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v25, v3

    move-object/from16 v24, v14

    move-object/from16 v23, v15

    move/from16 v2, v18

    const/16 v3, 0x8

    goto/16 :goto_624

    :cond_6bf
    move/from16 v18, v2

    move-object/from16 v15, v23

    move-object/from16 v14, v24

    move-object/from16 v3, v25

    const/4 v2, 0x0

    move v8, v2

    move v13, v11

    const/4 v11, 0x2

    :goto_6cb
    if-ge v8, v11, :cond_7b6

    move/from16 v27, v9

    move v9, v2

    move v2, v13

    move v13, v10

    move/from16 v10, v27

    :goto_6d4
    if-ge v9, v4, :cond_790

    .line 244
    iget-object v11, v1, Ls/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v11, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lr/e;

    move/from16 v19, v4

    .line 245
    instance-of v4, v11, Lr/h;

    if-eqz v4, :cond_6e8

    instance-of v4, v11, Lr/k;

    if-eqz v4, :cond_6ec

    :cond_6e8
    instance-of v4, v11, Lr/g;

    if-eqz v4, :cond_6f1

    :cond_6ec
    move-object/from16 v20, v0

    const/16 v0, 0x8

    goto :goto_711

    .line 246
    :cond_6f1
    iget v4, v11, Lr/e;->h0:I

    move-object/from16 v20, v0

    const/16 v0, 0x8

    if-ne v4, v0, :cond_6fa

    goto :goto_711

    :cond_6fa
    if-eqz v22, :cond_70d

    .line 247
    iget-object v4, v11, Lr/e;->d:Ls/m;

    iget-object v4, v4, Ls/q;->e:Ls/h;

    iget-boolean v4, v4, Ls/g;->j:Z

    if-eqz v4, :cond_70d

    iget-object v4, v11, Lr/e;->e:Ls/o;

    iget-object v4, v4, Ls/q;->e:Ls/h;

    iget-boolean v4, v4, Ls/g;->j:Z

    if-eqz v4, :cond_70d

    goto :goto_711

    .line 248
    :cond_70d
    instance-of v4, v11, Lr/k;

    if-eqz v4, :cond_718

    :goto_711
    move-object/from16 v25, v3

    move/from16 v26, v5

    move/from16 v21, v12

    goto :goto_781

    .line 249
    :cond_718
    invoke-virtual {v11}, Lr/e;->r()I

    move-result v4

    .line 250
    invoke-virtual {v11}, Lr/e;->l()I

    move-result v0

    move/from16 v26, v5

    .line 251
    iget v5, v11, Lr/e;->b0:I

    move/from16 v21, v12

    const/4 v12, 0x1

    if-ne v8, v12, :cond_72a

    const/4 v12, 0x2

    .line 252
    :cond_72a
    invoke-virtual {v1, v3, v11, v12}, Ls/b;->a(Ls/b$b;Lr/e;I)Z

    move-result v12

    or-int/2addr v10, v12

    .line 253
    invoke-virtual {v11}, Lr/e;->r()I

    move-result v12

    move-object/from16 v25, v3

    .line 254
    invoke-virtual {v11}, Lr/e;->l()I

    move-result v3

    if-eq v12, v4, :cond_758

    .line 255
    invoke-virtual {v11, v12}, Lr/e;->N(I)V

    if-eqz v6, :cond_757

    .line 256
    invoke-virtual {v11}, Lr/e;->p()I

    move-result v4

    if-le v4, v13, :cond_757

    .line 257
    invoke-virtual {v11}, Lr/e;->p()I

    move-result v4

    .line 258
    invoke-virtual {v11, v14}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v10

    invoke-virtual {v10}, Lr/d;->d()I

    move-result v10

    add-int/2addr v10, v4

    .line 259
    invoke-static {v13, v10}, Ljava/lang/Math;->max(II)I

    move-result v13

    :cond_757
    const/4 v10, 0x1

    :cond_758
    if-eq v3, v0, :cond_778

    .line 260
    invoke-virtual {v11, v3}, Lr/e;->I(I)V

    if-eqz v7, :cond_777

    .line 261
    invoke-virtual {v11}, Lr/e;->j()I

    move-result v0

    if-le v0, v2, :cond_777

    .line 262
    invoke-virtual {v11}, Lr/e;->j()I

    move-result v0

    .line 263
    invoke-virtual {v11, v15}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v3

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    add-int/2addr v3, v0

    .line 264
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v0

    move v2, v0

    :cond_777
    const/4 v10, 0x1

    .line 265
    :cond_778
    iget-boolean v0, v11, Lr/e;->D:Z

    if-eqz v0, :cond_781

    .line 266
    iget v0, v11, Lr/e;->b0:I

    if-eq v5, v0, :cond_781

    const/4 v10, 0x1

    :cond_781
    :goto_781
    add-int/lit8 v9, v9, 0x1

    move/from16 v4, v19

    move-object/from16 v0, v20

    move/from16 v12, v21

    move-object/from16 v3, v25

    move/from16 v5, v26

    const/4 v11, 0x2

    goto/16 :goto_6d4

    :cond_790
    move-object/from16 v20, v0

    move-object/from16 v25, v3

    move/from16 v19, v4

    move/from16 v26, v5

    move/from16 v21, v12

    if-eqz v10, :cond_7b4

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v0, v20

    move/from16 v4, v21

    move/from16 v3, v26

    .line 267
    invoke-virtual {v1, v0, v8, v3, v4}, Ls/b;->b(Lr/f;III)V

    move v5, v3

    move v12, v4

    move v10, v13

    move/from16 v4, v19

    move-object/from16 v3, v25

    const/4 v9, 0x0

    const/4 v11, 0x2

    move v13, v2

    const/4 v2, 0x0

    goto/16 :goto_6cb

    :cond_7b4
    move-object/from16 v0, v20

    :cond_7b6
    move/from16 v1, v18

    goto :goto_7ba

    :cond_7b9
    move v1, v2

    .line 268
    :goto_7ba
    invoke-virtual {v0, v1}, Lr/f;->b0(I)V

    goto/16 :goto_4be

    .line 269
    :goto_7bf
    iget-object v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    invoke-virtual {v0}, Lr/e;->r()I

    move-result v3

    iget-object v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    invoke-virtual {v0}, Lr/e;->l()I

    move-result v4

    iget-object v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 270
    iget-boolean v5, v0, Lr/f;->E0:Z

    .line 271
    iget-boolean v6, v0, Lr/f;->F0:Z

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    .line 272
    invoke-virtual/range {v0 .. v6}, Landroidx/constraintlayout/widget/ConstraintLayout;->j(IIIIZZ)V

    return-void
.end method

.method public onViewAdded(Landroid/view/View;)V
    .registers 5

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewAdded(Landroid/view/View;)V

    .line 2
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)Lr/e;

    move-result-object v0

    .line 3
    instance-of v1, p1, Landroidx/constraintlayout/widget/Guideline;

    const/4 v2, 0x1

    if-eqz v1, :cond_26

    .line 4
    instance-of v0, v0, Lr/g;

    if-nez v0, :cond_26

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 6
    new-instance v1, Lr/g;

    invoke-direct {v1}, Lr/g;-><init>()V

    iput-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    .line 7
    iput-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    .line 8
    check-cast v1, Lr/g;

    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->U:I

    invoke-virtual {v1, v0}, Lr/g;->R(I)V

    .line 9
    :cond_26
    instance-of v0, p1, Landroidx/constraintlayout/widget/a;

    if-eqz v0, :cond_45

    .line 10
    move-object v0, p1

    check-cast v0, Landroidx/constraintlayout/widget/a;

    .line 11
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/a;->k()V

    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 13
    iput-boolean v2, v1, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d0:Z

    .line 14
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_45

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    :cond_45
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 17
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    return-void
.end method

.method public onViewRemoved(Landroid/view/View;)V
    .registers 4

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewRemoved(Landroid/view/View;)V

    .line 2
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    .line 3
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)Lr/e;

    move-result-object v0

    .line 4
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 5
    iget-object v1, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {v0}, Lr/e;->C()V

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    return-void
.end method

.method public p(ILjava/lang/Object;Ljava/lang/Object;)V
    .registers 5

    if-nez p1, :cond_35

    .line 1
    instance-of p1, p2, Ljava/lang/String;

    if-eqz p1, :cond_35

    instance-of p1, p3, Ljava/lang/Integer;

    if-eqz p1, :cond_35

    .line 2
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:Ljava/util/HashMap;

    if-nez p1, :cond_15

    .line 3
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:Ljava/util/HashMap;

    .line 4
    :cond_15
    check-cast p2, Ljava/lang/String;

    const-string p1, "/"

    .line 5
    invoke-virtual {p2, p1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_26

    add-int/lit8 p1, p1, 0x1

    .line 6
    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    .line 7
    :cond_26
    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p1

    .line 8
    iget-object p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->p:Ljava/util/HashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p3, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_35
    return-void
.end method

.method public final q(Lr/e;Landroidx/constraintlayout/widget/ConstraintLayout$a;Landroid/util/SparseArray;ILr/d$a;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr/e;",
            "Landroidx/constraintlayout/widget/ConstraintLayout$a;",
            "Landroid/util/SparseArray<",
            "Lr/e;",
            ">;I",
            "Lr/d$a;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    invoke-virtual {v0, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 2
    invoke-virtual {p3, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lr/e;

    if-eqz p3, :cond_50

    if-eqz v0, :cond_50

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p4

    instance-of p4, p4, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    if-eqz p4, :cond_50

    const/4 p4, 0x1

    .line 4
    iput-boolean p4, p2, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b0:Z

    .line 5
    sget-object v1, Lr/d$a;->h:Lr/d$a;

    if-ne p5, v1, :cond_2d

    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 7
    iput-boolean p4, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b0:Z

    .line 8
    iget-object v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    .line 9
    iput-boolean p4, v0, Lr/e;->D:Z

    .line 10
    :cond_2d
    invoke-virtual {p1, v1}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    .line 11
    invoke-virtual {p3, p5}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object p3

    .line 12
    iget p5, p2, Landroidx/constraintlayout/widget/ConstraintLayout$a;->C:I

    iget p2, p2, Landroidx/constraintlayout/widget/ConstraintLayout$a;->B:I

    invoke-virtual {v0, p3, p5, p2, p4}, Lr/d;->a(Lr/d;IIZ)Z

    .line 13
    iput-boolean p4, p1, Lr/e;->D:Z

    .line 14
    sget-object p2, Lr/d$a;->e:Lr/d$a;

    invoke-virtual {p1, p2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object p2

    invoke-virtual {p2}, Lr/d;->h()V

    .line 15
    sget-object p2, Lr/d$a;->g:Lr/d$a;

    invoke-virtual {p1, p2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object p1

    invoke-virtual {p1}, Lr/d;->h()V

    :cond_50
    return-void
.end method

.method public final r()Z
    .registers 22

    move-object/from16 v6, p0

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v7, 0x0

    move v1, v7

    :goto_8
    const/4 v8, 0x1

    if-ge v1, v0, :cond_1a

    .line 2
    invoke-virtual {v6, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 3
    invoke-virtual {v2}, Landroid/view/View;->isLayoutRequested()Z

    move-result v2

    if-eqz v2, :cond_17

    move v9, v8

    goto :goto_1b

    :cond_17
    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    :cond_1a
    move v9, v7

    :goto_1b
    if-eqz v9, :cond_57d

    .line 4
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->isInEditMode()Z

    move-result v10

    .line 5
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v11

    move v0, v7

    :goto_26
    if-ge v0, v11, :cond_39

    .line 6
    invoke-virtual {v6, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 7
    invoke-virtual {v6, v1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)Lr/e;

    move-result-object v1

    if-nez v1, :cond_33

    goto :goto_36

    .line 8
    :cond_33
    invoke-virtual {v1}, Lr/e;->C()V

    :goto_36
    add-int/lit8 v0, v0, 0x1

    goto :goto_26

    :cond_39
    const/4 v0, 0x0

    const/4 v12, -0x1

    if-eqz v10, :cond_a3

    move v1, v7

    :goto_3e
    if-ge v1, v11, :cond_a3

    .line 9
    invoke-virtual {v6, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 10
    :try_start_44
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v4

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v3

    .line 11
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v6, v7, v3, v4}, Landroidx/constraintlayout/widget/ConstraintLayout;->p(ILjava/lang/Object;Ljava/lang/Object;)V

    const/16 v4, 0x2f

    .line 12
    invoke-virtual {v3, v4}, Ljava/lang/String;->indexOf(I)I

    move-result v4

    if-eq v4, v12, :cond_69

    add-int/lit8 v4, v4, 0x1

    .line 13
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    .line 14
    :cond_69
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    if-nez v2, :cond_72

    .line 15
    iget-object v2, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    goto :goto_9e

    .line 16
    :cond_72
    iget-object v4, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    invoke-virtual {v4, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    if-nez v4, :cond_8d

    .line 17
    invoke-virtual {v6, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_8d

    if-eq v4, v6, :cond_8d

    .line 18
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-ne v2, v6, :cond_8d

    .line 19
    invoke-virtual {v6, v4}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewAdded(Landroid/view/View;)V

    :cond_8d
    if-ne v4, v6, :cond_92

    .line 20
    iget-object v2, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    goto :goto_9e

    :cond_92
    if-nez v4, :cond_96

    move-object v2, v0

    goto :goto_9e

    .line 21
    :cond_96
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    iget-object v2, v2, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    .line 22
    :goto_9e
    iput-object v3, v2, Lr/e;->i0:Ljava/lang/String;
    :try_end_a0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_44 .. :try_end_a0} :catch_a0

    :catch_a0
    add-int/lit8 v1, v1, 0x1

    goto :goto_3e

    .line 23
    :cond_a3
    iget v1, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->o:I

    if-eq v1, v12, :cond_c5

    move v1, v7

    :goto_a8
    if-ge v1, v11, :cond_c5

    .line 24
    invoke-virtual {v6, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 25
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v3

    iget v4, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->o:I

    if-ne v3, v4, :cond_c2

    instance-of v3, v2, Landroidx/constraintlayout/widget/c;

    if-eqz v3, :cond_c2

    .line 26
    check-cast v2, Landroidx/constraintlayout/widget/c;

    invoke-virtual {v2}, Landroidx/constraintlayout/widget/c;->getConstraintSet()Landroidx/constraintlayout/widget/b;

    move-result-object v2

    iput-object v2, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Landroidx/constraintlayout/widget/b;

    :cond_c2
    add-int/lit8 v1, v1, 0x1

    goto :goto_a8

    .line 27
    :cond_c5
    iget-object v1, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Landroidx/constraintlayout/widget/b;

    if-eqz v1, :cond_cc

    .line 28
    invoke-virtual {v1, v6, v8}, Landroidx/constraintlayout/widget/b;->b(Landroidx/constraintlayout/widget/ConstraintLayout;Z)V

    .line 29
    :cond_cc
    iget-object v1, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 30
    iget-object v1, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 31
    iget-object v1, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v13, 0x2

    if-lez v1, :cond_172

    move v2, v7

    :goto_dd
    if-ge v2, v1, :cond_172

    .line 32
    iget-object v3, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->e:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/constraintlayout/widget/a;

    .line 33
    invoke-virtual {v3}, Landroid/view/View;->isInEditMode()Z

    move-result v4

    if-eqz v4, :cond_f2

    .line 34
    iget-object v4, v3, Landroidx/constraintlayout/widget/a;->h:Ljava/lang/String;

    invoke-virtual {v3, v4}, Landroidx/constraintlayout/widget/a;->setIds(Ljava/lang/String;)V

    .line 35
    :cond_f2
    iget-object v4, v3, Landroidx/constraintlayout/widget/a;->g:Lr/h;

    if-nez v4, :cond_f8

    goto/16 :goto_16c

    .line 36
    :cond_f8
    check-cast v4, Lr/i;

    .line 37
    iput v7, v4, Lr/i;->r0:I

    .line 38
    iget-object v4, v4, Lr/i;->q0:[Lr/e;

    invoke-static {v4, v0}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    move v4, v7

    .line 39
    :goto_102
    iget v5, v3, Landroidx/constraintlayout/widget/a;->e:I

    if-ge v4, v5, :cond_165

    .line 40
    iget-object v5, v3, Landroidx/constraintlayout/widget/a;->d:[I

    aget v5, v5, v4

    .line 41
    invoke-virtual {v6, v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(I)Landroid/view/View;

    move-result-object v14

    if-nez v14, :cond_133

    .line 42
    iget-object v15, v3, Landroidx/constraintlayout/widget/a;->k:Ljava/util/HashMap;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v15, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 43
    invoke-virtual {v3, v6, v5}, Landroidx/constraintlayout/widget/a;->h(Landroidx/constraintlayout/widget/ConstraintLayout;Ljava/lang/String;)I

    move-result v15

    if-eqz v15, :cond_133

    .line 44
    iget-object v14, v3, Landroidx/constraintlayout/widget/a;->d:[I

    aput v15, v14, v4

    .line 45
    iget-object v14, v3, Landroidx/constraintlayout/widget/a;->k:Ljava/util/HashMap;

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v14, v0, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    invoke-virtual {v6, v15}, Landroidx/constraintlayout/widget/ConstraintLayout;->d(I)Landroid/view/View;

    move-result-object v14

    :cond_133
    if-eqz v14, :cond_160

    .line 47
    iget-object v0, v3, Landroidx/constraintlayout/widget/a;->g:Lr/h;

    invoke-virtual {v6, v14}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)Lr/e;

    move-result-object v5

    check-cast v0, Lr/i;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eq v5, v0, :cond_160

    if-nez v5, :cond_145

    goto :goto_160

    .line 48
    :cond_145
    iget v14, v0, Lr/i;->r0:I

    add-int/2addr v14, v8

    iget-object v15, v0, Lr/i;->q0:[Lr/e;

    array-length v7, v15

    if-le v14, v7, :cond_157

    .line 49
    array-length v7, v15

    mul-int/2addr v7, v13

    invoke-static {v15, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [Lr/e;

    iput-object v7, v0, Lr/i;->q0:[Lr/e;

    .line 50
    :cond_157
    iget-object v7, v0, Lr/i;->q0:[Lr/e;

    iget v14, v0, Lr/i;->r0:I

    aput-object v5, v7, v14

    add-int/2addr v14, v8

    .line 51
    iput v14, v0, Lr/i;->r0:I

    :cond_160
    :goto_160
    add-int/lit8 v4, v4, 0x1

    const/4 v0, 0x0

    const/4 v7, 0x0

    goto :goto_102

    .line 52
    :cond_165
    iget-object v0, v3, Landroidx/constraintlayout/widget/a;->g:Lr/h;

    iget-object v3, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    invoke-interface {v0, v3}, Lr/h;->a(Lr/f;)V

    :goto_16c
    add-int/lit8 v2, v2, 0x1

    const/4 v0, 0x0

    const/4 v7, 0x0

    goto/16 :goto_dd

    :cond_172
    const/4 v0, 0x0

    :goto_173
    if-ge v0, v11, :cond_1ac

    .line 53
    invoke-virtual {v6, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 54
    instance-of v2, v1, Landroidx/constraintlayout/widget/d;

    if-eqz v2, :cond_1a9

    .line 55
    check-cast v1, Landroidx/constraintlayout/widget/d;

    .line 56
    iget v2, v1, Landroidx/constraintlayout/widget/d;->d:I

    if-ne v2, v12, :cond_18e

    .line 57
    invoke-virtual {v1}, Landroid/view/View;->isInEditMode()Z

    move-result v2

    if-nez v2, :cond_18e

    .line 58
    iget v2, v1, Landroidx/constraintlayout/widget/d;->f:I

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 59
    :cond_18e
    iget v2, v1, Landroidx/constraintlayout/widget/d;->d:I

    invoke-virtual {v6, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    iput-object v2, v1, Landroidx/constraintlayout/widget/d;->e:Landroid/view/View;

    if-eqz v2, :cond_1a9

    .line 60
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 61
    iput-boolean v8, v2, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e0:Z

    .line 62
    iget-object v2, v1, Landroidx/constraintlayout/widget/d;->e:Landroid/view/View;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 63
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    :cond_1a9
    add-int/lit8 v0, v0, 0x1

    goto :goto_173

    .line 64
    :cond_1ac
    iget-object v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->q:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 65
    iget-object v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->q:Landroid/util/SparseArray;

    iget-object v1, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 66
    iget-object v0, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->q:Landroid/util/SparseArray;

    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getId()I

    move-result v1

    iget-object v2, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    invoke-virtual {v0, v1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    const/4 v0, 0x0

    :goto_1c5
    if-ge v0, v11, :cond_1db

    .line 67
    invoke-virtual {v6, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 68
    invoke-virtual {v6, v1}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)Lr/e;

    move-result-object v2

    .line 69
    iget-object v3, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->q:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {v3, v1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1c5

    :cond_1db
    const/4 v7, 0x0

    :goto_1dc
    if-ge v7, v11, :cond_57d

    .line 70
    invoke-virtual {v6, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 71
    invoke-virtual {v6, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->e(Landroid/view/View;)Lr/e;

    move-result-object v14

    if-nez v14, :cond_1ea

    goto/16 :goto_266

    .line 72
    :cond_1ea
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    move-object v15, v1

    check-cast v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 73
    iget-object v1, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 74
    iget-object v2, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    iget-object v2, v14, Lr/e;->U:Lr/e;

    if-eqz v2, :cond_206

    .line 76
    check-cast v2, Lr/l;

    .line 77
    iget-object v2, v2, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 78
    invoke-virtual {v14}, Lr/e;->C()V

    .line 79
    :cond_206
    iput-object v1, v14, Lr/e;->U:Lr/e;

    .line 80
    iget-object v3, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->q:Landroid/util/SparseArray;

    const/16 v16, 0x4

    .line 81
    sget-object v5, Lr/d$a;->f:Lr/d$a;

    sget-object v4, Lr/d$a;->d:Lr/d$a;

    sget-object v2, Lr/d$a;->g:Lr/d$a;

    sget-object v1, Lr/d$a;->e:Lr/d$a;

    invoke-virtual {v15}, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a()V

    .line 82
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v13

    .line 83
    iput v13, v14, Lr/e;->h0:I

    .line 84
    iget-boolean v13, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e0:Z

    if-eqz v13, :cond_227

    .line 85
    iput-boolean v8, v14, Lr/e;->E:Z

    const/16 v13, 0x8

    .line 86
    iput v13, v14, Lr/e;->h0:I

    .line 87
    :cond_227
    iput-object v0, v14, Lr/e;->g0:Ljava/lang/Object;

    .line 88
    instance-of v13, v0, Landroidx/constraintlayout/widget/a;

    if-eqz v13, :cond_236

    .line 89
    check-cast v0, Landroidx/constraintlayout/widget/a;

    .line 90
    iget-object v13, v6, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 91
    iget-boolean v13, v13, Lr/f;->v0:Z

    .line 92
    invoke-virtual {v0, v14, v13}, Landroidx/constraintlayout/widget/a;->j(Lr/e;Z)V

    .line 93
    :cond_236
    iget-boolean v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    if-eqz v0, :cond_274

    .line 94
    check-cast v14, Lr/g;

    .line 95
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m0:I

    .line 96
    iget v1, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n0:I

    .line 97
    iget v2, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o0:F

    const/high16 v3, -0x40800000    # -1.0f

    cmpl-float v4, v2, v3

    if-eqz v4, :cond_251

    if-lez v4, :cond_266

    .line 98
    iput v2, v14, Lr/g;->q0:F

    .line 99
    iput v12, v14, Lr/g;->r0:I

    .line 100
    iput v12, v14, Lr/g;->s0:I

    goto :goto_266

    :cond_251
    if-eq v0, v12, :cond_25c

    if-le v0, v12, :cond_266

    .line 101
    iput v3, v14, Lr/g;->q0:F

    .line 102
    iput v0, v14, Lr/g;->r0:I

    .line 103
    iput v12, v14, Lr/g;->s0:I

    goto :goto_266

    :cond_25c
    if-eq v1, v12, :cond_266

    if-le v1, v12, :cond_266

    .line 104
    iput v3, v14, Lr/g;->q0:F

    .line 105
    iput v12, v14, Lr/g;->r0:I

    .line 106
    iput v1, v14, Lr/g;->s0:I

    :cond_266
    :goto_266
    move/from16 v19, v7

    move v5, v8

    move/from16 v18, v9

    move/from16 v20, v10

    move/from16 v17, v11

    move v3, v12

    const/4 v0, 0x2

    const/4 v4, 0x0

    goto/16 :goto_56e

    .line 107
    :cond_274
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f0:I

    .line 108
    iget v13, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g0:I

    .line 109
    iget v8, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h0:I

    .line 110
    iget v12, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i0:I

    .line 111
    iget v6, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j0:I

    move/from16 v17, v11

    .line 112
    iget v11, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k0:I

    move/from16 v18, v9

    .line 113
    iget v9, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l0:F

    move/from16 v19, v7

    .line 114
    iget v7, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o:I

    move/from16 v20, v10

    const/4 v10, -0x1

    if-eq v7, v10, :cond_2b2

    .line 115
    invoke-virtual {v3, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/e;

    if-eqz v0, :cond_2ac

    .line 116
    iget v3, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->q:F

    iget v6, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p:I

    .line 117
    sget-object v7, Lr/d$a;->i:Lr/d$a;

    .line 118
    invoke-virtual {v14, v7}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    .line 119
    invoke-virtual {v0, v7}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    const/4 v7, 0x0

    const/4 v9, 0x1

    .line 120
    invoke-virtual {v8, v0, v6, v7, v9}, Lr/d;->a(Lr/d;IIZ)Z

    .line 121
    iput v3, v14, Lr/e;->C:F

    :cond_2ac
    move-object v10, v1

    move-object v11, v2

    move-object v12, v4

    move-object v6, v5

    goto/16 :goto_3ce

    :cond_2b2
    move v7, v10

    if-eq v0, v7, :cond_2cc

    .line 122
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/e;

    if-eqz v0, :cond_2e5

    .line 123
    iget v10, v15, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 124
    invoke-virtual {v14, v4}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v13

    .line 125
    invoke-virtual {v0, v4}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    const/4 v7, 0x1

    .line 126
    invoke-virtual {v13, v0, v10, v6, v7}, Lr/d;->a(Lr/d;IIZ)Z

    goto :goto_2e5

    :cond_2cc
    move v0, v7

    const/4 v7, 0x1

    if-eq v13, v0, :cond_2e6

    .line 127
    invoke-virtual {v3, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/e;

    if-eqz v0, :cond_2e5

    .line 128
    iget v10, v15, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 129
    invoke-virtual {v14, v4}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v13

    .line 130
    invoke-virtual {v0, v5}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    .line 131
    invoke-virtual {v13, v0, v10, v6, v7}, Lr/d;->a(Lr/d;IIZ)Z

    :cond_2e5
    :goto_2e5
    const/4 v0, -0x1

    :cond_2e6
    if-eq v8, v0, :cond_2ff

    .line 132
    invoke-virtual {v3, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/e;

    if-eqz v6, :cond_317

    .line 133
    iget v7, v15, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 134
    invoke-virtual {v14, v5}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    .line 135
    invoke-virtual {v6, v4}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    const/4 v10, 0x1

    .line 136
    invoke-virtual {v8, v6, v7, v11, v10}, Lr/d;->a(Lr/d;IIZ)Z

    goto :goto_317

    :cond_2ff
    const/4 v10, 0x1

    if-eq v12, v0, :cond_317

    .line 137
    invoke-virtual {v3, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/e;

    if-eqz v0, :cond_317

    .line 138
    iget v6, v15, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 139
    invoke-virtual {v14, v5}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v7

    .line 140
    invoke-virtual {v0, v5}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    .line 141
    invoke-virtual {v7, v0, v6, v11, v10}, Lr/d;->a(Lr/d;IIZ)Z

    .line 142
    :cond_317
    :goto_317
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h:I

    const/4 v6, -0x1

    if-eq v0, v6, :cond_335

    .line 143
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/e;

    if-eqz v0, :cond_352

    .line 144
    iget v6, v15, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v7, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->w:I

    .line 145
    invoke-virtual {v14, v1}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    .line 146
    invoke-virtual {v0, v1}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    const/4 v10, 0x1

    .line 147
    invoke-virtual {v8, v0, v6, v7, v10}, Lr/d;->a(Lr/d;IIZ)Z

    goto :goto_352

    .line 148
    :cond_335
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i:I

    const/4 v6, -0x1

    if-eq v0, v6, :cond_352

    .line 149
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/e;

    if-eqz v0, :cond_352

    .line 150
    iget v6, v15, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v7, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->w:I

    .line 151
    invoke-virtual {v14, v1}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    .line 152
    invoke-virtual {v0, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    const/4 v10, 0x1

    .line 153
    invoke-virtual {v8, v0, v6, v7, v10}, Lr/d;->a(Lr/d;IIZ)Z

    .line 154
    :cond_352
    :goto_352
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j:I

    const/4 v6, -0x1

    if-eq v0, v6, :cond_370

    .line 155
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/e;

    if-eqz v0, :cond_38d

    .line 156
    iget v6, v15, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v7, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->y:I

    .line 157
    invoke-virtual {v14, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    .line 158
    invoke-virtual {v0, v1}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    const/4 v10, 0x1

    .line 159
    invoke-virtual {v8, v0, v6, v7, v10}, Lr/d;->a(Lr/d;IIZ)Z

    goto :goto_38d

    .line 160
    :cond_370
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k:I

    const/4 v6, -0x1

    if-eq v0, v6, :cond_38d

    .line 161
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/e;

    if-eqz v0, :cond_38d

    .line 162
    iget v6, v15, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v7, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->y:I

    .line 163
    invoke-virtual {v14, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    .line 164
    invoke-virtual {v0, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    const/4 v10, 0x1

    .line 165
    invoke-virtual {v8, v0, v6, v7, v10}, Lr/d;->a(Lr/d;IIZ)Z

    .line 166
    :cond_38d
    :goto_38d
    iget v6, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l:I

    const/4 v7, -0x1

    if-eq v6, v7, :cond_3a2

    .line 167
    sget-object v8, Lr/d$a;->h:Lr/d$a;

    move-object/from16 v0, p0

    move-object v10, v1

    move-object v1, v14

    move-object v11, v2

    move-object v2, v15

    move-object v12, v4

    move v4, v6

    move-object v6, v5

    move-object v5, v8

    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->q(Lr/e;Landroidx/constraintlayout/widget/ConstraintLayout$a;Landroid/util/SparseArray;ILr/d$a;)V

    goto :goto_3bf

    :cond_3a2
    move-object v10, v1

    move-object v11, v2

    move-object v12, v4

    move-object v6, v5

    .line 168
    iget v4, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m:I

    if-eq v4, v7, :cond_3b3

    move-object/from16 v0, p0

    move-object v1, v14

    move-object v2, v15

    move-object v5, v10

    .line 169
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->q(Lr/e;Landroidx/constraintlayout/widget/ConstraintLayout$a;Landroid/util/SparseArray;ILr/d$a;)V

    goto :goto_3bf

    .line 170
    :cond_3b3
    iget v4, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n:I

    if-eq v4, v7, :cond_3bf

    move-object/from16 v0, p0

    move-object v1, v14

    move-object v2, v15

    move-object v5, v11

    .line 171
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->q(Lr/e;Landroidx/constraintlayout/widget/ConstraintLayout$a;Landroid/util/SparseArray;ILr/d$a;)V

    :cond_3bf
    :goto_3bf
    const/4 v0, 0x0

    cmpl-float v1, v9, v0

    if-ltz v1, :cond_3c6

    .line 172
    iput v9, v14, Lr/e;->e0:F

    .line 173
    :cond_3c6
    iget v1, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->E:F

    cmpl-float v2, v1, v0

    if-ltz v2, :cond_3ce

    .line 174
    iput v1, v14, Lr/e;->f0:F

    :cond_3ce
    :goto_3ce
    if-eqz v20, :cond_3df

    .line 175
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->S:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_3d9

    iget v2, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->T:I

    if-eq v2, v1, :cond_3df

    .line 176
    :cond_3d9
    iget v1, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->T:I

    .line 177
    iput v0, v14, Lr/e;->Z:I

    .line 178
    iput v1, v14, Lr/e;->a0:I

    .line 179
    :cond_3df
    iget-boolean v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Z:Z

    const/4 v1, -0x2

    const/4 v2, 0x3

    if-nez v0, :cond_413

    .line 180
    iget v0, v15, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    const/4 v3, -0x1

    if-ne v0, v3, :cond_40a

    .line 181
    iget-boolean v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->V:Z

    if-eqz v0, :cond_3f4

    .line 182
    iget-object v0, v14, Lr/e;->T:[I

    const/4 v3, 0x0

    aput v2, v0, v3

    goto :goto_3f9

    :cond_3f4
    const/4 v3, 0x0

    .line 183
    iget-object v0, v14, Lr/e;->T:[I

    aput v16, v0, v3

    .line 184
    :goto_3f9
    invoke-virtual {v14, v12}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    iget v4, v15, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v4, v0, Lr/d;->g:I

    .line 185
    invoke-virtual {v14, v6}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    iget v4, v15, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iput v4, v0, Lr/d;->g:I

    goto :goto_427

    :cond_40a
    const/4 v3, 0x0

    .line 186
    iget-object v0, v14, Lr/e;->T:[I

    aput v2, v0, v3

    .line 187
    invoke-virtual {v14, v3}, Lr/e;->N(I)V

    goto :goto_427

    :cond_413
    const/4 v3, 0x0

    .line 188
    iget-object v0, v14, Lr/e;->T:[I

    const/4 v4, 0x1

    aput v4, v0, v3

    .line 189
    iget v0, v15, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    invoke-virtual {v14, v0}, Lr/e;->N(I)V

    .line 190
    iget v0, v15, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    if-ne v0, v1, :cond_427

    .line 191
    iget-object v0, v14, Lr/e;->T:[I

    const/4 v4, 0x2

    aput v4, v0, v3

    .line 192
    :cond_427
    :goto_427
    iget-boolean v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a0:Z

    if-nez v0, :cond_45a

    .line 193
    iget v0, v15, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    const/4 v3, -0x1

    if-ne v0, v3, :cond_450

    .line 194
    iget-boolean v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->W:Z

    if-eqz v0, :cond_43a

    .line 195
    iget-object v0, v14, Lr/e;->T:[I

    const/4 v4, 0x1

    aput v2, v0, v4

    goto :goto_43f

    :cond_43a
    const/4 v4, 0x1

    .line 196
    iget-object v0, v14, Lr/e;->T:[I

    aput v16, v0, v4

    .line 197
    :goto_43f
    invoke-virtual {v14, v10}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    iget v1, v15, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iput v1, v0, Lr/d;->g:I

    .line 198
    invoke-virtual {v14, v11}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    iget v1, v15, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iput v1, v0, Lr/d;->g:I

    goto :goto_46e

    :cond_450
    const/4 v4, 0x1

    .line 199
    iget-object v0, v14, Lr/e;->T:[I

    aput v2, v0, v4

    const/4 v0, 0x0

    .line 200
    invoke-virtual {v14, v0}, Lr/e;->I(I)V

    goto :goto_46e

    :cond_45a
    const/4 v3, -0x1

    const/4 v4, 0x1

    .line 201
    iget-object v0, v14, Lr/e;->T:[I

    aput v4, v0, v4

    .line 202
    iget v0, v15, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    invoke-virtual {v14, v0}, Lr/e;->I(I)V

    .line 203
    iget v0, v15, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    if-ne v0, v1, :cond_46e

    .line 204
    iget-object v0, v14, Lr/e;->T:[I

    const/4 v1, 0x2

    aput v1, v0, v4

    .line 205
    :cond_46e
    :goto_46e
    iget-object v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->F:Ljava/lang/String;

    if-eqz v0, :cond_506

    .line 206
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_47a

    goto/16 :goto_506

    .line 207
    :cond_47a
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v4, 0x2c

    .line 208
    invoke-virtual {v0, v4}, Ljava/lang/String;->indexOf(I)I

    move-result v4

    if-lez v4, :cond_4a8

    add-int/lit8 v5, v1, -0x1

    if-ge v4, v5, :cond_4a8

    const/4 v5, 0x0

    .line 209
    invoke-virtual {v0, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    const-string v5, "W"

    .line 210
    invoke-virtual {v6, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_499

    const/4 v5, 0x0

    goto :goto_4a4

    :cond_499
    const-string v5, "H"

    .line 211
    invoke-virtual {v6, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_4a3

    const/4 v5, 0x1

    goto :goto_4a4

    :cond_4a3
    move v5, v3

    :goto_4a4
    add-int/lit8 v4, v4, 0x1

    move v10, v5

    goto :goto_4aa

    :cond_4a8
    move v10, v3

    const/4 v4, 0x0

    :goto_4aa
    const/16 v5, 0x3a

    .line 212
    invoke-virtual {v0, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-ltz v5, :cond_4ec

    add-int/lit8 v1, v1, -0x1

    if-ge v5, v1, :cond_4ec

    .line 213
    invoke-virtual {v0, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v5, v5, 0x1

    .line 214
    invoke-virtual {v0, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    .line 215
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_4fb

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_4fb

    .line 216
    :try_start_4cc
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v1

    .line 217
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v0

    const/4 v4, 0x0

    cmpl-float v5, v1, v4

    if-lez v5, :cond_4fb

    cmpl-float v5, v0, v4

    if-lez v5, :cond_4fb

    const/4 v4, 0x1

    if-ne v10, v4, :cond_4e6

    div-float/2addr v0, v1

    .line 218
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    goto :goto_4fc

    :cond_4e6
    div-float/2addr v1, v0

    .line 219
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v0
    :try_end_4eb
    .catch Ljava/lang/NumberFormatException; {:try_start_4cc .. :try_end_4eb} :catch_4fb

    goto :goto_4fc

    .line 220
    :cond_4ec
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    .line 221
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_4fb

    .line 222
    :try_start_4f6
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v0
    :try_end_4fa
    .catch Ljava/lang/NumberFormatException; {:try_start_4f6 .. :try_end_4fa} :catch_4fb

    goto :goto_4fc

    :catch_4fb
    :cond_4fb
    const/4 v0, 0x0

    :goto_4fc
    const/4 v1, 0x0

    cmpl-float v4, v0, v1

    if-lez v4, :cond_509

    .line 223
    iput v0, v14, Lr/e;->X:F

    .line 224
    iput v10, v14, Lr/e;->Y:I

    goto :goto_509

    :cond_506
    :goto_506
    const/4 v1, 0x0

    .line 225
    iput v1, v14, Lr/e;->X:F

    .line 226
    :cond_509
    :goto_509
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->G:F

    .line 227
    iget-object v1, v14, Lr/e;->l0:[F

    const/4 v4, 0x0

    aput v0, v1, v4

    .line 228
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->H:F

    const/4 v5, 0x1

    .line 229
    aput v0, v1, v5

    .line 230
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->I:I

    .line 231
    iput v0, v14, Lr/e;->j0:I

    .line 232
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->J:I

    .line 233
    iput v0, v14, Lr/e;->k0:I

    .line 234
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Y:I

    if-ltz v0, :cond_525

    if-gt v0, v2, :cond_525

    .line 235
    iput v0, v14, Lr/e;->p:I

    .line 236
    :cond_525
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    iget v1, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->M:I

    iget v2, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->O:I

    iget v6, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Q:F

    .line 237
    iput v0, v14, Lr/e;->q:I

    .line 238
    iput v1, v14, Lr/e;->t:I

    const v1, 0x7fffffff

    if-ne v2, v1, :cond_537

    move v2, v4

    .line 239
    :cond_537
    iput v2, v14, Lr/e;->u:I

    .line 240
    iput v6, v14, Lr/e;->v:F

    const/4 v2, 0x0

    cmpl-float v7, v6, v2

    const/high16 v2, 0x3f800000    # 1.0f

    if-lez v7, :cond_54b

    cmpg-float v6, v6, v2

    if-gez v6, :cond_54b

    if-nez v0, :cond_54b

    const/4 v0, 0x2

    .line 241
    iput v0, v14, Lr/e;->q:I

    .line 242
    :cond_54b
    iget v0, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    iget v6, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->N:I

    iget v7, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->P:I

    iget v8, v15, Landroidx/constraintlayout/widget/ConstraintLayout$a;->R:F

    .line 243
    iput v0, v14, Lr/e;->r:I

    .line 244
    iput v6, v14, Lr/e;->w:I

    if-ne v7, v1, :cond_55a

    move v7, v4

    .line 245
    :cond_55a
    iput v7, v14, Lr/e;->x:I

    .line 246
    iput v8, v14, Lr/e;->y:F

    const/4 v1, 0x0

    cmpl-float v1, v8, v1

    if-lez v1, :cond_56d

    cmpg-float v1, v8, v2

    if-gez v1, :cond_56d

    if-nez v0, :cond_56d

    const/4 v0, 0x2

    .line 247
    iput v0, v14, Lr/e;->r:I

    goto :goto_56e

    :cond_56d
    const/4 v0, 0x2

    :goto_56e
    add-int/lit8 v7, v19, 0x1

    move-object/from16 v6, p0

    move v13, v0

    move v12, v3

    move v8, v5

    move/from16 v11, v17

    move/from16 v9, v18

    move/from16 v10, v20

    goto/16 :goto_1dc

    :cond_57d
    move/from16 v18, v9

    return v18
.end method

.method public requestLayout()V
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->k:Z

    .line 2
    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setConstraintSet(Landroidx/constraintlayout/widget/b;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->m:Landroidx/constraintlayout/widget/b;

    return-void
.end method

.method public setId(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    .line 2
    invoke-super {p0, p1}, Landroid/view/View;->setId(I)V

    .line 3
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->d:Landroid/util/SparseArray;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getId()I

    move-result v0

    invoke-virtual {p1, v0, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void
.end method

.method public setMaxHeight(I)V
    .registers 3

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    if-ne p1, v0, :cond_5

    return-void

    .line 2
    :cond_5
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMaxWidth(I)V
    .registers 3

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    if-ne p1, v0, :cond_5

    return-void

    .line 2
    :cond_5
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->i:I

    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMinHeight(I)V
    .registers 3

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    if-ne p1, v0, :cond_5

    return-void

    .line 2
    :cond_5
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:I

    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setMinWidth(I)V
    .registers 3

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    if-ne p1, v0, :cond_5

    return-void

    .line 2
    :cond_5
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->g:I

    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    return-void
.end method

.method public setOnConstraintsChanged(Lu/c;)V
    .registers 2

    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->n:Lu/b;

    if-eqz p1, :cond_7

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    return-void
.end method

.method public setOptimizationLevel(I)V
    .registers 3

    .line 1
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    .line 2
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->f:Lr/f;

    .line 3
    iput p1, v0, Lr/f;->D0:I

    const/16 p1, 0x200

    .line 4
    invoke-virtual {v0, p1}, Lr/f;->a0(I)Z

    move-result p1

    sput-boolean p1, Lp/d;->p:Z

    return-void
.end method

.method public shouldDelayChildPressedState()Z
    .registers 2

    const/4 v0, 0x0

    return v0
.end method

###### Class androidx.constraintlayout.widget.ConstraintLayout.a (androidx.constraintlayout.widget.ConstraintLayout$a)
.class public Landroidx/constraintlayout/widget/ConstraintLayout$a;
.super Landroid/view/ViewGroup$MarginLayoutParams;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/ConstraintLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/widget/ConstraintLayout$a$a;
    }
.end annotation


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public D:F

.field public E:F

.field public F:Ljava/lang/String;

.field public G:F

.field public H:F

.field public I:I

.field public J:I

.field public K:I

.field public L:I

.field public M:I

.field public N:I

.field public O:I

.field public P:I

.field public Q:F

.field public R:F

.field public S:I

.field public T:I

.field public U:I

.field public V:Z

.field public W:Z

.field public X:Ljava/lang/String;

.field public Y:I

.field public Z:Z

.field public a:I

.field public a0:Z

.field public b:I

.field public b0:Z

.field public c:F

.field public c0:Z

.field public d:I

.field public d0:Z

.field public e:I

.field public e0:Z

.field public f:I

.field public f0:I

.field public g:I

.field public g0:I

.field public h:I

.field public h0:I

.field public i:I

.field public i0:I

.field public j:I

.field public j0:I

.field public k:I

.field public k0:I

.field public l:I

.field public l0:F

.field public m:I

.field public m0:I

.field public n:I

.field public n0:I

.field public o:I

.field public o0:F

.field public p:I

.field public p0:Lr/e;

.field public q:F

.field public r:I

.field public s:I

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public x:I

.field public y:I

.field public z:I


# direct methods
.method public constructor <init>(II)V
    .registers 7

    .line 155
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    const/4 p1, -0x1

    .line 156
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:I

    .line 157
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b:I

    const/high16 p2, -0x40800000    # -1.0f

    .line 158
    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c:F

    .line 159
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d:I

    .line 160
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e:I

    .line 161
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f:I

    .line 162
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g:I

    .line 163
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h:I

    .line 164
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i:I

    .line 165
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j:I

    .line 166
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k:I

    .line 167
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l:I

    .line 168
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m:I

    .line 169
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n:I

    .line 170
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o:I

    const/4 v0, 0x0

    .line 171
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p:I

    const/4 v1, 0x0

    .line 172
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->q:F

    .line 173
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    .line 174
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    .line 175
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    .line 176
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    const/high16 v1, -0x80000000

    .line 177
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->v:I

    .line 178
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->w:I

    .line 179
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->x:I

    .line 180
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->y:I

    .line 181
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->z:I

    .line 182
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->A:I

    .line 183
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->B:I

    .line 184
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->C:I

    const/high16 v2, 0x3f000000    # 0.5f

    .line 185
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->D:F

    .line 186
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->E:F

    const/4 v3, 0x0

    .line 187
    iput-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->F:Ljava/lang/String;

    .line 188
    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->G:F

    .line 189
    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->H:F

    .line 190
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->I:I

    .line 191
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->J:I

    .line 192
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    .line 193
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    .line 194
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->M:I

    .line 195
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->N:I

    .line 196
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->O:I

    .line 197
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->P:I

    const/high16 p2, 0x3f800000    # 1.0f

    .line 198
    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Q:F

    .line 199
    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->R:F

    .line 200
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->S:I

    .line 201
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->T:I

    .line 202
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->U:I

    .line 203
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->V:Z

    .line 204
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->W:Z

    .line 205
    iput-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->X:Ljava/lang/String;

    .line 206
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Y:I

    const/4 p2, 0x1

    .line 207
    iput-boolean p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Z:Z

    .line 208
    iput-boolean p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a0:Z

    .line 209
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b0:Z

    .line 210
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    .line 211
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d0:Z

    .line 212
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e0:Z

    .line 213
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f0:I

    .line 214
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g0:I

    .line 215
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h0:I

    .line 216
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i0:I

    .line 217
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j0:I

    .line 218
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k0:I

    .line 219
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l0:F

    .line 220
    new-instance p1, Lr/e;

    invoke-direct {p1}, Lr/e;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 13

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:I

    .line 3
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b:I

    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c:F

    .line 5
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d:I

    .line 6
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e:I

    .line 7
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f:I

    .line 8
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g:I

    .line 9
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h:I

    .line 10
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i:I

    .line 11
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j:I

    .line 12
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k:I

    .line 13
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l:I

    .line 14
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m:I

    .line 15
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n:I

    .line 16
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o:I

    const/4 v2, 0x0

    .line 17
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p:I

    const/4 v3, 0x0

    .line 18
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->q:F

    .line 19
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    .line 20
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    .line 21
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    .line 22
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    const/high16 v4, -0x80000000

    .line 23
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->v:I

    .line 24
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->w:I

    .line 25
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->x:I

    .line 26
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->y:I

    .line 27
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->z:I

    .line 28
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->A:I

    .line 29
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->B:I

    .line 30
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->C:I

    const/high16 v5, 0x3f000000    # 0.5f

    .line 31
    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->D:F

    .line 32
    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->E:F

    const/4 v6, 0x0

    .line 33
    iput-object v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->F:Ljava/lang/String;

    .line 34
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->G:F

    .line 35
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->H:F

    .line 36
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->I:I

    .line 37
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->J:I

    .line 38
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    .line 39
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    .line 40
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->M:I

    .line 41
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->N:I

    .line 42
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->O:I

    .line 43
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->P:I

    const/high16 v1, 0x3f800000    # 1.0f

    .line 44
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Q:F

    .line 45
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->R:F

    .line 46
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->S:I

    .line 47
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->T:I

    .line 48
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->U:I

    .line 49
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->V:Z

    .line 50
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->W:Z

    .line 51
    iput-object v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->X:Ljava/lang/String;

    .line 52
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Y:I

    const/4 v1, 0x1

    .line 53
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Z:Z

    .line 54
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a0:Z

    .line 55
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b0:Z

    .line 56
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    .line 57
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d0:Z

    .line 58
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e0:Z

    .line 59
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f0:I

    .line 60
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g0:I

    .line 61
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h0:I

    .line 62
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i0:I

    .line 63
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j0:I

    .line 64
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k0:I

    .line 65
    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l0:F

    .line 66
    new-instance v4, Lr/e;

    invoke-direct {v4}, Lr/e;-><init>()V

    iput-object v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    .line 67
    sget-object v4, Lu/e;->b:[I

    invoke-virtual {p1, p2, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 68
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    move v4, v2

    :goto_a2
    if-ge v4, p2, :cond_386

    .line 69
    invoke-virtual {p1, v4}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v5

    .line 70
    sget-object v6, Landroidx/constraintlayout/widget/ConstraintLayout$a$a;->a:Landroid/util/SparseIntArray;

    invoke-virtual {v6, v5}, Landroid/util/SparseIntArray;->get(I)I

    move-result v6

    const-string v7, "ConstraintLayout"

    const/4 v8, 0x2

    const/4 v9, -0x2

    packed-switch v6, :pswitch_data_38e

    packed-switch v6, :pswitch_data_3de

    packed-switch v6, :pswitch_data_3fa

    goto/16 :goto_382

    .line 71
    :pswitch_bd
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->R:F

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->R:F

    .line 72
    iput v8, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    goto/16 :goto_382

    .line 73
    :pswitch_cd
    :try_start_cd
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->P:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->P:I
    :try_end_d5
    .catch Ljava/lang/Exception; {:try_start_cd .. :try_end_d5} :catch_d7

    goto/16 :goto_382

    .line 74
    :catch_d7
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->P:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    if-ne v5, v9, :cond_382

    .line 75
    iput v9, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->P:I

    goto/16 :goto_382

    .line 76
    :pswitch_e3
    :try_start_e3
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->N:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->N:I
    :try_end_eb
    .catch Ljava/lang/Exception; {:try_start_e3 .. :try_end_eb} :catch_ed

    goto/16 :goto_382

    .line 77
    :catch_ed
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->N:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    if-ne v5, v9, :cond_382

    .line 78
    iput v9, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->N:I

    goto/16 :goto_382

    .line 79
    :pswitch_f9
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Q:F

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Q:F

    .line 80
    iput v8, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    goto/16 :goto_382

    .line 81
    :pswitch_109
    :try_start_109
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->O:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->O:I
    :try_end_111
    .catch Ljava/lang/Exception; {:try_start_109 .. :try_end_111} :catch_113

    goto/16 :goto_382

    .line 82
    :catch_113
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->O:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    if-ne v5, v9, :cond_382

    .line 83
    iput v9, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->O:I

    goto/16 :goto_382

    .line 84
    :pswitch_11f
    :try_start_11f
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->M:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->M:I
    :try_end_127
    .catch Ljava/lang/Exception; {:try_start_11f .. :try_end_127} :catch_129

    goto/16 :goto_382

    .line 85
    :catch_129
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->M:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    if-ne v5, v9, :cond_382

    .line 86
    iput v9, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->M:I

    goto/16 :goto_382

    .line 87
    :pswitch_135
    invoke-virtual {p1, v5, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    if-ne v5, v1, :cond_382

    const-string v5, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead."

    .line 88
    invoke-static {v7, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_382

    .line 89
    :pswitch_144
    invoke-virtual {p1, v5, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    if-ne v5, v1, :cond_382

    const-string v5, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead."

    .line 90
    invoke-static {v7, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_382

    .line 91
    :pswitch_153
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->E:F

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->E:F

    goto/16 :goto_382

    .line 92
    :pswitch_15d
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->D:F

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->D:F

    goto/16 :goto_382

    .line 93
    :pswitch_167
    iget-boolean v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->W:Z

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v5

    iput-boolean v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->W:Z

    goto/16 :goto_382

    .line 94
    :pswitch_171
    iget-boolean v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->V:Z

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v5

    iput-boolean v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->V:Z

    goto/16 :goto_382

    .line 95
    :pswitch_17b
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->A:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->A:I

    goto/16 :goto_382

    .line 96
    :pswitch_185
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->z:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->z:I

    goto/16 :goto_382

    .line 97
    :pswitch_18f
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->y:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->y:I

    goto/16 :goto_382

    .line 98
    :pswitch_199
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->x:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->x:I

    goto/16 :goto_382

    .line 99
    :pswitch_1a3
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->w:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->w:I

    goto/16 :goto_382

    .line 100
    :pswitch_1ad
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->v:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->v:I

    goto/16 :goto_382

    .line 101
    :pswitch_1b7
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    if-ne v6, v0, :cond_382

    .line 102
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    goto/16 :goto_382

    .line 103
    :pswitch_1c9
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    if-ne v6, v0, :cond_382

    .line 104
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    goto/16 :goto_382

    .line 105
    :pswitch_1db
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    if-ne v6, v0, :cond_382

    .line 106
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    goto/16 :goto_382

    .line 107
    :pswitch_1ed
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    if-ne v6, v0, :cond_382

    .line 108
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    goto/16 :goto_382

    .line 109
    :pswitch_1ff
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l:I

    if-ne v6, v0, :cond_382

    .line 110
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l:I

    goto/16 :goto_382

    .line 111
    :pswitch_211
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k:I

    if-ne v6, v0, :cond_382

    .line 112
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k:I

    goto/16 :goto_382

    .line 113
    :pswitch_223
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j:I

    if-ne v6, v0, :cond_382

    .line 114
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j:I

    goto/16 :goto_382

    .line 115
    :pswitch_235
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i:I

    if-ne v6, v0, :cond_382

    .line 116
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i:I

    goto/16 :goto_382

    .line 117
    :pswitch_247
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h:I

    if-ne v6, v0, :cond_382

    .line 118
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h:I

    goto/16 :goto_382

    .line 119
    :pswitch_259
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g:I

    if-ne v6, v0, :cond_382

    .line 120
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g:I

    goto/16 :goto_382

    .line 121
    :pswitch_26b
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f:I

    if-ne v6, v0, :cond_382

    .line 122
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f:I

    goto/16 :goto_382

    .line 123
    :pswitch_27d
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e:I

    if-ne v6, v0, :cond_382

    .line 124
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e:I

    goto/16 :goto_382

    .line 125
    :pswitch_28f
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d:I

    if-ne v6, v0, :cond_382

    .line 126
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d:I

    goto/16 :goto_382

    .line 127
    :pswitch_2a1
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c:F

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c:F

    goto/16 :goto_382

    .line 128
    :pswitch_2ab
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b:I

    goto/16 :goto_382

    .line 129
    :pswitch_2b5
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:I

    goto/16 :goto_382

    .line 130
    :pswitch_2bf
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->q:F

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    const/high16 v6, 0x43b40000    # 360.0f

    rem-float/2addr v5, v6

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->q:F

    cmpg-float v7, v5, v3

    if-gez v7, :cond_382

    sub-float v5, v6, v5

    rem-float/2addr v5, v6

    .line 131
    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->q:F

    goto/16 :goto_382

    .line 132
    :pswitch_2d5
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p:I

    goto/16 :goto_382

    .line 133
    :pswitch_2df
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o:I

    if-ne v6, v0, :cond_382

    .line 134
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o:I

    goto/16 :goto_382

    .line 135
    :pswitch_2f1
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->U:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->U:I

    goto/16 :goto_382

    .line 136
    :pswitch_2fb
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->B:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->B:I

    goto/16 :goto_382

    .line 137
    :pswitch_305
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->C:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->C:I

    goto/16 :goto_382

    .line 138
    :pswitch_30f
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n:I

    if-ne v6, v0, :cond_382

    .line 139
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n:I

    goto :goto_382

    .line 140
    :pswitch_320
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m:I

    if-ne v6, v0, :cond_382

    .line 141
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m:I

    goto :goto_382

    .line 142
    :pswitch_331
    invoke-virtual {p1, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->X:Ljava/lang/String;

    goto :goto_382

    .line 143
    :pswitch_338
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->T:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->T:I

    goto :goto_382

    .line 144
    :pswitch_341
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->S:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->S:I

    goto :goto_382

    .line 145
    :pswitch_34a
    invoke-virtual {p1, v5, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->J:I

    goto :goto_382

    .line 146
    :pswitch_351
    invoke-virtual {p1, v5, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->I:I

    goto :goto_382

    .line 147
    :pswitch_358
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->H:F

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->H:F

    goto :goto_382

    .line 148
    :pswitch_361
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->G:F

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->G:F

    goto :goto_382

    .line 149
    :pswitch_36a
    invoke-virtual {p1, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {p0, v5}, Landroidx/constraintlayout/widget/b;->h(Landroidx/constraintlayout/widget/ConstraintLayout$a;Ljava/lang/String;)V

    goto :goto_382

    .line 150
    :pswitch_372
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Y:I

    invoke-virtual {p1, v5, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v5

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Y:I

    goto :goto_382

    .line 151
    :pswitch_37b
    invoke-static {p0, p1, v5, v1}, Landroidx/constraintlayout/widget/b;->g(Ljava/lang/Object;Landroid/content/res/TypedArray;II)V

    goto :goto_382

    .line 152
    :pswitch_37f
    invoke-static {p0, p1, v5, v2}, Landroidx/constraintlayout/widget/b;->g(Ljava/lang/Object;Landroid/content/res/TypedArray;II)V

    :cond_382
    :goto_382
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_a2

    .line 153
    :cond_386
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 154
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a()V

    return-void

    nop

    :pswitch_data_38e
    .packed-switch 0x1
        :pswitch_2f1
        :pswitch_2df
        :pswitch_2d5
        :pswitch_2bf
        :pswitch_2b5
        :pswitch_2ab
        :pswitch_2a1
        :pswitch_28f
        :pswitch_27d
        :pswitch_26b
        :pswitch_259
        :pswitch_247
        :pswitch_235
        :pswitch_223
        :pswitch_211
        :pswitch_1ff
        :pswitch_1ed
        :pswitch_1db
        :pswitch_1c9
        :pswitch_1b7
        :pswitch_1ad
        :pswitch_1a3
        :pswitch_199
        :pswitch_18f
        :pswitch_185
        :pswitch_17b
        :pswitch_171
        :pswitch_167
        :pswitch_15d
        :pswitch_153
        :pswitch_144
        :pswitch_135
        :pswitch_11f
        :pswitch_109
        :pswitch_f9
        :pswitch_e3
        :pswitch_cd
        :pswitch_bd
    .end packed-switch

    :pswitch_data_3de
    .packed-switch 0x2c
        :pswitch_36a
        :pswitch_361
        :pswitch_358
        :pswitch_351
        :pswitch_34a
        :pswitch_341
        :pswitch_338
        :pswitch_331
        :pswitch_320
        :pswitch_30f
        :pswitch_305
        :pswitch_2fb
    .end packed-switch

    :pswitch_data_3fa
    .packed-switch 0x40
        :pswitch_37f
        :pswitch_37b
        :pswitch_372
    .end packed-switch
.end method

.method public constructor <init>(Landroid/view/ViewGroup$LayoutParams;)V
    .registers 7

    .line 221
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, -0x1

    .line 222
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:I

    .line 223
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b:I

    const/high16 v0, -0x40800000    # -1.0f

    .line 224
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c:F

    .line 225
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d:I

    .line 226
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e:I

    .line 227
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f:I

    .line 228
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g:I

    .line 229
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h:I

    .line 230
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i:I

    .line 231
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j:I

    .line 232
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k:I

    .line 233
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l:I

    .line 234
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m:I

    .line 235
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n:I

    .line 236
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o:I

    const/4 v1, 0x0

    .line 237
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p:I

    const/4 v2, 0x0

    .line 238
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->q:F

    .line 239
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    .line 240
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    .line 241
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    .line 242
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    const/high16 v2, -0x80000000

    .line 243
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->v:I

    .line 244
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->w:I

    .line 245
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->x:I

    .line 246
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->y:I

    .line 247
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->z:I

    .line 248
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->A:I

    .line 249
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->B:I

    .line 250
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->C:I

    const/high16 v3, 0x3f000000    # 0.5f

    .line 251
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->D:F

    .line 252
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->E:F

    const/4 v4, 0x0

    .line 253
    iput-object v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->F:Ljava/lang/String;

    .line 254
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->G:F

    .line 255
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->H:F

    .line 256
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->I:I

    .line 257
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->J:I

    .line 258
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    .line 259
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    .line 260
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->M:I

    .line 261
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->N:I

    .line 262
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->O:I

    .line 263
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->P:I

    const/high16 v0, 0x3f800000    # 1.0f

    .line 264
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Q:F

    .line 265
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->R:F

    .line 266
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->S:I

    .line 267
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->T:I

    .line 268
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->U:I

    .line 269
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->V:Z

    .line 270
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->W:Z

    .line 271
    iput-object v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->X:Ljava/lang/String;

    .line 272
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Y:I

    const/4 v0, 0x1

    .line 273
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Z:Z

    .line 274
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a0:Z

    .line 275
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b0:Z

    .line 276
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    .line 277
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d0:Z

    .line 278
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e0:Z

    .line 279
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f0:I

    .line 280
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g0:I

    .line 281
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h0:I

    .line 282
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i0:I

    .line 283
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j0:I

    .line 284
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k0:I

    .line 285
    iput v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l0:F

    .line 286
    new-instance p1, Lr/e;

    invoke-direct {p1}, Lr/e;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    return-void
.end method


# virtual methods
.method public a()V
    .registers 7

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Z:Z

    .line 3
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a0:Z

    .line 4
    iget v2, p0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    const/4 v3, -0x2

    if-ne v2, v3, :cond_19

    iget-boolean v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->V:Z

    if-eqz v4, :cond_19

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Z:Z

    .line 6
    iget v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    if-nez v4, :cond_19

    .line 7
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    .line 8
    :cond_19
    iget v4, p0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    if-ne v4, v3, :cond_29

    iget-boolean v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->W:Z

    if-eqz v5, :cond_29

    .line 9
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a0:Z

    .line 10
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    if-nez v5, :cond_29

    .line 11
    iput v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    :cond_29
    const/4 v5, -0x1

    if-eqz v2, :cond_2e

    if-ne v2, v5, :cond_3a

    .line 12
    :cond_2e
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Z:Z

    if-nez v2, :cond_3a

    .line 13
    iget v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->K:I

    if-ne v2, v1, :cond_3a

    .line 14
    iput v3, p0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 15
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->V:Z

    :cond_3a
    if-eqz v4, :cond_3e

    if-ne v4, v5, :cond_4a

    .line 16
    :cond_3e
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a0:Z

    if-nez v4, :cond_4a

    .line 17
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->L:I

    if-ne v0, v1, :cond_4a

    .line 18
    iput v3, p0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 19
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->W:Z

    .line 20
    :cond_4a
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c:F

    const/high16 v2, -0x40800000    # -1.0f

    cmpl-float v0, v0, v2

    if-nez v0, :cond_5a

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:I

    if-ne v0, v5, :cond_5a

    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b:I

    if-eq v0, v5, :cond_76

    .line 21
    :cond_5a
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    .line 22
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->Z:Z

    .line 23
    iput-boolean v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a0:Z

    .line 24
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    instance-of v0, v0, Lr/g;

    if-nez v0, :cond_6d

    .line 25
    new-instance v0, Lr/g;

    invoke-direct {v0}, Lr/g;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    .line 26
    :cond_6d
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->p0:Lr/e;

    check-cast v0, Lr/g;

    iget v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->U:I

    invoke-virtual {v0, v1}, Lr/g;->R(I)V

    :cond_76
    return-void
.end method

.method public resolveLayoutDirection(I)V
    .registers 12
    .annotation build Landroid/annotation/TargetApi;
        value = 0x11
    .end annotation

    .line 1
    iget v0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 2
    iget v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 3
    invoke-super {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;->resolveLayoutDirection(I)V

    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup$MarginLayoutParams;->getLayoutDirection()I

    move-result p1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v3, p1, :cond_11

    move p1, v3

    goto :goto_12

    :cond_11
    move p1, v2

    :goto_12
    const/4 v4, -0x1

    .line 5
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h0:I

    .line 6
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i0:I

    .line 7
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f0:I

    .line 8
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g0:I

    .line 9
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j0:I

    .line 10
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k0:I

    .line 11
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->v:I

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j0:I

    .line 12
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->x:I

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k0:I

    .line 13
    iget v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->D:F

    iput v5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l0:F

    .line 14
    iget v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:I

    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m0:I

    .line 15
    iget v7, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b:I

    iput v7, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n0:I

    .line 16
    iget v8, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c:F

    iput v8, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o0:F

    const/high16 v9, -0x80000000

    if-eqz p1, :cond_94

    .line 17
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    if-eq p1, v4, :cond_43

    .line 18
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h0:I

    :goto_41
    move v2, v3

    goto :goto_4a

    .line 19
    :cond_43
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    if-eq p1, v4, :cond_4a

    .line 20
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i0:I

    goto :goto_41

    .line 21
    :cond_4a
    :goto_4a
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    if-eq p1, v4, :cond_51

    .line 22
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g0:I

    move v2, v3

    .line 23
    :cond_51
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    if-eq p1, v4, :cond_58

    .line 24
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f0:I

    move v2, v3

    .line 25
    :cond_58
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->z:I

    if-eq p1, v9, :cond_5e

    .line 26
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k0:I

    .line 27
    :cond_5e
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->A:I

    if-eq p1, v9, :cond_64

    .line 28
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j0:I

    :cond_64
    const/high16 p1, 0x3f800000    # 1.0f

    if-eqz v2, :cond_6c

    sub-float v2, p1, v5

    .line 29
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->l0:F

    .line 30
    :cond_6c
    iget-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->c0:Z

    if-eqz v2, :cond_b8

    iget v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->U:I

    if-ne v2, v3, :cond_b8

    const/high16 v2, -0x40800000    # -1.0f

    cmpl-float v3, v8, v2

    if-eqz v3, :cond_82

    sub-float/2addr p1, v8

    .line 31
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o0:F

    .line 32
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m0:I

    .line 33
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n0:I

    goto :goto_b8

    :cond_82
    if-eq v6, v4, :cond_8b

    .line 34
    iput v6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n0:I

    .line 35
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m0:I

    .line 36
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o0:F

    goto :goto_b8

    :cond_8b
    if-eq v7, v4, :cond_b8

    .line 37
    iput v7, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->m0:I

    .line 38
    iput v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->n0:I

    .line 39
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->o0:F

    goto :goto_b8

    .line 40
    :cond_94
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    if-eq p1, v4, :cond_9a

    .line 41
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g0:I

    .line 42
    :cond_9a
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    if-eq p1, v4, :cond_a0

    .line 43
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f0:I

    .line 44
    :cond_a0
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    if-eq p1, v4, :cond_a6

    .line 45
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h0:I

    .line 46
    :cond_a6
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    if-eq p1, v4, :cond_ac

    .line 47
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i0:I

    .line 48
    :cond_ac
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->z:I

    if-eq p1, v9, :cond_b2

    .line 49
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->j0:I

    .line 50
    :cond_b2
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->A:I

    if-eq p1, v9, :cond_b8

    .line 51
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->k0:I

    .line 52
    :cond_b8
    :goto_b8
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->t:I

    if-ne p1, v4, :cond_102

    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->u:I

    if-ne p1, v4, :cond_102

    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->s:I

    if-ne p1, v4, :cond_102

    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->r:I

    if-ne p1, v4, :cond_102

    .line 53
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f:I

    if-eq p1, v4, :cond_d7

    .line 54
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->h0:I

    .line 55
    iget p1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-gtz p1, :cond_e5

    if-lez v1, :cond_e5

    .line 56
    iput v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    goto :goto_e5

    .line 57
    :cond_d7
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g:I

    if-eq p1, v4, :cond_e5

    .line 58
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->i0:I

    .line 59
    iget p1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-gtz p1, :cond_e5

    if-lez v1, :cond_e5

    .line 60
    iput v1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 61
    :cond_e5
    :goto_e5
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->d:I

    if-eq p1, v4, :cond_f4

    .line 62
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->f0:I

    .line 63
    iget p1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-gtz p1, :cond_102

    if-lez v0, :cond_102

    .line 64
    iput v0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    goto :goto_102

    .line 65
    :cond_f4
    iget p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->e:I

    if-eq p1, v4, :cond_102

    .line 66
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$a;->g0:I

    .line 67
    iget p1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-gtz p1, :cond_102

    if-lez v0, :cond_102

    .line 68
    iput v0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    :cond_102
    :goto_102
    return-void
.end method

###### Class androidx.constraintlayout.widget.ConstraintLayout.a.C0010a (androidx.constraintlayout.widget.ConstraintLayout$a$a)
.class public Landroidx/constraintlayout/widget/ConstraintLayout$a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/ConstraintLayout$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final a:Landroid/util/SparseIntArray;


# direct methods
.method public static constructor <clinit>()V
    .registers 5

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    sput-object v0, Landroidx/constraintlayout/widget/ConstraintLayout$a$a;->a:Landroid/util/SparseIntArray;

    const/16 v1, 0x61

    const/16 v2, 0x40

    .line 2
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x4a

    const/16 v3, 0x41

    .line 3
    invoke-virtual {v0, v1, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x53

    const/16 v4, 0x8

    .line 4
    invoke-virtual {v0, v1, v4}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x54

    const/16 v4, 0x9

    .line 5
    invoke-virtual {v0, v1, v4}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x56

    const/16 v4, 0xa

    .line 6
    invoke-virtual {v0, v1, v4}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x57

    const/16 v4, 0xb

    .line 7
    invoke-virtual {v0, v1, v4}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x5d

    const/16 v4, 0xc

    .line 8
    invoke-virtual {v0, v1, v4}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x5c

    const/16 v4, 0xd

    .line 9
    invoke-virtual {v0, v1, v4}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0xe

    .line 10
    invoke-virtual {v0, v2, v1}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x3f

    const/16 v2, 0xf

    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x3b

    const/16 v2, 0x10

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x3d

    const/16 v2, 0x34

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x3c

    const/16 v2, 0x35

    .line 14
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->append(II)V

    const/4 v1, 0x2

    .line 15
    invoke-virtual {v0, v3, v1}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x43

    const/4 v2, 0x3

    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v1, 0x42

    const/4 v2, 0x4

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x66

    const/16 v3, 0x31

    .line 18
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x67

    const/16 v3, 0x32

    .line 19
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x47

    const/4 v3, 0x5

    .line 20
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x48

    const/4 v3, 0x6

    .line 21
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x49

    const/4 v3, 0x7

    .line 22
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 23
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x58

    const/16 v3, 0x11

    .line 24
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x59

    const/16 v3, 0x12

    .line 25
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x46

    const/16 v3, 0x13

    .line 26
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x45

    const/16 v3, 0x14

    .line 27
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x6b

    const/16 v3, 0x15

    .line 28
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x6e

    const/16 v3, 0x16

    .line 29
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x6c

    const/16 v3, 0x17

    .line 30
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x69

    const/16 v3, 0x18

    .line 31
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x6d

    const/16 v3, 0x19

    .line 32
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x6a

    const/16 v3, 0x1a

    .line 33
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x68

    const/16 v3, 0x37

    .line 34
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x6f

    const/16 v3, 0x36

    .line 35
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x4f

    const/16 v3, 0x1d

    .line 36
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x5e

    const/16 v3, 0x1e

    .line 37
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x44

    const/16 v3, 0x2c

    .line 38
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x51

    const/16 v3, 0x2d

    .line 39
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x60

    const/16 v3, 0x2e

    .line 40
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x50

    const/16 v3, 0x2f

    .line 41
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x5f

    const/16 v3, 0x30

    .line 42
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x39

    const/16 v3, 0x1b

    .line 43
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x38

    const/16 v3, 0x1c

    .line 44
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x62

    const/16 v3, 0x1f

    .line 45
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x4b

    const/16 v3, 0x20

    .line 46
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x64

    const/16 v3, 0x21

    .line 47
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x63

    const/16 v3, 0x22

    .line 48
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x65

    const/16 v3, 0x23

    .line 49
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x4d

    const/16 v3, 0x24

    .line 50
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x4c

    const/16 v3, 0x25

    .line 51
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x4e

    const/16 v3, 0x26

    .line 52
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x52

    const/16 v3, 0x27

    .line 53
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x5b

    const/16 v3, 0x28

    .line 54
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x55

    const/16 v3, 0x29

    .line 55
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x3e

    const/16 v3, 0x2a

    .line 56
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x3a

    const/16 v3, 0x2b

    .line 57
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x5a

    const/16 v3, 0x33

    .line 58
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseIntArray;->append(II)V

    const/16 v2, 0x71

    .line 59
    invoke-virtual {v0, v2, v1}, Landroid/util/SparseIntArray;->append(II)V

    return-void
.end method

###### Class androidx.constraintlayout.widget.ConstraintLayout.b (androidx.constraintlayout.widget.ConstraintLayout$b)
.class public Landroidx/constraintlayout/widget/ConstraintLayout$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/ConstraintLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public final synthetic h:Landroidx/constraintlayout/widget/ConstraintLayout;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .registers 3

    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    return-void
.end method


# virtual methods
.method public final a(III)Z
    .registers 7

    const/4 v0, 0x1

    if-ne p1, p2, :cond_4

    return v0

    .line 1
    :cond_4
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v1

    .line 2
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 3
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result p1

    .line 4
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    const/high16 v2, 0x40000000    # 2.0f

    if-ne p1, v2, :cond_20

    const/high16 p1, -0x80000000

    if-eq v1, p1, :cond_1d

    if-nez v1, :cond_20

    :cond_1d
    if-ne p3, p2, :cond_20

    return v0

    :cond_20
    const/4 p1, 0x0

    return p1
.end method

.method public final b(Lr/e;Ls/b$a;)V
    .registers 20
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongCall"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    if-nez v1, :cond_9

    return-void

    .line 1
    :cond_9
    iget v3, v1, Lr/e;->h0:I

    const/16 v4, 0x8

    const/4 v5, 0x0

    if-ne v3, v4, :cond_1b

    .line 2
    iget-boolean v3, v1, Lr/e;->E:Z

    if-nez v3, :cond_1b

    .line 3
    iput v5, v2, Ls/b$a;->e:I

    .line 4
    iput v5, v2, Ls/b$a;->f:I

    .line 5
    iput v5, v2, Ls/b$a;->g:I

    return-void

    .line 6
    :cond_1b
    iget-object v3, v1, Lr/e;->U:Lr/e;

    if-nez v3, :cond_20

    return-void

    .line 7
    :cond_20
    iget v3, v2, Ls/b$a;->a:I

    .line 8
    iget v4, v2, Ls/b$a;->b:I

    .line 9
    iget v6, v2, Ls/b$a;->c:I

    .line 10
    iget v7, v2, Ls/b$a;->d:I

    .line 11
    iget v8, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b:I

    iget v9, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->c:I

    add-int/2addr v8, v9

    .line 12
    iget v9, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->d:I

    .line 13
    iget-object v10, v1, Lr/e;->g0:Ljava/lang/Object;

    .line 14
    check-cast v10, Landroid/view/View;

    .line 15
    invoke-static {v3}, Lp/g;->a(I)I

    move-result v11

    const/4 v12, 0x2

    const/4 v13, 0x3

    const/4 v14, -0x1

    const/4 v15, 0x1

    if-eqz v11, :cond_b1

    if-eq v11, v15, :cond_a7

    if-eq v11, v12, :cond_5d

    if-eq v11, v13, :cond_45

    goto/16 :goto_b7

    .line 16
    :cond_45
    iget v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f:I

    .line 17
    iget-object v11, v1, Lr/e;->I:Lr/d;

    if-eqz v11, :cond_4f

    .line 18
    iget v11, v11, Lr/d;->g:I

    add-int/2addr v11, v5

    goto :goto_50

    :cond_4f
    move v11, v5

    .line 19
    :goto_50
    iget-object v5, v1, Lr/e;->K:Lr/d;

    if-eqz v5, :cond_57

    .line 20
    iget v5, v5, Lr/d;->g:I

    add-int/2addr v11, v5

    :cond_57
    add-int/2addr v9, v11

    .line 21
    invoke-static {v6, v9, v14}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v5

    goto :goto_b7

    .line 22
    :cond_5d
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f:I

    const/4 v6, -0x2

    invoke-static {v5, v9, v6}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v5

    .line 23
    iget v6, v1, Lr/e;->q:I

    if-ne v6, v15, :cond_6a

    move v6, v15

    goto :goto_6b

    :cond_6a
    const/4 v6, 0x0

    .line 24
    :goto_6b
    iget v9, v2, Ls/b$a;->j:I

    if-eq v9, v15, :cond_75

    if-ne v9, v12, :cond_72

    goto :goto_75

    :cond_72
    const/high16 v11, 0x40000000    # 2.0f

    goto :goto_b7

    .line 25
    :cond_75
    :goto_75
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    move-result v9

    invoke-virtual/range {p1 .. p1}, Lr/e;->l()I

    move-result v11

    if-ne v9, v11, :cond_81

    move v9, v15

    goto :goto_82

    :cond_81
    const/4 v9, 0x0

    .line 26
    :goto_82
    iget v11, v2, Ls/b$a;->j:I

    if-eq v11, v12, :cond_99

    if-eqz v6, :cond_99

    if-eqz v6, :cond_8c

    if-nez v9, :cond_99

    :cond_8c
    instance-of v6, v10, Landroidx/constraintlayout/widget/d;

    if-nez v6, :cond_99

    .line 27
    invoke-virtual/range {p1 .. p1}, Lr/e;->A()Z

    move-result v6

    if-eqz v6, :cond_97

    goto :goto_99

    :cond_97
    const/4 v6, 0x0

    goto :goto_9a

    :cond_99
    :goto_99
    move v6, v15

    :goto_9a
    if-eqz v6, :cond_72

    .line 28
    invoke-virtual/range {p1 .. p1}, Lr/e;->r()I

    move-result v5

    const/high16 v11, 0x40000000    # 2.0f

    invoke-static {v5, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v5

    goto :goto_b7

    :cond_a7
    const/high16 v11, 0x40000000    # 2.0f

    .line 29
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->f:I

    const/4 v6, -0x2

    invoke-static {v5, v9, v6}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v5

    goto :goto_b7

    :cond_b1
    const/high16 v11, 0x40000000    # 2.0f

    .line 30
    invoke-static {v6, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v5

    .line 31
    :goto_b7
    invoke-static {v4}, Lp/g;->a(I)I

    move-result v6

    if-eqz v6, :cond_137

    if-eq v6, v15, :cond_12d

    if-eq v6, v12, :cond_e3

    if-eq v6, v13, :cond_c6

    const/4 v9, 0x0

    goto/16 :goto_13e

    .line 32
    :cond_c6
    iget v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g:I

    .line 33
    iget-object v7, v1, Lr/e;->I:Lr/d;

    if-eqz v7, :cond_d3

    .line 34
    iget-object v7, v1, Lr/e;->J:Lr/d;

    iget v7, v7, Lr/d;->g:I

    const/4 v9, 0x0

    add-int/2addr v7, v9

    goto :goto_d4

    :cond_d3
    const/4 v7, 0x0

    .line 35
    :goto_d4
    iget-object v9, v1, Lr/e;->K:Lr/d;

    if-eqz v9, :cond_dd

    .line 36
    iget-object v9, v1, Lr/e;->L:Lr/d;

    iget v9, v9, Lr/d;->g:I

    add-int/2addr v7, v9

    :cond_dd
    add-int/2addr v8, v7

    .line 37
    invoke-static {v6, v8, v14}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v6

    goto :goto_13d

    .line 38
    :cond_e3
    iget v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g:I

    const/4 v7, -0x2

    invoke-static {v6, v8, v7}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v6

    .line 39
    iget v7, v1, Lr/e;->r:I

    if-ne v7, v15, :cond_f0

    move v7, v15

    goto :goto_f1

    :cond_f0
    const/4 v7, 0x0

    .line 40
    :goto_f1
    iget v8, v2, Ls/b$a;->j:I

    if-eq v8, v15, :cond_fb

    if-ne v8, v12, :cond_f8

    goto :goto_fb

    :cond_f8
    const/high16 v9, 0x40000000    # 2.0f

    goto :goto_13d

    .line 41
    :cond_fb
    :goto_fb
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    move-result v8

    invoke-virtual/range {p1 .. p1}, Lr/e;->r()I

    move-result v9

    if-ne v8, v9, :cond_107

    move v8, v15

    goto :goto_108

    :cond_107
    const/4 v8, 0x0

    .line 42
    :goto_108
    iget v9, v2, Ls/b$a;->j:I

    if-eq v9, v12, :cond_11f

    if-eqz v7, :cond_11f

    if-eqz v7, :cond_112

    if-nez v8, :cond_11f

    :cond_112
    instance-of v7, v10, Landroidx/constraintlayout/widget/d;

    if-nez v7, :cond_11f

    .line 43
    invoke-virtual/range {p1 .. p1}, Lr/e;->B()Z

    move-result v7

    if-eqz v7, :cond_11d

    goto :goto_11f

    :cond_11d
    const/4 v7, 0x0

    goto :goto_120

    :cond_11f
    :goto_11f
    move v7, v15

    :goto_120
    if-eqz v7, :cond_f8

    .line 44
    invoke-virtual/range {p1 .. p1}, Lr/e;->l()I

    move-result v6

    const/high16 v9, 0x40000000    # 2.0f

    invoke-static {v6, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v6

    goto :goto_13d

    :cond_12d
    const/high16 v9, 0x40000000    # 2.0f

    .line 45
    iget v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->g:I

    const/4 v7, -0x2

    invoke-static {v6, v8, v7}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v6

    goto :goto_13d

    :cond_137
    const/high16 v9, 0x40000000    # 2.0f

    .line 46
    invoke-static {v7, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v6

    :goto_13d
    move v9, v6

    .line 47
    :goto_13e
    iget-object v6, v1, Lr/e;->U:Lr/e;

    .line 48
    check-cast v6, Lr/f;

    if-eqz v6, :cond_1b4

    .line 49
    iget-object v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 50
    iget v7, v7, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    const/16 v8, 0x100

    .line 51
    invoke-static {v7, v8}, Lr/j;->b(II)Z

    move-result v7

    if-eqz v7, :cond_1b4

    .line 52
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    move-result v7

    invoke-virtual/range {p1 .. p1}, Lr/e;->r()I

    move-result v8

    if-ne v7, v8, :cond_1b4

    .line 53
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    move-result v7

    invoke-virtual {v6}, Lr/e;->r()I

    move-result v8

    if-ge v7, v8, :cond_1b4

    .line 54
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    move-result v7

    invoke-virtual/range {p1 .. p1}, Lr/e;->l()I

    move-result v8

    if-ne v7, v8, :cond_1b4

    .line 55
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    move-result v7

    invoke-virtual {v6}, Lr/e;->l()I

    move-result v6

    if-ge v7, v6, :cond_1b4

    .line 56
    invoke-virtual {v10}, Landroid/view/View;->getBaseline()I

    move-result v6

    .line 57
    iget v7, v1, Lr/e;->b0:I

    if-ne v6, v7, :cond_1b4

    .line 58
    invoke-virtual/range {p1 .. p1}, Lr/e;->z()Z

    move-result v6

    if-nez v6, :cond_1b4

    .line 59
    iget v6, v1, Lr/e;->G:I

    .line 60
    invoke-virtual/range {p1 .. p1}, Lr/e;->r()I

    move-result v7

    invoke-virtual {v0, v6, v5, v7}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a(III)Z

    move-result v6

    if-eqz v6, :cond_1a0

    .line 61
    iget v6, v1, Lr/e;->H:I

    .line 62
    invoke-virtual/range {p1 .. p1}, Lr/e;->l()I

    move-result v7

    invoke-virtual {v0, v6, v9, v7}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a(III)Z

    move-result v6

    if-eqz v6, :cond_1a0

    move v6, v15

    goto :goto_1a1

    :cond_1a0
    const/4 v6, 0x0

    :goto_1a1
    if-eqz v6, :cond_1b4

    .line 63
    invoke-virtual/range {p1 .. p1}, Lr/e;->r()I

    move-result v3

    iput v3, v2, Ls/b$a;->e:I

    .line 64
    invoke-virtual/range {p1 .. p1}, Lr/e;->l()I

    move-result v3

    iput v3, v2, Ls/b$a;->f:I

    .line 65
    iget v1, v1, Lr/e;->b0:I

    .line 66
    iput v1, v2, Ls/b$a;->g:I

    return-void

    :cond_1b4
    if-ne v3, v13, :cond_1b8

    move v6, v15

    goto :goto_1b9

    :cond_1b8
    const/4 v6, 0x0

    :goto_1b9
    if-ne v4, v13, :cond_1bd

    move v7, v15

    goto :goto_1be

    :cond_1bd
    const/4 v7, 0x0

    :goto_1be
    const/4 v8, 0x4

    if-eq v4, v8, :cond_1c6

    if-ne v4, v15, :cond_1c4

    goto :goto_1c6

    :cond_1c4
    const/4 v4, 0x0

    goto :goto_1c7

    :cond_1c6
    :goto_1c6
    move v4, v15

    :goto_1c7
    if-eq v3, v8, :cond_1ce

    if-ne v3, v15, :cond_1cc

    goto :goto_1ce

    :cond_1cc
    const/4 v3, 0x0

    goto :goto_1cf

    :cond_1ce
    :goto_1ce
    move v3, v15

    :goto_1cf
    const/4 v8, 0x0

    if-eqz v6, :cond_1da

    .line 67
    iget v11, v1, Lr/e;->X:F

    cmpl-float v11, v11, v8

    if-lez v11, :cond_1da

    move v11, v15

    goto :goto_1db

    :cond_1da
    const/4 v11, 0x0

    :goto_1db
    if-eqz v7, :cond_1e5

    .line 68
    iget v13, v1, Lr/e;->X:F

    cmpl-float v8, v13, v8

    if-lez v8, :cond_1e5

    move v8, v15

    goto :goto_1e6

    :cond_1e5
    const/4 v8, 0x0

    :goto_1e6
    if-nez v10, :cond_1e9

    return-void

    .line 69
    :cond_1e9
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v13

    check-cast v13, Landroidx/constraintlayout/widget/ConstraintLayout$a;

    .line 70
    iget v14, v2, Ls/b$a;->j:I

    if-eq v14, v15, :cond_209

    if-eq v14, v12, :cond_209

    if-eqz v6, :cond_209

    iget v6, v1, Lr/e;->q:I

    if-nez v6, :cond_209

    if-eqz v7, :cond_209

    iget v6, v1, Lr/e;->r:I

    if-eqz v6, :cond_202

    goto :goto_209

    :cond_202
    const/4 v0, -0x1

    const/4 v4, 0x0

    const/4 v9, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    goto/16 :goto_2af

    .line 71
    :cond_209
    :goto_209
    instance-of v6, v10, Lu/g;

    if-eqz v6, :cond_218

    instance-of v6, v1, Lr/k;

    if-eqz v6, :cond_218

    .line 72
    move-object v6, v1

    check-cast v6, Lr/k;

    .line 73
    move-object v6, v10

    check-cast v6, Lu/g;

    goto :goto_21b

    .line 74
    :cond_218
    invoke-virtual {v10, v5, v9}, Landroid/view/View;->measure(II)V

    .line 75
    :goto_21b
    iput v5, v1, Lr/e;->G:I

    .line 76
    iput v9, v1, Lr/e;->H:I

    const/4 v6, 0x0

    .line 77
    iput-boolean v6, v1, Lr/e;->g:Z

    .line 78
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    move-result v6

    .line 79
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    move-result v7

    .line 80
    invoke-virtual {v10}, Landroid/view/View;->getBaseline()I

    move-result v12

    .line 81
    iget v14, v1, Lr/e;->t:I

    if-lez v14, :cond_237

    .line 82
    invoke-static {v14, v6}, Ljava/lang/Math;->max(II)I

    move-result v14

    goto :goto_238

    :cond_237
    move v14, v6

    .line 83
    :goto_238
    iget v15, v1, Lr/e;->u:I

    if-lez v15, :cond_240

    .line 84
    invoke-static {v15, v14}, Ljava/lang/Math;->min(II)I

    move-result v14

    .line 85
    :cond_240
    iget v15, v1, Lr/e;->w:I

    if-lez v15, :cond_24b

    .line 86
    invoke-static {v15, v7}, Ljava/lang/Math;->max(II)I

    move-result v15

    move/from16 v16, v5

    goto :goto_24e

    :cond_24b
    move/from16 v16, v5

    move v15, v7

    .line 87
    :goto_24e
    iget v5, v1, Lr/e;->x:I

    if-lez v5, :cond_256

    .line 88
    invoke-static {v5, v15}, Ljava/lang/Math;->min(II)I

    move-result v15

    .line 89
    :cond_256
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 90
    iget v5, v5, Landroidx/constraintlayout/widget/ConstraintLayout;->l:I

    const/4 v0, 0x1

    .line 91
    invoke-static {v5, v0}, Lr/j;->b(II)Z

    move-result v5

    if-nez v5, :cond_27a

    const/high16 v0, 0x3f000000    # 0.5f

    if-eqz v11, :cond_26f

    if-eqz v4, :cond_26f

    .line 92
    iget v3, v1, Lr/e;->X:F

    int-to-float v4, v15

    mul-float/2addr v4, v3

    add-float/2addr v4, v0

    float-to-int v0, v4

    move v14, v0

    goto :goto_27a

    :cond_26f
    if-eqz v8, :cond_27a

    if-eqz v3, :cond_27a

    .line 93
    iget v3, v1, Lr/e;->X:F

    int-to-float v4, v14

    div-float/2addr v4, v3

    add-float/2addr v4, v0

    float-to-int v0, v4

    move v15, v0

    :cond_27a
    :goto_27a
    if-ne v6, v14, :cond_283

    if-eq v7, v15, :cond_27f

    goto :goto_283

    :cond_27f
    move v4, v12

    const/4 v0, -0x1

    const/4 v9, 0x0

    goto :goto_2af

    :cond_283
    :goto_283
    if-eq v6, v14, :cond_28c

    const/high16 v0, 0x40000000    # 2.0f

    .line 94
    invoke-static {v14, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v5

    goto :goto_290

    :cond_28c
    const/high16 v0, 0x40000000    # 2.0f

    move/from16 v5, v16

    :goto_290
    if-eq v7, v15, :cond_296

    .line 95
    invoke-static {v15, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v9

    .line 96
    :cond_296
    invoke-virtual {v10, v5, v9}, Landroid/view/View;->measure(II)V

    .line 97
    iput v5, v1, Lr/e;->G:I

    .line 98
    iput v9, v1, Lr/e;->H:I

    const/4 v9, 0x0

    .line 99
    iput-boolean v9, v1, Lr/e;->g:Z

    .line 100
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    .line 101
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    move-result v3

    .line 102
    invoke-virtual {v10}, Landroid/view/View;->getBaseline()I

    move-result v4

    move v14, v0

    move v15, v3

    const/4 v0, -0x1

    :goto_2af
    if-eq v4, v0, :cond_2b3

    const/4 v0, 0x1

    goto :goto_2b4

    :cond_2b3
    move v0, v9

    .line 103
    :goto_2b4
    iget v3, v2, Ls/b$a;->c:I

    if-ne v14, v3, :cond_2bf

    iget v3, v2, Ls/b$a;->d:I

    if-eq v15, v3, :cond_2bd

    goto :goto_2bf

    :cond_2bd
    move v5, v9

    goto :goto_2c0

    :cond_2bf
    :goto_2bf
    const/4 v5, 0x1

    :goto_2c0
    iput-boolean v5, v2, Ls/b$a;->i:Z

    .line 104
    iget-boolean v3, v13, Landroidx/constraintlayout/widget/ConstraintLayout$a;->b0:Z

    if-eqz v3, :cond_2c7

    const/4 v0, 0x1

    :cond_2c7
    if-eqz v0, :cond_2d3

    const/4 v3, -0x1

    if-eq v4, v3, :cond_2d3

    .line 105
    iget v1, v1, Lr/e;->b0:I

    if-eq v1, v4, :cond_2d3

    const/4 v1, 0x1

    .line 106
    iput-boolean v1, v2, Ls/b$a;->i:Z

    .line 107
    :cond_2d3
    iput v14, v2, Ls/b$a;->e:I

    .line 108
    iput v15, v2, Ls/b$a;->f:I

    .line 109
    iput-boolean v0, v2, Ls/b$a;->h:Z

    .line 110
    iput v4, v2, Ls/b$a;->g:I

    return-void
.end method
