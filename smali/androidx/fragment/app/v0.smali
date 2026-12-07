###### Class androidx.fragment.app.v0 (androidx.fragment.app.v0)
.class public Landroidx/fragment/app/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/savedstate/c;
.implements Landroidx/lifecycle/t;


# instance fields
.field public final d:Landroidx/lifecycle/s;

.field public e:Landroidx/lifecycle/h;

.field public f:Landroidx/savedstate/b;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/n;Landroidx/lifecycle/s;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    .line 3
    iput-object p1, p0, Landroidx/fragment/app/v0;->f:Landroidx/savedstate/b;

    .line 4
    iput-object p2, p0, Landroidx/fragment/app/v0;->d:Landroidx/lifecycle/s;

    return-void
.end method


# virtual methods
.method public a()Landroidx/lifecycle/d;
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/v0;->c()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    return-object v0
.end method

.method public b(Landroidx/lifecycle/d$b;)V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    const-string v1, "handleLifecycleEvent"

    .line 2
    invoke-virtual {v0, v1}, Landroidx/lifecycle/h;->d(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Landroidx/lifecycle/d$b;->a()Landroidx/lifecycle/d$c;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/lifecycle/h;->g(Landroidx/lifecycle/d$c;)V

    return-void
.end method

.method public c()V
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    if-nez v0, :cond_12

    .line 2
    new-instance v0, Landroidx/lifecycle/h;

    invoke-direct {v0, p0}, Landroidx/lifecycle/h;-><init>(Landroidx/lifecycle/g;)V

    iput-object v0, p0, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    .line 3
    new-instance v0, Landroidx/savedstate/b;

    invoke-direct {v0, p0}, Landroidx/savedstate/b;-><init>(Landroidx/savedstate/c;)V

    .line 4
    iput-object v0, p0, Landroidx/fragment/app/v0;->f:Landroidx/savedstate/b;

    :cond_12
    return-void
.end method

.method public e()Landroidx/savedstate/a;
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/v0;->c()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/v0;->f:Landroidx/savedstate/b;

    .line 3
    iget-object v0, v0, Landroidx/savedstate/b;->b:Landroidx/savedstate/a;

    return-object v0
.end method

.method public f()Landroidx/lifecycle/s;
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/v0;->c()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/v0;->d:Landroidx/lifecycle/s;

    return-object v0
.end method
