###### Class b1.b (b1.b)
.class public Lb1/b;
.super Lb1/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb1/b$i;
    }
.end annotation


# static fields
.field public static final A:[Ljava/lang/String;

.field public static final B:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lb1/b$i;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public static final C:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lb1/b$i;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public static final D:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public static final E:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public static final F:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .registers 5

    const-string v0, "android:changeBounds:bounds"

    const-string v1, "android:changeBounds:clip"

    const-string v2, "android:changeBounds:parent"

    const-string v3, "android:changeBounds:windowX"

    const-string v4, "android:changeBounds:windowY"

    .line 1
    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb1/b;->A:[Ljava/lang/String;

    .line 2
    new-instance v0, Lb1/b$a;

    const-class v1, Landroid/graphics/PointF;

    const-string v2, "boundsOrigin"

    invoke-direct {v0, v1, v2}, Lb1/b$a;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lb1/b$b;

    const-class v1, Landroid/graphics/PointF;

    const-string v2, "topLeft"

    invoke-direct {v0, v1, v2}, Lb1/b$b;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lb1/b;->B:Landroid/util/Property;

    .line 4
    new-instance v0, Lb1/b$c;

    const-class v1, Landroid/graphics/PointF;

    const-string v3, "bottomRight"

    invoke-direct {v0, v1, v3}, Lb1/b$c;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lb1/b;->C:Landroid/util/Property;

    .line 5
    new-instance v0, Lb1/b$d;

    const-class v1, Landroid/graphics/PointF;

    invoke-direct {v0, v1, v3}, Lb1/b$d;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lb1/b;->D:Landroid/util/Property;

    .line 6
    new-instance v0, Lb1/b$e;

    const-class v1, Landroid/graphics/PointF;

    invoke-direct {v0, v1, v2}, Lb1/b$e;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lb1/b;->E:Landroid/util/Property;

    .line 7
    new-instance v0, Lb1/b$f;

    const-class v1, Landroid/graphics/PointF;

    const-string v2, "position"

    invoke-direct {v0, v1, v2}, Lb1/b$f;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lb1/b;->F:Landroid/util/Property;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Lb1/g;-><init>()V

    return-void
.end method


# virtual methods
.method public final I(Lb1/n;)V
    .registers 8

    .line 1
    iget-object v0, p1, Lb1/n;->b:Landroid/view/View;

    .line 2
    sget-object v1, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    move-result v1

    if-nez v1, :cond_16

    .line 4
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    if-nez v1, :cond_16

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v1

    if-eqz v1, :cond_3f

    .line 5
    :cond_16
    iget-object v1, p1, Lb1/n;->a:Ljava/util/Map;

    new-instance v2, Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v4

    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v5

    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    move-result v0

    invoke-direct {v2, v3, v4, v5, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    const-string v0, "android:changeBounds:bounds"

    .line 7
    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    iget-object v0, p1, Lb1/n;->a:Ljava/util/Map;

    iget-object p1, p1, Lb1/n;->b:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    const-string v1, "android:changeBounds:parent"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3f
    return-void
.end method

.method public e(Lb1/n;)V
    .registers 2

    .line 1
    invoke-virtual {p0, p1}, Lb1/b;->I(Lb1/n;)V

    return-void
.end method

.method public h(Lb1/n;)V
    .registers 2

    .line 1
    invoke-virtual {p0, p1}, Lb1/b;->I(Lb1/n;)V

    return-void
.end method

.method public l(Landroid/view/ViewGroup;Lb1/n;Lb1/n;)Landroid/animation/Animator;
    .registers 22

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    if-eqz v1, :cond_135

    if-nez v2, :cond_c

    goto/16 :goto_135

    .line 1
    :cond_c
    iget-object v4, v1, Lb1/n;->a:Ljava/util/Map;

    .line 2
    iget-object v5, v2, Lb1/n;->a:Ljava/util/Map;

    const-string v6, "android:changeBounds:parent"

    .line 3
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/ViewGroup;

    .line 4
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/ViewGroup;

    if-eqz v4, :cond_133

    if-nez v5, :cond_24

    goto/16 :goto_133

    .line 5
    :cond_24
    iget-object v4, v2, Lb1/n;->b:Landroid/view/View;

    .line 6
    iget-object v5, v1, Lb1/n;->a:Ljava/util/Map;

    const-string v6, "android:changeBounds:bounds"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/Rect;

    .line 7
    iget-object v7, v2, Lb1/n;->a:Ljava/util/Map;

    invoke-interface {v7, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/graphics/Rect;

    .line 8
    iget v7, v5, Landroid/graphics/Rect;->left:I

    .line 9
    iget v8, v6, Landroid/graphics/Rect;->left:I

    .line 10
    iget v9, v5, Landroid/graphics/Rect;->top:I

    .line 11
    iget v10, v6, Landroid/graphics/Rect;->top:I

    .line 12
    iget v11, v5, Landroid/graphics/Rect;->right:I

    .line 13
    iget v12, v6, Landroid/graphics/Rect;->right:I

    .line 14
    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    .line 15
    iget v6, v6, Landroid/graphics/Rect;->bottom:I

    sub-int v13, v11, v7

    sub-int v14, v5, v9

    sub-int v15, v12, v8

    sub-int v3, v6, v10

    .line 16
    iget-object v1, v1, Lb1/n;->a:Ljava/util/Map;

    const-string v0, "android:changeBounds:clip"

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Rect;

    .line 17
    iget-object v2, v2, Lb1/n;->a:Ljava/util/Map;

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Rect;

    const/4 v2, 0x1

    if-eqz v13, :cond_67

    if-nez v14, :cond_6b

    :cond_67
    if-eqz v15, :cond_7c

    if-eqz v3, :cond_7c

    :cond_6b
    if-ne v7, v8, :cond_73

    if-eq v9, v10, :cond_70

    goto :goto_73

    :cond_70
    const/16 v16, 0x0

    goto :goto_75

    :cond_73
    :goto_73
    move/from16 v16, v2

    :goto_75
    if-ne v11, v12, :cond_79

    if-eq v5, v6, :cond_7e

    :cond_79
    add-int/lit8 v16, v16, 0x1

    goto :goto_7e

    :cond_7c
    const/16 v16, 0x0

    :cond_7e
    :goto_7e
    if-eqz v1, :cond_86

    .line 18
    invoke-virtual {v1, v0}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_8a

    :cond_86
    if-nez v1, :cond_8c

    if-eqz v0, :cond_8c

    :cond_8a
    add-int/lit8 v16, v16, 0x1

    :cond_8c
    move/from16 v0, v16

    if-lez v0, :cond_12f

    .line 19
    invoke-static {v4, v7, v9, v11, v5}, Lb1/p;->b(Landroid/view/View;IIII)V

    const/4 v1, 0x2

    if-ne v0, v1, :cond_ed

    if-ne v13, v15, :cond_ad

    if-ne v14, v3, :cond_ad

    move-object/from16 v0, p0

    .line 20
    iget-object v1, v0, Lb1/g;->w:Lk/c;

    int-to-float v3, v7

    int-to-float v5, v9

    int-to-float v6, v8

    int-to-float v7, v10

    .line 21
    invoke-virtual {v1, v3, v5, v6, v7}, Lk/c;->a(FFFF)Landroid/graphics/Path;

    move-result-object v1

    .line 22
    sget-object v3, Lb1/b;->F:Landroid/util/Property;

    invoke-static {v4, v3, v1}, Lb1/e;->a(Ljava/lang/Object;Landroid/util/Property;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    move-result-object v1

    goto :goto_115

    :cond_ad
    move-object/from16 v0, p0

    .line 23
    new-instance v3, Lb1/b$i;

    invoke-direct {v3, v4}, Lb1/b$i;-><init>(Landroid/view/View;)V

    .line 24
    iget-object v13, v0, Lb1/g;->w:Lk/c;

    int-to-float v7, v7

    int-to-float v9, v9

    int-to-float v8, v8

    int-to-float v10, v10

    .line 25
    invoke-virtual {v13, v7, v9, v8, v10}, Lk/c;->a(FFFF)Landroid/graphics/Path;

    move-result-object v7

    .line 26
    sget-object v8, Lb1/b;->B:Landroid/util/Property;

    .line 27
    invoke-static {v3, v8, v7}, Lb1/e;->a(Ljava/lang/Object;Landroid/util/Property;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    move-result-object v7

    .line 28
    iget-object v8, v0, Lb1/g;->w:Lk/c;

    int-to-float v9, v11

    int-to-float v5, v5

    int-to-float v10, v12

    int-to-float v6, v6

    .line 29
    invoke-virtual {v8, v9, v5, v10, v6}, Lk/c;->a(FFFF)Landroid/graphics/Path;

    move-result-object v5

    .line 30
    sget-object v6, Lb1/b;->C:Landroid/util/Property;

    invoke-static {v3, v6, v5}, Lb1/e;->a(Ljava/lang/Object;Landroid/util/Property;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    move-result-object v5

    .line 31
    new-instance v6, Landroid/animation/AnimatorSet;

    invoke-direct {v6}, Landroid/animation/AnimatorSet;-><init>()V

    new-array v1, v1, [Landroid/animation/Animator;

    const/4 v8, 0x0

    aput-object v7, v1, v8

    aput-object v5, v1, v2

    .line 32
    invoke-virtual {v6, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 33
    new-instance v1, Lb1/b$g;

    invoke-direct {v1, v0, v3}, Lb1/b$g;-><init>(Lb1/b;Lb1/b$i;)V

    invoke-virtual {v6, v1}, Landroid/animation/AnimatorSet;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    move-object v1, v6

    goto :goto_115

    :cond_ed
    move-object/from16 v0, p0

    if-ne v7, v8, :cond_105

    if-eq v9, v10, :cond_f4

    goto :goto_105

    .line 34
    :cond_f4
    iget-object v1, v0, Lb1/g;->w:Lk/c;

    int-to-float v3, v11

    int-to-float v5, v5

    int-to-float v7, v12

    int-to-float v6, v6

    .line 35
    invoke-virtual {v1, v3, v5, v7, v6}, Lk/c;->a(FFFF)Landroid/graphics/Path;

    move-result-object v1

    .line 36
    sget-object v3, Lb1/b;->D:Landroid/util/Property;

    invoke-static {v4, v3, v1}, Lb1/e;->a(Ljava/lang/Object;Landroid/util/Property;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    move-result-object v1

    goto :goto_115

    .line 37
    :cond_105
    :goto_105
    iget-object v1, v0, Lb1/g;->w:Lk/c;

    int-to-float v3, v7

    int-to-float v5, v9

    int-to-float v6, v8

    int-to-float v7, v10

    .line 38
    invoke-virtual {v1, v3, v5, v6, v7}, Lk/c;->a(FFFF)Landroid/graphics/Path;

    move-result-object v1

    .line 39
    sget-object v3, Lb1/b;->E:Landroid/util/Property;

    invoke-static {v4, v3, v1}, Lb1/e;->a(Ljava/lang/Object;Landroid/util/Property;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    move-result-object v1

    .line 40
    :goto_115
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v3, v3, Landroid/view/ViewGroup;

    if-eqz v3, :cond_12e

    .line 41
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    check-cast v3, Landroid/view/ViewGroup;

    .line 42
    invoke-static {v3, v2}, Lb1/o;->a(Landroid/view/ViewGroup;Z)V

    .line 43
    new-instance v2, Lb1/b$h;

    invoke-direct {v2, v0, v3}, Lb1/b$h;-><init>(Lb1/b;Landroid/view/ViewGroup;)V

    .line 44
    invoke-virtual {v0, v2}, Lb1/g;->a(Lb1/g$d;)Lb1/g;

    :cond_12e
    return-object v1

    :cond_12f
    move-object/from16 v0, p0

    const/4 v1, 0x0

    return-object v1

    :cond_133
    :goto_133
    const/4 v1, 0x0

    return-object v1

    :cond_135
    :goto_135
    const/4 v1, 0x0

    return-object v1
.end method

.method public q()[Ljava/lang/String;
    .registers 2

    .line 1
    sget-object v0, Lb1/b;->A:[Ljava/lang/String;

    return-object v0
.end method

###### Class b1.b.a (b1.b$a)
.class public final Lb1/b$a;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Landroid/graphics/drawable/Drawable;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/String;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 2
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lb1/b$a;->a:Landroid/graphics/Rect;

    return-void
.end method


# virtual methods
.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 1
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 2
    iget-object v0, p0, Lb1/b$a;->a:Landroid/graphics/Rect;

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->copyBounds(Landroid/graphics/Rect;)V

    .line 3
    new-instance p1, Landroid/graphics/PointF;

    iget-object v0, p0, Lb1/b$a;->a:Landroid/graphics/Rect;

    iget v1, v0, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v0, v0

    invoke-direct {p1, v1, v0}, Landroid/graphics/PointF;-><init>(FF)V

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 5

    .line 1
    check-cast p1, Landroid/graphics/drawable/Drawable;

    check-cast p2, Landroid/graphics/PointF;

    .line 2
    iget-object v0, p0, Lb1/b$a;->a:Landroid/graphics/Rect;

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->copyBounds(Landroid/graphics/Rect;)V

    .line 3
    iget-object v0, p0, Lb1/b$a;->a:Landroid/graphics/Rect;

    iget v1, p2, Landroid/graphics/PointF;->x:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    iget p2, p2, Landroid/graphics/PointF;->y:F

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    invoke-virtual {v0, v1, p2}, Landroid/graphics/Rect;->offsetTo(II)V

    .line 4
    iget-object p2, p0, Lb1/b$a;->a:Landroid/graphics/Rect;

    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    return-void
.end method

###### Class b1.b.C0026b (b1.b$b)
.class public final Lb1/b$b;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lb1/b$i;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/String;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 1
    check-cast p1, Lb1/b$i;

    const/4 p1, 0x0

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 7

    .line 1
    check-cast p1, Lb1/b$i;

    check-cast p2, Landroid/graphics/PointF;

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget v0, p2, Landroid/graphics/PointF;->x:F

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    iput v0, p1, Lb1/b$i;->a:I

    .line 4
    iget p2, p2, Landroid/graphics/PointF;->y:F

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    iput p2, p1, Lb1/b$i;->b:I

    .line 5
    iget v0, p1, Lb1/b$i;->f:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p1, Lb1/b$i;->f:I

    .line 6
    iget v1, p1, Lb1/b$i;->g:I

    if-ne v0, v1, :cond_31

    .line 7
    iget-object v0, p1, Lb1/b$i;->e:Landroid/view/View;

    iget v1, p1, Lb1/b$i;->a:I

    iget v2, p1, Lb1/b$i;->c:I

    iget v3, p1, Lb1/b$i;->d:I

    invoke-static {v0, v1, p2, v2, v3}, Lb1/p;->b(Landroid/view/View;IIII)V

    const/4 p2, 0x0

    .line 8
    iput p2, p1, Lb1/b$i;->f:I

    .line 9
    iput p2, p1, Lb1/b$i;->g:I

    :cond_31
    return-void
.end method

###### Class b1.b.c (b1.b$c)
.class public final Lb1/b$c;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lb1/b$i;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/String;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 1
    check-cast p1, Lb1/b$i;

    const/4 p1, 0x0

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 7

    .line 1
    check-cast p1, Lb1/b$i;

    check-cast p2, Landroid/graphics/PointF;

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget v0, p2, Landroid/graphics/PointF;->x:F

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    iput v0, p1, Lb1/b$i;->c:I

    .line 4
    iget p2, p2, Landroid/graphics/PointF;->y:F

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    iput p2, p1, Lb1/b$i;->d:I

    .line 5
    iget v0, p1, Lb1/b$i;->g:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p1, Lb1/b$i;->g:I

    .line 6
    iget v1, p1, Lb1/b$i;->f:I

    if-ne v1, v0, :cond_31

    .line 7
    iget-object v0, p1, Lb1/b$i;->e:Landroid/view/View;

    iget v1, p1, Lb1/b$i;->a:I

    iget v2, p1, Lb1/b$i;->b:I

    iget v3, p1, Lb1/b$i;->c:I

    invoke-static {v0, v1, v2, v3, p2}, Lb1/p;->b(Landroid/view/View;IIII)V

    const/4 p2, 0x0

    .line 8
    iput p2, p1, Lb1/b$i;->f:I

    .line 9
    iput p2, p1, Lb1/b$i;->g:I

    :cond_31
    return-void
.end method

###### Class b1.b.d (b1.b$d)
.class public final Lb1/b$d;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Landroid/view/View;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/String;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    const/4 p1, 0x0

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 6

    .line 1
    check-cast p1, Landroid/view/View;

    check-cast p2, Landroid/graphics/PointF;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v0

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v1

    .line 4
    iget v2, p2, Landroid/graphics/PointF;->x:F

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    .line 5
    iget p2, p2, Landroid/graphics/PointF;->y:F

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    .line 6
    invoke-static {p1, v0, v1, v2, p2}, Lb1/p;->b(Landroid/view/View;IIII)V

    return-void
.end method

###### Class b1.b.e (b1.b$e)
.class public final Lb1/b$e;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Landroid/view/View;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/String;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    const/4 p1, 0x0

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 6

    .line 1
    check-cast p1, Landroid/view/View;

    check-cast p2, Landroid/graphics/PointF;

    .line 2
    iget v0, p2, Landroid/graphics/PointF;->x:F

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 3
    iget p2, p2, Landroid/graphics/PointF;->y:F

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    move-result v1

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result v2

    .line 6
    invoke-static {p1, v0, p2, v1, v2}, Lb1/p;->b(Landroid/view/View;IIII)V

    return-void
.end method

###### Class b1.b.f (b1.b$f)
.class public final Lb1/b$f;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Landroid/view/View;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/String;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    const/4 p1, 0x0

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 6

    .line 1
    check-cast p1, Landroid/view/View;

    check-cast p2, Landroid/graphics/PointF;

    .line 2
    iget v0, p2, Landroid/graphics/PointF;->x:F

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 3
    iget p2, p2, Landroid/graphics/PointF;->y:F

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v1

    add-int/2addr v1, v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v2

    add-int/2addr v2, p2

    .line 6
    invoke-static {p1, v0, p2, v1, v2}, Lb1/p;->b(Landroid/view/View;IIII)V

    return-void
.end method

###### Class b1.b.g (b1.b$g)
.class public Lb1/b$g;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/b;->l(Landroid/view/ViewGroup;Lb1/n;Lb1/n;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field private mViewBounds:Lb1/b$i;


# direct methods
.method public constructor <init>(Lb1/b;Lb1/b$i;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 2
    iput-object p2, p0, Lb1/b$g;->mViewBounds:Lb1/b$i;

    return-void
.end method

###### Class b1.b.h (b1.b$h)
.class public Lb1/b$h;
.super Lb1/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/b;->l(Landroid/view/ViewGroup;Lb1/n;Lb1/n;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Lb1/b;Landroid/view/ViewGroup;)V
    .registers 3

    .line 1
    iput-object p2, p0, Lb1/b$h;->b:Landroid/view/ViewGroup;

    invoke-direct {p0}, Lb1/j;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lb1/b$h;->a:Z

    return-void
.end method


# virtual methods
.method public a(Lb1/g;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lb1/b$h;->b:Landroid/view/ViewGroup;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lb1/o;->a(Landroid/view/ViewGroup;Z)V

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lb1/b$h;->a:Z

    return-void
.end method

.method public c(Lb1/g;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lb1/b$h;->b:Landroid/view/ViewGroup;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lb1/o;->a(Landroid/view/ViewGroup;Z)V

    return-void
.end method

.method public d(Lb1/g;)V
    .registers 4

    .line 1
    iget-boolean v0, p0, Lb1/b$h;->a:Z

    if-nez v0, :cond_a

    .line 2
    iget-object v0, p0, Lb1/b$h;->b:Landroid/view/ViewGroup;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lb1/o;->a(Landroid/view/ViewGroup;Z)V

    .line 3
    :cond_a
    invoke-virtual {p1, p0}, Lb1/g;->w(Lb1/g$d;)Lb1/g;

    return-void
.end method

.method public e(Lb1/g;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lb1/b$h;->b:Landroid/view/ViewGroup;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lb1/o;->a(Landroid/view/ViewGroup;Z)V

    return-void
.end method

###### Class b1.b.i (b1.b$i)
.class public Lb1/b$i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "i"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:Landroid/view/View;

.field public f:I

.field public g:I


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lb1/b$i;->e:Landroid/view/View;

    return-void
.end method
