###### Class s.o (s.o)
.class public Ls/o;
.super Ls/q;
.source "SourceFile"


# instance fields
.field public k:Ls/g;

.field public l:Ls/h;


# direct methods
.method public constructor <init>(Lr/e;)V
    .registers 4

    .line 1
    invoke-direct {p0, p1}, Ls/q;-><init>(Lr/e;)V

    .line 2
    new-instance p1, Ls/g;

    invoke-direct {p1, p0}, Ls/g;-><init>(Ls/q;)V

    iput-object p1, p0, Ls/o;->k:Ls/g;

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Ls/o;->l:Ls/h;

    .line 4
    iget-object v0, p0, Ls/q;->h:Ls/g;

    sget-object v1, Ls/g$a;->i:Ls/g$a;

    iput-object v1, v0, Ls/g;->e:Ls/g$a;

    .line 5
    iget-object v0, p0, Ls/q;->i:Ls/g;

    sget-object v1, Ls/g$a;->j:Ls/g$a;

    iput-object v1, v0, Ls/g;->e:Ls/g$a;

    .line 6
    sget-object v0, Ls/g$a;->k:Ls/g$a;

    iput-object v0, p1, Ls/g;->e:Ls/g$a;

    const/4 p1, 0x1

    .line 7
    iput p1, p0, Ls/q;->f:I

    return-void
.end method


