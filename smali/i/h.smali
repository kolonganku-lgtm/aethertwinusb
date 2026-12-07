###### Class i.h (i.h)
.class public Li/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Li0/r;",
            ">;"
        }
    .end annotation
.end field

.field public b:J

.field public c:Landroid/view/animation/Interpolator;

.field public d:Li0/s;

.field public e:Z

.field public final f:Li0/t;


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 2
    iput-wide v0, p0, Li/h;->b:J

    .line 3
    new-instance v0, Li/h$a;

    invoke-direct {v0, p0}, Li/h$a;-><init>(Li/h;)V

    iput-object v0, p0, Li/h;->f:Li0/t;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Li/h;->a:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public a()V
    .registers 3

    .line 1
    iget-boolean v0, p0, Li/h;->e:Z

    if-nez v0, :cond_5

    return-void

    .line 2
    :cond_5
    iget-object v0, p0, Li/h;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Li0/r;

    .line 3
    invoke-virtual {v1}, Li0/r;->b()V

    goto :goto_b

    :cond_1b
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Li/h;->e:Z

    return-void
.end method

.method public b()V
    .registers 7

    .line 1
    iget-boolean v0, p0, Li/h;->e:Z

    if-eqz v0, :cond_5

    return-void

    .line 2
    :cond_5
    iget-object v0, p0, Li/h;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_b
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_52

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Li0/r;

    .line 3
    iget-wide v2, p0, Li/h;->b:J

    const-wide/16 v4, 0x0

    cmp-long v4, v2, v4

    if-ltz v4, :cond_22

    .line 4
    invoke-virtual {v1, v2, v3}, Li0/r;->c(J)Li0/r;

    .line 5
    :cond_22
    iget-object v2, p0, Li/h;->c:Landroid/view/animation/Interpolator;

    if-eqz v2, :cond_37

    .line 6
    iget-object v3, v1, Li0/r;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_37

    .line 7
    invoke-virtual {v3}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 8
    :cond_37
    iget-object v2, p0, Li/h;->d:Li0/s;

    if-eqz v2, :cond_40

    .line 9
    iget-object v2, p0, Li/h;->f:Li0/t;

    invoke-virtual {v1, v2}, Li0/r;->d(Li0/s;)Li0/r;

    .line 10
    :cond_40
    iget-object v1, v1, Li0/r;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    if-eqz v1, :cond_b

    .line 11
    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->start()V

    goto :goto_b

    :cond_52
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Li/h;->e:Z

    return-void
.end method

###### Class i.h.a (i.h$a)
.class public Li/h$a;
.super Li0/t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Z

.field public b:I

.field public final synthetic c:Li/h;


# direct methods
.method public constructor <init>(Li/h;)V
    .registers 2

    .line 1
    iput-object p1, p0, Li/h$a;->c:Li/h;

    invoke-direct {p0}, Li0/t;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Li/h$a;->a:Z

    .line 3
    iput p1, p0, Li/h$a;->b:I

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .registers 3

    .line 1
    iget p1, p0, Li/h$a;->b:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Li/h$a;->b:I

    iget-object v0, p0, Li/h$a;->c:Li/h;

    iget-object v0, v0, Li/h;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ne p1, v0, :cond_23

    .line 2
    iget-object p1, p0, Li/h$a;->c:Li/h;

    iget-object p1, p1, Li/h;->d:Li0/s;

    if-eqz p1, :cond_1a

    const/4 v0, 0x0

    .line 3
    invoke-interface {p1, v0}, Li0/s;->a(Landroid/view/View;)V

    :cond_1a
    const/4 p1, 0x0

    .line 4
    iput p1, p0, Li/h$a;->b:I

    .line 5
    iput-boolean p1, p0, Li/h$a;->a:Z

    .line 6
    iget-object v0, p0, Li/h$a;->c:Li/h;

    .line 7
    iput-boolean p1, v0, Li/h;->e:Z

    :cond_23
    return-void
.end method

.method public b(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-boolean p1, p0, Li/h$a;->a:Z

    if-eqz p1, :cond_5

    return-void

    :cond_5
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Li/h$a;->a:Z

    .line 3
    iget-object p1, p0, Li/h$a;->c:Li/h;

    iget-object p1, p1, Li/h;->d:Li0/s;

    if-eqz p1, :cond_12

    const/4 v0, 0x0

    .line 4
    invoke-interface {p1, v0}, Li0/s;->b(Landroid/view/View;)V

    :cond_12
    return-void
.end method
