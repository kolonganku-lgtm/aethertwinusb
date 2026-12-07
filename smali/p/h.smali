###### Class p.h (p.h)
.class public Lp/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lp/h;",
        ">;"
    }
.end annotation


# static fields
.field public static p:I = 0x1


# instance fields
.field public d:Z

.field public e:I

.field public f:I

.field public g:I

.field public h:F

.field public i:Z

.field public j:[F

.field public k:[F

.field public l:I

.field public m:[Lp/b;

.field public n:I

.field public o:I


# direct methods
.method public constructor <init>(I)V
    .registers 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lp/h;->e:I

    .line 3
    iput v0, p0, Lp/h;->f:I

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lp/h;->g:I

    .line 5
    iput-boolean v0, p0, Lp/h;->i:Z

    const/16 v1, 0x9

    new-array v2, v1, [F

    .line 6
    iput-object v2, p0, Lp/h;->j:[F

    new-array v1, v1, [F

    .line 7
    iput-object v1, p0, Lp/h;->k:[F

    const/16 v1, 0x10

    new-array v1, v1, [Lp/b;

    .line 8
    iput-object v1, p0, Lp/h;->m:[Lp/b;

    .line 9
    iput v0, p0, Lp/h;->n:I

    .line 10
    iput v0, p0, Lp/h;->o:I

    .line 11
    iput p1, p0, Lp/h;->l:I

    return-void
.end method


# virtual methods
.method public final a(Lp/b;)V
    .registers 5

    const/4 v0, 0x0

    .line 1
    :goto_1
    iget v1, p0, Lp/h;->n:I

    if-ge v0, v1, :cond_f

    .line 2
    iget-object v1, p0, Lp/h;->m:[Lp/b;

    aget-object v1, v1, v0

    if-ne v1, p1, :cond_c

    return-void

    :cond_c
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 3
    :cond_f
    iget-object v0, p0, Lp/h;->m:[Lp/b;

    array-length v2, v0

    if-lt v1, v2, :cond_1f

    .line 4
    array-length v1, v0

    mul-int/lit8 v1, v1, 0x2

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lp/b;

    iput-object v0, p0, Lp/h;->m:[Lp/b;

    .line 5
    :cond_1f
    iget-object v0, p0, Lp/h;->m:[Lp/b;

    iget v1, p0, Lp/h;->n:I

    aput-object p1, v0, v1

    add-int/lit8 v1, v1, 0x1

    .line 6
    iput v1, p0, Lp/h;->n:I

    return-void
.end method

.method public final b(Lp/b;)V
    .registers 6

    .line 1
    iget v0, p0, Lp/h;->n:I

    const/4 v1, 0x0

    :goto_3
    if-ge v1, v0, :cond_23

    .line 2
    iget-object v2, p0, Lp/h;->m:[Lp/b;

    aget-object v2, v2, v1

    if-ne v2, p1, :cond_20

    :goto_b
    add-int/lit8 p1, v0, -0x1

    if-ge v1, p1, :cond_19

    .line 3
    iget-object p1, p0, Lp/h;->m:[Lp/b;

    add-int/lit8 v2, v1, 0x1

    aget-object v3, p1, v2

    aput-object v3, p1, v1

    move v1, v2

    goto :goto_b

    .line 4
    :cond_19
    iget p1, p0, Lp/h;->n:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lp/h;->n:I

    return-void

    :cond_20
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_23
    return-void
.end method

.method public c()V
    .registers 7

    const/4 v0, 0x5

    .line 1
    iput v0, p0, Lp/h;->l:I

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lp/h;->g:I

    const/4 v1, -0x1

    .line 3
    iput v1, p0, Lp/h;->e:I

    .line 4
    iput v1, p0, Lp/h;->f:I

    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lp/h;->h:F

    .line 6
    iput-boolean v0, p0, Lp/h;->i:Z

    .line 7
    iget v2, p0, Lp/h;->n:I

    move v3, v0

    :goto_13
    if-ge v3, v2, :cond_1d

    .line 8
    iget-object v4, p0, Lp/h;->m:[Lp/b;

    const/4 v5, 0x0

    aput-object v5, v4, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_13

    .line 9
    :cond_1d
    iput v0, p0, Lp/h;->n:I

    .line 10
    iput v0, p0, Lp/h;->o:I

    .line 11
    iput-boolean v0, p0, Lp/h;->d:Z

    .line 12
    iget-object v0, p0, Lp/h;->k:[F

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    return-void
.end method

.method public compareTo(Ljava/lang/Object;)I
    .registers 3

    .line 1
    check-cast p1, Lp/h;

    .line 2
    iget v0, p0, Lp/h;->e:I

    iget p1, p1, Lp/h;->e:I

    sub-int/2addr v0, p1

    return v0
.end method

.method public d(Lp/d;F)V
    .registers 6

    .line 1
    iput p2, p0, Lp/h;->h:F

    const/4 p2, 0x1

    .line 2
    iput-boolean p2, p0, Lp/h;->i:Z

    .line 3
    iget p2, p0, Lp/h;->n:I

    const/4 v0, -0x1

    .line 4
    iput v0, p0, Lp/h;->f:I

    const/4 v0, 0x0

    move v1, v0

    :goto_c
    if-ge v1, p2, :cond_18

    .line 5
    iget-object v2, p0, Lp/h;->m:[Lp/b;

    aget-object v2, v2, v1

    invoke-virtual {v2, p1, p0, v0}, Lp/b;->k(Lp/d;Lp/h;Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_c

    .line 6
    :cond_18
    iput v0, p0, Lp/h;->n:I

    return-void
.end method

.method public final e(Lp/d;Lp/b;)V
    .registers 7

    .line 1
    iget v0, p0, Lp/h;->n:I

    const/4 v1, 0x0

    move v2, v1

    :goto_4
    if-ge v2, v0, :cond_10

    .line 2
    iget-object v3, p0, Lp/h;->m:[Lp/b;

    aget-object v3, v3, v2

    invoke-virtual {v3, p1, p2, v1}, Lp/b;->l(Lp/d;Lp/b;Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    .line 3
    :cond_10
    iput v1, p0, Lp/h;->n:I

    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    const-string v0, ""

    .line 1
    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Lp/h;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
