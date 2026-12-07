###### Class s.i (s.i)
.class public Ls/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Ls/b$a;

.field public static b:I

.field public static c:I


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Ls/b$a;

    invoke-direct {v0}, Ls/b$a;-><init>()V

    sput-object v0, Ls/i;->a:Ls/b$a;

    return-void
.end method

.method public static a(Lr/e;)Z
    .registers 10

    .line 1
    invoke-virtual {p0}, Lr/e;->m()I

    move-result v0

    .line 2
    invoke-virtual {p0}, Lr/e;->q()I

    move-result v1

    .line 3
    iget-object v2, p0, Lr/e;->U:Lr/e;

    if-eqz v2, :cond_f

    .line 4
    check-cast v2, Lr/f;

    goto :goto_10

    :cond_f
    const/4 v2, 0x0

    :goto_10
    if-eqz v2, :cond_15

    .line 5
    invoke-virtual {v2}, Lr/e;->m()I

    :cond_15
    if-eqz v2, :cond_1a

    .line 6
    invoke-virtual {v2}, Lr/e;->q()I

    :cond_1a
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x3

    const/4 v6, 0x2

    if-eq v0, v4, :cond_4e

    .line 7
    invoke-virtual {p0}, Lr/e;->A()Z

    move-result v7

    if-nez v7, :cond_4e

    if-eq v0, v6, :cond_4e

    if-ne v0, v5, :cond_3b

    iget v7, p0, Lr/e;->q:I

    if-nez v7, :cond_3b

    iget v7, p0, Lr/e;->X:F

    cmpl-float v7, v7, v2

    if-nez v7, :cond_3b

    .line 8
    invoke-virtual {p0, v3}, Lr/e;->u(I)Z

    move-result v7

    if-nez v7, :cond_4e

    :cond_3b
    if-ne v0, v5, :cond_4c

    iget v7, p0, Lr/e;->q:I

    if-ne v7, v4, :cond_4c

    .line 9
    invoke-virtual {p0}, Lr/e;->r()I

    move-result v7

    invoke-virtual {p0, v3, v7}, Lr/e;->v(II)Z

    move-result v7

    if-eqz v7, :cond_4c

    goto :goto_4e

    :cond_4c
    move v7, v3

    goto :goto_4f

    :cond_4e
    :goto_4e
    move v7, v4

    :goto_4f
    if-eq v1, v4, :cond_7e

    .line 10
    invoke-virtual {p0}, Lr/e;->B()Z

    move-result v8

    if-nez v8, :cond_7e

    if-eq v1, v6, :cond_7e

    if-ne v1, v5, :cond_6b

    iget v1, p0, Lr/e;->r:I

    if-nez v1, :cond_6b

    iget v1, p0, Lr/e;->X:F

    cmpl-float v1, v1, v2

    if-nez v1, :cond_6b

    .line 11
    invoke-virtual {p0, v4}, Lr/e;->u(I)Z

    move-result v1

    if-nez v1, :cond_7e

    :cond_6b
    if-ne v0, v5, :cond_7c

    iget v0, p0, Lr/e;->r:I

    if-ne v0, v4, :cond_7c

    .line 12
    invoke-virtual {p0}, Lr/e;->l()I

    move-result v0

    invoke-virtual {p0, v4, v0}, Lr/e;->v(II)Z

    move-result v0

    if-eqz v0, :cond_7c

    goto :goto_7e

    :cond_7c
    move v0, v3

    goto :goto_7f

    :cond_7e
    :goto_7e
    move v0, v4

    .line 13
    :goto_7f
    iget p0, p0, Lr/e;->X:F

    cmpl-float p0, p0, v2

    if-lez p0, :cond_8a

    if-nez v7, :cond_89

    if-eqz v0, :cond_8a

    :cond_89
    return v4

    :cond_8a
    if-eqz v7, :cond_8f

    if-eqz v0, :cond_8f

    move v3, v4

    :cond_8f
    return v3
.end method

