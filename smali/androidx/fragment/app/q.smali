###### Class androidx.fragment.app.q (androidx.fragment.app.q)
.class public Landroidx/fragment/app/q;
.super Landroidx/activity/ComponentActivity;
.source "SourceFile"

# interfaces
.implements Ly/a$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/q$a;
    }
.end annotation


# instance fields
.field public final k:Landroidx/fragment/app/w;

.field public final l:Landroidx/lifecycle/h;

.field public m:Z

.field public n:Z

.field public o:Z


# direct methods
.method public constructor <init>()V
    .registers 4

    .line 1
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    .line 2
    new-instance v0, Landroidx/fragment/app/q$a;

    invoke-direct {v0, p0}, Landroidx/fragment/app/q$a;-><init>(Landroidx/fragment/app/q;)V

    .line 3
    new-instance v1, Landroidx/fragment/app/w;

    const-string v2, "callbacks == null"

    invoke-static {v0, v2}, Ld/a;->c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {v1, v0}, Landroidx/fragment/app/w;-><init>(Landroidx/fragment/app/y;)V

    .line 4
    iput-object v1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 5
    new-instance v0, Landroidx/lifecycle/h;

    invoke-direct {v0, p0}, Landroidx/lifecycle/h;-><init>(Landroidx/lifecycle/g;)V

    iput-object v0, p0, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/fragment/app/q;->o:Z

    .line 7
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->g:Landroidx/savedstate/b;

    .line 8
    iget-object v0, v0, Landroidx/savedstate/b;->b:Landroidx/savedstate/a;

    .line 9
    new-instance v1, Landroidx/fragment/app/o;

    invoke-direct {v1, p0}, Landroidx/fragment/app/o;-><init>(Landroidx/fragment/app/q;)V

    const-string v2, "android:support:fragments"

    invoke-virtual {v0, v2, v1}, Landroidx/savedstate/a;->b(Ljava/lang/String;Landroidx/savedstate/a$b;)V

    .line 10
    new-instance v0, Landroidx/fragment/app/p;

    invoke-direct {v0, p0}, Landroidx/fragment/app/p;-><init>(Landroidx/fragment/app/q;)V

    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->l(Lb/b;)V

    return-void
.end method

