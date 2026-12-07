###### Class r.b (r.b)
.class public Lr/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lr/f;Lp/d;Ljava/util/ArrayList;I)V
    .registers 40
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr/f;",
            "Lp/d;",
            "Ljava/util/ArrayList<",
            "Lr/e;",
            ">;I)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v10, p1

    move-object/from16 v11, p2

    const/4 v12, 0x2

    if-nez p3, :cond_12

    .line 1
    iget v1, v0, Lr/f;->z0:I

    .line 2
    iget-object v2, v0, Lr/f;->C0:[Lr/c;

    move v14, v1

    move-object v15, v2

    const/16 v16, 0x0

    goto :goto_1a

    .line 3
    :cond_12
    iget v1, v0, Lr/f;->A0:I

    .line 4
    iget-object v2, v0, Lr/f;->B0:[Lr/c;

    move v14, v1

    move-object v15, v2

    move/from16 v16, v12

    :goto_1a
    const/4 v9, 0x0

    :goto_1b
    if-ge v9, v14, :cond_770

    .line 5
    aget-object v1, v15, v9

    .line 6
    iget-boolean v2, v1, Lr/c;->t:Z

    const/16 v17, 0x0

    const/4 v3, 0x3

    const/16 v8, 0x8

    const/4 v5, 0x1

    if-nez v2, :cond_18d

    .line 7
    iget v2, v1, Lr/c;->o:I

    mul-int/2addr v2, v12

    .line 8
    iget-object v6, v1, Lr/c;->a:Lr/e;

    move-object v7, v6

    const/16 v18, 0x0

    :goto_31
    if-nez v18, :cond_149

    .line 9
    iget v13, v1, Lr/c;->i:I

    add-int/2addr v13, v5

    iput v13, v1, Lr/c;->i:I

    .line 10
    iget-object v13, v6, Lr/e;->n0:[Lr/e;

    iget v4, v1, Lr/c;->o:I

    aput-object v17, v13, v4

    .line 11
    iget-object v13, v6, Lr/e;->m0:[Lr/e;

    aput-object v17, v13, v4

    .line 12
    iget v13, v6, Lr/e;->h0:I

    if-eq v13, v8, :cond_115

    .line 13
    iget v13, v1, Lr/c;->l:I

    add-int/2addr v13, v5

    iput v13, v1, Lr/c;->l:I

    .line 14
    invoke-virtual {v6, v4}, Lr/e;->k(I)I

    move-result v4

    if-eq v4, v3, :cond_67

    .line 15
    iget v4, v1, Lr/c;->m:I

    iget v13, v1, Lr/c;->o:I

    if-nez v13, :cond_5c

    .line 16
    invoke-virtual {v6}, Lr/e;->r()I

    move-result v13

    goto :goto_64

    :cond_5c
    if-ne v13, v5, :cond_63

    .line 17
    invoke-virtual {v6}, Lr/e;->l()I

    move-result v13

    goto :goto_64

    :cond_63
    const/4 v13, 0x0

    :goto_64
    add-int/2addr v4, v13

    .line 18
    iput v4, v1, Lr/c;->m:I

    .line 19
    :cond_67
    iget v4, v1, Lr/c;->m:I

    iget-object v13, v6, Lr/e;->Q:[Lr/d;

    aget-object v13, v13, v2

    invoke-virtual {v13}, Lr/d;->d()I

    move-result v13

    add-int/2addr v13, v4

    iput v13, v1, Lr/c;->m:I

    .line 20
    iget-object v4, v6, Lr/e;->Q:[Lr/d;

    add-int/lit8 v21, v2, 0x1

    aget-object v4, v4, v21

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    add-int/2addr v4, v13

    iput v4, v1, Lr/c;->m:I

    .line 21
    iget v4, v1, Lr/c;->n:I

    iget-object v13, v6, Lr/e;->Q:[Lr/d;

    aget-object v13, v13, v2

    invoke-virtual {v13}, Lr/d;->d()I

    move-result v13

    add-int/2addr v13, v4

    iput v13, v1, Lr/c;->n:I

    .line 22
    iget-object v4, v6, Lr/e;->Q:[Lr/d;

    aget-object v4, v4, v21

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    add-int/2addr v4, v13

    iput v4, v1, Lr/c;->n:I

    .line 23
    iget-object v4, v1, Lr/c;->b:Lr/e;

    if-nez v4, :cond_9f

    .line 24
    iput-object v6, v1, Lr/c;->b:Lr/e;

    .line 25
    :cond_9f
    iput-object v6, v1, Lr/c;->d:Lr/e;

    .line 26
    iget-object v4, v6, Lr/e;->T:[I

    iget v13, v1, Lr/c;->o:I

    aget v8, v4, v13

    if-ne v8, v3, :cond_115

    .line 27
    iget-object v8, v6, Lr/e;->s:[I

    aget v22, v8, v13

    if-eqz v22, :cond_b7

    aget v5, v8, v13

    if-eq v5, v3, :cond_b7

    aget v5, v8, v13

    if-ne v5, v12, :cond_115

    .line 28
    :cond_b7
    iget v5, v1, Lr/c;->j:I

    const/16 v22, 0x1

    add-int/lit8 v5, v5, 0x1

    iput v5, v1, Lr/c;->j:I

    .line 29
    iget-object v5, v6, Lr/e;->l0:[F

    aget v23, v5, v13

    const/16 v20, 0x0

    cmpl-float v24, v23, v20

    if-lez v24, :cond_d0

    .line 30
    iget v12, v1, Lr/c;->k:F

    aget v5, v5, v13

    add-float/2addr v12, v5

    iput v12, v1, Lr/c;->k:F

    .line 31
    :cond_d0
    iget v5, v6, Lr/e;->h0:I

    const/16 v12, 0x8

    if-eq v5, v12, :cond_e4

    .line 32
    aget v4, v4, v13

    if-ne v4, v3, :cond_e4

    aget v4, v8, v13

    if-eqz v4, :cond_e2

    aget v4, v8, v13

    if-ne v4, v3, :cond_e4

    :cond_e2
    const/4 v4, 0x1

    goto :goto_e5

    :cond_e4
    const/4 v4, 0x0

    :goto_e5
    if-eqz v4, :cond_103

    const/4 v4, 0x0

    cmpg-float v5, v23, v4

    if-gez v5, :cond_f0

    const/4 v4, 0x1

    .line 33
    iput-boolean v4, v1, Lr/c;->q:Z

    goto :goto_f3

    :cond_f0
    const/4 v4, 0x1

    .line 34
    iput-boolean v4, v1, Lr/c;->r:Z

    .line 35
    :goto_f3
    iget-object v4, v1, Lr/c;->h:Ljava/util/ArrayList;

    if-nez v4, :cond_fe

    .line 36
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iput-object v4, v1, Lr/c;->h:Ljava/util/ArrayList;

    .line 37
    :cond_fe
    iget-object v4, v1, Lr/c;->h:Ljava/util/ArrayList;

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    :cond_103
    iget-object v4, v1, Lr/c;->f:Lr/e;

    if-nez v4, :cond_109

    .line 39
    iput-object v6, v1, Lr/c;->f:Lr/e;

    .line 40
    :cond_109
    iget-object v4, v1, Lr/c;->g:Lr/e;

    if-eqz v4, :cond_113

    .line 41
    iget-object v4, v4, Lr/e;->m0:[Lr/e;

    iget v5, v1, Lr/c;->o:I

    aput-object v6, v4, v5

    .line 42
    :cond_113
    iput-object v6, v1, Lr/c;->g:Lr/e;

    :cond_115
    if-eq v7, v6, :cond_11d

    .line 43
    iget-object v4, v7, Lr/e;->n0:[Lr/e;

    iget v5, v1, Lr/c;->o:I

    aput-object v6, v4, v5

    .line 44
    :cond_11d
    iget-object v4, v6, Lr/e;->Q:[Lr/d;

    add-int/lit8 v5, v2, 0x1

    aget-object v4, v4, v5

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_139

    .line 45
    iget-object v4, v4, Lr/d;->d:Lr/e;

    .line 46
    iget-object v5, v4, Lr/e;->Q:[Lr/d;

    aget-object v7, v5, v2

    iget-object v7, v7, Lr/d;->f:Lr/d;

    if-eqz v7, :cond_139

    aget-object v5, v5, v2

    iget-object v5, v5, Lr/d;->f:Lr/d;

    iget-object v5, v5, Lr/d;->d:Lr/e;

    if-eq v5, v6, :cond_13b

    :cond_139
    move-object/from16 v4, v17

    :cond_13b
    if-eqz v4, :cond_13e

    goto :goto_141

    :cond_13e
    move-object v4, v6

    const/16 v18, 0x1

    :goto_141
    move-object v7, v6

    const/4 v5, 0x1

    const/16 v8, 0x8

    const/4 v12, 0x2

    move-object v6, v4

    goto/16 :goto_31

    .line 47
    :cond_149
    iget-object v4, v1, Lr/c;->b:Lr/e;

    if-eqz v4, :cond_15a

    .line 48
    iget v5, v1, Lr/c;->m:I

    iget-object v4, v4, Lr/e;->Q:[Lr/d;

    aget-object v4, v4, v2

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    sub-int/2addr v5, v4

    iput v5, v1, Lr/c;->m:I

    .line 49
    :cond_15a
    iget-object v4, v1, Lr/c;->d:Lr/e;

    if-eqz v4, :cond_16d

    .line 50
    iget v5, v1, Lr/c;->m:I

    iget-object v4, v4, Lr/e;->Q:[Lr/d;

    add-int/lit8 v2, v2, 0x1

    aget-object v2, v4, v2

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    sub-int/2addr v5, v2

    iput v5, v1, Lr/c;->m:I

    .line 51
    :cond_16d
    iput-object v6, v1, Lr/c;->c:Lr/e;

    .line 52
    iget v2, v1, Lr/c;->o:I

    if-nez v2, :cond_17a

    iget-boolean v2, v1, Lr/c;->p:Z

    if-eqz v2, :cond_17a

    .line 53
    iput-object v6, v1, Lr/c;->e:Lr/e;

    goto :goto_17e

    .line 54
    :cond_17a
    iget-object v2, v1, Lr/c;->a:Lr/e;

    iput-object v2, v1, Lr/c;->e:Lr/e;

    .line 55
    :goto_17e
    iget-boolean v2, v1, Lr/c;->r:Z

    if-eqz v2, :cond_188

    iget-boolean v2, v1, Lr/c;->q:Z

    if-eqz v2, :cond_188

    const/4 v2, 0x1

    goto :goto_189

    :cond_188
    const/4 v2, 0x0

    :goto_189
    iput-boolean v2, v1, Lr/c;->s:Z

    const/4 v2, 0x1

    goto :goto_18e

    :cond_18d
    move v2, v5

    .line 56
    :goto_18e
    iput-boolean v2, v1, Lr/c;->t:Z

    if-eqz v11, :cond_1a6

    .line 57
    iget-object v2, v1, Lr/c;->a:Lr/e;

    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_19b

    goto :goto_1a6

    :cond_19b
    move/from16 v18, v9

    move-object v12, v10

    move/from16 v29, v14

    move-object/from16 v31, v15

    const/16 v19, 0x0

    goto/16 :goto_762

    .line 58
    :cond_1a6
    :goto_1a6
    iget-object v12, v1, Lr/c;->a:Lr/e;

    .line 59
    iget-object v13, v1, Lr/c;->c:Lr/e;

    .line 60
    iget-object v8, v1, Lr/c;->b:Lr/e;

    .line 61
    iget-object v7, v1, Lr/c;->d:Lr/e;

    .line 62
    iget-object v2, v1, Lr/c;->e:Lr/e;

    .line 63
    iget v4, v1, Lr/c;->k:F

    .line 64
    iget-object v5, v0, Lr/e;->T:[I

    aget v5, v5, p3

    const/4 v6, 0x2

    if-ne v5, v6, :cond_1bb

    const/4 v5, 0x1

    goto :goto_1bc

    :cond_1bb
    const/4 v5, 0x0

    :goto_1bc
    if-nez p3, :cond_1d6

    .line 65
    iget v3, v2, Lr/e;->j0:I

    const/4 v6, 0x1

    if-nez v3, :cond_1c6

    const/16 v22, 0x1

    goto :goto_1c8

    :cond_1c6
    const/16 v22, 0x0

    :goto_1c8
    if-ne v3, v6, :cond_1ce

    move/from16 v23, v6

    const/4 v6, 0x2

    goto :goto_1d1

    :cond_1ce
    const/4 v6, 0x2

    const/16 v23, 0x0

    :goto_1d1
    move/from16 v24, v22

    if-ne v3, v6, :cond_1ed

    goto :goto_1eb

    .line 66
    :cond_1d6
    iget v3, v2, Lr/e;->k0:I

    const/4 v6, 0x1

    if-nez v3, :cond_1de

    const/16 v24, 0x1

    goto :goto_1e0

    :cond_1de
    const/16 v24, 0x0

    :goto_1e0
    if-ne v3, v6, :cond_1e6

    const/4 v6, 0x2

    const/16 v23, 0x1

    goto :goto_1e9

    :cond_1e6
    const/4 v6, 0x2

    const/16 v23, 0x0

    :goto_1e9
    if-ne v3, v6, :cond_1ed

    :goto_1eb
    const/4 v3, 0x1

    goto :goto_1ee

    :cond_1ed
    const/4 v3, 0x0

    :goto_1ee
    move/from16 v26, v4

    move-object v6, v12

    const/16 v25, 0x0

    :goto_1f3
    if-nez v25, :cond_2d6

    .line 67
    iget-object v4, v6, Lr/e;->Q:[Lr/d;

    aget-object v4, v4, v16

    if-eqz v3, :cond_1fe

    const/16 v28, 0x1

    goto :goto_200

    :cond_1fe
    const/16 v28, 0x4

    .line 68
    :goto_200
    invoke-virtual {v4}, Lr/d;->d()I

    move-result v29

    move/from16 v30, v9

    .line 69
    iget-object v9, v6, Lr/e;->T:[I

    aget v9, v9, p3

    const/4 v11, 0x3

    if-ne v9, v11, :cond_215

    iget-object v9, v6, Lr/e;->s:[I

    aget v9, v9, p3

    if-nez v9, :cond_215

    const/4 v9, 0x1

    goto :goto_216

    :cond_215
    const/4 v9, 0x0

    .line 70
    :goto_216
    iget-object v11, v4, Lr/d;->f:Lr/d;

    if-eqz v11, :cond_222

    if-eq v6, v12, :cond_222

    .line 71
    invoke-virtual {v11}, Lr/d;->d()I

    move-result v11

    add-int v29, v11, v29

    :cond_222
    move/from16 v11, v29

    if-eqz v3, :cond_22f

    if-eq v6, v12, :cond_22f

    if-eq v6, v8, :cond_22f

    move/from16 v29, v14

    const/16 v28, 0x8

    goto :goto_231

    :cond_22f
    move/from16 v29, v14

    .line 72
    :goto_231
    iget-object v14, v4, Lr/d;->f:Lr/d;

    if-eqz v14, :cond_26f

    if-ne v6, v8, :cond_244

    move-object/from16 v31, v15

    .line 73
    iget-object v15, v4, Lr/d;->i:Lp/h;

    iget-object v14, v14, Lr/d;->i:Lp/h;

    move-object/from16 v32, v2

    const/4 v2, 0x6

    invoke-virtual {v10, v15, v14, v11, v2}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_251

    :cond_244
    move-object/from16 v32, v2

    move-object/from16 v31, v15

    .line 74
    iget-object v2, v4, Lr/d;->i:Lp/h;

    iget-object v14, v14, Lr/d;->i:Lp/h;

    const/16 v15, 0x8

    invoke-virtual {v10, v2, v14, v11, v15}, Lp/d;->f(Lp/h;Lp/h;II)V

    :goto_251
    if-eqz v9, :cond_257

    if-nez v3, :cond_257

    const/16 v28, 0x5

    :cond_257
    if-ne v6, v8, :cond_263

    if-eqz v3, :cond_263

    .line 75
    iget-object v2, v6, Lr/e;->S:[Z

    aget-boolean v2, v2, p3

    if-eqz v2, :cond_263

    const/4 v2, 0x5

    goto :goto_265

    :cond_263
    move/from16 v2, v28

    .line 76
    :goto_265
    iget-object v9, v4, Lr/d;->i:Lp/h;

    iget-object v4, v4, Lr/d;->f:Lr/d;

    iget-object v4, v4, Lr/d;->i:Lp/h;

    invoke-virtual {v10, v9, v4, v11, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_273

    :cond_26f
    move-object/from16 v32, v2

    move-object/from16 v31, v15

    :goto_273
    if-eqz v5, :cond_2a6

    .line 77
    iget v2, v6, Lr/e;->h0:I

    const/16 v4, 0x8

    if-eq v2, v4, :cond_294

    .line 78
    iget-object v2, v6, Lr/e;->T:[I

    aget v2, v2, p3

    const/4 v4, 0x3

    if-ne v2, v4, :cond_294

    .line 79
    iget-object v2, v6, Lr/e;->Q:[Lr/d;

    add-int/lit8 v4, v16, 0x1

    aget-object v4, v2, v4

    iget-object v4, v4, Lr/d;->i:Lp/h;

    aget-object v2, v2, v16

    iget-object v2, v2, Lr/d;->i:Lp/h;

    const/4 v9, 0x5

    const/4 v11, 0x0

    invoke-virtual {v10, v4, v2, v11, v9}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_295

    :cond_294
    const/4 v11, 0x0

    .line 80
    :goto_295
    iget-object v2, v6, Lr/e;->Q:[Lr/d;

    aget-object v2, v2, v16

    iget-object v2, v2, Lr/d;->i:Lp/h;

    iget-object v4, v0, Lr/e;->Q:[Lr/d;

    aget-object v4, v4, v16

    iget-object v4, v4, Lr/d;->i:Lp/h;

    const/16 v9, 0x8

    invoke-virtual {v10, v2, v4, v11, v9}, Lp/d;->f(Lp/h;Lp/h;II)V

    .line 81
    :cond_2a6
    iget-object v2, v6, Lr/e;->Q:[Lr/d;

    add-int/lit8 v4, v16, 0x1

    aget-object v2, v2, v4

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_2c2

    .line 82
    iget-object v2, v2, Lr/d;->d:Lr/e;

    .line 83
    iget-object v4, v2, Lr/e;->Q:[Lr/d;

    aget-object v9, v4, v16

    iget-object v9, v9, Lr/d;->f:Lr/d;

    if-eqz v9, :cond_2c2

    aget-object v4, v4, v16

    iget-object v4, v4, Lr/d;->f:Lr/d;

    iget-object v4, v4, Lr/d;->d:Lr/e;

    if-eq v4, v6, :cond_2c4

    :cond_2c2
    move-object/from16 v2, v17

    :cond_2c4
    if-eqz v2, :cond_2c8

    move-object v6, v2

    goto :goto_2ca

    :cond_2c8
    const/16 v25, 0x1

    :goto_2ca
    move-object/from16 v11, p2

    move/from16 v14, v29

    move/from16 v9, v30

    move-object/from16 v15, v31

    move-object/from16 v2, v32

    goto/16 :goto_1f3

    :cond_2d6
    move-object/from16 v32, v2

    move/from16 v30, v9

    move/from16 v29, v14

    move-object/from16 v31, v15

    if-eqz v7, :cond_340

    .line 84
    iget-object v2, v13, Lr/e;->Q:[Lr/d;

    add-int/lit8 v4, v16, 0x1

    aget-object v2, v2, v4

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_340

    .line 85
    iget-object v2, v7, Lr/e;->Q:[Lr/d;

    aget-object v2, v2, v4

    .line 86
    iget-object v6, v7, Lr/e;->T:[I

    aget v6, v6, p3

    const/4 v9, 0x3

    if-ne v6, v9, :cond_2fd

    iget-object v6, v7, Lr/e;->s:[I

    aget v6, v6, p3

    if-nez v6, :cond_2fd

    const/4 v6, 0x1

    goto :goto_2fe

    :cond_2fd
    const/4 v6, 0x0

    :goto_2fe
    if-eqz v6, :cond_316

    if-nez v3, :cond_316

    .line 87
    iget-object v6, v2, Lr/d;->f:Lr/d;

    iget-object v9, v6, Lr/d;->d:Lr/e;

    if-ne v9, v0, :cond_316

    .line 88
    iget-object v9, v2, Lr/d;->i:Lp/h;

    iget-object v6, v6, Lr/d;->i:Lp/h;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v11

    neg-int v11, v11

    const/4 v14, 0x5

    invoke-virtual {v10, v9, v6, v11, v14}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_32c

    :cond_316
    const/4 v14, 0x5

    if-eqz v3, :cond_32c

    .line 89
    iget-object v6, v2, Lr/d;->f:Lr/d;

    iget-object v9, v6, Lr/d;->d:Lr/e;

    if-ne v9, v0, :cond_32c

    .line 90
    iget-object v9, v2, Lr/d;->i:Lp/h;

    iget-object v6, v6, Lr/d;->i:Lp/h;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v11

    neg-int v11, v11

    const/4 v15, 0x4

    invoke-virtual {v10, v9, v6, v11, v15}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    .line 91
    :cond_32c
    :goto_32c
    iget-object v6, v2, Lr/d;->i:Lp/h;

    iget-object v9, v13, Lr/e;->Q:[Lr/d;

    aget-object v4, v9, v4

    iget-object v4, v4, Lr/d;->f:Lr/d;

    iget-object v4, v4, Lr/d;->i:Lp/h;

    .line 92
    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    neg-int v2, v2

    const/4 v9, 0x6

    .line 93
    invoke-virtual {v10, v6, v4, v2, v9}, Lp/d;->g(Lp/h;Lp/h;II)V

    goto :goto_341

    :cond_340
    const/4 v14, 0x5

    :goto_341
    if-eqz v5, :cond_35c

    .line 94
    iget-object v2, v0, Lr/e;->Q:[Lr/d;

    add-int/lit8 v4, v16, 0x1

    aget-object v2, v2, v4

    iget-object v2, v2, Lr/d;->i:Lp/h;

    iget-object v5, v13, Lr/e;->Q:[Lr/d;

    aget-object v6, v5, v4

    iget-object v6, v6, Lr/d;->i:Lp/h;

    aget-object v4, v5, v4

    .line 95
    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    const/16 v5, 0x8

    .line 96
    invoke-virtual {v10, v2, v6, v4, v5}, Lp/d;->f(Lp/h;Lp/h;II)V

    .line 97
    :cond_35c
    iget-object v2, v1, Lr/c;->h:Ljava/util/ArrayList;

    if-eqz v2, :cond_48a

    .line 98
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v5, 0x1

    if-le v4, v5, :cond_48a

    .line 99
    iget-boolean v6, v1, Lr/c;->q:Z

    if-eqz v6, :cond_373

    iget-boolean v6, v1, Lr/c;->s:Z

    if-nez v6, :cond_373

    .line 100
    iget v6, v1, Lr/c;->j:I

    int-to-float v6, v6

    goto :goto_375

    :cond_373
    move/from16 v6, v26

    :goto_375
    move-object/from16 v15, v17

    const/4 v9, 0x0

    const/4 v11, 0x0

    :goto_379
    if-ge v11, v4, :cond_48a

    .line 101
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v5, v18

    check-cast v5, Lr/e;

    .line 102
    iget-object v14, v5, Lr/e;->l0:[F

    aget v14, v14, p3

    const/16 v18, 0x0

    cmpg-float v25, v14, v18

    if-gez v25, :cond_3b0

    .line 103
    iget-boolean v14, v1, Lr/c;->s:Z

    if-eqz v14, :cond_3a8

    .line 104
    iget-object v0, v5, Lr/e;->Q:[Lr/d;

    add-int/lit8 v5, v16, 0x1

    aget-object v5, v0, v5

    iget-object v5, v5, Lr/d;->i:Lp/h;

    aget-object v0, v0, v16

    iget-object v0, v0, Lr/d;->i:Lp/h;

    move-object/from16 v18, v2

    const/4 v2, 0x0

    const/4 v14, 0x4

    invoke-virtual {v10, v5, v0, v2, v14}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    move/from16 v25, v14

    move v14, v2

    goto :goto_3cb

    :cond_3a8
    move-object/from16 v18, v2

    const/4 v2, 0x0

    const/high16 v14, 0x3f800000    # 1.0f

    const/16 v25, 0x4

    goto :goto_3b5

    :cond_3b0
    move-object/from16 v18, v2

    const/16 v25, 0x4

    const/4 v2, 0x0

    :goto_3b5
    cmpl-float v26, v14, v2

    if-nez v26, :cond_3d7

    .line 105
    iget-object v0, v5, Lr/e;->Q:[Lr/d;

    add-int/lit8 v2, v16, 0x1

    aget-object v2, v0, v2

    iget-object v2, v2, Lr/d;->i:Lp/h;

    aget-object v0, v0, v16

    iget-object v0, v0, Lr/d;->i:Lp/h;

    const/16 v5, 0x8

    const/4 v14, 0x0

    invoke-virtual {v10, v2, v0, v14, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :goto_3cb
    move-object/from16 v34, v1

    move/from16 v33, v4

    move/from16 v26, v6

    move/from16 v19, v14

    const/16 v20, 0x0

    goto/16 :goto_47a

    :cond_3d7
    const/16 v19, 0x0

    if-eqz v15, :cond_46d

    .line 106
    iget-object v2, v15, Lr/e;->Q:[Lr/d;

    aget-object v15, v2, v16

    iget-object v15, v15, Lr/d;->i:Lp/h;

    add-int/lit8 v27, v16, 0x1

    .line 107
    aget-object v2, v2, v27

    iget-object v2, v2, Lr/d;->i:Lp/h;

    .line 108
    iget-object v0, v5, Lr/e;->Q:[Lr/d;

    move/from16 v33, v4

    aget-object v4, v0, v16

    iget-object v4, v4, Lr/d;->i:Lp/h;

    .line 109
    aget-object v0, v0, v27

    iget-object v0, v0, Lr/d;->i:Lp/h;

    move-object/from16 v27, v5

    .line 110
    invoke-virtual/range {p1 .. p1}, Lp/d;->m()Lp/b;

    move-result-object v5

    move-object/from16 v34, v1

    const/4 v1, 0x0

    .line 111
    iput v1, v5, Lp/b;->b:F

    cmpl-float v20, v6, v1

    const/high16 v1, -0x40800000    # -1.0f

    if-eqz v20, :cond_44e

    cmpl-float v20, v9, v14

    if-nez v20, :cond_409

    goto :goto_44e

    :cond_409
    const/16 v20, 0x0

    cmpl-float v35, v9, v20

    if-nez v35, :cond_41c

    .line 112
    iget-object v0, v5, Lp/b;->d:Lp/b$a;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-interface {v0, v15, v4}, Lp/b$a;->d(Lp/h;F)V

    .line 113
    iget-object v0, v5, Lp/b;->d:Lp/b$a;

    invoke-interface {v0, v2, v1}, Lp/b$a;->d(Lp/h;F)V

    goto :goto_42c

    :cond_41c
    const/high16 v1, 0x3f800000    # 1.0f

    if-nez v26, :cond_42f

    .line 114
    iget-object v2, v5, Lp/b;->d:Lp/b$a;

    invoke-interface {v2, v4, v1}, Lp/b$a;->d(Lp/h;F)V

    .line 115
    iget-object v1, v5, Lp/b;->d:Lp/b$a;

    const/high16 v2, -0x40800000    # -1.0f

    invoke-interface {v1, v0, v2}, Lp/b$a;->d(Lp/h;F)V

    :goto_42c
    move/from16 v26, v6

    goto :goto_469

    :cond_42f
    div-float/2addr v9, v6

    div-float v26, v14, v6

    div-float v9, v9, v26

    move/from16 v26, v6

    .line 116
    iget-object v6, v5, Lp/b;->d:Lp/b$a;

    invoke-interface {v6, v15, v1}, Lp/b$a;->d(Lp/h;F)V

    .line 117
    iget-object v1, v5, Lp/b;->d:Lp/b$a;

    const/high16 v6, -0x40800000    # -1.0f

    invoke-interface {v1, v2, v6}, Lp/b$a;->d(Lp/h;F)V

    .line 118
    iget-object v1, v5, Lp/b;->d:Lp/b$a;

    invoke-interface {v1, v0, v9}, Lp/b$a;->d(Lp/h;F)V

    .line 119
    iget-object v0, v5, Lp/b;->d:Lp/b$a;

    neg-float v1, v9

    invoke-interface {v0, v4, v1}, Lp/b$a;->d(Lp/h;F)V

    goto :goto_469

    :cond_44e
    :goto_44e
    move/from16 v26, v6

    const/16 v20, 0x0

    move v6, v1

    const/high16 v1, 0x3f800000    # 1.0f

    .line 120
    iget-object v9, v5, Lp/b;->d:Lp/b$a;

    invoke-interface {v9, v15, v1}, Lp/b$a;->d(Lp/h;F)V

    .line 121
    iget-object v9, v5, Lp/b;->d:Lp/b$a;

    invoke-interface {v9, v2, v6}, Lp/b$a;->d(Lp/h;F)V

    .line 122
    iget-object v2, v5, Lp/b;->d:Lp/b$a;

    invoke-interface {v2, v0, v1}, Lp/b$a;->d(Lp/h;F)V

    .line 123
    iget-object v0, v5, Lp/b;->d:Lp/b$a;

    invoke-interface {v0, v4, v6}, Lp/b$a;->d(Lp/h;F)V

    .line 124
    :goto_469
    invoke-virtual {v10, v5}, Lp/d;->c(Lp/b;)V

    goto :goto_477

    :cond_46d
    move-object/from16 v34, v1

    move/from16 v33, v4

    move-object/from16 v27, v5

    move/from16 v26, v6

    const/16 v20, 0x0

    :goto_477
    move v9, v14

    move-object/from16 v15, v27

    :goto_47a
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v2, v18

    move/from16 v6, v26

    move/from16 v4, v33

    move-object/from16 v1, v34

    const/4 v5, 0x1

    const/4 v14, 0x5

    move-object/from16 v0, p0

    goto/16 :goto_379

    :cond_48a
    move-object/from16 v34, v1

    const/16 v19, 0x0

    const/16 v25, 0x4

    if-eqz v8, :cond_4f2

    if-eq v8, v7, :cond_496

    if-eqz v3, :cond_4f2

    .line 125
    :cond_496
    iget-object v0, v12, Lr/e;->Q:[Lr/d;

    aget-object v0, v0, v16

    .line 126
    iget-object v1, v13, Lr/e;->Q:[Lr/d;

    add-int/lit8 v2, v16, 0x1

    aget-object v1, v1, v2

    .line 127
    iget-object v0, v0, Lr/d;->f:Lr/d;

    if-eqz v0, :cond_4a8

    iget-object v0, v0, Lr/d;->i:Lp/h;

    move-object v3, v0

    goto :goto_4aa

    :cond_4a8
    move-object/from16 v3, v17

    .line 128
    :goto_4aa
    iget-object v0, v1, Lr/d;->f:Lr/d;

    if-eqz v0, :cond_4b2

    iget-object v0, v0, Lr/d;->i:Lp/h;

    move-object v6, v0

    goto :goto_4b4

    :cond_4b2
    move-object/from16 v6, v17

    .line 129
    :goto_4b4
    iget-object v0, v8, Lr/e;->Q:[Lr/d;

    aget-object v0, v0, v16

    if-eqz v7, :cond_4be

    .line 130
    iget-object v1, v7, Lr/e;->Q:[Lr/d;

    aget-object v1, v1, v2

    :cond_4be
    if-eqz v3, :cond_4ea

    if-eqz v6, :cond_4ea

    if-nez p3, :cond_4c9

    move-object/from16 v2, v32

    .line 131
    iget v2, v2, Lr/e;->e0:F

    goto :goto_4cd

    :cond_4c9
    move-object/from16 v2, v32

    .line 132
    iget v2, v2, Lr/e;->f0:F

    :goto_4cd
    move v5, v2

    .line 133
    invoke-virtual {v0}, Lr/d;->d()I

    move-result v4

    .line 134
    invoke-virtual {v1}, Lr/d;->d()I

    move-result v9

    .line 135
    iget-object v2, v0, Lr/d;->i:Lp/h;

    iget-object v0, v1, Lr/d;->i:Lp/h;

    const/4 v11, 0x7

    move-object/from16 v1, p1

    const/4 v14, 0x2

    move-object v15, v7

    move-object v7, v0

    move-object v0, v8

    move v8, v9

    move/from16 v18, v30

    move v9, v11

    invoke-virtual/range {v1 .. v9}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    goto/16 :goto_5e7

    :cond_4ea
    move-object v15, v7

    move-object v0, v8

    move/from16 v18, v30

    const/4 v14, 0x2

    move-object v12, v10

    goto/16 :goto_702

    :cond_4f2
    move-object v15, v7

    move-object v0, v8

    move/from16 v18, v30

    const/4 v14, 0x2

    if-eqz v24, :cond_5eb

    if-eqz v0, :cond_5eb

    move-object/from16 v1, v34

    .line 136
    iget v2, v1, Lr/c;->j:I

    if-lez v2, :cond_508

    iget v1, v1, Lr/c;->i:I

    if-ne v1, v2, :cond_508

    const/16 v22, 0x1

    goto :goto_50a

    :cond_508
    move/from16 v22, v19

    :goto_50a
    move-object v9, v0

    move-object v11, v9

    :goto_50c
    if-eqz v11, :cond_5e7

    .line 137
    iget-object v1, v11, Lr/e;->n0:[Lr/e;

    aget-object v1, v1, p3

    move-object v8, v1

    :goto_513
    if-eqz v8, :cond_520

    .line 138
    iget v1, v8, Lr/e;->h0:I

    const/16 v7, 0x8

    if-ne v1, v7, :cond_522

    .line 139
    iget-object v1, v8, Lr/e;->n0:[Lr/e;

    aget-object v8, v1, p3

    goto :goto_513

    :cond_520
    const/16 v7, 0x8

    :cond_522
    if-nez v8, :cond_52d

    if-ne v11, v15, :cond_527

    goto :goto_52d

    :cond_527
    move v10, v7

    move-object v14, v8

    move-object/from16 v20, v9

    goto/16 :goto_5d9

    .line 140
    :cond_52d
    :goto_52d
    iget-object v1, v11, Lr/e;->Q:[Lr/d;

    aget-object v1, v1, v16

    .line 141
    iget-object v2, v1, Lr/d;->i:Lp/h;

    .line 142
    iget-object v3, v1, Lr/d;->f:Lr/d;

    if-eqz v3, :cond_53a

    iget-object v3, v3, Lr/d;->i:Lp/h;

    goto :goto_53c

    :cond_53a
    move-object/from16 v3, v17

    :goto_53c
    if-eq v9, v11, :cond_547

    .line 143
    iget-object v3, v9, Lr/e;->Q:[Lr/d;

    add-int/lit8 v4, v16, 0x1

    aget-object v3, v3, v4

    iget-object v3, v3, Lr/d;->i:Lp/h;

    goto :goto_55a

    :cond_547
    if-ne v11, v0, :cond_55a

    .line 144
    iget-object v3, v12, Lr/e;->Q:[Lr/d;

    aget-object v4, v3, v16

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_558

    aget-object v3, v3, v16

    iget-object v3, v3, Lr/d;->f:Lr/d;

    iget-object v3, v3, Lr/d;->i:Lp/h;

    goto :goto_55a

    :cond_558
    move-object/from16 v3, v17

    .line 145
    :cond_55a
    :goto_55a
    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    .line 146
    iget-object v4, v11, Lr/e;->Q:[Lr/d;

    add-int/lit8 v5, v16, 0x1

    aget-object v4, v4, v5

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    if-eqz v8, :cond_571

    .line 147
    iget-object v6, v8, Lr/e;->Q:[Lr/d;

    aget-object v6, v6, v16

    .line 148
    iget-object v7, v6, Lr/d;->i:Lp/h;

    goto :goto_57e

    .line 149
    :cond_571
    iget-object v6, v13, Lr/e;->Q:[Lr/d;

    aget-object v6, v6, v5

    iget-object v6, v6, Lr/d;->f:Lr/d;

    if-eqz v6, :cond_57c

    .line 150
    iget-object v7, v6, Lr/d;->i:Lp/h;

    goto :goto_57e

    :cond_57c
    move-object/from16 v7, v17

    .line 151
    :goto_57e
    iget-object v14, v11, Lr/e;->Q:[Lr/d;

    aget-object v14, v14, v5

    iget-object v14, v14, Lr/d;->i:Lp/h;

    if-eqz v6, :cond_58b

    .line 152
    invoke-virtual {v6}, Lr/d;->d()I

    move-result v6

    add-int/2addr v4, v6

    .line 153
    :cond_58b
    iget-object v6, v9, Lr/e;->Q:[Lr/d;

    aget-object v6, v6, v5

    invoke-virtual {v6}, Lr/d;->d()I

    move-result v6

    add-int/2addr v6, v1

    if-eqz v2, :cond_5d4

    if-eqz v3, :cond_5d4

    if-eqz v7, :cond_5d4

    if-eqz v14, :cond_5d4

    if-ne v11, v0, :cond_5a7

    .line 154
    iget-object v1, v0, Lr/e;->Q:[Lr/d;

    aget-object v1, v1, v16

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    move v6, v1

    :cond_5a7
    if-ne v11, v15, :cond_5b4

    .line 155
    iget-object v1, v15, Lr/e;->Q:[Lr/d;

    aget-object v1, v1, v5

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    move/from16 v20, v1

    goto :goto_5b6

    :cond_5b4
    move/from16 v20, v4

    :goto_5b6
    if-eqz v22, :cond_5bb

    const/16 v25, 0x8

    goto :goto_5bd

    :cond_5bb
    const/16 v25, 0x5

    :goto_5bd
    const/high16 v5, 0x3f000000    # 0.5f

    move-object/from16 v1, p1

    const/4 v10, 0x5

    move v4, v6

    move-object v6, v7

    const/16 v21, 0x8

    move-object v7, v14

    move-object v14, v8

    move/from16 v10, v21

    move/from16 v8, v20

    move-object/from16 v20, v9

    move/from16 v9, v25

    .line 156
    invoke-virtual/range {v1 .. v9}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    goto :goto_5d9

    :cond_5d4
    move-object v14, v8

    move-object/from16 v20, v9

    const/16 v10, 0x8

    .line 157
    :goto_5d9
    iget v1, v11, Lr/e;->h0:I

    if-eq v1, v10, :cond_5df

    move-object v9, v11

    goto :goto_5e1

    :cond_5df
    move-object/from16 v9, v20

    :goto_5e1
    move-object/from16 v10, p1

    move-object v11, v14

    const/4 v14, 0x2

    goto/16 :goto_50c

    :cond_5e7
    :goto_5e7
    move-object/from16 v12, p1

    goto/16 :goto_702

    :cond_5eb
    move-object/from16 v1, v34

    const/16 v10, 0x8

    if-eqz v23, :cond_5e7

    if-eqz v0, :cond_5e7

    .line 158
    iget v2, v1, Lr/c;->j:I

    if-lez v2, :cond_5fe

    iget v1, v1, Lr/c;->i:I

    if-ne v1, v2, :cond_5fe

    const/16 v22, 0x1

    goto :goto_600

    :cond_5fe
    move/from16 v22, v19

    :goto_600
    move-object v11, v0

    move-object v14, v11

    :goto_602
    if-eqz v11, :cond_69e

    .line 159
    iget-object v1, v11, Lr/e;->n0:[Lr/e;

    aget-object v1, v1, p3

    :goto_608
    if-eqz v1, :cond_613

    .line 160
    iget v2, v1, Lr/e;->h0:I

    if-ne v2, v10, :cond_613

    .line 161
    iget-object v1, v1, Lr/e;->n0:[Lr/e;

    aget-object v1, v1, p3

    goto :goto_608

    :cond_613
    if-eq v11, v0, :cond_695

    if-eq v11, v15, :cond_695

    if-eqz v1, :cond_695

    if-ne v1, v15, :cond_61e

    move-object/from16 v9, v17

    goto :goto_61f

    :cond_61e
    move-object v9, v1

    .line 162
    :goto_61f
    iget-object v1, v11, Lr/e;->Q:[Lr/d;

    aget-object v1, v1, v16

    .line 163
    iget-object v2, v1, Lr/d;->i:Lp/h;

    .line 164
    iget-object v3, v14, Lr/e;->Q:[Lr/d;

    add-int/lit8 v4, v16, 0x1

    aget-object v3, v3, v4

    iget-object v3, v3, Lr/d;->i:Lp/h;

    .line 165
    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    .line 166
    iget-object v5, v11, Lr/e;->Q:[Lr/d;

    aget-object v5, v5, v4

    invoke-virtual {v5}, Lr/d;->d()I

    move-result v5

    if-eqz v9, :cond_64b

    .line 167
    iget-object v6, v9, Lr/e;->Q:[Lr/d;

    aget-object v6, v6, v16

    .line 168
    iget-object v7, v6, Lr/d;->i:Lp/h;

    .line 169
    iget-object v8, v6, Lr/d;->f:Lr/d;

    if-eqz v8, :cond_648

    iget-object v8, v8, Lr/d;->i:Lp/h;

    goto :goto_65c

    :cond_648
    move-object/from16 v8, v17

    goto :goto_65c

    .line 170
    :cond_64b
    iget-object v6, v15, Lr/e;->Q:[Lr/d;

    aget-object v6, v6, v16

    if-eqz v6, :cond_654

    .line 171
    iget-object v7, v6, Lr/d;->i:Lp/h;

    goto :goto_656

    :cond_654
    move-object/from16 v7, v17

    .line 172
    :goto_656
    iget-object v8, v11, Lr/e;->Q:[Lr/d;

    aget-object v8, v8, v4

    iget-object v8, v8, Lr/d;->i:Lp/h;

    :goto_65c
    if-eqz v6, :cond_666

    .line 173
    invoke-virtual {v6}, Lr/d;->d()I

    move-result v6

    add-int/2addr v6, v5

    move/from16 v20, v6

    goto :goto_668

    :cond_666
    move/from16 v20, v5

    .line 174
    :goto_668
    iget-object v5, v14, Lr/e;->Q:[Lr/d;

    aget-object v4, v5, v4

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    add-int/2addr v4, v1

    if-eqz v22, :cond_676

    move/from16 v21, v10

    goto :goto_678

    :cond_676
    move/from16 v21, v25

    :goto_678
    if-eqz v2, :cond_690

    if-eqz v3, :cond_690

    if-eqz v7, :cond_690

    if-eqz v8, :cond_690

    const/high16 v5, 0x3f000000    # 0.5f

    move-object/from16 v1, p1

    move-object v6, v7

    move-object v7, v8

    move/from16 v8, v20

    move-object/from16 v20, v9

    move/from16 v9, v21

    .line 175
    invoke-virtual/range {v1 .. v9}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    goto :goto_692

    :cond_690
    move-object/from16 v20, v9

    :goto_692
    move-object/from16 v8, v20

    goto :goto_696

    :cond_695
    move-object v8, v1

    .line 176
    :goto_696
    iget v1, v11, Lr/e;->h0:I

    if-eq v1, v10, :cond_69b

    move-object v14, v11

    :cond_69b
    move-object v11, v8

    goto/16 :goto_602

    .line 177
    :cond_69e
    iget-object v1, v0, Lr/e;->Q:[Lr/d;

    aget-object v1, v1, v16

    .line 178
    iget-object v2, v12, Lr/e;->Q:[Lr/d;

    aget-object v2, v2, v16

    iget-object v2, v2, Lr/d;->f:Lr/d;

    .line 179
    iget-object v3, v15, Lr/e;->Q:[Lr/d;

    add-int/lit8 v4, v16, 0x1

    aget-object v10, v3, v4

    .line 180
    iget-object v3, v13, Lr/e;->Q:[Lr/d;

    aget-object v3, v3, v4

    iget-object v11, v3, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_6ef

    if-eq v0, v15, :cond_6c7

    .line 181
    iget-object v3, v1, Lr/d;->i:Lp/h;

    iget-object v2, v2, Lr/d;->i:Lp/h;

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    move-object/from16 v12, p1

    const/4 v14, 0x5

    invoke-virtual {v12, v3, v2, v1, v14}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_6f2

    :cond_6c7
    move-object/from16 v12, p1

    const/4 v14, 0x5

    if-eqz v11, :cond_6f2

    .line 182
    iget-object v3, v1, Lr/d;->i:Lp/h;

    iget-object v4, v2, Lr/d;->i:Lp/h;

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v5

    const/high16 v6, 0x3f000000    # 0.5f

    iget-object v7, v10, Lr/d;->i:Lp/h;

    iget-object v8, v11, Lr/d;->i:Lp/h;

    .line 183
    invoke-virtual {v10}, Lr/d;->d()I

    move-result v9

    const/16 v20, 0x5

    move-object/from16 v1, p1

    move-object v2, v3

    move-object v3, v4

    move v4, v5

    move v5, v6

    move-object v6, v7

    move-object v7, v8

    move v8, v9

    move/from16 v9, v20

    .line 184
    invoke-virtual/range {v1 .. v9}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    goto :goto_6f2

    :cond_6ef
    move-object/from16 v12, p1

    const/4 v14, 0x5

    :cond_6f2
    :goto_6f2
    if-eqz v11, :cond_702

    if-eq v0, v15, :cond_702

    .line 185
    iget-object v1, v10, Lr/d;->i:Lp/h;

    iget-object v2, v11, Lr/d;->i:Lp/h;

    invoke-virtual {v10}, Lr/d;->d()I

    move-result v3

    neg-int v3, v3

    invoke-virtual {v12, v1, v2, v3, v14}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :cond_702
    :goto_702
    if-nez v24, :cond_706

    if-eqz v23, :cond_762

    :cond_706
    if-eqz v0, :cond_762

    if-eq v0, v15, :cond_762

    .line 186
    iget-object v1, v0, Lr/e;->Q:[Lr/d;

    aget-object v2, v1, v16

    if-nez v15, :cond_712

    move-object v8, v0

    goto :goto_713

    :cond_712
    move-object v8, v15

    .line 187
    :goto_713
    iget-object v3, v8, Lr/e;->Q:[Lr/d;

    add-int/lit8 v4, v16, 0x1

    aget-object v3, v3, v4

    .line 188
    iget-object v5, v2, Lr/d;->f:Lr/d;

    if-eqz v5, :cond_720

    iget-object v5, v5, Lr/d;->i:Lp/h;

    goto :goto_722

    :cond_720
    move-object/from16 v5, v17

    .line 189
    :goto_722
    iget-object v6, v3, Lr/d;->f:Lr/d;

    if-eqz v6, :cond_729

    iget-object v6, v6, Lr/d;->i:Lp/h;

    goto :goto_72b

    :cond_729
    move-object/from16 v6, v17

    :goto_72b
    if-eq v13, v8, :cond_73b

    .line 190
    iget-object v6, v13, Lr/e;->Q:[Lr/d;

    aget-object v6, v6, v4

    .line 191
    iget-object v6, v6, Lr/d;->f:Lr/d;

    if-eqz v6, :cond_739

    iget-object v6, v6, Lr/d;->i:Lp/h;

    move-object/from16 v17, v6

    :cond_739
    move-object/from16 v6, v17

    :cond_73b
    if-ne v0, v8, :cond_741

    .line 192
    aget-object v2, v1, v16

    .line 193
    aget-object v3, v1, v4

    :cond_741
    if-eqz v5, :cond_762

    if-eqz v6, :cond_762

    const/high16 v0, 0x3f000000    # 0.5f

    .line 194
    invoke-virtual {v2}, Lr/d;->d()I

    move-result v7

    .line 195
    iget-object v1, v8, Lr/e;->Q:[Lr/d;

    aget-object v1, v1, v4

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v8

    .line 196
    iget-object v2, v2, Lr/d;->i:Lp/h;

    iget-object v9, v3, Lr/d;->i:Lp/h;

    const/4 v10, 0x5

    move-object/from16 v1, p1

    move-object v3, v5

    move v4, v7

    move v5, v0

    move-object v7, v9

    move v9, v10

    invoke-virtual/range {v1 .. v9}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    :cond_762
    :goto_762
    add-int/lit8 v9, v18, 0x1

    move-object/from16 v0, p0

    move-object/from16 v11, p2

    move-object v10, v12

    move/from16 v14, v29

    move-object/from16 v15, v31

    const/4 v12, 0x2

    goto/16 :goto_1b

    :cond_770
    return-void
.end method
