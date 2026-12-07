###### Class s.c (s.c)
.class public Ls/c;
.super Ls/q;
.source "SourceFile"


# instance fields
.field public k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ls/q;",
            ">;"
        }
    .end annotation
.end field

.field public l:I


# direct methods
.method public constructor <init>(Lr/e;I)V
    .registers 7

    .line 1
    invoke-direct {p0, p1}, Ls/q;-><init>(Lr/e;)V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ls/c;->k:Ljava/util/ArrayList;

    .line 3
    iput p2, p0, Ls/q;->f:I

    .line 4
    iget-object p1, p0, Ls/q;->b:Lr/e;

    .line 5
    invoke-virtual {p1, p2}, Lr/e;->o(I)Lr/e;

    move-result-object p2

    :goto_12
    move-object v3, p2

    move-object p2, p1

    move-object p1, v3

    if-eqz p1, :cond_1e

    .line 6
    iget p2, p0, Ls/q;->f:I

    invoke-virtual {p1, p2}, Lr/e;->o(I)Lr/e;

    move-result-object p2

    goto :goto_12

    .line 7
    :cond_1e
    iput-object p2, p0, Ls/q;->b:Lr/e;

    .line 8
    iget-object p1, p0, Ls/c;->k:Ljava/util/ArrayList;

    iget v0, p0, Ls/q;->f:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_2b

    .line 9
    iget-object v0, p2, Lr/e;->d:Ls/m;

    goto :goto_31

    :cond_2b
    if-ne v0, v2, :cond_30

    .line 10
    iget-object v0, p2, Lr/e;->e:Ls/o;

    goto :goto_31

    :cond_30
    move-object v0, v1

    .line 11
    :goto_31
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    iget p1, p0, Ls/q;->f:I

    invoke-virtual {p2, p1}, Lr/e;->n(I)Lr/e;

    move-result-object p1

    :goto_3a
    if-eqz p1, :cond_55

    .line 13
    iget-object p2, p0, Ls/c;->k:Ljava/util/ArrayList;

    iget v0, p0, Ls/q;->f:I

    if-nez v0, :cond_45

    .line 14
    iget-object v0, p1, Lr/e;->d:Ls/m;

    goto :goto_4b

    :cond_45
    if-ne v0, v2, :cond_4a

    .line 15
    iget-object v0, p1, Lr/e;->e:Ls/o;

    goto :goto_4b

    :cond_4a
    move-object v0, v1

    .line 16
    :goto_4b
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    iget p2, p0, Ls/q;->f:I

    invoke-virtual {p1, p2}, Lr/e;->n(I)Lr/e;

    move-result-object p1

    goto :goto_3a

    .line 18
    :cond_55
    iget-object p1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_5b
    :goto_5b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_77

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ls/q;

    .line 19
    iget v0, p0, Ls/q;->f:I

    if-nez v0, :cond_70

    .line 20
    iget-object p2, p2, Ls/q;->b:Lr/e;

    iput-object p0, p2, Lr/e;->b:Ls/c;

    goto :goto_5b

    :cond_70
    if-ne v0, v2, :cond_5b

    .line 21
    iget-object p2, p2, Ls/q;->b:Lr/e;

    iput-object p0, p2, Lr/e;->c:Ls/c;

    goto :goto_5b

    .line 22
    :cond_77
    iget p1, p0, Ls/q;->f:I

    if-nez p1, :cond_87

    iget-object p1, p0, Ls/q;->b:Lr/e;

    .line 23
    iget-object p1, p1, Lr/e;->U:Lr/e;

    .line 24
    check-cast p1, Lr/f;

    .line 25
    iget-boolean p1, p1, Lr/f;->v0:Z

    if-eqz p1, :cond_87

    move p1, v2

    goto :goto_88

    :cond_87
    const/4 p1, 0x0

    :goto_88
    if-eqz p1, :cond_a3

    .line 26
    iget-object p1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-le p1, v2, :cond_a3

    .line 27
    iget-object p1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p2

    sub-int/2addr p2, v2

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls/q;

    iget-object p1, p1, Ls/q;->b:Lr/e;

    iput-object p1, p0, Ls/q;->b:Lr/e;

    .line 28
    :cond_a3
    iget p1, p0, Ls/q;->f:I

    if-nez p1, :cond_ac

    iget-object p1, p0, Ls/q;->b:Lr/e;

    .line 29
    iget p1, p1, Lr/e;->j0:I

    goto :goto_b0

    .line 30
    :cond_ac
    iget-object p1, p0, Ls/q;->b:Lr/e;

    .line 31
    iget p1, p1, Lr/e;->k0:I

    .line 32
    :goto_b0
    iput p1, p0, Ls/c;->l:I

    return-void
.end method