.method public static p(Landroidx/fragment/app/b0;Landroidx/lifecycle/d$c;)Z
    .registers 9

    .line 1
    sget-object v0, Landroidx/lifecycle/d$c;->g:Landroidx/lifecycle/d$c;

    .line 2
    iget-object p0, p0, Landroidx/fragment/app/b0;->c:Landroidx/fragment/app/i0;

    invoke-virtual {p0}, Landroidx/fragment/app/i0;->i()Ljava/util/List;

    move-result-object p0

    .line 3
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v1, 0x0

    move v2, v1

    :cond_e
    :goto_e
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6f

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/n;

    if-nez v3, :cond_1d

    goto :goto_e

    .line 4
    :cond_1d
    iget-object v4, v3, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-nez v4, :cond_23

    const/4 v4, 0x0

    goto :goto_27

    :cond_23
    invoke-virtual {v4}, Landroidx/fragment/app/y;->j()Ljava/lang/Object;

    move-result-object v4

    :goto_27
    if-eqz v4, :cond_32

    .line 5
    invoke-virtual {v3}, Landroidx/fragment/app/n;->l()Landroidx/fragment/app/b0;

    move-result-object v4

    .line 6
    invoke-static {v4, p1}, Landroidx/fragment/app/q;->p(Landroidx/fragment/app/b0;Landroidx/lifecycle/d$c;)Z

    move-result v4

    or-int/2addr v2, v4

    .line 7
    :cond_32
    iget-object v4, v3, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    const-string v5, "setCurrentState"

    const/4 v6, 0x1

    if-eqz v4, :cond_56

    .line 8
    invoke-virtual {v4}, Landroidx/fragment/app/v0;->c()V

    .line 9
    iget-object v4, v4, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    .line 10
    iget-object v4, v4, Landroidx/lifecycle/h;->b:Landroidx/lifecycle/d$c;

    .line 11
    invoke-virtual {v4, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-ltz v4, :cond_48

    move v4, v6

    goto :goto_49

    :cond_48
    move v4, v1

    :goto_49
    if-eqz v4, :cond_56

    .line 12
    iget-object v2, v3, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    .line 13
    iget-object v2, v2, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    .line 14
    invoke-virtual {v2, v5}, Landroidx/lifecycle/h;->d(Ljava/lang/String;)V

    .line 15
    invoke-virtual {v2, p1}, Landroidx/lifecycle/h;->g(Landroidx/lifecycle/d$c;)V

    move v2, v6

    .line 16
    :cond_56
    iget-object v4, v3, Landroidx/fragment/app/n;->Q:Landroidx/lifecycle/h;

    .line 17
    iget-object v4, v4, Landroidx/lifecycle/h;->b:Landroidx/lifecycle/d$c;

    .line 18
    invoke-virtual {v4, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-ltz v4, :cond_62

    move v4, v6

    goto :goto_63

    :cond_62
    move v4, v1

    :goto_63
    if-eqz v4, :cond_e

    .line 19
    iget-object v2, v3, Landroidx/fragment/app/n;->Q:Landroidx/lifecycle/h;

    .line 20
    invoke-virtual {v2, v5}, Landroidx/lifecycle/h;->d(Ljava/lang/String;)V

    .line 21
    invoke-virtual {v2, p1}, Landroidx/lifecycle/h;->g(Landroidx/lifecycle/d$c;)V

    move v2, v6

    goto :goto_e

    :cond_6f
    return v2
.end method


# virtual methods
.method public final b(I)V
    .registers 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    return-void
.end method

.method public dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .registers 7

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 2
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v0, "Local FragmentActivity "

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 3
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v0, " State:"

    .line 4
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "  "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 6
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v1, "mCreated="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 7
    iget-boolean v1, p0, Landroidx/fragment/app/q;->m:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    const-string v1, " mResumed="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 8
    iget-boolean v1, p0, Landroidx/fragment/app/q;->n:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    const-string v1, " mStopped="

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 9
    iget-boolean v1, p0, Landroidx/fragment/app/q;->o:Z

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v1

    if-eqz v1, :cond_5a

    .line 11
    invoke-static {p0}, Lv0/a;->b(Landroidx/lifecycle/g;)Lv0/a;

    move-result-object v1

    invoke-virtual {v1, v0, p2, p3, p4}, Lv0/a;->a(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 12
    :cond_5a
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 13
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    .line 14
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/b0;->y(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    return-void
.end method

.method public o()Landroidx/fragment/app/b0;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    return-object v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 2
    invoke-super {p0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->onActivityResult(IILandroid/content/Intent;)V

    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 2
    invoke-super {p0, p1}, Landroid/app/Activity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/b0;->k(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .registers 3

    .line 1
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    iget-object p1, p0, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    sget-object v0, Landroidx/lifecycle/d$b;->ON_CREATE:Landroidx/lifecycle/d$b;

    invoke-virtual {p1, v0}, Landroidx/lifecycle/h;->e(Landroidx/lifecycle/d$b;)V

    .line 3
    iget-object p1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 4
    iget-object p1, p1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object p1, p1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {p1}, Landroidx/fragment/app/b0;->m()V

    return-void
.end method

.method public onCreatePanelMenu(ILandroid/view/Menu;)Z
    .registers 5

    if-nez p1, :cond_16

    .line 1
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result p1

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    invoke-virtual {p0}, Landroid/app/Activity;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v1

    .line 3
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v0, p2, v1}, Landroidx/fragment/app/b0;->n(Landroid/view/Menu;Landroid/view/MenuInflater;)Z

    move-result p2

    or-int/2addr p1, p2

    return p1

    .line 4
    :cond_16
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    .line 3
    iget-object v0, v0, Landroidx/fragment/app/b0;->f:Landroidx/fragment/app/z;

    .line 4
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/z;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_13

    .line 5
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_13
    return-object v0
.end method

.method public onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .registers 6

    .line 6
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 7
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    .line 8
    iget-object v0, v0, Landroidx/fragment/app/b0;->f:Landroidx/fragment/app/z;

    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, p1, p2, p3}, Landroidx/fragment/app/z;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_14

    .line 10
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_14
    return-object v0
.end method

.method public onDestroy()V
    .registers 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 3
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v0}, Landroidx/fragment/app/b0;->o()V

    .line 4
    iget-object v0, p0, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    sget-object v1, Landroidx/lifecycle/d$b;->ON_DESTROY:Landroidx/lifecycle/d$b;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/h;->e(Landroidx/lifecycle/d$b;)V

    return-void
.end method

.method public onLowMemory()V
    .registers 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onLowMemory()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 3
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v0}, Landroidx/fragment/app/b0;->p()V

    return-void
.end method

.method public onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .registers 4

    .line 1
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    move-result v0

    if-eqz v0, :cond_8

    const/4 p1, 0x1

    return p1

    :cond_8
    if-eqz p1, :cond_1a

    const/4 v0, 0x6

    if-eq p1, v0, :cond_f

    const/4 p1, 0x0

    return p1

    .line 2
    :cond_f
    iget-object p1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 3
    iget-object p1, p1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object p1, p1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {p1, p2}, Landroidx/fragment/app/b0;->l(Landroid/view/MenuItem;)Z

    move-result p1

    return p1

    .line 4
    :cond_1a
    iget-object p1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 5
    iget-object p1, p1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object p1, p1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {p1, p2}, Landroidx/fragment/app/b0;->r(Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public onMultiWindowModeChanged(Z)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/b0;->q(Z)V

    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .registers 3
    .param p1    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 2
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    return-void
.end method

.method public onPanelClosed(ILandroid/view/Menu;)V
    .registers 4

    if-nez p1, :cond_b

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v0, p2}, Landroidx/fragment/app/b0;->s(Landroid/view/Menu;)V

    .line 3
    :cond_b
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onPanelClosed(ILandroid/view/Menu;)V

    return-void
.end method

.method public onPause()V
    .registers 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/q;->n:Z

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    const/4 v1, 0x5

    .line 5
    invoke-virtual {v0, v1}, Landroidx/fragment/app/b0;->w(I)V

    .line 6
    iget-object v0, p0, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    sget-object v1, Landroidx/lifecycle/d$b;->ON_PAUSE:Landroidx/lifecycle/d$b;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/h;->e(Landroidx/lifecycle/d$b;)V

    return-void
.end method

.method public onPictureInPictureModeChanged(Z)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/b0;->u(Z)V

    return-void
.end method

.method public onPostResume()V
    .registers 4

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    sget-object v1, Landroidx/lifecycle/d$b;->ON_RESUME:Landroidx/lifecycle/d$b;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/h;->e(Landroidx/lifecycle/d$b;)V

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v0, v0, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    const/4 v1, 0x0

    .line 5
    iput-boolean v1, v0, Landroidx/fragment/app/b0;->B:Z

    .line 6
    iput-boolean v1, v0, Landroidx/fragment/app/b0;->C:Z

    .line 7
    iget-object v2, v0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 8
    iput-boolean v1, v2, Landroidx/fragment/app/e0;->g:Z

    const/4 v1, 0x7

    .line 9
    invoke-virtual {v0, v1}, Landroidx/fragment/app/b0;->w(I)V

    return-void
.end method

.method public onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .registers 4

    if-nez p1, :cond_13

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result p1

    .line 2
    iget-object p2, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 3
    iget-object p2, p2, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object p2, p2, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {p2, p3}, Landroidx/fragment/app/b0;->v(Landroid/view/Menu;)Z

    move-result p2

    or-int/2addr p1, p2

    return p1

    .line 4
    :cond_13
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 2
    invoke-super {p0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    return-void
.end method

.method public onResume()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 2
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Landroidx/fragment/app/q;->n:Z

    .line 4
    iget-object v1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 5
    iget-object v1, v1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v1, v1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v1, v0}, Landroidx/fragment/app/b0;->C(Z)Z

    return-void
.end method

.method public onStart()V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    .line 2
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Landroidx/fragment/app/q;->o:Z

    .line 4
    iget-boolean v1, p0, Landroidx/fragment/app/q;->m:Z

    const/4 v2, 0x1

    if-nez v1, :cond_24

    .line 5
    iput-boolean v2, p0, Landroidx/fragment/app/q;->m:Z

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 7
    iget-object v1, v1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v1, v1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    .line 8
    iput-boolean v0, v1, Landroidx/fragment/app/b0;->B:Z

    .line 9
    iput-boolean v0, v1, Landroidx/fragment/app/b0;->C:Z

    .line 10
    iget-object v3, v1, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 11
    iput-boolean v0, v3, Landroidx/fragment/app/e0;->g:Z

    const/4 v3, 0x4

    .line 12
    invoke-virtual {v1, v3}, Landroidx/fragment/app/b0;->w(I)V

    .line 13
    :cond_24
    iget-object v1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 14
    iget-object v1, v1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v1, v1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    invoke-virtual {v1, v2}, Landroidx/fragment/app/b0;->C(Z)Z

    .line 15
    iget-object v1, p0, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    sget-object v2, Landroidx/lifecycle/d$b;->ON_START:Landroidx/lifecycle/d$b;

    invoke-virtual {v1, v2}, Landroidx/lifecycle/h;->e(Landroidx/lifecycle/d$b;)V

    .line 16
    iget-object v1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 17
    iget-object v1, v1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v1, v1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    .line 18
    iput-boolean v0, v1, Landroidx/fragment/app/b0;->B:Z

    .line 19
    iput-boolean v0, v1, Landroidx/fragment/app/b0;->C:Z

    .line 20
    iget-object v2, v1, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 21
    iput-boolean v0, v2, Landroidx/fragment/app/e0;->g:Z

    const/4 v0, 0x5

    .line 22
    invoke-virtual {v1, v0}, Landroidx/fragment/app/b0;->w(I)V

    return-void
.end method

.method public onStateNotSaved()V
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->a()V

    return-void
.end method

.method public onStop()V
    .registers 4

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/q;->o:Z

    .line 3
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object v1

    sget-object v2, Landroidx/lifecycle/d$c;->f:Landroidx/lifecycle/d$c;

    invoke-static {v1, v2}, Landroidx/fragment/app/q;->p(Landroidx/fragment/app/b0;Landroidx/lifecycle/d$c;)Z

    move-result v1

    if-nez v1, :cond_6

    .line 4
    iget-object v1, p0, Landroidx/fragment/app/q;->k:Landroidx/fragment/app/w;

    .line 5
    iget-object v1, v1, Landroidx/fragment/app/w;->a:Landroidx/fragment/app/y;

    iget-object v1, v1, Landroidx/fragment/app/y;->g:Landroidx/fragment/app/b0;

    .line 6
    iput-boolean v0, v1, Landroidx/fragment/app/b0;->C:Z

    .line 7
    iget-object v2, v1, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 8
    iput-boolean v0, v2, Landroidx/fragment/app/e0;->g:Z

    const/4 v0, 0x4

    .line 9
    invoke-virtual {v1, v0}, Landroidx/fragment/app/b0;->w(I)V

    .line 10
    iget-object v0, p0, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    sget-object v1, Landroidx/lifecycle/d$b;->ON_STOP:Landroidx/lifecycle/d$b;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/h;->e(Landroidx/lifecycle/d$b;)V

    return-void
.end method

.method public q()V
    .registers 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    return-void
.end method

###### Class androidx.fragment.app.q.a (androidx.fragment.app.q$a)
.class public Landroidx/fragment/app/q$a;
.super Landroidx/fragment/app/y;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/t;
.implements Landroidx/activity/f;
.implements Landroidx/activity/result/f;
.implements Landroidx/fragment/app/f0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/fragment/app/y<",
        "Landroidx/fragment/app/q;",
        ">;",
        "Landroidx/lifecycle/t;",
        "Landroidx/activity/f;",
        "Landroidx/activity/result/f;",
        "Landroidx/fragment/app/f0;"
    }
.end annotation


# instance fields
.field public final synthetic h:Landroidx/fragment/app/q;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/q;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    .line 2
    invoke-direct {p0, p1}, Landroidx/fragment/app/y;-><init>(Landroidx/fragment/app/q;)V

    return-void
.end method


# virtual methods
.method public a()Landroidx/lifecycle/d;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    iget-object v0, v0, Landroidx/fragment/app/q;->l:Landroidx/lifecycle/h;

    return-object v0
.end method

.method public b(Landroidx/fragment/app/b0;Landroidx/fragment/app/n;)V
    .registers 3

    .line 1
    iget-object p1, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public c(I)Landroid/view/View;
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    invoke-virtual {v0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public d()Landroidx/activity/OnBackPressedDispatcher;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    .line 2
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->i:Landroidx/activity/OnBackPressedDispatcher;

    return-object v0
.end method

.method public f()Landroidx/lifecycle/s;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->f()Landroidx/lifecycle/s;

    move-result-object v0

    return-object v0
.end method

.method public g()Z
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_10

    .line 2
    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_10

    const/4 v0, 0x1

    goto :goto_11

    :cond_10
    const/4 v0, 0x0

    :goto_11
    return v0
.end method

.method public h()Landroidx/activity/result/e;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    .line 2
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->j:Landroidx/activity/result/e;

    return-object v0
.end method

.method public i(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .registers 6

    .line 1
    iget-object p2, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0, p3, p4}, Landroidx/fragment/app/q;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    return-void
.end method

.method public j()Ljava/lang/Object;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    return-object v0
.end method

.method public k()Landroid/view/LayoutInflater;
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    invoke-virtual {v0, v1}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    return-object v0
.end method

.method public l(Landroidx/fragment/app/n;)Z
    .registers 2

    .line 1
    iget-object p1, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public m()V
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/q$a;->h:Landroidx/fragment/app/q;

    invoke-virtual {v0}, Landroidx/fragment/app/q;->q()V

    return-void
.end method