.method public static b(ILr/e;Ls/b$b;Z)V
    .registers 21

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move/from16 v2, p3

    .line 1
    iget-boolean v3, v0, Lr/e;->l:Z

    if-eqz v3, :cond_b

    return-void

    .line 2
    :cond_b
    sget v3, Ls/i;->b:I

    const/4 v4, 0x1

    add-int/2addr v3, v4

    sput v3, Ls/i;->b:I

    .line 3
    instance-of v3, v0, Lr/f;

    const/4 v5, 0x0

    if-nez v3, :cond_2a

    invoke-virtual/range {p1 .. p1}, Lr/e;->z()Z

    move-result v3

    if-eqz v3, :cond_2a

    invoke-static/range {p1 .. p1}, Ls/i;->a(Lr/e;)Z

    move-result v3

    if-eqz v3, :cond_2a

    .line 4
    new-instance v3, Ls/b$a;

    invoke-direct {v3}, Ls/b$a;-><init>()V

    .line 5
    invoke-static {v0, v1, v3, v5}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 6
    :cond_2a
    sget-object v3, Lr/d$a;->d:Lr/d$a;

    invoke-virtual {v0, v3}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v3

    .line 7
    sget-object v6, Lr/d$a;->f:Lr/d$a;

    invoke-virtual {v0, v6}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v6

    .line 8
    invoke-virtual {v3}, Lr/d;->c()I

    move-result v7

    .line 9
    invoke-virtual {v6}, Lr/d;->c()I

    move-result v8

    .line 10
    iget-object v9, v3, Lr/d;->a:Ljava/util/HashSet;

    const/16 v10, 0x8

    const/4 v11, 0x0

    const/4 v12, 0x3

    if-eqz v9, :cond_120

    .line 11
    iget-boolean v3, v3, Lr/d;->c:Z

    if-eqz v3, :cond_120

    .line 12
    invoke-virtual {v9}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_4e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_120

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lr/d;

    .line 13
    iget-object v13, v9, Lr/d;->d:Lr/e;

    add-int/lit8 v14, p0, 0x1

    .line 14
    invoke-static {v13}, Ls/i;->a(Lr/e;)Z

    move-result v15

    .line 15
    invoke-virtual {v13}, Lr/e;->z()Z

    move-result v16

    if-eqz v16, :cond_72

    if-eqz v15, :cond_72

    .line 16
    new-instance v4, Ls/b$a;

    invoke-direct {v4}, Ls/b$a;-><init>()V

    .line 17
    invoke-static {v13, v1, v4, v5}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 18
    :cond_72
    invoke-virtual {v13}, Lr/e;->m()I

    move-result v4

    if-ne v4, v12, :cond_ca

    if-eqz v15, :cond_7b

    goto :goto_ca

    .line 19
    :cond_7b
    invoke-virtual {v13}, Lr/e;->m()I

    move-result v4

    if-ne v4, v12, :cond_11c

    iget v4, v13, Lr/e;->u:I

    if-ltz v4, :cond_11c

    iget v4, v13, Lr/e;->t:I

    if-ltz v4, :cond_11c

    .line 20
    iget v4, v13, Lr/e;->h0:I

    if-eq v4, v10, :cond_97

    .line 21
    iget v4, v13, Lr/e;->q:I

    if-nez v4, :cond_11c

    .line 22
    iget v4, v13, Lr/e;->X:F

    cmpl-float v4, v4, v11

    if-nez v4, :cond_11c

    .line 23
    :cond_97
    invoke-virtual {v13}, Lr/e;->x()Z

    move-result v4

    if-nez v4, :cond_11c

    .line 24
    iget-boolean v4, v13, Lr/e;->F:Z

    if-nez v4, :cond_11c

    .line 25
    iget-object v4, v13, Lr/e;->I:Lr/d;

    if-ne v9, v4, :cond_af

    iget-object v15, v13, Lr/e;->K:Lr/d;

    iget-object v15, v15, Lr/d;->f:Lr/d;

    if-eqz v15, :cond_af

    .line 26
    iget-boolean v15, v15, Lr/d;->c:Z

    if-nez v15, :cond_bb

    .line 27
    :cond_af
    iget-object v15, v13, Lr/e;->K:Lr/d;

    if-ne v9, v15, :cond_bd

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_bd

    .line 28
    iget-boolean v4, v4, Lr/d;->c:Z

    if-eqz v4, :cond_bd

    :cond_bb
    const/4 v4, 0x1

    goto :goto_be

    :cond_bd
    move v4, v5

    :goto_be
    if-eqz v4, :cond_11c

    .line 29
    invoke-virtual {v13}, Lr/e;->x()Z

    move-result v4

    if-nez v4, :cond_11c

    .line 30
    invoke-static {v14, v0, v1, v13, v2}, Ls/i;->d(ILr/e;Ls/b$b;Lr/e;Z)V

    goto :goto_11c

    .line 31
    :cond_ca
    :goto_ca
    invoke-virtual {v13}, Lr/e;->z()Z

    move-result v4

    if-eqz v4, :cond_d3

    const/4 v4, 0x1

    goto/16 :goto_4e

    .line 32
    :cond_d3
    iget-object v4, v13, Lr/e;->I:Lr/d;

    if-ne v9, v4, :cond_ee

    iget-object v15, v13, Lr/e;->K:Lr/d;

    iget-object v15, v15, Lr/d;->f:Lr/d;

    if-nez v15, :cond_ee

    .line 33
    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    add-int/2addr v4, v7

    .line 34
    invoke-virtual {v13}, Lr/e;->r()I

    move-result v9

    add-int/2addr v9, v4

    .line 35
    invoke-virtual {v13, v4, v9}, Lr/e;->G(II)V

    .line 36
    invoke-static {v14, v13, v1, v2}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    goto :goto_11c

    .line 37
    :cond_ee
    iget-object v15, v13, Lr/e;->K:Lr/d;

    if-ne v9, v15, :cond_109

    iget-object v11, v4, Lr/d;->f:Lr/d;

    if-nez v11, :cond_109

    .line 38
    invoke-virtual {v15}, Lr/d;->d()I

    move-result v4

    sub-int v4, v7, v4

    .line 39
    invoke-virtual {v13}, Lr/e;->r()I

    move-result v9

    sub-int v9, v4, v9

    .line 40
    invoke-virtual {v13, v9, v4}, Lr/e;->G(II)V

    .line 41
    invoke-static {v14, v13, v1, v2}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    goto :goto_11c

    :cond_109
    if-ne v9, v4, :cond_11c

    .line 42
    iget-object v4, v15, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_11c

    .line 43
    iget-boolean v4, v4, Lr/d;->c:Z

    if-eqz v4, :cond_11c

    .line 44
    invoke-virtual {v13}, Lr/e;->x()Z

    move-result v4

    if-nez v4, :cond_11c

    .line 45
    invoke-static {v14, v1, v13, v2}, Ls/i;->c(ILs/b$b;Lr/e;Z)V

    :cond_11c
    :goto_11c
    const/4 v4, 0x1

    const/4 v11, 0x0

    goto/16 :goto_4e

    .line 46
    :cond_120
    instance-of v3, v0, Lr/g;

    if-eqz v3, :cond_125

    return-void

    .line 47
    :cond_125
    iget-object v3, v6, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_202

    .line 48
    iget-boolean v4, v6, Lr/d;->c:Z

    if-eqz v4, :cond_202

    .line 49
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_131
    :goto_131
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_202

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lr/d;

    .line 50
    iget-object v6, v4, Lr/d;->d:Lr/e;

    const/4 v7, 0x1

    add-int/lit8 v9, p0, 0x1

    .line 51
    invoke-static {v6}, Ls/i;->a(Lr/e;)Z

    move-result v7

    .line 52
    invoke-virtual {v6}, Lr/e;->z()Z

    move-result v11

    if-eqz v11, :cond_156

    if-eqz v7, :cond_156

    .line 53
    new-instance v11, Ls/b$a;

    invoke-direct {v11}, Ls/b$a;-><init>()V

    .line 54
    invoke-static {v6, v1, v11, v5}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 55
    :cond_156
    iget-object v11, v6, Lr/e;->I:Lr/d;

    if-ne v4, v11, :cond_164

    iget-object v13, v6, Lr/e;->K:Lr/d;

    iget-object v13, v13, Lr/d;->f:Lr/d;

    if-eqz v13, :cond_164

    .line 56
    iget-boolean v13, v13, Lr/d;->c:Z

    if-nez v13, :cond_170

    .line 57
    :cond_164
    iget-object v13, v6, Lr/e;->K:Lr/d;

    if-ne v4, v13, :cond_172

    iget-object v11, v11, Lr/d;->f:Lr/d;

    if-eqz v11, :cond_172

    .line 58
    iget-boolean v11, v11, Lr/d;->c:Z

    if-eqz v11, :cond_172

    :cond_170
    const/4 v11, 0x1

    goto :goto_173

    :cond_172
    move v11, v5

    .line 59
    :goto_173
    invoke-virtual {v6}, Lr/e;->m()I

    move-result v13

    if-ne v13, v12, :cond_1b4

    if-eqz v7, :cond_17c

    goto :goto_1b4

    .line 60
    :cond_17c
    invoke-virtual {v6}, Lr/e;->m()I

    move-result v4

    if-ne v4, v12, :cond_1b1

    iget v4, v6, Lr/e;->u:I

    if-ltz v4, :cond_1b1

    iget v4, v6, Lr/e;->t:I

    if-ltz v4, :cond_1b1

    .line 61
    iget v4, v6, Lr/e;->h0:I

    if-eq v4, v10, :cond_19a

    .line 62
    iget v4, v6, Lr/e;->q:I

    if-nez v4, :cond_1b1

    .line 63
    iget v4, v6, Lr/e;->X:F

    const/4 v7, 0x0

    cmpl-float v4, v4, v7

    if-nez v4, :cond_131

    goto :goto_19b

    :cond_19a
    const/4 v7, 0x0

    .line 64
    :goto_19b
    invoke-virtual {v6}, Lr/e;->x()Z

    move-result v4

    if-nez v4, :cond_131

    .line 65
    iget-boolean v4, v6, Lr/e;->F:Z

    if-nez v4, :cond_131

    if-eqz v11, :cond_131

    .line 66
    invoke-virtual {v6}, Lr/e;->x()Z

    move-result v4

    if-nez v4, :cond_131

    .line 67
    invoke-static {v9, v0, v1, v6, v2}, Ls/i;->d(ILr/e;Ls/b$b;Lr/e;Z)V

    goto :goto_131

    :cond_1b1
    const/4 v7, 0x0

    goto/16 :goto_131

    :cond_1b4
    :goto_1b4
    const/4 v7, 0x0

    .line 68
    invoke-virtual {v6}, Lr/e;->z()Z

    move-result v13

    if-eqz v13, :cond_1bd

    goto/16 :goto_131

    .line 69
    :cond_1bd
    iget-object v13, v6, Lr/e;->I:Lr/d;

    if-ne v4, v13, :cond_1d9

    iget-object v14, v6, Lr/e;->K:Lr/d;

    iget-object v14, v14, Lr/d;->f:Lr/d;

    if-nez v14, :cond_1d9

    .line 70
    invoke-virtual {v13}, Lr/d;->d()I

    move-result v4

    add-int/2addr v4, v8

    .line 71
    invoke-virtual {v6}, Lr/e;->r()I

    move-result v11

    add-int/2addr v11, v4

    .line 72
    invoke-virtual {v6, v4, v11}, Lr/e;->G(II)V

    .line 73
    invoke-static {v9, v6, v1, v2}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    goto/16 :goto_131

    .line 74
    :cond_1d9
    iget-object v14, v6, Lr/e;->K:Lr/d;

    if-ne v4, v14, :cond_1f5

    iget-object v4, v13, Lr/d;->f:Lr/d;

    if-nez v4, :cond_1f5

    .line 75
    invoke-virtual {v14}, Lr/d;->d()I

    move-result v4

    sub-int v4, v8, v4

    .line 76
    invoke-virtual {v6}, Lr/e;->r()I

    move-result v11

    sub-int v11, v4, v11

    .line 77
    invoke-virtual {v6, v11, v4}, Lr/e;->G(II)V

    .line 78
    invoke-static {v9, v6, v1, v2}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    goto/16 :goto_131

    :cond_1f5
    if-eqz v11, :cond_131

    .line 79
    invoke-virtual {v6}, Lr/e;->x()Z

    move-result v4

    if-nez v4, :cond_131

    .line 80
    invoke-static {v9, v1, v6, v2}, Ls/i;->c(ILs/b$b;Lr/e;Z)V

    goto/16 :goto_131

    :cond_202
    const/4 v1, 0x1

    .line 81
    iput-boolean v1, v0, Lr/e;->l:Z

    return-void
