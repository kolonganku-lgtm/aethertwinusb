###### Class b2.g (b2.g)
.class public abstract Lb2/g;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/drawable/Animatable;


# static fields
.field public static final n:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lb2/g;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:Lb2/c;

.field public f:Lb2/a;

.field public g:Landroid/animation/ValueAnimator;

.field public h:Landroid/animation/ValueAnimator;

.field public i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc1/a;",
            ">;"
        }
    .end annotation
.end field

.field public j:Z

.field public k:F

.field public final l:Landroid/graphics/Paint;

.field public m:I


# direct methods
.method public static constructor <clinit>()V
    .registers 3

    .line 1
    new-instance v0, Lb2/g$a;

    const-class v1, Ljava/lang/Float;

    const-string v2, "growFraction"

    invoke-direct {v0, v1, v2}, Lb2/g$a;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lb2/g;->n:Landroid/util/Property;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb2/c;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lb2/g;->l:Landroid/graphics/Paint;

    .line 3
    iput-object p1, p0, Lb2/g;->d:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Lb2/g;->e:Lb2/c;

    .line 5
    new-instance p1, Lb2/a;

    invoke-direct {p1}, Lb2/a;-><init>()V

    iput-object p1, p0, Lb2/g;->f:Lb2/a;

    const/16 p1, 0xff

    .line 6
    iput p1, p0, Lb2/g;->m:I

    .line 7
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public static synthetic a(Lb2/g;ZZ)Z
    .registers 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public final varargs b([Landroid/animation/ValueAnimator;)V
    .registers 6

    .line 1
    iget-boolean v0, p0, Lb2/g;->j:Z

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, p0, Lb2/g;->j:Z

    .line 3
    array-length v1, p1

    const/4 v2, 0x0

    :goto_7
    if-ge v2, v1, :cond_11

    aget-object v3, p1, v2

    .line 4
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->end()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_7

    .line 5
    :cond_11
    iput-boolean v0, p0, Lb2/g;->j:Z

    return-void
.end method

.method public c()F
    .registers 5

    .line 1
    iget-object v0, p0, Lb2/g;->e:Lb2/c;

    .line 2
    iget v1, v0, Lb2/c;->e:I

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_a

    move v1, v2

    goto :goto_b

    :cond_a
    move v1, v3

    :goto_b
    if-nez v1, :cond_18

    .line 3
    iget v0, v0, Lb2/c;->f:I

    if-eqz v0, :cond_12

    goto :goto_13

    :cond_12
    move v2, v3

    :goto_13
    if-nez v2, :cond_18

    const/high16 v0, 0x3f800000    # 1.0f

    return v0

    .line 4
    :cond_18
    iget v0, p0, Lb2/g;->k:F

    return v0
.end method

.method public d()Z
    .registers 2

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v0, v0}, Lb2/g;->h(ZZZ)Z

    move-result v0

    return v0
.end method

.method public e()Z
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/g;->h:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_d

    :cond_b
    const/4 v0, 0x1

    goto :goto_e

    :cond_d
    :goto_d
    const/4 v0, 0x0

    :goto_e
    return v0
.end method

.method public f()Z
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/g;->g:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_d

    :cond_b
    const/4 v0, 0x1

    goto :goto_e

    :cond_d
    :goto_d
    const/4 v0, 0x0

    :goto_e
    return v0
.end method

.method public g(Lc1/a;)V
    .registers 3

    .line 1
    iget-object v0, p0, Lb2/g;->i:Ljava/util/List;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lb2/g;->i:Ljava/util/List;

    .line 3
    :cond_b
    iget-object v0, p0, Lb2/g;->i:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    .line 4
    iget-object v0, p0, Lb2/g;->i:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_18
    return-void
.end method

.method public getAlpha()I
    .registers 2

    .line 1
    iget v0, p0, Lb2/g;->m:I

    return v0
.end method

.method public getOpacity()I
    .registers 2

    const/4 v0, -0x3

    return v0
.end method

