###### Class r.a (r.a)
.class public Lr/a;
.super Lr/i;
.source "SourceFile"


# instance fields
.field public s0:I

.field public t0:Z

.field public u0:I

.field public v0:Z


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 1
    invoke-direct {p0}, Lr/i;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lr/a;->s0:I

    const/4 v1, 0x1

    .line 3
    iput-boolean v1, p0, Lr/a;->t0:Z

    .line 4
    iput v0, p0, Lr/a;->u0:I

    .line 5
    iput-boolean v0, p0, Lr/a;->v0:Z

    return-void
.end method


# virtual methods
.method public A()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lr/a;->v0:Z

    return v0
.end method

.method public B()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lr/a;->v0:Z

    return v0
.end method

.method public R()Z
    .registers 13

    .line 1
    sget-object v0, Lr/d$a;->g:Lr/d$a;

    sget-object v1, Lr/d$a;->e:Lr/d$a;

    sget-object v2, Lr/d$a;->f:Lr/d$a;

    sget-object v3, Lr/d$a;->d:Lr/d$a;

    const/4 v4, 0x0

    const/4 v5, 0x1

    move v6, v4

    move v7, v5

    .line 2
    :goto_c
    iget v8, p0, Lr/i;->r0:I

    const/4 v9, 0x3

    const/4 v10, 0x2

    if-ge v6, v8, :cond_3f

    .line 3
    iget-object v8, p0, Lr/i;->q0:[Lr/e;

    aget-object v8, v8, v6

    .line 4
    iget-boolean v11, p0, Lr/a;->t0:Z

    if-nez v11, :cond_21

    invoke-virtual {v8}, Lr/e;->e()Z

    move-result v11

    if-nez v11, :cond_21

    goto :goto_3c

    .line 5
    :cond_21
    iget v11, p0, Lr/a;->s0:I

    if-eqz v11, :cond_27

    if-ne v11, v5, :cond_2f

    :cond_27
    invoke-virtual {v8}, Lr/e;->A()Z

    move-result v11

    if-nez v11, :cond_2f

    :goto_2d
    move v7, v4

    goto :goto_3c

    .line 6
    :cond_2f
    iget v11, p0, Lr/a;->s0:I

    if-eq v11, v10, :cond_35

    if-ne v11, v9, :cond_3c

    :cond_35
    invoke-virtual {v8}, Lr/e;->B()Z

    move-result v8

    if-nez v8, :cond_3c

    goto :goto_2d

    :cond_3c
    :goto_3c
    add-int/lit8 v6, v6, 0x1

    goto :goto_c

    :cond_3f
    if-eqz v7, :cond_de

    if-lez v8, :cond_de

    move v6, v4

    move v7, v6

    .line 7
    :goto_45
    iget v8, p0, Lr/i;->r0:I

    if-ge v4, v8, :cond_ca

    .line 8
    iget-object v8, p0, Lr/i;->q0:[Lr/e;

    aget-object v8, v8, v4

    .line 9
    iget-boolean v11, p0, Lr/a;->t0:Z

    if-nez v11, :cond_59

    invoke-virtual {v8}, Lr/e;->e()Z

    move-result v11

    if-nez v11, :cond_59

    goto/16 :goto_c6

    :cond_59
    if-nez v7, :cond_89

    .line 10
    iget v7, p0, Lr/a;->s0:I

    if-nez v7, :cond_68

    .line 11
    invoke-virtual {v8, v3}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    invoke-virtual {v6}, Lr/d;->c()I

    move-result v6

    goto :goto_88

    :cond_68
    if-ne v7, v5, :cond_73

    .line 12
    invoke-virtual {v8, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    invoke-virtual {v6}, Lr/d;->c()I

    move-result v6

    goto :goto_88

    :cond_73
    if-ne v7, v10, :cond_7e

    .line 13
    invoke-virtual {v8, v1}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    invoke-virtual {v6}, Lr/d;->c()I

    move-result v6

    goto :goto_88

    :cond_7e
    if-ne v7, v9, :cond_88

    .line 14
    invoke-virtual {v8, v0}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    invoke-virtual {v6}, Lr/d;->c()I

    move-result v6

    :cond_88
    :goto_88
    move v7, v5

    .line 15
    :cond_89
    iget v11, p0, Lr/a;->s0:I

    if-nez v11, :cond_9a

    .line 16
    invoke-virtual {v8, v3}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    invoke-virtual {v8}, Lr/d;->c()I

    move-result v8

    invoke-static {v6, v8}, Ljava/lang/Math;->min(II)I

    move-result v6

    goto :goto_c6

    :cond_9a
    if-ne v11, v5, :cond_a9

    .line 17
    invoke-virtual {v8, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    invoke-virtual {v8}, Lr/d;->c()I

    move-result v8

    invoke-static {v6, v8}, Ljava/lang/Math;->max(II)I

    move-result v6

    goto :goto_c6

    :cond_a9
    if-ne v11, v10, :cond_b8

    .line 18
    invoke-virtual {v8, v1}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    invoke-virtual {v8}, Lr/d;->c()I

    move-result v8

    invoke-static {v6, v8}, Ljava/lang/Math;->min(II)I

    move-result v6

    goto :goto_c6

    :cond_b8
    if-ne v11, v9, :cond_c6

    .line 19
    invoke-virtual {v8, v0}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v8

    invoke-virtual {v8}, Lr/d;->c()I

    move-result v8

    invoke-static {v6, v8}, Ljava/lang/Math;->max(II)I

    move-result v6

    :cond_c6
    :goto_c6
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_45

    .line 20
    :cond_ca
    iget v0, p0, Lr/a;->u0:I

    add-int/2addr v6, v0

    .line 21
    iget v0, p0, Lr/a;->s0:I

    if-eqz v0, :cond_d8

    if-ne v0, v5, :cond_d4

    goto :goto_d8

    .line 22
    :cond_d4
    invoke-virtual {p0, v6, v6}, Lr/e;->H(II)V

    goto :goto_db

    .line 23
    :cond_d8
    :goto_d8
    invoke-virtual {p0, v6, v6}, Lr/e;->G(II)V

    .line 24
    :goto_db
    iput-boolean v5, p0, Lr/a;->v0:Z

    return v5

    :cond_de
    return v4
.end method

.method public S()I
    .registers 4

    .line 1
    iget v0, p0, Lr/a;->s0:I

    if-eqz v0, :cond_10

    const/4 v1, 0x1

    if-eq v0, v1, :cond_10

    const/4 v2, 0x2

    if-eq v0, v2, :cond_f

    const/4 v2, 0x3

    if-eq v0, v2, :cond_f

    const/4 v0, -0x1

    return v0

    :cond_f
    return v1

    :cond_10
    const/4 v0, 0x0

    return v0
.end method

.method public d(Lp/d;Z)V
    .registers 16

    .line 1
    iget-object p2, p0, Lr/e;->Q:[Lr/d;

    iget-object v0, p0, Lr/e;->I:Lr/d;

    const/4 v1, 0x0

    aput-object v0, p2, v1

    .line 2
    iget-object v0, p0, Lr/e;->J:Lr/d;

    const/4 v2, 0x2

    aput-object v0, p2, v2

    .line 3
    iget-object v0, p0, Lr/e;->K:Lr/d;

    const/4 v3, 0x1

    aput-object v0, p2, v3

    .line 4
    iget-object v0, p0, Lr/e;->L:Lr/d;

    const/4 v4, 0x3

    aput-object v0, p2, v4

    move p2, v1

    .line 5
    :goto_17
    iget-object v0, p0, Lr/e;->Q:[Lr/d;

    array-length v5, v0

    if-ge p2, v5, :cond_29

    .line 6
    aget-object v5, v0, p2

    aget-object v0, v0, p2

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    iput-object v0, v5, Lr/d;->i:Lp/h;

    add-int/lit8 p2, p2, 0x1

    goto :goto_17

    .line 7
    :cond_29
    iget p2, p0, Lr/a;->s0:I

    if-ltz p2, :cond_218

    const/4 v5, 0x4

    if-ge p2, v5, :cond_218

    .line 8
    aget-object p2, v0, p2

    .line 9
    iget-boolean v0, p0, Lr/a;->v0:Z

    if-nez v0, :cond_39

    .line 10
    invoke-virtual {p0}, Lr/a;->R()Z

    .line 11
    :cond_39
    iget-boolean v0, p0, Lr/a;->v0:Z

    if-eqz v0, :cond_70

    .line 12
    iput-boolean v1, p0, Lr/a;->v0:Z

    .line 13
    iget p2, p0, Lr/a;->s0:I

    if-eqz p2, :cond_5d

    if-ne p2, v3, :cond_46

    goto :goto_5d

    :cond_46
    if-eq p2, v2, :cond_4a

    if-ne p2, v4, :cond_6f

    .line 14
    :cond_4a
    iget-object p2, p0, Lr/e;->J:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget v0, p0, Lr/e;->a0:I

    invoke-virtual {p1, p2, v0}, Lp/d;->e(Lp/h;I)V

    .line 15
    iget-object p2, p0, Lr/e;->L:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget v0, p0, Lr/e;->a0:I

    invoke-virtual {p1, p2, v0}, Lp/d;->e(Lp/h;I)V

    goto :goto_6f

    .line 16
    :cond_5d
    :goto_5d
    iget-object p2, p0, Lr/e;->I:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget v0, p0, Lr/e;->Z:I

    invoke-virtual {p1, p2, v0}, Lp/d;->e(Lp/h;I)V

    .line 17
    iget-object p2, p0, Lr/e;->K:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget v0, p0, Lr/e;->Z:I

    invoke-virtual {p1, p2, v0}, Lp/d;->e(Lp/h;I)V

    :cond_6f
    :goto_6f
    return-void

    :cond_70
    move v0, v1

    .line 18
    :goto_71
    iget v6, p0, Lr/i;->r0:I

    if-ge v0, v6, :cond_ba

    .line 19
    iget-object v6, p0, Lr/i;->q0:[Lr/e;

    aget-object v6, v6, v0

    .line 20
    iget-boolean v7, p0, Lr/a;->t0:Z

    if-nez v7, :cond_84

    invoke-virtual {v6}, Lr/e;->e()Z

    move-result v7

    if-nez v7, :cond_84

    goto :goto_b7

    .line 21
    :cond_84
    iget v7, p0, Lr/a;->s0:I

    if-eqz v7, :cond_8a

    if-ne v7, v3, :cond_9d

    .line 22
    :cond_8a
    invoke-virtual {v6}, Lr/e;->m()I

    move-result v7

    if-ne v7, v4, :cond_9d

    iget-object v7, v6, Lr/e;->I:Lr/d;

    iget-object v7, v7, Lr/d;->f:Lr/d;

    if-eqz v7, :cond_9d

    iget-object v7, v6, Lr/e;->K:Lr/d;

    iget-object v7, v7, Lr/d;->f:Lr/d;

    if-eqz v7, :cond_9d

    goto :goto_b5

    .line 23
    :cond_9d
    iget v7, p0, Lr/a;->s0:I

    if-eq v7, v2, :cond_a3

    if-ne v7, v4, :cond_b7

    .line 24
    :cond_a3
    invoke-virtual {v6}, Lr/e;->q()I

    move-result v7

    if-ne v7, v4, :cond_b7

    iget-object v7, v6, Lr/e;->J:Lr/d;

    iget-object v7, v7, Lr/d;->f:Lr/d;

    if-eqz v7, :cond_b7

    iget-object v6, v6, Lr/e;->L:Lr/d;

    iget-object v6, v6, Lr/d;->f:Lr/d;

    if-eqz v6, :cond_b7

    :goto_b5
    move v0, v3

    goto :goto_bb

    :cond_b7
    :goto_b7
    add-int/lit8 v0, v0, 0x1

    goto :goto_71

    :cond_ba
    move v0, v1

    .line 25
    :goto_bb
    iget-object v6, p0, Lr/e;->I:Lr/d;

    invoke-virtual {v6}, Lr/d;->e()Z

    move-result v6

    if-nez v6, :cond_ce

    iget-object v6, p0, Lr/e;->K:Lr/d;

    invoke-virtual {v6}, Lr/d;->e()Z

    move-result v6

    if-eqz v6, :cond_cc

    goto :goto_ce

    :cond_cc
    move v6, v1

    goto :goto_cf

    :cond_ce
    :goto_ce
    move v6, v3

    .line 26
    :goto_cf
    iget-object v7, p0, Lr/e;->J:Lr/d;

    invoke-virtual {v7}, Lr/d;->e()Z

    move-result v7

    if-nez v7, :cond_e2

    iget-object v7, p0, Lr/e;->L:Lr/d;

    invoke-virtual {v7}, Lr/d;->e()Z

    move-result v7

    if-eqz v7, :cond_e0

    goto :goto_e2

    :cond_e0
    move v7, v1

    goto :goto_e3

    :cond_e2
    :goto_e2
    move v7, v3

    :goto_e3
    if-nez v0, :cond_f9

    .line 27
    iget v0, p0, Lr/a;->s0:I

    if-nez v0, :cond_eb

    if-nez v6, :cond_f7

    :cond_eb
    if-ne v0, v2, :cond_ef

    if-nez v7, :cond_f7

    :cond_ef
    if-ne v0, v3, :cond_f3

    if-nez v6, :cond_f7

    :cond_f3
    if-ne v0, v4, :cond_f9

    if-eqz v7, :cond_f9

    :cond_f7
    move v0, v3

    goto :goto_fa

    :cond_f9
    move v0, v1

    :goto_fa
    const/4 v6, 0x5

    if-nez v0, :cond_fe

    move v6, v5

    :cond_fe
    move v0, v1

    .line 28
    :goto_ff
    iget v7, p0, Lr/i;->r0:I

    if-ge v0, v7, :cond_174

    .line 29
    iget-object v7, p0, Lr/i;->q0:[Lr/e;

    aget-object v7, v7, v0

    .line 30
    iget-boolean v8, p0, Lr/a;->t0:Z

    if-nez v8, :cond_112

    invoke-virtual {v7}, Lr/e;->e()Z

    move-result v8

    if-nez v8, :cond_112

    goto :goto_171

    .line 31
    :cond_112
    iget-object v8, v7, Lr/e;->Q:[Lr/d;

    iget v9, p0, Lr/a;->s0:I

    aget-object v8, v8, v9

    invoke-virtual {p1, v8}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v8

    .line 32
    iget-object v7, v7, Lr/e;->Q:[Lr/d;

    iget v9, p0, Lr/a;->s0:I

    aget-object v10, v7, v9

    iput-object v8, v10, Lr/d;->i:Lp/h;

    .line 33
    aget-object v10, v7, v9

    iget-object v10, v10, Lr/d;->f:Lr/d;

    if-eqz v10, :cond_138

    aget-object v10, v7, v9

    iget-object v10, v10, Lr/d;->f:Lr/d;

    iget-object v10, v10, Lr/d;->d:Lr/e;

    if-ne v10, p0, :cond_138

    .line 34
    aget-object v7, v7, v9

    iget v7, v7, Lr/d;->g:I

    add-int/2addr v7, v1

    goto :goto_139

    :cond_138
    move v7, v1

    :goto_139
    if-eqz v9, :cond_154

    if-ne v9, v2, :cond_13e

    goto :goto_154

    .line 35
    :cond_13e
    iget-object v9, p2, Lr/d;->i:Lp/h;

    iget v10, p0, Lr/a;->u0:I

    add-int/2addr v10, v7

    .line 36
    invoke-virtual {p1}, Lp/d;->m()Lp/b;

    move-result-object v11

    .line 37
    invoke-virtual {p1}, Lp/d;->n()Lp/h;

    move-result-object v12

    .line 38
    iput v1, v12, Lp/h;->g:I

    .line 39
    invoke-virtual {v11, v9, v8, v12, v10}, Lp/b;->e(Lp/h;Lp/h;Lp/h;I)Lp/b;

    .line 40
    invoke-virtual {p1, v11}, Lp/d;->c(Lp/b;)V

    goto :goto_169

    .line 41
    :cond_154
    :goto_154
    iget-object v9, p2, Lr/d;->i:Lp/h;

    iget v10, p0, Lr/a;->u0:I

    sub-int/2addr v10, v7

    .line 42
    invoke-virtual {p1}, Lp/d;->m()Lp/b;

    move-result-object v11

    .line 43
    invoke-virtual {p1}, Lp/d;->n()Lp/h;

    move-result-object v12

    .line 44
    iput v1, v12, Lp/h;->g:I

    .line 45
    invoke-virtual {v11, v9, v8, v12, v10}, Lp/b;->f(Lp/h;Lp/h;Lp/h;I)Lp/b;

    .line 46
    invoke-virtual {p1, v11}, Lp/d;->c(Lp/b;)V

    .line 47
    :goto_169
    iget-object v9, p2, Lr/d;->i:Lp/h;

    iget v10, p0, Lr/a;->u0:I

    add-int/2addr v10, v7

    invoke-virtual {p1, v9, v8, v10, v6}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :goto_171
    add-int/lit8 v0, v0, 0x1

    goto :goto_ff

    .line 48
    :cond_174
    iget p2, p0, Lr/a;->s0:I

    const/16 v0, 0x8

    if-nez p2, :cond_1a1

    .line 49
    iget-object p2, p0, Lr/e;->K:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v2, p0, Lr/e;->I:Lr/d;

    iget-object v2, v2, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v2, v1, v0}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 50
    iget-object p2, p0, Lr/e;->I:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v0, p0, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->K:Lr/d;

    iget-object v0, v0, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v0, v1, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 51
    iget-object p2, p0, Lr/e;->I:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v0, p0, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->I:Lr/d;

    iget-object v0, v0, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v0, v1, v1}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto/16 :goto_218

    :cond_1a1
    if-ne p2, v3, :cond_1c9

    .line 52
    iget-object p2, p0, Lr/e;->I:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v2, p0, Lr/e;->K:Lr/d;

    iget-object v2, v2, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v2, v1, v0}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 53
    iget-object p2, p0, Lr/e;->I:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v0, p0, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->I:Lr/d;

    iget-object v0, v0, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v0, v1, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 54
    iget-object p2, p0, Lr/e;->I:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v0, p0, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->K:Lr/d;

    iget-object v0, v0, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v0, v1, v1}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_218

    :cond_1c9
    if-ne p2, v2, :cond_1f1

    .line 55
    iget-object p2, p0, Lr/e;->L:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v2, p0, Lr/e;->J:Lr/d;

    iget-object v2, v2, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v2, v1, v0}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 56
    iget-object p2, p0, Lr/e;->J:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v0, p0, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->L:Lr/d;

    iget-object v0, v0, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v0, v1, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 57
    iget-object p2, p0, Lr/e;->J:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v0, p0, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->J:Lr/d;

    iget-object v0, v0, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v0, v1, v1}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_218

    :cond_1f1
    if-ne p2, v4, :cond_218

    .line 58
    iget-object p2, p0, Lr/e;->J:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v2, p0, Lr/e;->L:Lr/d;

    iget-object v2, v2, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v2, v1, v0}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 59
    iget-object p2, p0, Lr/e;->J:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v0, p0, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->J:Lr/d;

    iget-object v0, v0, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v0, v1, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 60
    iget-object p2, p0, Lr/e;->J:Lr/d;

    iget-object p2, p2, Lr/d;->i:Lp/h;

    iget-object v0, p0, Lr/e;->U:Lr/e;

    iget-object v0, v0, Lr/e;->L:Lr/d;

    iget-object v0, v0, Lr/d;->i:Lp/h;

    invoke-virtual {p1, p2, v0, v1, v1}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :cond_218
    :goto_218
    return-void
.end method

.method public e()Z
    .registers 2

    const/4 v0, 0x1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    const-string v0, "[Barrier] "

    .line 1
    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lr/e;->i0:Ljava/lang/String;

    const-string v2, " {"

    .line 3
    invoke-static {v0, v1, v2}, Landroidx/activity/b;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    .line 4
    :goto_f
    iget v2, p0, Lr/i;->r0:I

    if-ge v1, v2, :cond_2f

    .line 5
    iget-object v2, p0, Lr/i;->q0:[Lr/e;

    aget-object v2, v2, v1

    if-lez v1, :cond_1f

    const-string v3, ", "

    .line 6
    invoke-static {v0, v3}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 7
    :cond_1f
    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 8
    iget-object v2, v2, Lr/e;->i0:Ljava/lang/String;

    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    add-int/lit8 v1, v1, 0x1

    goto :goto_f

    :cond_2f
    const-string v1, "}"

    .line 10
    invoke-static {v0, v1}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
