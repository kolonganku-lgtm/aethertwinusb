###### Class r0.b (r0.b)
.class public abstract Lr0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/a$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr0/b$j;,
        Lr0/b$i;,
        Lr0/b$h;,
        Lr0/b$k;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lr0/b<",
        "TT;>;>",
        "Ljava/lang/Object;",
        "Lr0/a$b;"
    }
.end annotation


# static fields
.field public static final l:Lr0/b$k;

.field public static final m:Lr0/b$k;

.field public static final n:Lr0/b$k;

.field public static final o:Lr0/b$k;

.field public static final p:Lr0/b$k;

.field public static final q:Lr0/b$k;


# instance fields
.field public a:F

.field public b:F

.field public c:Z

.field public final d:Ljava/lang/Object;

.field public final e:Lr0/c;

.field public f:Z

.field public g:F

.field public h:J

.field public i:F

.field public final j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lr0/b$i;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lr0/b$j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Lr0/b$c;

    const-string v1, "scaleX"

    invoke-direct {v0, v1}, Lr0/b$c;-><init>(Ljava/lang/String;)V

    sput-object v0, Lr0/b;->l:Lr0/b$k;

    .line 2
    new-instance v0, Lr0/b$d;

    const-string v1, "scaleY"

    invoke-direct {v0, v1}, Lr0/b$d;-><init>(Ljava/lang/String;)V

    sput-object v0, Lr0/b;->m:Lr0/b$k;

    .line 3
    new-instance v0, Lr0/b$e;

    const-string v1, "rotation"

    invoke-direct {v0, v1}, Lr0/b$e;-><init>(Ljava/lang/String;)V

    sput-object v0, Lr0/b;->n:Lr0/b$k;

    .line 4
    new-instance v0, Lr0/b$f;

    const-string v1, "rotationX"

    invoke-direct {v0, v1}, Lr0/b$f;-><init>(Ljava/lang/String;)V

    sput-object v0, Lr0/b;->o:Lr0/b$k;

    .line 5
    new-instance v0, Lr0/b$g;

    const-string v1, "rotationY"

    invoke-direct {v0, v1}, Lr0/b$g;-><init>(Ljava/lang/String;)V

    sput-object v0, Lr0/b;->p:Lr0/b$k;

    .line 6
    new-instance v0, Lr0/b$a;

    const-string v1, "alpha"

    invoke-direct {v0, v1}, Lr0/b$a;-><init>(Ljava/lang/String;)V

    sput-object v0, Lr0/b;->q:Lr0/b$k;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lr0/c;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(TK;",
            "Lr0/c<",
            "TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lr0/b;->a:F

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    iput v0, p0, Lr0/b;->b:F

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lr0/b;->c:Z

    .line 5
    iput-boolean v0, p0, Lr0/b;->f:Z

    const v0, -0x800001

    .line 6
    iput v0, p0, Lr0/b;->g:F

    const-wide/16 v0, 0x0

    .line 7
    iput-wide v0, p0, Lr0/b;->h:J

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lr0/b;->j:Ljava/util/ArrayList;

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lr0/b;->k:Ljava/util/ArrayList;

    .line 10
    iput-object p1, p0, Lr0/b;->d:Ljava/lang/Object;

    .line 11
    iput-object p2, p0, Lr0/b;->e:Lr0/c;

    .line 12
    sget-object p1, Lr0/b;->n:Lr0/b$k;

    if-eq p2, p1, :cond_52

    sget-object p1, Lr0/b;->o:Lr0/b$k;

    if-eq p2, p1, :cond_52

    sget-object p1, Lr0/b;->p:Lr0/b$k;

    if-ne p2, p1, :cond_38

    goto :goto_52

    .line 13
    :cond_38
    sget-object p1, Lr0/b;->q:Lr0/b$k;

    const/high16 v0, 0x3b800000    # 0.00390625f

    if-ne p2, p1, :cond_41

    .line 14
    iput v0, p0, Lr0/b;->i:F

    goto :goto_57

    .line 15
    :cond_41
    sget-object p1, Lr0/b;->l:Lr0/b$k;

    if-eq p2, p1, :cond_4f

    sget-object p1, Lr0/b;->m:Lr0/b$k;

    if-ne p2, p1, :cond_4a

    goto :goto_4f

    :cond_4a
    const/high16 p1, 0x3f800000    # 1.0f

    .line 16
    iput p1, p0, Lr0/b;->i:F

    goto :goto_57

    .line 17
    :cond_4f
    :goto_4f
    iput v0, p0, Lr0/b;->i:F

    goto :goto_57

    :cond_52
    :goto_52
    const p1, 0x3dcccccd    # 0.1f

    .line 18
    iput p1, p0, Lr0/b;->i:F

    :goto_57
    return-void
.end method

.method public static d(Ljava/util/ArrayList;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/ArrayList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_6
    if-ltz v0, :cond_14

    .line 2
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_11

    .line 3
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_11
    add-int/lit8 v0, v0, -0x1

    goto :goto_6

    :cond_14
    return-void
.end method


# virtual methods
.method public a(J)Z
    .registers 27

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    .line 1
    iget-wide v3, v0, Lr0/b;->h:J

    const-wide/16 v5, 0x0

    cmp-long v5, v3, v5

    const/4 v6, 0x0

    if-nez v5, :cond_15

    .line 2
    iput-wide v1, v0, Lr0/b;->h:J

    .line 3
    iget v1, v0, Lr0/b;->b:F

    invoke-virtual {v0, v1}, Lr0/b;->e(F)V

    return v6

    :cond_15
    sub-long v12, v1, v3

    .line 4
    iput-wide v1, v0, Lr0/b;->h:J

    .line 5
    move-object v1, v0

    check-cast v1, Lr0/d;

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 6
    iget v4, v1, Lr0/d;->s:F

    const v5, 0x7f7fffff    # Float.MAX_VALUE

    cmpl-float v4, v4, v5

    if-eqz v4, :cond_60

    .line 7
    iget-object v14, v1, Lr0/d;->r:Lr0/e;

    .line 8
    iget-wide v7, v14, Lr0/e;->i:D

    .line 9
    iget v4, v1, Lr0/b;->b:F

    float-to-double v7, v4

    iget v4, v1, Lr0/b;->a:F

    float-to-double v9, v4

    const-wide/16 v15, 0x2

    div-long v22, v12, v15

    move-wide v15, v7

    move-wide/from16 v17, v9

    move-wide/from16 v19, v22

    invoke-virtual/range {v14 .. v20}, Lr0/e;->b(DDJ)Lr0/b$h;

    move-result-object v4

    .line 10
    iget-object v7, v1, Lr0/d;->r:Lr0/e;

    iget v8, v1, Lr0/d;->s:F

    float-to-double v8, v8

    .line 11
    iput-wide v8, v7, Lr0/e;->i:D

    .line 12
    iput v5, v1, Lr0/d;->s:F

    .line 13
    iget v8, v4, Lr0/b$h;->a:F

    float-to-double v8, v8

    iget v4, v4, Lr0/b$h;->b:F

    float-to-double v10, v4

    move-object/from16 v17, v7

    move-wide/from16 v18, v8

    move-wide/from16 v20, v10

    invoke-virtual/range {v17 .. v23}, Lr0/e;->b(DDJ)Lr0/b$h;

    move-result-object v4

    .line 14
    iget v7, v4, Lr0/b$h;->a:F

    iput v7, v1, Lr0/b;->b:F

    .line 15
    iget v4, v4, Lr0/b$h;->b:F

    iput v4, v1, Lr0/b;->a:F

    goto :goto_74

    .line 16
    :cond_60
    iget-object v7, v1, Lr0/d;->r:Lr0/e;

    iget v4, v1, Lr0/b;->b:F

    float-to-double v8, v4

    iget v4, v1, Lr0/b;->a:F

    float-to-double v10, v4

    invoke-virtual/range {v7 .. v13}, Lr0/e;->b(DDJ)Lr0/b$h;

    move-result-object v4

    .line 17
    iget v7, v4, Lr0/b$h;->a:F

    iput v7, v1, Lr0/b;->b:F

    .line 18
    iget v4, v4, Lr0/b$h;->b:F

    iput v4, v1, Lr0/b;->a:F

    .line 19
    :goto_74
    iget v4, v1, Lr0/b;->b:F

    iget v7, v1, Lr0/b;->g:F

    invoke-static {v4, v7}, Ljava/lang/Math;->max(FF)F

    move-result v4

    iput v4, v1, Lr0/b;->b:F

    .line 20
    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    move-result v4

    iput v4, v1, Lr0/b;->b:F

    .line 21
    iget v7, v1, Lr0/b;->a:F

    .line 22
    iget-object v8, v1, Lr0/d;->r:Lr0/e;

    invoke-static {v8}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    move-result v7

    float-to-double v9, v7

    iget-wide v11, v8, Lr0/e;->e:D

    cmpg-double v7, v9, v11

    if-gez v7, :cond_a7

    .line 24
    iget-wide v9, v8, Lr0/e;->i:D

    double-to-float v7, v9

    sub-float/2addr v4, v7

    .line 25
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    float-to-double v9, v4

    iget-wide v7, v8, Lr0/e;->d:D

    cmpg-double v4, v9, v7

    if-gez v4, :cond_a7

    move v4, v3

    goto :goto_a8

    :cond_a7
    move v4, v6

    :goto_a8
    if-eqz v4, :cond_b4

    .line 26
    iget-object v4, v1, Lr0/d;->r:Lr0/e;

    .line 27
    iget-wide v7, v4, Lr0/e;->i:D

    double-to-float v4, v7

    .line 28
    iput v4, v1, Lr0/b;->b:F

    .line 29
    iput v2, v1, Lr0/b;->a:F

    goto :goto_b5

    :cond_b4
    move v3, v6

    .line 30
    :goto_b5
    iget v1, v0, Lr0/b;->b:F

    invoke-static {v1, v5}, Ljava/lang/Math;->min(FF)F

    move-result v1

    iput v1, v0, Lr0/b;->b:F

    .line 31
    iget v2, v0, Lr0/b;->g:F

    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    move-result v1

    iput v1, v0, Lr0/b;->b:F

    .line 32
    invoke-virtual {v0, v1}, Lr0/b;->e(F)V

    if-eqz v3, :cond_cd

    .line 33
    invoke-virtual {v0, v6}, Lr0/b;->c(Z)V

    :cond_cd
    return v3
.end method

.method public b()V
    .registers 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-ne v0, v1, :cond_13

    .line 2
    iget-boolean v0, p0, Lr0/b;->f:Z

    if-eqz v0, :cond_12

    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, v0}, Lr0/b;->c(Z)V

    :cond_12
    return-void

    .line 4
    :cond_13
    new-instance v0, Landroid/util/AndroidRuntimeException;

    const-string v1, "Animations may only be canceled on the main thread"

    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(Z)V
    .registers 7

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lr0/b;->f:Z

    .line 2
    invoke-static {}, Lr0/a;->a()Lr0/a;

    move-result-object v1

    .line 3
    iget-object v2, v1, Lr0/a;->a:Lo/h;

    invoke-virtual {v2, p0}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object v2, v1, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v2

    if-ltz v2, :cond_1d

    .line 5
    iget-object v3, v1, Lr0/a;->b:Ljava/util/ArrayList;

    const/4 v4, 0x0

    invoke-virtual {v3, v2, v4}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x1

    .line 6
    iput-boolean v2, v1, Lr0/a;->f:Z

    :cond_1d
    const-wide/16 v1, 0x0

    .line 7
    iput-wide v1, p0, Lr0/b;->h:J

    .line 8
    iput-boolean v0, p0, Lr0/b;->c:Z

    .line 9
    :goto_23
    iget-object v1, p0, Lr0/b;->j:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_45

    .line 10
    iget-object v1, p0, Lr0/b;->j:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_42

    .line 11
    iget-object v1, p0, Lr0/b;->j:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr0/b$i;

    iget v2, p0, Lr0/b;->b:F

    iget v3, p0, Lr0/b;->a:F

    invoke-interface {v1, p0, p1, v2, v3}, Lr0/b$i;->a(Lr0/b;ZFF)V

    :cond_42
    add-int/lit8 v0, v0, 0x1

    goto :goto_23

    .line 12
    :cond_45
    iget-object p1, p0, Lr0/b;->j:Ljava/util/ArrayList;

    invoke-static {p1}, Lr0/b;->d(Ljava/util/ArrayList;)V

    return-void
.end method

.method public e(F)V
    .registers 5

    .line 1
    iget-object v0, p0, Lr0/b;->e:Lr0/c;

    iget-object v1, p0, Lr0/b;->d:Ljava/lang/Object;

    invoke-virtual {v0, v1, p1}, Lr0/c;->b(Ljava/lang/Object;F)V

    const/4 p1, 0x0

    .line 2
    :goto_8
    iget-object v0, p0, Lr0/b;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge p1, v0, :cond_2a

    .line 3
    iget-object v0, p0, Lr0/b;->k:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_27

    .line 4
    iget-object v0, p0, Lr0/b;->k:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr0/b$j;

    iget v1, p0, Lr0/b;->b:F

    iget v2, p0, Lr0/b;->a:F

    invoke-interface {v0, p0, v1, v2}, Lr0/b$j;->a(Lr0/b;FF)V

    :cond_27
    add-int/lit8 p1, p1, 0x1

    goto :goto_8

    .line 5
    :cond_2a
    iget-object p1, p0, Lr0/b;->k:Ljava/util/ArrayList;

    invoke-static {p1}, Lr0/b;->d(Ljava/util/ArrayList;)V

    return-void
.end method

###### Class r0.b.a (r0.b$a)
.class public final Lr0/b$a;
.super Lr0/b$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lr0/b$k;-><init>(Ljava/lang/String;Lr0/b$b;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)F
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    move-result p1

    return p1
.end method

.method public b(Ljava/lang/Object;F)V
    .registers 3

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    return-void
.end method

###### Class r0.b.C0076b (r0.b$b)
.class public final Lr0/b$b;
.super Lr0/b$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

###### Class r0.b.c (r0.b$c)
.class public final Lr0/b$c;
.super Lr0/b$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lr0/b$k;-><init>(Ljava/lang/String;Lr0/b$b;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)F
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getScaleX()F

    move-result p1

    return p1
.end method

.method public b(Ljava/lang/Object;F)V
    .registers 3

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setScaleX(F)V

    return-void
.end method

###### Class r0.b.d (r0.b$d)
.class public final Lr0/b$d;
.super Lr0/b$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lr0/b$k;-><init>(Ljava/lang/String;Lr0/b$b;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)F
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    move-result p1

    return p1
.end method

.method public b(Ljava/lang/Object;F)V
    .registers 3

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setScaleY(F)V

    return-void
.end method

###### Class r0.b.e (r0.b$e)
.class public final Lr0/b$e;
.super Lr0/b$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lr0/b$k;-><init>(Ljava/lang/String;Lr0/b$b;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)F
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getRotation()F

    move-result p1

    return p1
.end method

.method public b(Ljava/lang/Object;F)V
    .registers 3

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setRotation(F)V

    return-void
.end method

###### Class r0.b.f (r0.b$f)
.class public final Lr0/b$f;
.super Lr0/b$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lr0/b$k;-><init>(Ljava/lang/String;Lr0/b$b;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)F
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getRotationX()F

    move-result p1

    return p1
.end method

.method public b(Ljava/lang/Object;F)V
    .registers 3

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setRotationX(F)V

    return-void
.end method

###### Class r0.b.g (r0.b$g)
.class public final Lr0/b$g;
.super Lr0/b$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lr0/b$k;-><init>(Ljava/lang/String;Lr0/b$b;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)F
    .registers 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getRotationY()F

    move-result p1

    return p1
.end method

.method public b(Ljava/lang/Object;F)V
    .registers 3

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setRotationY(F)V

    return-void
.end method

###### Class r0.b.h (r0.b$h)
.class public Lr0/b$h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public a:F

.field public b:F


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class r0.b.i (r0.b$i)
.class public interface abstract Lr0/b$i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "i"
.end annotation


# virtual methods
.method public abstract a(Lr0/b;ZFF)V
.end method

###### Class r0.b.j (r0.b$j)
.class public interface abstract Lr0/b$j;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "j"
.end annotation


# virtual methods
.method public abstract a(Lr0/b;FF)V
.end method

###### Class r0.b.k (r0.b$k)
.class public abstract Lr0/b$k;
.super Lr0/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "k"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lr0/c<",
        "Landroid/view/View;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;Lr0/b$b;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Lr0/c;-><init>(Ljava/lang/String;)V

    return-void
.end method