.end method

.method public static c(ILs/b$b;Lr/e;Z)V
    .registers 10

    .line 1
    iget v0, p2, Lr/e;->e0:F

    .line 2
    iget-object v1, p2, Lr/e;->I:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    .line 3
    iget-object v2, p2, Lr/e;->K:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    invoke-virtual {v2}, Lr/d;->c()I

    move-result v2

    .line 4
    iget-object v3, p2, Lr/e;->I:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    add-int/2addr v3, v1

    .line 5
    iget-object v4, p2, Lr/e;->K:Lr/d;

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    sub-int v4, v2, v4

    const/high16 v5, 0x3f000000    # 0.5f

    if-ne v1, v2, :cond_27

    move v0, v5

    goto :goto_29

    :cond_27
    move v1, v3

    move v2, v4

    .line 6
    :goto_29
    invoke-virtual {p2}, Lr/e;->r()I

    move-result v3

    sub-int v4, v2, v1

    sub-int/2addr v4, v3

    if-le v1, v2, :cond_35

    sub-int v4, v1, v2

    sub-int/2addr v4, v3

    :cond_35
    if-lez v4, :cond_3b

    int-to-float v4, v4

    mul-float/2addr v0, v4

    add-float/2addr v0, v5

    goto :goto_3d

    :cond_3b
    int-to-float v4, v4

    mul-float/2addr v0, v4

    :goto_3d
    float-to-int v0, v0

    add-int/2addr v0, v1

    add-int v4, v0, v3

    if-le v1, v2, :cond_45

    sub-int v4, v0, v3

    .line 7
    :cond_45
    invoke-virtual {p2, v0, v4}, Lr/e;->G(II)V

    add-int/lit8 p0, p0, 0x1

    .line 8
    invoke-static {p0, p2, p1, p3}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    return-void