# virtual methods
.method public a(Ls/d;)V
    .registers 10

    .line 1
    iget p1, p0, Ls/q;->j:I

    invoke-static {p1}, Lp/g;->a(I)I

    move-result p1

    const/4 v0, 0x3

    const/4 v1, 0x1

    if-eq p1, v0, :cond_184

    .line 2
    iget-object p1, p0, Ls/q;->e:Ls/h;

    iget-boolean v2, p1, Ls/g;->c:Z

    const/high16 v3, 0x3f000000    # 0.5f

    const/4 v4, 0x0

    if-eqz v2, :cond_68

    iget-boolean v2, p1, Ls/g;->j:Z

    if-nez v2, :cond_68

    .line 3
    iget v2, p0, Ls/q;->d:I

    if-ne v2, v0, :cond_68

    .line 4
    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget v5, v2, Lr/e;->r:I

    const/4 v6, 0x2

    if-eq v5, v6, :cond_51

    if-eq v5, v0, :cond_25

    goto :goto_68

    .line 5
    :cond_25
    iget-object v5, v2, Lr/e;->d:Ls/m;

    iget-object v5, v5, Ls/q;->e:Ls/h;

    iget-boolean v6, v5, Ls/g;->j:Z

    if-eqz v6, :cond_68

    .line 6
    iget v6, v2, Lr/e;->Y:I

    const/4 v7, -0x1

    if-eq v6, v7, :cond_45

    if-eqz v6, :cond_3e

    if-eq v6, v1, :cond_38

    move v2, v4

    goto :goto_4d

    .line 7
    :cond_38
    iget v5, v5, Ls/g;->g:I

    int-to-float v5, v5

    .line 8
    iget v2, v2, Lr/e;->X:F

    goto :goto_4a

    .line 9
    :cond_3e
    iget v5, v5, Ls/g;->g:I

    int-to-float v5, v5

    .line 10
    iget v2, v2, Lr/e;->X:F

    mul-float/2addr v5, v2

    goto :goto_4b

    .line 11
    :cond_45
    iget v5, v5, Ls/g;->g:I

    int-to-float v5, v5

    .line 12
    iget v2, v2, Lr/e;->X:F

    :goto_4a
    div-float/2addr v5, v2

    :goto_4b
    add-float/2addr v5, v3

    float-to-int v2, v5

    .line 13
    :goto_4d
    invoke-virtual {p1, v2}, Ls/h;->c(I)V

    goto :goto_68

    .line 14
    :cond_51
    iget-object v5, v2, Lr/e;->U:Lr/e;

    if-eqz v5, :cond_68

    .line 15
    iget-object v5, v5, Lr/e;->e:Ls/o;

    iget-object v5, v5, Ls/q;->e:Ls/h;

    iget-boolean v6, v5, Ls/g;->j:Z

    if-eqz v6, :cond_68

    .line 16
    iget v2, v2, Lr/e;->y:F

    .line 17
    iget v5, v5, Ls/g;->g:I

    int-to-float v5, v5

    mul-float/2addr v5, v2

    add-float/2addr v5, v3

    float-to-int v2, v5

    .line 18
    invoke-virtual {p1, v2}, Ls/h;->c(I)V

    .line 19
    :cond_68
    :goto_68
    iget-object p1, p0, Ls/q;->h:Ls/g;

    iget-boolean v2, p1, Ls/g;->c:Z

    if-eqz v2, :cond_183

    iget-object v2, p0, Ls/q;->i:Ls/g;

    iget-boolean v5, v2, Ls/g;->c:Z

    if-nez v5, :cond_76

    goto/16 :goto_183

    .line 20
    :cond_76
    iget-boolean p1, p1, Ls/g;->j:Z

    if-eqz p1, :cond_85

    iget-boolean p1, v2, Ls/g;->j:Z

    if-eqz p1, :cond_85

    iget-object p1, p0, Ls/q;->e:Ls/h;

    iget-boolean p1, p1, Ls/g;->j:Z

    if-eqz p1, :cond_85

    return-void

    .line 21
    :cond_85
    iget-object p1, p0, Ls/q;->e:Ls/h;

    iget-boolean p1, p1, Ls/g;->j:Z

    if-nez p1, :cond_cd

    iget p1, p0, Ls/q;->d:I

    if-ne p1, v0, :cond_cd

    iget-object p1, p0, Ls/q;->b:Lr/e;

    iget v2, p1, Lr/e;->q:I

    if-nez v2, :cond_cd

    .line 22
    invoke-virtual {p1}, Lr/e;->y()Z

    move-result p1

    if-nez p1, :cond_cd

    .line 23
    iget-object p1, p0, Ls/q;->h:Ls/g;

    iget-object p1, p1, Ls/g;->l:Ljava/util/List;

    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls/g;

    .line 24
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    .line 25
    iget p1, p1, Ls/g;->g:I

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget v2, v1, Ls/g;->f:I

    add-int/2addr p1, v2

    .line 26
    iget v0, v0, Ls/g;->g:I

    iget-object v2, p0, Ls/q;->i:Ls/g;

    iget v2, v2, Ls/g;->f:I

    add-int/2addr v0, v2

    sub-int v2, v0, p1

    .line 27
    invoke-virtual {v1, p1}, Ls/g;->c(I)V

    .line 28
    iget-object p1, p0, Ls/q;->i:Ls/g;

    invoke-virtual {p1, v0}, Ls/g;->c(I)V

    .line 29
    iget-object p1, p0, Ls/q;->e:Ls/h;

    invoke-virtual {p1, v2}, Ls/h;->c(I)V

    return-void

    .line 30
    :cond_cd
    iget-object p1, p0, Ls/q;->e:Ls/h;

    iget-boolean p1, p1, Ls/g;->j:Z

    if-nez p1, :cond_11f

    iget p1, p0, Ls/q;->d:I

    if-ne p1, v0, :cond_11f

    iget p1, p0, Ls/q;->a:I

    if-ne p1, v1, :cond_11f

    .line 31
    iget-object p1, p0, Ls/q;->h:Ls/g;

    iget-object p1, p1, Ls/g;->l:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_11f

    iget-object p1, p0, Ls/q;->i:Ls/g;

    iget-object p1, p1, Ls/g;->l:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_11f

    .line 32
    iget-object p1, p0, Ls/q;->h:Ls/g;

    iget-object p1, p1, Ls/g;->l:Ljava/util/List;

    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls/g;

    .line 33
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    .line 34
    iget p1, p1, Ls/g;->g:I

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget v1, v1, Ls/g;->f:I

    add-int/2addr p1, v1

    .line 35
    iget v0, v0, Ls/g;->g:I

    iget-object v1, p0, Ls/q;->i:Ls/g;

    iget v1, v1, Ls/g;->f:I

    add-int/2addr v0, v1

    sub-int/2addr v0, p1

    .line 36
    iget-object p1, p0, Ls/q;->e:Ls/h;

    iget v1, p1, Ls/h;->m:I

    if-ge v0, v1, :cond_11c

    .line 37
    invoke-virtual {p1, v0}, Ls/h;->c(I)V

    goto :goto_11f

    .line 38
    :cond_11c
    invoke-virtual {p1, v1}, Ls/h;->c(I)V

    .line 39
    :cond_11f
    :goto_11f
    iget-object p1, p0, Ls/q;->e:Ls/h;

    iget-boolean p1, p1, Ls/g;->j:Z

    if-nez p1, :cond_126

    return-void

    .line 40
    :cond_126
    iget-object p1, p0, Ls/q;->h:Ls/g;

    iget-object p1, p1, Ls/g;->l:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_183

    iget-object p1, p0, Ls/q;->i:Ls/g;

    iget-object p1, p1, Ls/g;->l:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_183

    .line 41
    iget-object p1, p0, Ls/q;->h:Ls/g;

    iget-object p1, p1, Ls/g;->l:Ljava/util/List;

    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls/g;

    .line 42
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/g;

    .line 43
    iget v1, p1, Ls/g;->g:I

    iget-object v2, p0, Ls/q;->h:Ls/g;

    iget v4, v2, Ls/g;->f:I

    add-int/2addr v4, v1

    .line 44
    iget v5, v0, Ls/g;->g:I

    iget-object v6, p0, Ls/q;->i:Ls/g;

    iget v6, v6, Ls/g;->f:I

    add-int/2addr v6, v5

    .line 45
    iget-object v7, p0, Ls/q;->b:Lr/e;

    .line 46
    iget v7, v7, Lr/e;->f0:F

    if-ne p1, v0, :cond_164

    move v7, v3

    goto :goto_166

    :cond_164
    move v1, v4

    move v5, v6

    :goto_166
    sub-int/2addr v5, v1

    .line 47
    iget-object p1, p0, Ls/q;->e:Ls/h;

    iget p1, p1, Ls/g;->g:I

    sub-int/2addr v5, p1

    int-to-float p1, v1

    add-float/2addr p1, v3

    int-to-float v0, v5

    mul-float/2addr v0, v7

    add-float/2addr v0, p1

    float-to-int p1, v0

    .line 48
    invoke-virtual {v2, p1}, Ls/g;->c(I)V

    .line 49
    iget-object p1, p0, Ls/q;->i:Ls/g;

    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget v0, v0, Ls/g;->g:I

    iget-object v1, p0, Ls/q;->e:Ls/h;

    iget v1, v1, Ls/g;->g:I

    add-int/2addr v0, v1

    invoke-virtual {p1, v0}, Ls/g;->c(I)V

    :cond_183
    :goto_183
    return-void

    .line 50
    :cond_184
    iget-object p1, p0, Ls/q;->b:Lr/e;

    iget-object v0, p1, Lr/e;->J:Lr/d;

    iget-object p1, p1, Lr/e;->L:Lr/d;

    invoke-virtual {p0, v0, p1, v1}, Ls/q;->l(Lr/d;Lr/d;I)V

    return-void
