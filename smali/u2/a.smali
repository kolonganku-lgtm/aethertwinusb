###### Class u2.a (u2.a)
.class public Lu2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:I

.field public final e:I

.field public final f:I


# direct methods
.method public constructor <init>(III)V
    .registers 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p3, :cond_48

    const/high16 v0, -0x80000000

    if-eq p3, v0, :cond_40

    .line 2
    iput p1, p0, Lu2/a;->d:I

    if-lez p3, :cond_1f

    if-lt p1, p2, :cond_10

    goto :goto_33

    .line 3
    :cond_10
    invoke-static {p2, p3}, Lz1/q;->n(II)I

    move-result v0

    invoke-static {p1, p3}, Lz1/q;->n(II)I

    move-result p1

    sub-int/2addr v0, p1

    invoke-static {v0, p3}, Lz1/q;->n(II)I

    move-result p1

    sub-int/2addr p2, p1

    goto :goto_33

    :cond_1f
    if-gez p3, :cond_38

    if-gt p1, p2, :cond_24

    goto :goto_33

    :cond_24
    neg-int v0, p3

    .line 4
    invoke-static {p1, v0}, Lz1/q;->n(II)I

    move-result p1

    invoke-static {p2, v0}, Lz1/q;->n(II)I

    move-result v1

    sub-int/2addr p1, v1

    invoke-static {p1, v0}, Lz1/q;->n(II)I

    move-result p1

    add-int/2addr p2, p1

    .line 5
    :goto_33
    iput p2, p0, Lu2/a;->e:I

    .line 6
    iput p3, p0, Lu2/a;->f:I

    return-void

    .line 7
    :cond_38
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Step is zero."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 8
    :cond_40
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Step must be greater than Int.MIN_VALUE to avoid overflow on negation."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 9
    :cond_48
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Step must be non-zero."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .registers 5

    .line 1
    new-instance v0, Lu2/b;

    iget v1, p0, Lu2/a;->d:I

    iget v2, p0, Lu2/a;->e:I

    iget v3, p0, Lu2/a;->f:I

    invoke-direct {v0, v1, v2, v3}, Lu2/b;-><init>(III)V

    return-object v0
.end method