.end method

.method public static d(ILr/e;Ls/b$b;Lr/e;Z)V
    .registers 12

    .line 1
    iget v0, p3, Lr/e;->e0:F

    .line 2
    iget-object v1, p3, Lr/e;->I:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    iget-object v2, p3, Lr/e;->I:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    add-int/2addr v2, v1

    .line 3
    iget-object v1, p3, Lr/e;->K:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    iget-object v3, p3, Lr/e;->K:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    sub-int/2addr v1, v3

    if-lt v1, v2, :cond_6b

    .line 4
    invoke-virtual {p3}, Lr/e;->r()I

    move-result v3

    .line 5
    iget v4, p3, Lr/e;->h0:I

    const/16 v5, 0x8

    const/high16 v6, 0x3f000000    # 0.5f

    if-eq v4, v5, :cond_5b

    .line 6
    iget v4, p3, Lr/e;->q:I

    const/4 v5, 0x2

    if-ne v4, v5, :cond_49

    .line 7
    instance-of v3, p1, Lr/f;

    if-eqz v3, :cond_3c

    .line 8
    invoke-virtual {p1}, Lr/e;->r()I

    move-result p1

    goto :goto_42

    .line 9
    :cond_3c
    iget-object p1, p1, Lr/e;->U:Lr/e;

    .line 10
    invoke-virtual {p1}, Lr/e;->r()I

    move-result p1

    .line 11
    :goto_42
    iget v3, p3, Lr/e;->e0:F

    mul-float/2addr v3, v6

    int-to-float p1, p1

    mul-float/2addr v3, p1

    float-to-int v3, v3

    goto :goto_4d

    :cond_49
    if-nez v4, :cond_4d

    sub-int v3, v1, v2

    .line 12
    :cond_4d
    :goto_4d
    iget p1, p3, Lr/e;->t:I

    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 13
    iget p1, p3, Lr/e;->u:I

    if-lez p1, :cond_5b

    .line 14
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    :cond_5b
    sub-int/2addr v1, v2

    sub-int/2addr v1, v3

    int-to-float p1, v1

    mul-float/2addr v0, p1

    add-float/2addr v0, v6

    float-to-int p1, v0

    add-int/2addr v2, p1

    add-int/2addr v3, v2

    .line 15
    invoke-virtual {p3, v2, v3}, Lr/e;->G(II)V

    add-int/lit8 p0, p0, 0x1

    .line 16
    invoke-static {p0, p3, p2, p4}, Ls/i;->b(ILr/e;Ls/b$b;Z)V

    :cond_6b
    return-void
