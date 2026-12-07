###### Class j.b (j.b)
.class public abstract Lj/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo/h<",
            "Ld0/b;",
            "Landroid/view/MenuItem;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo/h<",
            "Ld0/c;",
            "Landroid/view/SubMenu;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .registers 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    mul-int/lit8 v0, p1, 0x2

    .line 4
    new-array v0, v0, [F

    iput-object v0, p0, Lj/b;->b:Ljava/lang/Object;

    .line 5
    new-array p1, p1, [I

    iput-object p1, p0, Lj/b;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lj/b;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public abstract c()V
.end method

.method public d(Landroid/view/MenuItem;)Landroid/view/MenuItem;
    .registers 5

    .line 1
    instance-of v0, p1, Ld0/b;

    if-eqz v0, :cond_31

    .line 2
    move-object v0, p1

    check-cast v0, Ld0/b;

    .line 3
    iget-object v1, p0, Lj/b;->b:Ljava/lang/Object;

    check-cast v1, Lo/h;

    if-nez v1, :cond_14

    .line 4
    new-instance v1, Lo/h;

    invoke-direct {v1}, Lo/h;-><init>()V

    iput-object v1, p0, Lj/b;->b:Ljava/lang/Object;

    .line 5
    :cond_14
    iget-object v1, p0, Lj/b;->b:Ljava/lang/Object;

    check-cast v1, Lo/h;

    const/4 v2, 0x0

    .line 6
    invoke-virtual {v1, p1, v2}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 7
    check-cast p1, Landroid/view/MenuItem;

    if-nez p1, :cond_31

    .line 8
    new-instance p1, Lj/c;

    iget-object v1, p0, Lj/b;->a:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-direct {p1, v1, v0}, Lj/c;-><init>(Landroid/content/Context;Ld0/b;)V

    .line 9
    iget-object v1, p0, Lj/b;->b:Ljava/lang/Object;

    check-cast v1, Lo/h;

    invoke-virtual {v1, v0, p1}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_31
    return-object p1
.end method

.method public e(Landroid/view/SubMenu;)Landroid/view/SubMenu;
    .registers 4

    .line 1
    instance-of v0, p1, Ld0/c;

    if-eqz v0, :cond_30

    .line 2
    check-cast p1, Ld0/c;

    .line 3
    iget-object v0, p0, Lj/b;->c:Ljava/lang/Object;

    check-cast v0, Lo/h;

    if-nez v0, :cond_13

    .line 4
    new-instance v0, Lo/h;

    invoke-direct {v0}, Lo/h;-><init>()V

    iput-object v0, p0, Lj/b;->c:Ljava/lang/Object;

    .line 5
    :cond_13
    iget-object v0, p0, Lj/b;->c:Ljava/lang/Object;

    check-cast v0, Lo/h;

    invoke-virtual {v0, p1}, Lo/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/SubMenu;

    if-nez v0, :cond_2f

    .line 6
    new-instance v0, Lj/g;

    iget-object v1, p0, Lj/b;->a:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-direct {v0, v1, p1}, Lj/g;-><init>(Landroid/content/Context;Ld0/c;)V

    .line 7
    iget-object v1, p0, Lj/b;->c:Ljava/lang/Object;

    check-cast v1, Lo/h;

    invoke-virtual {v1, p1, v0}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2f
    return-object v0

    :cond_30
    return-object p1
.end method

.method public abstract f()V
.end method

.method public abstract g(Lc1/a;)V
.end method

.method public abstract h()V
.end method

.method public abstract i()V
.end method

.method public abstract j()V
.end method
