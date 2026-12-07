###### Class androidx.navigation.j (androidx.navigation.j)
.class public Landroidx/navigation/j;
.super Landroidx/navigation/i;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/navigation/i;",
        "Ljava/lang/Iterable<",
        "Landroidx/navigation/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final l:Lo/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo/i<",
            "Landroidx/navigation/i;",
            ">;"
        }
    .end annotation
.end field

.field public m:I

.field public n:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/navigation/q;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/q<",
            "+",
            "Landroidx/navigation/j;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Landroidx/navigation/i;-><init>(Landroidx/navigation/q;)V

    .line 2
    new-instance p1, Lo/i;

    invoke-direct {p1}, Lo/i;-><init>()V

    iput-object p1, p0, Landroidx/navigation/j;->l:Lo/i;

    return-void
.end method


# virtual methods
.method public c(Landroidx/fragment/app/i0;)Landroidx/navigation/i$a;
    .registers 6

    .line 1
    invoke-super {p0, p1}, Landroidx/navigation/i;->c(Landroidx/fragment/app/i0;)Landroidx/navigation/i$a;

    move-result-object v0

    .line 2
    new-instance v1, Landroidx/navigation/j$a;

    invoke-direct {v1, p0}, Landroidx/navigation/j$a;-><init>(Landroidx/navigation/j;)V

    .line 3
    :cond_9
    :goto_9
    invoke-virtual {v1}, Landroidx/navigation/j$a;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_25

    invoke-virtual {v1}, Landroidx/navigation/j$a;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/navigation/i;

    .line 4
    invoke-virtual {v2, p1}, Landroidx/navigation/i;->c(Landroidx/fragment/app/i0;)Landroidx/navigation/i$a;

    move-result-object v2

    if-eqz v2, :cond_9

    if-eqz v0, :cond_23

    .line 5
    invoke-virtual {v2, v0}, Landroidx/navigation/i$a;->a(Landroidx/navigation/i$a;)I

    move-result v3

    if-lez v3, :cond_9

    :cond_23
    move-object v0, v2

    goto :goto_9

    :cond_25
    return-object v0
.end method