.end method

.method public static e(ILs/b$b;Lr/e;)V
    .registers 9

    .line 1
    iget v0, p2, Lr/e;->f0:F

    .line 2
    iget-object v1, p2, Lr/e;->J:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    .line 3
    iget-object v2, p2, Lr/e;->L:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    invoke-virtual {v2}, Lr/d;->c()I

    move-result v2

    .line 4
    iget-object v3, p2, Lr/e;->J:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    add-int/2addr v3, v1

    .line 5
    iget-object v4, p2, Lr/e;->L:Lr/d;

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    sub-int v4, v2, v4

    const/high16 v5, 0x3f000000    # 0.5f

    if-ne v1, v2, :cond_27

    move v0, v5

    goto :goto_29

    :cond_27
    move v1, v3

    move v2, v4

    .line 6
    :goto_29
    invoke-virtual {p2}, Lr/e;->l()I

    move-result v3

    sub-int v4, v2, v1

    sub-int/2addr v4, v3

    if-le v1, v2, :cond_35

    sub-int v4, v1, v2

    sub-int/2addr v4, v3

    :cond_35
    if-lez v4, :cond_3b

    int-to-float v4, v4

    mul-float/2addr v0, v4

    add-float/2addr v0, v5

    goto :goto_3d

    :cond_3b
    int-to-float v4, v4

    mul-float/2addr v0, v4

    :goto_3d
    float-to-int v0, v0

    add-int v4, v1, v0

    add-int v5, v4, v3

    if-le v1, v2, :cond_48

    sub-int v4, v1, v0

    sub-int v5, v4, v3

    .line 7
    :cond_48
    invoke-virtual {p2, v4, v5}, Lr/e;->H(II)V

    add-int/lit8 p0, p0, 0x1

    .line 8
    invoke-static {p0, p2, p1}, Ls/i;->g(ILr/e;Ls/b$b;)V

    return-void
.end method

.method public static f(ILr/e;Ls/b$b;Lr/e;)V
    .registers 11

    .line 1
    iget v0, p3, Lr/e;->f0:F

    .line 2
    iget-object v1, p3, Lr/e;->J:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    iget-object v2, p3, Lr/e;->J:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    add-int/2addr v2, v1

    .line 3
    iget-object v1, p3, Lr/e;->L:Lr/d;

    iget-object v1, v1, Lr/d;->f:Lr/d;

    invoke-virtual {v1}, Lr/d;->c()I

    move-result v1

    iget-object v3, p3, Lr/e;->L:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    sub-int/2addr v1, v3

    if-lt v1, v2, :cond_6a

    .line 4
    invoke-virtual {p3}, Lr/e;->l()I

    move-result v3

    .line 5
    iget v4, p3, Lr/e;->h0:I

    const/16 v5, 0x8

    const/high16 v6, 0x3f000000    # 0.5f

    if-eq v4, v5, :cond_5a

    .line 6
    iget v4, p3, Lr/e;->r:I

    const/4 v5, 0x2

    if-ne v4, v5, :cond_48

    .line 7
    instance-of v3, p1, Lr/f;

    if-eqz v3, :cond_3c

    .line 8
    invoke-virtual {p1}, Lr/e;->l()I

    move-result p1

    goto :goto_42

    .line 9
    :cond_3c
    iget-object p1, p1, Lr/e;->U:Lr/e;

    .line 10
    invoke-virtual {p1}, Lr/e;->l()I

    move-result p1

    :goto_42
    mul-float v3, v0, v6

    int-to-float p1, p1

    mul-float/2addr v3, p1

    float-to-int v3, v3

    goto :goto_4c

    :cond_48
    if-nez v4, :cond_4c

    sub-int v3, v1, v2

    .line 11
    :cond_4c
    :goto_4c
    iget p1, p3, Lr/e;->w:I

    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 12
    iget p1, p3, Lr/e;->x:I

    if-lez p1, :cond_5a

    .line 13
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    :cond_5a
    sub-int/2addr v1, v2

    sub-int/2addr v1, v3

    int-to-float p1, v1

    mul-float/2addr v0, p1

    add-float/2addr v0, v6

    float-to-int p1, v0

    add-int/2addr v2, p1

    add-int/2addr v3, v2

    .line 14
    invoke-virtual {p3, v2, v3}, Lr/e;->H(II)V

    add-int/lit8 p0, p0, 0x1

    .line 15
    invoke-static {p0, p3, p2}, Ls/i;->g(ILr/e;Ls/b$b;)V

    :cond_6a
    return-void
.end method

