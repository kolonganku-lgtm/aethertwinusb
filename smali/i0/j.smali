###### Class i0.j (i0.j)
.class public Li0/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:I


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()I
    .registers 3

    .line 1
    iget v0, p0, Li0/j;->a:I

    iget v1, p0, Li0/j;->b:I

    or-int/2addr v0, v1

    return v0
.end method

.method public b(I)V
    .registers 4

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ne p1, v1, :cond_7

    .line 1
    iput v0, p0, Li0/j;->b:I

    goto :goto_9

    .line 2
    :cond_7
    iput v0, p0, Li0/j;->a:I

    :goto_9
    return-void
.end method
