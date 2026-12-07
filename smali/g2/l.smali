###### Class g2.l (g2.l)
.class public Lg2/l;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg2/l$c;,
        Lg2/l$d;,
        Lg2/l$e;,
        Lg2/l$a;,
        Lg2/l$b;,
        Lg2/l$f;
    }
.end annotation


# instance fields
.field public a:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public b:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public c:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public d:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public e:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public f:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lg2/l$e;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lg2/l$f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lg2/l;->g:Ljava/util/List;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lg2/l;->h:Ljava/util/List;

    const/4 v0, 0x0

    const/high16 v1, 0x43870000    # 270.0f

    .line 4
    invoke-virtual {p0, v0, v0, v1, v0}, Lg2/l;->e(FFFF)V

    return-void
.end method


# virtual methods
.method public a(FFFFFF)V
    .registers 11

    .line 1
    new-instance v0, Lg2/l$c;

    invoke-direct {v0, p1, p2, p3, p4}, Lg2/l$c;-><init>(FFFF)V

    .line 2
    iput p5, v0, Lg2/l$c;->f:F

    .line 3
    iput p6, v0, Lg2/l$c;->g:F

    .line 4
    iget-object v1, p0, Lg2/l;->g:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v1, Lg2/l$a;

    invoke-direct {v1, v0}, Lg2/l$a;-><init>(Lg2/l$c;)V

    add-float v0, p5, p6

    const/4 v2, 0x0

    cmpg-float p6, p6, v2

    if-gez p6, :cond_1c

    const/4 p6, 0x1

    goto :goto_1d

    :cond_1c
    const/4 p6, 0x0

    :goto_1d
    const/high16 v2, 0x43b40000    # 360.0f

    const/high16 v3, 0x43340000    # 180.0f

    if-eqz p6, :cond_25

    add-float/2addr p5, v3

    rem-float/2addr p5, v2

    :cond_25
    if-eqz p6, :cond_2a

    add-float/2addr v3, v0

    rem-float/2addr v3, v2

    goto :goto_2b

    :cond_2a
    move v3, v0

    .line 6
    :goto_2b
    invoke-virtual {p0, p5}, Lg2/l;->b(F)V

    .line 7
    iget-object p5, p0, Lg2/l;->h:Ljava/util/List;

    invoke-interface {p5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    iput v3, p0, Lg2/l;->e:F

    add-float p5, p1, p3

    const/high16 p6, 0x3f000000    # 0.5f

    mul-float/2addr p5, p6

    sub-float/2addr p3, p1

    const/high16 p1, 0x40000000    # 2.0f

    div-float/2addr p3, p1

    float-to-double v0, v0

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    move-result-wide v2

    double-to-float v2, v2

    mul-float/2addr p3, v2

    add-float/2addr p3, p5

    .line 10
    iput p3, p0, Lg2/l;->c:F

    add-float p3, p2, p4

    mul-float/2addr p3, p6

    sub-float/2addr p4, p2

    div-float/2addr p4, p1

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Math;->sin(D)D

    move-result-wide p1

    double-to-float p1, p1

    mul-float/2addr p4, p1

    add-float/2addr p4, p3

    .line 12
    iput p4, p0, Lg2/l;->d:F

    return-void
.end method

.method public final b(F)V
    .registers 6

    .line 1
    iget v0, p0, Lg2/l;->e:F

    cmpl-float v1, v0, p1

    if-nez v1, :cond_7

    return-void

    :cond_7
    sub-float v0, p1, v0

    const/high16 v1, 0x43b40000    # 360.0f

    add-float/2addr v0, v1

    rem-float/2addr v0, v1

    const/high16 v1, 0x43340000    # 180.0f

    cmpl-float v1, v0, v1

    if-lez v1, :cond_14

    return-void

    .line 2
    :cond_14
    new-instance v1, Lg2/l$c;

    .line 3
    iget v2, p0, Lg2/l;->c:F

    .line 4
    iget v3, p0, Lg2/l;->d:F

    .line 5
    invoke-direct {v1, v2, v3, v2, v3}, Lg2/l$c;-><init>(FFFF)V

    .line 6
    iget v2, p0, Lg2/l;->e:F

    .line 7
    iput v2, v1, Lg2/l$c;->f:F

    .line 8
    iput v0, v1, Lg2/l$c;->g:F

    .line 9
    iget-object v0, p0, Lg2/l;->h:Ljava/util/List;

    new-instance v2, Lg2/l$a;

    invoke-direct {v2, v1}, Lg2/l$a;-><init>(Lg2/l$c;)V

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    iput p1, p0, Lg2/l;->e:F

    return-void
.end method

.method public c(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
    .registers 6

    .line 1
    iget-object v0, p0, Lg2/l;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_7
    if-ge v1, v0, :cond_17

    .line 2
    iget-object v2, p0, Lg2/l;->g:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg2/l$e;

    .line 3
    invoke-virtual {v2, p1, p2}, Lg2/l$e;->a(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_7

    :cond_17
    return-void
.end method

.method public d(FF)V
    .registers 7

    .line 1
    new-instance v0, Lg2/l$d;

    invoke-direct {v0}, Lg2/l$d;-><init>()V

    .line 2
    iput p1, v0, Lg2/l$d;->b:F

    .line 3
    iput p2, v0, Lg2/l$d;->c:F

    .line 4
    iget-object v1, p0, Lg2/l;->g:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v1, Lg2/l$b;

    .line 6
    iget v2, p0, Lg2/l;->c:F

    .line 7
    iget v3, p0, Lg2/l;->d:F

    .line 8
    invoke-direct {v1, v0, v2, v3}, Lg2/l$b;-><init>(Lg2/l$d;FF)V

    .line 9
    invoke-virtual {v1}, Lg2/l$b;->b()F

    move-result v0

    const/high16 v2, 0x43870000    # 270.0f

    add-float/2addr v0, v2

    .line 10
    invoke-virtual {v1}, Lg2/l$b;->b()F

    move-result v3

    add-float/2addr v3, v2

    .line 11
    invoke-virtual {p0, v0}, Lg2/l;->b(F)V

    .line 12
    iget-object v0, p0, Lg2/l;->h:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    iput v3, p0, Lg2/l;->e:F

    .line 14
    iput p1, p0, Lg2/l;->c:F

    .line 15
    iput p2, p0, Lg2/l;->d:F

    return-void
.end method

.method public e(FFFF)V
    .registers 5

    .line 1
    iput p1, p0, Lg2/l;->a:F

    .line 2
    iput p2, p0, Lg2/l;->b:F

    .line 3
    iput p1, p0, Lg2/l;->c:F

    .line 4
    iput p2, p0, Lg2/l;->d:F

    .line 5
    iput p3, p0, Lg2/l;->e:F

    add-float/2addr p3, p4

    const/high16 p1, 0x43b40000    # 360.0f

    rem-float/2addr p3, p1

    .line 6
    iput p3, p0, Lg2/l;->f:F

    .line 7
    iget-object p1, p0, Lg2/l;->g:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 8
    iget-object p1, p0, Lg2/l;->h:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    return-void
.end method

###### Class g2.l.a (g2.l$a)
.class public Lg2/l$a;
.super Lg2/l$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final b:Lg2/l$c;


# direct methods
.method public constructor <init>(Lg2/l$c;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Lg2/l$f;-><init>()V

    .line 2
    iput-object p1, p0, Lg2/l$a;->b:Lg2/l$c;

    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Matrix;Lf2/a;ILandroid/graphics/Canvas;)V
    .registers 26

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v7, p4

    .line 1
    iget-object v3, v0, Lg2/l$a;->b:Lg2/l$c;

    .line 2
    iget v4, v3, Lg2/l$c;->f:F

    .line 3
    iget v5, v3, Lg2/l$c;->g:F

    .line 4
    new-instance v3, Landroid/graphics/RectF;

    iget-object v6, v0, Lg2/l$a;->b:Lg2/l$c;

    .line 5
    iget v8, v6, Lg2/l$c;->b:F

    .line 6
    iget v9, v6, Lg2/l$c;->c:F

    .line 7
    iget v10, v6, Lg2/l$c;->d:F

    .line 8
    iget v6, v6, Lg2/l$c;->e:F

    .line 9
    invoke-direct {v3, v8, v9, v10, v6}, Landroid/graphics/RectF;-><init>(FFFF)V

    const/4 v6, 0x0

    cmpg-float v8, v5, v6

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-gez v8, :cond_26

    move v8, v9

    goto :goto_27

    :cond_26
    move v8, v10

    .line 10
    :goto_27
    iget-object v11, v1, Lf2/a;->g:Landroid/graphics/Path;

    const/4 v12, 0x3

    const/4 v13, 0x2

    if-eqz v8, :cond_3e

    .line 11
    sget-object v14, Lf2/a;->k:[I

    aput v10, v14, v10

    .line 12
    iget v10, v1, Lf2/a;->f:I

    aput v10, v14, v9

    .line 13
    iget v10, v1, Lf2/a;->e:I

    aput v10, v14, v13

    .line 14
    iget v10, v1, Lf2/a;->d:I

    aput v10, v14, v12

    goto :goto_67

    .line 15
    :cond_3e
    invoke-virtual {v11}, Landroid/graphics/Path;->rewind()V

    .line 16
    invoke-virtual {v3}, Landroid/graphics/RectF;->centerX()F

    move-result v14

    invoke-virtual {v3}, Landroid/graphics/RectF;->centerY()F

    move-result v15

    invoke-virtual {v11, v14, v15}, Landroid/graphics/Path;->moveTo(FF)V

    .line 17
    invoke-virtual {v11, v3, v4, v5}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    .line 18
    invoke-virtual {v11}, Landroid/graphics/Path;->close()V

    neg-int v14, v2

    int-to-float v14, v14

    .line 19
    invoke-virtual {v3, v14, v14}, Landroid/graphics/RectF;->inset(FF)V

    .line 20
    sget-object v14, Lf2/a;->k:[I

    aput v10, v14, v10

    .line 21
    iget v10, v1, Lf2/a;->d:I

    aput v10, v14, v9

    .line 22
    iget v10, v1, Lf2/a;->e:I

    aput v10, v14, v13

    .line 23
    iget v10, v1, Lf2/a;->f:I

    aput v10, v14, v12

    .line 24
    :goto_67
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    move-result v10

    const/high16 v12, 0x40000000    # 2.0f

    div-float v17, v10, v12

    cmpg-float v6, v17, v6

    if-gtz v6, :cond_74

    goto :goto_cc

    :cond_74
    int-to-float v2, v2

    div-float v2, v2, v17

    const/high16 v6, 0x3f800000    # 1.0f

    sub-float v2, v6, v2

    sub-float v10, v6, v2

    div-float/2addr v10, v12

    add-float/2addr v10, v2

    .line 25
    sget-object v19, Lf2/a;->l:[F

    aput v2, v19, v9

    .line 26
    aput v10, v19, v13

    .line 27
    new-instance v2, Landroid/graphics/RadialGradient;

    .line 28
    invoke-virtual {v3}, Landroid/graphics/RectF;->centerX()F

    move-result v15

    .line 29
    invoke-virtual {v3}, Landroid/graphics/RectF;->centerY()F

    move-result v16

    sget-object v18, Lf2/a;->k:[I

    sget-object v20, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object v14, v2

    invoke-direct/range {v14 .. v20}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 30
    iget-object v9, v1, Lf2/a;->b:Landroid/graphics/Paint;

    invoke-virtual {v9, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 31
    invoke-virtual/range {p4 .. p4}, Landroid/graphics/Canvas;->save()I

    move-object/from16 v2, p1

    .line 32
    invoke-virtual {v7, v2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 33
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    move-result v2

    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    move-result v9

    div-float/2addr v2, v9

    invoke-virtual {v7, v6, v2}, Landroid/graphics/Canvas;->scale(FF)V

    if-nez v8, :cond_bc

    .line 34
    sget-object v2, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    invoke-virtual {v7, v11, v2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    .line 35
    iget-object v2, v1, Lf2/a;->h:Landroid/graphics/Paint;

    invoke-virtual {v7, v11, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_bc
    const/4 v6, 0x1

    .line 36
    iget-object v8, v1, Lf2/a;->b:Landroid/graphics/Paint;

    move-object/from16 v1, p4

    move-object v2, v3

    move v3, v4

    move v4, v5

    move v5, v6

    move-object v6, v8

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 37
    invoke-virtual/range {p4 .. p4}, Landroid/graphics/Canvas;->restore()V

    :goto_cc
    return-void
.end method

###### Class g2.l.b (g2.l$b)
.class public Lg2/l$b;
.super Lg2/l$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final b:Lg2/l$d;

.field public final c:F

.field public final d:F


# direct methods
.method public constructor <init>(Lg2/l$d;FF)V
    .registers 4

    .line 1
    invoke-direct {p0}, Lg2/l$f;-><init>()V

    .line 2
    iput-object p1, p0, Lg2/l$b;->b:Lg2/l$d;

    .line 3
    iput p2, p0, Lg2/l$b;->c:F

    .line 4
    iput p3, p0, Lg2/l$b;->d:F

    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Matrix;Lf2/a;ILandroid/graphics/Canvas;)V
    .registers 16

    .line 1
    iget-object v0, p0, Lg2/l$b;->b:Lg2/l$d;

    .line 2
    iget v1, v0, Lg2/l$d;->c:F

    .line 3
    iget v2, p0, Lg2/l$b;->d:F

    sub-float/2addr v1, v2

    .line 4
    iget v0, v0, Lg2/l$d;->b:F

    .line 5
    iget v2, p0, Lg2/l$b;->c:F

    sub-float/2addr v0, v2

    .line 6
    new-instance v2, Landroid/graphics/RectF;

    float-to-double v3, v1

    float-to-double v0, v0

    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v0

    double-to-float v0, v0

    const/4 v1, 0x0

    invoke-direct {v2, v1, v1, v0, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 7
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0, p1}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 8
    iget p1, p0, Lg2/l$b;->c:F

    iget v3, p0, Lg2/l$b;->d:F

    invoke-virtual {v0, p1, v3}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 9
    invoke-virtual {p0}, Lg2/l$b;->b()F

    move-result p1

    invoke-virtual {v0, p1}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 10
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iget p1, v2, Landroid/graphics/RectF;->bottom:F

    int-to-float v3, p3

    add-float/2addr p1, v3

    iput p1, v2, Landroid/graphics/RectF;->bottom:F

    neg-int p1, p3

    int-to-float p1, p1

    .line 12
    invoke-virtual {v2, v1, p1}, Landroid/graphics/RectF;->offset(FF)V

    .line 13
    sget-object v8, Lf2/a;->i:[I

    iget p1, p2, Lf2/a;->f:I

    const/4 p3, 0x0

    aput p1, v8, p3

    .line 14
    iget p1, p2, Lf2/a;->e:I

    const/4 p3, 0x1

    aput p1, v8, p3

    .line 15
    iget p1, p2, Lf2/a;->d:I

    const/4 p3, 0x2

    aput p1, v8, p3

    .line 16
    iget-object p1, p2, Lf2/a;->c:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/LinearGradient;

    iget v6, v2, Landroid/graphics/RectF;->left:F

    iget v5, v2, Landroid/graphics/RectF;->top:F

    iget v7, v2, Landroid/graphics/RectF;->bottom:F

    sget-object v9, Lf2/a;->j:[F

    sget-object v10, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move-object v3, p3

    move v4, v6

    invoke-direct/range {v3 .. v10}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 17
    invoke-virtual {p4}, Landroid/graphics/Canvas;->save()I

    .line 18
    invoke-virtual {p4, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 19
    iget-object p1, p2, Lf2/a;->c:Landroid/graphics/Paint;

    invoke-virtual {p4, v2, p1}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 20
    invoke-virtual {p4}, Landroid/graphics/Canvas;->restore()V

    return-void
.end method

.method public b()F
    .registers 4

    .line 1
    iget-object v0, p0, Lg2/l$b;->b:Lg2/l$d;

    .line 2
    iget v1, v0, Lg2/l$d;->c:F

    .line 3
    iget v2, p0, Lg2/l$b;->d:F

    sub-float/2addr v1, v2

    .line 4
    iget v0, v0, Lg2/l$d;->b:F

    .line 5
    iget v2, p0, Lg2/l$b;->c:F

    sub-float/2addr v0, v2

    div-float/2addr v1, v0

    float-to-double v0, v1

    invoke-static {v0, v1}, Ljava/lang/Math;->atan(D)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v0

    double-to-float v0, v0

    return v0
.end method

###### Class g2.l.c (g2.l$c)
.class public Lg2/l$c;
.super Lg2/l$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# static fields
.field public static final h:Landroid/graphics/RectF;


# instance fields
.field public b:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public c:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public d:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public e:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public f:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public g:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    sput-object v0, Lg2/l$c;->h:Landroid/graphics/RectF;

    return-void
.end method

.method public constructor <init>(FFFF)V
    .registers 5

    .line 1
    invoke-direct {p0}, Lg2/l$e;-><init>()V

    .line 2
    iput p1, p0, Lg2/l$c;->b:F

    .line 3
    iput p2, p0, Lg2/l$c;->c:F

    .line 4
    iput p3, p0, Lg2/l$c;->d:F

    .line 5
    iput p4, p0, Lg2/l$c;->e:F

    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
    .registers 8

    .line 1
    iget-object v0, p0, Lg2/l$e;->a:Landroid/graphics/Matrix;

    .line 2
    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 3
    invoke-virtual {p2, v0}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 4
    sget-object v0, Lg2/l$c;->h:Landroid/graphics/RectF;

    .line 5
    iget v1, p0, Lg2/l$c;->b:F

    .line 6
    iget v2, p0, Lg2/l$c;->c:F

    .line 7
    iget v3, p0, Lg2/l$c;->d:F

    .line 8
    iget v4, p0, Lg2/l$c;->e:F

    .line 9
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 10
    iget v1, p0, Lg2/l$c;->f:F

    .line 11
    iget v2, p0, Lg2/l$c;->g:F

    const/4 v3, 0x0

    .line 12
    invoke-virtual {p2, v0, v1, v2, v3}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FFZ)V

    .line 13
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    return-void
.end method

###### Class g2.l.d (g2.l$d)
.class public Lg2/l$d;
.super Lg2/l$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public b:F

.field public c:F


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Lg2/l$e;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
    .registers 5

    .line 1
    iget-object v0, p0, Lg2/l$e;->a:Landroid/graphics/Matrix;

    .line 2
    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 3
    invoke-virtual {p2, v0}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 4
    iget v0, p0, Lg2/l$d;->b:F

    iget v1, p0, Lg2/l$d;->c:F

    invoke-virtual {p2, v0, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 5
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    return-void
.end method

###### Class g2.l.e (g2.l$e)
.class public abstract Lg2/l$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "e"
.end annotation


# instance fields
.field public final a:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lg2/l$e;->a:Landroid/graphics/Matrix;

    return-void
.end method


# virtual methods
.method public abstract a(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
.end method

###### Class g2.l.f (g2.l$f)
.class public abstract Lg2/l$f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "f"
.end annotation


# static fields
.field public static final a:Landroid/graphics/Matrix;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    sput-object v0, Lg2/l$f;->a:Landroid/graphics/Matrix;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a(Landroid/graphics/Matrix;Lf2/a;ILandroid/graphics/Canvas;)V
.end method
