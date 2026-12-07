###### Class androidx.fragment.app.o (androidx.fragment.app.o)
.class public Landroidx/fragment/app/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/savedstate/a$b;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/q;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/q;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/o;->a:Landroidx/fragment/app/q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Landroid/os/Bundle;
    .registers 5

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 2
    iget-object v1, p0, Landroidx/fragment/app/o;->a:Landroidx/fragment/app/q;

    .line 3
    :cond_7
    invoke-virtual {v1}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object v2

    sget-object v3, Landroidx/lifecycle/d$c;->f:Landroidx/lifecycle/d$c;

    invoke-static {v2, v3}, Landroidx/fragment/app/q;->p(Landroidx/fragment/app/b0;Landroidx/lifecycle/d$c;)Z

    move-result v2

    if-nez v2, :cond_7

    .line 4
    iget-object v1, p0, Landroidx/fragment/app/o;->a:Landroidx/fragment/app/q;

    iget-object v1, v1, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    sget-object v2, Landroidx/lifecycle/d$b;->ON_STOP:Landroidx/lifecycle/d$b;

    invoke-virtual {v1, v2}, Landroidx/lifecycle/h;->e(Landroidx/lifecycle/d$b;)V

    .line 5
    iget-object v1, p0, Landroidx/fragment/app/o;->a:Landroidx/fragment/app/q;

    iget-object v1, v1, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 6
    iget-object v1, v1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v1, v1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v1}, Landroidx/fragment/app/b0;->a0()Landroid/os/Parcelable;

    move-result-object v1

    if-eqz v1, :cond_2f

    const-string v2, "android:support:fragments"

    .line 7
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    :cond_2f
    return-object v0
.end method
