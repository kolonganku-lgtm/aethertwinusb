###### Class r.e (r.e)
.class public Lr/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:F

.field public B:[I

.field public C:F

.field public D:Z

.field public E:Z

.field public F:Z

.field public G:I

.field public H:I

.field public I:Lr/d;

.field public J:Lr/d;

.field public K:Lr/d;

.field public L:Lr/d;

.field public M:Lr/d;

.field public N:Lr/d;

.field public O:Lr/d;

.field public P:Lr/d;

.field public Q:[Lr/d;

.field public R:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lr/d;",
            ">;"
        }
    .end annotation
.end field

.field public S:[Z

.field public T:[I

.field public U:Lr/e;

.field public V:I

.field public W:I

.field public X:F

.field public Y:I

.field public Z:I

.field public a:Z

.field public a0:I

.field public b:Ls/c;

.field public b0:I

.field public c:Ls/c;

.field public c0:I

.field public d:Ls/m;

.field public d0:I

.field public e:Ls/o;

.field public e0:F

.field public f:[Z

.field public f0:F

.field public g:Z

.field public g0:Ljava/lang/Object;

.field public h:I

.field public h0:I

.field public i:I

.field public i0:Ljava/lang/String;

.field public j:Z

.field public j0:I

.field public k:Z

.field public k0:I

.field public l:Z

.field public l0:[F

.field public m:Z

.field public m0:[Lr/e;

.field public n:I

.field public n0:[Lr/e;

.field public o:I

.field public o0:I

.field public p:I

.field public p0:I

.field public q:I

.field public r:I

.field public s:[I

.field public t:I

.field public u:I

.field public v:F

.field public w:I

.field public x:I

.field public y:F

.field public z:I


# direct methods
.method public constructor <init>()V
    .registers 14

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lr/e;->a:Z

    const/4 v1, 0x0

    .line 3
    iput-object v1, p0, Lr/e;->d:Ls/m;

    .line 4
    iput-object v1, p0, Lr/e;->e:Ls/o;

    const/4 v2, 0x2

    new-array v3, v2, [Z

    .line 5
    fill-array-data v3, :array_138

    iput-object v3, p0, Lr/e;->f:[Z

    const/4 v3, 0x1

    .line 6
    iput-boolean v3, p0, Lr/e;->g:Z

    const/4 v4, -0x1

    .line 7
    iput v4, p0, Lr/e;->h:I

    .line 8
    iput v4, p0, Lr/e;->i:I

    .line 9
    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 10
    iput-boolean v0, p0, Lr/e;->j:Z

    .line 11
    iput-boolean v0, p0, Lr/e;->k:Z

    .line 12
    iput-boolean v0, p0, Lr/e;->l:Z

    .line 13
    iput-boolean v0, p0, Lr/e;->m:Z

    .line 14
    iput v4, p0, Lr/e;->n:I

    .line 15
    iput v4, p0, Lr/e;->o:I

    .line 16
    iput v0, p0, Lr/e;->p:I

    .line 17
    iput v0, p0, Lr/e;->q:I

    .line 18
    iput v0, p0, Lr/e;->r:I

    new-array v5, v2, [I

    .line 19
    iput-object v5, p0, Lr/e;->s:[I

    .line 20
    iput v0, p0, Lr/e;->t:I

    .line 21
    iput v0, p0, Lr/e;->u:I

    const/high16 v5, 0x3f800000    # 1.0f

    .line 22
    iput v5, p0, Lr/e;->v:F

    .line 23
    iput v0, p0, Lr/e;->w:I

    .line 24
    iput v0, p0, Lr/e;->x:I

    .line 25
    iput v5, p0, Lr/e;->y:F

    .line 26
    iput v4, p0, Lr/e;->z:I

    .line 27
    iput v5, p0, Lr/e;->A:F

    new-array v5, v2, [I

    .line 28
    fill-array-data v5, :array_13e

    iput-object v5, p0, Lr/e;->B:[I

    const/4 v5, 0x0

    .line 29
    iput v5, p0, Lr/e;->C:F

    .line 30
    iput-boolean v0, p0, Lr/e;->D:Z

    .line 31
    iput-boolean v0, p0, Lr/e;->F:Z

    .line 32
    iput v0, p0, Lr/e;->G:I

    .line 33
    iput v0, p0, Lr/e;->H:I

    .line 34
    new-instance v6, Lr/d;

    sget-object v7, Lr/d$a;->d:Lr/d$a;

    invoke-direct {v6, p0, v7}, Lr/d;-><init>(Lr/e;Lr/d$a;)V

    iput-object v6, p0, Lr/e;->I:Lr/d;

    .line 35
    new-instance v7, Lr/d;

    sget-object v8, Lr/d$a;->e:Lr/d$a;

    invoke-direct {v7, p0, v8}, Lr/d;-><init>(Lr/e;Lr/d$a;)V

    iput-object v7, p0, Lr/e;->J:Lr/d;

    .line 36
    new-instance v8, Lr/d;

    sget-object v9, Lr/d$a;->f:Lr/d$a;

    invoke-direct {v8, p0, v9}, Lr/d;-><init>(Lr/e;Lr/d$a;)V

    iput-object v8, p0, Lr/e;->K:Lr/d;

    .line 37
    new-instance v9, Lr/d;

    sget-object v10, Lr/d$a;->g:Lr/d$a;

    invoke-direct {v9, p0, v10}, Lr/d;-><init>(Lr/e;Lr/d$a;)V

    iput-object v9, p0, Lr/e;->L:Lr/d;

    .line 38
    new-instance v10, Lr/d;

    sget-object v11, Lr/d$a;->h:Lr/d$a;

    invoke-direct {v10, p0, v11}, Lr/d;-><init>(Lr/e;Lr/d$a;)V

    iput-object v10, p0, Lr/e;->M:Lr/d;

    .line 39
    new-instance v11, Lr/d;

    sget-object v12, Lr/d$a;->j:Lr/d$a;

    invoke-direct {v11, p0, v12}, Lr/d;-><init>(Lr/e;Lr/d$a;)V

    iput-object v11, p0, Lr/e;->N:Lr/d;

    .line 40
    new-instance v11, Lr/d;

    sget-object v12, Lr/d$a;->k:Lr/d$a;

    invoke-direct {v11, p0, v12}, Lr/d;-><init>(Lr/e;Lr/d$a;)V

    iput-object v11, p0, Lr/e;->O:Lr/d;

    .line 41
    new-instance v11, Lr/d;

    sget-object v12, Lr/d$a;->i:Lr/d$a;

    invoke-direct {v11, p0, v12}, Lr/d;-><init>(Lr/e;Lr/d$a;)V

    iput-object v11, p0, Lr/e;->P:Lr/d;

    const/4 v12, 0x6

    new-array v12, v12, [Lr/d;

    aput-object v6, v12, v0

    aput-object v8, v12, v3

    aput-object v7, v12, v2

    const/4 v6, 0x3

    aput-object v9, v12, v6

    const/4 v6, 0x4

    aput-object v10, v12, v6

    const/4 v6, 0x5

    aput-object v11, v12, v6

    .line 42
    iput-object v12, p0, Lr/e;->Q:[Lr/d;

    .line 43
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, p0, Lr/e;->R:Ljava/util/ArrayList;

    new-array v7, v2, [Z

    .line 44
    iput-object v7, p0, Lr/e;->S:[Z

    new-array v7, v2, [I

    fill-array-data v7, :array_146

    .line 45
    iput-object v7, p0, Lr/e;->T:[I

    .line 46
    iput-object v1, p0, Lr/e;->U:Lr/e;

    .line 47
    iput v0, p0, Lr/e;->V:I

    .line 48
    iput v0, p0, Lr/e;->W:I

    .line 49
    iput v5, p0, Lr/e;->X:F

    .line 50
    iput v4, p0, Lr/e;->Y:I

    .line 51
    iput v0, p0, Lr/e;->Z:I

    .line 52
    iput v0, p0, Lr/e;->a0:I

    .line 53
    iput v0, p0, Lr/e;->b0:I

    const/high16 v5, 0x3f000000    # 0.5f

    .line 54
    iput v5, p0, Lr/e;->e0:F

    .line 55
    iput v5, p0, Lr/e;->f0:F

    .line 56
    iput v0, p0, Lr/e;->h0:I

    .line 57
    iput-object v1, p0, Lr/e;->i0:Ljava/lang/String;

    .line 58
    iput v0, p0, Lr/e;->j0:I

    .line 59
    iput v0, p0, Lr/e;->k0:I

    new-array v5, v2, [F

    .line 60
    fill-array-data v5, :array_14e

    iput-object v5, p0, Lr/e;->l0:[F

    new-array v5, v2, [Lr/e;

    aput-object v1, v5, v0

    aput-object v1, v5, v3

    .line 61
    iput-object v5, p0, Lr/e;->m0:[Lr/e;

    new-array v2, v2, [Lr/e;

    aput-object v1, v2, v0

    aput-object v1, v2, v3

    .line 62
    iput-object v2, p0, Lr/e;->n0:[Lr/e;

    .line 63
    iput v4, p0, Lr/e;->o0:I

    .line 64
    iput v4, p0, Lr/e;->p0:I

    .line 65
    iget-object v0, p0, Lr/e;->I:Lr/d;

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    iget-object v0, p0, Lr/e;->R:Ljava/util/ArrayList;

    iget-object v1, p0, Lr/e;->J:Lr/d;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    iget-object v0, p0, Lr/e;->R:Ljava/util/ArrayList;

    iget-object v1, p0, Lr/e;->K:Lr/d;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    iget-object v0, p0, Lr/e;->R:Ljava/util/ArrayList;

    iget-object v1, p0, Lr/e;->L:Lr/d;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    iget-object v0, p0, Lr/e;->R:Ljava/util/ArrayList;

    iget-object v1, p0, Lr/e;->N:Lr/d;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    iget-object v0, p0, Lr/e;->R:Ljava/util/ArrayList;

    iget-object v1, p0, Lr/e;->O:Lr/d;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    iget-object v0, p0, Lr/e;->R:Ljava/util/ArrayList;

    iget-object v1, p0, Lr/e;->P:Lr/d;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    iget-object v0, p0, Lr/e;->R:Ljava/util/ArrayList;

    iget-object v1, p0, Lr/e;->M:Lr/d;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :array_138
    .array-data 1
        0x1t
        0x1t
    .end array-data

    nop

    :array_13e
    .array-data 4
        0x7fffffff
        0x7fffffff
    .end array-data

    :array_146
    .array-data 4
        0x1
        0x1
    .end array-data

    :array_14e
    .array-data 4
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
    .end array-data
.end method


# virtual methods
.method public A()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lr/e;->j:Z

    if-nez v0, :cond_13

    iget-object v0, p0, Lr/e;->I:Lr/d;

    .line 2
    iget-boolean v0, v0, Lr/d;->c:Z

    if-eqz v0, :cond_11

    .line 3
    iget-object v0, p0, Lr/e;->K:Lr/d;

    .line 4
    iget-boolean v0, v0, Lr/d;->c:Z

    if-eqz v0, :cond_11

    goto :goto_13

    :cond_11
    const/4 v0, 0x0

    goto :goto_14

    :cond_13
    :goto_13
    const/4 v0, 0x1

    :goto_14
    return v0
.end method

.method public B()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lr/e;->k:Z

    if-nez v0, :cond_13

    iget-object v0, p0, Lr/e;->J:Lr/d;

    .line 2
    iget-boolean v0, v0, Lr/d;->c:Z

    if-eqz v0, :cond_11

    .line 3
    iget-object v0, p0, Lr/e;->L:Lr/d;

    .line 4
    iget-boolean v0, v0, Lr/d;->c:Z

    if-eqz v0, :cond_11

    goto :goto_13

    :cond_11
    const/4 v0, 0x0

    goto :goto_14

    :cond_13
    :goto_13
    const/4 v0, 0x1

    :goto_14
    return v0
.end method

.method public C()V
    .registers 6

    .line 1
    iget-object v0, p0, Lr/e;->I:Lr/d;

    invoke-virtual {v0}, Lr/d;->h()V

    .line 2
    iget-object v0, p0, Lr/e;->J:Lr/d;

    invoke-virtual {v0}, Lr/d;->h()V

    .line 3
    iget-object v0, p0, Lr/e;->K:Lr/d;

    invoke-virtual {v0}, Lr/d;->h()V

    .line 4
    iget-object v0, p0, Lr/e;->L:Lr/d;

    invoke-virtual {v0}, Lr/d;->h()V

    .line 5
    iget-object v0, p0, Lr/e;->M:Lr/d;

    invoke-virtual {v0}, Lr/d;->h()V

    .line 6
    iget-object v0, p0, Lr/e;->N:Lr/d;

    invoke-virtual {v0}, Lr/d;->h()V

    .line 7
    iget-object v0, p0, Lr/e;->O:Lr/d;

    invoke-virtual {v0}, Lr/d;->h()V

    .line 8
    iget-object v0, p0, Lr/e;->P:Lr/d;

    invoke-virtual {v0}, Lr/d;->h()V

    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lr/e;->U:Lr/e;

    const/4 v1, 0x0

    .line 10
    iput v1, p0, Lr/e;->C:F

    const/4 v2, 0x0

    .line 11
    iput v2, p0, Lr/e;->V:I

    .line 12
    iput v2, p0, Lr/e;->W:I

    .line 13
    iput v1, p0, Lr/e;->X:F

    const/4 v1, -0x1

    .line 14
    iput v1, p0, Lr/e;->Y:I

    .line 15
    iput v2, p0, Lr/e;->Z:I

    .line 16
    iput v2, p0, Lr/e;->a0:I

    .line 17
    iput v2, p0, Lr/e;->b0:I

    .line 18
    iput v2, p0, Lr/e;->c0:I

    .line 19
    iput v2, p0, Lr/e;->d0:I

    const/high16 v3, 0x3f000000    # 0.5f

    .line 20
    iput v3, p0, Lr/e;->e0:F

    .line 21
    iput v3, p0, Lr/e;->f0:F

    .line 22
    iget-object v3, p0, Lr/e;->T:[I

    const/4 v4, 0x1

    aput v4, v3, v2

    .line 23
    aput v4, v3, v4

    .line 24
    iput-object v0, p0, Lr/e;->g0:Ljava/lang/Object;

    .line 25
    iput v2, p0, Lr/e;->h0:I

    .line 26
    iput v2, p0, Lr/e;->j0:I

    .line 27
    iput v2, p0, Lr/e;->k0:I

    .line 28
    iget-object v0, p0, Lr/e;->l0:[F

    const/high16 v3, -0x40800000    # -1.0f

    aput v3, v0, v2

    .line 29
    aput v3, v0, v4

    .line 30
    iput v1, p0, Lr/e;->n:I

    .line 31
    iput v1, p0, Lr/e;->o:I

    .line 32
    iget-object v0, p0, Lr/e;->B:[I

    const v3, 0x7fffffff

    aput v3, v0, v2

    .line 33
    aput v3, v0, v4

    .line 34
    iput v2, p0, Lr/e;->q:I

    .line 35
    iput v2, p0, Lr/e;->r:I

    const/high16 v0, 0x3f800000    # 1.0f

    .line 36
    iput v0, p0, Lr/e;->v:F

    .line 37
    iput v0, p0, Lr/e;->y:F

    .line 38
    iput v3, p0, Lr/e;->u:I

    .line 39
    iput v3, p0, Lr/e;->x:I

    .line 40
    iput v2, p0, Lr/e;->t:I

    .line 41
    iput v2, p0, Lr/e;->w:I

    .line 42
    iput v1, p0, Lr/e;->z:I

    .line 43
    iput v0, p0, Lr/e;->A:F

    .line 44
    iget-object v0, p0, Lr/e;->f:[Z

    aput-boolean v4, v0, v2

    .line 45
    aput-boolean v4, v0, v4

    .line 46
    iput-boolean v2, p0, Lr/e;->F:Z

    .line 47
    iget-object v0, p0, Lr/e;->S:[Z

    aput-boolean v2, v0, v2

    .line 48
    aput-boolean v2, v0, v4

    .line 49
    iput-boolean v4, p0, Lr/e;->g:Z

    .line 50
    iget-object v0, p0, Lr/e;->s:[I

    aput v2, v0, v2

    .line 51
    aput v2, v0, v4

    .line 52
    iput v1, p0, Lr/e;->h:I

    .line 53
    iput v1, p0, Lr/e;->i:I

    return-void
.end method

.method public D()V
    .registers 5

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lr/e;->j:Z

    .line 2
    iput-boolean v0, p0, Lr/e;->k:Z

    .line 3
    iput-boolean v0, p0, Lr/e;->l:Z

    .line 4
    iput-boolean v0, p0, Lr/e;->m:Z

    .line 5
    iget-object v1, p0, Lr/e;->R:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    move v2, v0

    :goto_10
    if-ge v2, v1, :cond_21

    .line 6
    iget-object v3, p0, Lr/e;->R:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 7
    iput-boolean v0, v3, Lr/d;->c:Z

    .line 8
    iput v0, v3, Lr/d;->b:I

    add-int/lit8 v2, v2, 0x1

    goto :goto_10

    :cond_21
    return-void
.end method

.method public E(Lp/c;)V
    .registers 2

    .line 1
    iget-object p1, p0, Lr/e;->I:Lr/d;

    invoke-virtual {p1}, Lr/d;->i()V

    .line 2
    iget-object p1, p0, Lr/e;->J:Lr/d;

    invoke-virtual {p1}, Lr/d;->i()V

    .line 3
    iget-object p1, p0, Lr/e;->K:Lr/d;

    invoke-virtual {p1}, Lr/d;->i()V

    .line 4
    iget-object p1, p0, Lr/e;->L:Lr/d;

    invoke-virtual {p1}, Lr/d;->i()V

    .line 5
    iget-object p1, p0, Lr/e;->M:Lr/d;

    invoke-virtual {p1}, Lr/d;->i()V

    .line 6
    iget-object p1, p0, Lr/e;->P:Lr/d;

    invoke-virtual {p1}, Lr/d;->i()V

    .line 7
    iget-object p1, p0, Lr/e;->N:Lr/d;

    invoke-virtual {p1}, Lr/d;->i()V

    .line 8
    iget-object p1, p0, Lr/e;->O:Lr/d;

    invoke-virtual {p1}, Lr/d;->i()V

    return-void
.end method

.method public F(I)V
    .registers 2

    .line 1
    iput p1, p0, Lr/e;->b0:I

    if-lez p1, :cond_6

    const/4 p1, 0x1

    goto :goto_7

    :cond_6
    const/4 p1, 0x0

    .line 2
    :goto_7
    iput-boolean p1, p0, Lr/e;->D:Z

    return-void
.end method

.method public G(II)V
    .registers 5

    .line 1
    iget-boolean v0, p0, Lr/e;->j:Z

    if-eqz v0, :cond_5

    return-void

    .line 2
    :cond_5
    iget-object v0, p0, Lr/e;->I:Lr/d;

    .line 3
    iput p1, v0, Lr/d;->b:I

    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lr/d;->c:Z

    .line 5
    iget-object v0, p0, Lr/e;->K:Lr/d;

    .line 6
    iput p2, v0, Lr/d;->b:I

    .line 7
    iput-boolean v1, v0, Lr/d;->c:Z

    .line 8
    iput p1, p0, Lr/e;->Z:I

    sub-int/2addr p2, p1

    .line 9
    iput p2, p0, Lr/e;->V:I

    .line 10
    iput-boolean v1, p0, Lr/e;->j:Z

    return-void
.end method

.method public H(II)V
    .registers 5

    .line 1
    iget-boolean v0, p0, Lr/e;->k:Z

    if-eqz v0, :cond_5

    return-void

    .line 2
    :cond_5
    iget-object v0, p0, Lr/e;->J:Lr/d;

    .line 3
    iput p1, v0, Lr/d;->b:I

    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lr/d;->c:Z

    .line 5
    iget-object v0, p0, Lr/e;->L:Lr/d;

    .line 6
    iput p2, v0, Lr/d;->b:I

    .line 7
    iput-boolean v1, v0, Lr/d;->c:Z

    .line 8
    iput p1, p0, Lr/e;->a0:I

    sub-int/2addr p2, p1

    .line 9
    iput p2, p0, Lr/e;->W:I

    .line 10
    iget-boolean p2, p0, Lr/e;->D:Z

    if-eqz p2, :cond_23

    .line 11
    iget-object p2, p0, Lr/e;->M:Lr/d;

    iget v0, p0, Lr/e;->b0:I

    add-int/2addr p1, v0

    invoke-virtual {p2, p1}, Lr/d;->j(I)V

    .line 12
    :cond_23
    iput-boolean v1, p0, Lr/e;->k:Z

    return-void
.end method

.method public I(I)V
    .registers 3

    .line 1
    iput p1, p0, Lr/e;->W:I

    .line 2
    iget v0, p0, Lr/e;->d0:I

    if-ge p1, v0, :cond_8

    .line 3
    iput v0, p0, Lr/e;->W:I

    :cond_8
    return-void
.end method

.method public J(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Lr/e;->T:[I

    const/4 v1, 0x0

    aput p1, v0, v1

    return-void
.end method

.method public K(I)V
    .registers 2

    if-gez p1, :cond_6

    const/4 p1, 0x0

    .line 1
    iput p1, p0, Lr/e;->d0:I

    goto :goto_8

    .line 2
    :cond_6
    iput p1, p0, Lr/e;->d0:I

    :goto_8
    return-void
.end method

.method public L(I)V
    .registers 2

    if-gez p1, :cond_6

    const/4 p1, 0x0

    .line 1
    iput p1, p0, Lr/e;->c0:I

    goto :goto_8

    .line 2
    :cond_6
    iput p1, p0, Lr/e;->c0:I

    :goto_8
    return-void
.end method

.method public M(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Lr/e;->T:[I

    const/4 v1, 0x1

    aput p1, v0, v1

    return-void
.end method

.method public N(I)V
    .registers 3

    .line 1
    iput p1, p0, Lr/e;->V:I

    .line 2
    iget v0, p0, Lr/e;->c0:I

    if-ge p1, v0, :cond_8

    .line 3
    iput v0, p0, Lr/e;->V:I

    :cond_8
    return-void
.end method

.method public O(ZZ)V
    .registers 10

    .line 1
    iget-object v0, p0, Lr/e;->d:Ls/m;

    .line 2
    iget-boolean v1, v0, Ls/q;->g:Z

    and-int/2addr p1, v1

    .line 3
    iget-object v1, p0, Lr/e;->e:Ls/o;

    .line 4
    iget-boolean v2, v1, Ls/q;->g:Z

    and-int/2addr p2, v2

    .line 5
    iget-object v2, v0, Ls/q;->h:Ls/g;

    iget v2, v2, Ls/g;->g:I

    .line 6
    iget-object v3, v1, Ls/q;->h:Ls/g;

    iget v3, v3, Ls/g;->g:I

    .line 7
    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget v0, v0, Ls/g;->g:I

    .line 8
    iget-object v1, v1, Ls/q;->i:Ls/g;

    iget v1, v1, Ls/g;->g:I

    sub-int v4, v0, v2

    sub-int v5, v1, v3

    const/4 v6, 0x0

    if-ltz v4, :cond_38

    if-ltz v5, :cond_38

    const/high16 v4, -0x80000000

    if-eq v2, v4, :cond_38

    const v5, 0x7fffffff

    if-eq v2, v5, :cond_38

    if-eq v3, v4, :cond_38

    if-eq v3, v5, :cond_38

    if-eq v0, v4, :cond_38

    if-eq v0, v5, :cond_38

    if-eq v1, v4, :cond_38

    if-ne v1, v5, :cond_3c

    :cond_38
    move v0, v6

    move v1, v0

    move v2, v1

    move v3, v2

    :cond_3c
    sub-int/2addr v0, v2

    sub-int/2addr v1, v3

    if-eqz p1, :cond_42

    .line 9
    iput v2, p0, Lr/e;->Z:I

    :cond_42
    if-eqz p2, :cond_46

    .line 10
    iput v3, p0, Lr/e;->a0:I

    .line 11
    :cond_46
    iget v2, p0, Lr/e;->h0:I

    const/16 v3, 0x8

    if-ne v2, v3, :cond_51

    .line 12
    iput v6, p0, Lr/e;->V:I

    .line 13
    iput v6, p0, Lr/e;->W:I

    return-void

    :cond_51
    const/4 v2, 0x1

    if-eqz p1, :cond_67

    .line 14
    iget-object p1, p0, Lr/e;->T:[I

    aget p1, p1, v6

    if-ne p1, v2, :cond_5f

    iget p1, p0, Lr/e;->V:I

    if-ge v0, p1, :cond_5f

    move v0, p1

    .line 15
    :cond_5f
    iput v0, p0, Lr/e;->V:I

    .line 16
    iget p1, p0, Lr/e;->c0:I

    if-ge v0, p1, :cond_67

    .line 17
    iput p1, p0, Lr/e;->V:I

    :cond_67
    if-eqz p2, :cond_7c

    .line 18
    iget-object p1, p0, Lr/e;->T:[I

    aget p1, p1, v2

    if-ne p1, v2, :cond_74

    iget p1, p0, Lr/e;->W:I

    if-ge v1, p1, :cond_74

    move v1, p1

    .line 19
    :cond_74
    iput v1, p0, Lr/e;->W:I

    .line 20
    iget p1, p0, Lr/e;->d0:I

    if-ge v1, p1, :cond_7c

    .line 21
    iput p1, p0, Lr/e;->W:I

    :cond_7c
    return-void
.end method

.method public P(Lp/d;Z)V
    .registers 9

    .line 1
    iget-object v0, p0, Lr/e;->I:Lr/d;

    invoke-virtual {p1, v0}, Lp/d;->o(Ljava/lang/Object;)I

    move-result v0

    .line 2
    iget-object v1, p0, Lr/e;->J:Lr/d;

    invoke-virtual {p1, v1}, Lp/d;->o(Ljava/lang/Object;)I

    move-result v1

    .line 3
    iget-object v2, p0, Lr/e;->K:Lr/d;

    invoke-virtual {p1, v2}, Lp/d;->o(Ljava/lang/Object;)I

    move-result v2

    .line 4
    iget-object v3, p0, Lr/e;->L:Lr/d;

    invoke-virtual {p1, v3}, Lp/d;->o(Ljava/lang/Object;)I

    move-result p1

    if-eqz p2, :cond_2e

    .line 5
    iget-object v3, p0, Lr/e;->d:Ls/m;

    if-eqz v3, :cond_2e

    iget-object v4, v3, Ls/q;->h:Ls/g;

    iget-boolean v5, v4, Ls/g;->j:Z

    if-eqz v5, :cond_2e

    iget-object v3, v3, Ls/q;->i:Ls/g;

    iget-boolean v5, v3, Ls/g;->j:Z

    if-eqz v5, :cond_2e

    .line 6
    iget v0, v4, Ls/g;->g:I

    .line 7
    iget v2, v3, Ls/g;->g:I

    :cond_2e
    if-eqz p2, :cond_44

    .line 8
    iget-object p2, p0, Lr/e;->e:Ls/o;

    if-eqz p2, :cond_44

    iget-object v3, p2, Ls/q;->h:Ls/g;

    iget-boolean v4, v3, Ls/g;->j:Z

    if-eqz v4, :cond_44

    iget-object p2, p2, Ls/q;->i:Ls/g;

    iget-boolean v4, p2, Ls/g;->j:Z

    if-eqz v4, :cond_44

    .line 9
    iget v1, v3, Ls/g;->g:I

    .line 10
    iget p1, p2, Ls/g;->g:I

    :cond_44
    sub-int p2, v2, v0

    sub-int v3, p1, v1

    const/4 v4, 0x0

    if-ltz p2, :cond_62

    if-ltz v3, :cond_62

    const/high16 p2, -0x80000000

    if-eq v0, p2, :cond_62

    const v3, 0x7fffffff

    if-eq v0, v3, :cond_62

    if-eq v1, p2, :cond_62

    if-eq v1, v3, :cond_62

    if-eq v2, p2, :cond_62

    if-eq v2, v3, :cond_62

    if-eq p1, p2, :cond_62

    if-ne p1, v3, :cond_66

    :cond_62
    move p1, v4

    move v0, p1

    move v1, v0

    move v2, v1

    :cond_66
    const/4 p2, 0x3

    sub-int/2addr v2, v0

    sub-int/2addr p1, v1

    .line 11
    iput v0, p0, Lr/e;->Z:I

    .line 12
    iput v1, p0, Lr/e;->a0:I

    .line 13
    iget v0, p0, Lr/e;->h0:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_78

    .line 14
    iput v4, p0, Lr/e;->V:I

    .line 15
    iput v4, p0, Lr/e;->W:I

    goto :goto_cb

    .line 16
    :cond_78
    iget-object v0, p0, Lr/e;->T:[I

    aget v1, v0, v4

    const/4 v3, 0x1

    if-ne v1, v3, :cond_84

    iget v1, p0, Lr/e;->V:I

    if-ge v2, v1, :cond_84

    move v2, v1

    .line 17
    :cond_84
    aget v1, v0, v3

    if-ne v1, v3, :cond_8d

    iget v1, p0, Lr/e;->W:I

    if-ge p1, v1, :cond_8d

    move p1, v1

    .line 18
    :cond_8d
    iput v2, p0, Lr/e;->V:I

    .line 19
    iput p1, p0, Lr/e;->W:I

    .line 20
    iget v1, p0, Lr/e;->d0:I

    if-ge p1, v1, :cond_97

    .line 21
    iput v1, p0, Lr/e;->W:I

    .line 22
    :cond_97
    iget v1, p0, Lr/e;->c0:I

    if-ge v2, v1, :cond_9d

    .line 23
    iput v1, p0, Lr/e;->V:I

    .line 24
    :cond_9d
    iget v1, p0, Lr/e;->u:I

    if-lez v1, :cond_ad

    aget v0, v0, v4

    if-ne v0, p2, :cond_ad

    .line 25
    iget v0, p0, Lr/e;->V:I

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iput v0, p0, Lr/e;->V:I

    .line 26
    :cond_ad
    iget v0, p0, Lr/e;->x:I

    if-lez v0, :cond_bf

    iget-object v1, p0, Lr/e;->T:[I

    aget v1, v1, v3

    if-ne v1, p2, :cond_bf

    .line 27
    iget p2, p0, Lr/e;->W:I

    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, Lr/e;->W:I

    .line 28
    :cond_bf
    iget p2, p0, Lr/e;->V:I

    if-eq v2, p2, :cond_c5

    .line 29
    iput p2, p0, Lr/e;->h:I

    .line 30
    :cond_c5
    iget p2, p0, Lr/e;->W:I

    if-eq p1, p2, :cond_cb

    .line 31
    iput p2, p0, Lr/e;->i:I

    :cond_cb
    :goto_cb
    return-void
.end method

.method public b(Lr/f;Lp/d;Ljava/util/HashSet;IZ)V
    .registers 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr/f;",
            "Lp/d;",
            "Ljava/util/HashSet<",
            "Lr/e;",
            ">;IZ)V"
        }
    .end annotation

    if-eqz p5, :cond_18

    .line 1
    invoke-virtual {p3, p0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_9

    return-void

    .line 2
    :cond_9
    invoke-static {p1, p2, p0}, Lr/j;->a(Lr/f;Lp/d;Lr/e;)V

    .line 3
    invoke-virtual {p3, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    const/16 p5, 0x40

    .line 4
    invoke-virtual {p1, p5}, Lr/f;->a0(I)Z

    move-result p5

    invoke-virtual {p0, p2, p5}, Lr/e;->d(Lp/d;Z)V

    :cond_18
    if-nez p4, :cond_5c

    .line 5
    iget-object p5, p0, Lr/e;->I:Lr/d;

    .line 6
    iget-object p5, p5, Lr/d;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_3b

    .line 7
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_24
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3b

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    .line 8
    iget-object v1, v0, Lr/d;->d:Lr/e;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lr/e;->b(Lr/f;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_24

    .line 9
    :cond_3b
    iget-object p5, p0, Lr/e;->K:Lr/d;

    .line 10
    iget-object p5, p5, Lr/d;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_bf

    .line 11
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_45
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_bf

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    .line 12
    iget-object v1, v0, Lr/d;->d:Lr/e;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lr/e;->b(Lr/f;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_45

    .line 13
    :cond_5c
    iget-object p5, p0, Lr/e;->J:Lr/d;

    .line 14
    iget-object p5, p5, Lr/d;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_7d

    .line 15
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_66
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7d

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    .line 16
    iget-object v1, v0, Lr/d;->d:Lr/e;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lr/e;->b(Lr/f;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_66

    .line 17
    :cond_7d
    iget-object p5, p0, Lr/e;->L:Lr/d;

    .line 18
    iget-object p5, p5, Lr/d;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_9e

    .line 19
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_87
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9e

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    .line 20
    iget-object v1, v0, Lr/d;->d:Lr/e;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lr/e;->b(Lr/f;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_87

    .line 21
    :cond_9e
    iget-object p5, p0, Lr/e;->M:Lr/d;

    .line 22
    iget-object p5, p5, Lr/d;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_bf

    .line 23
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_a8
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_bf

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    .line 24
    iget-object v1, v0, Lr/d;->d:Lr/e;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lr/e;->b(Lr/f;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_a8

    :cond_bf
    return-void
.end method

.method public c()Z
    .registers 2

    .line 1
    instance-of v0, p0, Lr/k;

    if-nez v0, :cond_b

    instance-of v0, p0, Lr/g;

    if-eqz v0, :cond_9

    goto :goto_b

    :cond_9
    const/4 v0, 0x0

    goto :goto_c

    :cond_b
    :goto_b
    const/4 v0, 0x1

    :goto_c
    return v0
.end method

.method public d(Lp/d;Z)V
    .registers 51

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    .line 1
    iget-object v0, v15, Lr/e;->I:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v13

    .line 2
    iget-object v0, v15, Lr/e;->K:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v12

    .line 3
    iget-object v0, v15, Lr/e;->J:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v11

    .line 4
    iget-object v0, v15, Lr/e;->L:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v10

    .line 5
    iget-object v0, v15, Lr/e;->M:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v9

    .line 6
    iget-object v0, v15, Lr/e;->U:Lr/e;

    const/4 v8, 0x2

    const/4 v7, 0x3

    const/4 v6, 0x1

    const/4 v5, 0x0

    if-eqz v0, :cond_51

    .line 7
    iget-object v0, v0, Lr/e;->T:[I

    aget v1, v0, v5

    if-ne v1, v8, :cond_32

    move v1, v6

    goto :goto_33

    :cond_32
    move v1, v5

    .line 8
    :goto_33
    aget v0, v0, v6

    if-ne v0, v8, :cond_39

    move v0, v6

    goto :goto_3a

    :cond_39
    move v0, v5

    .line 9
    :goto_3a
    iget v2, v15, Lr/e;->p:I

    if-eq v2, v6, :cond_4c

    if-eq v2, v8, :cond_47

    if-eq v2, v7, :cond_51

    move/from16 v28, v0

    move/from16 v29, v1

    goto :goto_55

    :cond_47
    move/from16 v28, v0

    move/from16 v29, v5

    goto :goto_55

    :cond_4c
    move/from16 v29, v1

    move/from16 v28, v5

    goto :goto_55

    :cond_51
    move/from16 v28, v5

    move/from16 v29, v28

    .line 10
    :goto_55
    iget v0, v15, Lr/e;->h0:I

    const/16 v4, 0x8

    if-ne v0, v4, :cond_85

    .line 11
    iget-object v0, v15, Lr/e;->R:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    move v1, v5

    :goto_62
    if-ge v1, v0, :cond_77

    .line 12
    iget-object v2, v15, Lr/e;->R:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr/d;

    .line 13
    invoke-virtual {v2}, Lr/d;->f()Z

    move-result v2

    if-eqz v2, :cond_74

    move v0, v6

    goto :goto_78

    :cond_74
    add-int/lit8 v1, v1, 0x1

    goto :goto_62

    :cond_77
    move v0, v5

    :goto_78
    if-nez v0, :cond_85

    .line 14
    iget-object v0, v15, Lr/e;->S:[Z

    aget-boolean v1, v0, v5

    if-nez v1, :cond_85

    aget-boolean v0, v0, v6

    if-nez v0, :cond_85

    return-void

    .line 15
    :cond_85
    iget-boolean v0, v15, Lr/e;->j:Z

    if-nez v0, :cond_8d

    iget-boolean v1, v15, Lr/e;->k:Z

    if-eqz v1, :cond_ee

    :cond_8d
    if-eqz v0, :cond_ae

    .line 16
    iget v0, v15, Lr/e;->Z:I

    invoke-virtual {v14, v13, v0}, Lp/d;->e(Lp/h;I)V

    .line 17
    iget v0, v15, Lr/e;->Z:I

    iget v1, v15, Lr/e;->V:I

    add-int/2addr v0, v1

    invoke-virtual {v14, v12, v0}, Lp/d;->e(Lp/h;I)V

    if-eqz v29, :cond_ae

    .line 18
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_ae

    .line 19
    check-cast v0, Lr/f;

    .line 20
    iget-object v1, v15, Lr/e;->I:Lr/d;

    invoke-virtual {v0, v1}, Lr/f;->U(Lr/d;)V

    .line 21
    iget-object v1, v15, Lr/e;->K:Lr/d;

    invoke-virtual {v0, v1}, Lr/f;->T(Lr/d;)V

    .line 22
    :cond_ae
    iget-boolean v0, v15, Lr/e;->k:Z

    if-eqz v0, :cond_e1

    .line 23
    iget v0, v15, Lr/e;->a0:I

    invoke-virtual {v14, v11, v0}, Lp/d;->e(Lp/h;I)V

    .line 24
    iget v0, v15, Lr/e;->a0:I

    iget v1, v15, Lr/e;->W:I

    add-int/2addr v0, v1

    invoke-virtual {v14, v10, v0}, Lp/d;->e(Lp/h;I)V

    .line 25
    iget-object v0, v15, Lr/e;->M:Lr/d;

    invoke-virtual {v0}, Lr/d;->f()Z

    move-result v0

    if-eqz v0, :cond_cf

    .line 26
    iget v0, v15, Lr/e;->a0:I

    iget v1, v15, Lr/e;->b0:I

    add-int/2addr v0, v1

    invoke-virtual {v14, v9, v0}, Lp/d;->e(Lp/h;I)V

    :cond_cf
    if-eqz v28, :cond_e1

    .line 27
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_e1

    .line 28
    check-cast v0, Lr/f;

    .line 29
    iget-object v1, v15, Lr/e;->J:Lr/d;

    invoke-virtual {v0, v1}, Lr/f;->W(Lr/d;)V

    .line 30
    iget-object v1, v15, Lr/e;->L:Lr/d;

    invoke-virtual {v0, v1}, Lr/f;->V(Lr/d;)V

    .line 31
    :cond_e1
    iget-boolean v0, v15, Lr/e;->j:Z

    if-eqz v0, :cond_ee

    iget-boolean v0, v15, Lr/e;->k:Z

    if-eqz v0, :cond_ee

    .line 32
    iput-boolean v5, v15, Lr/e;->j:Z

    .line 33
    iput-boolean v5, v15, Lr/e;->k:Z

    return-void

    :cond_ee
    if-eqz p2, :cond_174

    .line 34
    iget-object v0, v15, Lr/e;->d:Ls/m;

    if-eqz v0, :cond_174

    iget-object v1, v15, Lr/e;->e:Ls/o;

    if-eqz v1, :cond_174

    iget-object v2, v0, Ls/q;->h:Ls/g;

    iget-boolean v3, v2, Ls/g;->j:Z

    if-eqz v3, :cond_174

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_174

    iget-object v0, v1, Ls/q;->h:Ls/g;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_174

    iget-object v0, v1, Ls/q;->i:Ls/g;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_174

    .line 35
    iget v0, v2, Ls/g;->g:I

    invoke-virtual {v14, v13, v0}, Lp/d;->e(Lp/h;I)V

    .line 36
    iget-object v0, v15, Lr/e;->d:Ls/m;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget v0, v0, Ls/g;->g:I

    invoke-virtual {v14, v12, v0}, Lp/d;->e(Lp/h;I)V

    .line 37
    iget-object v0, v15, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->h:Ls/g;

    iget v0, v0, Ls/g;->g:I

    invoke-virtual {v14, v11, v0}, Lp/d;->e(Lp/h;I)V

    .line 38
    iget-object v0, v15, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget v0, v0, Ls/g;->g:I

    invoke-virtual {v14, v10, v0}, Lp/d;->e(Lp/h;I)V

    .line 39
    iget-object v0, v15, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/o;->k:Ls/g;

    iget v0, v0, Ls/g;->g:I

    invoke-virtual {v14, v9, v0}, Lp/d;->e(Lp/h;I)V

    .line 40
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_16f

    if-eqz v29, :cond_156

    .line 41
    iget-object v0, v15, Lr/e;->f:[Z

    aget-boolean v0, v0, v5

    if-eqz v0, :cond_156

    invoke-virtual/range {p0 .. p0}, Lr/e;->x()Z

    move-result v0

    if-nez v0, :cond_156

    .line 42
    iget-object v0, v15, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->K:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    .line 43
    invoke-virtual {v14, v0, v12, v5, v4}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_156
    if-eqz v28, :cond_16f

    .line 44
    iget-object v0, v15, Lr/e;->f:[Z

    aget-boolean v0, v0, v6

    if-eqz v0, :cond_16f

    invoke-virtual/range {p0 .. p0}, Lr/e;->y()Z

    move-result v0

    if-nez v0, :cond_16f

    .line 45
    iget-object v0, v15, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->L:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    .line 46
    invoke-virtual {v14, v0, v10, v5, v4}, Lp/d;->f(Lp/h;Lp/h;II)V

    .line 47
    :cond_16f
    iput-boolean v5, v15, Lr/e;->j:Z

    .line 48
    iput-boolean v5, v15, Lr/e;->k:Z

    return-void

    .line 49
    :cond_174
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_1e5

    .line 50
    invoke-virtual {v15, v5}, Lr/e;->w(I)Z

    move-result v0

    if-eqz v0, :cond_187

    .line 51
    iget-object v0, v15, Lr/e;->U:Lr/e;

    check-cast v0, Lr/f;

    invoke-virtual {v0, v15, v5}, Lr/f;->R(Lr/e;I)V

    move v0, v6

    goto :goto_18b

    .line 52
    :cond_187
    invoke-virtual/range {p0 .. p0}, Lr/e;->x()Z

    move-result v0

    .line 53
    :goto_18b
    invoke-virtual {v15, v6}, Lr/e;->w(I)Z

    move-result v1

    if-eqz v1, :cond_19a

    .line 54
    iget-object v1, v15, Lr/e;->U:Lr/e;

    check-cast v1, Lr/f;

    invoke-virtual {v1, v15, v6}, Lr/f;->R(Lr/e;I)V

    move v1, v6

    goto :goto_19e

    .line 55
    :cond_19a
    invoke-virtual/range {p0 .. p0}, Lr/e;->y()Z

    move-result v1

    :goto_19e
    if-nez v0, :cond_1bd

    if-eqz v29, :cond_1bd

    .line 56
    iget v2, v15, Lr/e;->h0:I

    if-eq v2, v4, :cond_1bd

    iget-object v2, v15, Lr/e;->I:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-nez v2, :cond_1bd

    iget-object v2, v15, Lr/e;->K:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-nez v2, :cond_1bd

    .line 57
    iget-object v2, v15, Lr/e;->U:Lr/e;

    iget-object v2, v2, Lr/e;->K:Lr/d;

    invoke-virtual {v14, v2}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v2

    .line 58
    invoke-virtual {v14, v2, v12, v5, v6}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_1bd
    if-nez v1, :cond_1e0

    if-eqz v28, :cond_1e0

    .line 59
    iget v2, v15, Lr/e;->h0:I

    if-eq v2, v4, :cond_1e0

    iget-object v2, v15, Lr/e;->J:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-nez v2, :cond_1e0

    iget-object v2, v15, Lr/e;->L:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-nez v2, :cond_1e0

    iget-object v2, v15, Lr/e;->M:Lr/d;

    if-nez v2, :cond_1e0

    .line 60
    iget-object v2, v15, Lr/e;->U:Lr/e;

    iget-object v2, v2, Lr/e;->L:Lr/d;

    invoke-virtual {v14, v2}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v2

    .line 61
    invoke-virtual {v14, v2, v10, v5, v6}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_1e0
    move/from16 v31, v0

    move/from16 v30, v1

    goto :goto_1e9

    :cond_1e5
    move/from16 v30, v5

    move/from16 v31, v30

    .line 62
    :goto_1e9
    iget v0, v15, Lr/e;->V:I

    .line 63
    iget v1, v15, Lr/e;->c0:I

    if-ge v0, v1, :cond_1f0

    goto :goto_1f1

    :cond_1f0
    move v1, v0

    .line 64
    :goto_1f1
    iget v2, v15, Lr/e;->W:I

    .line 65
    iget v3, v15, Lr/e;->d0:I

    if-ge v2, v3, :cond_1f8

    goto :goto_1f9

    :cond_1f8
    move v3, v2

    .line 66
    :goto_1f9
    iget-object v8, v15, Lr/e;->T:[I

    aget v4, v8, v5

    if-eq v4, v7, :cond_201

    move v4, v6

    goto :goto_202

    :cond_201
    move v4, v5

    .line 67
    :goto_202
    aget v5, v8, v6

    if-eq v5, v7, :cond_208

    move v5, v6

    goto :goto_209

    :cond_208
    const/4 v5, 0x0

    .line 68
    :goto_209
    iget v6, v15, Lr/e;->Y:I

    iput v6, v15, Lr/e;->z:I

    .line 69
    iget v7, v15, Lr/e;->X:F

    iput v7, v15, Lr/e;->A:F

    move/from16 v21, v1

    .line 70
    iget v1, v15, Lr/e;->q:I

    move/from16 v22, v3

    .line 71
    iget v3, v15, Lr/e;->r:I

    const/16 v23, 0x0

    cmpl-float v23, v7, v23

    const/16 v24, 0x4

    move-object/from16 v27, v9

    if-lez v23, :cond_361

    .line 72
    iget v9, v15, Lr/e;->h0:I

    move-object/from16 v32, v10

    const/16 v10, 0x8

    if-eq v9, v10, :cond_363

    const/4 v9, 0x0

    .line 73
    aget v10, v8, v9

    const/4 v9, 0x3

    if-ne v10, v9, :cond_234

    if-nez v1, :cond_234

    move v1, v9

    :cond_234
    move-object/from16 v33, v11

    const/4 v10, 0x1

    .line 74
    aget v11, v8, v10

    if-ne v11, v9, :cond_23e

    if-nez v3, :cond_23e

    move v3, v9

    :cond_23e
    const/4 v11, 0x0

    .line 75
    aget v10, v8, v11

    const/high16 v25, 0x3f800000    # 1.0f

    if-ne v10, v9, :cond_30c

    const/4 v10, 0x1

    aget v11, v8, v10

    if-ne v11, v9, :cond_30a

    if-ne v1, v9, :cond_30a

    if-ne v3, v9, :cond_30a

    const/4 v9, -0x1

    if-ne v6, v9, :cond_266

    if-eqz v4, :cond_259

    if-nez v5, :cond_259

    const/4 v0, 0x0

    .line 76
    iput v0, v15, Lr/e;->z:I

    goto :goto_266

    :cond_259
    if-nez v4, :cond_266

    if-eqz v5, :cond_266

    const/4 v0, 0x1

    .line 77
    iput v0, v15, Lr/e;->z:I

    if-ne v6, v9, :cond_266

    div-float v0, v25, v7

    .line 78
    iput v0, v15, Lr/e;->A:F

    .line 79
    :cond_266
    :goto_266
    iget v0, v15, Lr/e;->z:I

    if-nez v0, :cond_27e

    iget-object v0, v15, Lr/e;->J:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_27a

    iget-object v0, v15, Lr/e;->L:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-nez v0, :cond_27e

    :cond_27a
    const/4 v0, 0x1

    .line 80
    iput v0, v15, Lr/e;->z:I

    goto :goto_296

    :cond_27e
    const/4 v0, 0x1

    .line 81
    iget v2, v15, Lr/e;->z:I

    if-ne v2, v0, :cond_296

    iget-object v0, v15, Lr/e;->I:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_293

    iget-object v0, v15, Lr/e;->K:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-nez v0, :cond_296

    :cond_293
    const/4 v0, 0x0

    .line 82
    iput v0, v15, Lr/e;->z:I

    .line 83
    :cond_296
    :goto_296
    iget v0, v15, Lr/e;->z:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_2e8

    .line 84
    iget-object v0, v15, Lr/e;->J:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_2bb

    iget-object v0, v15, Lr/e;->L:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_2bb

    iget-object v0, v15, Lr/e;->I:Lr/d;

    .line 85
    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_2bb

    iget-object v0, v15, Lr/e;->K:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-nez v0, :cond_2e8

    .line 86
    :cond_2bb
    iget-object v0, v15, Lr/e;->J:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_2cf

    iget-object v0, v15, Lr/e;->L:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_2cf

    const/4 v0, 0x0

    .line 87
    iput v0, v15, Lr/e;->z:I

    goto :goto_2e8

    .line 88
    :cond_2cf
    iget-object v0, v15, Lr/e;->I:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_2e8

    iget-object v0, v15, Lr/e;->K:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_2e8

    .line 89
    iget v0, v15, Lr/e;->A:F

    div-float v0, v25, v0

    iput v0, v15, Lr/e;->A:F

    const/4 v0, 0x1

    .line 90
    iput v0, v15, Lr/e;->z:I

    .line 91
    :cond_2e8
    :goto_2e8
    iget v0, v15, Lr/e;->z:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_354

    .line 92
    iget v0, v15, Lr/e;->t:I

    if-lez v0, :cond_2fa

    iget v2, v15, Lr/e;->w:I

    if-nez v2, :cond_2fa

    const/4 v2, 0x0

    .line 93
    iput v2, v15, Lr/e;->z:I

    goto/16 :goto_354

    :cond_2fa
    if-nez v0, :cond_354

    .line 94
    iget v0, v15, Lr/e;->w:I

    if-lez v0, :cond_354

    .line 95
    iget v0, v15, Lr/e;->A:F

    div-float v0, v25, v0

    iput v0, v15, Lr/e;->A:F

    const/4 v0, 0x1

    .line 96
    iput v0, v15, Lr/e;->z:I

    goto :goto_354

    :cond_30a
    const/4 v4, 0x0

    goto :goto_30d

    :cond_30c
    move v4, v11

    .line 97
    :goto_30d
    aget v5, v8, v4

    const/4 v9, 0x3

    if-ne v5, v9, :cond_330

    if-ne v1, v9, :cond_330

    .line 98
    iput v4, v15, Lr/e;->z:I

    int-to-float v0, v2

    mul-float/2addr v7, v0

    float-to-int v0, v7

    const/4 v2, 0x1

    .line 99
    aget v4, v8, v2

    if-eq v4, v9, :cond_326

    move v1, v0

    move/from16 v36, v3

    move/from16 v34, v22

    move/from16 v37, v24

    goto :goto_36d

    :cond_326
    move/from16 v37, v1

    move/from16 v35, v2

    move/from16 v36, v3

    move/from16 v34, v22

    move v1, v0

    goto :goto_36f

    :cond_330
    const/4 v2, 0x1

    .line 100
    aget v4, v8, v2

    if-ne v4, v9, :cond_354

    if-ne v3, v9, :cond_354

    .line 101
    iput v2, v15, Lr/e;->z:I

    const/4 v2, -0x1

    if-ne v6, v2, :cond_340

    div-float v2, v25, v7

    .line 102
    iput v2, v15, Lr/e;->A:F

    .line 103
    :cond_340
    iget v2, v15, Lr/e;->A:F

    int-to-float v0, v0

    mul-float/2addr v2, v0

    float-to-int v0, v2

    const/4 v2, 0x0

    .line 104
    aget v4, v8, v2

    const/4 v2, 0x3

    if-eq v4, v2, :cond_356

    move/from16 v34, v0

    move/from16 v37, v1

    move/from16 v1, v21

    move/from16 v36, v24

    goto :goto_36d

    :cond_354
    :goto_354
    move/from16 v0, v22

    :cond_356
    move/from16 v34, v0

    move/from16 v37, v1

    move/from16 v36, v3

    move/from16 v1, v21

    const/16 v35, 0x1

    goto :goto_36f

    :cond_361
    move-object/from16 v32, v10

    :cond_363
    move-object/from16 v33, v11

    move/from16 v37, v1

    move/from16 v36, v3

    move/from16 v1, v21

    move/from16 v34, v22

    :goto_36d
    const/16 v35, 0x0

    .line 105
    :goto_36f
    iget-object v0, v15, Lr/e;->s:[I

    const/4 v2, 0x0

    aput v37, v0, v2

    const/4 v2, 0x1

    .line 106
    aput v36, v0, v2

    if-eqz v35, :cond_383

    .line 107
    iget v0, v15, Lr/e;->z:I

    const/4 v2, -0x1

    if-eqz v0, :cond_380

    if-ne v0, v2, :cond_384

    :cond_380
    const/16 v21, 0x1

    goto :goto_386

    :cond_383
    const/4 v2, -0x1

    :cond_384
    const/16 v21, 0x0

    :goto_386
    if-eqz v35, :cond_392

    .line 108
    iget v0, v15, Lr/e;->z:I

    const/4 v3, 0x1

    if-eq v0, v3, :cond_38f

    if-ne v0, v2, :cond_392

    :cond_38f
    const/16 v38, 0x1

    goto :goto_394

    :cond_392
    const/16 v38, 0x0

    .line 109
    :goto_394
    iget-object v0, v15, Lr/e;->T:[I

    const/4 v2, 0x0

    aget v0, v0, v2

    const/4 v2, 0x2

    if-ne v0, v2, :cond_3a2

    instance-of v0, v15, Lr/f;

    if-eqz v0, :cond_3a2

    const/4 v9, 0x1

    goto :goto_3a3

    :cond_3a2
    const/4 v9, 0x0

    :goto_3a3
    if-eqz v9, :cond_3a8

    const/16 v22, 0x0

    goto :goto_3aa

    :cond_3a8
    move/from16 v22, v1

    .line 110
    :goto_3aa
    iget-object v0, v15, Lr/e;->P:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    const/4 v1, 0x1

    xor-int/lit8 v39, v0, 0x1

    .line 111
    iget-object v0, v15, Lr/e;->S:[Z

    const/4 v2, 0x0

    aget-boolean v23, v0, v2

    .line 112
    aget-boolean v40, v0, v1

    .line 113
    iget v0, v15, Lr/e;->n:I

    const/16 v41, 0x0

    const/4 v8, 0x2

    if-eq v0, v8, :cond_40b

    iget-boolean v0, v15, Lr/e;->j:Z

    if-nez v0, :cond_40b

    if-eqz p2, :cond_417

    .line 114
    iget-object v0, v15, Lr/e;->d:Ls/m;

    if-eqz v0, :cond_417

    iget-object v1, v0, Ls/q;->h:Ls/g;

    iget-boolean v2, v1, Ls/g;->j:Z

    if-eqz v2, :cond_417

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-nez v0, :cond_3d8

    goto :goto_417

    :cond_3d8
    if-eqz p2, :cond_40b

    .line 115
    iget v0, v1, Ls/g;->g:I

    invoke-virtual {v14, v13, v0}, Lp/d;->e(Lp/h;I)V

    .line 116
    iget-object v0, v15, Lr/e;->d:Ls/m;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget v0, v0, Ls/g;->g:I

    invoke-virtual {v14, v12, v0}, Lp/d;->e(Lp/h;I)V

    .line 117
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_409

    if-eqz v29, :cond_409

    .line 118
    iget-object v0, v15, Lr/e;->f:[Z

    const/4 v1, 0x0

    aget-boolean v0, v0, v1

    if-eqz v0, :cond_409

    invoke-virtual/range {p0 .. p0}, Lr/e;->x()Z

    move-result v0

    if-nez v0, :cond_409

    .line 119
    iget-object v0, v15, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->K:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    const/16 v4, 0x8

    .line 120
    invoke-virtual {v14, v0, v12, v1, v4}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_40b

    :cond_409
    const/16 v4, 0x8

    :cond_40b
    :goto_40b
    move-object/from16 v47, v27

    move-object/from16 v45, v32

    move-object/from16 v46, v33

    move-object/from16 v32, v12

    move-object/from16 v33, v13

    goto/16 :goto_4a9

    :cond_417
    :goto_417
    const/16 v4, 0x8

    .line 121
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_425

    iget-object v0, v0, Lr/e;->K:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    move-object v7, v0

    goto :goto_427

    :cond_425
    move-object/from16 v7, v41

    .line 122
    :goto_427
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_433

    iget-object v0, v0, Lr/e;->I:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    move-object v6, v0

    goto :goto_435

    :cond_433
    move-object/from16 v6, v41

    .line 123
    :goto_435
    iget-object v0, v15, Lr/e;->f:[Z

    const/4 v5, 0x0

    aget-boolean v10, v0, v5

    iget-object v0, v15, Lr/e;->T:[I

    aget v11, v0, v5

    iget-object v3, v15, Lr/e;->I:Lr/d;

    iget-object v1, v15, Lr/e;->K:Lr/d;

    iget v2, v15, Lr/e;->Z:I

    move/from16 v16, v2

    iget v2, v15, Lr/e;->c0:I

    iget-object v4, v15, Lr/e;->B:[I

    aget v18, v4, v5

    iget v4, v15, Lr/e;->e0:F

    const/16 v19, 0x1

    aget v0, v0, v19

    const/4 v8, 0x3

    if-ne v0, v8, :cond_458

    move/from16 v20, v19

    goto :goto_45a

    :cond_458
    move/from16 v20, v5

    :goto_45a
    iget v0, v15, Lr/e;->t:I

    move/from16 v24, v0

    iget v0, v15, Lr/e;->u:I

    move/from16 v25, v0

    iget v0, v15, Lr/e;->v:F

    move/from16 v26, v0

    const/4 v0, 0x1

    move/from16 v42, v2

    move v2, v0

    move-object/from16 v0, p0

    move-object/from16 v43, v1

    move-object/from16 v1, p1

    move-object/from16 v44, v3

    move/from16 v3, v29

    move/from16 v17, v4

    move/from16 v4, v28

    move v5, v10

    move/from16 v10, v19

    move v8, v11

    move-object/from16 v11, v27

    move-object/from16 v45, v32

    move-object/from16 v10, v44

    move-object/from16 v47, v11

    move-object/from16 v46, v33

    move-object/from16 v11, v43

    move-object/from16 v32, v12

    move/from16 v12, v16

    move-object/from16 v33, v13

    move/from16 v13, v22

    move/from16 v14, v42

    move/from16 v15, v18

    move/from16 v16, v17

    move/from16 v17, v21

    move/from16 v18, v20

    move/from16 v19, v31

    move/from16 v20, v30

    move/from16 v21, v23

    move/from16 v22, v37

    move/from16 v23, v36

    move/from16 v27, v39

    invoke-virtual/range {v0 .. v27}, Lr/e;->f(Lp/d;ZZZZLp/h;Lp/h;IZLr/d;Lr/d;IIIIFZZZZZIIIIFZ)V

    :goto_4a9
    if-eqz p2, :cond_50f

    move-object/from16 v15, p0

    .line 124
    iget-object v0, v15, Lr/e;->e:Ls/o;

    if-eqz v0, :cond_502

    iget-object v1, v0, Ls/q;->h:Ls/g;

    iget-boolean v2, v1, Ls/g;->j:Z

    if-eqz v2, :cond_502

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_502

    .line 125
    iget v0, v1, Ls/g;->g:I

    move-object/from16 v14, p1

    move-object/from16 v13, v46

    invoke-virtual {v14, v13, v0}, Lp/d;->e(Lp/h;I)V

    .line 126
    iget-object v0, v15, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget v0, v0, Ls/g;->g:I

    move-object/from16 v12, v45

    invoke-virtual {v14, v12, v0}, Lp/d;->e(Lp/h;I)V

    .line 127
    iget-object v0, v15, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/o;->k:Ls/g;

    iget v0, v0, Ls/g;->g:I

    move-object/from16 v1, v47

    invoke-virtual {v14, v1, v0}, Lp/d;->e(Lp/h;I)V

    .line 128
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_4fc

    if-nez v30, :cond_4fc

    if-eqz v28, :cond_4fc

    .line 129
    iget-object v2, v15, Lr/e;->f:[Z

    const/4 v11, 0x1

    aget-boolean v2, v2, v11

    if-eqz v2, :cond_4f8

    .line 130
    iget-object v0, v0, Lr/e;->L:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    const/16 v2, 0x8

    const/4 v10, 0x0

    .line 131
    invoke-virtual {v14, v0, v12, v10, v2}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_500

    :cond_4f8
    const/16 v2, 0x8

    const/4 v10, 0x0

    goto :goto_500

    :cond_4fc
    const/16 v2, 0x8

    const/4 v10, 0x0

    const/4 v11, 0x1

    :goto_500
    move v6, v10

    goto :goto_51e

    :cond_502
    move-object/from16 v14, p1

    move-object/from16 v12, v45

    move-object/from16 v13, v46

    move-object/from16 v1, v47

    const/16 v2, 0x8

    const/4 v10, 0x0

    const/4 v11, 0x1

    goto :goto_51d

    :cond_50f
    const/16 v2, 0x8

    const/4 v10, 0x0

    const/4 v11, 0x1

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v12, v45

    move-object/from16 v13, v46

    move-object/from16 v1, v47

    :goto_51d
    move v6, v11

    .line 132
    :goto_51e
    iget v0, v15, Lr/e;->o:I

    const/4 v3, 0x2

    if-ne v0, v3, :cond_525

    move v5, v10

    goto :goto_526

    :cond_525
    move v5, v6

    :goto_526
    if-eqz v5, :cond_5fc

    .line 133
    iget-boolean v0, v15, Lr/e;->k:Z

    if-nez v0, :cond_5fc

    .line 134
    iget-object v0, v15, Lr/e;->T:[I

    aget v0, v0, v11

    if-ne v0, v3, :cond_538

    instance-of v0, v15, Lr/f;

    if-eqz v0, :cond_538

    move v9, v11

    goto :goto_539

    :cond_538
    move v9, v10

    :goto_539
    if-eqz v9, :cond_53d

    move/from16 v34, v10

    .line 135
    :cond_53d
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_549

    iget-object v0, v0, Lr/e;->L:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    move-object v7, v0

    goto :goto_54b

    :cond_549
    move-object/from16 v7, v41

    .line 136
    :goto_54b
    iget-object v0, v15, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_557

    iget-object v0, v0, Lr/e;->J:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    move-object v6, v0

    goto :goto_559

    :cond_557
    move-object/from16 v6, v41

    .line 137
    :goto_559
    iget v0, v15, Lr/e;->b0:I

    if-gtz v0, :cond_561

    iget v3, v15, Lr/e;->h0:I

    if-ne v3, v2, :cond_599

    .line 138
    :cond_561
    iget-object v3, v15, Lr/e;->M:Lr/d;

    iget-object v4, v3, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_58a

    .line 139
    invoke-virtual {v14, v1, v13, v0, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 140
    iget-object v0, v15, Lr/e;->M:Lr/d;

    iget-object v0, v0, Lr/d;->f:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    .line 141
    iget-object v3, v15, Lr/e;->M:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    .line 142
    invoke-virtual {v14, v1, v0, v3, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    if-eqz v28, :cond_587

    .line 143
    iget-object v0, v15, Lr/e;->L:Lr/d;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    const/4 v1, 0x5

    .line 144
    invoke-virtual {v14, v7, v0, v10, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_587
    move/from16 v27, v10

    goto :goto_59b

    .line 145
    :cond_58a
    iget v4, v15, Lr/e;->h0:I

    if-ne v4, v2, :cond_596

    .line 146
    invoke-virtual {v3}, Lr/d;->d()I

    move-result v0

    invoke-virtual {v14, v1, v13, v0, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_599

    .line 147
    :cond_596
    invoke-virtual {v14, v1, v13, v0, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :cond_599
    :goto_599
    move/from16 v27, v39

    .line 148
    :goto_59b
    iget-object v0, v15, Lr/e;->f:[Z

    aget-boolean v5, v0, v11

    iget-object v0, v15, Lr/e;->T:[I

    aget v8, v0, v11

    iget-object v4, v15, Lr/e;->J:Lr/d;

    iget-object v3, v15, Lr/e;->L:Lr/d;

    iget v1, v15, Lr/e;->a0:I

    iget v2, v15, Lr/e;->d0:I

    iget-object v10, v15, Lr/e;->B:[I

    aget v16, v10, v11

    iget v10, v15, Lr/e;->f0:F

    const/16 v17, 0x0

    aget v0, v0, v17

    const/4 v11, 0x3

    if-ne v0, v11, :cond_5bb

    const/16 v18, 0x1

    goto :goto_5bd

    :cond_5bb
    move/from16 v18, v17

    :goto_5bd
    iget v0, v15, Lr/e;->w:I

    move/from16 v24, v0

    iget v0, v15, Lr/e;->x:I

    move/from16 v25, v0

    iget v0, v15, Lr/e;->y:F

    move/from16 v26, v0

    const/4 v0, 0x0

    move/from16 v20, v2

    move v2, v0

    move-object/from16 v0, p0

    move/from16 v21, v1

    move-object/from16 v1, p1

    move-object v11, v3

    move/from16 v3, v28

    move-object/from16 v22, v4

    move/from16 v4, v29

    move/from16 v17, v10

    move-object/from16 v10, v22

    move-object/from16 v28, v12

    move/from16 v12, v21

    move-object/from16 v29, v13

    move/from16 v13, v34

    move/from16 v14, v20

    move/from16 v15, v16

    move/from16 v16, v17

    move/from16 v17, v38

    move/from16 v19, v30

    move/from16 v20, v31

    move/from16 v21, v40

    move/from16 v22, v36

    move/from16 v23, v37

    invoke-virtual/range {v0 .. v27}, Lr/e;->f(Lp/d;ZZZZLp/h;Lp/h;IZLr/d;Lr/d;IIIIFZZZZZIIIIFZ)V

    goto :goto_600

    :cond_5fc
    move-object/from16 v28, v12

    move-object/from16 v29, v13

    :goto_600
    if-eqz v35, :cond_62d

    const/16 v6, 0x8

    move-object/from16 v7, p0

    .line 149
    iget v0, v7, Lr/e;->z:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_61b

    .line 150
    iget v5, v7, Lr/e;->A:F

    move-object/from16 v0, p1

    move-object/from16 v1, v28

    move-object/from16 v2, v29

    move-object/from16 v3, v32

    move-object/from16 v4, v33

    invoke-virtual/range {v0 .. v6}, Lp/d;->h(Lp/h;Lp/h;Lp/h;Lp/h;FI)V

    goto :goto_62f

    .line 151
    :cond_61b
    iget v5, v7, Lr/e;->A:F

    const/16 v6, 0x8

    move-object/from16 v0, p1

    move-object/from16 v1, v32

    move-object/from16 v2, v33

    move-object/from16 v3, v28

    move-object/from16 v4, v29

    invoke-virtual/range {v0 .. v6}, Lp/d;->h(Lp/h;Lp/h;Lp/h;Lp/h;FI)V

    goto :goto_62f

    :cond_62d
    move-object/from16 v7, p0

    .line 152
    :goto_62f
    iget-object v0, v7, Lr/e;->P:Lr/d;

    invoke-virtual {v0}, Lr/d;->g()Z

    move-result v0

    if-eqz v0, :cond_6c7

    .line 153
    iget-object v0, v7, Lr/e;->P:Lr/d;

    .line 154
    iget-object v0, v0, Lr/d;->f:Lr/d;

    .line 155
    iget-object v0, v0, Lr/d;->d:Lr/e;

    .line 156
    iget v1, v7, Lr/e;->C:F

    const/high16 v2, 0x42b40000    # 90.0f

    add-float/2addr v1, v2

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v1

    double-to-float v1, v1

    iget-object v2, v7, Lr/e;->P:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    .line 157
    sget-object v3, Lr/d$a;->d:Lr/d$a;

    invoke-virtual {v7, v3}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v4

    move-object/from16 v5, p1

    invoke-virtual {v5, v4}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v9

    .line 158
    sget-object v4, Lr/d$a;->e:Lr/d$a;

    invoke-virtual {v7, v4}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    invoke-virtual {v5, v6}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v11

    .line 159
    sget-object v6, Lr/d$a;->f:Lr/d$a;

    invoke-virtual {v7, v6}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    invoke-virtual {v5, v8}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v16

    .line 160
    sget-object v8, Lr/d$a;->g:Lr/d$a;

    invoke-virtual {v7, v8}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v10

    invoke-virtual {v5, v10}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v12

    .line 161
    invoke-virtual {v0, v3}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v3

    invoke-virtual {v5, v3}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v3

    .line 162
    invoke-virtual {v0, v4}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v4

    invoke-virtual {v5, v4}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v13

    .line 163
    invoke-virtual {v0, v6}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v4

    invoke-virtual {v5, v4}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v4

    .line 164
    invoke-virtual {v0, v8}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    invoke-virtual {v5, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v14

    .line 165
    invoke-virtual/range {p1 .. p1}, Lp/d;->m()Lp/b;

    move-result-object v0

    float-to-double v6, v1

    .line 166
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v17

    int-to-double v1, v2

    move-object/from16 p2, v3

    move-object/from16 v19, v4

    mul-double v3, v17, v1

    double-to-float v15, v3

    move-object v10, v0

    .line 167
    invoke-virtual/range {v10 .. v15}, Lp/b;->g(Lp/h;Lp/h;Lp/h;Lp/h;F)Lp/b;

    .line 168
    invoke-virtual {v5, v0}, Lp/d;->c(Lp/b;)V

    .line 169
    invoke-virtual/range {p1 .. p1}, Lp/d;->m()Lp/b;

    move-result-object v0

    .line 170
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v3

    mul-double/2addr v3, v1

    double-to-float v13, v3

    move-object v8, v0

    move-object/from16 v10, v16

    move-object/from16 v11, p2

    move-object/from16 v12, v19

    .line 171
    invoke-virtual/range {v8 .. v13}, Lp/b;->g(Lp/h;Lp/h;Lp/h;Lp/h;F)Lp/b;

    .line 172
    invoke-virtual {v5, v0}, Lp/d;->c(Lp/b;)V

    :cond_6c7
    const/4 v1, 0x0

    move-object/from16 v0, p0

    .line 173
    iput-boolean v1, v0, Lr/e;->j:Z

    .line 174
    iput-boolean v1, v0, Lr/e;->k:Z

    return-void
.end method

.method public e()Z
    .registers 3

    .line 1
    iget v0, p0, Lr/e;->h0:I

    const/16 v1, 0x8

    if-eq v0, v1, :cond_8

    const/4 v0, 0x1

    goto :goto_9

    :cond_8
    const/4 v0, 0x0

    :goto_9
    return v0
.end method

.method public final f(Lp/d;ZZZZLp/h;Lp/h;IZLr/d;Lr/d;IIIIFZZZZZIIIIFZ)V
    .registers 58

    move-object/from16 v0, p0

    move-object/from16 v10, p1

    move-object/from16 v11, p6

    move-object/from16 v12, p7

    move-object/from16 v13, p10

    move-object/from16 v14, p11

    move/from16 v15, p14

    move/from16 v1, p15

    move/from16 v2, p23

    move/from16 v3, p24

    move/from16 v4, p25

    .line 1
    sget-object v5, Lr/d$a;->g:Lr/d$a;

    invoke-virtual {v10, v13}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v9

    .line 2
    invoke-virtual {v10, v14}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v8

    .line 3
    iget-object v6, v13, Lr/d;->f:Lr/d;

    .line 4
    invoke-virtual {v10, v6}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v7

    .line 5
    iget-object v6, v14, Lr/d;->f:Lr/d;

    .line 6
    invoke-virtual {v10, v6}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v6

    .line 7
    invoke-virtual/range {p10 .. p10}, Lr/d;->g()Z

    move-result v22

    .line 8
    invoke-virtual/range {p11 .. p11}, Lr/d;->g()Z

    move-result v23

    .line 9
    iget-object v12, v0, Lr/e;->P:Lr/d;

    invoke-virtual {v12}, Lr/d;->g()Z

    move-result v12

    if-eqz v23, :cond_3f

    add-int/lit8 v16, v22, 0x1

    goto :goto_41

    :cond_3f
    move/from16 v16, v22

    :goto_41
    if-eqz v12, :cond_45

    add-int/lit8 v16, v16, 0x1

    :cond_45
    move/from16 v2, v16

    if-eqz p17, :cond_4b

    const/4 v14, 0x3

    goto :goto_4d

    :cond_4b
    move/from16 v14, p22

    .line 10
    :goto_4d
    invoke-static/range {p8 .. p8}, Lp/g;->a(I)I

    move-result v11

    move-object/from16 v24, v6

    const/4 v6, 0x1

    move-object/from16 v16, v5

    if-eqz v11, :cond_63

    if-eq v11, v6, :cond_63

    const/4 v6, 0x2

    if-eq v11, v6, :cond_5e

    goto :goto_63

    :cond_5e
    const/4 v6, 0x4

    if-eq v14, v6, :cond_63

    const/4 v11, 0x1

    goto :goto_64

    :cond_63
    :goto_63
    const/4 v11, 0x0

    .line 11
    :goto_64
    iget v6, v0, Lr/e;->h:I

    const/4 v5, -0x1

    if-eq v6, v5, :cond_70

    if-eqz p2, :cond_70

    .line 12
    iput v5, v0, Lr/e;->h:I

    move/from16 p13, v6

    const/4 v11, 0x0

    .line 13
    :cond_70
    iget v6, v0, Lr/e;->i:I

    if-eq v6, v5, :cond_7a

    if-nez p2, :cond_7a

    .line 14
    iput v5, v0, Lr/e;->i:I

    const/4 v11, 0x0

    goto :goto_7c

    :cond_7a
    move/from16 v6, p13

    .line 15
    :goto_7c
    iget v5, v0, Lr/e;->h0:I

    move/from16 p13, v11

    const/16 v11, 0x8

    if-ne v5, v11, :cond_87

    const/4 v5, 0x0

    const/4 v6, 0x0

    goto :goto_89

    :cond_87
    move/from16 v5, p13

    :goto_89
    if-eqz p27, :cond_ac

    if-nez v22, :cond_97

    if-nez v23, :cond_97

    if-nez v12, :cond_97

    move/from16 v11, p12

    .line 16
    invoke-virtual {v10, v9, v11}, Lp/d;->e(Lp/h;I)V

    goto :goto_a7

    :cond_97
    if-eqz v22, :cond_a7

    if-nez v23, :cond_a7

    .line 17
    invoke-virtual/range {p10 .. p10}, Lr/d;->d()I

    move-result v11

    move/from16 v27, v12

    const/16 v12, 0x8

    invoke-virtual {v10, v9, v7, v11, v12}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_af

    :cond_a7
    :goto_a7
    move/from16 v27, v12

    const/16 v12, 0x8

    goto :goto_af

    :cond_ac
    move/from16 v27, v12

    move v12, v11

    :goto_af
    if-nez v5, :cond_d7

    if-eqz p9, :cond_cb

    const/4 v11, 0x3

    const/4 v12, 0x0

    .line 18
    invoke-virtual {v10, v8, v9, v12, v11}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    if-lez v15, :cond_c0

    const/16 v12, 0x8

    .line 19
    invoke-virtual {v10, v8, v9, v15, v12}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_c2

    :cond_c0
    const/16 v12, 0x8

    :goto_c2
    const v6, 0x7fffffff

    if-ge v1, v6, :cond_cf

    .line 20
    invoke-virtual {v10, v8, v9, v1, v12}, Lp/d;->g(Lp/h;Lp/h;II)V

    goto :goto_cf

    :cond_cb
    const/4 v11, 0x3

    .line 21
    invoke-virtual {v10, v8, v9, v6, v12}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :cond_cf
    :goto_cf
    move/from16 v12, p5

    move/from16 v16, v3

    move/from16 v17, v5

    goto/16 :goto_1a4

    :cond_d7
    const/4 v1, 0x2

    const/4 v11, 0x3

    if-eq v2, v1, :cond_f9

    if-nez p17, :cond_f9

    const/4 v1, 0x1

    if-eq v14, v1, :cond_e2

    if-nez v14, :cond_f9

    .line 22
    :cond_e2
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    move-result v1

    if-lez v4, :cond_ec

    .line 23
    invoke-static {v4, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    :cond_ec
    const/16 v5, 0x8

    .line 24
    invoke-virtual {v10, v8, v9, v1, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    move/from16 v12, p5

    move/from16 v16, v3

    const/16 v17, 0x0

    goto/16 :goto_1a4

    :cond_f9
    const/4 v1, -0x2

    if-ne v3, v1, :cond_fd

    move v3, v6

    :cond_fd
    if-ne v4, v1, :cond_100

    move v4, v6

    :cond_100
    if-lez v6, :cond_106

    const/4 v1, 0x1

    if-eq v14, v1, :cond_106

    const/4 v6, 0x0

    :cond_106
    if-lez v3, :cond_111

    const/16 v1, 0x8

    .line 25
    invoke-virtual {v10, v8, v9, v3, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    .line 26
    invoke-static {v6, v3}, Ljava/lang/Math;->max(II)I

    move-result v6

    :cond_111
    if-lez v4, :cond_12a

    if-eqz p3, :cond_11a

    const/4 v1, 0x1

    if-ne v14, v1, :cond_11a

    const/4 v1, 0x0

    goto :goto_11b

    :cond_11a
    const/4 v1, 0x1

    :goto_11b
    if-eqz v1, :cond_123

    const/16 v1, 0x8

    .line 27
    invoke-virtual {v10, v8, v9, v4, v1}, Lp/d;->g(Lp/h;Lp/h;II)V

    goto :goto_125

    :cond_123
    const/16 v1, 0x8

    .line 28
    :goto_125
    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    move-result v6

    goto :goto_12c

    :cond_12a
    const/16 v1, 0x8

    :goto_12c
    const/4 v12, 0x1

    if-ne v14, v12, :cond_147

    if-eqz p3, :cond_135

    .line 29
    invoke-virtual {v10, v8, v9, v6, v1}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_cf

    :cond_135
    if-eqz p19, :cond_13f

    const/4 v12, 0x5

    .line 30
    invoke-virtual {v10, v8, v9, v6, v12}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 31
    invoke-virtual {v10, v8, v9, v6, v1}, Lp/d;->g(Lp/h;Lp/h;II)V

    goto :goto_cf

    :cond_13f
    const/4 v12, 0x5

    .line 32
    invoke-virtual {v10, v8, v9, v6, v12}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 33
    invoke-virtual {v10, v8, v9, v6, v1}, Lp/d;->g(Lp/h;Lp/h;II)V

    goto :goto_cf

    :cond_147
    const/4 v1, 0x2

    if-ne v14, v1, :cond_19f

    .line 34
    iget-object v1, v13, Lr/d;->e:Lr/d$a;

    .line 35
    sget-object v6, Lr/d$a;->e:Lr/d$a;

    if-eq v1, v6, :cond_16e

    move-object/from16 v12, v16

    if-ne v1, v12, :cond_155

    goto :goto_170

    .line 36
    :cond_155
    iget-object v1, v0, Lr/e;->U:Lr/e;

    sget-object v6, Lr/d$a;->d:Lr/d$a;

    invoke-virtual {v1, v6}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v1

    invoke-virtual {v10, v1}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v1

    .line 37
    iget-object v6, v0, Lr/e;->U:Lr/e;

    sget-object v12, Lr/d$a;->f:Lr/d$a;

    invoke-virtual {v6, v12}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    invoke-virtual {v10, v6}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v6

    goto :goto_184

    :cond_16e
    move-object/from16 v12, v16

    .line 38
    :goto_170
    iget-object v1, v0, Lr/e;->U:Lr/e;

    invoke-virtual {v1, v6}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v1

    invoke-virtual {v10, v1}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v1

    .line 39
    iget-object v6, v0, Lr/e;->U:Lr/e;

    invoke-virtual {v6, v12}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    invoke-virtual {v10, v6}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v6

    :goto_184
    move-object/from16 v20, v1

    move-object/from16 v19, v6

    .line 40
    invoke-virtual/range {p1 .. p1}, Lp/d;->m()Lp/b;

    move-result-object v1

    move-object/from16 v16, v1

    move-object/from16 v17, v8

    move-object/from16 v18, v9

    move/from16 v21, p26

    invoke-virtual/range {v16 .. v21}, Lp/b;->d(Lp/h;Lp/h;Lp/h;Lp/h;F)Lp/b;

    invoke-virtual {v10, v1}, Lp/d;->c(Lp/b;)V

    if-eqz p3, :cond_cf

    const/4 v5, 0x0

    goto/16 :goto_cf

    :cond_19f
    move/from16 v16, v3

    move/from16 v17, v5

    const/4 v12, 0x1

    :goto_1a4
    if-eqz p27, :cond_4fc

    if-eqz p19, :cond_1b7

    move-object/from16 v1, p6

    move v4, v2

    move-object v3, v8

    move-object v14, v9

    move v5, v11

    move/from16 p5, v12

    const/4 v6, 0x2

    const/16 v29, 0x1

    move-object/from16 v2, p7

    goto/16 :goto_509

    :cond_1b7
    if-nez v22, :cond_1c5

    if-nez v23, :cond_1c5

    if-nez v27, :cond_1c5

    move-object v3, v8

    move/from16 p5, v12

    move-object/from16 v1, v24

    :goto_1c2
    const/4 v2, 0x5

    goto/16 :goto_4df

    :cond_1c5
    if-eqz v22, :cond_1e0

    if-nez v23, :cond_1e0

    .line 41
    iget-object v1, v13, Lr/d;->f:Lr/d;

    iget-object v1, v1, Lr/d;->d:Lr/e;

    if-eqz p3, :cond_1d6

    .line 42
    instance-of v1, v1, Lr/a;

    if-eqz v1, :cond_1d6

    const/16 v11, 0x8

    goto :goto_1d7

    :cond_1d6
    const/4 v11, 0x5

    :goto_1d7
    move/from16 v20, p3

    move-object v3, v8

    move/from16 p5, v12

    move-object/from16 v1, v24

    goto/16 :goto_4e2

    :cond_1e0
    if-nez v22, :cond_200

    if-eqz v23, :cond_200

    .line 43
    invoke-virtual/range {p11 .. p11}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    move-object/from16 v6, v24

    const/16 v2, 0x8

    invoke-virtual {v10, v8, v6, v1, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    if-eqz p3, :cond_4d9

    move-object/from16 v3, p6

    const/4 v1, 0x5

    const/4 v5, 0x0

    .line 44
    invoke-virtual {v10, v9, v3, v5, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    move v2, v1

    move-object v1, v6

    move-object v3, v8

    move/from16 p5, v12

    goto/16 :goto_4df

    :cond_200
    move-object/from16 v3, p6

    move-object/from16 v6, v24

    const/4 v5, 0x0

    if-eqz v22, :cond_4d9

    if-eqz v23, :cond_4d9

    .line 45
    iget-object v1, v13, Lr/d;->f:Lr/d;

    iget-object v2, v1, Lr/d;->d:Lr/e;

    move v1, v11

    move-object/from16 v11, p11

    .line 46
    iget-object v5, v11, Lr/d;->f:Lr/d;

    iget-object v5, v5, Lr/d;->d:Lr/e;

    .line 47
    iget-object v1, v0, Lr/e;->U:Lr/e;

    const/16 v18, 0x6

    if-eqz v17, :cond_34f

    if-nez v14, :cond_27a

    if-nez v4, :cond_245

    if-nez v16, :cond_245

    .line 48
    iget-boolean v4, v7, Lp/h;->i:Z

    if-eqz v4, :cond_23a

    iget-boolean v4, v6, Lp/h;->i:Z

    if-eqz v4, :cond_23a

    .line 49
    invoke-virtual/range {p10 .. p10}, Lr/d;->d()I

    move-result v1

    const/16 v2, 0x8

    invoke-virtual {v10, v9, v7, v1, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 50
    invoke-virtual/range {p11 .. p11}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    invoke-virtual {v10, v8, v6, v1, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    return-void

    :cond_23a
    const/16 p2, 0x8

    const/16 v19, 0x8

    const/16 v20, 0x1

    const/16 v21, 0x0

    const/16 v22, 0x0

    goto :goto_24f

    :cond_245
    const/16 p2, 0x5

    const/16 v19, 0x5

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x1

    .line 51
    :goto_24f
    instance-of v4, v2, Lr/a;

    if-nez v4, :cond_269

    instance-of v4, v5, Lr/a;

    if-eqz v4, :cond_258

    goto :goto_269

    :cond_258
    move/from16 v4, p2

    move-object/from16 v13, p7

    move/from16 v23, v20

    move/from16 v25, v21

    move/from16 v20, v18

    move/from16 v21, v19

    move/from16 v19, v14

    const/4 v14, 0x1

    goto/16 :goto_39f

    :cond_269
    :goto_269
    move/from16 v4, p2

    move-object/from16 v13, p7

    move/from16 v19, v14

    move/from16 v23, v20

    move/from16 v25, v21

    const/4 v14, 0x1

    const/16 v21, 0x4

    move/from16 v20, v18

    goto/16 :goto_39f

    :cond_27a
    const/4 v13, 0x2

    if-ne v14, v13, :cond_299

    .line 52
    instance-of v4, v2, Lr/a;

    if-nez v4, :cond_291

    instance-of v4, v5, Lr/a;

    if-eqz v4, :cond_286

    goto :goto_291

    :cond_286
    move-object/from16 v13, p7

    move/from16 v19, v14

    move/from16 v20, v18

    const/4 v4, 0x5

    const/4 v14, 0x1

    const/16 v21, 0x5

    goto :goto_2a7

    :cond_291
    :goto_291
    move-object/from16 v13, p7

    move/from16 v19, v14

    move/from16 v20, v18

    const/4 v4, 0x5

    goto :goto_2a4

    :cond_299
    const/4 v13, 0x1

    if-ne v14, v13, :cond_2af

    move-object/from16 v13, p7

    move/from16 v19, v14

    move/from16 v20, v18

    const/16 v4, 0x8

    :goto_2a4
    const/4 v14, 0x1

    const/16 v21, 0x4

    :goto_2a7
    const/16 v22, 0x1

    const/16 v23, 0x0

    :goto_2ab
    const/16 v25, 0x1

    goto/16 :goto_39f

    :cond_2af
    const/4 v13, 0x3

    if-ne v14, v13, :cond_33e

    .line 53
    iget v13, v0, Lr/e;->z:I

    move/from16 v19, v14

    const/4 v14, -0x1

    if-ne v13, v14, :cond_2d1

    move-object/from16 v13, p7

    const/16 v4, 0x8

    const/4 v14, 0x1

    if-eqz p20, :cond_2c8

    if-eqz p3, :cond_2c5

    const/16 v20, 0x5

    goto :goto_2ca

    :cond_2c5
    const/16 v20, 0x4

    goto :goto_2ca

    :cond_2c8
    const/16 v20, 0x8

    :goto_2ca
    const/16 v21, 0x5

    const/16 v22, 0x1

    const/16 v23, 0x1

    goto :goto_2ab

    :cond_2d1
    if-eqz p17, :cond_2f6

    move/from16 v13, p23

    const/4 v14, 0x2

    if-eq v13, v14, :cond_2de

    const/4 v14, 0x1

    if-ne v13, v14, :cond_2dc

    goto :goto_2df

    :cond_2dc
    const/4 v4, 0x0

    goto :goto_2e0

    :cond_2de
    const/4 v14, 0x1

    :goto_2df
    move v4, v14

    :goto_2e0
    if-nez v4, :cond_2e6

    const/16 v4, 0x8

    const/4 v13, 0x5

    goto :goto_2e8

    :cond_2e6
    const/4 v4, 0x5

    const/4 v13, 0x4

    :goto_2e8
    move/from16 v21, v13

    move/from16 v22, v14

    move/from16 v23, v22

    move/from16 v25, v23

    move/from16 v20, v18

    move-object/from16 v13, p7

    goto/16 :goto_39f

    :cond_2f6
    const/4 v14, 0x1

    if-lez v4, :cond_308

    move-object/from16 v13, p7

    move/from16 v22, v14

    move/from16 v23, v22

    move/from16 v25, v23

    move/from16 v20, v18

    const/4 v4, 0x5

    const/16 v21, 0x5

    goto/16 :goto_39f

    :cond_308
    if-nez v4, :cond_32f

    if-nez v16, :cond_32f

    if-nez p20, :cond_31d

    move-object/from16 v13, p7

    move/from16 v22, v14

    move/from16 v23, v22

    move/from16 v25, v23

    move/from16 v20, v18

    const/4 v4, 0x5

    const/16 v21, 0x8

    goto/16 :goto_39f

    :cond_31d
    if-eq v2, v1, :cond_323

    if-eq v5, v1, :cond_323

    const/4 v4, 0x4

    goto :goto_324

    :cond_323
    const/4 v4, 0x5

    :goto_324
    move-object/from16 v13, p7

    move/from16 v22, v14

    move/from16 v23, v22

    move/from16 v25, v23

    move/from16 v20, v18

    goto :goto_33a

    :cond_32f
    move-object/from16 v13, p7

    move/from16 v22, v14

    move/from16 v23, v22

    move/from16 v25, v23

    move/from16 v20, v18

    const/4 v4, 0x5

    :goto_33a
    const/16 v21, 0x4

    goto/16 :goto_39f

    :cond_33e
    move/from16 v19, v14

    const/4 v14, 0x1

    move-object/from16 v13, p7

    move/from16 v20, v18

    const/4 v4, 0x5

    const/16 v21, 0x4

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    goto :goto_39f

    :cond_34f
    move/from16 v19, v14

    const/4 v14, 0x1

    .line 54
    iget-boolean v4, v7, Lp/h;->i:Z

    if-eqz v4, :cond_392

    iget-boolean v4, v6, Lp/h;->i:Z

    if-eqz v4, :cond_392

    .line 55
    invoke-virtual/range {p10 .. p10}, Lr/d;->d()I

    move-result v1

    .line 56
    invoke-virtual/range {p11 .. p11}, Lr/d;->d()I

    move-result v2

    const/16 v3, 0x8

    move-object/from16 p17, p1

    move-object/from16 p18, v9

    move-object/from16 p19, v7

    move/from16 p20, v1

    move/from16 p21, p16

    move-object/from16 p22, v6

    move-object/from16 p23, v8

    move/from16 p24, v2

    move/from16 p25, v3

    .line 57
    invoke-virtual/range {p17 .. p25}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    if-eqz p3, :cond_391

    if-eqz v12, :cond_391

    .line 58
    iget-object v1, v11, Lr/d;->f:Lr/d;

    if-eqz v1, :cond_388

    .line 59
    invoke-virtual/range {p11 .. p11}, Lr/d;->d()I

    move-result v5

    move-object/from16 v13, p7

    goto :goto_38b

    :cond_388
    move-object/from16 v13, p7

    const/4 v5, 0x0

    :goto_38b
    if-eq v6, v13, :cond_391

    const/4 v1, 0x5

    .line 60
    invoke-virtual {v10, v13, v8, v5, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_391
    return-void

    :cond_392
    move-object/from16 v13, p7

    move/from16 v22, v14

    move/from16 v25, v22

    move/from16 v20, v18

    const/4 v4, 0x5

    const/16 v21, 0x4

    const/16 v23, 0x0

    :goto_39f
    if-eqz v25, :cond_3aa

    if-ne v7, v6, :cond_3aa

    if-eq v2, v1, :cond_3aa

    const/16 v24, 0x0

    const/16 v25, 0x0

    goto :goto_3ac

    :cond_3aa
    move/from16 v24, v14

    :goto_3ac
    if-eqz v22, :cond_3f6

    if-nez v17, :cond_3c1

    if-nez p18, :cond_3c1

    if-nez p20, :cond_3c1

    if-ne v7, v3, :cond_3c1

    if-ne v6, v13, :cond_3c1

    const/16 v20, 0x0

    const/16 v22, 0x8

    const/16 v24, 0x8

    const/16 v26, 0x0

    goto :goto_3c9

    :cond_3c1
    move/from16 v22, v4

    move/from16 v26, v24

    move/from16 v24, v20

    move/from16 v20, p3

    .line 61
    :goto_3c9
    invoke-virtual/range {p10 .. p10}, Lr/d;->d()I

    move-result v4

    .line 62
    invoke-virtual/range {p11 .. p11}, Lr/d;->d()I

    move-result v27

    move-object v14, v1

    const/4 v13, 0x3

    move-object/from16 v1, p1

    move-object v13, v2

    move-object v2, v9

    move-object v11, v3

    move-object v3, v7

    move/from16 p5, v12

    move-object v12, v5

    move/from16 v5, p16

    move-object/from16 p2, v6

    const/16 v28, 0x4

    const/16 v29, 0x1

    move-object v15, v7

    move-object v7, v8

    move-object v11, v8

    move/from16 v8, v27

    move-object/from16 v27, v14

    move-object v14, v9

    move/from16 v9, v24

    .line 63
    invoke-virtual/range {v1 .. v9}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    move/from16 v4, v22

    move/from16 v6, v26

    goto :goto_409

    :cond_3f6
    move-object/from16 v27, v1

    move-object v13, v2

    move-object/from16 p2, v6

    move-object v15, v7

    move-object v11, v8

    move/from16 p5, v12

    move/from16 v29, v14

    const/16 v28, 0x4

    move-object v12, v5

    move-object v14, v9

    move/from16 v20, p3

    move/from16 v6, v24

    .line 64
    :goto_409
    iget v1, v0, Lr/e;->h0:I

    const/16 v2, 0x8

    if-ne v1, v2, :cond_416

    invoke-virtual/range {p11 .. p11}, Lr/d;->f()Z

    move-result v1

    if-nez v1, :cond_416

    return-void

    :cond_416
    if-eqz v25, :cond_43d

    if-eqz v20, :cond_42b

    move-object/from16 v1, p2

    if-eq v15, v1, :cond_42d

    if-nez v17, :cond_42d

    .line 65
    instance-of v2, v13, Lr/a;

    if-nez v2, :cond_428

    instance-of v2, v12, Lr/a;

    if-eqz v2, :cond_42d

    :cond_428
    move/from16 v4, v18

    goto :goto_42d

    :cond_42b
    move-object/from16 v1, p2

    .line 66
    :cond_42d
    :goto_42d
    invoke-virtual/range {p10 .. p10}, Lr/d;->d()I

    move-result v2

    invoke-virtual {v10, v14, v15, v2, v4}, Lp/d;->f(Lp/h;Lp/h;II)V

    .line 67
    invoke-virtual/range {p11 .. p11}, Lr/d;->d()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {v10, v11, v1, v2, v4}, Lp/d;->g(Lp/h;Lp/h;II)V

    goto :goto_43f

    :cond_43d
    move-object/from16 v1, p2

    :goto_43f
    if-eqz v20, :cond_455

    if-eqz p21, :cond_455

    .line 68
    instance-of v2, v13, Lr/a;

    if-nez v2, :cond_455

    instance-of v2, v12, Lr/a;

    if-nez v2, :cond_455

    move-object/from16 v2, v27

    if-eq v12, v2, :cond_457

    move/from16 v3, v18

    move v4, v3

    move/from16 v6, v29

    goto :goto_459

    :cond_455
    move-object/from16 v2, v27

    :cond_457
    move/from16 v3, v21

    :goto_459
    if-eqz v6, :cond_4a6

    if-eqz v23, :cond_486

    if-eqz p20, :cond_461

    if-eqz p4, :cond_486

    :cond_461
    if-eq v13, v2, :cond_468

    if-ne v12, v2, :cond_466

    goto :goto_468

    :cond_466
    move/from16 v18, v3

    .line 69
    :cond_468
    :goto_468
    instance-of v5, v13, Lr/g;

    if-nez v5, :cond_470

    instance-of v5, v12, Lr/g;

    if-eqz v5, :cond_472

    :cond_470
    const/16 v18, 0x5

    .line 70
    :cond_472
    instance-of v5, v13, Lr/a;

    if-nez v5, :cond_47a

    instance-of v5, v12, Lr/a;

    if-eqz v5, :cond_47c

    :cond_47a
    const/16 v18, 0x5

    :cond_47c
    if-eqz p20, :cond_480

    const/4 v5, 0x5

    goto :goto_482

    :cond_480
    move/from16 v5, v18

    .line 71
    :goto_482
    invoke-static {v5, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    :cond_486
    move v6, v3

    if-eqz v20, :cond_497

    .line 72
    invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I

    move-result v6

    if-eqz p17, :cond_497

    if-nez p20, :cond_497

    if-eq v13, v2, :cond_495

    if-ne v12, v2, :cond_497

    :cond_495
    move/from16 v6, v28

    .line 73
    :cond_497
    invoke-virtual/range {p10 .. p10}, Lr/d;->d()I

    move-result v2

    invoke-virtual {v10, v14, v15, v2, v6}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 74
    invoke-virtual/range {p11 .. p11}, Lr/d;->d()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {v10, v11, v1, v2, v6}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :cond_4a6
    if-eqz v20, :cond_4ba

    move-object/from16 v2, p6

    move-object v3, v11

    if-ne v2, v15, :cond_4b2

    .line 75
    invoke-virtual/range {p10 .. p10}, Lr/d;->d()I

    move-result v5

    goto :goto_4b3

    :cond_4b2
    const/4 v5, 0x0

    :goto_4b3
    if-eq v15, v2, :cond_4bb

    const/4 v4, 0x5

    .line 76
    invoke-virtual {v10, v14, v2, v5, v4}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_4bb

    :cond_4ba
    move-object v3, v11

    :cond_4bb
    :goto_4bb
    if-eqz v20, :cond_4d7

    if-eqz v17, :cond_4d7

    if-nez p14, :cond_4d7

    if-nez v16, :cond_4d7

    if-eqz v17, :cond_4d1

    move/from16 v2, v19

    const/4 v4, 0x3

    if-ne v2, v4, :cond_4d1

    const/16 v2, 0x8

    const/4 v4, 0x0

    .line 77
    invoke-virtual {v10, v3, v14, v4, v2}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_4d7

    :cond_4d1
    const/4 v4, 0x0

    const/4 v2, 0x5

    .line 78
    invoke-virtual {v10, v3, v14, v4, v2}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_4e1

    :cond_4d7
    :goto_4d7
    const/4 v2, 0x5

    goto :goto_4e1

    :cond_4d9
    move-object v1, v6

    move-object v3, v8

    move/from16 p5, v12

    goto/16 :goto_1c2

    :goto_4df
    move/from16 v20, p3

    :goto_4e1
    move v11, v2

    :goto_4e2
    if-eqz v20, :cond_4fb

    if-eqz p5, :cond_4fb

    move-object/from16 v2, p11

    .line 79
    iget-object v4, v2, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_4f3

    .line 80
    invoke-virtual/range {p11 .. p11}, Lr/d;->d()I

    move-result v5

    move-object/from16 v2, p7

    goto :goto_4f6

    :cond_4f3
    move-object/from16 v2, p7

    const/4 v5, 0x0

    :goto_4f6
    if-eq v1, v2, :cond_4fb

    .line 81
    invoke-virtual {v10, v2, v3, v5, v11}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_4fb
    return-void

    :cond_4fc
    move-object/from16 v1, p6

    move v4, v2

    move-object v3, v8

    move-object v14, v9

    move v5, v11

    move/from16 p5, v12

    const/16 v29, 0x1

    move-object/from16 v2, p7

    const/4 v6, 0x2

    :goto_509
    if-ge v4, v6, :cond_54a

    if-eqz p3, :cond_54a

    if-eqz p5, :cond_54a

    const/16 v4, 0x8

    const/4 v6, 0x0

    .line 82
    invoke-virtual {v10, v14, v1, v6, v4}, Lp/d;->f(Lp/h;Lp/h;II)V

    if-nez p2, :cond_520

    .line 83
    iget-object v1, v0, Lr/e;->M:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    if-nez v1, :cond_51e

    goto :goto_520

    :cond_51e
    const/4 v6, 0x0

    goto :goto_522

    :cond_520
    :goto_520
    move/from16 v6, v29

    :goto_522
    if-nez p2, :cond_542

    .line 84
    iget-object v1, v0, Lr/e;->M:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    if-eqz v1, :cond_542

    .line 85
    iget-object v1, v1, Lr/d;->d:Lr/e;

    .line 86
    iget v4, v1, Lr/e;->X:F

    const/4 v6, 0x0

    cmpl-float v4, v4, v6

    if-eqz v4, :cond_541

    iget-object v1, v1, Lr/e;->T:[I

    const/4 v4, 0x0

    aget v6, v1, v4

    if-ne v6, v5, :cond_541

    aget v1, v1, v29

    if-ne v1, v5, :cond_541

    move/from16 v6, v29

    goto :goto_542

    :cond_541
    const/4 v6, 0x0

    :cond_542
    :goto_542
    if-eqz v6, :cond_54a

    const/16 v1, 0x8

    const/4 v4, 0x0

    .line 87
    invoke-virtual {v10, v2, v3, v4, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_54a
    return-void
.end method

.method public g(Lp/d;)V
    .registers 3

    .line 1
    iget-object v0, p0, Lr/e;->I:Lr/d;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    .line 2
    iget-object v0, p0, Lr/e;->J:Lr/d;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    .line 3
    iget-object v0, p0, Lr/e;->K:Lr/d;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    .line 4
    iget-object v0, p0, Lr/e;->L:Lr/d;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    .line 5
    iget v0, p0, Lr/e;->b0:I

    if-lez v0, :cond_1d

    .line 6
    iget-object v0, p0, Lr/e;->M:Lr/d;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    :cond_1d
    return-void
.end method

.method public h()V
    .registers 2

    .line 1
    iget-object v0, p0, Lr/e;->d:Ls/m;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Ls/m;

    invoke-direct {v0, p0}, Ls/m;-><init>(Lr/e;)V

    iput-object v0, p0, Lr/e;->d:Ls/m;

    .line 3
    :cond_b
    iget-object v0, p0, Lr/e;->e:Ls/o;

    if-nez v0, :cond_16

    .line 4
    new-instance v0, Ls/o;

    invoke-direct {v0, p0}, Ls/o;-><init>(Lr/e;)V

    iput-object v0, p0, Lr/e;->e:Ls/o;

    :cond_16
    return-void
.end method

.method public i(Lr/d$a;)Lr/d;
    .registers 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_2c

    .line 2
    new-instance v0, Ljava/lang/AssertionError;

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    .line 3
    :pswitch_11
    iget-object p1, p0, Lr/e;->O:Lr/d;

    return-object p1

    .line 4
    :pswitch_14
    iget-object p1, p0, Lr/e;->N:Lr/d;

    return-object p1

    .line 5
    :pswitch_17
    iget-object p1, p0, Lr/e;->P:Lr/d;

    return-object p1

    .line 6
    :pswitch_1a
    iget-object p1, p0, Lr/e;->M:Lr/d;

    return-object p1

    .line 7
    :pswitch_1d
    iget-object p1, p0, Lr/e;->L:Lr/d;

    return-object p1

    .line 8
    :pswitch_20
    iget-object p1, p0, Lr/e;->K:Lr/d;

    return-object p1

    .line 9
    :pswitch_23
    iget-object p1, p0, Lr/e;->J:Lr/d;

    return-object p1

    .line 10
    :pswitch_26
    iget-object p1, p0, Lr/e;->I:Lr/d;

    return-object p1

    :pswitch_29
    const/4 p1, 0x0

    return-object p1

    nop

    :pswitch_data_2c
    .packed-switch 0x0
        :pswitch_29
        :pswitch_26
        :pswitch_23
        :pswitch_20
        :pswitch_1d
        :pswitch_1a
        :pswitch_17
        :pswitch_14
        :pswitch_11
    .end packed-switch
.end method

.method public j()I
    .registers 3

    .line 1
    invoke-virtual {p0}, Lr/e;->t()I

    move-result v0

    iget v1, p0, Lr/e;->W:I

    add-int/2addr v0, v1

    return v0
.end method

.method public k(I)I
    .registers 3

    if-nez p1, :cond_7

    .line 1
    invoke-virtual {p0}, Lr/e;->m()I

    move-result p1

    return p1

    :cond_7
    const/4 v0, 0x1

    if-ne p1, v0, :cond_f

    .line 2
    invoke-virtual {p0}, Lr/e;->q()I

    move-result p1

    return p1

    :cond_f
    const/4 p1, 0x0

    return p1
.end method

.method public l()I
    .registers 3

    .line 1
    iget v0, p0, Lr/e;->h0:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_8

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_8
    iget v0, p0, Lr/e;->W:I

    return v0
.end method

.method public m()I
    .registers 3

    .line 1
    iget-object v0, p0, Lr/e;->T:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    return v0
.end method

.method public n(I)Lr/e;
    .registers 4

    if-nez p1, :cond_f

    .line 1
    iget-object p1, p0, Lr/e;->K:Lr/d;

    iget-object v0, p1, Lr/d;->f:Lr/d;

    if-eqz v0, :cond_1f

    iget-object v1, v0, Lr/d;->f:Lr/d;

    if-ne v1, p1, :cond_1f

    .line 2
    iget-object p1, v0, Lr/d;->d:Lr/e;

    return-object p1

    :cond_f
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1f

    .line 3
    iget-object p1, p0, Lr/e;->L:Lr/d;

    iget-object v0, p1, Lr/d;->f:Lr/d;

    if-eqz v0, :cond_1f

    iget-object v1, v0, Lr/d;->f:Lr/d;

    if-ne v1, p1, :cond_1f

    .line 4
    iget-object p1, v0, Lr/d;->d:Lr/e;

    return-object p1

    :cond_1f
    const/4 p1, 0x0

    return-object p1
.end method

.method public o(I)Lr/e;
    .registers 4

    if-nez p1, :cond_f

    .line 1
    iget-object p1, p0, Lr/e;->I:Lr/d;

    iget-object v0, p1, Lr/d;->f:Lr/d;

    if-eqz v0, :cond_1f

    iget-object v1, v0, Lr/d;->f:Lr/d;

    if-ne v1, p1, :cond_1f

    .line 2
    iget-object p1, v0, Lr/d;->d:Lr/e;

    return-object p1

    :cond_f
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1f

    .line 3
    iget-object p1, p0, Lr/e;->J:Lr/d;

    iget-object v0, p1, Lr/d;->f:Lr/d;

    if-eqz v0, :cond_1f

    iget-object v1, v0, Lr/d;->f:Lr/d;

    if-ne v1, p1, :cond_1f

    .line 4
    iget-object p1, v0, Lr/d;->d:Lr/e;

    return-object p1

    :cond_1f
    const/4 p1, 0x0

    return-object p1
.end method

.method public p()I
    .registers 3

    .line 1
    invoke-virtual {p0}, Lr/e;->s()I

    move-result v0

    iget v1, p0, Lr/e;->V:I

    add-int/2addr v0, v1

    return v0
.end method

.method public q()I
    .registers 3

    .line 1
    iget-object v0, p0, Lr/e;->T:[I

    const/4 v1, 0x1

    aget v0, v0, v1

    return v0
.end method

.method public r()I
    .registers 3

    .line 1
    iget v0, p0, Lr/e;->h0:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_8

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_8
    iget v0, p0, Lr/e;->V:I

    return v0
.end method

.method public s()I
    .registers 3

    .line 1
    iget-object v0, p0, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_10

    instance-of v1, v0, Lr/f;

    if-eqz v1, :cond_10

    .line 2
    check-cast v0, Lr/f;

    iget v0, v0, Lr/f;->x0:I

    iget v1, p0, Lr/e;->Z:I

    add-int/2addr v0, v1

    return v0

    .line 3
    :cond_10
    iget v0, p0, Lr/e;->Z:I

    return v0
.end method

.method public t()I
    .registers 3

    .line 1
    iget-object v0, p0, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_10

    instance-of v1, v0, Lr/f;

    if-eqz v1, :cond_10

    .line 2
    check-cast v0, Lr/f;

    iget v0, v0, Lr/f;->y0:I

    iget v1, p0, Lr/e;->a0:I

    add-int/2addr v0, v1

    return v0

    .line 3
    :cond_10
    iget v0, p0, Lr/e;->a0:I

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    const-string v0, ""

    .line 1
    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lr/e;->i0:Ljava/lang/String;

    if-eqz v2, :cond_18

    const-string v0, "id: "

    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Lr/e;->i0:Ljava/lang/String;

    const-string v3, " "

    invoke-static {v0, v2, v3}, Landroidx/activity/b;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "("

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lr/e;->Z:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lr/e;->a0:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") - ("

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lr/e;->V:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " x "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lr/e;->W:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(I)Z
    .registers 6

    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez p1, :cond_1d

    .line 1
    iget-object p1, p0, Lr/e;->I:Lr/d;

    iget-object p1, p1, Lr/d;->f:Lr/d;

    if-eqz p1, :cond_d

    move p1, v1

    goto :goto_e

    :cond_d
    move p1, v2

    :goto_e
    iget-object v3, p0, Lr/e;->K:Lr/d;

    iget-object v3, v3, Lr/d;->f:Lr/d;

    if-eqz v3, :cond_16

    move v3, v1

    goto :goto_17

    :cond_16
    move v3, v2

    :goto_17
    add-int/2addr p1, v3

    if-ge p1, v0, :cond_1b

    goto :goto_1c

    :cond_1b
    move v1, v2

    :goto_1c
    return v1

    .line 2
    :cond_1d
    iget-object p1, p0, Lr/e;->J:Lr/d;

    iget-object p1, p1, Lr/d;->f:Lr/d;

    if-eqz p1, :cond_25

    move p1, v1

    goto :goto_26

    :cond_25
    move p1, v2

    :goto_26
    iget-object v3, p0, Lr/e;->L:Lr/d;

    iget-object v3, v3, Lr/d;->f:Lr/d;

    if-eqz v3, :cond_2e

    move v3, v1

    goto :goto_2f

    :cond_2e
    move v3, v2

    :goto_2f
    add-int/2addr p1, v3

    iget-object v3, p0, Lr/e;->M:Lr/d;

    iget-object v3, v3, Lr/d;->f:Lr/d;

    if-eqz v3, :cond_38

    move v3, v1

    goto :goto_39

    :cond_38
    move v3, v2

    :goto_39
    add-int/2addr p1, v3

    if-ge p1, v0, :cond_3d

    goto :goto_3e

    :cond_3d
    move v1, v2

    :goto_3e
    return v1
.end method

.method public v(II)Z
    .registers 7

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p1, :cond_38

    .line 1
    iget-object p1, p0, Lr/e;->I:Lr/d;

    iget-object p1, p1, Lr/d;->f:Lr/d;

    if-eqz p1, :cond_6c

    .line 2
    iget-boolean p1, p1, Lr/d;->c:Z

    if-eqz p1, :cond_6c

    .line 3
    iget-object p1, p0, Lr/e;->K:Lr/d;

    iget-object p1, p1, Lr/d;->f:Lr/d;

    if-eqz p1, :cond_6c

    .line 4
    iget-boolean v2, p1, Lr/d;->c:Z

    if-eqz v2, :cond_6c

    .line 5
    invoke-virtual {p1}, Lr/d;->c()I

    move-result p1

    iget-object v2, p0, Lr/e;->K:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    sub-int/2addr p1, v2

    iget-object v2, p0, Lr/e;->I:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    .line 6
    invoke-virtual {v2}, Lr/d;->c()I

    move-result v2

    iget-object v3, p0, Lr/e;->I:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    add-int/2addr v3, v2

    sub-int/2addr p1, v3

    if-lt p1, p2, :cond_36

    goto :goto_37

    :cond_36
    move v0, v1

    :goto_37
    return v0

    .line 7
    :cond_38
    iget-object p1, p0, Lr/e;->J:Lr/d;

    iget-object p1, p1, Lr/d;->f:Lr/d;

    if-eqz p1, :cond_6c

    .line 8
    iget-boolean p1, p1, Lr/d;->c:Z

    if-eqz p1, :cond_6c

    .line 9
    iget-object p1, p0, Lr/e;->L:Lr/d;

    iget-object p1, p1, Lr/d;->f:Lr/d;

    if-eqz p1, :cond_6c

    .line 10
    iget-boolean v2, p1, Lr/d;->c:Z

    if-eqz v2, :cond_6c

    .line 11
    invoke-virtual {p1}, Lr/d;->c()I

    move-result p1

    iget-object v2, p0, Lr/e;->L:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    sub-int/2addr p1, v2

    iget-object v2, p0, Lr/e;->J:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    .line 12
    invoke-virtual {v2}, Lr/d;->c()I

    move-result v2

    iget-object v3, p0, Lr/e;->J:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    add-int/2addr v3, v2

    sub-int/2addr p1, v3

    if-lt p1, p2, :cond_6a

    goto :goto_6b

    :cond_6a
    move v0, v1

    :goto_6b
    return v0

    :cond_6c
    return v1
.end method

.method public final w(I)Z
    .registers 6

    mul-int/lit8 p1, p1, 0x2

    .line 1
    iget-object v0, p0, Lr/e;->Q:[Lr/d;

    aget-object v1, v0, p1

    iget-object v1, v1, Lr/d;->f:Lr/d;

    const/4 v2, 0x1

    if-eqz v1, :cond_27

    aget-object v1, v0, p1

    iget-object v1, v1, Lr/d;->f:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    aget-object v3, v0, p1

    if-eq v1, v3, :cond_27

    add-int/2addr p1, v2

    aget-object v1, v0, p1

    iget-object v1, v1, Lr/d;->f:Lr/d;

    if-eqz v1, :cond_27

    aget-object v1, v0, p1

    iget-object v1, v1, Lr/d;->f:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    aget-object p1, v0, p1

    if-ne v1, p1, :cond_27

    goto :goto_28

    :cond_27
    const/4 v2, 0x0

    :goto_28
    return v2
.end method

.method public x()Z
    .registers 3

    .line 1
    iget-object v0, p0, Lr/e;->I:Lr/d;

    iget-object v1, v0, Lr/d;->f:Lr/d;

    if-eqz v1, :cond_a

    iget-object v1, v1, Lr/d;->f:Lr/d;

    if-eq v1, v0, :cond_14

    :cond_a
    iget-object v0, p0, Lr/e;->K:Lr/d;

    iget-object v1, v0, Lr/d;->f:Lr/d;

    if-eqz v1, :cond_16

    iget-object v1, v1, Lr/d;->f:Lr/d;

    if-ne v1, v0, :cond_16

    :cond_14
    const/4 v0, 0x1

    return v0

    :cond_16
    const/4 v0, 0x0

    return v0
.end method

.method public y()Z
    .registers 3

    .line 1
    iget-object v0, p0, Lr/e;->J:Lr/d;

    iget-object v1, v0, Lr/d;->f:Lr/d;

    if-eqz v1, :cond_a

    iget-object v1, v1, Lr/d;->f:Lr/d;

    if-eq v1, v0, :cond_14

    :cond_a
    iget-object v0, p0, Lr/e;->L:Lr/d;

    iget-object v1, v0, Lr/d;->f:Lr/d;

    if-eqz v1, :cond_16

    iget-object v1, v1, Lr/d;->f:Lr/d;

    if-ne v1, v0, :cond_16

    :cond_14
    const/4 v0, 0x1

    return v0

    :cond_16
    const/4 v0, 0x0

    return v0
.end method

.method public z()Z
    .registers 3

    .line 1
    iget-boolean v0, p0, Lr/e;->g:Z

    if-eqz v0, :cond_c

    iget v0, p0, Lr/e;->h0:I

    const/16 v1, 0x8

    if-eq v0, v1, :cond_c

    const/4 v0, 0x1

    goto :goto_d

    :cond_c
    const/4 v0, 0x0

    :goto_d
    return v0
.end method
