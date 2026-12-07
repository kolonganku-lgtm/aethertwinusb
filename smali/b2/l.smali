###### Class b2.l (b2.l)
.class public final Lb2/l;
.super Lj/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj/b;"
    }
.end annotation


# static fields
.field public static final j:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lb2/l;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public d:Landroid/animation/ObjectAnimator;

.field public e:Lt0/b;

.field public final f:Lb2/c;

.field public g:I

.field public h:Z

.field public i:F


# direct methods
.method public static constructor <clinit>()V
    .registers 3

    .line 1
    new-instance v0, Lb2/l$a;

    const-class v1, Ljava/lang/Float;

    const-string v2, "animationFraction"

    invoke-direct {v0, v1, v2}, Lb2/l$a;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lb2/l;->j:Landroid/util/Property;

    return-void
.end method

.method public constructor <init>(Lb2/o;)V
    .registers 3

    const/4 v0, 0x3

    .line 1
    invoke-direct {p0, v0}, Lj/b;-><init>(I)V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lb2/l;->g:I

    .line 3
    iput-object p1, p0, Lb2/l;->f:Lb2/c;

    .line 4
    new-instance p1, Lt0/b;

    invoke-direct {p1}, Lt0/b;-><init>()V

    iput-object p1, p0, Lb2/l;->e:Lt0/b;

    return-void
.end method


# virtual methods
.method public c()V
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/l;->d:Landroid/animation/ObjectAnimator;

    if-eqz v0, :cond_7

    .line 2
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->cancel()V

    :cond_7
    return-void
.end method

.method public f()V
    .registers 1

    .line 1
    invoke-virtual {p0}, Lb2/l;->k()V

    return-void
.end method

.method public g(Lc1/a;)V
    .registers 2

    return-void
.end method

.method public h()V
    .registers 1

    return-void
.end method

.method public i()V
    .registers 4

    .line 1
    iget-object v0, p0, Lb2/l;->d:Landroid/animation/ObjectAnimator;

    if-nez v0, :cond_2d

    .line 2
    sget-object v0, Lb2/l;->j:Landroid/util/Property;

    const/4 v1, 0x2

    new-array v1, v1, [F

    fill-array-data v1, :array_36

    invoke-static {p0, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v0

    iput-object v0, p0, Lb2/l;->d:Landroid/animation/ObjectAnimator;

    const-wide/16 v1, 0x14d

    .line 3
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 4
    iget-object v0, p0, Lb2/l;->d:Landroid/animation/ObjectAnimator;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 5
    iget-object v0, p0, Lb2/l;->d:Landroid/animation/ObjectAnimator;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 6
    iget-object v0, p0, Lb2/l;->d:Landroid/animation/ObjectAnimator;

    new-instance v1, Lb2/k;

    invoke-direct {v1, p0}, Lb2/k;-><init>(Lb2/l;)V

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 7
    :cond_2d
    invoke-virtual {p0}, Lb2/l;->k()V

    .line 8
    iget-object v0, p0, Lb2/l;->d:Landroid/animation/ObjectAnimator;

    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    return-void

    :array_36
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public j()V
    .registers 1

    return-void
.end method

.method public k()V
    .registers 4

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lb2/l;->h:Z

    .line 2
    iput v0, p0, Lb2/l;->g:I

    .line 3
    iget-object v0, p0, Lj/b;->c:Ljava/lang/Object;

    check-cast v0, [I

    iget-object v1, p0, Lb2/l;->f:Lb2/c;

    iget-object v1, v1, Lb2/c;->c:[I

    const/4 v2, 0x0

    aget v1, v1, v2

    iget-object v2, p0, Lj/b;->a:Ljava/lang/Object;

    check-cast v2, Lb2/i;

    .line 4
    iget v2, v2, Lb2/g;->m:I

    .line 5
    invoke-static {v1, v2}, Lu0/a;->a(II)I

    move-result v1

    .line 6
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    return-void
.end method

###### Class b2.l.a (b2.l$a)
.class public final Lb2/l$a;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lb2/l;",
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
    check-cast p1, Lb2/l;

    .line 2
    iget p1, p1, Lb2/l;->i:F

    .line 3
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 9

    .line 1
    check-cast p1, Lb2/l;

    check-cast p2, Ljava/lang/Float;

    .line 2
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    .line 3
    iput p2, p1, Lb2/l;->i:F

    const v0, 0x43a68000    # 333.0f

    mul-float/2addr p2, v0

    float-to-int p2, p2

    .line 4
    iget-object v0, p1, Lj/b;->b:Ljava/lang/Object;

    check-cast v0, [F

    const/4 v1, 0x0

    const/4 v2, 0x0

    aput v1, v0, v2

    sub-int/2addr p2, v2

    int-to-float p2, p2

    const/16 v1, 0x29b

    int-to-float v1, v1

    div-float/2addr p2, v1

    .line 5
    iget-object v1, p1, Lb2/l;->e:Lt0/b;

    invoke-virtual {v1, p2}, Lt0/d;->getInterpolation(F)F

    move-result v1

    const/4 v3, 0x2

    aput v1, v0, v3

    const/4 v4, 0x1

    aput v1, v0, v4

    const v0, 0x3eff9dbf

    add-float/2addr p2, v0

    .line 6
    iget-object v0, p1, Lj/b;->b:Ljava/lang/Object;

    check-cast v0, [F

    const/4 v1, 0x4

    iget-object v5, p1, Lb2/l;->e:Lt0/b;

    invoke-virtual {v5, p2}, Lt0/d;->getInterpolation(F)F

    move-result p2

    aput p2, v0, v1

    const/4 v1, 0x3

    aput p2, v0, v1

    .line 7
    iget-object p2, p1, Lj/b;->b:Ljava/lang/Object;

    check-cast p2, [F

    const/4 v0, 0x5

    const/high16 v5, 0x3f800000    # 1.0f

    aput v5, p2, v0

    .line 8
    iget-boolean v0, p1, Lb2/l;->h:Z

    if-eqz v0, :cond_72

    aget p2, p2, v1

    cmpg-float p2, p2, v5

    if-gez p2, :cond_72

    .line 9
    iget-object p2, p1, Lj/b;->c:Ljava/lang/Object;

    check-cast p2, [I

    aget v0, p2, v4

    aput v0, p2, v3

    .line 10
    aget v0, p2, v2

    aput v0, p2, v4

    .line 11
    iget-object v0, p1, Lb2/l;->f:Lb2/c;

    iget-object v0, v0, Lb2/c;->c:[I

    iget v1, p1, Lb2/l;->g:I

    aget v0, v0, v1

    iget-object v1, p1, Lj/b;->a:Ljava/lang/Object;

    check-cast v1, Lb2/i;

    .line 12
    iget v1, v1, Lb2/g;->m:I

    .line 13
    invoke-static {v0, v1}, Lu0/a;->a(II)I

    move-result v0

    aput v0, p2, v2

    .line 14
    iput-boolean v2, p1, Lb2/l;->h:Z

    .line 15
    :cond_72
    iget-object p1, p1, Lj/b;->a:Ljava/lang/Object;

    check-cast p1, Lb2/i;

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method
