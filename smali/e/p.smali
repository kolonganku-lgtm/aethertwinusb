###### Class e.p (e.p)
.class public Le/p;
.super Le/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le/p$d;,
        Le/p$c;,
        Le/p$e;
    }
.end annotation


# instance fields
.field public a:Landroidx/appcompat/widget/e0;

.field public b:Z

.field public c:Landroid/view/Window$Callback;

.field public d:Z

.field public e:Z

.field public f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Le/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Landroid/view/Window$Callback;)V
    .registers 7

    .line 1
    invoke-direct {p0}, Le/a;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le/p;->f:Ljava/util/ArrayList;

    .line 3
    new-instance v0, Le/p$a;

    invoke-direct {v0, p0}, Le/p$a;-><init>(Le/p;)V

    iput-object v0, p0, Le/p;->g:Ljava/lang/Runnable;

    .line 4
    new-instance v0, Le/p$b;

    invoke-direct {v0, p0}, Le/p$b;-><init>(Le/p;)V

    .line 5
    new-instance v1, Landroidx/appcompat/widget/d1;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Landroidx/appcompat/widget/d1;-><init>(Landroidx/appcompat/widget/Toolbar;Z)V

    iput-object v1, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    .line 6
    new-instance v1, Le/p$e;

    invoke-direct {v1, p0, p3}, Le/p$e;-><init>(Le/p;Landroid/view/Window$Callback;)V

    iput-object v1, p0, Le/p;->c:Landroid/view/Window$Callback;

    .line 7
    iget-object p3, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {p3, v1}, Landroidx/appcompat/widget/e0;->setWindowCallback(Landroid/view/Window$Callback;)V

    .line 8
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/Toolbar;->setOnMenuItemClickListener(Landroidx/appcompat/widget/Toolbar$f;)V

    .line 9
    iget-object p1, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {p1, p2}, Landroidx/appcompat/widget/e0;->setWindowTitle(Ljava/lang/CharSequence;)V

    return-void
.end method


# virtual methods
.method public a()Z
    .registers 2

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->h()Z

    move-result v0

    return v0
.end method

.method public b()Z
    .registers 2

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->p()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 2
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->collapseActionView()V

    const/4 v0, 0x1

    return v0

    :cond_f
    const/4 v0, 0x0

    return v0
.end method