.end method

.method public d()V
    .registers 10

    .line 1
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-boolean v1, v0, Lr/e;->a:Z

    if-eqz v1, :cond_f

    .line 2
    iget-object v1, p0, Ls/q;->e:Ls/h;

    invoke-virtual {v0}, Lr/e;->l()I

    move-result v0

    invoke-virtual {v1, v0}, Ls/h;->c(I)V

    .line 3
    :cond_f
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-boolean v0, v0, Ls/g;->j:Z

    const/4 v1, 0x3

    const/4 v2, 0x1

    const/4 v3, 0x4

    if-nez v0, :cond_8e

    .line 4
    iget-object v0, p0, Ls/q;->b:Lr/e;

    invoke-virtual {v0}, Lr/e;->q()I

    move-result v0

    iput v0, p0, Ls/q;->d:I

    .line 5
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 6
    iget-boolean v0, v0, Lr/e;->D:Z

    if-eqz v0, :cond_2d

    .line 7
    new-instance v0, Ls/a;

    invoke-direct {v0, p0}, Ls/a;-><init>(Ls/q;)V

    iput-object v0, p0, Ls/o;->l:Ls/h;

    .line 8
    :cond_2d
    iget v0, p0, Ls/q;->d:I

    if-eq v0, v1, :cond_c2

    if-ne v0, v3, :cond_7e

    .line 9
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 10
    iget-object v0, v0, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_7e

    .line 11
    invoke-virtual {v0}, Lr/e;->q()I

    move-result v4

    if-ne v4, v2, :cond_7e

    .line 12
    invoke-virtual {v0}, Lr/e;->l()I

    move-result v1

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->J:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    sub-int/2addr v1, v2

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->L:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    sub-int/2addr v1, v2

    .line 13
    iget-object v2, p0, Ls/q;->h:Ls/g;

    iget-object v3, v0, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->h:Ls/g;

    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget-object v4, v4, Lr/e;->J:Lr/d;

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    invoke-virtual {p0, v2, v3, v4}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 14
    iget-object v2, p0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->L:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    neg-int v3, v3

    invoke-virtual {p0, v2, v0, v3}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 15
    iget-object v0, p0, Ls/q;->e:Ls/h;

    invoke-virtual {v0, v1}, Ls/h;->c(I)V

    return-void

    .line 16
    :cond_7e
    iget v0, p0, Ls/q;->d:I

    if-ne v0, v2, :cond_c2

    .line 17
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v4, p0, Ls/q;->b:Lr/e;

    invoke-virtual {v4}, Lr/e;->l()I

    move-result v4

    invoke-virtual {v0, v4}, Ls/h;->c(I)V

    goto :goto_c2

    .line 18
    :cond_8e
    iget v0, p0, Ls/q;->d:I

    if-ne v0, v3, :cond_c2

    .line 19
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 20
    iget-object v0, v0, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_c2

    .line 21
    invoke-virtual {v0}, Lr/e;->q()I

    move-result v4

    if-ne v4, v2, :cond_c2

    .line 22
    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, v0, Lr/e;->e:Ls/o;

    iget-object v2, v2, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->J:Lr/d;

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 23
    iget-object v1, p0, Ls/q;->i:Ls/g;

    iget-object v0, v0, Lr/e;->e:Ls/o;

    iget-object v0, v0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->L:Lr/d;

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {p0, v1, v0, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    return-void

    .line 24
    :cond_c2
    :goto_c2
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-boolean v4, v0, Ls/g;->j:Z

    const/4 v5, 0x0

    const/4 v6, 0x2

    if-eqz v4, :cond_25e

    iget-object v7, p0, Ls/q;->b:Lr/e;

    iget-boolean v8, v7, Lr/e;->a:Z

    if-eqz v8, :cond_25e

    .line 25
    iget-object v0, v7, Lr/e;->Q:[Lr/d;

    aget-object v4, v0, v6

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_164

    aget-object v4, v0, v1

    iget-object v4, v4, Lr/d;->f:Lr/d;

    if-eqz v4, :cond_164

    .line 26
    invoke-virtual {v7}, Lr/e;->y()Z

    move-result v0

    if-eqz v0, :cond_102

    .line 27
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->Q:[Lr/d;

    aget-object v2, v2, v6

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    iput v2, v0, Ls/g;->f:I

    .line 28
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->Q:[Lr/d;

    aget-object v1, v2, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    iput v1, v0, Ls/g;->f:I

    goto :goto_153

    .line 29
    :cond_102
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->Q:[Lr/d;

    aget-object v0, v0, v6

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_126

    .line 30
    iget-object v3, p0, Ls/q;->h:Ls/g;

    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget-object v4, v4, Lr/e;->Q:[Lr/d;

    aget-object v4, v4, v6

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    .line 31
    iget-object v5, v3, Ls/g;->l:Ljava/util/List;

    invoke-interface {v5, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    iput v4, v3, Ls/g;->f:I

    .line 33
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    :cond_126
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->Q:[Lr/d;

    aget-object v0, v0, v1

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_14b

    .line 35
    iget-object v3, p0, Ls/q;->i:Ls/g;

    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget-object v4, v4, Lr/e;->Q:[Lr/d;

    aget-object v1, v4, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    .line 36
    iget-object v4, v3, Ls/g;->l:Ljava/util/List;

    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    iput v1, v3, Ls/g;->f:I

    .line 38
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    :cond_14b
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iput-boolean v2, v0, Ls/g;->b:Z

    .line 40
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iput-boolean v2, v0, Ls/g;->b:Z

    .line 41
    :goto_153
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 42
    iget-boolean v1, v0, Lr/e;->D:Z

    if-eqz v1, :cond_493

    .line 43
    iget-object v1, p0, Ls/o;->k:Ls/g;

    iget-object v2, p0, Ls/q;->h:Ls/g;

    .line 44
    iget v0, v0, Lr/e;->b0:I

    .line 45
    invoke-virtual {p0, v1, v2, v0}, Ls/q;->b(Ls/g;Ls/g;I)V

    goto/16 :goto_493

    .line 46
    :cond_164
    aget-object v2, v0, v6

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_1a6

    .line 47
    aget-object v0, v0, v6

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_493

    .line 48
    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    iget-object v2, v2, Lr/e;->Q:[Lr/d;

    aget-object v2, v2, v6

    invoke-virtual {v2}, Lr/d;->d()I

    move-result v2

    .line 49
    iget-object v3, v1, Ls/g;->l:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    iput v2, v1, Ls/g;->f:I

    .line 51
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    invoke-virtual {p0, v0, v1, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 53
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 54
    iget-boolean v1, v0, Lr/e;->D:Z

    if-eqz v1, :cond_493

    .line 55
    iget-object v1, p0, Ls/o;->k:Ls/g;

    iget-object v2, p0, Ls/q;->h:Ls/g;

    .line 56
    iget v0, v0, Lr/e;->b0:I

    .line 57
    invoke-virtual {p0, v1, v2, v0}, Ls/q;->b(Ls/g;Ls/g;I)V

    goto/16 :goto_493

    .line 58
    :cond_1a6
    aget-object v2, v0, v1

    iget-object v2, v2, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_1ea

    .line 59
    aget-object v0, v0, v1

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_1d9

    .line 60
    iget-object v2, p0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v1, v3, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    .line 61
    iget-object v3, v2, Ls/g;->l:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    iput v1, v2, Ls/g;->f:I

    .line 63
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 64
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v1, p0, Ls/q;->i:Ls/g;

    iget-object v2, p0, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    neg-int v2, v2

    invoke-virtual {p0, v0, v1, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 65
    :cond_1d9
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 66
    iget-boolean v1, v0, Lr/e;->D:Z

    if-eqz v1, :cond_493

    .line 67
    iget-object v1, p0, Ls/o;->k:Ls/g;

    iget-object v2, p0, Ls/q;->h:Ls/g;

    .line 68
    iget v0, v0, Lr/e;->b0:I

    .line 69
    invoke-virtual {p0, v1, v2, v0}, Ls/q;->b(Ls/g;Ls/g;I)V

    goto/16 :goto_493

    .line 70
    :cond_1ea
    aget-object v1, v0, v3

    iget-object v1, v1, Lr/d;->f:Lr/d;

    if-eqz v1, :cond_21f

    .line 71
    aget-object v0, v0, v3

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_493

    .line 72
    iget-object v1, p0, Ls/o;->k:Ls/g;

    .line 73
    iget-object v2, v1, Ls/g;->l:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    iput v5, v1, Ls/g;->f:I

    .line 75
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v1, p0, Ls/o;->k:Ls/g;

    iget-object v2, p0, Ls/q;->b:Lr/e;

    .line 77
    iget v2, v2, Lr/e;->b0:I

    neg-int v2, v2

    .line 78
    invoke-virtual {p0, v0, v1, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 79
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    invoke-virtual {p0, v0, v1, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    goto/16 :goto_493

    .line 80
    :cond_21f
    instance-of v0, v7, Lr/h;

    if-nez v0, :cond_493

    .line 81
    iget-object v0, v7, Lr/e;->U:Lr/e;

    if-eqz v0, :cond_493

    .line 82
    sget-object v0, Lr/d$a;->i:Lr/d$a;

    .line 83
    invoke-virtual {v7, v0}, Lr/e;->i(Lr/d$a;)Lr/d;

    move-result-object v0

    iget-object v0, v0, Lr/d;->f:Lr/d;

    if-nez v0, :cond_493

    .line 84
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 85
    iget-object v1, v0, Lr/e;->U:Lr/e;

    .line 86
    iget-object v1, v1, Lr/e;->e:Ls/o;

    iget-object v1, v1, Ls/q;->h:Ls/g;

    .line 87
    iget-object v2, p0, Ls/q;->h:Ls/g;

    invoke-virtual {v0}, Lr/e;->t()I

    move-result v0

    invoke-virtual {p0, v2, v1, v0}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 88
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v2, p0, Ls/q;->e:Ls/h;

    iget v2, v2, Ls/g;->g:I

    invoke-virtual {p0, v0, v1, v2}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 89
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 90
    iget-boolean v1, v0, Lr/e;->D:Z

    if-eqz v1, :cond_493

    .line 91
    iget-object v1, p0, Ls/o;->k:Ls/g;

    iget-object v2, p0, Ls/q;->h:Ls/g;

    .line 92
    iget v0, v0, Lr/e;->b0:I

    .line 93
    invoke-virtual {p0, v1, v2, v0}, Ls/q;->b(Ls/g;Ls/g;I)V

    goto/16 :goto_493

    :cond_25e
    if-nez v4, :cond_2cb

    .line 94
    iget v4, p0, Ls/q;->d:I

    if-ne v4, v1, :cond_2cb

    .line 95
    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget v7, v4, Lr/e;->r:I

    if-eq v7, v6, :cond_2a1

    if-eq v7, v1, :cond_26d

    goto :goto_2d7

    .line 96
    :cond_26d
    invoke-virtual {v4}, Lr/e;->y()Z

    move-result v0

    if-nez v0, :cond_2d7

    .line 97
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget v4, v0, Lr/e;->q:I

    if-ne v4, v1, :cond_27a

    goto :goto_2d7

    .line 98
    :cond_27a
    iget-object v0, v0, Lr/e;->d:Ls/m;

    iget-object v0, v0, Ls/q;->e:Ls/h;

    .line 99
    iget-object v4, p0, Ls/q;->e:Ls/h;

    iget-object v4, v4, Ls/g;->l:Ljava/util/List;

    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v4, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iput-boolean v2, v0, Ls/g;->b:Z

    .line 102
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v4, p0, Ls/q;->h:Ls/g;

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 103
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v4, p0, Ls/q;->i:Ls/g;

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2d7

    .line 104
    :cond_2a1
    iget-object v4, v4, Lr/e;->U:Lr/e;

    if-nez v4, :cond_2a6

    goto :goto_2d7

    .line 105
    :cond_2a6
    iget-object v4, v4, Lr/e;->e:Ls/o;

    iget-object v4, v4, Ls/q;->e:Ls/h;

    .line 106
    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 107
    iget-object v0, v4, Ls/g;->k:Ljava/util/List;

    iget-object v4, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iput-boolean v2, v0, Ls/g;->b:Z

    .line 109
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v4, p0, Ls/q;->h:Ls/g;

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 110
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v4, p0, Ls/q;->i:Ls/g;

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2d7

    .line 111
    :cond_2cb
    iget-object v4, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v4, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 112
    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_2d7

    .line 113
    invoke-virtual {p0, p0}, Ls/o;->a(Ls/d;)V

    .line 114
    :cond_2d7
    :goto_2d7
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v4, v0, Lr/e;->Q:[Lr/d;

    aget-object v7, v4, v6

    iget-object v7, v7, Lr/d;->f:Lr/d;

    if-eqz v7, :cond_34e

    aget-object v7, v4, v1

    iget-object v7, v7, Lr/d;->f:Lr/d;

    if-eqz v7, :cond_34e

    .line 115
    invoke-virtual {v0}, Lr/e;->y()Z

    move-result v0

    if-eqz v0, :cond_30b

    .line 116
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v3, v3, v6

    invoke-virtual {v3}, Lr/d;->d()I

    move-result v3

    iput v3, v0, Ls/g;->f:I

    .line 117
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->b:Lr/e;

    iget-object v3, v3, Lr/e;->Q:[Lr/d;

    aget-object v1, v3, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    iput v1, v0, Ls/g;->f:I

    goto :goto_33d

    .line 118
    :cond_30b
    iget-object v0, p0, Ls/q;->b:Lr/e;

    iget-object v0, v0, Lr/e;->Q:[Lr/d;

    aget-object v0, v0, v6

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    .line 119
    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget-object v4, v4, Lr/e;->Q:[Lr/d;

    aget-object v1, v4, v1

    invoke-virtual {p0, v1}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v1

    if-eqz v0, :cond_32d

    .line 120
    iget-object v4, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v4, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    iget-boolean v0, v0, Ls/g;->j:Z

    if-eqz v0, :cond_32d

    .line 122
    invoke-virtual {p0, p0}, Ls/o;->a(Ls/d;)V

    :cond_32d
    if-eqz v1, :cond_33b

    .line 123
    iget-object v0, v1, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 124
    iget-boolean v0, v1, Ls/g;->j:Z

    if-eqz v0, :cond_33b

    .line 125
    invoke-virtual {p0, p0}, Ls/o;->a(Ls/d;)V

    .line 126
    :cond_33b
    iput v3, p0, Ls/q;->j:I

    .line 127
    :goto_33d
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 128
    iget-boolean v0, v0, Lr/e;->D:Z

    if-eqz v0, :cond_485

    .line 129
    iget-object v0, p0, Ls/o;->k:Ls/g;

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/o;->l:Ls/h;

    invoke-virtual {p0, v0, v1, v2, v3}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    goto/16 :goto_485

    .line 130
    :cond_34e
    aget-object v7, v4, v6

    iget-object v7, v7, Lr/d;->f:Lr/d;

    const/4 v8, 0x0

    if-eqz v7, :cond_3bb

    .line 131
    aget-object v0, v4, v6

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_485

    .line 132
    iget-object v3, p0, Ls/q;->h:Ls/g;

    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget-object v4, v4, Lr/e;->Q:[Lr/d;

    aget-object v4, v4, v6

    invoke-virtual {v4}, Lr/d;->d()I

    move-result v4

    .line 133
    iget-object v5, v3, Ls/g;->l:Ljava/util/List;

    invoke-interface {v5, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 134
    iput v4, v3, Ls/g;->f:I

    .line 135
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->h:Ls/g;

    iget-object v4, p0, Ls/q;->e:Ls/h;

    invoke-virtual {p0, v0, v3, v2, v4}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    .line 137
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 138
    iget-boolean v0, v0, Lr/e;->D:Z

    if-eqz v0, :cond_38d

    .line 139
    iget-object v0, p0, Ls/o;->k:Ls/g;

    iget-object v3, p0, Ls/q;->h:Ls/g;

    iget-object v4, p0, Ls/o;->l:Ls/h;

    invoke-virtual {p0, v0, v3, v2, v4}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    .line 140
    :cond_38d
    iget v0, p0, Ls/q;->d:I

    if-ne v0, v1, :cond_485

    .line 141
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 142
    iget v3, v0, Lr/e;->X:F

    cmpl-float v3, v3, v8

    if-lez v3, :cond_485

    .line 143
    iget-object v0, v0, Lr/e;->d:Ls/m;

    iget v3, v0, Ls/q;->d:I

    if-ne v3, v1, :cond_485

    .line 144
    iget-object v0, v0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v1, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 145
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    iget-object v1, p0, Ls/q;->b:Lr/e;

    iget-object v1, v1, Lr/e;->d:Ls/m;

    iget-object v1, v1, Ls/q;->e:Ls/h;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 146
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iput-object p0, v0, Ls/g;->a:Ls/d;

    goto/16 :goto_485

    .line 147
    :cond_3bb
    aget-object v6, v4, v1

    iget-object v6, v6, Lr/d;->f:Lr/d;

    const/4 v7, -0x1

    if-eqz v6, :cond_3fd

    .line 148
    aget-object v0, v4, v1

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_485

    .line 149
    iget-object v3, p0, Ls/q;->i:Ls/g;

    iget-object v4, p0, Ls/q;->b:Lr/e;

    iget-object v4, v4, Lr/e;->Q:[Lr/d;

    aget-object v1, v4, v1

    invoke-virtual {v1}, Lr/d;->d()I

    move-result v1

    neg-int v1, v1

    .line 150
    iget-object v4, v3, Ls/g;->l:Ljava/util/List;

    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    iput v1, v3, Ls/g;->f:I

    .line 152
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 153
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v1, p0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-virtual {p0, v0, v1, v7, v3}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    .line 154
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 155
    iget-boolean v0, v0, Lr/e;->D:Z

    if-eqz v0, :cond_485

    .line 156
    iget-object v0, p0, Ls/o;->k:Ls/g;

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/o;->l:Ls/h;

    invoke-virtual {p0, v0, v1, v2, v3}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    goto/16 :goto_485

    .line 157
    :cond_3fd
    aget-object v6, v4, v3

    iget-object v6, v6, Lr/d;->f:Lr/d;

    if-eqz v6, :cond_42c

    .line 158
    aget-object v0, v4, v3

    invoke-virtual {p0, v0}, Ls/q;->h(Lr/d;)Ls/g;

    move-result-object v0

    if-eqz v0, :cond_485

    .line 159
    iget-object v1, p0, Ls/o;->k:Ls/g;

    .line 160
    iget-object v3, v1, Ls/g;->l:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 161
    iput v5, v1, Ls/g;->f:I

    .line 162
    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 163
    iget-object v0, p0, Ls/q;->h:Ls/g;

    iget-object v1, p0, Ls/o;->k:Ls/g;

    iget-object v3, p0, Ls/o;->l:Ls/h;

    invoke-virtual {p0, v0, v1, v7, v3}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    .line 164
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v1, p0, Ls/q;->h:Ls/g;

    iget-object v3, p0, Ls/q;->e:Ls/h;

    invoke-virtual {p0, v0, v1, v2, v3}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    goto :goto_485

    .line 165
    :cond_42c
    instance-of v3, v0, Lr/h;

    if-nez v3, :cond_485

    .line 166
    iget-object v3, v0, Lr/e;->U:Lr/e;

    if-eqz v3, :cond_485

    .line 167
    iget-object v3, v3, Lr/e;->e:Ls/o;

    iget-object v3, v3, Ls/q;->h:Ls/g;

    .line 168
    iget-object v4, p0, Ls/q;->h:Ls/g;

    invoke-virtual {v0}, Lr/e;->t()I

    move-result v0

    invoke-virtual {p0, v4, v3, v0}, Ls/q;->b(Ls/g;Ls/g;I)V

    .line 169
    iget-object v0, p0, Ls/q;->i:Ls/g;

    iget-object v3, p0, Ls/q;->h:Ls/g;

    iget-object v4, p0, Ls/q;->e:Ls/h;

    invoke-virtual {p0, v0, v3, v2, v4}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    .line 170
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 171
    iget-boolean v0, v0, Lr/e;->D:Z

    if-eqz v0, :cond_459

    .line 172
    iget-object v0, p0, Ls/o;->k:Ls/g;

    iget-object v3, p0, Ls/q;->h:Ls/g;

    iget-object v4, p0, Ls/o;->l:Ls/h;

    invoke-virtual {p0, v0, v3, v2, v4}, Ls/q;->c(Ls/g;Ls/g;ILs/h;)V

    .line 173
    :cond_459
    iget v0, p0, Ls/q;->d:I

    if-ne v0, v1, :cond_485

    .line 174
    iget-object v0, p0, Ls/q;->b:Lr/e;

    .line 175
    iget v3, v0, Lr/e;->X:F

    cmpl-float v3, v3, v8

    if-lez v3, :cond_485

    .line 176
    iget-object v0, v0, Lr/e;->d:Ls/m;

    iget v3, v0, Ls/q;->d:I

    if-ne v3, v1, :cond_485

    .line 177
    iget-object v0, v0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->k:Ljava/util/List;

    iget-object v1, p0, Ls/q;->e:Ls/h;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 178
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    iget-object v1, p0, Ls/q;->b:Lr/e;

    iget-object v1, v1, Lr/e;->d:Ls/m;

    iget-object v1, v1, Ls/q;->e:Ls/h;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 179
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iput-object p0, v0, Ls/g;->a:Ls/d;

    .line 180
    :cond_485
    :goto_485
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iget-object v0, v0, Ls/g;->l:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_493

    .line 181
    iget-object v0, p0, Ls/q;->e:Ls/h;

    iput-boolean v2, v0, Ls/g;->c:Z

    :cond_493
    :goto_493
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
    iput v0, v1, Lr/e;->a0:I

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
    iget-object v0, p0, Ls/o;->k:Ls/g;

    invoke-virtual {v0}, Ls/g;->b()V

    .line 5
    iget-object v0, p0, Ls/q;->e:Ls/h;

    invoke-virtual {v0}, Ls/g;->b()V

    const/4 v0, 0x0

    .line 6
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

    iget v0, v0, Lr/e;->r:I

    if-nez v0, :cond_d

    return v2

    :cond_d
    const/4 v0, 0x0

    return v0

    :cond_f
    return v2
.end method

.method public m()V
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
    iget-object v1, p0, Ls/o;->k:Ls/g;

    invoke-virtual {v1}, Ls/g;->b()V

    .line 7
    iget-object v1, p0, Ls/o;->k:Ls/g;

    iput-boolean v0, v1, Ls/g;->j:Z

    .line 8
    iget-object v1, p0, Ls/q;->e:Ls/h;

    iput-boolean v0, v1, Ls/g;->j:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    const-string v0, "VerticalRun "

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
