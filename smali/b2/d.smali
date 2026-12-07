###### Class b2.d (b2.d)
.class public final Lb2/d;
.super Lb2/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lb2/c;",
        ">",
        "Lb2/g;"
    }
.end annotation


# static fields
.field public static final t:Lr0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr0/c<",
            "Lb2/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public o:Lb2/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb2/h<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final p:Lr0/e;

.field public final q:Lr0/d;

.field public r:F

.field public s:Z


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Lb2/d$a;

    const-string v1, "indicatorLevel"

    invoke-direct {v0, v1}, Lb2/d$a;-><init>(Ljava/lang/String;)V

    sput-object v0, Lb2/d;->t:Lr0/c;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb2/c;Lb2/h;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lb2/c;",
            "Lb2/h<",
            "TS;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lb2/g;-><init>(Landroid/content/Context;Lb2/c;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lb2/d;->s:Z

    .line 3
    iput-object p3, p0, Lb2/d;->o:Lb2/h;

    .line 4
    iput-object p0, p3, Lb2/h;->b:Lb2/g;

    .line 5
    new-instance p2, Lr0/e;

    invoke-direct {p2}, Lr0/e;-><init>()V

    iput-object p2, p0, Lb2/d;->p:Lr0/e;

    const/high16 p3, 0x3f800000    # 1.0f

    float-to-double v0, p3

    .line 6
    iput-wide v0, p2, Lr0/e;->b:D

    .line 7
    iput-boolean p1, p2, Lr0/e;->c:Z

    const/high16 p1, 0x42480000    # 50.0f

    .line 8
    invoke-virtual {p2, p1}, Lr0/e;->a(F)Lr0/e;

    .line 9
    new-instance p1, Lr0/d;

    sget-object v0, Lb2/d;->t:Lr0/c;

    invoke-direct {p1, p0, v0}, Lr0/d;-><init>(Ljava/lang/Object;Lr0/c;)V

    iput-object p1, p0, Lb2/d;->q:Lr0/d;

    .line 10
    iput-object p2, p1, Lr0/d;->r:Lr0/e;

    .line 11
    iget p1, p0, Lb2/g;->k:F

    cmpl-float p1, p1, p3

    if-eqz p1, :cond_33

    .line 12
    iput p3, p0, Lb2/g;->k:F

    .line 13
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_33
    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .registers 10

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 2
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/Rect;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4a

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v1

    if-eqz v1, :cond_4a

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    move-result v0

    if-nez v0, :cond_1c

    goto :goto_4a

    .line 3
    :cond_1c
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 4
    iget-object v0, p0, Lb2/d;->o:Lb2/h;

    invoke-virtual {p0}, Lb2/g;->c()F

    move-result v1

    invoke-virtual {v0, p1, v1}, Lb2/h;->d(Landroid/graphics/Canvas;F)V

    .line 5
    iget-object v0, p0, Lb2/d;->o:Lb2/h;

    iget-object v1, p0, Lb2/g;->l:Landroid/graphics/Paint;

    invoke-virtual {v0, p1, v1}, Lb2/h;->b(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    .line 6
    iget-object v0, p0, Lb2/g;->e:Lb2/c;

    iget-object v0, v0, Lb2/c;->c:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    .line 7
    iget v1, p0, Lb2/g;->m:I

    .line 8
    invoke-static {v0, v1}, Lu0/a;->a(II)I

    move-result v7

    .line 9
    iget-object v2, p0, Lb2/d;->o:Lb2/h;

    iget-object v4, p0, Lb2/g;->l:Landroid/graphics/Paint;

    const/4 v5, 0x0

    .line 10
    iget v6, p0, Lb2/d;->r:F

    move-object v3, p1

    .line 11
    invoke-virtual/range {v2 .. v7}, Lb2/h;->a(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V

    .line 12
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    :cond_4a
    :goto_4a
    return-void
.end method

.method public getIntrinsicHeight()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/d;->o:Lb2/h;

    invoke-virtual {v0}, Lb2/h;->c()I

    move-result v0

    return v0
.end method

.method public getIntrinsicWidth()I
    .registers 2

    .line 1
    iget-object v0, p0, Lb2/d;->o:Lb2/h;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, -0x1

    return v0
.end method

.method public i(ZZZ)Z
    .registers 5

    .line 1
    invoke-super {p0, p1, p2, p3}, Lb2/g;->i(ZZZ)Z

    move-result p1

    .line 2
    iget-object p2, p0, Lb2/g;->f:Lb2/a;

    iget-object p3, p0, Lb2/g;->d:Landroid/content/Context;

    .line 3
    invoke-virtual {p3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p3

    invoke-virtual {p2, p3}, Lb2/a;->a(Landroid/content/ContentResolver;)F

    move-result p2

    const/4 p3, 0x0

    cmpl-float p3, p2, p3

    if-nez p3, :cond_19

    const/4 p2, 0x1

    .line 4
    iput-boolean p2, p0, Lb2/d;->s:Z

    goto :goto_24

    :cond_19
    const/4 p3, 0x0

    .line 5
    iput-boolean p3, p0, Lb2/d;->s:Z

    .line 6
    iget-object p3, p0, Lb2/d;->p:Lr0/e;

    const/high16 v0, 0x42480000    # 50.0f

    div-float/2addr v0, p2

    invoke-virtual {p3, v0}, Lr0/e;->a(F)Lr0/e;

    :goto_24
    return p1
.end method

.method public jumpToCurrentState()V
    .registers 3

    .line 1
    iget-object v0, p0, Lb2/d;->q:Lr0/d;

    invoke-virtual {v0}, Lr0/b;->b()V

    .line 2
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLevel()I

    move-result v0

    int-to-float v0, v0

    const v1, 0x461c4000    # 10000.0f

    div-float/2addr v0, v1

    .line 3
    iput v0, p0, Lb2/d;->r:F

    .line 4
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public onLevelChange(I)Z
    .registers 9

    .line 1
    iget-boolean v0, p0, Lb2/d;->s:Z

    const v1, 0x461c4000    # 10000.0f

    const/4 v2, 0x1

    if-eqz v0, :cond_16

    .line 2
    iget-object v0, p0, Lb2/d;->q:Lr0/d;

    invoke-virtual {v0}, Lr0/b;->b()V

    int-to-float p1, p1

    div-float/2addr p1, v1

    .line 3
    iput p1, p0, Lb2/d;->r:F

    .line 4
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    goto/16 :goto_c3

    .line 5
    :cond_16
    iget-object v0, p0, Lb2/d;->q:Lr0/d;

    .line 6
    iget v3, p0, Lb2/d;->r:F

    mul-float/2addr v3, v1

    .line 7
    iput v3, v0, Lr0/b;->b:F

    .line 8
    iput-boolean v2, v0, Lr0/b;->c:Z

    int-to-float p1, p1

    .line 9
    iget-boolean v1, v0, Lr0/b;->f:Z

    if-eqz v1, :cond_28

    .line 10
    iput p1, v0, Lr0/d;->s:F

    goto/16 :goto_c3

    .line 11
    :cond_28
    iget-object v1, v0, Lr0/d;->r:Lr0/e;

    if-nez v1, :cond_33

    .line 12
    new-instance v1, Lr0/e;

    invoke-direct {v1, p1}, Lr0/e;-><init>(F)V

    iput-object v1, v0, Lr0/d;->r:Lr0/e;

    .line 13
    :cond_33
    iget-object v1, v0, Lr0/d;->r:Lr0/e;

    float-to-double v3, p1

    .line 14
    iput-wide v3, v1, Lr0/e;->i:D

    double-to-float p1, v3

    float-to-double v3, p1

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    float-to-double v5, p1

    cmpl-double v5, v3, v5

    if-gtz v5, :cond_d4

    .line 15
    iget v5, v0, Lr0/b;->g:F

    float-to-double v5, v5

    cmpg-double v3, v3, v5

    if-ltz v3, :cond_cc

    .line 16
    iget v3, v0, Lr0/b;->i:F

    const/high16 v4, 0x3f400000    # 0.75f

    mul-float/2addr v3, v4

    float-to-double v3, v3

    .line 17
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(D)D

    move-result-wide v3

    iput-wide v3, v1, Lr0/e;->d:D

    const-wide v5, 0x404f400000000000L    # 62.5

    mul-double/2addr v3, v5

    .line 18
    iput-wide v3, v1, Lr0/e;->e:D

    .line 19
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    if-ne v1, v3, :cond_c4

    .line 20
    iget-boolean v1, v0, Lr0/b;->f:Z

    if-nez v1, :cond_c3

    if-nez v1, :cond_c3

    .line 21
    iput-boolean v2, v0, Lr0/b;->f:Z

    .line 22
    iget-boolean v1, v0, Lr0/b;->c:Z

    if-nez v1, :cond_7d

    .line 23
    iget-object v1, v0, Lr0/b;->e:Lr0/c;

    iget-object v3, v0, Lr0/b;->d:Ljava/lang/Object;

    invoke-virtual {v1, v3}, Lr0/c;->a(Ljava/lang/Object;)F

    move-result v1

    .line 24
    iput v1, v0, Lr0/b;->b:F

    .line 25
    :cond_7d
    iget v1, v0, Lr0/b;->b:F

    cmpl-float p1, v1, p1

    if-gtz p1, :cond_bb

    iget p1, v0, Lr0/b;->g:F

    cmpg-float p1, v1, p1

    if-ltz p1, :cond_bb

    .line 26
    invoke-static {}, Lr0/a;->a()Lr0/a;

    move-result-object p1

    .line 27
    iget-object v1, p1, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-nez v1, :cond_ad

    .line 28
    iget-object v1, p1, Lr0/a;->d:Lr0/a$c;

    if-nez v1, :cond_a2

    .line 29
    new-instance v1, Lr0/a$d;

    iget-object v3, p1, Lr0/a;->c:Lr0/a$a;

    invoke-direct {v1, v3}, Lr0/a$d;-><init>(Lr0/a$a;)V

    iput-object v1, p1, Lr0/a;->d:Lr0/a$c;

    .line 30
    :cond_a2
    iget-object v1, p1, Lr0/a;->d:Lr0/a$c;

    .line 31
    check-cast v1, Lr0/a$d;

    .line 32
    iget-object v3, v1, Lr0/a$d;->b:Landroid/view/Choreographer;

    iget-object v1, v1, Lr0/a$d;->c:Landroid/view/Choreographer$FrameCallback;

    invoke-virtual {v3, v1}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 33
    :cond_ad
    iget-object v1, p1, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c3

    .line 34
    iget-object p1, p1, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c3

    .line 35
    :cond_bb
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Starting value need to be in between min value and max value"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c3
    :goto_c3
    return v2

    .line 36
    :cond_c4
    new-instance p1, Landroid/util/AndroidRuntimeException;

    const-string v0, "Animations may only be started on the main thread"

    invoke-direct {p1, v0}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 37
    :cond_cc
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Final position of the spring cannot be less than the min value."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 38
    :cond_d4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Final position of the spring cannot be greater than the max value."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

###### Class b2.d.a (b2.d$a)
.class public final Lb2/d$a;
.super Lr0/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lr0/c<",
        "Lb2/d;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Lr0/c;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)F
    .registers 3

    .line 1
    check-cast p1, Lb2/d;

    .line 2
    iget p1, p1, Lb2/d;->r:F

    const v0, 0x461c4000    # 10000.0f

    mul-float/2addr p1, v0

    return p1
.end method

.method public b(Ljava/lang/Object;F)V
    .registers 4

    .line 1
    check-cast p1, Lb2/d;

    const v0, 0x461c4000    # 10000.0f

    div-float/2addr p2, v0

    .line 2
    iput p2, p1, Lb2/d;->r:F

    .line 3
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method
