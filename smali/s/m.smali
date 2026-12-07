###### Class s.m (s.m)
.class public Ls/m;
.super Ls/q;
.source "SourceFile"


# static fields
.field public static k:[I


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x2

    new-array v0, v0, [I

    .line 1
    sput-object v0, Ls/m;->k:[I

    return-void
.end method

.method public constructor <init>(Lr/e;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Ls/q;-><init>(Lr/e;)V

    .line 2
    iget-object p1, p0, Ls/q;->h:Ls/g;

    sget-object v0, Ls/g$a;->g:Ls/g$a;

    iput-object v0, p1, Ls/g;->e:Ls/g$a;

    .line 3
    iget-object p1, p0, Ls/q;->i:Ls/g;

    sget-object v0, Ls/g$a;->h:Ls/g$a;

    iput-object v0, p1, Ls/g;->e:Ls/g$a;

    const/4 p1, 0x0

    .line 4
    iput p1, p0, Ls/q;->f:I

    return-void
.end method


# virtual methods
.method public a(Ls/d;)V
    .registers 20

    move-object/from16 v8, p0

    .line 1
    iget v0, v8, Ls/q;->j:I

    invoke-static {v0}, Lp/g;->a(I)I

    move-result v0

    const/4 v9, 0x3

    const/4 v10, 0x0

    if-eq v0, v9, :cond_3ea

    .line 2
    iget-object v0, v8, Ls/q;->e:Ls/h;

    iget-boolean v1, v0, Ls/g;->j:Z

    const/high16 v11, 0x3f000000    # 0.5f

    const/4 v12, 0x1

    if-nez v1, :cond_2d2

    .line 3
    iget v1, v8, Ls/q;->d:I

    if-ne v1, v9, :cond_2d2

    .line 4
    iget-object v1, v8, Ls/q;->b:Lr/e;

    iget v2, v1, Lr/e;->q:I

    const/4 v3, 0x2

    if-eq v2, v3, :cond_2bb

    if-eq v2, v9, :cond_24

    goto/16 :goto_2d2

    .line 5
    :cond_24
    iget v2, v1, Lr/e;->r:I

    const/4 v3, -0x1

    if-eqz v2, :cond_5c

    if-ne v2, v9, :cond_2c

    goto :goto_5c

    .line 6
    :cond_2c
    iget v2, v1, Lr/e;->Y:I

    if-eq v2, v3, :cond_4b

    if-eqz v2, :cond_40

    if-eq v2, v12, :cond_36

    move v1, v10

    goto :goto_57

    .line 7
    :cond_36
    iget-object v2, v1, Lr/e;->e:Ls/o;

    iget-object v2, v2, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    int-to-float v2, v2

    .line 8
    iget v1, v1, Lr/e;->X:F

    goto :goto_54

    .line 9
    :cond_40
    iget-object v2, v1, Lr/e;->e:Ls/o;

    iget-object v2, v2, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    int-to-float v2, v2

    .line 10
    iget v1, v1, Lr/e;->X:F

    div-float/2addr v2, v1

    goto :goto_55

    .line 11
    :cond_4b
    iget-object v2, v1, Lr/e;->e:Ls/o;

    iget-object v2, v2, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    int-to-float v2, v2

    .line 12
    iget v1, v1, Lr/e;->X:F

    :goto_54
    mul-float/2addr v2, v1

    :goto_55
    add-float/2addr v2, v11

    float-to-int v1, v2

    .line 13
    :goto_57
    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    goto/16 :goto_2d2

    .line 14
    :cond_5c
    :goto_5c
    iget-object v0, v1, Lr/e;->e:Ls/o;

    iget-object v13, v0, Ls/q;->h:Ls/g;

    .line 15
    iget-object v14, v0, Ls/q;->i:Ls/g;

    .line 16
    iget-object v0, v1, Lr/e;->I:Lr/d;

    iget-object v0, v0, Lr/d;->f:Lr/d;

    if-eqz v0, :cond_6a

    move v0, v12

    goto :goto_6b

    :cond_6a
    move v0, v10

    .line 17
    :goto_6b
    iget-object v2, v1, Lr/e;->J:Lr/d;

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_73

    move v2, v12

    goto :goto_74

    :cond_73
    move v2, v10

    .line 18
    :goto_74
    iget-object v4, v1, Lr/e;->K:Lr/d;

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_7c

    move v4, v12

    goto :goto_7d

    :cond_7c
    move v4, v10

    .line 19
    :goto_7d
    iget-object v5, v1, Lr/e;->L:Lr/d;

    iget-object v5, v5, Lr/d;->f:Lr/d;

    if-eqz v5, :cond_85

    move v5, v12

    goto :goto_86

    :cond_85
    move v5, v10

    .line 20
    :goto_86
    iget v15, v1, Lr/e;->Y:I

    if-eqz v0, :cond_1c4

    if-eqz v2, :cond_1c4

    if-eqz v4, :cond_1c4

    if-eqz v5, :cond_1c4

    .line 21
    iget v7, v1, Lr/e;->X:F

    .line 22
    iget-boolean v0, v13, Ls/g;->j:Z

    if-eqz v0, :cond_f2

    iget-boolean v0, v14, Ls/g;->j:Z

    if-eqz v0, :cond_f2

    .line 23
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-boolean v1, v0, Ls/g;->c:Z

    if-eqz v1, :cond_f1

    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget-boolean v1, v1, Ls/g;->c:Z

    if-nez v1, :cond_a7

    goto :goto_f1

    .line 24
    :cond_a7
    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget-object v1, v8, Ls/q;->h:Ls/g;

    iget v1, v1, Ls/g;->f:I

    add-int v2, v0, v1

    .line 25
    iget-object v0, v8, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget v1, v1, Ls/g;->f:I

    sub-int v3, v0, v1

    .line 26
    iget v0, v13, Ls/g;->g:I

    iget v1, v13, Ls/g;->f:I

    add-int v4, v0, v1

    .line 27
    iget v0, v14, Ls/g;->g:I

    iget v1, v14, Ls/g;->f:I

    sub-int v5, v0, v1

    .line 28
    sget-object v9, Ls/m;->k:[I

    move-object/from16 v0, p0

    move-object v1, v9

    move v6, v7

    move v7, v15

    invoke-virtual/range {v0 .. v7}, Ls/m;->m([IIIIIFI)V

    .line 29
    iget-object v0, v8, Ls/q;->e:Ls/h;

    aget v1, v9, v10

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    .line 30
    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    aget v1, v9, v12

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    :cond_f1
    :goto_f1
    return-void

    .line 31
    :cond_f2
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-boolean v1, v0, Ls/g;->j:Z

    if-eqz v1, :cond_14f

    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget-boolean v2, v1, Ls/g;->j:Z

    if-eqz v2, :cond_14f

    .line 32
    iget-boolean v2, v13, Ls/g;->c:Z

    if-eqz v2, :cond_14e

    iget-boolean v2, v14, Ls/g;->c:Z

    if-nez v2, :cond_107

    goto :goto_14e

    .line 33
    :cond_107
    iget v2, v0, Ls/g;->g:I

    iget v0, v0, Ls/g;->f:I

    add-int/2addr v2, v0

    .line 34
    iget v0, v1, Ls/g;->g:I

    iget v1, v1, Ls/g;->f:I

    sub-int v3, v0, v1

    .line 35
    iget-object v0, v13, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget v1, v13, Ls/g;->f:I

    add-int v4, v0, v1

    .line 36
    iget-object v0, v14, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget v1, v14, Ls/g;->f:I

    sub-int v5, v0, v1

    .line 37
    sget-object v16, Ls/m;->k:[I

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    move v6, v7

    move/from16 v17, v7

    move v7, v15

    invoke-virtual/range {v0 .. v7}, Ls/m;->m([IIIIIFI)V

    .line 38
    iget-object v0, v8, Ls/q;->e:Ls/h;

    aget v1, v16, v10

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    .line 39
    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    aget v1, v16, v12

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    goto :goto_151

    :cond_14e
    :goto_14e
    return-void

    :cond_14f
    move/from16 v17, v7

    .line 40
    :goto_151
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-boolean v1, v0, Ls/g;->c:Z

    if-eqz v1, :cond_1c3

    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget-boolean v1, v1, Ls/g;->c:Z

    if-eqz v1, :cond_1c3

    iget-boolean v1, v13, Ls/g;->c:Z

    if-eqz v1, :cond_1c3

    iget-boolean v1, v14, Ls/g;->c:Z

    if-nez v1, :cond_166

    goto :goto_1c3

    .line 41
    :cond_166
    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget-object v1, v8, Ls/q;->h:Ls/g;

    iget v1, v1, Ls/g;->f:I

    add-int v2, v0, v1

    .line 42
    iget-object v0, v8, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget v1, v1, Ls/g;->f:I

    sub-int v3, v0, v1

    .line 43
    iget-object v0, v13, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget v1, v13, Ls/g;->f:I

    add-int v4, v0, v1

    .line 44
    iget-object v0, v14, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget v1, v14, Ls/g;->f:I

    sub-int v5, v0, v1

    .line 45
    sget-object v13, Ls/m;->k:[I

    move-object/from16 v0, p0

    move-object v1, v13

    move/from16 v6, v17

    move v7, v15

    invoke-virtual/range {v0 .. v7}, Ls/m;->m([IIIIIFI)V

    .line 46
    iget-object v0, v8, Ls/q;->e:Ls/h;

    aget v1, v13, v10

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    .line 47
    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    aget v1, v13, v12

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    goto/16 :goto_2d2

    :cond_1c3
    :goto_1c3
    return-void

    :cond_1c4
    if-eqz v0, :cond_246

    if-eqz v4, :cond_246

    .line 48
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-boolean v2, v0, Ls/g;->c:Z

    if-eqz v2, :cond_245

    iget-object v2, v8, Ls/q;->i:Ls/g;

    iget-boolean v2, v2, Ls/g;->c:Z

    if-nez v2, :cond_1d5

    goto :goto_245

    .line 49
    :cond_1d5
    iget v1, v1, Lr/e;->X:F

    .line 50
    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget-object v2, v8, Ls/q;->h:Ls/g;

    iget v2, v2, Ls/g;->f:I

    add-int/2addr v0, v2

    .line 51
    iget-object v2, v8, Ls/q;->i:Ls/g;

    iget-object v2, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls/g;

    iget v2, v2, Ls/g;->g:I

    iget-object v4, v8, Ls/q;->i:Ls/g;

    iget v4, v4, Ls/g;->f:I

    sub-int/2addr v2, v4

    if-eq v15, v3, :cond_222

    if-eqz v15, :cond_222

    if-eq v15, v12, :cond_1ff

    goto/16 :goto_2d2

    :cond_1ff
    sub-int/2addr v2, v0

    .line 52
    invoke-virtual {v8, v2, v10}, Ls/q;->g(II)I

    move-result v0

    int-to-float v2, v0

    div-float/2addr v2, v1

    add-float/2addr v2, v11

    float-to-int v2, v2

    .line 53
    invoke-virtual {v8, v2, v12}, Ls/q;->g(II)I

    move-result v3

    if-eq v2, v3, :cond_212

    int-to-float v0, v3

    mul-float/2addr v0, v1

    add-float/2addr v0, v11

    float-to-int v0, v0

    .line 54
    :cond_212
    iget-object v1, v8, Ls/q;->e:Ls/h;

    invoke-virtual {v1, v0}, Ls/h;->c(I)V

    .line 55
    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v3}, Ls/h;->c(I)V

    goto/16 :goto_2d2

    :cond_222
    sub-int/2addr v2, v0

    .line 56
    invoke-virtual {v8, v2, v10}, Ls/q;->g(II)I

    move-result v0

    int-to-float v2, v0

    mul-float/2addr v2, v1

    add-float/2addr v2, v11

    float-to-int v2, v2

    .line 57
    invoke-virtual {v8, v2, v12}, Ls/q;->g(II)I

    move-result v3

    if-eq v2, v3, :cond_235

    int-to-float v0, v3

    div-float/2addr v0, v1

    add-float/2addr v0, v11

    float-to-int v0, v0

    .line 58
    :cond_235
    iget-object v1, v8, Ls/q;->e:Ls/h;

    invoke-virtual {v1, v0}, Ls/h;->c(I)V

    .line 59
    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v3}, Ls/h;->c(I)V

    goto/16 :goto_2d2

    :cond_245
    :goto_245
    return-void

    :cond_246
    if-eqz v2, :cond_2d2

    if-eqz v5, :cond_2d2

    .line 60
    iget-boolean v0, v13, Ls/g;->c:Z

    if-eqz v0, :cond_2ba

    iget-boolean v0, v14, Ls/g;->c:Z

    if-nez v0, :cond_253

    goto :goto_2ba

    .line 61
    :cond_253
    iget v0, v1, Lr/e;->X:F

    .line 62
    iget-object v1, v13, Ls/g;->l:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/g;

    iget v1, v1, Ls/g;->g:I

    iget v2, v13, Ls/g;->f:I

    add-int/2addr v1, v2

    .line 63
    iget-object v2, v14, Ls/g;->l:Ljava/util/List;

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls/g;

    iget v2, v2, Ls/g;->g:I

    iget v4, v14, Ls/g;->f:I

    sub-int/2addr v2, v4

    if-eq v15, v3, :cond_298

    if-eqz v15, :cond_276

    if-eq v15, v12, :cond_298

    goto :goto_2d2

    :cond_276
    sub-int/2addr v2, v1

    .line 64
    invoke-virtual {v8, v2, v12}, Ls/q;->g(II)I

    move-result v1

    int-to-float v2, v1

    mul-float/2addr v2, v0

    add-float/2addr v2, v11

    float-to-int v2, v2

    .line 65
    invoke-virtual {v8, v2, v10}, Ls/q;->g(II)I

    move-result v3

    if-eq v2, v3, :cond_289

    int-to-float v1, v3

    div-float/2addr v1, v0

    add-float/2addr v1, v11

    float-to-int v1, v1

    .line 66
    :cond_289
    iget-object v0, v8, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v3}, Ls/h;->c(I)V

    .line 67
    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    goto :goto_2d2

    :cond_298
    sub-int/2addr v2, v1

    .line 68
    invoke-virtual {v8, v2, v12}, Ls/q;->g(II)I

    move-result v1

    int-to-float v2, v1

    div-float/2addr v2, v0

    add-float/2addr v2, v11

    float-to-int v2, v2

    .line 69
    invoke-virtual {v8, v2, v10}, Ls/q;->g(II)I

    move-result v3

    if-eq v2, v3, :cond_2ab

    int-to-float v1, v3

    mul-float/2addr v1, v0

    add-float/2addr v1, v11

    float-to-int v1, v1

    .line 70
    :cond_2ab
    iget-object v0, v8, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v3}, Ls/h;->c(I)V

    .line 71
    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    goto :goto_2d2

    :cond_2ba
    :goto_2ba
    return-void

    .line 72
    :cond_2bb
    iget-object v2, v1, Lr/e;->U:Lr/e;

    if-eqz v2, :cond_2d2

    .line 73
    iget-object v2, v2, Lr/e;->d:Ls/m;

    iget-object v2, v2, Ls/q;->e:Ls/h;

    iget-boolean v3, v2, Ls/g;->j:Z

    if-eqz v3, :cond_2d2

    .line 74
    iget v1, v1, Lr/e;->v:F

    .line 75
    iget v2, v2, Ls/g;->g:I

    int-to-float v2, v2

    mul-float/2addr v2, v1

    add-float/2addr v2, v11

    float-to-int v1, v2

    .line 76
    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    .line 77
    :cond_2d2
    :goto_2d2
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-boolean v1, v0, Ls/g;->c:Z

    if-eqz v1, :cond_3e9

    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget-boolean v2, v1, Ls/g;->c:Z

    if-nez v2, :cond_2e0

    goto/16 :goto_3e9

    .line 78
    :cond_2e0
    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_2ef

    iget-boolean v0, v1, Ls/g;->j:Z

    if-eqz v0, :cond_2ef

    iget-object v0, v8, Ls/q;->e:Ls/h;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_2ef

    return-void

    .line 79
    :cond_2ef
    iget-object v0, v8, Ls/q;->e:Ls/h;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-nez v0, :cond_337

    iget v0, v8, Ls/q;->d:I

    if-ne v0, v9, :cond_337

    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget v1, v0, Lr/e;->q:I

    if-nez v1, :cond_337

    .line 80
    invoke-virtual {v0}, Lr/e;->x()Z

    move-result v0

    if-nez v0, :cond_337

    .line 81
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    .line 82
    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget-object v1, v1, Ls/g;->l:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/g;

    .line 83
    iget v0, v0, Ls/g;->g:I

    iget-object v2, v8, Ls/q;->h:Ls/g;

    iget v3, v2, Ls/g;->f:I

    add-int/2addr v0, v3

    .line 84
    iget v1, v1, Ls/g;->g:I

    iget-object v3, v8, Ls/q;->i:Ls/g;

    iget v3, v3, Ls/g;->f:I

    add-int/2addr v1, v3

    sub-int v3, v1, v0

    .line 85
    invoke-virtual {v2, v0}, Ls/g;->c(I)V

    .line 86
    iget-object v0, v8, Ls/q;->i:Ls/g;

    invoke-virtual {v0, v1}, Ls/g;->c(I)V

    .line 87
    iget-object v0, v8, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v3}, Ls/h;->c(I)V

    return-void

    .line 88
    :cond_337
    iget-object v0, v8, Ls/q;->e:Ls/h;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-nez v0, :cond_399

    iget v0, v8, Ls/q;->d:I

    if-ne v0, v9, :cond_399

    iget v0, v8, Ls/q;->a:I

    if-ne v0, v12, :cond_399

    .line 89
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_399

    iget-object v0, v8, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_399

    .line 90
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    .line 91
    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget-object v1, v1, Ls/g;->l:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/g;

    .line 92
    iget v0, v0, Ls/g;->g:I

    iget-object v2, v8, Ls/q;->h:Ls/g;

    iget v2, v2, Ls/g;->f:I

    add-int/2addr v0, v2

    .line 93
    iget v1, v1, Ls/g;->g:I

    iget-object v2, v8, Ls/q;->i:Ls/g;

    iget v2, v2, Ls/g;->f:I

    add-int/2addr v1, v2

    sub-int/2addr v1, v0

    .line 94
    iget-object v0, v8, Ls/q;->e:Ls/h;

    iget v0, v0, Ls/h;->m:I

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 95
    iget-object v1, v8, Ls/q;->b:Lr/e;

    iget v2, v1, Lr/e;->u:I

    .line 96
    iget v1, v1, Lr/e;->t:I

    .line 97
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    if-lez v2, :cond_394

    .line 98
    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 99
    :cond_394
    iget-object v1, v8, Ls/q;->e:Ls/h;

    invoke-virtual {v1, v0}, Ls/h;->c(I)V

    .line 100
    :cond_399
    iget-object v0, v8, Ls/q;->e:Ls/h;

    iget-boolean v0, v0, Ls/g;->j:Z

    if-nez v0, :cond_3a0

    return-void

    .line 101
    :cond_3a0
    iget-object v0, v8, Ls/q;->h:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    .line 102
    iget-object v1, v8, Ls/q;->i:Ls/g;

    iget-object v1, v1, Ls/g;->l:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/g;

    .line 103
    iget v2, v0, Ls/g;->g:I

    iget-object v3, v8, Ls/q;->h:Ls/g;

    iget v4, v3, Ls/g;->f:I

    add-int/2addr v4, v2

    .line 104
    iget v5, v1, Ls/g;->g:I

    iget-object v6, v8, Ls/q;->i:Ls/g;

    iget v6, v6, Ls/g;->f:I

    add-int/2addr v6, v5

    .line 105
    iget-object v7, v8, Ls/q;->b:Lr/e;

    .line 106
    iget v7, v7, Lr/e;->e0:F

    if-ne v0, v1, :cond_3ca

    move v7, v11

    goto :goto_3cc

    :cond_3ca
    move v2, v4

    move v5, v6

    :goto_3cc
    sub-int/2addr v5, v2

    .line 107
    iget-object v0, v8, Ls/q;->e:Ls/h;

    iget v0, v0, Ls/g;->g:I

    sub-int/2addr v5, v0

    int-to-float v0, v2

    add-float/2addr v0, v11

    int-to-float v1, v5

    mul-float/2addr v1, v7

    add-float/2addr v1, v0

    float-to-int v0, v1

    .line 108
    invoke-virtual {v3, v0}, Ls/g;->c(I)V

    .line 109
    iget-object v0, v8, Ls/q;->i:Ls/g;

    iget-object v1, v8, Ls/q;->h:Ls/g;

    iget v1, v1, Ls/g;->g:I

    iget-object v2, v8, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    add-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ls/g;->c(I)V

    :cond_3e9
    :goto_3e9
    return-void

    .line 110
    :cond_3ea
    iget-object v0, v8, Ls/q;->b:Lr/e;

    iget-object v1, v0, Lr/e;->I:Lr/d;

    iget-object v0, v0, Lr/e;->K:Lr/d;

    invoke-virtual {v8, v1, v0, v10}, Ls/q;->l(Lr/d;Lr/d;I)V

    return-void
.end method

.method public d()V
    .registers 9

    .line 1
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-boolean v1, v0, Lr/e;->a:Z

    if-eqz v1, :cond_f

    .line 2
    iget-object v1, p0, Ls/q;->e:Ls/h;

    invoke-virtual {v0}, Lr/e;->r()I

    move-result v0

    invoke-virtual {v1, v0}, Ls/h;->c(I)V

    .line 3
    :cond_f
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-boolean v0, v0, Ls/g;->j:Z

    const/4 v1, 0x1

    const/4 v2, 0x4

    const/4 v3, 0x3

    if-nez v0, :cond_85

    .line 4
    iget-object v0, p0, Ls/q;->b:Lr/e;

    invoke-virtual {v0}, Lr/e;->m()I

    move-result v0

    iput v0, p0, Ls/q;->d:I

    if-eq v0, v3, :cond_bf

    if-ne v0, v2, :cond_75

    .line 5
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 6
    iget-object v0, v0, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_75

    .line 7
    invoke-virtual {v0}, Lr/e;->m()I

    move-result v4

    if-eq v4, v1, :cond_36

    .line 8
    invoke-virtual {v0}, Lr/e;->m()I

    move-result v4

    if-ne v4, v2, :cond_75

    .line 9
    :cond_36
    invoke-virtual {v0}, Lr/e;->r()I

    move-result v1

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->I:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    sub-int/2addr v1, v2

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->K:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    sub-int/2addr v1, v2

    .line 10
    iget-object v2, p0, Ls/q;->h:Ls/g;

    iget-object v3, v0, Lr/e;->d:Ls/m;

    iget-object v3, v3, Ls/q;->h:Ls/g;

    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget-object v4, v4, Lr/e;->I:Lr/d;

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    invoke-virtual {p0, v2, v3, v4}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 11
    iget-object v2, p0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Lr/e;->d:Ls/m;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->K:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    neg-int v3, v3

    invoke-virtual {p0, v2, v0, v3}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 12
    iget-object v0, p0, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    return-void

    .line 13
    :cond_75
    iget v0, p0, Ls/q;->d:I

    if-ne v0, v1, :cond_bf

    .line 14
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v4, p0, Ls/q;->b:Lr/e;

    invoke-virtual {v4}, Lr/e;->r()I

    move-result v4

    invoke-virtual {v0, v4}, Ls/h;->c(I)V

    goto :goto_bf

    .line 15
    :cond_85
    iget v0, p0, Ls/q;->d:I

    if-ne v0, v2, :cond_bf

    .line 16
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 17
    iget-object v0, v0, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_bf

    .line 18
    invoke-virtual {v0}, Lr/e;->m()I

    move-result v4

    if-eq v4, v1, :cond_9b

    .line 19
    invoke-virtual {v0}, Lr/e;->m()I

    move-result v4

    if-ne v4, v2, :cond_bf

    .line 20
    :cond_9b
    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, v0, Lr/e;->d:Ls/m;

    iget-object v2, v2, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->I:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 21
    iget-object v1, p0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Lr/e;->d:Ls/m;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->K:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {p0, v1, v0, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    return-void

    .line 22
    :cond_bf
    :goto_bf
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-boolean v4, v0, Ls/g;->j:Z

    const/4 v5, 0x0

    if-eqz v4, :cond_1ea

    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget-boolean v6, v4, Lr/e;->a:Z

    if-eqz v6, :cond_1ea

    .line 23
    iget-object v0, v4, Lr/e;->Q:[Lr/d;

    aget-object v2, v0, v5

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_152

    aget-object v2, v0, v1

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_152

    .line 24
    invoke-virtual {v4}, Lr/e;->x()Z

    move-result v0

    if-eqz v0, :cond_ff

    .line 25
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->Q:[Lr/d;

    aget-object v2, v2, v5

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    iput v2, v0, Ls/g;->f:I

    .line 26
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->Q:[Lr/d;

    aget-object v1, v2, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    iput v1, v0, Ls/g;->f:I

    goto/16 :goto_401

    .line 27
    :cond_ff
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->Q:[Lr/d;

    aget-object v0, v0, v5

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_123

    .line 28
    iget-object v2, p0, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v3, v3, v5

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    .line 29
    iget-object v4, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    iput v3, v2, Ls/g;->f:I

    .line 31
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    :cond_123
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->Q:[Lr/d;

    aget-object v0, v0, v1

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_148

    .line 33
    iget-object v2, p0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v3, v3, v1

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    neg-int v3, v3

    .line 34
    iget-object v4, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    iput v3, v2, Ls/g;->f:I

    .line 36
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    :cond_148
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iput-boolean v1, v0, Ls/g;->b:Z

    .line 38
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iput-boolean v1, v0, Ls/g;->b:Z

    goto/16 :goto_401

    .line 39
    :cond_152
    aget-object v2, v0, v5

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_185

    .line 40
    aget-object v0, v0, v5

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_401

    .line 41
    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->Q:[Lr/d;

    aget-object v2, v2, v5

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    .line 42
    iget-object v3, v1, Ls/g;->l:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    iput v2, v1, Ls/g;->f:I

    .line 44
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    invoke-virtual {p0, v0, v1, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    goto/16 :goto_401

    .line 46
    :cond_185
    aget-object v2, v0, v1

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_1ba

    .line 47
    aget-object v0, v0, v1

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_401

    .line 48
    iget-object v2, p0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v1, v3, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    .line 49
    iget-object v3, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    iput v1, v2, Ls/g;->f:I

    .line 51
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v1, p0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    neg-int v2, v2

    invoke-virtual {p0, v0, v1, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    goto/16 :goto_401

    .line 53
    :cond_1ba
    instance-of v0, v4, Lr/h;

    if-nez v0, :cond_401

    .line 54
    iget-object v0, v4, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_401

    .line 55
    sget-object v0, Lr/d$a;->i:Lr/d$a;

    .line 56
    invoke-virtual {v4, v0}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    iget-object v0, v0, Lr/d;->f:Lr/d;

    if-nez v0, :cond_401

    .line 57
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 58
    iget-object v1, v0, Lr/e;->U:Lr/e;

    .line 59
    iget-object v1, v1, Lr/e;->d:Ls/m;

    iget-object v1, v1, Ls/q;->h:Ls/g;

    .line 60
    iget-object v2, p0, Ls/q;->h:Ls/g;

    invoke-virtual {v0}, Lr/e;->s()I

    move-result v0

    invoke-virtual {p0, v2, v1, v0}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 61
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    invoke-virtual {p0, v0, v1, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    goto/16 :goto_401

    .line 62
    :cond_1ea
    iget v4, p0, Ls/q;->d:I

    if-ne v4, v3, :cond_318

    .line 63
    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget v6, v4, Lr/e;->q:I

    const/4 v7, 0x2

    if-eq v6, v7, :cond_2ef

    if-eq v6, v3, :cond_1f9

    goto/16 :goto_318

    .line 64
    :cond_1f9
    iget v6, v4, Lr/e;->r:I

    if-ne v6, v3, :cond_29e

    .line 65
    iget-object v3, p0, Ls/q;->h:Ls/g;

    iput-object p0, v3, Ls/g;->a:Ls/d;

    .line 66
    iget-object v3, p0, Ls/q;->i:Ls/g;

    iput-object p0, v3, Ls/g;->a:Ls/d;

    .line 67
    iget-object v3, v4, Lr/e;->e:Ls/o;

    iget-object v6, v3, Ls/q;->h:Ls/g;

    iput-object p0, v6, Ls/g;->a:Ls/d;

    .line 68
    iget-object v3, v3, Ls/q;->i:Ls/g;

    iput-object p0, v3, Ls/g;->a:Ls/d;

    .line 69
    iput-object p0, v0, Ls/g;->a:Ls/d;

    .line 70
    invoke-virtual {v4}, Lr/e;->y()Z

    move-result v0

    if-eqz v0, :cond_26b

    .line 71
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v3, v0, Ls/q;->e:Ls/h;

    iput-object p0, v3, Ls/g;->a:Ls/d;

    .line 74
    iget-object v3, p0, Ls/q;->e:Ls/h;

    iget-object v3, v3, Ls/g;->l:Ljava/util/List;

    iget-object v0, v0, Ls/q;->h:Ls/g;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->i:Ls/g;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->h:Ls/g;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_318

    .line 78
    :cond_26b
    iget-object v0, p0, Ls/q;->b:Lr/e;

    invoke-virtual {v0}, Lr/e;->x()Z

    move-result v0

    if-eqz v0, :cond_28f

    .line 79
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_318

    .line 81
    :cond_28f
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_318

    .line 82
    :cond_29e
    iget-object v3, v4, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->e:Ls/h;

    .line 83
    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    iget-object v0, v3, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->h:Ls/g;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 87
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iput-boolean v1, v0, Ls/g;->b:Z

    .line 88
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->h:Ls/g;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 89
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->i:Ls/g;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_318

    .line 92
    :cond_2ef
    iget-object v3, v4, Lr/e;->U:Lr/e;

    if-nez v3, :cond_2f4

    goto :goto_318

    .line 93
    :cond_2f4
    iget-object v3, v3, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->e:Ls/h;

    .line 94
    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    iget-object v0, v3, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iput-boolean v1, v0, Ls/g;->b:Z

    .line 97
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->h:Ls/g;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v3, p0, Ls/q;->i:Ls/g;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    :cond_318
    :goto_318
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v3, v0, Lr/e;->Q:[Lr/d;

    aget-object v4, v3, v5

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_381

    aget-object v4, v3, v1

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_381

    .line 100
    invoke-virtual {v0}, Lr/e;->x()Z

    move-result v0

    if-eqz v0, :cond_34d

    .line 101
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->Q:[Lr/d;

    aget-object v2, v2, v5

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    iput v2, v0, Ls/g;->f:I

    .line 102
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->Q:[Lr/d;

    aget-object v1, v2, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    iput v1, v0, Ls/g;->f:I

    goto/16 :goto_401

    .line 103
    :cond_34d
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->Q:[Lr/d;

    aget-object v0, v0, v5

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    .line 104
    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v1, v3, v1

    invoke-virtual {p0, v1}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v1

    if-eqz v0, :cond_36f

    .line 105
    iget-object v3, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v3, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_36f

    .line 107
    invoke-virtual {p0, p0}, Ls/m;->a(Ls/d;)V

    :cond_36f
    if-eqz v1, :cond_37d

    .line 108
    iget-object v0, v1, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 109
    iget-boolean v0, v1, Ls/g;->j:Z

    if-eqz v0, :cond_37d

    .line 110
    invoke-virtual {p0, p0}, Ls/m;->a(Ls/d;)V

    .line 111
    :cond_37d
    iput v2, p0, Ls/q;->j:I

    goto/16 :goto_401

    .line 112
    :cond_381
    aget-object v2, v3, v5

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_3b1

    .line 113
    aget-object v0, v3, v5

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_401

    .line 114
    iget-object v2, p0, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v3, v3, v5

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    .line 115
    iget-object v4, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 116
    iput v3, v2, Ls/g;->f:I

    .line 117
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 118
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-virtual {p0, v0, v2, v1, v3}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    goto :goto_401

    .line 119
    :cond_3b1
    aget-object v2, v3, v1

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_3e3

    .line 120
    aget-object v0, v3, v1

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_401

    .line 121
    iget-object v2, p0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v1, v3, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    .line 122
    iget-object v3, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    iput v1, v2, Ls/g;->f:I

    .line 124
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v1, p0, Ls/q;->i:Ls/g;

    const/4 v2, -0x1

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-virtual {p0, v0, v1, v2, v3}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    goto :goto_401

    .line 126
    :cond_3e3
    instance-of v2, v0, Lr/h;

    if-nez v2, :cond_401

    .line 127
    iget-object v2, v0, Lr/e;->U:Lr/e;

    if-eqz v2, :cond_401

    .line 128
    iget-object v2, v2, Lr/e;->d:Ls/m;

    iget-object v2, v2, Ls/q;->h:Ls/g;

    .line 129
    iget-object v3, p0, Ls/q;->h:Ls/g;

    invoke-virtual {v0}, Lr/e;->s()I

    move-result v0

    invoke-virtual {p0, v3, v2, v0}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 130
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-virtual {p0, v0, v2, v1, v3}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    :cond_401
    :goto_401
    return-void
.end method

.method public e()V
    .registers 3

    .line 1
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-boolean v1, v0, Ls/g;->j:Z

    if-eqz v1, :cond_c

    .line 2
    iget-object v1, p0, Ls/q;->b:Lr/e;

    iget v0, v0, Ls/g;->g:I

    .line 3
    iput v0, v1, Lr/e;->Z:I

    :cond_c
    return-void
.end method

.method public f()V
    .registers 2

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Ls/q;->c:Ls/n;

    .line 2
    iget-object v0, p0, Ls/q;->h:Ls/g;

    invoke-virtual {v0}, Ls/g;->b()V

    .line 3
    iget-object v0, p0, Ls/q;->i:Ls/g;

    invoke-virtual {v0}, Ls/g;->b()V

    .line 4
    iget-object v0, p0, Ls/q;->e:Ls/h;

    invoke-virtual {v0}, Ls/g;->b()V

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Ls/q;->g:Z

    return-void
.end method

.method public k()Z
    .registers 4

    .line 1
    iget v0, p0, Ls/q;->d:I

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-ne v0, v1, :cond_f

    .line 2
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget v0, v0, Lr/e;->q:I

    if-nez v0, :cond_d

    return v2

    :cond_d
    const/4 v0, 0x0

    return v0

    :cond_f
    return v2
.end method

.method public final m([IIIIIFI)V
    .registers 10

    sub-int/2addr p3, p2

    sub-int/2addr p5, p4

    const/4 p2, -0x1

    const/4 p4, 0x0

    const/high16 v0, 0x3f000000    # 0.5f

    const/4 v1, 0x1

    if-eq p7, p2, :cond_20

    if-eqz p7, :cond_17

    if-eq p7, v1, :cond_e

    goto :goto_35

    :cond_e
    int-to-float p2, p3

    mul-float/2addr p2, p6

    add-float/2addr p2, v0

    float-to-int p2, p2

    .line 1
    aput p3, p1, p4

    .line 2
    aput p2, p1, v1

    goto :goto_35

    :cond_17
    int-to-float p2, p5

    mul-float/2addr p2, p6

    add-float/2addr p2, v0

    float-to-int p2, p2

    .line 3
    aput p2, p1, p4

    .line 4
    aput p5, p1, v1

    goto :goto_35

    :cond_20
    int-to-float p2, p5

    mul-float/2addr p2, p6

    add-float/2addr p2, v0

    float-to-int p2, p2

    int-to-float p7, p3

    div-float/2addr p7, p6

    add-float/2addr p7, v0

    float-to-int p6, p7

    if-gt p2, p3, :cond_2f

    .line 5
    aput p2, p1, p4

    .line 6
    aput p5, p1, v1

    goto :goto_35

    :cond_2f
    if-gt p6, p5, :cond_35

    .line 7
    aput p3, p1, p4

    .line 8
    aput p6, p1, v1

    :cond_35
    :goto_35
    return-void
.end method

.method public n()V
    .registers 3

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Ls/q;->g:Z

    .line 2
    iget-object v1, p0, Ls/q;->h:Ls/g;

    invoke-virtual {v1}, Ls/g;->b()V

    .line 3
    iget-object v1, p0, Ls/q;->h:Ls/g;

    iput-boolean v0, v1, Ls/g;->j:Z

    .line 4
    iget-object v1, p0, Ls/q;->i:Ls/g;

    invoke-virtual {v1}, Ls/g;->b()V

    .line 5
    iget-object v1, p0, Ls/q;->i:Ls/g;

    iput-boolean v0, v1, Ls/g;->j:Z

    .line 6
    iget-object v1, p0, Ls/q;->e:Ls/h;

    iput-boolean v0, v1, Ls/g;->j:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    const-string v0, "HorizontalRun "

    .line 1
    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ls/q;->b:Lr/e;

    .line 2
    iget-object v1, v1, Lr/e;->i0:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