.method public static g(ILr/e;Ls/b$b;)V
    .registers 19

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    .line 1
    iget-boolean v2, v0, Lr/e;->m:Z

    if-eqz v2, :cond_9

    return-void

    .line 2
    :cond_9
    sget v2, Ls/i;->c:I

    const/4 v3, 0x1

    add-int/2addr v2, v3

    sput v2, Ls/i;->c:I

    .line 3
    instance-of v2, v0, Lr/f;

    const/4 v4, 0x0

    if-nez v2, :cond_28

    invoke-virtual/range {p1 .. p1}, Lr/e;->z()Z

    move-result v2

    if-eqz v2, :cond_28

    invoke-static/range {p1 .. p1}, Ls/i;->a(Lr/e;)Z

    move-result v2

    if-eqz v2, :cond_28

    .line 4
    new-instance v2, Ls/b$a;

    invoke-direct {v2}, Ls/b$a;-><init>()V

    .line 5
    invoke-static {v0, v1, v2, v4}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 6
    :cond_28
    sget-object v2, Lr/d$a;->e:Lr/d$a;

    invoke-virtual {v0, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 7
    sget-object v5, Lr/d$a;->g:Lr/d$a;

    invoke-virtual {v0, v5}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v5

    .line 8
    invoke-virtual {v2}, Lr/d;->c()I

    move-result v6

    .line 9
    invoke-virtual {v5}, Lr/d;->c()I

    move-result v7

    .line 10
    iget-object v8, v2, Lr/d;->a:Ljava/util/HashSet;

    const/4 v9, 0x0

    const/16 v10, 0x8

    const/4 v11, 0x3

    if-eqz v8, :cond_116

    .line 11
    iget-boolean v2, v2, Lr/d;->c:Z

    if-eqz v2, :cond_116

    .line 12
    invoke-virtual {v8}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_116

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lr/d;

    .line 13
    iget-object v12, v8, Lr/d;->d:Lr/e;

    add-int/lit8 v13, p0, 0x1

    .line 14
    invoke-static {v12}, Ls/i;->a(Lr/e;)Z

    move-result v14

    .line 15
    invoke-virtual {v12}, Lr/e;->z()Z

    move-result v15

    if-eqz v15, :cond_70

    if-eqz v14, :cond_70

    .line 16
    new-instance v15, Ls/b$a;

    invoke-direct {v15}, Ls/b$a;-><init>()V

    .line 17
    invoke-static {v12, v1, v15, v4}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 18
    :cond_70
    invoke-virtual {v12}, Lr/e;->q()I

    move-result v15

    if-ne v15, v11, :cond_c8

    if-eqz v14, :cond_79

    goto :goto_c8

    .line 19
    :cond_79
    invoke-virtual {v12}, Lr/e;->q()I

    move-result v14

    if-ne v14, v11, :cond_113

    iget v14, v12, Lr/e;->x:I

    if-ltz v14, :cond_113

    iget v14, v12, Lr/e;->w:I

    if-ltz v14, :cond_113

    .line 20
    iget v14, v12, Lr/e;->h0:I

    if-eq v14, v10, :cond_95

    .line 21
    iget v14, v12, Lr/e;->r:I

    if-nez v14, :cond_113

    .line 22
    iget v14, v12, Lr/e;->X:F

    cmpl-float v14, v14, v9

    if-nez v14, :cond_113

    .line 23
    :cond_95
    invoke-virtual {v12}, Lr/e;->y()Z

    move-result v14

    if-nez v14, :cond_113

    .line 24
    iget-boolean v14, v12, Lr/e;->F:Z

    if-nez v14, :cond_113

    .line 25
    iget-object v14, v12, Lr/e;->J:Lr/d;

    if-ne v8, v14, :cond_ad

    iget-object v15, v12, Lr/e;->L:Lr/d;

    iget-object v15, v15, Lr/d;->f:Lr/d;

    if-eqz v15, :cond_ad

    .line 26
    iget-boolean v15, v15, Lr/d;->c:Z

    if-nez v15, :cond_b9

    .line 27
    :cond_ad
    iget-object v15, v12, Lr/e;->L:Lr/d;

    if-ne v8, v15, :cond_bb

    iget-object v8, v14, Lr/d;->f:Lr/d;

    if-eqz v8, :cond_bb

    .line 28
    iget-boolean v8, v8, Lr/d;->c:Z

    if-eqz v8, :cond_bb

    :cond_b9
    move v8, v3

    goto :goto_bc

    :cond_bb
    move v8, v4

    :goto_bc
    if-eqz v8, :cond_113

    .line 29
    invoke-virtual {v12}, Lr/e;->y()Z

    move-result v8

    if-nez v8, :cond_113

    .line 30
    invoke-static {v13, v0, v1, v12}, Ls/i;->f(ILr/e;Ls/b$b;Lr/e;)V

    goto :goto_113

    .line 31
    :cond_c8
    :goto_c8
    invoke-virtual {v12}, Lr/e;->z()Z

    move-result v14

    if-eqz v14, :cond_d0

    goto/16 :goto_4c

    .line 32
    :cond_d0
    iget-object v14, v12, Lr/e;->J:Lr/d;

    if-ne v8, v14, :cond_eb

    iget-object v15, v12, Lr/e;->L:Lr/d;

    iget-object v15, v15, Lr/d;->f:Lr/d;

    if-nez v15, :cond_eb

    .line 33
    invoke-virtual {v14}, Lr/d;->d()I

    move-result v8

    add-int/2addr v8, v6

    .line 34
    invoke-virtual {v12}, Lr/e;->l()I

    move-result v14

    add-int/2addr v14, v8

    .line 35
    invoke-virtual {v12, v8, v14}, Lr/e;->H(II)V

    .line 36
    invoke-static {v13, v12, v1}, Ls/i;->g(ILr/e;Ls/b$b;)V

    goto :goto_113

    .line 37
    :cond_eb
    iget-object v15, v12, Lr/e;->L:Lr/d;

    if-ne v8, v15, :cond_106

    iget-object v3, v15, Lr/d;->f:Lr/d;

    if-nez v3, :cond_106

    .line 38
    invoke-virtual {v15}, Lr/d;->d()I

    move-result v3

    sub-int v3, v6, v3

    .line 39
    invoke-virtual {v12}, Lr/e;->l()I

    move-result v8

    sub-int v8, v3, v8

    .line 40
    invoke-virtual {v12, v8, v3}, Lr/e;->H(II)V

    .line 41
    invoke-static {v13, v12, v1}, Ls/i;->g(ILr/e;Ls/b$b;)V

    goto :goto_113

    :cond_106
    if-ne v8, v14, :cond_113

    .line 42
    iget-object v3, v15, Lr/d;->f:Lr/d;

    if-eqz v3, :cond_113

    .line 43
    iget-boolean v3, v3, Lr/d;->c:Z

    if-eqz v3, :cond_113

    .line 44
    invoke-static {v13, v1, v12}, Ls/i;->e(ILs/b$b;Lr/e;)V

    :cond_113
    :goto_113
    const/4 v3, 0x1

    goto/16 :goto_4c

    .line 45
    :cond_116
    instance-of v2, v0, Lr/g;

    if-eqz v2, :cond_11b

    return-void

    .line 46
    :cond_11b
    iget-object v2, v5, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v2, :cond_1f0

    .line 47
    iget-boolean v3, v5, Lr/d;->c:Z

    if-eqz v3, :cond_1f0

    .line 48
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_127
    :goto_127
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1f0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr/d;

    .line 49
    iget-object v5, v3, Lr/d;->d:Lr/e;

    add-int/lit8 v6, p0, 0x1

    .line 50
    invoke-static {v5}, Ls/i;->a(Lr/e;)Z

    move-result v8

    .line 51
    invoke-virtual {v5}, Lr/e;->z()Z

    move-result v12

    if-eqz v12, :cond_14b

    if-eqz v8, :cond_14b

    .line 52
    new-instance v12, Ls/b$a;

    invoke-direct {v12}, Ls/b$a;-><init>()V

    .line 53
    invoke-static {v5, v1, v12, v4}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 54
    :cond_14b
    iget-object v12, v5, Lr/e;->J:Lr/d;

    if-ne v3, v12, :cond_159

    iget-object v13, v5, Lr/e;->L:Lr/d;

    iget-object v13, v13, Lr/d;->f:Lr/d;

    if-eqz v13, :cond_159

    .line 55
    iget-boolean v13, v13, Lr/d;->c:Z

    if-nez v13, :cond_165

    .line 56
    :cond_159
    iget-object v13, v5, Lr/e;->L:Lr/d;

    if-ne v3, v13, :cond_167

    iget-object v12, v12, Lr/d;->f:Lr/d;

    if-eqz v12, :cond_167

    .line 57
    iget-boolean v12, v12, Lr/d;->c:Z

    if-eqz v12, :cond_167

    :cond_165
    const/4 v12, 0x1

    goto :goto_168

    :cond_167
    move v12, v4

    .line 58
    :goto_168
    invoke-virtual {v5}, Lr/e;->q()I

    move-result v13

    if-ne v13, v11, :cond_1a3

    if-eqz v8, :cond_171

    goto :goto_1a3

    .line 59
    :cond_171
    invoke-virtual {v5}, Lr/e;->q()I

    move-result v3

    if-ne v3, v11, :cond_127

    iget v3, v5, Lr/e;->x:I

    if-ltz v3, :cond_127

    iget v3, v5, Lr/e;->w:I

    if-ltz v3, :cond_127

    .line 60
    iget v3, v5, Lr/e;->h0:I

    if-eq v3, v10, :cond_18d

    .line 61
    iget v3, v5, Lr/e;->r:I

    if-nez v3, :cond_127

    .line 62
    iget v3, v5, Lr/e;->X:F

    cmpl-float v3, v3, v9

    if-nez v3, :cond_127

    .line 63
    :cond_18d
    invoke-virtual {v5}, Lr/e;->y()Z

    move-result v3

    if-nez v3, :cond_127

    .line 64
    iget-boolean v3, v5, Lr/e;->F:Z

    if-nez v3, :cond_127

    if-eqz v12, :cond_127

    .line 65
    invoke-virtual {v5}, Lr/e;->y()Z

    move-result v3

    if-nez v3, :cond_127

    .line 66
    invoke-static {v6, v0, v1, v5}, Ls/i;->f(ILr/e;Ls/b$b;Lr/e;)V

    goto :goto_127

    .line 67
    :cond_1a3
    :goto_1a3
    invoke-virtual {v5}, Lr/e;->z()Z

    move-result v8

    if-eqz v8, :cond_1ab

    goto/16 :goto_127

    .line 68
    :cond_1ab
    iget-object v8, v5, Lr/e;->J:Lr/d;

    if-ne v3, v8, :cond_1c7

    iget-object v13, v5, Lr/e;->L:Lr/d;

    iget-object v13, v13, Lr/d;->f:Lr/d;

    if-nez v13, :cond_1c7

    .line 69
    invoke-virtual {v8}, Lr/d;->d()I

    move-result v3

    add-int/2addr v3, v7

    .line 70
    invoke-virtual {v5}, Lr/e;->l()I

    move-result v8

    add-int/2addr v8, v3

    .line 71
    invoke-virtual {v5, v3, v8}, Lr/e;->H(II)V

    .line 72
    invoke-static {v6, v5, v1}, Ls/i;->g(ILr/e;Ls/b$b;)V

    goto/16 :goto_127

    .line 73
    :cond_1c7
    iget-object v13, v5, Lr/e;->L:Lr/d;

    if-ne v3, v13, :cond_1e3

    iget-object v3, v8, Lr/d;->f:Lr/d;

    if-nez v3, :cond_1e3

    .line 74
    invoke-virtual {v13}, Lr/d;->d()I

    move-result v3

    sub-int v3, v7, v3

    .line 75
    invoke-virtual {v5}, Lr/e;->l()I

    move-result v8

    sub-int v8, v3, v8

    .line 76
    invoke-virtual {v5, v8, v3}, Lr/e;->H(II)V

    .line 77
    invoke-static {v6, v5, v1}, Ls/i;->g(ILr/e;Ls/b$b;)V

    goto/16 :goto_127

    :cond_1e3
    if-eqz v12, :cond_127

    .line 78
    invoke-virtual {v5}, Lr/e;->y()Z

    move-result v3

    if-nez v3, :cond_127

    .line 79
    invoke-static {v6, v1, v5}, Ls/i;->e(ILs/b$b;Lr/e;)V

    goto/16 :goto_127

    .line 80
    :cond_1f0
    sget-object v2, Lr/d$a;->h:Lr/d$a;

    invoke-virtual {v0, v2}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v2

    .line 81
    iget-object v3, v2, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v3, :cond_26b

    .line 82
    iget-boolean v3, v2, Lr/d;->c:Z

    if-eqz v3, :cond_26b

    .line 83
    invoke-virtual {v2}, Lr/d;->c()I

    move-result v3

    .line 84
    iget-object v2, v2, Lr/d;->a:Ljava/util/HashSet;

    .line 85
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_208
    :goto_208
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_26b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lr/d;

    .line 86
    iget-object v6, v5, Lr/d;->d:Lr/e;

    const/4 v7, 0x1

    add-int/lit8 v8, p0, 0x1

    .line 87
    invoke-static {v6}, Ls/i;->a(Lr/e;)Z

    move-result v7

    .line 88
    invoke-virtual {v6}, Lr/e;->z()Z

    move-result v9

    if-eqz v9, :cond_22d

    if-eqz v7, :cond_22d

    .line 89
    new-instance v9, Ls/b$a;

    invoke-direct {v9}, Ls/b$a;-><init>()V

    .line 90
    invoke-static {v6, v1, v9, v4}, Lr/f;->Z(Lr/e;Ls/b$b;Ls/b$a;I)Z

    .line 91
    :cond_22d
    invoke-virtual {v6}, Lr/e;->q()I

    move-result v9

    if-ne v9, v11, :cond_235

    if-eqz v7, :cond_208

    .line 92
    :cond_235
    invoke-virtual {v6}, Lr/e;->z()Z

    move-result v7

    if-eqz v7, :cond_23c

    goto :goto_208

    .line 93
    :cond_23c
    iget-object v7, v6, Lr/e;->M:Lr/d;

    if-ne v5, v7, :cond_208

    .line 94
    invoke-virtual {v5}, Lr/d;->d()I

    move-result v5

    add-int/2addr v5, v3

    .line 95
    iget-boolean v7, v6, Lr/e;->D:Z

    if-nez v7, :cond_24b

    const/4 v5, 0x1

    goto :goto_267

    .line 96
    :cond_24b
    iget v7, v6, Lr/e;->b0:I

    sub-int v7, v5, v7

    .line 97
    iget v9, v6, Lr/e;->W:I

    add-int/2addr v9, v7

    .line 98
    iput v7, v6, Lr/e;->a0:I

    .line 99
    iget-object v10, v6, Lr/e;->J:Lr/d;

    invoke-virtual {v10, v7}, Lr/d;->j(I)V

    .line 100
    iget-object v7, v6, Lr/e;->L:Lr/d;

    invoke-virtual {v7, v9}, Lr/d;->j(I)V

    .line 101
    iget-object v7, v6, Lr/e;->M:Lr/d;

    .line 102
    iput v5, v7, Lr/d;->b:I

    const/4 v5, 0x1

    .line 103
    iput-boolean v5, v7, Lr/d;->c:Z

    .line 104
    iput-boolean v5, v6, Lr/e;->k:Z

    .line 105
    :goto_267
    invoke-static {v8, v6, v1}, Ls/i;->g(ILr/e;Ls/b$b;)V

    goto :goto_208

    :cond_26b
    const/4 v5, 0x1

    .line 106
    iput-boolean v5, v0, Lr/e;->m:Z

    return-void
.end method
