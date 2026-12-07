###### Class e.i (e.i)
.class public Le/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li0/k;


# instance fields
.field public final synthetic a:Le/h;


# direct methods
.method public constructor <init>(Le/h;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/i;->a:Le/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Li0/v;)Li0/v;
    .registers 9

    .line 1
    invoke-virtual {p2}, Li0/v;->e()I

    move-result v0

    .line 2
    iget-object v1, p0, Le/i;->a:Le/h;

    const/4 v2, 0x0

    invoke-virtual {v1, p2, v2}, Le/h;->Z(Li0/v;Landroid/graphics/Rect;)I

    move-result v1

    if-eq v0, v1, :cond_3f

    .line 3
    invoke-virtual {p2}, Li0/v;->c()I

    move-result v0

    .line 4
    invoke-virtual {p2}, Li0/v;->d()I

    move-result v2

    .line 5
    invoke-virtual {p2}, Li0/v;->b()I

    move-result v3

    .line 6
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1e

    if-lt v4, v5, :cond_25

    .line 7
    new-instance v4, Li0/v$c;

    invoke-direct {v4, p2}, Li0/v$c;-><init>(Li0/v;)V

    goto :goto_34

    :cond_25
    const/16 v5, 0x1d

    if-lt v4, v5, :cond_2f

    .line 8
    new-instance v4, Li0/v$b;

    invoke-direct {v4, p2}, Li0/v$b;-><init>(Li0/v;)V

    goto :goto_34

    .line 9
    :cond_2f
    new-instance v4, Li0/v$a;

    invoke-direct {v4, p2}, Li0/v$a;-><init>(Li0/v;)V

    .line 10
    :goto_34
    invoke-static {v0, v1, v2, v3}, Lb0/b;->a(IIII)Lb0/b;

    move-result-object p2

    .line 11
    invoke-virtual {v4, p2}, Li0/v$d;->d(Lb0/b;)V

    .line 12
    invoke-virtual {v4}, Li0/v$d;->b()Li0/v;

    move-result-object p2

    .line 13
    :cond_3f
    invoke-static {p1, p2}, Li0/o;->j(Landroid/view/View;Li0/v;)Li0/v;

    move-result-object p1

    return-object p1
.end method
