###### Class a3.g (a3.g)
.class public La3/g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "La3/h;",
        ":",
        "Ljava/lang/Comparable<",
        "-TT;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public volatile _size:I

.field public a:[La3/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TT;"
        }
    .end annotation
.end field


# virtual methods
.method public final a()La3/h;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, La3/g;->a:[La3/h;

    if-eqz v0, :cond_8

    const/4 v1, 0x0

    aget-object v0, v0, v1

    goto :goto_9

    :cond_8
    const/4 v0, 0x0

    :goto_9
    return-object v0
.end method

.method public final b(I)La3/h;
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, La3/g;->a:[La3/h;

    invoke-static {v0}, Lg2/e;->b(Ljava/lang/Object;)V

    .line 2
    iget v1, p0, La3/g;->_size:I

    const/4 v2, -0x1

    add-int/2addr v1, v2

    .line 3
    iput v1, p0, La3/g;->_size:I

    .line 4
    iget v1, p0, La3/g;->_size:I

    if-ge p1, v1, :cond_72

    .line 5
    iget v1, p0, La3/g;->_size:I

    .line 6
    invoke-virtual {p0, p1, v1}, La3/g;->d(II)V

    add-int/lit8 v1, p1, -0x1

    .line 7
    div-int/lit8 v1, v1, 0x2

    if-lez p1, :cond_33

    .line 8
    aget-object v3, v0, p1

    invoke-static {v3}, Lg2/e;->b(Ljava/lang/Object;)V

    check-cast v3, Ljava/lang/Comparable;

    aget-object v4, v0, v1

    invoke-static {v4}, Lg2/e;->b(Ljava/lang/Object;)V

    invoke-interface {v3, v4}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v3

    if-gez v3, :cond_33

    .line 9
    invoke-virtual {p0, p1, v1}, La3/g;->d(II)V

    .line 10
    invoke-virtual {p0, v1}, La3/g;->c(I)V

    goto :goto_72

    :cond_33
    :goto_33
    mul-int/lit8 v1, p1, 0x2

    add-int/lit8 v1, v1, 0x1

    .line 11
    iget v3, p0, La3/g;->_size:I

    if-lt v1, v3, :cond_3c

    goto :goto_72

    .line 12
    :cond_3c
    iget-object v3, p0, La3/g;->a:[La3/h;

    invoke-static {v3}, Lg2/e;->b(Ljava/lang/Object;)V

    add-int/lit8 v4, v1, 0x1

    .line 13
    iget v5, p0, La3/g;->_size:I

    if-ge v4, v5, :cond_5a

    .line 14
    aget-object v5, v3, v4

    invoke-static {v5}, Lg2/e;->b(Ljava/lang/Object;)V

    check-cast v5, Ljava/lang/Comparable;

    aget-object v6, v3, v1

    invoke-static {v6}, Lg2/e;->b(Ljava/lang/Object;)V

    invoke-interface {v5, v6}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v5

    if-gez v5, :cond_5a

    move v1, v4

    .line 15
    :cond_5a
    aget-object v4, v3, p1

    invoke-static {v4}, Lg2/e;->b(Ljava/lang/Object;)V

    check-cast v4, Ljava/lang/Comparable;

    aget-object v3, v3, v1

    invoke-static {v3}, Lg2/e;->b(Ljava/lang/Object;)V

    invoke-interface {v4, v3}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v3

    if-gtz v3, :cond_6d

    goto :goto_72

    .line 16
    :cond_6d
    invoke-virtual {p0, p1, v1}, La3/g;->d(II)V

    move p1, v1

    goto :goto_33

    .line 17
    :cond_72
    :goto_72
    iget p1, p0, La3/g;->_size:I

    .line 18
    aget-object p1, v0, p1

    invoke-static {p1}, Lg2/e;->b(Ljava/lang/Object;)V

    const/4 v1, 0x0

    .line 19
    invoke-interface {p1, v1}, La3/h;->b(La3/g;)V

    .line 20
    invoke-interface {p1, v2}, La3/h;->a(I)V

    .line 21
    iget v2, p0, La3/g;->_size:I

    .line 22
    aput-object v1, v0, v2

    return-object p1
.end method

.method public final c(I)V
    .registers 5

    :goto_0
    if-gtz p1, :cond_3

    return-void

    .line 1
    :cond_3
    iget-object v0, p0, La3/g;->a:[La3/h;

    invoke-static {v0}, Lg2/e;->b(Ljava/lang/Object;)V

    add-int/lit8 v1, p1, -0x1

    .line 2
    div-int/lit8 v1, v1, 0x2

    .line 3
    aget-object v2, v0, v1

    invoke-static {v2}, Lg2/e;->b(Ljava/lang/Object;)V

    check-cast v2, Ljava/lang/Comparable;

    aget-object v0, v0, p1

    invoke-static {v0}, Lg2/e;->b(Ljava/lang/Object;)V

    invoke-interface {v2, v0}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result v0

    if-gtz v0, :cond_1f

    return-void

    .line 4
    :cond_1f
    invoke-virtual {p0, p1, v1}, La3/g;->d(II)V

    move p1, v1

    goto :goto_0
.end method

.method public final d(II)V
    .registers 6

    .line 1
    iget-object v0, p0, La3/g;->a:[La3/h;

    invoke-static {v0}, Lg2/e;->b(Ljava/lang/Object;)V

    .line 2
    aget-object v1, v0, p2

    invoke-static {v1}, Lg2/e;->b(Ljava/lang/Object;)V

    .line 3
    aget-object v2, v0, p1

    invoke-static {v2}, Lg2/e;->b(Ljava/lang/Object;)V

    .line 4
    aput-object v1, v0, p1

    .line 5
    aput-object v2, v0, p2

    .line 6
    invoke-interface {v1, p1}, La3/h;->a(I)V

    .line 7
    invoke-interface {v2, p2}, La3/h;->a(I)V

    return-void
.end method
