###### Class r.f (r.f)
.class public Lr/f;
.super Lr/l;
.source "SourceFile"


# instance fields
.field public A0:I

.field public B0:[Lr/c;

.field public C0:[Lr/c;

.field public D0:I

.field public E0:Z

.field public F0:Z

.field public G0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lr/d;",
            ">;"
        }
    .end annotation
.end field

.field public H0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lr/d;",
            ">;"
        }
    .end annotation
.end field

.field public I0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lr/d;",
            ">;"
        }
    .end annotation
.end field

.field public J0:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lr/d;",
            ">;"
        }
    .end annotation
.end field

.field public K0:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lr/e;",
            ">;"
        }
    .end annotation
.end field

.field public L0:Ls/b$a;

.field public r0:Ls/b;

.field public s0:Ls/f;

.field public t0:I

.field public u0:Ls/b$b;

.field public v0:Z

.field public w0:Lp/d;

.field public x0:I

.field public y0:I

.field public z0:I


# direct methods
.method public constructor <init>()V
    .registers 5

    .line 1
    invoke-direct {p0}, Lr/l;-><init>()V

    .line 2
    new-instance v0, Ls/b;

    invoke-direct {v0, p0}, Ls/b;-><init>(Lr/f;)V

    iput-object v0, p0, Lr/f;->r0:Ls/b;

    .line 3
    new-instance v0, Ls/f;

    invoke-direct {v0, p0}, Ls/f;-><init>(Lr/f;)V

    iput-object v0, p0, Lr/f;->s0:Ls/f;

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lr/f;->u0:Ls/b$b;

    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Lr/f;->v0:Z

    .line 6
    new-instance v2, Lp/d;

    invoke-direct {v2}, Lp/d;-><init>()V

    iput-object v2, p0, Lr/f;->w0:Lp/d;

    .line 7
    iput v1, p0, Lr/f;->z0:I

    .line 8
    iput v1, p0, Lr/f;->A0:I

    const/4 v2, 0x4

    new-array v3, v2, [Lr/c;

    .line 9
    iput-object v3, p0, Lr/f;->B0:[Lr/c;

    new-array v2, v2, [Lr/c;

    .line 10
    iput-object v2, p0, Lr/f;->C0:[Lr/c;

    const/16 v2, 0x101

    .line 11
    iput v2, p0, Lr/f;->D0:I

    .line 12
    iput-boolean v1, p0, Lr/f;->E0:Z

    .line 13
    iput-boolean v1, p0, Lr/f;->F0:Z

    .line 14
    iput-object v0, p0, Lr/f;->G0:Ljava/lang/ref/WeakReference;

    .line 15
    iput-object v0, p0, Lr/f;->H0:Ljava/lang/ref/WeakReference;

    .line 16
    iput-object v0, p0, Lr/f;->I0:Ljava/lang/ref/WeakReference;

    .line 17
    iput-object v0, p0, Lr/f;->J0:Ljava/lang/ref/WeakReference;

    .line 18
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lr/f;->K0:Ljava/util/HashSet;

    .line 19
    new-instance v0, Ls/b$a;

    invoke-direct {v0}, Ls/b$a;-><init>()V

    iput-object v0, p0, Lr/f;->L0:Ls/b$a;

    return-void
.end method

.method public static Z(Lr/e;Ls/b$b;Ls/b$a;I)Z
    .registers 11

    const/4 v0, 0x0

    if-nez p1, :cond_4

    return v0

    .line 1
    :cond_4
    iget v1, p0, Lr/e;->h0:I

    const/16 v2, 0x8

    if-eq v1, v2, :cond_115

    .line 2
    instance-of v1, p0, Lr/g;

    if-nez v1, :cond_115

    instance-of v1, p0, Lr/a;

    if-eqz v1, :cond_14

    goto/16 :goto_115

    .line 3
    :cond_14
    invoke-virtual {p0}, Lr/e;->m()I

    move-result v1

    iput v1, p2, Ls/b$a;->a:I

    .line 4
    invoke-virtual {p0}, Lr/e;->q()I

    move-result v1

    iput v1, p2, Ls/b$a;->b:I

    .line 5
    invoke-virtual {p0}, Lr/e;->r()I

    move-result v1

    iput v1, p2, Ls/b$a;->c:I

    .line 6
    invoke-virtual {p0}, Lr/e;->l()I

    move-result v1

    iput v1, p2, Ls/b$a;->d:I

    .line 7
    iput-boolean v0, p2, Ls/b$a;->i:Z

    .line 8
    iput p3, p2, Ls/b$a;->j:I

    .line 9
    iget p3, p2, Ls/b$a;->a:I

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-ne p3, v1, :cond_38

    move p3, v2

    goto :goto_39

    :cond_38
    move p3, v0

    .line 10
    :goto_39
    iget v3, p2, Ls/b$a;->b:I

    if-ne v3, v1, :cond_3f

    move v1, v2

    goto :goto_40

    :cond_3f
    move v1, v0

    :goto_40
    const/4 v3, 0x0

    if-eqz p3, :cond_4b

    .line 11
    iget v4, p0, Lr/e;->X:F

    cmpl-float v4, v4, v3

    if-lez v4, :cond_4b

    move v4, v2

    goto :goto_4c

    :cond_4b
    move v4, v0

    :goto_4c
    if-eqz v1, :cond_56

    .line 12
    iget v5, p0, Lr/e;->X:F

    cmpl-float v3, v5, v3

    if-lez v3, :cond_56

    move v3, v2

    goto :goto_57

    :cond_56
    move v3, v0

    :goto_57
    const/4 v5, 0x2

    if-eqz p3, :cond_71

    .line 13
    invoke-virtual {p0, v0}, Lr/e;->u(I)Z

    move-result v6

    if-eqz v6, :cond_71

    iget v6, p0, Lr/e;->q:I

    if-nez v6, :cond_71

    if-nez v4, :cond_71

    .line 14
    iput v5, p2, Ls/b$a;->a:I

    if-eqz v1, :cond_70

    .line 15
    iget p3, p0, Lr/e;->r:I

    if-nez p3, :cond_70

    .line 16
    iput v2, p2, Ls/b$a;->a:I

    :cond_70
    move p3, v0

    :cond_71
    if-eqz v1, :cond_8a

    .line 17
    invoke-virtual {p0, v2}, Lr/e;->u(I)Z

    move-result v6

    if-eqz v6, :cond_8a

    iget v6, p0, Lr/e;->r:I

    if-nez v6, :cond_8a

    if-nez v3, :cond_8a

    .line 18
    iput v5, p2, Ls/b$a;->b:I

    if-eqz p3, :cond_89

    .line 19
    iget v1, p0, Lr/e;->q:I

    if-nez v1, :cond_89

    .line 20
    iput v2, p2, Ls/b$a;->b:I

    :cond_89
    move v1, v0

    .line 21
    :cond_8a
    invoke-virtual {p0}, Lr/e;->A()Z

    move-result v6

    if-eqz v6, :cond_93

    .line 22
    iput v2, p2, Ls/b$a;->a:I

    move p3, v0

    .line 23
    :cond_93
    invoke-virtual {p0}, Lr/e;->B()Z

    move-result v6

    if-eqz v6, :cond_9c

    .line 24
    iput v2, p2, Ls/b$a;->b:I

    move v1, v0

    :cond_9c
    const/4 v6, 0x4

    if-eqz v4, :cond_c4

    .line 25
    iget-object v4, p0, Lr/e;->s:[I

    aget v4, v4, v0

    if-ne v4, v6, :cond_a8

    .line 26
    iput v2, p2, Ls/b$a;->a:I

    goto :goto_c4

    :cond_a8
    if-nez v1, :cond_c4

    .line 27
    iget v1, p2, Ls/b$a;->b:I

    if-ne v1, v2, :cond_b1

    .line 28
    iget v1, p2, Ls/b$a;->d:I

    goto :goto_bb

    .line 29
    :cond_b1
    iput v5, p2, Ls/b$a;->a:I

    .line 30
    move-object v1, p1

    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {v1, p0, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b(Lr/e;Ls/b$a;)V

    .line 31
    iget v1, p2, Ls/b$a;->f:I

    .line 32
    :goto_bb
    iput v2, p2, Ls/b$a;->a:I

    .line 33
    iget v4, p0, Lr/e;->X:F

    int-to-float v1, v1

    mul-float/2addr v4, v1

    float-to-int v1, v4

    .line 34
    iput v1, p2, Ls/b$a;->c:I

    :cond_c4
    :goto_c4
    if-eqz v3, :cond_f8

    .line 35
    iget-object v1, p0, Lr/e;->s:[I

    aget v1, v1, v2

    if-ne v1, v6, :cond_cf

    .line 36
    iput v2, p2, Ls/b$a;->b:I

    goto :goto_f8

    :cond_cf
    if-nez p3, :cond_f8

    .line 37
    iget p3, p2, Ls/b$a;->a:I

    if-ne p3, v2, :cond_d8

    .line 38
    iget p3, p2, Ls/b$a;->c:I

    goto :goto_e2

    .line 39
    :cond_d8
    iput v5, p2, Ls/b$a;->b:I

    .line 40
    move-object p3, p1

    check-cast p3, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {p3, p0, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b(Lr/e;Ls/b$a;)V

    .line 41
    iget p3, p2, Ls/b$a;->e:I

    .line 42
    :goto_e2
    iput v2, p2, Ls/b$a;->b:I

    .line 43
    iget v1, p0, Lr/e;->Y:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_f1

    int-to-float p3, p3

    .line 44
    iget v1, p0, Lr/e;->X:F

    div-float/2addr p3, v1

    float-to-int p3, p3

    .line 45
    iput p3, p2, Ls/b$a;->d:I

    goto :goto_f8

    .line 46
    :cond_f1
    iget v1, p0, Lr/e;->X:F

    int-to-float p3, p3

    mul-float/2addr v1, p3

    float-to-int p3, v1

    .line 47
    iput p3, p2, Ls/b$a;->d:I

    .line 48
    :cond_f8
    :goto_f8
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {p1, p0, p2}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b(Lr/e;Ls/b$a;)V

    .line 49
    iget p1, p2, Ls/b$a;->e:I

    invoke-virtual {p0, p1}, Lr/e;->N(I)V

    .line 50
    iget p1, p2, Ls/b$a;->f:I

    invoke-virtual {p0, p1}, Lr/e;->I(I)V

    .line 51
    iget-boolean p1, p2, Ls/b$a;->h:Z

    .line 52
    iput-boolean p1, p0, Lr/e;->D:Z

    .line 53
    iget p1, p2, Ls/b$a;->g:I

    invoke-virtual {p0, p1}, Lr/e;->F(I)V

    .line 54
    iput v0, p2, Ls/b$a;->j:I

    .line 55
    iget-boolean p0, p2, Ls/b$a;->i:Z

    return p0

    .line 56
    :cond_115
    :goto_115
    iput v0, p2, Ls/b$a;->e:I

    .line 57
    iput v0, p2, Ls/b$a;->f:I

    return v0
.end method


# virtual methods
.method public C()V
    .registers 2

    .line 1
    iget-object v0, p0, Lr/f;->w0:Lp/d;

    invoke-virtual {v0}, Lp/d;->u()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lr/f;->x0:I

    .line 3
    iput v0, p0, Lr/f;->y0:I

    .line 4
    invoke-super {p0}, Lr/l;->C()V

    return-void
.end method

.method public O(ZZ)V
    .registers 6

    .line 1
    invoke-super {p0, p1, p2}, Lr/e;->O(ZZ)V

    .line 2
    iget-object v0, p0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_a
    if-ge v1, v0, :cond_1a

    .line 3
    iget-object v2, p0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr/e;

    .line 4
    invoke-virtual {v2, p1, p2}, Lr/e;->O(ZZ)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_a

    :cond_1a
    return-void
.end method

.method public Q()V
    .registers 27

    move-object/from16 v1, p0

    const/4 v2, 0x0

    .line 1
    iput v2, v1, Lr/e;->Z:I

    .line 2
    iput v2, v1, Lr/e;->a0:I

    .line 3
    iput-boolean v2, v1, Lr/f;->E0:Z

    .line 4
    iput-boolean v2, v1, Lr/f;->F0:Z

    .line 5
    iget-object v0, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    .line 6
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 7
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v4

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    .line 8
    iget-object v5, v1, Lr/e;->T:[I

    const/4 v6, 0x1

    aget v7, v5, v6

    .line 9
    aget v5, v5, v2

    .line 10
    iget v8, v1, Lr/f;->t0:I

    const/4 v9, -0x1

    if-nez v8, :cond_246

    iget v8, v1, Lr/f;->D0:I

    invoke-static {v8, v6}, Lr/j;->b(II)Z

    move-result v8

    if-eqz v8, :cond_246

    .line 11
    iget-object v8, v1, Lr/f;->u0:Ls/b$b;

    .line 12
    invoke-virtual/range {p0 .. p0}, Lr/e;->m()I

    move-result v11

    .line 13
    invoke-virtual/range {p0 .. p0}, Lr/e;->q()I

    move-result v12

    .line 14
    sput v2, Ls/i;->b:I

    .line 15
    sput v2, Ls/i;->c:I

    .line 16
    invoke-virtual/range {p0 .. p0}, Lr/e;->D()V

    .line 17
    iget-object v13, v1, Lr/l;->q0:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v14

    move v15, v2

    :goto_4d
    if-ge v15, v14, :cond_5b

    .line 19
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lr/e;

    .line 20
    invoke-virtual/range {v16 .. v16}, Lr/e;->D()V

    add-int/lit8 v15, v15, 0x1

    goto :goto_4d

    .line 21
    :cond_5b
    iget-boolean v15, v1, Lr/f;->v0:Z

    if-ne v11, v6, :cond_67

    .line 22
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v11

    invoke-virtual {v1, v2, v11}, Lr/e;->G(II)V

    goto :goto_6f

    .line 23
    :cond_67
    iget-object v11, v1, Lr/e;->I:Lr/d;

    .line 24
    iput v2, v11, Lr/d;->b:I

    .line 25
    iput-boolean v6, v11, Lr/d;->c:Z

    .line 26
    iput v2, v1, Lr/e;->Z:I

    :goto_6f
    move v11, v2

    move/from16 v16, v11

    move/from16 v17, v16

    :goto_74
    const/high16 v18, 0x3f000000    # 0.5f

    if-ge v11, v14, :cond_d1

    .line 27
    invoke-virtual {v13, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v10, v19

    check-cast v10, Lr/e;

    .line 28
    instance-of v2, v10, Lr/g;

    if-eqz v2, :cond_be

    .line 29
    check-cast v10, Lr/g;

    .line 30
    iget v2, v10, Lr/g;->u0:I

    if-ne v2, v6, :cond_cc

    .line 31
    iget v2, v10, Lr/g;->r0:I

    if-eq v2, v9, :cond_92

    .line 32
    invoke-virtual {v10, v2}, Lr/g;->Q(I)V

    goto :goto_bb

    .line 33
    :cond_92
    iget v2, v10, Lr/g;->s0:I

    if-eq v2, v9, :cond_a7

    .line 34
    invoke-virtual/range {p0 .. p0}, Lr/e;->A()Z

    move-result v2

    if-eqz v2, :cond_a7

    .line 35
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v2

    .line 36
    iget v9, v10, Lr/g;->s0:I

    sub-int/2addr v2, v9

    .line 37
    invoke-virtual {v10, v2}, Lr/g;->Q(I)V

    goto :goto_bb

    .line 38
    :cond_a7
    invoke-virtual/range {p0 .. p0}, Lr/e;->A()Z

    move-result v2

    if-eqz v2, :cond_bb

    .line 39
    iget v2, v10, Lr/g;->q0:F

    .line 40
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v9

    int-to-float v9, v9

    mul-float/2addr v2, v9

    add-float v2, v2, v18

    float-to-int v2, v2

    .line 41
    invoke-virtual {v10, v2}, Lr/g;->Q(I)V

    :cond_bb
    :goto_bb
    move/from16 v16, v6

    goto :goto_cc

    .line 42
    :cond_be
    instance-of v2, v10, Lr/a;

    if-eqz v2, :cond_cc

    .line 43
    check-cast v10, Lr/a;

    .line 44
    invoke-virtual {v10}, Lr/a;->S()I

    move-result v2

    if-nez v2, :cond_cc

    move/from16 v17, v6

    :cond_cc
    :goto_cc
    add-int/lit8 v11, v11, 0x1

    const/4 v2, 0x0

    const/4 v9, -0x1

    goto :goto_74

    :cond_d1
    if-eqz v16, :cond_ef

    const/4 v2, 0x0

    :goto_d4
    if-ge v2, v14, :cond_ef

    .line 45
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lr/e;

    .line 46
    instance-of v10, v9, Lr/g;

    if-eqz v10, :cond_eb

    .line 47
    check-cast v9, Lr/g;

    .line 48
    iget v10, v9, Lr/g;->u0:I

    if-ne v10, v6, :cond_eb

    const/4 v10, 0x0

    .line 49
    invoke-static {v10, v9, v8, v15}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    goto :goto_ec

    :cond_eb
    const/4 v10, 0x0

    :goto_ec
    add-int/lit8 v2, v2, 0x1

    goto :goto_d4

    :cond_ef
    const/4 v10, 0x0

    .line 50
    invoke-static {v10, v1, v8, v15}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    if-eqz v17, :cond_116

    const/4 v2, 0x0

    :goto_f6
    if-ge v2, v14, :cond_116

    .line 51
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lr/e;

    .line 52
    instance-of v10, v9, Lr/a;

    if-eqz v10, :cond_113

    .line 53
    check-cast v9, Lr/a;

    .line 54
    invoke-virtual {v9}, Lr/a;->S()I

    move-result v10

    if-nez v10, :cond_113

    .line 55
    invoke-virtual {v9}, Lr/a;->R()Z

    move-result v10

    if-eqz v10, :cond_113

    .line 56
    invoke-static {v6, v9, v8, v15}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    :cond_113
    add-int/lit8 v2, v2, 0x1

    goto :goto_f6

    :cond_116
    if-ne v12, v6, :cond_121

    .line 57
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v2

    const/4 v9, 0x0

    invoke-virtual {v1, v9, v2}, Lr/e;->H(II)V

    goto :goto_12a

    :cond_121
    const/4 v9, 0x0

    .line 58
    iget-object v2, v1, Lr/e;->J:Lr/d;

    .line 59
    iput v9, v2, Lr/d;->b:I

    .line 60
    iput-boolean v6, v2, Lr/d;->c:Z

    .line 61
    iput v9, v1, Lr/e;->a0:I

    :goto_12a
    const/4 v2, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_12d
    if-ge v2, v14, :cond_183

    .line 62
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lr/e;

    .line 63
    instance-of v12, v11, Lr/g;

    if-eqz v12, :cond_173

    .line 64
    check-cast v11, Lr/g;

    .line 65
    iget v12, v11, Lr/g;->u0:I

    if-nez v12, :cond_180

    .line 66
    iget v9, v11, Lr/g;->r0:I

    const/4 v12, -0x1

    if-eq v9, v12, :cond_148

    .line 67
    invoke-virtual {v11, v9}, Lr/g;->Q(I)V

    goto :goto_171

    .line 68
    :cond_148
    iget v9, v11, Lr/g;->s0:I

    if-eq v9, v12, :cond_15d

    .line 69
    invoke-virtual/range {p0 .. p0}, Lr/e;->B()Z

    move-result v9

    if-eqz v9, :cond_15d

    .line 70
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v9

    .line 71
    iget v12, v11, Lr/g;->s0:I

    sub-int/2addr v9, v12

    .line 72
    invoke-virtual {v11, v9}, Lr/g;->Q(I)V

    goto :goto_171

    .line 73
    :cond_15d
    invoke-virtual/range {p0 .. p0}, Lr/e;->B()Z

    move-result v9

    if-eqz v9, :cond_171

    .line 74
    iget v9, v11, Lr/g;->q0:F

    .line 75
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v12

    int-to-float v12, v12

    mul-float/2addr v9, v12

    add-float v9, v9, v18

    float-to-int v9, v9

    .line 76
    invoke-virtual {v11, v9}, Lr/g;->Q(I)V

    :cond_171
    :goto_171
    move v9, v6

    goto :goto_180

    .line 77
    :cond_173
    instance-of v12, v11, Lr/a;

    if-eqz v12, :cond_180

    .line 78
    check-cast v11, Lr/a;

    .line 79
    invoke-virtual {v11}, Lr/a;->S()I

    move-result v11

    if-ne v11, v6, :cond_180

    move v10, v6

    :cond_180
    :goto_180
    add-int/lit8 v2, v2, 0x1

    goto :goto_12d

    :cond_183
    if-eqz v9, :cond_19e

    const/4 v2, 0x0

    :goto_186
    if-ge v2, v14, :cond_19e

    .line 80
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lr/e;

    .line 81
    instance-of v11, v9, Lr/g;

    if-eqz v11, :cond_19b

    .line 82
    check-cast v9, Lr/g;

    .line 83
    iget v11, v9, Lr/g;->u0:I

    if-nez v11, :cond_19b

    .line 84
    invoke-static {v6, v9, v8}, Ls/i;->g(ILr/e;Ls/b$b;)V

    :cond_19b
    add-int/lit8 v2, v2, 0x1

    goto :goto_186

    :cond_19e
    const/4 v2, 0x0

    .line 85
    invoke-static {v2, v1, v8}, Ls/i;->g(ILr/e;Ls/b$b;)V

    if-eqz v10, :cond_1c5

    const/4 v2, 0x0

    :goto_1a5
    if-ge v2, v14, :cond_1c5

    .line 86
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lr/e;

    .line 87
    instance-of v10, v9, Lr/a;

    if-eqz v10, :cond_1c2

    .line 88
    check-cast v9, Lr/a;

    .line 89
    invoke-virtual {v9}, Lr/a;->S()I

    move-result v10

    if-ne v10, v6, :cond_1c2

    .line 90
    invoke-virtual {v9}, Lr/a;->R()Z

    move-result v10

    if-eqz v10, :cond_1c2

    .line 91
    invoke-static {v6, v9, v8}, Ls/i;->g(ILr/e;Ls/b$b;)V

    :cond_1c2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1a5

    :cond_1c5
    const/4 v2, 0x0

    :goto_1c6
    if-ge v2, v14, :cond_1fc

    .line 92
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lr/e;

    .line 93
    invoke-virtual {v9}, Lr/e;->z()Z

    move-result v10

    if-eqz v10, :cond_1f9

    invoke-static {v9}, Ls/i;->a(Lr/e;)Z

    move-result v10

    if-eqz v10, :cond_1f9

    .line 94
    sget-object v10, Ls/i;->a:Ls/b$a;

    const/4 v11, 0x0

    invoke-static {v9, v8, v10, v11}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 95
    instance-of v10, v9, Lr/g;

    if-eqz v10, :cond_1f3

    .line 96
    move-object v10, v9

    check-cast v10, Lr/g;

    .line 97
    iget v10, v10, Lr/g;->u0:I

    if-nez v10, :cond_1ef

    .line 98
    invoke-static {v11, v9, v8}, Ls/i;->g(ILr/e;Ls/b$b;)V

    goto :goto_1f9

    .line 99
    :cond_1ef
    invoke-static {v11, v9, v8, v15}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    goto :goto_1f9

    .line 100
    :cond_1f3
    invoke-static {v11, v9, v8, v15}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    .line 101
    invoke-static {v11, v9, v8}, Ls/i;->g(ILr/e;Ls/b$b;)V

    :cond_1f9
    :goto_1f9
    add-int/lit8 v2, v2, 0x1

    goto :goto_1c6

    :cond_1fc
    const/4 v2, 0x0

    :goto_1fd
    if-ge v2, v3, :cond_246

    .line 102
    iget-object v8, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lr/e;

    .line 103
    invoke-virtual {v8}, Lr/e;->z()Z

    move-result v9

    if-eqz v9, :cond_243

    instance-of v9, v8, Lr/g;

    if-nez v9, :cond_243

    instance-of v9, v8, Lr/a;

    if-nez v9, :cond_243

    instance-of v9, v8, Lr/k;

    if-nez v9, :cond_243

    .line 104
    iget-boolean v9, v8, Lr/e;->F:Z

    if-nez v9, :cond_243

    const/4 v9, 0x0

    .line 105
    invoke-virtual {v8, v9}, Lr/e;->k(I)I

    move-result v10

    .line 106
    invoke-virtual {v8, v6}, Lr/e;->k(I)I

    move-result v9

    const/4 v11, 0x3

    if-ne v10, v11, :cond_235

    .line 107
    iget v10, v8, Lr/e;->q:I

    if-eq v10, v6, :cond_235

    if-ne v9, v11, :cond_235

    iget v9, v8, Lr/e;->r:I

    if-eq v9, v6, :cond_235

    move v9, v6

    goto :goto_236

    :cond_235
    const/4 v9, 0x0

    :goto_236
    if-nez v9, :cond_243

    .line 108
    new-instance v9, Ls/b$a;

    invoke-direct {v9}, Ls/b$a;-><init>()V

    .line 109
    iget-object v10, v1, Lr/f;->u0:Ls/b$b;

    const/4 v11, 0x0

    invoke-static {v8, v10, v9, v11}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    :cond_243
    add-int/lit8 v2, v2, 0x1

    goto :goto_1fd

    :cond_246
    const/4 v2, 0x2

    if-le v3, v2, :cond_61d

    if-eq v5, v2, :cond_24d

    if-ne v7, v2, :cond_61d

    .line 110
    :cond_24d
    iget v9, v1, Lr/f;->D0:I

    const/16 v10, 0x400

    .line 111
    invoke-static {v9, v10}, Lr/j;->b(II)Z

    move-result v9

    if-eqz v9, :cond_61d

    .line 112
    iget-object v9, v1, Lr/f;->u0:Ls/b$b;

    .line 113
    sget-object v10, Lr/d$a;->i:Lr/d$a;

    iget-object v11, v1, Lr/l;->q0:Ljava/util/ArrayList;

    .line 114
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/4 v13, 0x0

    :goto_262
    if-ge v13, v12, :cond_290

    .line 115
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lr/e;

    .line 116
    invoke-virtual/range {p0 .. p0}, Lr/e;->m()I

    move-result v15

    invoke-virtual/range {p0 .. p0}, Lr/e;->q()I

    move-result v2

    .line 117
    invoke-virtual {v14}, Lr/e;->m()I

    move-result v8

    invoke-virtual {v14}, Lr/e;->q()I

    move-result v14

    .line 118
    invoke-static {v15, v2, v8, v14}, Ls/j;->c(IIII)Z

    move-result v2

    if-nez v2, :cond_28c

    move/from16 v24, v0

    move/from16 v22, v3

    move/from16 v21, v4

    move/from16 v25, v5

    move/from16 v23, v7

    goto/16 :goto_5cf

    :cond_28c
    add-int/lit8 v13, v13, 0x1

    const/4 v2, 0x2

    goto :goto_262

    :cond_290
    const/4 v2, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v18, 0x0

    :goto_298
    if-ge v6, v12, :cond_382

    .line 119
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v21

    move/from16 v22, v3

    move-object/from16 v3, v21

    check-cast v3, Lr/e;

    move/from16 v21, v4

    .line 120
    invoke-virtual/range {p0 .. p0}, Lr/e;->m()I

    move-result v4

    move/from16 v23, v7

    invoke-virtual/range {p0 .. p0}, Lr/e;->q()I

    move-result v7

    move/from16 v24, v0

    .line 121
    invoke-virtual {v3}, Lr/e;->m()I

    move-result v0

    move/from16 v25, v5

    invoke-virtual {v3}, Lr/e;->q()I

    move-result v5

    .line 122
    invoke-static {v4, v7, v0, v5}, Ls/j;->c(IIII)Z

    move-result v0

    if-nez v0, :cond_2c8

    .line 123
    iget-object v0, v1, Lr/f;->L0:Ls/b$a;

    const/4 v4, 0x0

    invoke-static {v3, v9, v0, v4}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 124
    :cond_2c8
    instance-of v0, v3, Lr/g;

    if-eqz v0, :cond_2ed

    .line 125
    move-object v4, v3

    check-cast v4, Lr/g;

    .line 126
    iget v5, v4, Lr/g;->u0:I

    if-nez v5, :cond_2de

    if-nez v13, :cond_2db

    .line 127
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    move-object v13, v5

    .line 128
    :cond_2db
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    :cond_2de
    iget v5, v4, Lr/g;->u0:I

    const/4 v7, 0x1

    if-ne v5, v7, :cond_2ed

    if-nez v2, :cond_2ea

    .line 130
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 131
    :cond_2ea
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    :cond_2ed
    instance-of v4, v3, Lr/i;

    if-eqz v4, :cond_332

    .line 133
    instance-of v4, v3, Lr/a;

    if-eqz v4, :cond_31b

    .line 134
    move-object v4, v3

    check-cast v4, Lr/a;

    .line 135
    invoke-virtual {v4}, Lr/a;->S()I

    move-result v5

    if-nez v5, :cond_309

    if-nez v8, :cond_306

    .line 136
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    move-object v8, v5

    .line 137
    :cond_306
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 138
    :cond_309
    invoke-virtual {v4}, Lr/a;->S()I

    move-result v5

    const/4 v7, 0x1

    if-ne v5, v7, :cond_332

    if-nez v14, :cond_317

    .line 139
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 140
    :cond_317
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_332

    .line 141
    :cond_31b
    move-object v4, v3

    check-cast v4, Lr/i;

    if-nez v8, :cond_325

    .line 142
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 143
    :cond_325
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-nez v14, :cond_32f

    .line 144
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 145
    :cond_32f
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    :cond_332
    :goto_332
    iget-object v4, v3, Lr/e;->I:Lr/d;

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-nez v4, :cond_34e

    iget-object v4, v3, Lr/e;->K:Lr/d;

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-nez v4, :cond_34e

    if-nez v0, :cond_34e

    instance-of v4, v3, Lr/a;

    if-nez v4, :cond_34e

    if-nez v15, :cond_34b

    .line 147
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 148
    :cond_34b
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    :cond_34e
    iget-object v4, v3, Lr/e;->J:Lr/d;

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-nez v4, :cond_374

    iget-object v4, v3, Lr/e;->L:Lr/d;

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-nez v4, :cond_374

    iget-object v4, v3, Lr/e;->M:Lr/d;

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-nez v4, :cond_374

    if-nez v0, :cond_374

    instance-of v0, v3, Lr/a;

    if-nez v0, :cond_374

    if-nez v18, :cond_36d

    .line 150
    new-instance v18, Ljava/util/ArrayList;

    invoke-direct/range {v18 .. v18}, Ljava/util/ArrayList;-><init>()V

    :cond_36d
    move-object/from16 v0, v18

    .line 151
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v18, v0

    :cond_374
    add-int/lit8 v6, v6, 0x1

    move/from16 v4, v21

    move/from16 v3, v22

    move/from16 v7, v23

    move/from16 v0, v24

    move/from16 v5, v25

    goto/16 :goto_298

    :cond_382
    move/from16 v24, v0

    move/from16 v22, v3

    move/from16 v21, v4

    move/from16 v25, v5

    move/from16 v23, v7

    .line 152
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz v2, :cond_3a9

    .line 153
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_397
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3a9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/g;

    const/4 v4, 0x0

    const/4 v5, 0x0

    .line 154
    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_397

    :cond_3a9
    const/4 v4, 0x0

    const/4 v5, 0x0

    if-eqz v8, :cond_3ca

    .line 155
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3b1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3ca

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/i;

    .line 156
    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    move-result-object v6

    .line 157
    invoke-virtual {v3, v0, v5, v6}, Lr/i;->Q(Ljava/util/ArrayList;ILs/p;)V

    .line 158
    invoke-virtual {v6, v0}, Ls/p;->b(Ljava/util/ArrayList;)V

    const/4 v4, 0x0

    const/4 v5, 0x0

    goto :goto_3b1

    .line 159
    :cond_3ca
    sget-object v2, Lr/d$a;->d:Lr/d$a;

    invoke-virtual {v1, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 160
    iget-object v2, v2, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v2, :cond_3ec

    .line 161
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3d8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3ec

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 162
    iget-object v3, v3, Lr/d;->d:Lr/e;

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_3d8

    .line 163
    :cond_3ec
    sget-object v2, Lr/d$a;->f:Lr/d$a;

    invoke-virtual {v1, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 164
    iget-object v2, v2, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v2, :cond_40e

    .line 165
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3fa
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_40e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 166
    iget-object v3, v3, Lr/d;->d:Lr/e;

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_3fa

    .line 167
    :cond_40e
    invoke-virtual {v1, v10}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 168
    iget-object v2, v2, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v2, :cond_42e

    .line 169
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_41a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_42e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 170
    iget-object v3, v3, Lr/d;->d:Lr/e;

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_41a

    :cond_42e
    const/4 v4, 0x0

    const/4 v5, 0x0

    if-eqz v15, :cond_446

    .line 171
    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_436
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_446

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/e;

    .line 172
    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_436

    :cond_446
    if-eqz v13, :cond_45d

    .line 173
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_44c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_45d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/g;

    const/4 v5, 0x1

    .line 174
    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_44c

    :cond_45d
    const/4 v5, 0x1

    if-eqz v14, :cond_47d

    .line 175
    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_464
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_47d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/i;

    .line 176
    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    move-result-object v6

    .line 177
    invoke-virtual {v3, v0, v5, v6}, Lr/i;->Q(Ljava/util/ArrayList;ILs/p;)V

    .line 178
    invoke-virtual {v6, v0}, Ls/p;->b(Ljava/util/ArrayList;)V

    const/4 v4, 0x0

    const/4 v5, 0x1

    goto :goto_464

    .line 179
    :cond_47d
    sget-object v2, Lr/d$a;->e:Lr/d$a;

    invoke-virtual {v1, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 180
    iget-object v2, v2, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v2, :cond_49f

    .line 181
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_48b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_49f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 182
    iget-object v3, v3, Lr/d;->d:Lr/e;

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_48b

    .line 183
    :cond_49f
    sget-object v2, Lr/d$a;->h:Lr/d$a;

    invoke-virtual {v1, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 184
    iget-object v2, v2, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v2, :cond_4c1

    .line 185
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4ad
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4c1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 186
    iget-object v3, v3, Lr/d;->d:Lr/e;

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_4ad

    .line 187
    :cond_4c1
    sget-object v2, Lr/d$a;->g:Lr/d$a;

    invoke-virtual {v1, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 188
    iget-object v2, v2, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v2, :cond_4e3

    .line 189
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4cf
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4e3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 190
    iget-object v3, v3, Lr/d;->d:Lr/e;

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_4cf

    .line 191
    :cond_4e3
    invoke-virtual {v1, v10}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 192
    iget-object v2, v2, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v2, :cond_503

    .line 193
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4ef
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_503

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 194
    iget-object v3, v3, Lr/d;->d:Lr/e;

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_4ef

    :cond_503
    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v18, :cond_51b

    .line 195
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_50b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_51b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/e;

    .line 196
    invoke-static {v3, v5, v0, v4}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_50b

    :cond_51b
    const/4 v2, 0x0

    :goto_51c
    if-ge v2, v12, :cond_553

    .line 197
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/e;

    .line 198
    iget-object v4, v3, Lr/e;->T:[I

    const/4 v6, 0x0

    aget v7, v4, v6

    const/4 v6, 0x3

    if-ne v7, v6, :cond_532

    aget v4, v4, v5

    if-ne v4, v6, :cond_532

    const/4 v4, 0x1

    goto :goto_533

    :cond_532
    const/4 v4, 0x0

    :goto_533
    if-eqz v4, :cond_54f

    .line 199
    iget v4, v3, Lr/e;->o0:I

    invoke-static {v0, v4}, Ls/j;->b(Ljava/util/ArrayList;I)Ls/p;

    move-result-object v4

    .line 200
    iget v3, v3, Lr/e;->p0:I

    invoke-static {v0, v3}, Ls/j;->b(Ljava/util/ArrayList;I)Ls/p;

    move-result-object v3

    if-eqz v4, :cond_54f

    if-eqz v3, :cond_54f

    const/4 v5, 0x0

    .line 201
    invoke-virtual {v4, v5, v3}, Ls/p;->d(ILs/p;)V

    const/4 v5, 0x2

    .line 202
    iput v5, v3, Ls/p;->c:I

    .line 203
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_54f
    add-int/lit8 v2, v2, 0x1

    const/4 v5, 0x1

    goto :goto_51c

    .line 204
    :cond_553
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x1

    if-gt v2, v3, :cond_55c

    goto/16 :goto_5cf

    .line 205
    :cond_55c
    invoke-virtual/range {p0 .. p0}, Lr/e;->m()I

    move-result v2

    const/4 v4, 0x2

    if-ne v2, v4, :cond_592

    .line 206
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    :cond_569
    :goto_569
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_587

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ls/p;

    .line 207
    iget v7, v6, Ls/p;->c:I

    if-ne v7, v3, :cond_57b

    const/4 v8, 0x0

    goto :goto_569

    .line 208
    :cond_57b
    iget-object v7, v1, Lr/f;->w0:Lp/d;

    const/4 v8, 0x0

    .line 209
    invoke-virtual {v6, v7, v8}, Ls/p;->c(Lp/d;I)I

    move-result v7

    if-le v7, v5, :cond_569

    move-object v4, v6

    move v5, v7

    goto :goto_569

    :cond_587
    const/4 v8, 0x0

    if-eqz v4, :cond_592

    .line 210
    iget-object v2, v1, Lr/e;->T:[I

    aput v3, v2, v8

    .line 211
    invoke-virtual {v1, v5}, Lr/e;->N(I)V

    goto :goto_593

    :cond_592
    const/4 v4, 0x0

    .line 212
    :goto_593
    invoke-virtual/range {p0 .. p0}, Lr/e;->q()I

    move-result v2

    const/4 v3, 0x2

    if-ne v2, v3, :cond_5c9

    .line 213
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :cond_5a0
    :goto_5a0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5be

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ls/p;

    .line 214
    iget v6, v5, Ls/p;->c:I

    if-nez v6, :cond_5b2

    const/4 v7, 0x1

    goto :goto_5a0

    .line 215
    :cond_5b2
    iget-object v6, v1, Lr/f;->w0:Lp/d;

    const/4 v7, 0x1

    .line 216
    invoke-virtual {v5, v6, v7}, Ls/p;->c(Lp/d;I)I

    move-result v6

    if-le v6, v3, :cond_5a0

    move-object v2, v5

    move v3, v6

    goto :goto_5a0

    :cond_5be
    const/4 v7, 0x1

    if-eqz v2, :cond_5c9

    .line 217
    iget-object v0, v1, Lr/e;->T:[I

    aput v7, v0, v7

    .line 218
    invoke-virtual {v1, v3}, Lr/e;->I(I)V

    goto :goto_5ca

    :cond_5c9
    const/4 v2, 0x0

    :goto_5ca
    if-nez v4, :cond_5d1

    if-eqz v2, :cond_5cf

    goto :goto_5d1

    :cond_5cf
    :goto_5cf
    const/4 v0, 0x0

    goto :goto_5d2

    :cond_5d1
    :goto_5d1
    const/4 v0, 0x1

    :goto_5d2
    if-eqz v0, :cond_614

    move/from16 v2, v25

    const/4 v3, 0x2

    if-ne v2, v3, :cond_5ef

    .line 219
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v0

    move/from16 v3, v24

    if-ge v3, v0, :cond_5ea

    if-lez v3, :cond_5ea

    .line 220
    invoke-virtual {v1, v3}, Lr/e;->N(I)V

    const/4 v4, 0x1

    .line 221
    iput-boolean v4, v1, Lr/f;->E0:Z

    goto :goto_5f1

    .line 222
    :cond_5ea
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v0

    goto :goto_5f2

    :cond_5ef
    move/from16 v3, v24

    :goto_5f1
    move v0, v3

    :goto_5f2
    move/from16 v4, v23

    const/4 v3, 0x2

    if-ne v4, v3, :cond_60d

    .line 223
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v3

    move/from16 v5, v21

    if-ge v5, v3, :cond_608

    if-lez v5, :cond_608

    .line 224
    invoke-virtual {v1, v5}, Lr/e;->I(I)V

    const/4 v3, 0x1

    .line 225
    iput-boolean v3, v1, Lr/f;->F0:Z

    goto :goto_60f

    .line 226
    :cond_608
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v3

    goto :goto_610

    :cond_60d
    move/from16 v5, v21

    :goto_60f
    move v3, v5

    :goto_610
    move v5, v3

    move v3, v0

    const/4 v0, 0x1

    goto :goto_624

    :cond_614
    move/from16 v5, v21

    move/from16 v4, v23

    move/from16 v3, v24

    move/from16 v2, v25

    goto :goto_623

    :cond_61d
    move/from16 v22, v3

    move v2, v5

    move v3, v0

    move v5, v4

    move v4, v7

    :goto_623
    const/4 v0, 0x0

    :goto_624
    const/16 v6, 0x40

    .line 227
    invoke-virtual {v1, v6}, Lr/f;->a0(I)Z

    move-result v7

    if-nez v7, :cond_637

    const/16 v7, 0x80

    invoke-virtual {v1, v7}, Lr/f;->a0(I)Z

    move-result v7

    if-eqz v7, :cond_635

    goto :goto_637

    :cond_635
    const/4 v7, 0x0

    goto :goto_638

    :cond_637
    :goto_637
    const/4 v7, 0x1

    .line 228
    :goto_638
    iget-object v8, v1, Lr/f;->w0:Lp/d;

    invoke-static {v8}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v9, 0x0

    .line 229
    iput-boolean v9, v8, Lp/d;->g:Z

    .line 230
    iget v9, v1, Lr/f;->D0:I

    if-eqz v9, :cond_649

    if-eqz v7, :cond_649

    const/4 v7, 0x1

    .line 231
    iput-boolean v7, v8, Lp/d;->g:Z

    .line 232
    :cond_649
    iget-object v7, v1, Lr/l;->q0:Ljava/util/ArrayList;

    .line 233
    invoke-virtual/range {p0 .. p0}, Lr/e;->m()I

    move-result v8

    const/4 v9, 0x2

    if-eq v8, v9, :cond_65c

    invoke-virtual/range {p0 .. p0}, Lr/e;->q()I

    move-result v8

    if-ne v8, v9, :cond_659

    goto :goto_65c

    :cond_659
    const/4 v8, 0x0

    const/4 v10, 0x0

    goto :goto_65e

    :cond_65c
    :goto_65c
    const/4 v8, 0x0

    const/4 v10, 0x1

    .line 234
    :goto_65e
    iput v8, v1, Lr/f;->z0:I

    .line 235
    iput v8, v1, Lr/f;->A0:I

    move/from16 v9, v22

    const/4 v8, 0x0

    :goto_665
    if-ge v8, v9, :cond_67b

    .line 236
    iget-object v11, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lr/e;

    .line 237
    instance-of v12, v11, Lr/l;

    if-eqz v12, :cond_678

    .line 238
    check-cast v11, Lr/l;

    invoke-virtual {v11}, Lr/l;->Q()V

    :cond_678
    add-int/lit8 v8, v8, 0x1

    goto :goto_665

    .line 239
    :cond_67b
    invoke-virtual {v1, v6}, Lr/f;->a0(I)Z

    move-result v8

    move v11, v0

    const/4 v0, 0x0

    const/4 v12, 0x1

    :goto_682
    if-eqz v12, :cond_8d6

    const/4 v13, 0x1

    add-int/lit8 v14, v0, 0x1

    .line 240
    :try_start_687
    iget-object v0, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v0}, Lp/d;->u()V

    const/4 v13, 0x0

    .line 241
    iput v13, v1, Lr/f;->z0:I

    .line 242
    iput v13, v1, Lr/f;->A0:I

    .line 243
    iget-object v0, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v1, v0}, Lr/e;->g(Lp/d;)V

    const/4 v0, 0x0

    :goto_697
    if-ge v0, v9, :cond_6a9

    .line 244
    iget-object v13, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lr/e;

    .line 245
    iget-object v15, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v13, v15}, Lr/e;->g(Lp/d;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_697

    .line 246
    :cond_6a9
    iget-object v0, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v1, v0}, Lr/f;->S(Lp/d;)Z
    :try_end_6ae
    .catch Ljava/lang/Exception; {:try_start_687 .. :try_end_6ae} :catch_764

    .line 247
    :try_start_6ae
    iget-object v0, v1, Lr/f;->G0:Ljava/lang/ref/WeakReference;

    const/4 v12, 0x5

    if-eqz v0, :cond_6d8

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_6d8

    .line 248
    iget-object v0, v1, Lr/f;->G0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    iget-object v13, v1, Lr/f;->w0:Lp/d;

    iget-object v15, v1, Lr/e;->J:Lr/d;

    invoke-virtual {v13, v15}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v13

    .line 249
    iget-object v15, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v15, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    .line 250
    iget-object v15, v1, Lr/f;->w0:Lp/d;

    const/4 v6, 0x0

    invoke-virtual {v15, v0, v13, v6, v12}, Lp/d;->f(Lp/h;Lp/h;II)V

    const/4 v6, 0x0

    .line 251
    iput-object v6, v1, Lr/f;->G0:Ljava/lang/ref/WeakReference;

    .line 252
    :cond_6d8
    iget-object v0, v1, Lr/f;->I0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_701

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_701

    .line 253
    iget-object v0, v1, Lr/f;->I0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    iget-object v6, v1, Lr/f;->w0:Lp/d;

    iget-object v13, v1, Lr/e;->L:Lr/d;

    invoke-virtual {v6, v13}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v6

    .line 254
    iget-object v13, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v13, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    .line 255
    iget-object v13, v1, Lr/f;->w0:Lp/d;

    const/4 v15, 0x0

    invoke-virtual {v13, v6, v0, v15, v12}, Lp/d;->f(Lp/h;Lp/h;II)V

    const/4 v6, 0x0

    .line 256
    iput-object v6, v1, Lr/f;->I0:Ljava/lang/ref/WeakReference;

    .line 257
    :cond_701
    iget-object v0, v1, Lr/f;->H0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_72d

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_72d

    .line 258
    iget-object v0, v1, Lr/f;->H0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    iget-object v6, v1, Lr/f;->w0:Lp/d;

    iget-object v13, v1, Lr/e;->I:Lr/d;

    invoke-virtual {v6, v13}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v6

    .line 259
    iget-object v13, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v13, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    .line 260
    iget-object v13, v1, Lr/f;->w0:Lp/d;

    const/4 v15, 0x0

    invoke-virtual {v13, v0, v6, v15, v12}, Lp/d;->f(Lp/h;Lp/h;II)V

    const/4 v6, 0x0

    .line 261
    iput-object v6, v1, Lr/f;->H0:Ljava/lang/ref/WeakReference;

    goto :goto_72d

    :goto_72b
    const/4 v6, 0x0

    goto :goto_762

    .line 262
    :cond_72d
    :goto_72d
    iget-object v0, v1, Lr/f;->J0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_759

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_759

    .line 263
    iget-object v0, v1, Lr/f;->J0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    iget-object v6, v1, Lr/f;->w0:Lp/d;

    iget-object v13, v1, Lr/e;->K:Lr/d;

    invoke-virtual {v6, v13}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v6

    .line 264
    iget-object v13, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v13, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    .line 265
    iget-object v13, v1, Lr/f;->w0:Lp/d;

    const/4 v15, 0x0

    invoke-virtual {v13, v6, v0, v15, v12}, Lp/d;->f(Lp/h;Lp/h;II)V
    :try_end_753
    .catch Ljava/lang/Exception; {:try_start_6ae .. :try_end_753} :catch_757

    const/4 v6, 0x0

    .line 266
    :try_start_754
    iput-object v6, v1, Lr/f;->J0:Ljava/lang/ref/WeakReference;

    goto :goto_75a

    :catch_757
    move-exception v0

    goto :goto_72b

    :cond_759
    const/4 v6, 0x0

    .line 267
    :goto_75a
    iget-object v0, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v0}, Lp/d;->q()V
    :try_end_75f
    .catch Ljava/lang/Exception; {:try_start_754 .. :try_end_75f} :catch_761

    const/4 v12, 0x1

    goto :goto_77f

    :catch_761
    move-exception v0

    :goto_762
    const/4 v12, 0x1

    goto :goto_766

    :catch_764
    move-exception v0

    const/4 v6, 0x0

    .line 268
    :goto_766
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    .line 269
    sget-object v13, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "EXCEPTION : "

    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v13, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :goto_77f
    if-eqz v12, :cond_7c8

    .line 270
    iget-object v0, v1, Lr/f;->w0:Lp/d;

    sget-object v6, Lr/j;->a:[Z

    const/4 v12, 0x2

    const/4 v13, 0x0

    .line 271
    aput-boolean v13, v6, v12

    const/16 v6, 0x40

    .line 272
    invoke-virtual {v1, v6}, Lr/f;->a0(I)Z

    move-result v12

    .line 273
    invoke-virtual {v1, v0, v12}, Lr/e;->P(Lp/d;Z)V

    .line 274
    iget-object v13, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v13

    const/4 v15, 0x0

    const/16 v18, 0x0

    :goto_79b
    if-ge v15, v13, :cond_7c6

    .line 275
    iget-object v6, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/e;

    .line 276
    invoke-virtual {v6, v0, v12}, Lr/e;->P(Lp/d;Z)V

    move-object/from16 v21, v0

    .line 277
    iget v0, v6, Lr/e;->h:I

    move/from16 v22, v12

    const/4 v12, -0x1

    if-ne v0, v12, :cond_7b8

    iget v0, v6, Lr/e;->i:I

    if-eq v0, v12, :cond_7b6

    goto :goto_7b8

    :cond_7b6
    const/4 v0, 0x0

    goto :goto_7b9

    :cond_7b8
    :goto_7b8
    const/4 v0, 0x1

    :goto_7b9
    if-eqz v0, :cond_7bd

    const/16 v18, 0x1

    :cond_7bd
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v0, v21

    move/from16 v12, v22

    const/16 v6, 0x40

    goto :goto_79b

    :cond_7c6
    const/4 v12, -0x1

    goto :goto_7e3

    :cond_7c8
    const/4 v12, -0x1

    .line 278
    iget-object v0, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v1, v0, v8}, Lr/e;->P(Lp/d;Z)V

    const/4 v0, 0x0

    :goto_7cf
    if-ge v0, v9, :cond_7e1

    .line 279
    iget-object v6, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/e;

    .line 280
    iget-object v13, v1, Lr/f;->w0:Lp/d;

    invoke-virtual {v6, v13, v8}, Lr/e;->P(Lp/d;Z)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_7cf

    :cond_7e1
    const/16 v18, 0x0

    :goto_7e3
    const/16 v0, 0x8

    if-eqz v10, :cond_84d

    if-ge v14, v0, :cond_84d

    .line 281
    sget-object v6, Lr/j;->a:[Z

    const/4 v13, 0x2

    aget-boolean v6, v6, v13

    if-eqz v6, :cond_84d

    const/4 v6, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    :goto_7f3
    if-ge v6, v9, :cond_81a

    .line 282
    iget-object v12, v1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v12, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lr/e;

    .line 283
    iget v0, v12, Lr/e;->Z:I

    invoke-virtual {v12}, Lr/e;->r()I

    move-result v22

    add-int v0, v22, v0

    invoke-static {v13, v0}, Ljava/lang/Math;->max(II)I

    move-result v13

    .line 284
    iget v0, v12, Lr/e;->a0:I

    invoke-virtual {v12}, Lr/e;->l()I

    move-result v12

    add-int/2addr v12, v0

    invoke-static {v15, v12}, Ljava/lang/Math;->max(II)I

    move-result v15

    add-int/lit8 v6, v6, 0x1

    const/16 v0, 0x8

    const/4 v12, -0x1

    goto :goto_7f3

    .line 285
    :cond_81a
    iget v0, v1, Lr/e;->c0:I

    invoke-static {v0, v13}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 286
    iget v6, v1, Lr/e;->d0:I

    invoke-static {v6, v15}, Ljava/lang/Math;->max(II)I

    move-result v6

    const/4 v12, 0x2

    if-ne v2, v12, :cond_83a

    .line 287
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v13

    if-ge v13, v0, :cond_83a

    .line 288
    invoke-virtual {v1, v0}, Lr/e;->N(I)V

    .line 289
    iget-object v0, v1, Lr/e;->T:[I

    const/4 v11, 0x0

    aput v12, v0, v11

    const/4 v11, 0x1

    const/16 v18, 0x1

    :cond_83a
    if-ne v4, v12, :cond_84d

    .line 290
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v0

    if-ge v0, v6, :cond_84d

    .line 291
    invoke-virtual {v1, v6}, Lr/e;->I(I)V

    .line 292
    iget-object v0, v1, Lr/e;->T:[I

    const/4 v6, 0x1

    aput v12, v0, v6

    const/4 v11, 0x1

    const/16 v18, 0x1

    .line 293
    :cond_84d
    iget v0, v1, Lr/e;->c0:I

    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v6

    invoke-static {v0, v6}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 294
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v6

    if-le v0, v6, :cond_86b

    .line 295
    invoke-virtual {v1, v0}, Lr/e;->N(I)V

    .line 296
    iget-object v0, v1, Lr/e;->T:[I

    const/4 v6, 0x1

    const/4 v11, 0x0

    aput v6, v0, v11

    move/from16 v18, v6

    move/from16 v20, v18

    goto :goto_86e

    :cond_86b
    const/4 v6, 0x1

    move/from16 v20, v11

    .line 297
    :goto_86e
    iget v0, v1, Lr/e;->d0:I

    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v11

    invoke-static {v0, v11}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 298
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v11

    if-le v0, v11, :cond_889

    .line 299
    invoke-virtual {v1, v0}, Lr/e;->I(I)V

    .line 300
    iget-object v0, v1, Lr/e;->T:[I

    aput v6, v0, v6

    move v0, v6

    move/from16 v18, v0

    goto :goto_88b

    :cond_889
    move/from16 v0, v20

    :goto_88b
    if-nez v0, :cond_8c7

    .line 301
    iget-object v11, v1, Lr/e;->T:[I

    const/4 v12, 0x0

    aget v11, v11, v12

    const/4 v13, 0x2

    if-ne v11, v13, :cond_8a9

    if-lez v3, :cond_8a9

    .line 302
    invoke-virtual/range {p0 .. p0}, Lr/e;->r()I

    move-result v11

    if-le v11, v3, :cond_8a9

    .line 303
    iput-boolean v6, v1, Lr/f;->E0:Z

    .line 304
    iget-object v0, v1, Lr/e;->T:[I

    aput v6, v0, v12

    .line 305
    invoke-virtual {v1, v3}, Lr/e;->N(I)V

    move v0, v6

    move/from16 v18, v0

    .line 306
    :cond_8a9
    iget-object v11, v1, Lr/e;->T:[I

    aget v11, v11, v6

    const/4 v12, 0x2

    if-ne v11, v12, :cond_8c8

    if-lez v5, :cond_8c8

    .line 307
    invoke-virtual/range {p0 .. p0}, Lr/e;->l()I

    move-result v11

    if-le v11, v5, :cond_8c8

    .line 308
    iput-boolean v6, v1, Lr/f;->F0:Z

    .line 309
    iget-object v0, v1, Lr/e;->T:[I

    aput v6, v0, v6

    .line 310
    invoke-virtual {v1, v5}, Lr/e;->I(I)V

    const/16 v0, 0x8

    const/4 v11, 0x1

    const/16 v18, 0x1

    goto :goto_8cb

    :cond_8c7
    const/4 v12, 0x2

    :cond_8c8
    move v11, v0

    const/16 v0, 0x8

    :goto_8cb
    if-le v14, v0, :cond_8cf

    const/16 v18, 0x0

    :cond_8cf
    move v0, v14

    move/from16 v12, v18

    const/16 v6, 0x40

    goto/16 :goto_682

    .line 311
    :cond_8d6
    iput-object v7, v1, Lr/l;->q0:Ljava/util/ArrayList;

    if-eqz v11, :cond_8e2

    .line 312
    iget-object v0, v1, Lr/e;->T:[I

    const/4 v3, 0x0

    aput v2, v0, v3

    const/4 v2, 0x1

    .line 313
    aput v4, v0, v2

    .line 314
    :cond_8e2
    iget-object v0, v1, Lr/f;->w0:Lp/d;

    .line 315
    iget-object v0, v0, Lp/d;->l:Lp/c;

    .line 316
    invoke-virtual {v1, v0}, Lr/l;->E(Lp/c;)V

    return-void
.end method

.method public R(Lr/e;I)V
    .registers 8

    const/4 v0, 0x1

    if-nez p2, :cond_28

    .line 1
    iget p2, p0, Lr/f;->z0:I

    add-int/2addr p2, v0

    iget-object v1, p0, Lr/f;->C0:[Lr/c;

    array-length v2, v1

    if-lt p2, v2, :cond_16

    .line 2
    array-length p2, v1

    mul-int/lit8 p2, p2, 0x2

    .line 3
    invoke-static {v1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lr/c;

    iput-object p2, p0, Lr/f;->C0:[Lr/c;

    .line 4
    :cond_16
    iget-object p2, p0, Lr/f;->C0:[Lr/c;

    iget v1, p0, Lr/f;->z0:I

    new-instance v2, Lr/c;

    const/4 v3, 0x0

    .line 5
    iget-boolean v4, p0, Lr/f;->v0:Z

    .line 6
    invoke-direct {v2, p1, v3, v4}, Lr/c;-><init>(Lr/e;IZ)V

    aput-object v2, p2, v1

    add-int/2addr v1, v0

    .line 7
    iput v1, p0, Lr/f;->z0:I

    goto :goto_4d

    :cond_28
    if-ne p2, v0, :cond_4d

    .line 8
    iget p2, p0, Lr/f;->A0:I

    add-int/2addr p2, v0

    iget-object v1, p0, Lr/f;->B0:[Lr/c;

    array-length v2, v1

    if-lt p2, v2, :cond_3d

    .line 9
    array-length p2, v1

    mul-int/lit8 p2, p2, 0x2

    .line 10
    invoke-static {v1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lr/c;

    iput-object p2, p0, Lr/f;->B0:[Lr/c;

    .line 11
    :cond_3d
    iget-object p2, p0, Lr/f;->B0:[Lr/c;

    iget v1, p0, Lr/f;->A0:I

    new-instance v2, Lr/c;

    .line 12
    iget-boolean v3, p0, Lr/f;->v0:Z

    .line 13
    invoke-direct {v2, p1, v0, v3}, Lr/c;-><init>(Lr/e;IZ)V

    aput-object v2, p2, v1

    add-int/2addr v1, v0

    .line 14
    iput v1, p0, Lr/f;->A0:I

    :cond_4d
    :goto_4d
    return-void
.end method

.method public S(Lp/d;)Z
    .registers 14

    const/16 v0, 0x40

    .line 1
    invoke-virtual {p0, v0}, Lr/f;->a0(I)Z

    move-result v0

    .line 2
    invoke-virtual {p0, p1, v0}, Lr/e;->d(Lp/d;Z)V

    .line 3
    iget-object v1, p0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_12
    const/4 v5, 0x1

    if-ge v3, v1, :cond_2b

    .line 4
    iget-object v6, p0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/e;

    .line 5
    iget-object v7, v6, Lr/e;->S:[Z

    aput-boolean v2, v7, v2

    .line 6
    aput-boolean v2, v7, v5

    .line 7
    instance-of v6, v6, Lr/a;

    if-eqz v6, :cond_28

    move v4, v5

    :cond_28
    add-int/lit8 v3, v3, 0x1

    goto :goto_12

    :cond_2b
    const/4 v3, 0x2

    if-eqz v4, :cond_6e

    move v4, v2

    :goto_2f
    if-ge v4, v1, :cond_6e

    .line 8
    iget-object v6, p0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/e;

    .line 9
    instance-of v7, v6, Lr/a;

    if-eqz v7, :cond_6b

    .line 10
    check-cast v6, Lr/a;

    move v7, v2

    .line 11
    :goto_40
    iget v8, v6, Lr/i;->r0:I

    if-ge v7, v8, :cond_6b

    .line 12
    iget-object v8, v6, Lr/i;->q0:[Lr/e;

    aget-object v8, v8, v7

    .line 13
    iget-boolean v9, v6, Lr/a;->t0:Z

    if-nez v9, :cond_53

    invoke-virtual {v8}, Lr/e;->e()Z

    move-result v9

    if-nez v9, :cond_53

    goto :goto_68

    .line 14
    :cond_53
    iget v9, v6, Lr/a;->s0:I

    if-eqz v9, :cond_64

    if-ne v9, v5, :cond_5a

    goto :goto_64

    :cond_5a
    if-eq v9, v3, :cond_5f

    const/4 v10, 0x3

    if-ne v9, v10, :cond_68

    .line 15
    :cond_5f
    iget-object v8, v8, Lr/e;->S:[Z

    aput-boolean v5, v8, v5

    goto :goto_68

    .line 16
    :cond_64
    :goto_64
    iget-object v8, v8, Lr/e;->S:[Z

    aput-boolean v5, v8, v2

    :cond_68
    :goto_68
    add-int/lit8 v7, v7, 0x1

    goto :goto_40

    :cond_6b
    add-int/lit8 v4, v4, 0x1

    goto :goto_2f

    .line 17
    :cond_6e
    iget-object v4, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->clear()V

    move v4, v2

    :goto_74
    if-ge v4, v1, :cond_94

    .line 18
    iget-object v6, p0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/e;

    .line 19
    invoke-virtual {v6}, Lr/e;->c()Z

    move-result v7

    if-eqz v7, :cond_91

    .line 20
    instance-of v7, v6, Lr/k;

    if-eqz v7, :cond_8e

    .line 21
    iget-object v7, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v7, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_91

    .line 22
    :cond_8e
    invoke-virtual {v6, p1, v0}, Lr/e;->d(Lp/d;Z)V

    :cond_91
    :goto_91
    add-int/lit8 v4, v4, 0x1

    goto :goto_74

    .line 23
    :cond_94
    :goto_94
    iget-object v4, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->size()I

    move-result v4

    if-lez v4, :cond_fb

    .line 24
    iget-object v4, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->size()I

    move-result v4

    .line 25
    iget-object v6, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v6}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_a8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_d7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lr/e;

    .line 26
    check-cast v7, Lr/k;

    .line 27
    iget-object v8, p0, Lr/f;->K0:Ljava/util/HashSet;

    move v9, v2

    .line 28
    :goto_b9
    iget v10, v7, Lr/i;->r0:I

    if-ge v9, v10, :cond_cc

    .line 29
    iget-object v10, v7, Lr/i;->q0:[Lr/e;

    aget-object v10, v10, v9

    .line 30
    invoke-virtual {v8, v10}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_c9

    move v8, v5

    goto :goto_cd

    :cond_c9
    add-int/lit8 v9, v9, 0x1

    goto :goto_b9

    :cond_cc
    move v8, v2

    :goto_cd
    if-eqz v8, :cond_a8

    .line 31
    invoke-virtual {v7, p1, v0}, Lr/e;->d(Lp/d;Z)V

    .line 32
    iget-object v6, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v6, v7}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 33
    :cond_d7
    iget-object v6, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v6}, Ljava/util/HashSet;->size()I

    move-result v6

    if-ne v4, v6, :cond_94

    .line 34
    iget-object v4, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_e5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_f5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/e;

    .line 35
    invoke-virtual {v6, p1, v0}, Lr/e;->d(Lp/d;Z)V

    goto :goto_e5

    .line 36
    :cond_f5
    iget-object v4, p0, Lr/f;->K0:Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->clear()V

    goto :goto_94

    .line 37
    :cond_fb
    sget-boolean v4, Lp/d;->p:Z

    if-eqz v4, :cond_143

    .line 38
    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    move v6, v2

    :goto_105
    if-ge v6, v1, :cond_11b

    .line 39
    iget-object v7, p0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lr/e;

    .line 40
    invoke-virtual {v7}, Lr/e;->c()Z

    move-result v8

    if-nez v8, :cond_118

    .line 41
    invoke-virtual {v4, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_118
    add-int/lit8 v6, v6, 0x1

    goto :goto_105

    .line 42
    :cond_11b
    invoke-virtual {p0}, Lr/e;->m()I

    move-result v1

    if-ne v1, v3, :cond_123

    move v10, v2

    goto :goto_124

    :cond_123
    move v10, v5

    :goto_124
    const/4 v11, 0x0

    move-object v6, p0

    move-object v7, p0

    move-object v8, p1

    move-object v9, v4

    .line 43
    invoke-virtual/range {v6 .. v11}, Lr/e;->b(Lr/f;Lp/d;Ljava/util/HashSet;IZ)V

    .line 44
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_130
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_17d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/e;

    .line 45
    invoke-static {p0, p1, v3}, Lr/j;->a(Lr/f;Lp/d;Lr/e;)V

    .line 46
    invoke-virtual {v3, p1, v0}, Lr/e;->d(Lp/d;Z)V

    goto :goto_130

    :cond_143
    move v4, v2

    :goto_144
    if-ge v4, v1, :cond_17d

    .line 47
    iget-object v6, p0, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/e;

    .line 48
    instance-of v7, v6, Lr/f;

    if-eqz v7, :cond_16e

    .line 49
    iget-object v7, v6, Lr/e;->T:[I

    aget v8, v7, v2

    .line 50
    aget v9, v7, v5

    if-ne v8, v3, :cond_15c

    .line 51
    aput v5, v7, v2

    :cond_15c
    if-ne v9, v3, :cond_160

    .line 52
    aput v5, v7, v5

    .line 53
    :cond_160
    invoke-virtual {v6, p1, v0}, Lr/e;->d(Lp/d;Z)V

    if-ne v8, v3, :cond_168

    .line 54
    invoke-virtual {v6, v8}, Lr/e;->J(I)V

    :cond_168
    if-ne v9, v3, :cond_17a

    .line 55
    invoke-virtual {v6, v9}, Lr/e;->M(I)V

    goto :goto_17a

    .line 56
    :cond_16e
    invoke-static {p0, p1, v6}, Lr/j;->a(Lr/f;Lp/d;Lr/e;)V

    .line 57
    invoke-virtual {v6}, Lr/e;->c()Z

    move-result v7

    if-nez v7, :cond_17a

    .line 58
    invoke-virtual {v6, p1, v0}, Lr/e;->d(Lp/d;Z)V

    :cond_17a
    :goto_17a
    add-int/lit8 v4, v4, 0x1

    goto :goto_144

    .line 59
    :cond_17d
    iget v0, p0, Lr/f;->z0:I

    const/4 v1, 0x0

    if-lez v0, :cond_185

    .line 60
    invoke-static {p0, p1, v1, v2}, Lr/b;->a(Lr/f;Lp/d;Ljava/util/ArrayList;I)V

    .line 61
    :cond_185
    iget v0, p0, Lr/f;->A0:I

    if-lez v0, :cond_18c

    .line 62
    invoke-static {p0, p1, v1, v5}, Lr/b;->a(Lr/f;Lp/d;Ljava/util/ArrayList;I)V

    :cond_18c
    return v5
.end method

.method public T(Lr/d;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lr/f;->J0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1c

    .line 2
    invoke-virtual {p1}, Lr/d;->c()I

    move-result v0

    iget-object v1, p0, Lr/f;->J0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    if-le v0, v1, :cond_23

    .line 3
    :cond_1c
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lr/f;->J0:Ljava/lang/ref/WeakReference;

    :cond_23
    return-void
.end method

.method public U(Lr/d;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lr/f;->H0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1c

    .line 2
    invoke-virtual {p1}, Lr/d;->c()I

    move-result v0

    iget-object v1, p0, Lr/f;->H0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    if-le v0, v1, :cond_23

    .line 3
    :cond_1c
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lr/f;->H0:Ljava/lang/ref/WeakReference;

    :cond_23
    return-void
.end method

.method public V(Lr/d;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lr/f;->I0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1c

    .line 2
    invoke-virtual {p1}, Lr/d;->c()I

    move-result v0

    iget-object v1, p0, Lr/f;->I0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    if-le v0, v1, :cond_23

    .line 3
    :cond_1c
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lr/f;->I0:Ljava/lang/ref/WeakReference;

    :cond_23
    return-void
.end method

.method public W(Lr/d;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lr/f;->G0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1c

    .line 2
    invoke-virtual {p1}, Lr/d;->c()I

    move-result v0

    iget-object v1, p0, Lr/f;->G0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    if-le v0, v1, :cond_23

    .line 3
    :cond_1c
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lr/f;->G0:Ljava/lang/ref/WeakReference;

    :cond_23
    return-void
.end method

.method public X(ZI)Z
    .registers 14

    .line 1
    iget-object v0, p0, Lr/f;->s0:Ls/f;

    const/4 v1, 0x1

    and-int/2addr p1, v1

    .line 2
    iget-object v2, v0, Ls/f;->a:Lr/f;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Lr/e;->k(I)I

    move-result v2

    .line 3
    iget-object v4, v0, Ls/f;->a:Lr/f;

    invoke-virtual {v4, v1}, Lr/e;->k(I)I

    move-result v4

    .line 4
    iget-object v5, v0, Ls/f;->a:Lr/f;

    invoke-virtual {v5}, Lr/e;->s()I

    move-result v5

    .line 5
    iget-object v6, v0, Ls/f;->a:Lr/f;

    invoke-virtual {v6}, Lr/e;->t()I

    move-result v6

    if-eqz p1, :cond_80

    const/4 v7, 0x2

    if-eq v2, v7, :cond_24

    if-ne v4, v7, :cond_80

    .line 6
    :cond_24
    iget-object v8, v0, Ls/f;->e:Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_2a
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_41

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ls/q;

    .line 7
    iget v10, v9, Ls/q;->f:I

    if-ne v10, p2, :cond_2a

    .line 8
    invoke-virtual {v9}, Ls/q;->k()Z

    move-result v9

    if-nez v9, :cond_2a

    move p1, v3

    :cond_41
    if-nez p2, :cond_62

    if-eqz p1, :cond_80

    if-ne v2, v7, :cond_80

    .line 9
    iget-object p1, v0, Ls/f;->a:Lr/f;

    .line 10
    iget-object v7, p1, Lr/e;->T:[I

    aput v1, v7, v3

    .line 11
    invoke-virtual {v0, p1, v3}, Ls/f;->d(Lr/f;I)I

    move-result v7

    invoke-virtual {p1, v7}, Lr/e;->N(I)V

    .line 12
    iget-object p1, v0, Ls/f;->a:Lr/f;

    iget-object v7, p1, Lr/e;->d:Ls/m;

    iget-object v7, v7, Ls/q;->e:Ls/h;

    invoke-virtual {p1}, Lr/e;->r()I

    move-result p1

    invoke-virtual {v7, p1}, Ls/h;->c(I)V

    goto :goto_80

    :cond_62
    if-eqz p1, :cond_80

    if-ne v4, v7, :cond_80

    .line 13
    iget-object p1, v0, Ls/f;->a:Lr/f;

    .line 14
    iget-object v7, p1, Lr/e;->T:[I

    aput v1, v7, v1

    .line 15
    invoke-virtual {v0, p1, v1}, Ls/f;->d(Lr/f;I)I

    move-result v7

    invoke-virtual {p1, v7}, Lr/e;->I(I)V

    .line 16
    iget-object p1, v0, Ls/f;->a:Lr/f;

    iget-object v7, p1, Lr/e;->e:Ls/o;

    iget-object v7, v7, Ls/q;->e:Ls/h;

    invoke-virtual {p1}, Lr/e;->l()I

    move-result p1

    invoke-virtual {v7, p1}, Ls/h;->c(I)V

    :cond_80
    :goto_80
    const/4 p1, 0x4

    if-nez p2, :cond_a8

    .line 17
    iget-object v6, v0, Ls/f;->a:Lr/f;

    iget-object v7, v6, Lr/e;->T:[I

    aget v8, v7, v3

    if-eq v8, v1, :cond_8f

    aget v7, v7, v3

    if-ne v7, p1, :cond_b5

    .line 18
    :cond_8f
    invoke-virtual {v6}, Lr/e;->r()I

    move-result p1

    add-int/2addr p1, v5

    .line 19
    iget-object v6, v0, Ls/f;->a:Lr/f;

    iget-object v6, v6, Lr/e;->d:Ls/m;

    iget-object v6, v6, Ls/q;->i:Ls/g;

    invoke-virtual {v6, p1}, Ls/g;->c(I)V

    .line 20
    iget-object v6, v0, Ls/f;->a:Lr/f;

    iget-object v6, v6, Lr/e;->d:Ls/m;

    iget-object v6, v6, Ls/q;->e:Ls/h;

    sub-int/2addr p1, v5

    invoke-virtual {v6, p1}, Ls/h;->c(I)V

    goto :goto_cf

    .line 21
    :cond_a8
    iget-object v5, v0, Ls/f;->a:Lr/f;

    iget-object v7, v5, Lr/e;->T:[I

    aget v8, v7, v1

    if-eq v8, v1, :cond_b7

    aget v7, v7, v1

    if-ne v7, p1, :cond_b5

    goto :goto_b7

    :cond_b5
    move p1, v3

    goto :goto_d0

    .line 22
    :cond_b7
    :goto_b7
    invoke-virtual {v5}, Lr/e;->l()I

    move-result p1

    add-int/2addr p1, v6

    .line 23
    iget-object v5, v0, Ls/f;->a:Lr/f;

    iget-object v5, v5, Lr/e;->e:Ls/o;

    iget-object v5, v5, Ls/q;->i:Ls/g;

    invoke-virtual {v5, p1}, Ls/g;->c(I)V

    .line 24
    iget-object v5, v0, Ls/f;->a:Lr/f;

    iget-object v5, v5, Lr/e;->e:Ls/o;

    iget-object v5, v5, Ls/q;->e:Ls/h;

    sub-int/2addr p1, v6

    invoke-virtual {v5, p1}, Ls/h;->c(I)V

    :goto_cf
    move p1, v1

    .line 25
    :goto_d0
    invoke-virtual {v0}, Ls/f;->g()V

    .line 26
    iget-object v5, v0, Ls/f;->e:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_d9
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_f9

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ls/q;

    .line 27
    iget v7, v6, Ls/q;->f:I

    if-eq v7, p2, :cond_ea

    goto :goto_d9

    .line 28
    :cond_ea
    iget-object v7, v6, Ls/q;->b:Lr/e;

    iget-object v8, v0, Ls/f;->a:Lr/f;

    if-ne v7, v8, :cond_f5

    iget-boolean v7, v6, Ls/q;->g:Z

    if-nez v7, :cond_f5

    goto :goto_d9

    .line 29
    :cond_f5
    invoke-virtual {v6}, Ls/q;->e()V

    goto :goto_d9

    .line 30
    :cond_f9
    iget-object v5, v0, Ls/f;->e:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_ff
    :goto_ff
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_132

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ls/q;

    .line 31
    iget v7, v6, Ls/q;->f:I

    if-eq v7, p2, :cond_110

    goto :goto_ff

    :cond_110
    if-nez p1, :cond_119

    .line 32
    iget-object v7, v6, Ls/q;->b:Lr/e;

    iget-object v8, v0, Ls/f;->a:Lr/f;

    if-ne v7, v8, :cond_119

    goto :goto_ff

    .line 33
    :cond_119
    iget-object v7, v6, Ls/q;->h:Ls/g;

    iget-boolean v7, v7, Ls/g;->j:Z

    if-nez v7, :cond_120

    goto :goto_131

    .line 34
    :cond_120
    iget-object v7, v6, Ls/q;->i:Ls/g;

    iget-boolean v7, v7, Ls/g;->j:Z

    if-nez v7, :cond_127

    goto :goto_131

    .line 35
    :cond_127
    instance-of v7, v6, Ls/c;

    if-nez v7, :cond_ff

    iget-object v6, v6, Ls/q;->e:Ls/h;

    iget-boolean v6, v6, Ls/g;->j:Z

    if-nez v6, :cond_ff

    :goto_131
    move v1, v3

    .line 36
    :cond_132
    iget-object p1, v0, Ls/f;->a:Lr/f;

    invoke-virtual {p1, v2}, Lr/e;->J(I)V

    .line 37
    iget-object p1, v0, Ls/f;->a:Lr/f;

    invoke-virtual {p1, v4}, Lr/e;->M(I)V

    return v1
.end method

.method public Y()V
    .registers 3

    .line 1
    iget-object v0, p0, Lr/f;->s0:Ls/f;

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, v0, Ls/f;->b:Z

    return-void
.end method

.method public a0(I)Z
    .registers 3

    .line 1
    iget v0, p0, Lr/f;->D0:I

    and-int/2addr v0, p1

    if-ne v0, p1, :cond_7

    const/4 p1, 0x1

    goto :goto_8

    :cond_7
    const/4 p1, 0x0

    :goto_8
    return p1
.end method

.method public b0(I)V
    .registers 2

    .line 1
    iput p1, p0, Lr/f;->D0:I

    const/16 p1, 0x200

    .line 2
    invoke-virtual {p0, p1}, Lr/f;->a0(I)Z

    move-result p1

    sput-boolean p1, Lp/d;->p:Z

    return-void
.end method
