###### Class o.b (o.b)
.class public Lo/b;
.super Lo/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo/g<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic d:Lo/c;


# direct methods
.method public constructor <init>(Lo/c;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lo/b;->d:Lo/c;

    invoke-direct {p0}, Lo/g;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .registers 2

    .line 1
    iget-object v0, p0, Lo/b;->d:Lo/c;

    invoke-virtual {v0}, Lo/c;->clear()V

    return-void
.end method

.method public b(II)Ljava/lang/Object;
    .registers 3

    .line 1
    iget-object p2, p0, Lo/b;->d:Lo/c;

    iget-object p2, p2, Lo/c;->e:[Ljava/lang/Object;

    aget-object p1, p2, p1

    return-object p1
.end method

.method public c()Ljava/util/Map;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "not a map"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public d()I
    .registers 2

    .line 1
    iget-object v0, p0, Lo/b;->d:Lo/c;

    iget v0, v0, Lo/c;->f:I

    return v0
.end method

.method public e(Ljava/lang/Object;)I
    .registers 3

    .line 1
    iget-object v0, p0, Lo/b;->d:Lo/c;

    invoke-virtual {v0, p1}, Lo/c;->indexOf(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public f(Ljava/lang/Object;)I
    .registers 3

    .line 1
    iget-object v0, p0, Lo/b;->d:Lo/c;

    invoke-virtual {v0, p1}, Lo/c;->indexOf(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public g(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lo/b;->d:Lo/c;

    invoke-virtual {p2, p1}, Lo/c;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public h(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Lo/b;->d:Lo/c;

    invoke-virtual {v0, p1}, Lo/c;->e(I)Ljava/lang/Object;

    return-void
.end method

.method public i(ILjava/lang/Object;)Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "not a map"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
