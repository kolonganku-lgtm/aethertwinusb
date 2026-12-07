###### Class y2.j (y2.j)
.class public abstract Ly2/j;
.super Ly2/d;
.source "SourceFile"


# instance fields
.field public e:J

.field public f:Z

.field public g:La3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La3/a<",
            "Ly2/h<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ly2/d;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Z)J
    .registers 4

    if-eqz p1, :cond_8

    const-wide v0, 0x100000000L

    goto :goto_a

    :cond_8
    const-wide/16 v0, 0x1

    :goto_a
    return-wide v0
.end method

.method public final d()Z
    .registers 7

    .line 1
    iget-object v0, p0, Ly2/j;->g:La3/a;

    if-eqz v0, :cond_28

    .line 2
    iget v1, v0, La3/a;->b:I

    iget v2, v0, La3/a;->c:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v1, v2, :cond_d

    goto :goto_20

    .line 3
    :cond_d
    iget-object v2, v0, La3/a;->a:[Ljava/lang/Object;

    aget-object v5, v2, v1

    .line 4
    aput-object v3, v2, v1

    add-int/2addr v1, v4

    .line 5
    array-length v2, v2

    add-int/lit8 v2, v2, -0x1

    and-int/2addr v1, v2

    iput v1, v0, La3/a;->b:I

    const-string v0, "null cannot be cast to non-null type T"

    .line 6
    invoke-static {v5, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-object v3, v5

    .line 7
    :goto_20
    check-cast v3, Ly2/h;

    if-eqz v3, :cond_28

    .line 8
    invoke-virtual {v3}, Ly2/h;->run()V

    return v4

    :cond_28
    const/4 v0, 0x0

    return v0
.end method
