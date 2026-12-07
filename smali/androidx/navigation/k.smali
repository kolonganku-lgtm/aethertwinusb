###### Class androidx.navigation.k (androidx.navigation.k)
.class public Landroidx/navigation/k;
.super Landroidx/navigation/q;
.source "SourceFile"


# annotations
.annotation runtime Landroidx/navigation/q$b;
    value = "navigation"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/navigation/q<",
        "Landroidx/navigation/j;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroidx/navigation/r;


# direct methods
.method public constructor <init>(Landroidx/navigation/r;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/navigation/q;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/navigation/k;->a:Landroidx/navigation/r;

    return-void
.end method


# virtual methods
.method public a()Landroidx/navigation/i;
    .registers 2

    .line 1
    new-instance v0, Landroidx/navigation/j;

    invoke-direct {v0, p0}, Landroidx/navigation/j;-><init>(Landroidx/navigation/q;)V

    return-object v0
.end method

.method public b(Landroidx/navigation/i;Landroid/os/Bundle;Landroidx/navigation/n;Landroidx/navigation/q$a;)Landroidx/navigation/i;
    .registers 7

    .line 1
    check-cast p1, Landroidx/navigation/j;

    .line 2
    iget v0, p1, Landroidx/navigation/j;->m:I

    if-nez v0, :cond_2c

    .line 3
    new-instance p2, Ljava/lang/IllegalStateException;

    const-string p3, "no start destination defined via app:startDestination for "

    invoke-static {p3}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    .line 4
    iget p4, p1, Landroidx/navigation/i;->f:I

    if-eqz p4, :cond_1f

    .line 5
    iget-object v0, p1, Landroidx/navigation/i;->g:Ljava/lang/String;

    if-nez v0, :cond_1c

    .line 6
    invoke-static {p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p4

    iput-object p4, p1, Landroidx/navigation/i;->g:Ljava/lang/String;

    .line 7
    :cond_1c
    iget-object p1, p1, Landroidx/navigation/i;->g:Ljava/lang/String;

    goto :goto_21

    :cond_1f
    const-string p1, "the root navigation"

    .line 8
    :goto_21
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2c
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v0, v1}, Landroidx/navigation/j;->g(IZ)Landroidx/navigation/i;

    move-result-object v0

    if-nez v0, :cond_4f

    .line 10
    iget-object p2, p1, Landroidx/navigation/j;->n:Ljava/lang/String;

    if-nez p2, :cond_3f

    .line 11
    iget p2, p1, Landroidx/navigation/j;->m:I

    invoke-static {p2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Landroidx/navigation/j;->n:Ljava/lang/String;

    .line 12
    :cond_3f
    iget-object p1, p1, Landroidx/navigation/j;->n:Ljava/lang/String;

    .line 13
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "navigation destination "

    const-string p4, " is not a direct child of this NavGraph"

    invoke-static {p3, p1, p4}, Lb0/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 14
    :cond_4f
    iget-object p1, p0, Landroidx/navigation/k;->a:Landroidx/navigation/r;

    .line 15
    iget-object v1, v0, Landroidx/navigation/i;->d:Ljava/lang/String;

    .line 16
    invoke-virtual {p1, v1}, Landroidx/navigation/r;->c(Ljava/lang/String;)Landroidx/navigation/q;

    move-result-object p1

    .line 17
    invoke-virtual {v0, p2}, Landroidx/navigation/i;->a(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p2

    invoke-virtual {p1, v0, p2, p3, p4}, Landroidx/navigation/q;->b(Landroidx/navigation/i;Landroid/os/Bundle;Landroidx/navigation/n;Landroidx/navigation/q$a;)Landroidx/navigation/i;

    move-result-object p1

    return-object p1
.end method

.method public e()Z
    .registers 2

    const/4 v0, 0x1

    return v0
.end method