.method public d(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 5

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/navigation/i;->d(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget-object v1, Lw0/a;->d:[I

    invoke-virtual {v0, p2, v1}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p2, v0, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    .line 4
    iget v1, p0, Landroidx/navigation/i;->f:I

    if-eq v0, v1, :cond_25

    .line 5
    iput v0, p0, Landroidx/navigation/j;->m:I

    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Landroidx/navigation/j;->n:Ljava/lang/String;

    .line 7
    invoke-static {p1, v0}, Landroidx/navigation/i;->b(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Landroidx/navigation/j;->n:Ljava/lang/String;

    .line 8
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    .line 9
    :cond_25
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Start destination "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " cannot use the same id as the graph "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final e(Landroidx/navigation/i;)V
    .registers 5

    .line 1
    iget v0, p1, Landroidx/navigation/i;->f:I

    if-eqz v0, :cond_4d

    .line 2
    iget v1, p0, Landroidx/navigation/i;->f:I

    if-eq v0, v1, :cond_2e

    .line 3
    iget-object v1, p0, Landroidx/navigation/j;->l:Lo/i;

    invoke-virtual {v1, v0}, Lo/i;->d(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/navigation/i;

    if-ne v0, p1, :cond_13

    return-void

    .line 4
    :cond_13
    iget-object v1, p1, Landroidx/navigation/i;->e:Landroidx/navigation/j;

    if-nez v1, :cond_26

    if-eqz v0, :cond_1c

    const/4 v1, 0x0

    .line 5
    iput-object v1, v0, Landroidx/navigation/i;->e:Landroidx/navigation/j;

    .line 6
    :cond_1c
    iput-object p0, p1, Landroidx/navigation/i;->e:Landroidx/navigation/j;

    .line 7
    iget-object v0, p0, Landroidx/navigation/j;->l:Lo/i;

    .line 8
    iget v1, p1, Landroidx/navigation/i;->f:I

    .line 9
    invoke-virtual {v0, v1, p1}, Lo/i;->g(ILjava/lang/Object;)V

    return-void

    .line 10
    :cond_26
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Destination already has a parent set. Call NavGraph.remove() to remove the previous parent."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_2e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Destination "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " cannot have the same id as graph "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 12
    :cond_4d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Destinations must have an id. Call setId() or include an android:id in your navigation XML."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final f(I)Landroidx/navigation/i;
    .registers 3

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Landroidx/navigation/j;->g(IZ)Landroidx/navigation/i;

    move-result-object p1

    return-object p1
.end method

.method public final g(IZ)Landroidx/navigation/i;
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/navigation/j;->l:Lo/i;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, v1}, Lo/i;->e(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 3
    check-cast v0, Landroidx/navigation/i;

    if-eqz v0, :cond_d

    move-object v1, v0

    goto :goto_17

    :cond_d
    if-eqz p2, :cond_17

    .line 4
    iget-object p2, p0, Landroidx/navigation/i;->e:Landroidx/navigation/j;

    if-eqz p2, :cond_17

    .line 5
    invoke-virtual {p2, p1}, Landroidx/navigation/j;->f(I)Landroidx/navigation/i;

    move-result-object v1

    :cond_17
    :goto_17
    return-object v1
.end method

.method public final iterator()Ljava/util/Iterator;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Landroidx/navigation/i;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/navigation/j$a;

    invoke-direct {v0, p0}, Landroidx/navigation/j$a;-><init>(Landroidx/navigation/j;)V

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .registers 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    invoke-super {p0}, Landroidx/navigation/i;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " startDestination="

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    iget v1, p0, Landroidx/navigation/j;->m:I

    .line 5
    invoke-virtual {p0, v1}, Landroidx/navigation/j;->f(I)Landroidx/navigation/i;

    move-result-object v1

    if-nez v1, :cond_30

    .line 6
    iget-object v1, p0, Landroidx/navigation/j;->n:Ljava/lang/String;

    if-nez v1, :cond_2c

    const-string v1, "0x"

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    iget v1, p0, Landroidx/navigation/j;->m:I

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_41

    .line 9
    :cond_2c
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_41

    :cond_30
    const-string v2, "{"

    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    invoke-virtual {v1}, Landroidx/navigation/i;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    :goto_41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class androidx.navigation.j.a (androidx.navigation.j$a)
.class public Landroidx/navigation/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/j;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Landroidx/navigation/i;",
        ">;"
    }
.end annotation


# instance fields
.field public d:I

.field public e:Z

.field public final synthetic f:Landroidx/navigation/j;


# direct methods
.method public constructor <init>(Landroidx/navigation/j;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/navigation/j$a;->f:Landroidx/navigation/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, -0x1

    .line 2
    iput p1, p0, Landroidx/navigation/j$a;->d:I

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Landroidx/navigation/j$a;->e:Z

    return-void
.end method


# virtual methods
.method public hasNext()Z
    .registers 4

    .line 1
    iget v0, p0, Landroidx/navigation/j$a;->d:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iget-object v2, p0, Landroidx/navigation/j$a;->f:Landroidx/navigation/j;

    iget-object v2, v2, Landroidx/navigation/j;->l:Lo/i;

    invoke-virtual {v2}, Lo/i;->h()I

    move-result v2

    if-ge v0, v2, :cond_f

    goto :goto_10

    :cond_f
    const/4 v1, 0x0

    :goto_10
    return v1
.end method

.method public next()Ljava/lang/Object;
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/navigation/j$a;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_19

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/navigation/j$a;->e:Z

    .line 3
    iget-object v1, p0, Landroidx/navigation/j$a;->f:Landroidx/navigation/j;

    iget-object v1, v1, Landroidx/navigation/j;->l:Lo/i;

    iget v2, p0, Landroidx/navigation/j$a;->d:I

    add-int/2addr v2, v0

    iput v2, p0, Landroidx/navigation/j$a;->d:I

    invoke-virtual {v1, v2}, Lo/i;->i(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/navigation/i;

    return-object v0

    .line 4
    :cond_19
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public remove()V
    .registers 7

    .line 1
    iget-boolean v0, p0, Landroidx/navigation/j$a;->e:Z

    if-eqz v0, :cond_2d

    .line 2
    iget-object v0, p0, Landroidx/navigation/j$a;->f:Landroidx/navigation/j;

    iget-object v0, v0, Landroidx/navigation/j;->l:Lo/i;

    iget v1, p0, Landroidx/navigation/j$a;->d:I

    invoke-virtual {v0, v1}, Lo/i;->i(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/navigation/i;

    const/4 v1, 0x0

    .line 3
    iput-object v1, v0, Landroidx/navigation/i;->e:Landroidx/navigation/j;

    .line 4
    iget-object v0, p0, Landroidx/navigation/j$a;->f:Landroidx/navigation/j;

    iget-object v0, v0, Landroidx/navigation/j;->l:Lo/i;

    iget v1, p0, Landroidx/navigation/j$a;->d:I

    .line 5
    iget-object v2, v0, Lo/i;->f:[Ljava/lang/Object;

    aget-object v3, v2, v1

    sget-object v4, Lo/i;->h:Ljava/lang/Object;

    const/4 v5, 0x1

    if-eq v3, v4, :cond_26

    .line 6
    aput-object v4, v2, v1

    .line 7
    iput-boolean v5, v0, Lo/i;->d:Z

    :cond_26
    sub-int/2addr v1, v5

    .line 8
    iput v1, p0, Landroidx/navigation/j$a;->d:I

    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Landroidx/navigation/j$a;->e:Z

    return-void

    .line 10
    :cond_2d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You must call next() before you can remove an element"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