.method public h(ZZZ)Z
    .registers 6

    .line 1
    iget-object v0, p0, Lb2/g;->f:Lb2/a;

    iget-object v1, p0, Lb2/g;->d:Landroid/content/Context;

    .line 2
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb2/a;->a(Landroid/content/ContentResolver;)F

    move-result v0

    if-eqz p3, :cond_15

    const/4 p3, 0x0

    cmpl-float p3, v0, p3

    if-lez p3, :cond_15

    const/4 p3, 0x1

    goto :goto_16

    :cond_15
    const/4 p3, 0x0

    .line 3
    :goto_16
    invoke-virtual {p0, p1, p2, p3}, Lb2/g;->i(ZZZ)Z

    move-result p1

    return p1
.end method

.method public i(ZZZ)Z
    .registers 9

    .line 1
    iget-object v0, p0, Lb2/g;->g:Landroid/animation/ValueAnimator;

    const-wide/16 v1, 0x1f4

    const/4 v3, 0x2

    if-nez v0, :cond_3b

    .line 2
    sget-object v0, Lb2/g;->n:Landroid/util/Property;

    new-array v4, v3, [F

    fill-array-data v4, :array_e0

    invoke-static {p0, v0, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v0

    iput-object v0, p0, Lb2/g;->g:Landroid/animation/ValueAnimator;

    .line 3
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 4
    iget-object v0, p0, Lb2/g;->g:Landroid/animation/ValueAnimator;

    sget-object v4, Li1/a;->b:Landroid/animation/TimeInterpolator;

    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 5
    iget-object v0, p0, Lb2/g;->g:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_31

    .line 6
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v4

    if-nez v4, :cond_29

    goto :goto_31

    .line 7
    :cond_29
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot set showAnimator while the current showAnimator is running."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 8
    :cond_31
    :goto_31
    iput-object v0, p0, Lb2/g;->g:Landroid/animation/ValueAnimator;

    .line 9
    new-instance v4, Lb2/e;

    invoke-direct {v4, p0}, Lb2/e;-><init>(Lb2/g;)V

    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 10
    :cond_3b
    iget-object v0, p0, Lb2/g;->h:Landroid/animation/ValueAnimator;

    if-nez v0, :cond_73

    .line 11
    sget-object v0, Lb2/g;->n:Landroid/util/Property;

    new-array v3, v3, [F

    fill-array-data v3, :array_e8

    invoke-static {p0, v0, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v0

    iput-object v0, p0, Lb2/g;->h:Landroid/animation/ValueAnimator;

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 13
    iget-object v0, p0, Lb2/g;->h:Landroid/animation/ValueAnimator;

    sget-object v1, Li1/a;->b:Landroid/animation/TimeInterpolator;

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 14
    iget-object v0, p0, Lb2/g;->h:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_69

    .line 15
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v1

    if-nez v1, :cond_61

    goto :goto_69

    .line 16
    :cond_61
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot set hideAnimator while the current hideAnimator is running."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 17
    :cond_69
    :goto_69
    iput-object v0, p0, Lb2/g;->h:Landroid/animation/ValueAnimator;

    .line 18
    new-instance v1, Lb2/f;

    invoke-direct {v1, p0}, Lb2/f;-><init>(Lb2/g;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 19
    :cond_73
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_7d

    if-nez p1, :cond_7d

    return v1

    :cond_7d
    if-eqz p1, :cond_82

    .line 20
    iget-object v0, p0, Lb2/g;->g:Landroid/animation/ValueAnimator;

    goto :goto_84

    :cond_82
    iget-object v0, p0, Lb2/g;->h:Landroid/animation/ValueAnimator;

    :goto_84
    const/4 v2, 0x1

    if-nez p3, :cond_9d

    .line 21
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result p2

    if-eqz p2, :cond_91

    .line 22
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->end()V

    goto :goto_98

    :cond_91
    new-array p2, v2, [Landroid/animation/ValueAnimator;

    aput-object v0, p2, v1

    .line 23
    invoke-virtual {p0, p2}, Lb2/g;->b([Landroid/animation/ValueAnimator;)V

    .line 24
    :goto_98
    invoke-super {p0, p1, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    move-result p1

    return p1

    :cond_9d
    if-eqz p3, :cond_a6

    .line 25
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result p3

    if-eqz p3, :cond_a6

    return v1

    :cond_a6
    if-eqz p1, :cond_b1

    .line 26
    invoke-super {p0, p1, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    move-result p3

    if-eqz p3, :cond_af

    goto :goto_b1

    :cond_af
    move p3, v1

    goto :goto_b2

    :cond_b1
    :goto_b1
    move p3, v2

    :goto_b2
    if-eqz p1, :cond_bb

    .line 27
    iget-object p1, p0, Lb2/g;->e:Lb2/c;

    .line 28
    iget p1, p1, Lb2/c;->e:I

    if-eqz p1, :cond_c3

    goto :goto_c1

    .line 29
    :cond_bb
    iget-object p1, p0, Lb2/g;->e:Lb2/c;

    .line 30
    iget p1, p1, Lb2/c;->f:I

    if-eqz p1, :cond_c3

    :goto_c1
    move p1, v2

    goto :goto_c4

    :cond_c3
    move p1, v1

    :goto_c4
    if-nez p1, :cond_ce

    new-array p1, v2, [Landroid/animation/ValueAnimator;

    aput-object v0, p1, v1

    .line 31
    invoke-virtual {p0, p1}, Lb2/g;->b([Landroid/animation/ValueAnimator;)V

    return p3

    :cond_ce
    if-nez p2, :cond_db

    .line 32
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isPaused()Z

    move-result p1

    if-nez p1, :cond_d7

    goto :goto_db

    .line 33
    :cond_d7
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->resume()V

    goto :goto_de

    .line 34
    :cond_db
    :goto_db
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    :goto_de
    return p3

    nop

    :array_e0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_e8
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public isRunning()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Lb2/g;->f()Z

    move-result v0

    if-nez v0, :cond_f

    invoke-virtual {p0}, Lb2/g;->e()Z

    move-result v0

    if-eqz v0, :cond_d

    goto :goto_f

    :cond_d
    const/4 v0, 0x0

    goto :goto_10

    :cond_f
    :goto_f
    const/4 v0, 0x1

    :goto_10
    return v0
.end method

.method public j(Lc1/a;)Z
    .registers 3

    .line 1
    iget-object v0, p0, Lb2/g;->i:Ljava/util/List;

    if-eqz v0, :cond_1c

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1c

    .line 2
    iget-object v0, p0, Lb2/g;->i:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 3
    iget-object p1, p0, Lb2/g;->i:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_1a

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lb2/g;->i:Ljava/util/List;

    :cond_1a
    const/4 p1, 0x1

    return p1

    :cond_1c
    const/4 p1, 0x0

    return p1
.end method

.method public setAlpha(I)V
    .registers 2

    .line 1
    iput p1, p0, Lb2/g;->m:I

    .line 2
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .registers 3

    .line 1
    iget-object v0, p0, Lb2/g;->l:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 2
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public setVisible(ZZ)Z
    .registers 4

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lb2/g;->h(ZZZ)Z

    move-result p1

    return p1
.end method

.method public start()V
    .registers 3

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 1
    invoke-virtual {p0, v0, v0, v1}, Lb2/g;->i(ZZZ)Z

    return-void
.end method

.method public stop()V
    .registers 3

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-virtual {p0, v0, v1, v0}, Lb2/g;->i(ZZZ)Z

    return-void
.end method

###### Class b2.g.a (b2.g$a)
.class public final Lb2/g$a;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lb2/g;",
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
    check-cast p1, Lb2/g;

    .line 2
    invoke-virtual {p1}, Lb2/g;->c()F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 4

    .line 1
    check-cast p1, Lb2/g;

    check-cast p2, Ljava/lang/Float;

    .line 2
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    move-result p2

    .line 3
    iget v0, p1, Lb2/g;->k:F

    cmpl-float v0, v0, p2

    if-eqz v0, :cond_13

    .line 4
    iput p2, p1, Lb2/g;->k:F

    .line 5
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_13
    return-void
.end method
