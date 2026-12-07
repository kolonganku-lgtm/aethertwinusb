###### Class b2.n (b2.n)
.class public final Lb2/n;
.super Lj/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj/b;"
    }
.end annotation


# static fields
.field public static final l:[I

.field public static final m:[I

.field public static final n:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lb2/n;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public d:Landroid/animation/ObjectAnimator;

.field public final e:[Landroid/view/animation/Interpolator;

.field public final f:Lb2/c;

.field public g:I

.field public h:Z

.field public i:F

.field public j:Z

.field public k:Lc1/a;


# direct methods
.method public static constructor <clinit>()V
    .registers 3

    const/4 v0, 0x4

    new-array v1, v0, [I

    .line 1
    fill-array-data v1, :array_1c

    sput-object v1, Lb2/n;->l:[I

    new-array v0, v0, [I

    .line 2
    fill-array-data v0, :array_28

    sput-object v0, Lb2/n;->m:[I

    .line 3
    new-instance v0, Lb2/n$a;

    const-class v1, Ljava/lang/Float;

    const-string v2, "animationFraction"

    invoke-direct {v0, v1, v2}, Lb2/n$a;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lb2/n;->n:Landroid/util/Property;

    return-void

    nop

    :array_1c
    .array-data 4
        0x215
        0x237
        0x352
        0x2ee
    .end array-data

    :array_28
    .array-data 4
        0x4f3
        0x3e8
        0x14d
        0x0
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Lb2/o;)V
    .registers 6

    const/4 v0, 0x2

    .line 1
    invoke-direct {p0, v0}, Lj/b;-><init>(I)V

    const/4 v1, 0x0

    .line 2
    iput v1, p0, Lb2/n;->g:I

    const/4 v2, 0x0

    .line 3
    iput-object v2, p0, Lb2/n;->k:Lc1/a;

    .line 4
    iput-object p2, p0, Lb2/n;->f:Lb2/c;

    const/4 p2, 0x4

    new-array p2, p2, [Landroid/view/animation/Interpolator;

    const v2, 0x7f020009

    .line 5
    invoke-static {p1, v2}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    move-result-object v2

    aput-object v2, p2, v1

    const v1, 0x7f02000a

    .line 6
    invoke-static {p1, v1}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, p2, v2

    const v1, 0x7f02000b

    .line 7
    invoke-static {p1, v1}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    move-result-object v1

    aput-object v1, p2, v0

    const v0, 0x7f02000c

    .line 8
    invoke-static {p1, v0}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    move-result-object p1

    const/4 v0, 0x3

    aput-object p1, p2, v0

    .line 9
    iput-object p2, p0, Lb2/n;->e:[Landroid/view/animation/Interpolator;

    return-void
.end method


# virtual methods
.method public c()V
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    if-eqz v0, :cond_7

    .line 2
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->cancel()V

    :cond_7
    return-void
.end method

.method public f()V
    .registers 1

    .line 1
    invoke-virtual {p0}, Lb2/n;->k()V

    return-void
.end method

.method public g(Lc1/a;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lb2/n;->k:Lc1/a;

    return-void
.end method

.method public h()V
    .registers 3

    .line 1
    iget-object v0, p0, Lj/b;->a:Ljava/lang/Object;

    check-cast v0, Lb2/i;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-eqz v0, :cond_14

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lb2/n;->j:Z

    .line 3
    iget-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    goto :goto_1b

    .line 4
    :cond_14
    iget-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    if-eqz v0, :cond_1b

    .line 5
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->cancel()V

    :cond_1b
    :goto_1b
    return-void
.end method

.method public i()V
    .registers 4

    .line 1
    iget-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    if-nez v0, :cond_2d

    .line 2
    sget-object v0, Lb2/n;->n:Landroid/util/Property;

    const/4 v1, 0x2

    new-array v1, v1, [F

    fill-array-data v1, :array_36

    invoke-static {p0, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v0

    iput-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    const-wide/16 v1, 0x708

    .line 3
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 4
    iget-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 5
    iget-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 6
    iget-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    new-instance v1, Lb2/m;

    invoke-direct {v1, p0}, Lb2/m;-><init>(Lb2/n;)V

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 7
    :cond_2d
    invoke-virtual {p0}, Lb2/n;->k()V

    .line 8
    iget-object v0, p0, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    return-void

    :array_36
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public j()V
    .registers 2

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lb2/n;->k:Lc1/a;

    return-void
.end method

.method public k()V
    .registers 5

    const/4 v0, 0x0

    .line 1
    iput v0, p0, Lb2/n;->g:I

    .line 2
    iget-object v1, p0, Lb2/n;->f:Lb2/c;

    iget-object v1, v1, Lb2/c;->c:[I

    aget v1, v1, v0

    iget-object v2, p0, Lj/b;->a:Ljava/lang/Object;

    check-cast v2, Lb2/i;

    .line 3
    iget v2, v2, Lb2/g;->m:I

    .line 4
    invoke-static {v1, v2}, Lu0/a;->a(II)I

    move-result v1

    .line 5
    iget-object v2, p0, Lj/b;->c:Ljava/lang/Object;

    move-object v3, v2

    check-cast v3, [I

    aput v1, v3, v0

    .line 6
    check-cast v2, [I

    const/4 v0, 0x1

    aput v1, v2, v0

    return-void
.end method

###### Class b2.n.a (b2.n$a)
.class public final Lb2/n$a;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lb2/n;",
        "Ljava/lang/Float;",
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
.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 1
    check-cast p1, Lb2/n;

    .line 2
    iget p1, p1, Lb2/n;->i:F

    .line 3
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 9

    .line 1
    check-cast p1, Lb2/n;

    check-cast p2, Ljava/lang/Float;

    .line 2
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    .line 3
    iput p2, p1, Lb2/n;->i:F

    const/high16 v0, 0x44e10000    # 1800.0f

    mul-float/2addr p2, v0

    float-to-int p2, p2

    const/4 v0, 0x0

    move v1, v0

    :goto_10
    const/4 v2, 0x4

    if-ge v1, v2, :cond_3c

    .line 4
    sget-object v2, Lb2/n;->m:[I

    aget v2, v2, v1

    sget-object v3, Lb2/n;->l:[I

    aget v3, v3, v1

    sub-int v2, p2, v2

    int-to-float v2, v2

    int-to-float v3, v3

    div-float/2addr v2, v3

    .line 5
    iget-object v3, p1, Lb2/n;->e:[Landroid/view/animation/Interpolator;

    aget-object v3, v3, v1

    invoke-interface {v3, v2}, Landroid/view/animation/Interpolator;->getInterpolation(F)F

    move-result v2

    .line 6
    iget-object v3, p1, Lj/b;->b:Ljava/lang/Object;

    check-cast v3, [F

    const/4 v4, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v5, v2}, Ljava/lang/Math;->min(FF)F

    move-result v2

    invoke-static {v4, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    aput v2, v3, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_10

    .line 7
    :cond_3c
    iget-boolean p2, p1, Lb2/n;->h:Z

    if-eqz p2, :cond_5b

    .line 8
    iget-object p2, p1, Lj/b;->c:Ljava/lang/Object;

    check-cast p2, [I

    iget-object v1, p1, Lb2/n;->f:Lb2/c;

    iget-object v1, v1, Lb2/c;->c:[I

    iget v2, p1, Lb2/n;->g:I

    aget v1, v1, v2

    iget-object v2, p1, Lj/b;->a:Ljava/lang/Object;

    check-cast v2, Lb2/i;

    .line 9
    iget v2, v2, Lb2/g;->m:I

    .line 10
    invoke-static {v1, v2}, Lu0/a;->a(II)I

    move-result v1

    .line 11
    invoke-static {p2, v1}, Ljava/util/Arrays;->fill([II)V

    .line 12
    iput-boolean v0, p1, Lb2/n;->h:Z

    .line 13
    :cond_5b
    iget-object p1, p1, Lj/b;->a:Ljava/lang/Object;

    check-cast p1, Lb2/i;

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method