# virtual methods
.method public a(Ls/d;)V
    .registers 27

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Ls/q;->h:Ls/g;

    iget-boolean v2, v1, Ls/g;->j:Z

    if-eqz v2, :cond_3ec

    iget-object v2, v0, Ls/q;->i:Ls/g;

    iget-boolean v3, v2, Ls/g;->j:Z

    if-nez v3, :cond_10

    goto/16 :goto_3ec

    .line 2
    :cond_10
    iget-object v3, v0, Ls/q;->b:Lr/e;

    .line 3
    iget-object v3, v3, Lr/e;->U:Lr/e;

    .line 4
    instance-of v4, v3, Lr/f;

    if-eqz v4, :cond_1d

    .line 5
    check-cast v3, Lr/f;

    .line 6
    iget-boolean v3, v3, Lr/f;->v0:Z

    goto :goto_1e

    :cond_1d
    const/4 v3, 0x0

    .line 7
    :goto_1e
    iget v2, v2, Ls/g;->g:I

    iget v1, v1, Ls/g;->g:I

    sub-int/2addr v2, v1

    .line 8
    iget-object v1, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v4, 0x0

    :goto_2a
    const/4 v6, -0x1

    const/16 v7, 0x8

    if-ge v4, v1, :cond_40

    .line 9
    iget-object v8, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ls/q;

    .line 10
    iget-object v8, v8, Ls/q;->b:Lr/e;

    .line 11
    iget v8, v8, Lr/e;->h0:I

    if-ne v8, v7, :cond_41

    add-int/lit8 v4, v4, 0x1

    goto :goto_2a

    :cond_40
    move v4, v6

    :cond_41
    add-int/lit8 v8, v1, -0x1

    move v9, v8

    :goto_44
    if-ltz v9, :cond_58

    .line 12
    iget-object v10, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ls/q;

    .line 13
    iget-object v10, v10, Ls/q;->b:Lr/e;

    .line 14
    iget v10, v10, Lr/e;->h0:I

    if-ne v10, v7, :cond_57

    add-int/lit8 v9, v9, -0x1

    goto :goto_44

    :cond_57
    move v6, v9

    :cond_58
    const/4 v9, 0x0

    :goto_59
    const/4 v11, 0x2

    const/4 v13, 0x3

    if-ge v9, v11, :cond_f8

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    :goto_65
    if-ge v14, v1, :cond_e8

    .line 15
    iget-object v5, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ls/q;

    .line 16
    iget-object v11, v5, Ls/q;->b:Lr/e;

    .line 17
    iget v10, v11, Lr/e;->h0:I

    if-ne v10, v7, :cond_77

    goto/16 :goto_e0

    :cond_77
    add-int/lit8 v17, v17, 0x1

    if-lez v14, :cond_82

    if-lt v14, v4, :cond_82

    .line 18
    iget-object v10, v5, Ls/q;->h:Ls/g;

    iget v10, v10, Ls/g;->f:I

    add-int/2addr v15, v10

    .line 19
    :cond_82
    iget-object v10, v5, Ls/q;->e:Ls/h;

    iget v7, v10, Ls/g;->g:I

    .line 20
    iget v12, v5, Ls/q;->d:I

    if-eq v12, v13, :cond_8c

    const/4 v12, 0x1

    goto :goto_8d

    :cond_8c
    const/4 v12, 0x0

    :goto_8d
    if-eqz v12, :cond_ab

    .line 21
    iget v10, v0, Ls/q;->f:I

    if-nez v10, :cond_9c

    iget-object v13, v11, Lr/e;->d:Ls/m;

    iget-object v13, v13, Ls/q;->e:Ls/h;

    iget-boolean v13, v13, Ls/g;->j:Z

    if-nez v13, :cond_9c

    return-void

    :cond_9c
    const/4 v13, 0x1

    if-ne v10, v13, :cond_a8

    .line 22
    iget-object v10, v11, Lr/e;->e:Ls/o;

    iget-object v10, v10, Ls/q;->e:Ls/h;

    iget-boolean v10, v10, Ls/g;->j:Z

    if-nez v10, :cond_a8

    return-void

    :cond_a8
    move/from16 v20, v7

    goto :goto_c1

    :cond_ab
    move/from16 v20, v7

    const/4 v13, 0x1

    .line 23
    iget v7, v5, Ls/q;->a:I

    if-ne v7, v13, :cond_b9

    if-nez v9, :cond_b9

    .line 24
    iget v7, v10, Ls/h;->m:I

    add-int/lit8 v16, v16, 0x1

    goto :goto_bf

    .line 25
    :cond_b9
    iget-boolean v7, v10, Ls/g;->j:Z

    if-eqz v7, :cond_c1

    move/from16 v7, v20

    :goto_bf
    const/4 v12, 0x1

    goto :goto_c3

    :cond_c1
    :goto_c1
    move/from16 v7, v20

    :goto_c3
    if-nez v12, :cond_d5

    add-int/lit8 v16, v16, 0x1

    .line 26
    iget-object v7, v11, Lr/e;->l0:[F

    iget v10, v0, Ls/q;->f:I

    aget v7, v7, v10

    const/4 v10, 0x0

    cmpl-float v11, v7, v10

    if-ltz v11, :cond_d6

    add-float v18, v18, v7

    goto :goto_d6

    :cond_d5
    add-int/2addr v15, v7

    :cond_d6
    :goto_d6
    if-ge v14, v8, :cond_e0

    if-ge v14, v6, :cond_e0

    .line 27
    iget-object v5, v5, Ls/q;->i:Ls/g;

    iget v5, v5, Ls/g;->f:I

    neg-int v5, v5

    add-int/2addr v15, v5

    :cond_e0
    :goto_e0
    add-int/lit8 v14, v14, 0x1

    const/16 v7, 0x8

    const/4 v11, 0x2

    const/4 v13, 0x3

    goto/16 :goto_65

    :cond_e8
    if-lt v15, v2, :cond_f3

    if-nez v16, :cond_ed

    goto :goto_f3

    :cond_ed
    add-int/lit8 v9, v9, 0x1

    const/16 v7, 0x8

    goto/16 :goto_59

    :cond_f3
    :goto_f3
    move/from16 v5, v16

    move/from16 v7, v17

    goto :goto_fd

    :cond_f8
    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v15, 0x0

    const/16 v18, 0x0

    .line 28
    :goto_fd
    iget-object v9, v0, Ls/q;->h:Ls/g;

    iget v9, v9, Ls/g;->g:I

    if-eqz v3, :cond_107

    .line 29
    iget-object v9, v0, Ls/q;->i:Ls/g;

    iget v9, v9, Ls/g;->g:I

    :cond_107
    const/high16 v10, 0x3f000000    # 0.5f

    if-le v15, v2, :cond_118

    const/high16 v11, 0x40000000    # 2.0f

    sub-int v12, v15, v2

    int-to-float v12, v12

    div-float/2addr v12, v11

    add-float/2addr v12, v10

    float-to-int v11, v12

    if-eqz v3, :cond_117

    add-int/2addr v9, v11

    goto :goto_118

    :cond_117
    sub-int/2addr v9, v11

    :cond_118
    :goto_118
    if-lez v5, :cond_1f8

    sub-int v11, v2, v15

    int-to-float v11, v11

    int-to-float v12, v5

    div-float v12, v11, v12

    add-float/2addr v12, v10

    float-to-int v12, v12

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_124
    if-ge v13, v1, :cond_1ac

    .line 30
    iget-object v10, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ls/q;

    move/from16 v17, v12

    .line 31
    iget-object v12, v10, Ls/q;->b:Lr/e;

    move/from16 v20, v15

    .line 32
    iget v15, v12, Lr/e;->h0:I

    move/from16 v21, v9

    const/16 v9, 0x8

    if-ne v15, v9, :cond_13d

    goto :goto_194

    .line 33
    :cond_13d
    iget v9, v10, Ls/q;->d:I

    const/4 v15, 0x3

    if-ne v9, v15, :cond_194

    iget-object v9, v10, Ls/q;->e:Ls/h;

    iget-boolean v15, v9, Ls/g;->j:Z

    if-nez v15, :cond_194

    const/4 v15, 0x0

    cmpl-float v19, v18, v15

    if-lez v19, :cond_15d

    .line 34
    iget-object v15, v12, Lr/e;->l0:[F

    move/from16 v22, v3

    iget v3, v0, Ls/q;->f:I

    aget v3, v15, v3

    mul-float/2addr v3, v11

    div-float v3, v3, v18

    const/high16 v15, 0x3f000000    # 0.5f

    add-float/2addr v3, v15

    float-to-int v3, v3

    goto :goto_161

    :cond_15d
    move/from16 v22, v3

    move/from16 v3, v17

    .line 35
    :goto_161
    iget v15, v0, Ls/q;->f:I

    if-nez v15, :cond_16a

    .line 36
    iget v15, v12, Lr/e;->u:I

    .line 37
    iget v12, v12, Lr/e;->t:I

    goto :goto_16e

    .line 38
    :cond_16a
    iget v15, v12, Lr/e;->x:I

    .line 39
    iget v12, v12, Lr/e;->w:I

    :goto_16e
    move/from16 v23, v11

    .line 40
    iget v11, v10, Ls/q;->a:I

    move/from16 v24, v7

    const/4 v7, 0x1

    if-ne v11, v7, :cond_17e

    .line 41
    iget v7, v9, Ls/h;->m:I

    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    goto :goto_17f

    :cond_17e
    move v7, v3

    .line 42
    :goto_17f
    invoke-static {v12, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    if-lez v15, :cond_189

    .line 43
    invoke-static {v15, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    :cond_189
    if-eq v7, v3, :cond_18e

    add-int/lit8 v14, v14, 0x1

    move v3, v7

    .line 44
    :cond_18e
    iget-object v7, v10, Ls/q;->e:Ls/h;

    invoke-virtual {v7, v3}, Ls/h;->c(I)V

    goto :goto_19a

    :cond_194
    :goto_194
    move/from16 v22, v3

    move/from16 v24, v7

    move/from16 v23, v11

    :goto_19a
    add-int/lit8 v13, v13, 0x1

    move/from16 v12, v17

    move/from16 v15, v20

    move/from16 v9, v21

    move/from16 v3, v22

    move/from16 v11, v23

    move/from16 v7, v24

    const/high16 v10, 0x3f000000    # 0.5f

    goto/16 :goto_124

    :cond_1ac
    move/from16 v22, v3

    move/from16 v24, v7

    move/from16 v21, v9

    move/from16 v20, v15

    if-lez v14, :cond_1e9

    sub-int/2addr v5, v14

    const/4 v3, 0x0

    const/4 v7, 0x0

    :goto_1b9
    if-ge v3, v1, :cond_1e7

    .line 45
    iget-object v9, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ls/q;

    .line 46
    iget-object v10, v9, Ls/q;->b:Lr/e;

    .line 47
    iget v10, v10, Lr/e;->h0:I

    const/16 v11, 0x8

    if-ne v10, v11, :cond_1cc

    goto :goto_1e4

    :cond_1cc
    if-lez v3, :cond_1d5

    if-lt v3, v4, :cond_1d5

    .line 48
    iget-object v10, v9, Ls/q;->h:Ls/g;

    iget v10, v10, Ls/g;->f:I

    add-int/2addr v7, v10

    .line 49
    :cond_1d5
    iget-object v10, v9, Ls/q;->e:Ls/h;

    iget v10, v10, Ls/g;->g:I

    add-int/2addr v7, v10

    if-ge v3, v8, :cond_1e4

    if-ge v3, v6, :cond_1e4

    .line 50
    iget-object v9, v9, Ls/q;->i:Ls/g;

    iget v9, v9, Ls/g;->f:I

    neg-int v9, v9

    add-int/2addr v7, v9

    :cond_1e4
    :goto_1e4
    add-int/lit8 v3, v3, 0x1

    goto :goto_1b9

    :cond_1e7
    move v15, v7

    goto :goto_1eb

    :cond_1e9
    move/from16 v15, v20

    .line 51
    :goto_1eb
    iget v3, v0, Ls/c;->l:I

    const/4 v7, 0x2

    if-ne v3, v7, :cond_1f6

    if-nez v14, :cond_1f6

    const/4 v3, 0x0

    .line 52
    iput v3, v0, Ls/c;->l:I

    goto :goto_202

    :cond_1f6
    const/4 v3, 0x0

    goto :goto_202

    :cond_1f8
    move/from16 v22, v3

    move/from16 v24, v7

    move/from16 v21, v9

    move/from16 v20, v15

    const/4 v3, 0x0

    const/4 v7, 0x2

    :goto_202
    if-le v15, v2, :cond_206

    .line 53
    iput v7, v0, Ls/c;->l:I

    :cond_206
    if-lez v24, :cond_20e

    if-nez v5, :cond_20e

    if-ne v4, v6, :cond_20e

    .line 54
    iput v7, v0, Ls/c;->l:I

    .line 55
    :cond_20e
    iget v7, v0, Ls/c;->l:I

    const/4 v9, 0x1

    if-ne v7, v9, :cond_2af

    move/from16 v10, v24

    if-le v10, v9, :cond_21c

    sub-int/2addr v2, v15

    add-int/lit8 v7, v10, -0x1

    .line 56
    div-int/2addr v2, v7

    goto :goto_223

    :cond_21c
    if-ne v10, v9, :cond_222

    sub-int/2addr v2, v15

    const/4 v7, 0x2

    .line 57
    div-int/2addr v2, v7

    goto :goto_223

    :cond_222
    move v2, v3

    :goto_223
    if-lez v5, :cond_226

    move v2, v3

    :cond_226
    move v5, v3

    move/from16 v9, v21

    :goto_229
    if-ge v5, v1, :cond_3ec

    if-eqz v22, :cond_232

    add-int/lit8 v3, v5, 0x1

    sub-int v3, v1, v3

    goto :goto_233

    :cond_232
    move v3, v5

    .line 58
    :goto_233
    iget-object v7, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls/q;

    .line 59
    iget-object v7, v3, Ls/q;->b:Lr/e;

    .line 60
    iget v7, v7, Lr/e;->h0:I

    const/16 v10, 0x8

    if-ne v7, v10, :cond_24e

    .line 61
    iget-object v7, v3, Ls/q;->h:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    .line 62
    iget-object v3, v3, Ls/q;->i:Ls/g;

    invoke-virtual {v3, v9}, Ls/g;->c(I)V

    goto :goto_2ab

    :cond_24e
    if-lez v5, :cond_255

    if-eqz v22, :cond_254

    sub-int/2addr v9, v2

    goto :goto_255

    :cond_254
    add-int/2addr v9, v2

    :cond_255
    :goto_255
    if-lez v5, :cond_266

    if-lt v5, v4, :cond_266

    if-eqz v22, :cond_261

    .line 63
    iget-object v7, v3, Ls/q;->h:Ls/g;

    iget v7, v7, Ls/g;->f:I

    sub-int/2addr v9, v7

    goto :goto_266

    .line 64
    :cond_261
    iget-object v7, v3, Ls/q;->h:Ls/g;

    iget v7, v7, Ls/g;->f:I

    add-int/2addr v9, v7

    :cond_266
    :goto_266
    if-eqz v22, :cond_26e

    .line 65
    iget-object v7, v3, Ls/q;->i:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    goto :goto_273

    .line 66
    :cond_26e
    iget-object v7, v3, Ls/q;->h:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    .line 67
    :goto_273
    iget-object v7, v3, Ls/q;->e:Ls/h;

    iget v10, v7, Ls/g;->g:I

    .line 68
    iget v11, v3, Ls/q;->d:I

    const/4 v12, 0x3

    if-ne v11, v12, :cond_283

    iget v11, v3, Ls/q;->a:I

    const/4 v12, 0x1

    if-ne v11, v12, :cond_283

    .line 69
    iget v10, v7, Ls/h;->m:I

    :cond_283
    if-eqz v22, :cond_287

    sub-int/2addr v9, v10

    goto :goto_288

    :cond_287
    add-int/2addr v9, v10

    :goto_288
    if-eqz v22, :cond_290

    .line 70
    iget-object v7, v3, Ls/q;->h:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    goto :goto_295

    .line 71
    :cond_290
    iget-object v7, v3, Ls/q;->i:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    :goto_295
    const/4 v7, 0x1

    .line 72
    iput-boolean v7, v3, Ls/q;->g:Z

    if-ge v5, v8, :cond_2ab

    if-ge v5, v6, :cond_2ab

    if-eqz v22, :cond_2a5

    .line 73
    iget-object v3, v3, Ls/q;->i:Ls/g;

    iget v3, v3, Ls/g;->f:I

    neg-int v3, v3

    sub-int/2addr v9, v3

    goto :goto_2ab

    .line 74
    :cond_2a5
    iget-object v3, v3, Ls/q;->i:Ls/g;

    iget v3, v3, Ls/g;->f:I

    neg-int v3, v3

    add-int/2addr v9, v3

    :cond_2ab
    :goto_2ab
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_229

    :cond_2af
    move/from16 v10, v24

    if-nez v7, :cond_343

    sub-int/2addr v2, v15

    const/4 v7, 0x1

    add-int/lit8 v9, v10, 0x1

    .line 75
    div-int/2addr v2, v9

    if-lez v5, :cond_2bb

    move v2, v3

    :cond_2bb
    move v5, v3

    move/from16 v9, v21

    :goto_2be
    if-ge v5, v1, :cond_3ec

    if-eqz v22, :cond_2c7

    add-int/lit8 v3, v5, 0x1

    sub-int v3, v1, v3

    goto :goto_2c8

    :cond_2c7
    move v3, v5

    .line 76
    :goto_2c8
    iget-object v7, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls/q;

    .line 77
    iget-object v7, v3, Ls/q;->b:Lr/e;

    .line 78
    iget v7, v7, Lr/e;->h0:I

    const/16 v10, 0x8

    if-ne v7, v10, :cond_2e3

    .line 79
    iget-object v7, v3, Ls/q;->h:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    .line 80
    iget-object v3, v3, Ls/q;->i:Ls/g;

    invoke-virtual {v3, v9}, Ls/g;->c(I)V

    goto :goto_33f

    :cond_2e3
    if-eqz v22, :cond_2e7

    sub-int/2addr v9, v2

    goto :goto_2e8

    :cond_2e7
    add-int/2addr v9, v2

    :goto_2e8
    if-lez v5, :cond_2f9

    if-lt v5, v4, :cond_2f9

    if-eqz v22, :cond_2f4

    .line 81
    iget-object v7, v3, Ls/q;->h:Ls/g;

    iget v7, v7, Ls/g;->f:I

    sub-int/2addr v9, v7

    goto :goto_2f9

    .line 82
    :cond_2f4
    iget-object v7, v3, Ls/q;->h:Ls/g;

    iget v7, v7, Ls/g;->f:I

    add-int/2addr v9, v7

    :cond_2f9
    :goto_2f9
    if-eqz v22, :cond_301

    .line 83
    iget-object v7, v3, Ls/q;->i:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    goto :goto_306

    .line 84
    :cond_301
    iget-object v7, v3, Ls/q;->h:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    .line 85
    :goto_306
    iget-object v7, v3, Ls/q;->e:Ls/h;

    iget v10, v7, Ls/g;->g:I

    .line 86
    iget v11, v3, Ls/q;->d:I

    const/4 v12, 0x3

    if-ne v11, v12, :cond_31a

    iget v11, v3, Ls/q;->a:I

    const/4 v12, 0x1

    if-ne v11, v12, :cond_31a

    .line 87
    iget v7, v7, Ls/h;->m:I

    invoke-static {v10, v7}, Ljava/lang/Math;->min(II)I

    move-result v10

    :cond_31a
    if-eqz v22, :cond_31e

    sub-int/2addr v9, v10

    goto :goto_31f

    :cond_31e
    add-int/2addr v9, v10

    :goto_31f
    if-eqz v22, :cond_327

    .line 88
    iget-object v7, v3, Ls/q;->h:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    goto :goto_32c

    .line 89
    :cond_327
    iget-object v7, v3, Ls/q;->i:Ls/g;

    invoke-virtual {v7, v9}, Ls/g;->c(I)V

    :goto_32c
    if-ge v5, v8, :cond_33f

    if-ge v5, v6, :cond_33f

    if-eqz v22, :cond_339

    .line 90
    iget-object v3, v3, Ls/q;->i:Ls/g;

    iget v3, v3, Ls/g;->f:I

    neg-int v3, v3

    sub-int/2addr v9, v3

    goto :goto_33f

    .line 91
    :cond_339
    iget-object v3, v3, Ls/q;->i:Ls/g;

    iget v3, v3, Ls/g;->f:I

    neg-int v3, v3

    add-int/2addr v9, v3

    :cond_33f
    :goto_33f
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_2be

    :cond_343
    const/4 v9, 0x2

    if-ne v7, v9, :cond_3ec

    .line 92
    iget v7, v0, Ls/q;->f:I

    if-nez v7, :cond_34f

    iget-object v7, v0, Ls/q;->b:Lr/e;

    .line 93
    iget v7, v7, Lr/e;->e0:F

    goto :goto_353

    .line 94
    :cond_34f
    iget-object v7, v0, Ls/q;->b:Lr/e;

    .line 95
    iget v7, v7, Lr/e;->f0:F

    :goto_353
    if-eqz v22, :cond_359

    const/high16 v9, 0x3f800000    # 1.0f

    sub-float v7, v9, v7

    :cond_359
    sub-int/2addr v2, v15

    int-to-float v2, v2

    mul-float/2addr v2, v7

    const/high16 v7, 0x3f000000    # 0.5f

    add-float/2addr v2, v7

    float-to-int v2, v2

    if-ltz v2, :cond_364

    if-lez v5, :cond_365

    :cond_364
    move v2, v3

    :cond_365
    if-eqz v22, :cond_36a

    sub-int v9, v21, v2

    goto :goto_36c

    :cond_36a
    add-int v9, v21, v2

    :goto_36c
    move v5, v3

    :goto_36d
    if-ge v5, v1, :cond_3ec

    if-eqz v22, :cond_376

    add-int/lit8 v2, v5, 0x1

    sub-int v2, v1, v2

    goto :goto_377

    :cond_376
    move v2, v5

    .line 96
    :goto_377
    iget-object v3, v0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls/q;

    .line 97
    iget-object v3, v2, Ls/q;->b:Lr/e;

    .line 98
    iget v3, v3, Lr/e;->h0:I

    const/16 v7, 0x8

    if-ne v3, v7, :cond_394

    .line 99
    iget-object v3, v2, Ls/q;->h:Ls/g;

    invoke-virtual {v3, v9}, Ls/g;->c(I)V

    .line 100
    iget-object v2, v2, Ls/q;->i:Ls/g;

    invoke-virtual {v2, v9}, Ls/g;->c(I)V

    const/4 v12, 0x3

    const/4 v13, 0x1

    goto :goto_3e9

    :cond_394
    if-lez v5, :cond_3a5

    if-lt v5, v4, :cond_3a5

    if-eqz v22, :cond_3a0

    .line 101
    iget-object v3, v2, Ls/q;->h:Ls/g;

    iget v3, v3, Ls/g;->f:I

    sub-int/2addr v9, v3

    goto :goto_3a5

    .line 102
    :cond_3a0
    iget-object v3, v2, Ls/q;->h:Ls/g;

    iget v3, v3, Ls/g;->f:I

    add-int/2addr v9, v3

    :cond_3a5
    :goto_3a5
    if-eqz v22, :cond_3ad

    .line 103
    iget-object v3, v2, Ls/q;->i:Ls/g;

    invoke-virtual {v3, v9}, Ls/g;->c(I)V

    goto :goto_3b2

    .line 104
    :cond_3ad
    iget-object v3, v2, Ls/q;->h:Ls/g;

    invoke-virtual {v3, v9}, Ls/g;->c(I)V

    .line 105
    :goto_3b2
    iget-object v3, v2, Ls/q;->e:Ls/h;

    iget v10, v3, Ls/g;->g:I

    .line 106
    iget v11, v2, Ls/q;->d:I

    const/4 v12, 0x3

    if-ne v11, v12, :cond_3c3

    iget v11, v2, Ls/q;->a:I

    const/4 v13, 0x1

    if-ne v11, v13, :cond_3c4

    .line 107
    iget v10, v3, Ls/h;->m:I

    goto :goto_3c4

    :cond_3c3
    const/4 v13, 0x1

    :cond_3c4
    :goto_3c4
    if-eqz v22, :cond_3c8

    sub-int/2addr v9, v10

    goto :goto_3c9

    :cond_3c8
    add-int/2addr v9, v10

    :goto_3c9
    if-eqz v22, :cond_3d1

    .line 108
    iget-object v3, v2, Ls/q;->h:Ls/g;

    invoke-virtual {v3, v9}, Ls/g;->c(I)V

    goto :goto_3d6

    .line 109
    :cond_3d1
    iget-object v3, v2, Ls/q;->i:Ls/g;

    invoke-virtual {v3, v9}, Ls/g;->c(I)V

    :goto_3d6
    if-ge v5, v8, :cond_3e9

    if-ge v5, v6, :cond_3e9

    if-eqz v22, :cond_3e3

    .line 110
    iget-object v2, v2, Ls/q;->i:Ls/g;

    iget v2, v2, Ls/g;->f:I

    neg-int v2, v2

    sub-int/2addr v9, v2

    goto :goto_3e9

    .line 111
    :cond_3e3
    iget-object v2, v2, Ls/q;->i:Ls/g;

    iget v2, v2, Ls/g;->f:I

    neg-int v2, v2

    add-int/2addr v9, v2

    :cond_3e9
    :goto_3e9
    add-int/lit8 v5, v5, 0x1

    goto :goto_36d

    :cond_3ec
    :goto_3ec
    return-void
.end method

.method public d()V
    .registers 7

    .line 1
    iget-object v0, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_16

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/q;

    .line 2
    invoke-virtual {v1}, Ls/q;->d()V

    goto :goto_6

    .line 3
    :cond_16
    iget-object v0, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ge v0, v1, :cond_20

    return-void

    .line 4
    :cond_20
    iget-object v2, p0, Ls/c;->k:Ljava/util/ArrayList;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls/q;

    iget-object v2, v2, Ls/q;->b:Lr/e;

    .line 5
    iget-object v4, p0, Ls/c;->k:Ljava/util/ArrayList;

    sub-int/2addr v0, v1

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/q;

    iget-object v0, v0, Ls/q;->b:Lr/e;

    .line 6
    iget v4, p0, Ls/q;->f:I

    if-nez v4, :cond_88

    .line 7
    iget-object v1, v2, Lr/e;->I:Lr/d;

    .line 8
    iget-object v0, v0, Lr/e;->K:Lr/d;

    .line 9
    invoke-virtual {p0, v1, v3}, Ls/q;->i(Lr/d;I)Ls/g;

    move-result-object v2

    .line 10
    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    .line 11
    invoke-virtual {p0}, Ls/c;->m()Lr/e;

    move-result-object v4

    if-eqz v4, :cond_52

    .line 12
    iget-object v1, v4, Lr/e;->I:Lr/d;

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    :cond_52
    if-eqz v2, :cond_62

    .line 13
    iget-object v4, p0, Ls/q;->h:Ls/g;

    .line 14
    iget-object v5, v4, Ls/g;->l:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    iput v1, v4, Ls/g;->f:I

    .line 16
    iget-object v1, v2, Ls/g;->k:Ljava/util/List;

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    :cond_62
    invoke-virtual {p0, v0, v3}, Ls/q;->i(Lr/d;I)Ls/g;

    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lr/d;->d()I

    move-result v0

    .line 19
    invoke-virtual {p0}, Ls/c;->n()Lr/e;

    move-result-object v2

    if-eqz v2, :cond_76

    .line 20
    iget-object v0, v2, Lr/e;->K:Lr/d;

    invoke-virtual {v0}, Lr/d;->d()I

    move-result v0

    :cond_76
    if-eqz v1, :cond_d5

    .line 21
    iget-object v2, p0, Ls/q;->i:Ls/g;

    neg-int v0, v0

    .line 22
    iget-object v3, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    iput v0, v2, Ls/g;->f:I

    .line 24
    iget-object v0, v1, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_d5

    .line 25
    :cond_88
    iget-object v2, v2, Lr/e;->J:Lr/d;

    .line 26
    iget-object v0, v0, Lr/e;->L:Lr/d;

    .line 27
    invoke-virtual {p0, v2, v1}, Ls/q;->i(Lr/d;I)Ls/g;

    move-result-object v3

    .line 28
    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    .line 29
    invoke-virtual {p0}, Ls/c;->m()Lr/e;

    move-result-object v4

    if-eqz v4, :cond_a0

    .line 30
    iget-object v2, v4, Lr/e;->J:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    :cond_a0
    if-eqz v3, :cond_b0

    .line 31
    iget-object v4, p0, Ls/q;->h:Ls/g;

    .line 32
    iget-object v5, v4, Ls/g;->l:Ljava/util/List;

    invoke-interface {v5, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    iput v2, v4, Ls/g;->f:I

    .line 34
    iget-object v2, v3, Ls/g;->k:Ljava/util/List;

    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    :cond_b0
    invoke-virtual {p0, v0, v1}, Ls/q;->i(Lr/d;I)Ls/g;

    move-result-object v1

    .line 36
    invoke-virtual {v0}, Lr/d;->d()I

    move-result v0

    .line 37
    invoke-virtual {p0}, Ls/c;->n()Lr/e;

    move-result-object v2

    if-eqz v2, :cond_c4

    .line 38
    iget-object v0, v2, Lr/e;->L:Lr/d;

    invoke-virtual {v0}, Lr/d;->d()I

    move-result v0

    :cond_c4
    if-eqz v1, :cond_d5

    .line 39
    iget-object v2, p0, Ls/q;->i:Ls/g;

    neg-int v0, v0

    .line 40
    iget-object v3, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    iput v0, v2, Ls/g;->f:I

    .line 42
    iget-object v0, v1, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    :cond_d5
    :goto_d5
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iput-object p0, v0, Ls/g;->a:Ls/d;

    .line 44
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iput-object p0, v0, Ls/g;->a:Ls/d;

    return-void
.end method

.method public e()V
    .registers 3

    const/4 v0, 0x0

    .line 1
    :goto_1
    iget-object v1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_17

    .line 2
    iget-object v1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/q;

    .line 3
    invoke-virtual {v1}, Ls/q;->e()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_17
    return-void
.end method

.method public f()V
    .registers 3

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Ls/q;->c:Ls/n;

    .line 2
    iget-object v0, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_19

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/q;

    .line 3
    invoke-virtual {v1}, Ls/q;->f()V

    goto :goto_9

    :cond_19
    return-void
.end method

.method public j()J
    .registers 8

    .line 1
    iget-object v0, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    :goto_9
    if-ge v3, v0, :cond_27

    .line 2
    iget-object v4, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ls/q;

    .line 3
    iget-object v5, v4, Ls/q;->h:Ls/g;

    iget v5, v5, Ls/g;->f:I

    int-to-long v5, v5

    add-long/2addr v1, v5

    .line 4
    invoke-virtual {v4}, Ls/q;->j()J

    move-result-wide v5

    add-long/2addr v5, v1

    .line 5
    iget-object v1, v4, Ls/q;->i:Ls/g;

    iget v1, v1, Ls/g;->f:I

    int-to-long v1, v1

    add-long/2addr v1, v5

    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_27
    return-wide v1
.end method

.method public k()Z
    .registers 5

    .line 1
    iget-object v0, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_8
    if-ge v2, v0, :cond_1c

    .line 2
    iget-object v3, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls/q;

    .line 3
    invoke-virtual {v3}, Ls/q;->k()Z

    move-result v3

    if-nez v3, :cond_19

    return v1

    :cond_19
    add-int/lit8 v2, v2, 0x1

    goto :goto_8

    :cond_1c
    const/4 v0, 0x1

    return v0
.end method

.method public final m()Lr/e;
    .registers 5

    const/4 v0, 0x0

    .line 1
    :goto_1
    iget-object v1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_1d

    .line 2
    iget-object v1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/q;

    .line 3
    iget-object v1, v1, Ls/q;->b:Lr/e;

    .line 4
    iget v2, v1, Lr/e;->h0:I

    const/16 v3, 0x8

    if-eq v2, v3, :cond_1a

    return-object v1

    :cond_1a
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1d
    const/4 v0, 0x0

    return-object v0
.end method

.method public final n()Lr/e;
    .registers 5

    .line 1
    iget-object v0, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_8
    if-ltz v0, :cond_1e

    .line 2
    iget-object v1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/q;

    .line 3
    iget-object v1, v1, Ls/q;->b:Lr/e;

    .line 4
    iget v2, v1, Lr/e;->h0:I

    const/16 v3, 0x8

    if-eq v2, v3, :cond_1b

    return-object v1

    :cond_1b
    add-int/lit8 v0, v0, -0x1

    goto :goto_8

    :cond_1e
    const/4 v0, 0x0

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ChainRun "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2
    iget v1, p0, Ls/q;->f:I

    if-nez v1, :cond_e

    const-string v1, "horizontal : "

    goto :goto_10

    :cond_e
    const-string v1, "vertical : "

    :goto_10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    iget-object v1, p0, Ls/c;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_19
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_33

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls/q;

    const-string v3, "<"

    .line 4
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "> "

    .line 6
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_19

    .line 7
    :cond_33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