.method public c(Z)V
    .registers 5

    .line 1
    iget-boolean v0, p0, Le/p;->e:Z

    if-ne p1, v0, :cond_5

    return-void

    .line 2
    :cond_5
    iput-boolean p1, p0, Le/p;->e:Z

    .line 3
    iget-object v0, p0, Le/p;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_e
    if-ge v1, v0, :cond_1e

    .line 4
    iget-object v2, p0, Le/p;->f:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le/a$b;

    invoke-interface {v2, p1}, Le/a$b;->a(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_e

    :cond_1e
    return-void
.end method

.method public d()I
    .registers 2

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->l()I

    move-result v0

    return v0
.end method

.method public e()Landroid/content/Context;
    .registers 2

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->g()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public f()Z
    .registers 4

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->s()Landroid/view/ViewGroup;

    move-result-object v0

    iget-object v1, p0, Le/p;->g:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 2
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->s()Landroid/view/ViewGroup;

    move-result-object v0

    iget-object v1, p0, Le/p;->g:Ljava/lang/Runnable;

    sget-object v2, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 3
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    const/4 v0, 0x1

    return v0
.end method

.method public g(Landroid/content/res/Configuration;)V
    .registers 2

    return-void
.end method

.method public h()V
    .registers 3

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->s()Landroid/view/ViewGroup;

    move-result-object v0

    iget-object v1, p0, Le/p;->g:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeCallbacks(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public i(ILandroid/view/KeyEvent;)Z
    .registers 7

    .line 1
    invoke-virtual {p0}, Le/p;->r()Landroid/view/Menu;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_24

    if-eqz p2, :cond_e

    .line 2
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDeviceId()I

    move-result v2

    goto :goto_f

    :cond_e
    const/4 v2, -0x1

    .line 3
    :goto_f
    invoke-static {v2}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    move-result-object v2

    .line 4
    invoke-virtual {v2}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    move-result v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_1b

    goto :goto_1c

    :cond_1b
    move v3, v1

    :goto_1c
    invoke-interface {v0, v3}, Landroid/view/Menu;->setQwertyMode(Z)V

    .line 5
    invoke-interface {v0, p1, p2, v1}, Landroid/view/Menu;->performShortcut(ILandroid/view/KeyEvent;I)Z

    move-result p1

    return p1

    :cond_24
    return v1
.end method

.method public j(Landroid/view/KeyEvent;)Z
    .registers 3

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_c

    .line 2
    iget-object p1, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {p1}, Landroidx/appcompat/widget/e0;->a()Z

    :cond_c
    return v0
.end method

.method public k()Z
    .registers 2

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->a()Z

    move-result v0

    return v0
.end method

.method public l(Z)V
    .registers 2

    return-void
.end method

.method public m(Z)V
    .registers 5

    const/4 v0, 0x4

    if-eqz p1, :cond_5

    move p1, v0

    goto :goto_6

    :cond_5
    const/4 p1, 0x0

    .line 1
    :goto_6
    iget-object v1, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v1}, Landroidx/appcompat/widget/e0;->l()I

    move-result v1

    .line 2
    iget-object v2, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    and-int/2addr p1, v0

    const/4 v0, -0x5

    and-int/2addr v0, v1

    or-int/2addr p1, v0

    invoke-interface {v2, p1}, Landroidx/appcompat/widget/e0;->w(I)V

    return-void
.end method

.method public n(Z)V
    .registers 2

    return-void
.end method

.method public o(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    if-eqz p1, :cond_d

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->g()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_e

    :cond_d
    const/4 p1, 0x0

    :goto_e
    invoke-interface {v0, p1}, Landroidx/appcompat/widget/e0;->setTitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public p(Ljava/lang/CharSequence;)V
    .registers 3

    .line 1
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0, p1}, Landroidx/appcompat/widget/e0;->setWindowTitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final r()Landroid/view/Menu;
    .registers 4

    .line 1
    iget-boolean v0, p0, Le/p;->d:Z

    if-nez v0, :cond_16

    .line 2
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    new-instance v1, Le/p$c;

    invoke-direct {v1, p0}, Le/p$c;-><init>(Le/p;)V

    new-instance v2, Le/p$d;

    invoke-direct {v2, p0}, Le/p$d;-><init>(Le/p;)V

    invoke-interface {v0, v1, v2}, Landroidx/appcompat/widget/e0;->j(Landroidx/appcompat/view/menu/i$a;Landroidx/appcompat/view/menu/e$a;)V

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Le/p;->d:Z

    .line 4
    :cond_16
    iget-object v0, p0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->o()Landroid/view/Menu;

    move-result-object v0

    return-object v0
.end method

###### Class e.p.a (e.p$a)
.class public Le/p$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Le/p;


# direct methods
.method public constructor <init>(Le/p;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/p$a;->d:Le/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 7

    .line 1
    iget-object v0, p0, Le/p$a;->d:Le/p;

    .line 2
    invoke-virtual {v0}, Le/p;->r()Landroid/view/Menu;

    move-result-object v1

    .line 3
    instance-of v2, v1, Landroidx/appcompat/view/menu/e;

    const/4 v3, 0x0

    if-eqz v2, :cond_f

    move-object v2, v1

    check-cast v2, Landroidx/appcompat/view/menu/e;

    goto :goto_10

    :cond_f
    move-object v2, v3

    :goto_10
    if-eqz v2, :cond_15

    .line 4
    invoke-virtual {v2}, Landroidx/appcompat/view/menu/e;->y()V

    .line 5
    :cond_15
    :try_start_15
    invoke-interface {v1}, Landroid/view/Menu;->clear()V

    .line 6
    iget-object v4, v0, Le/p;->c:Landroid/view/Window$Callback;

    const/4 v5, 0x0

    invoke-interface {v4, v5, v1}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result v4

    if-eqz v4, :cond_29

    iget-object v0, v0, Le/p;->c:Landroid/view/Window$Callback;

    .line 7
    invoke-interface {v0, v5, v3, v1}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result v0

    if-nez v0, :cond_2c

    .line 8
    :cond_29
    invoke-interface {v1}, Landroid/view/Menu;->clear()V
    :try_end_2c
    .catchall {:try_start_15 .. :try_end_2c} :catchall_32

    :cond_2c
    if-eqz v2, :cond_31

    .line 9
    invoke-virtual {v2}, Landroidx/appcompat/view/menu/e;->x()V

    :cond_31
    return-void

    :catchall_32
    move-exception v0

    if-eqz v2, :cond_38

    invoke-virtual {v2}, Landroidx/appcompat/view/menu/e;->x()V

    .line 10
    :cond_38
    throw v0
.end method

###### Class e.p.b (e.p$b)
.class public Le/p$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/widget/Toolbar$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Le/p;


# direct methods
.method public constructor <init>(Le/p;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/p$b;->a:Le/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class e.p.c (e.p$c)
.class public final Le/p$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/i$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public d:Z

.field public final synthetic e:Le/p;


# direct methods
.method public constructor <init>(Le/p;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/p$c;->e:Le/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Landroidx/appcompat/view/menu/e;Z)V
    .registers 4

    .line 1
    iget-boolean p2, p0, Le/p$c;->d:Z

    if-eqz p2, :cond_5

    return-void

    :cond_5
    const/4 p2, 0x1

    .line 2
    iput-boolean p2, p0, Le/p$c;->d:Z

    .line 3
    iget-object p2, p0, Le/p$c;->e:Le/p;

    iget-object p2, p2, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {p2}, Landroidx/appcompat/widget/e0;->i()V

    .line 4
    iget-object p2, p0, Le/p$c;->e:Le/p;

    iget-object p2, p2, Le/p;->c:Landroid/view/Window$Callback;

    if-eqz p2, :cond_1a

    const/16 v0, 0x6c

    .line 5
    invoke-interface {p2, v0, p1}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    :cond_1a
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Le/p$c;->d:Z

    return-void
.end method

.method public c(Landroidx/appcompat/view/menu/e;)Z
    .registers 4

    .line 1
    iget-object v0, p0, Le/p$c;->e:Le/p;

    iget-object v0, v0, Le/p;->c:Landroid/view/Window$Callback;

    if-eqz v0, :cond_d

    const/16 v1, 0x6c

    .line 2
    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    const/4 p1, 0x1

    return p1

    :cond_d
    const/4 p1, 0x0

    return p1
.end method

###### Class e.p.d (e.p$d)
.class public final Le/p$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/e$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field public final synthetic d:Le/p;


# direct methods
.method public constructor <init>(Le/p;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/p$d;->d:Le/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/appcompat/view/menu/e;)V
    .registers 6

    .line 1
    iget-object v0, p0, Le/p$d;->d:Le/p;

    iget-object v1, v0, Le/p;->c:Landroid/view/Window$Callback;

    if-eqz v1, :cond_2b

    .line 2
    iget-object v0, v0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->e()Z

    move-result v0

    const/16 v1, 0x6c

    if-eqz v0, :cond_18

    .line 3
    iget-object v0, p0, Le/p$d;->d:Le/p;

    iget-object v0, v0, Le/p;->c:Landroid/view/Window$Callback;

    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    goto :goto_2b

    .line 4
    :cond_18
    iget-object v0, p0, Le/p$d;->d:Le/p;

    iget-object v0, v0, Le/p;->c:Landroid/view/Window$Callback;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-interface {v0, v2, v3, p1}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result v0

    if-eqz v0, :cond_2b

    .line 5
    iget-object v0, p0, Le/p$d;->d:Le/p;

    iget-object v0, v0, Le/p;->c:Landroid/view/Window$Callback;

    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    :cond_2b
    :goto_2b
    return-void
.end method

.method public b(Landroidx/appcompat/view/menu/e;Landroid/view/MenuItem;)Z
    .registers 3

    const/4 p1, 0x0

    return p1
.end method

###### Class e.p.e (e.p$e)
.class public Le/p$e;
.super Li/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic e:Le/p;


# direct methods
.method public constructor <init>(Le/p;Landroid/view/Window$Callback;)V
    .registers 3

    .line 1
    iput-object p1, p0, Le/p$e;->e:Le/p;

    .line 2
    invoke-direct {p0, p2}, Li/i;-><init>(Landroid/view/Window$Callback;)V

    return-void
.end method


# virtual methods
.method public onCreatePanelView(I)Landroid/view/View;
    .registers 3

    if-nez p1, :cond_10

    .line 1
    new-instance p1, Landroid/view/View;

    iget-object v0, p0, Le/p$e;->e:Le/p;

    iget-object v0, v0, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {v0}, Landroidx/appcompat/widget/e0;->g()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    return-object p1

    .line 2
    :cond_10
    iget-object v0, p0, Li/i;->d:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onCreatePanelView(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .registers 5

    .line 1
    iget-object v0, p0, Li/i;->d:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2, p3}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result p1

    if-eqz p1, :cond_18

    .line 2
    iget-object p2, p0, Le/p$e;->e:Le/p;

    iget-boolean p3, p2, Le/p;->b:Z

    if-nez p3, :cond_18

    .line 3
    iget-object p2, p2, Le/p;->a:Landroidx/appcompat/widget/e0;

    invoke-interface {p2}, Landroidx/appcompat/widget/e0;->d()V

    .line 4
    iget-object p2, p0, Le/p$e;->e:Le/p;

    const/4 p3, 0x1

    iput-boolean p3, p2, Le/p;->b:Z

    :cond_18
    return p1
.end method
