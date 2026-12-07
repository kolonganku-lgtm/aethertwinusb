###### Class r.j (r.j)
.class public Lr/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:[Z


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x3

    new-array v0, v0, [Z

    .line 1
    sput-object v0, Lr/j;->a:[Z

    return-void
.end method

.method public static a(Lr/f;Lp/d;Lr/e;)V
    .registers 9

    const/4 v0, -0x1

    .line 1
    iput v0, p2, Lr/e;->n:I

    .line 2
    iput v0, p2, Lr/e;->o:I

    .line 3
    iget-object v0, p0, Lr/e;->T:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    const/4 v2, 0x2

    const/4 v3, 0x4

    if-eq v0, v2, :cond_4c

    iget-object v0, p2, Lr/e;->T:[I

    aget v0, v0, v1

    if-ne v0, v3, :cond_4c

    .line 4
    iget-object v0, p2, Lr/e;->I:Lr/d;

    iget v0, v0, Lr/d;->g:I

    .line 5
    invoke-virtual {p0}, Lr/e;->r()I

    move-result v1

    iget-object v4, p2, Lr/e;->K:Lr/d;

    iget v4, v4, Lr/d;->g:I

    sub-int/2addr v1, v4

    .line 6
    iget-object v4, p2, Lr/e;->I:Lr/d;

    invoke-virtual {p1, v4}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v5

    iput-object v5, v4, Lr/d;->i:Lp/h;

    .line 7
    iget-object v4, p2, Lr/e;->K:Lr/d;

    invoke-virtual {p1, v4}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v5

    iput-object v5, v4, Lr/d;->i:Lp/h;

    .line 8
    iget-object v4, p2, Lr/e;->I:Lr/d;

    iget-object v4, v4, Lr/d;->i:Lp/h;

    invoke-virtual {p1, v4, v0}, Lp/d;->e(Lp/h;I)V

    .line 9
    iget-object v4, p2, Lr/e;->K:Lr/d;

    iget-object v4, v4, Lr/d;->i:Lp/h;

    invoke-virtual {p1, v4, v1}, Lp/d;->e(Lp/h;I)V

    .line 10
    iput v2, p2, Lr/e;->n:I

    .line 11
    iput v0, p2, Lr/e;->Z:I

    sub-int/2addr v1, v0

    .line 12
    iput v1, p2, Lr/e;->V:I

    .line 13
    iget v0, p2, Lr/e;->c0:I

    if-ge v1, v0, :cond_4c

    .line 14
    iput v0, p2, Lr/e;->V:I

    .line 15
    :cond_4c
    iget-object v0, p0, Lr/e;->T:[I

    const/4 v1, 0x1

    aget v0, v0, v1

    if-eq v0, v2, :cond_ad

    iget-object v0, p2, Lr/e;->T:[I

    aget v0, v0, v1

    if-ne v0, v3, :cond_ad

    .line 16
    iget-object v0, p2, Lr/e;->J:Lr/d;

    iget v0, v0, Lr/d;->g:I

    .line 17
    invoke-virtual {p0}, Lr/e;->l()I

    move-result p0

    iget-object v1, p2, Lr/e;->L:Lr/d;

    iget v1, v1, Lr/d;->g:I

    sub-int/2addr p0, v1

    .line 18
    iget-object v1, p2, Lr/e;->J:Lr/d;

    invoke-virtual {p1, v1}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v3

    iput-object v3, v1, Lr/d;->i:Lp/h;

    .line 19
    iget-object v1, p2, Lr/e;->L:Lr/d;

    invoke-virtual {p1, v1}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v3

    iput-object v3, v1, Lr/d;->i:Lp/h;

    .line 20
    iget-object v1, p2, Lr/e;->J:Lr/d;

    iget-object v1, v1, Lr/d;->i:Lp/h;

    invoke-virtual {p1, v1, v0}, Lp/d;->e(Lp/h;I)V

    .line 21
    iget-object v1, p2, Lr/e;->L:Lr/d;

    iget-object v1, v1, Lr/d;->i:Lp/h;

    invoke-virtual {p1, v1, p0}, Lp/d;->e(Lp/h;I)V

    .line 22
    iget v1, p2, Lr/e;->b0:I

    if-gtz v1, :cond_8e

    .line 23
    iget v1, p2, Lr/e;->h0:I

    const/16 v3, 0x8

    if-ne v1, v3, :cond_a0

    .line 24
    :cond_8e
    iget-object v1, p2, Lr/e;->M:Lr/d;

    invoke-virtual {p1, v1}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v3

    iput-object v3, v1, Lr/d;->i:Lp/h;

    .line 25
    iget-object v1, p2, Lr/e;->M:Lr/d;

    iget-object v1, v1, Lr/d;->i:Lp/h;

    iget v3, p2, Lr/e;->b0:I

    add-int/2addr v3, v0

    invoke-virtual {p1, v1, v3}, Lp/d;->e(Lp/h;I)V

    .line 26
    :cond_a0
    iput v2, p2, Lr/e;->o:I

    .line 27
    iput v0, p2, Lr/e;->a0:I

    sub-int/2addr p0, v0

    .line 28
    iput p0, p2, Lr/e;->W:I

    .line 29
    iget p1, p2, Lr/e;->d0:I

    if-ge p0, p1, :cond_ad

    .line 30
    iput p1, p2, Lr/e;->W:I

    :cond_ad
    return-void
.end method

.method public static final b(II)Z
    .registers 2

    and-int/2addr p0, p1

    if-ne p0, p1, :cond_5

    const/4 p0, 0x1

    goto :goto_6

    :cond_5
    const/4 p0, 0x0

    :goto_6
    return p0
.end method
