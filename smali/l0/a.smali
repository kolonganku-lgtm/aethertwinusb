###### Class l0.a (l0.a)
.class public abstract Ll0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll0/a$a;,
        Ll0/a$b;
    }
.end annotation


# static fields
.field public static final t:I


# instance fields
.field public final d:Ll0/a$a;

.field public final e:Landroid/view/animation/Interpolator;

.field public final f:Landroid/view/View;

.field public g:Ljava/lang/Runnable;

.field public h:[F

.field public i:[F

.field public j:I

.field public k:I

.field public l:[F

.field public m:[F

.field public n:[F

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    invoke-static {}, Landroid/view/ViewConfiguration;->getTapTimeout()I

    move-result v0

    sput v0, Ll0/a;->t:I

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .registers 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ll0/a$a;

    invoke-direct {v0}, Ll0/a$a;-><init>()V

    iput-object v0, p0, Ll0/a;->d:Ll0/a$a;

    .line 3
    new-instance v1, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    iput-object v1, p0, Ll0/a;->e:Landroid/view/animation/Interpolator;

    const/4 v1, 0x2

    new-array v2, v1, [F

    .line 4
    fill-array-data v2, :array_8c

    iput-object v2, p0, Ll0/a;->h:[F

    new-array v2, v1, [F

    .line 5
    fill-array-data v2, :array_94

    iput-object v2, p0, Ll0/a;->i:[F

    new-array v2, v1, [F

    .line 6
    fill-array-data v2, :array_9c

    iput-object v2, p0, Ll0/a;->l:[F

    new-array v2, v1, [F

    .line 7
    fill-array-data v2, :array_a4

    iput-object v2, p0, Ll0/a;->m:[F

    new-array v1, v1, [F

    .line 8
    fill-array-data v1, :array_ac

    iput-object v1, p0, Ll0/a;->n:[F

    .line 9
    iput-object p1, p0, Ll0/a;->f:Landroid/view/View;

    .line 10
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    .line 11
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const v1, 0x44c4e000    # 1575.0f

    mul-float/2addr v1, p1

    const/high16 v2, 0x3f000000    # 0.5f

    add-float/2addr v1, v2

    float-to-int v1, v1

    const v3, 0x439d8000    # 315.0f

    mul-float/2addr p1, v3

    add-float/2addr p1, v2

    float-to-int p1, p1

    int-to-float v1, v1

    .line 12
    iget-object v2, p0, Ll0/a;->n:[F

    const/high16 v3, 0x447a0000    # 1000.0f

    div-float/2addr v1, v3

    const/4 v4, 0x0

    aput v1, v2, v4

    const/4 v5, 0x1

    .line 13
    aput v1, v2, v5

    int-to-float p1, p1

    .line 14
    iget-object v1, p0, Ll0/a;->m:[F

    div-float/2addr p1, v3

    aput p1, v1, v4

    .line 15
    aput p1, v1, v5

    .line 16
    iput v5, p0, Ll0/a;->j:I

    .line 17
    iget-object p1, p0, Ll0/a;->i:[F

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    aput v1, p1, v4

    .line 18
    aput v1, p1, v5

    .line 19
    iget-object p1, p0, Ll0/a;->h:[F

    const v1, 0x3e4ccccd    # 0.2f

    aput v1, p1, v4

    .line 20
    aput v1, p1, v5

    .line 21
    iget-object p1, p0, Ll0/a;->l:[F

    const v1, 0x3a83126f    # 0.001f

    aput v1, p1, v4

    .line 22
    aput v1, p1, v5

    .line 23
    sget p1, Ll0/a;->t:I

    .line 24
    iput p1, p0, Ll0/a;->k:I

    const/16 p1, 0x1f4

    .line 25
    iput p1, v0, Ll0/a$a;->a:I

    .line 26
    iput p1, v0, Ll0/a$a;->b:I

    return-void

    nop

    :array_8c
    .array-data 4
        0x0
        0x0
    .end array-data

    :array_94
    .array-data 4
        0x7f7fffff    # Float.MAX_VALUE
        0x7f7fffff    # Float.MAX_VALUE
    .end array-data

    :array_9c
    .array-data 4
        0x0
        0x0
    .end array-data

    :array_a4
    .array-data 4
        0x0
        0x0
    .end array-data

    :array_ac
    .array-data 4
        0x7f7fffff    # Float.MAX_VALUE
        0x7f7fffff    # Float.MAX_VALUE
    .end array-data
.end method

.method public static b(FFF)F
    .registers 4

    cmpl-float v0, p0, p2

    if-lez v0, :cond_5

    return p2

    :cond_5
    cmpg-float p2, p0, p1

    if-gez p2, :cond_a

    return p1

    :cond_a
    return p0
.end method


# virtual methods
.method public final a(IFFF)F
    .registers 8

    .line 1
    iget-object v0, p0, Ll0/a;->h:[F

    aget v0, v0, p1

    .line 2
    iget-object v1, p0, Ll0/a;->i:[F

    aget v1, v1, p1

    mul-float/2addr v0, p3

    const/4 v2, 0x0

    .line 3
    invoke-static {v0, v2, v1}, Ll0/a;->b(FFF)F

    move-result v0

    .line 4
    invoke-virtual {p0, p2, v0}, Ll0/a;->c(FF)F

    move-result v1

    sub-float/2addr p3, p2

    .line 5
    invoke-virtual {p0, p3, v0}, Ll0/a;->c(FF)F

    move-result p2

    sub-float/2addr p2, v1

    cmpg-float p3, p2, v2

    if-gez p3, :cond_25

    .line 6
    iget-object p3, p0, Ll0/a;->e:Landroid/view/animation/Interpolator;

    neg-float p2, p2

    invoke-interface {p3, p2}, Landroid/view/animation/Interpolator;->getInterpolation(F)F

    move-result p2

    neg-float p2, p2

    goto :goto_2f

    :cond_25
    cmpl-float p3, p2, v2

    if-lez p3, :cond_38

    .line 7
    iget-object p3, p0, Ll0/a;->e:Landroid/view/animation/Interpolator;

    invoke-interface {p3, p2}, Landroid/view/animation/Interpolator;->getInterpolation(F)F

    move-result p2

    :goto_2f
    const/high16 p3, -0x40800000    # -1.0f

    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    invoke-static {p2, p3, v0}, Ll0/a;->b(FFF)F

    move-result p2

    goto :goto_39

    :cond_38
    move p2, v2

    :goto_39
    cmpl-float p3, p2, v2

    if-nez p3, :cond_3e

    return v2

    .line 9
    :cond_3e
    iget-object v0, p0, Ll0/a;->l:[F

    aget v0, v0, p1

    .line 10
    iget-object v1, p0, Ll0/a;->m:[F

    aget v1, v1, p1

    .line 11
    iget-object v2, p0, Ll0/a;->n:[F

    aget p1, v2, p1

    mul-float/2addr v0, p4

    if-lez p3, :cond_53

    mul-float/2addr p2, v0

    .line 12
    invoke-static {p2, v1, p1}, Ll0/a;->b(FFF)F

    move-result p1

    return p1

    :cond_53
    neg-float p2, p2

    mul-float/2addr p2, v0

    .line 13
    invoke-static {p2, v1, p1}, Ll0/a;->b(FFF)F

    move-result p1

    neg-float p1, p1

    return p1
.end method

.method public final c(FF)F
    .registers 8

    const/4 v0, 0x0

    cmpl-float v1, p2, v0

    if-nez v1, :cond_6

    return v0

    .line 1
    :cond_6
    iget v1, p0, Ll0/a;->j:I

    const/4 v2, 0x1

    if-eqz v1, :cond_18

    if-eq v1, v2, :cond_18

    const/4 v2, 0x2

    if-eq v1, v2, :cond_11

    goto :goto_2c

    :cond_11
    cmpg-float v1, p1, v0

    if-gez v1, :cond_2c

    neg-float p2, p2

    div-float/2addr p1, p2

    return p1

    :cond_18
    cmpg-float v3, p1, p2

    if-gez v3, :cond_2c

    cmpl-float v3, p1, v0

    const/high16 v4, 0x3f800000    # 1.0f

    if-ltz v3, :cond_25

    div-float/2addr p1, p2

    sub-float/2addr v4, p1

    return v4

    .line 2
    :cond_25
    iget-boolean p1, p0, Ll0/a;->r:Z

    if-eqz p1, :cond_2c

    if-ne v1, v2, :cond_2c

    return v4

    :cond_2c
    :goto_2c
    return v0
.end method

.method public final d()V
    .registers 7

    .line 1
    iget-boolean v0, p0, Ll0/a;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    .line 2
    iput-boolean v1, p0, Ll0/a;->r:Z

    goto :goto_2a

    .line 3
    :cond_8
    iget-object v0, p0, Ll0/a;->d:Ll0/a$a;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v2

    .line 5
    iget-wide v4, v0, Ll0/a$a;->e:J

    sub-long v4, v2, v4

    long-to-int v4, v4

    iget v5, v0, Ll0/a$a;->b:I

    if-le v4, v5, :cond_1c

    move v1, v5

    goto :goto_20

    :cond_1c
    if-gez v4, :cond_1f

    goto :goto_20

    :cond_1f
    move v1, v4

    :goto_20
    iput v1, v0, Ll0/a$a;->k:I

    .line 6
    invoke-virtual {v0, v2, v3}, Ll0/a$a;->a(J)F

    move-result v1

    iput v1, v0, Ll0/a$a;->j:F

    .line 7
    iput-wide v2, v0, Ll0/a$a;->i:J

    :goto_2a
    return-void
.end method

.method public e()Z
    .registers 10

    .line 1
    iget-object v0, p0, Ll0/a;->d:Ll0/a$a;

    .line 2
    iget v1, v0, Ll0/a$a;->d:F

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v2

    div-float/2addr v1, v2

    float-to-int v1, v1

    .line 3
    iget v0, v0, Ll0/a$a;->c:F

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v2

    div-float/2addr v0, v2

    float-to-int v0, v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_53

    .line 4
    move-object v4, p0

    check-cast v4, Ll0/c;

    .line 5
    iget-object v4, v4, Ll0/c;->u:Landroid/widget/ListView;

    .line 6
    invoke-virtual {v4}, Landroid/widget/ListView;->getCount()I

    move-result v5

    if-nez v5, :cond_23

    :cond_21
    :goto_21
    move v1, v3

    goto :goto_51

    .line 7
    :cond_23
    invoke-virtual {v4}, Landroid/widget/ListView;->getChildCount()I

    move-result v6

    .line 8
    invoke-virtual {v4}, Landroid/widget/ListView;->getFirstVisiblePosition()I

    move-result v7

    add-int v8, v7, v6

    if-lez v1, :cond_41

    if-lt v8, v5, :cond_50

    sub-int/2addr v6, v2

    .line 9
    invoke-virtual {v4, v6}, Landroid/widget/ListView;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v1

    invoke-virtual {v4}, Landroid/widget/ListView;->getHeight()I

    move-result v4

    if-gt v1, v4, :cond_50

    goto :goto_21

    :cond_41
    if-gez v1, :cond_21

    if-gtz v7, :cond_50

    .line 11
    invoke-virtual {v4, v3}, Landroid/widget/ListView;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v1

    if-ltz v1, :cond_50

    goto :goto_21

    :cond_50
    move v1, v2

    :goto_51
    if-nez v1, :cond_54

    :cond_53
    move v2, v3

    :cond_54
    return v2
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .registers 8

    .line 1
    iget-boolean v0, p0, Ll0/a;->s:Z

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    .line 2
    :cond_6
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_1a

    if-eq v0, v2, :cond_16

    const/4 v3, 0x2

    if-eq v0, v3, :cond_1e

    const/4 p1, 0x3

    if-eq v0, p1, :cond_16

    goto :goto_7f

    .line 3
    :cond_16
    invoke-virtual {p0}, Ll0/a;->d()V

    goto :goto_7f

    .line 4
    :cond_1a
    iput-boolean v2, p0, Ll0/a;->q:Z

    .line 5
    iput-boolean v1, p0, Ll0/a;->o:Z

    .line 6
    :cond_1e
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v3

    int-to-float v3, v3

    iget-object v4, p0, Ll0/a;->f:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    move-result v4

    int-to-float v4, v4

    .line 7
    invoke-virtual {p0, v1, v0, v3, v4}, Ll0/a;->a(IFFF)F

    move-result v0

    .line 8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p1, p1

    iget-object v3, p0, Ll0/a;->f:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    int-to-float v3, v3

    .line 9
    invoke-virtual {p0, v2, p2, p1, v3}, Ll0/a;->a(IFFF)F

    move-result p1

    .line 10
    iget-object p2, p0, Ll0/a;->d:Ll0/a$a;

    .line 11
    iput v0, p2, Ll0/a$a;->c:F

    .line 12
    iput p1, p2, Ll0/a$a;->d:F

    .line 13
    iget-boolean p1, p0, Ll0/a;->r:Z

    if-nez p1, :cond_7f

    invoke-virtual {p0}, Ll0/a;->e()Z

    move-result p1

    if-eqz p1, :cond_7f

    .line 14
    iget-object p1, p0, Ll0/a;->g:Ljava/lang/Runnable;

    if-nez p1, :cond_61

    .line 15
    new-instance p1, Ll0/a$b;

    invoke-direct {p1, p0}, Ll0/a$b;-><init>(Ll0/a;)V

    iput-object p1, p0, Ll0/a;->g:Ljava/lang/Runnable;

    .line 16
    :cond_61
    iput-boolean v2, p0, Ll0/a;->r:Z

    .line 17
    iput-boolean v2, p0, Ll0/a;->p:Z

    .line 18
    iget-boolean p1, p0, Ll0/a;->o:Z

    if-nez p1, :cond_78

    iget p1, p0, Ll0/a;->k:I

    if-lez p1, :cond_78

    .line 19
    iget-object p2, p0, Ll0/a;->f:Landroid/view/View;

    iget-object v0, p0, Ll0/a;->g:Ljava/lang/Runnable;

    int-to-long v3, p1

    sget-object p1, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 20
    invoke-virtual {p2, v0, v3, v4}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    goto :goto_7d

    .line 21
    :cond_78
    iget-object p1, p0, Ll0/a;->g:Ljava/lang/Runnable;

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 22
    :goto_7d
    iput-boolean v2, p0, Ll0/a;->o:Z

    :cond_7f
    :goto_7f
    return v1
.end method

###### Class l0.a.C0063a (l0.a$a)
.class public Ll0/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:F

.field public d:F

.field public e:J

.field public f:J

.field public g:I

.field public h:I

.field public i:J

.field public j:F

.field public k:I


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v0, -0x8000000000000000L

    .line 2
    iput-wide v0, p0, Ll0/a$a;->e:J

    const-wide/16 v0, -0x1

    .line 3
    iput-wide v0, p0, Ll0/a$a;->i:J

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Ll0/a$a;->f:J

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ll0/a$a;->g:I

    .line 6
    iput v0, p0, Ll0/a$a;->h:I

    return-void
.end method


# virtual methods
.method public final a(J)F
    .registers 11

    .line 1
    iget-wide v0, p0, Ll0/a$a;->e:J

    cmp-long v2, p1, v0

    const/4 v3, 0x0

    if-gez v2, :cond_8

    return v3

    .line 2
    :cond_8
    iget-wide v4, p0, Ll0/a$a;->i:J

    const-wide/16 v6, 0x0

    cmp-long v2, v4, v6

    const/high16 v6, 0x3f800000    # 1.0f

    if-ltz v2, :cond_28

    cmp-long v2, p1, v4

    if-gez v2, :cond_17

    goto :goto_28

    :cond_17
    sub-long/2addr p1, v4

    .line 3
    iget v0, p0, Ll0/a$a;->j:F

    sub-float v1, v6, v0

    long-to-float p1, p1

    iget p2, p0, Ll0/a$a;->k:I

    int-to-float p2, p2

    div-float/2addr p1, p2

    .line 4
    invoke-static {p1, v3, v6}, Ll0/a;->b(FFF)F

    move-result p1

    mul-float/2addr p1, v0

    add-float/2addr p1, v1

    return p1

    :cond_28
    :goto_28
    sub-long/2addr p1, v0

    const/high16 v0, 0x3f000000    # 0.5f

    long-to-float p1, p1

    .line 5
    iget p2, p0, Ll0/a$a;->a:I

    int-to-float p2, p2

    div-float/2addr p1, p2

    invoke-static {p1, v3, v6}, Ll0/a;->b(FFF)F

    move-result p1

    mul-float/2addr p1, v0

    return p1
.end method

###### Class l0.a.b (l0.a$b)
.class public Ll0/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic d:Ll0/a;


# direct methods
.method public constructor <init>(Ll0/a;)V
    .registers 2

    .line 1
    iput-object p1, p0, Ll0/a$b;->d:Ll0/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 16

    .line 1
    iget-object v0, p0, Ll0/a$b;->d:Ll0/a;

    iget-boolean v1, v0, Ll0/a;->r:Z

    if-nez v1, :cond_7

    return-void

    .line 2
    :cond_7
    iget-boolean v1, v0, Ll0/a;->p:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_27

    .line 3
    iput-boolean v2, v0, Ll0/a;->p:Z

    .line 4
    iget-object v0, v0, Ll0/a;->d:Ll0/a$a;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v3

    iput-wide v3, v0, Ll0/a$a;->e:J

    const-wide/16 v5, -0x1

    .line 6
    iput-wide v5, v0, Ll0/a$a;->i:J

    .line 7
    iput-wide v3, v0, Ll0/a$a;->f:J

    const/high16 v1, 0x3f000000    # 0.5f

    .line 8
    iput v1, v0, Ll0/a$a;->j:F

    .line 9
    iput v2, v0, Ll0/a$a;->g:I

    .line 10
    iput v2, v0, Ll0/a$a;->h:I

    .line 11
    :cond_27
    iget-object v0, p0, Ll0/a$b;->d:Ll0/a;

    iget-object v0, v0, Ll0/a;->d:Ll0/a$a;

    .line 12
    iget-wide v3, v0, Ll0/a$a;->i:J

    const-wide/16 v5, 0x0

    cmp-long v1, v3, v5

    if-lez v1, :cond_43

    .line 13
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v3

    iget-wide v7, v0, Ll0/a$a;->i:J

    iget v1, v0, Ll0/a$a;->k:I

    int-to-long v9, v1

    add-long/2addr v7, v9

    cmp-long v1, v3, v7

    if-lez v1, :cond_43

    const/4 v1, 0x1

    goto :goto_44

    :cond_43
    move v1, v2

    :goto_44
    if-nez v1, :cond_b4

    .line 14
    iget-object v1, p0, Ll0/a$b;->d:Ll0/a;

    invoke-virtual {v1}, Ll0/a;->e()Z

    move-result v1

    if-nez v1, :cond_4f

    goto :goto_b4

    .line 15
    :cond_4f
    iget-object v1, p0, Ll0/a$b;->d:Ll0/a;

    iget-boolean v3, v1, Ll0/a;->q:Z

    if-eqz v3, :cond_6f

    .line 16
    iput-boolean v2, v1, Ll0/a;->q:Z

    .line 17
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v9

    const/4 v11, 0x3

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-wide v7, v9

    .line 19
    invoke-static/range {v7 .. v14}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v2

    .line 20
    iget-object v1, v1, Ll0/a;->f:Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 21
    invoke-virtual {v2}, Landroid/view/MotionEvent;->recycle()V

    .line 22
    :cond_6f
    iget-wide v1, v0, Ll0/a$a;->f:J

    cmp-long v1, v1, v5

    if-eqz v1, :cond_ac

    .line 23
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v1

    .line 24
    invoke-virtual {v0, v1, v2}, Ll0/a$a;->a(J)F

    move-result v3

    const/high16 v4, -0x3f800000    # -4.0f

    mul-float/2addr v4, v3

    mul-float/2addr v4, v3

    const/high16 v5, 0x40800000    # 4.0f

    mul-float/2addr v3, v5

    add-float/2addr v3, v4

    .line 25
    iget-wide v4, v0, Ll0/a$a;->f:J

    sub-long v4, v1, v4

    .line 26
    iput-wide v1, v0, Ll0/a$a;->f:J

    long-to-float v1, v4

    mul-float/2addr v1, v3

    .line 27
    iget v2, v0, Ll0/a$a;->c:F

    mul-float/2addr v2, v1

    float-to-int v2, v2

    iput v2, v0, Ll0/a$a;->g:I

    .line 28
    iget v2, v0, Ll0/a$a;->d:F

    mul-float/2addr v1, v2

    float-to-int v1, v1

    iput v1, v0, Ll0/a$a;->h:I

    .line 29
    iget-object v0, p0, Ll0/a$b;->d:Ll0/a;

    check-cast v0, Ll0/c;

    .line 30
    iget-object v0, v0, Ll0/c;->u:Landroid/widget/ListView;

    .line 31
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->scrollListBy(I)V

    .line 32
    iget-object v0, p0, Ll0/a$b;->d:Ll0/a;

    iget-object v0, v0, Ll0/a;->f:Landroid/view/View;

    sget-object v1, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    return-void

    .line 34
    :cond_ac
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Cannot compute scroll delta before calling start()"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 35
    :cond_b4
    :goto_b4
    iget-object v0, p0, Ll0/a$b;->d:Ll0/a;

    iput-boolean v2, v0, Ll0/a;->r:Z

    return-void
.end method
