###### Class b1.d (b1.d)
.class public Lb1/d;
.super Landroidx/fragment/app/s0;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "RestrictedApi"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/s0;-><init>()V

    return-void
.end method

.method public static z(Lb1/g;)Z
    .registers 2

    .line 1
    iget-object p0, p0, Lb1/g;->h:Ljava/util/ArrayList;

    .line 2
    invoke-static {p0}, Landroidx/fragment/app/s0;->k(Ljava/util/List;)Z

    move-result p0

    if-eqz p0, :cond_18

    const/4 p0, 0x0

    .line 3
    invoke-static {p0}, Landroidx/fragment/app/s0;->k(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_18

    .line 4
    invoke-static {p0}, Landroidx/fragment/app/s0;->k(Ljava/util/List;)Z

    move-result p0

    if-nez p0, :cond_16

    goto :goto_18

    :cond_16
    const/4 p0, 0x0

    goto :goto_19

    :cond_18
    :goto_18
    const/4 p0, 0x1

    :goto_19
    return p0
.end method


# virtual methods
.method public a(Ljava/lang/Object;Landroid/view/View;)V
    .registers 3

    if-eqz p1, :cond_7

    .line 1
    check-cast p1, Lb1/g;

    .line 2
    invoke-virtual {p1, p2}, Lb1/g;->b(Landroid/view/View;)Lb1/g;

    :cond_7
    return-void
.end method

.method public b(Ljava/lang/Object;Ljava/util/ArrayList;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lb1/g;

    if-nez p1, :cond_5

    return-void

    .line 2
    :cond_5
    instance-of v0, p1, Lb1/l;

    const/4 v1, 0x0

    if-eqz v0, :cond_1e

    .line 3
    check-cast p1, Lb1/l;

    .line 4
    iget-object v0, p1, Lb1/l;->A:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_12
    if-ge v1, v0, :cond_3e

    .line 5
    invoke-virtual {p1, v1}, Lb1/l;->J(I)Lb1/g;

    move-result-object v2

    .line 6
    invoke-virtual {p0, v2, p2}, Lb1/d;->b(Ljava/lang/Object;Ljava/util/ArrayList;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_12

    .line 7
    :cond_1e
    invoke-static {p1}, Lb1/d;->z(Lb1/g;)Z

    move-result v0

    if-nez v0, :cond_3e

    .line 8
    iget-object v0, p1, Lb1/g;->i:Ljava/util/ArrayList;

    .line 9
    invoke-static {v0}, Landroidx/fragment/app/s0;->k(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_3e

    .line 10
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_30
    if-ge v1, v0, :cond_3e

    .line 11
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-virtual {p1, v2}, Lb1/g;->b(Landroid/view/View;)Lb1/g;

    add-int/lit8 v1, v1, 0x1

    goto :goto_30

    :cond_3e
    return-void
.end method

.method public c(Landroid/view/ViewGroup;Ljava/lang/Object;)V
    .registers 6

    .line 1
    check-cast p2, Lb1/g;

    .line 2
    sget-object v0, Lb1/k;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6d

    sget-object v0, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    move-result v0

    if-eqz v0, :cond_6d

    .line 4
    sget-object v0, Lb1/k;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-nez p2, :cond_1b

    .line 5
    sget-object p2, Lb1/k;->a:Lb1/g;

    .line 6
    :cond_1b
    invoke-virtual {p2}, Lb1/g;->k()Lb1/g;

    move-result-object p2

    .line 7
    invoke-static {}, Lb1/k;->a()Lo/a;

    move-result-object v0

    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, p1, v1}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/ArrayList;

    if-eqz v0, :cond_46

    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_46

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_36
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_46

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb1/g;

    .line 12
    invoke-virtual {v2, p1}, Lb1/g;->v(Landroid/view/View;)V

    goto :goto_36

    :cond_46
    if-eqz p2, :cond_4c

    const/4 v0, 0x1

    .line 13
    invoke-virtual {p2, p1, v0}, Lb1/g;->i(Landroid/view/ViewGroup;Z)V

    :cond_4c
    const v0, 0x7f09023c

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb1/f;

    if-nez v2, :cond_6c

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewGroup;->setTag(ILjava/lang/Object;)V

    if-eqz p2, :cond_6d

    .line 16
    new-instance v0, Lb1/k$a;

    invoke-direct {v0, p2, p1}, Lb1/k$a;-><init>(Lb1/g;Landroid/view/ViewGroup;)V

    .line 17
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 18
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    goto :goto_6d

    .line 19
    :cond_6c
    throw v1

    :cond_6d
    :goto_6d
    return-void
.end method

.method public e(Ljava/lang/Object;)Z
    .registers 2

    .line 1
    instance-of p1, p1, Lb1/g;

    return p1
.end method

.method public g(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    if-eqz p1, :cond_9

    .line 1
    check-cast p1, Lb1/g;

    invoke-virtual {p1}, Lb1/g;->k()Lb1/g;

    move-result-object p1

    goto :goto_a

    :cond_9
    const/4 p1, 0x0

    :goto_a
    return-object p1
.end method

.method public l(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    check-cast p1, Lb1/g;

    .line 2
    check-cast p2, Lb1/g;

    .line 3
    check-cast p3, Lb1/g;

    if-eqz p1, :cond_1b

    if-eqz p2, :cond_1b

    .line 4
    new-instance v0, Lb1/l;

    invoke-direct {v0}, Lb1/l;-><init>()V

    .line 5
    invoke-virtual {v0, p1}, Lb1/l;->I(Lb1/g;)Lb1/l;

    .line 6
    invoke-virtual {v0, p2}, Lb1/l;->I(Lb1/g;)Lb1/l;

    const/4 p1, 0x1

    .line 7
    invoke-virtual {v0, p1}, Lb1/l;->K(I)Lb1/l;

    move-object p1, v0

    goto :goto_23

    :cond_1b
    if-eqz p1, :cond_1e

    goto :goto_23

    :cond_1e
    if-eqz p2, :cond_22

    move-object p1, p2

    goto :goto_23

    :cond_22
    const/4 p1, 0x0

    :goto_23
    if-eqz p3, :cond_33

    .line 8
    new-instance p2, Lb1/l;

    invoke-direct {p2}, Lb1/l;-><init>()V

    if-eqz p1, :cond_2f

    .line 9
    invoke-virtual {p2, p1}, Lb1/l;->I(Lb1/g;)Lb1/l;

    .line 10
    :cond_2f
    invoke-virtual {p2, p3}, Lb1/l;->I(Lb1/g;)Lb1/l;

    return-object p2

    :cond_33
    return-object p1
.end method

.method public m(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 5

    .line 1
    new-instance v0, Lb1/l;

    invoke-direct {v0}, Lb1/l;-><init>()V

    if-eqz p1, :cond_c

    .line 2
    check-cast p1, Lb1/g;

    invoke-virtual {v0, p1}, Lb1/l;->I(Lb1/g;)Lb1/l;

    :cond_c
    if-eqz p2, :cond_13

    .line 3
    check-cast p2, Lb1/g;

    invoke-virtual {v0, p2}, Lb1/l;->I(Lb1/g;)Lb1/l;

    :cond_13
    if-eqz p3, :cond_1a

    .line 4
    check-cast p3, Lb1/g;

    invoke-virtual {v0, p3}, Lb1/l;->I(Lb1/g;)Lb1/l;

    :cond_1a
    return-object v0
.end method

.method public o(Ljava/lang/Object;Landroid/view/View;)V
    .registers 3

    if-eqz p1, :cond_7

    .line 1
    check-cast p1, Lb1/g;

    .line 2
    invoke-virtual {p1, p2}, Lb1/g;->x(Landroid/view/View;)Lb1/g;

    :cond_7
    return-void
.end method

.method public p(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lb1/g;

    .line 2
    instance-of v0, p1, Lb1/l;

    const/4 v1, 0x0

    if-eqz v0, :cond_1b

    .line 3
    check-cast p1, Lb1/l;

    .line 4
    iget-object v0, p1, Lb1/l;->A:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_f
    if-ge v1, v0, :cond_5b

    .line 5
    invoke-virtual {p1, v1}, Lb1/l;->J(I)Lb1/g;

    move-result-object v2

    .line 6
    invoke-virtual {p0, v2, p2, p3}, Lb1/d;->p(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_f

    .line 7
    :cond_1b
    invoke-static {p1}, Lb1/d;->z(Lb1/g;)Z

    move-result v0

    if-nez v0, :cond_5b

    .line 8
    iget-object v0, p1, Lb1/g;->i:Ljava/util/ArrayList;

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ne v2, v3, :cond_5b

    .line 10
    invoke-interface {v0, p2}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    move-result v0

    if-eqz v0, :cond_5b

    if-nez p3, :cond_37

    move v0, v1

    goto :goto_3b

    .line 11
    :cond_37
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_3b
    if-ge v1, v0, :cond_49

    .line 12
    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-virtual {p1, v2}, Lb1/g;->b(Landroid/view/View;)Lb1/g;

    add-int/lit8 v1, v1, 0x1

    goto :goto_3b

    .line 13
    :cond_49
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p3

    :goto_4d
    add-int/lit8 p3, p3, -0x1

    if-ltz p3, :cond_5b

    .line 14
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p1, v0}, Lb1/g;->x(Landroid/view/View;)Lb1/g;

    goto :goto_4d

    :cond_5b
    return-void
.end method

.method public q(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Landroid/view/View;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lb1/g;

    .line 2
    new-instance v0, Lb1/d$b;

    invoke-direct {v0, p0, p2, p3}, Lb1/d$b;-><init>(Lb1/d;Landroid/view/View;Ljava/util/ArrayList;)V

    invoke-virtual {p1, v0}, Lb1/g;->a(Lb1/g$d;)Lb1/g;

    return-void
.end method

.method public r(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V
    .registers 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;",
            "Ljava/lang/Object;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;",
            "Ljava/lang/Object;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v0, p1

    check-cast v0, Lb1/g;

    .line 2
    new-instance v9, Lb1/d$c;

    move-object v1, v9

    move-object v2, p0

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    invoke-direct/range {v1 .. v8}, Lb1/d$c;-><init>(Lb1/d;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    invoke-virtual {v0, v9}, Lb1/g;->a(Lb1/g$d;)Lb1/g;

    return-void
.end method

.method public s(Ljava/lang/Object;Landroid/graphics/Rect;)V
    .registers 4

    if-eqz p1, :cond_c

    .line 1
    check-cast p1, Lb1/g;

    .line 2
    new-instance v0, Lb1/d$f;

    invoke-direct {v0, p0, p2}, Lb1/d$f;-><init>(Lb1/d;Landroid/graphics/Rect;)V

    invoke-virtual {p1, v0}, Lb1/g;->B(Lb1/g$c;)V

    :cond_c
    return-void
.end method

.method public t(Ljava/lang/Object;Landroid/view/View;)V
    .registers 4

    if-eqz p2, :cond_14

    .line 1
    check-cast p1, Lb1/g;

    .line 2
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 3
    invoke-virtual {p0, p2, v0}, Landroidx/fragment/app/s0;->j(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 4
    new-instance p2, Lb1/d$a;

    invoke-direct {p2, p0, v0}, Lb1/d$a;-><init>(Lb1/d;Landroid/graphics/Rect;)V

    invoke-virtual {p1, p2}, Lb1/g;->B(Lb1/g$c;)V

    :cond_14
    return-void
.end method

.method public u(Landroidx/fragment/app/n;Ljava/lang/Object;Le0/a;Ljava/lang/Runnable;)V
    .registers 5

    .line 1
    check-cast p2, Lb1/g;

    .line 2
    new-instance p1, Lb1/d$d;

    invoke-direct {p1, p0, p2}, Lb1/d$d;-><init>(Lb1/d;Lb1/g;)V

    invoke-virtual {p3, p1}, Le0/a;->b(Le0/a$a;)V

    .line 3
    new-instance p1, Lb1/d$e;

    invoke-direct {p1, p0, p4}, Lb1/d$e;-><init>(Lb1/d;Ljava/lang/Runnable;)V

    invoke-virtual {p2, p1}, Lb1/g;->a(Lb1/g$d;)Lb1/g;

    return-void
.end method

.method public w(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Landroid/view/View;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lb1/l;

    .line 2
    iget-object v0, p1, Lb1/g;->i:Ljava/util/ArrayList;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_c
    if-ge v2, v1, :cond_1a

    .line 5
    invoke-virtual {p3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    .line 6
    invoke-static {v0, v3}, Landroidx/fragment/app/s0;->d(Ljava/util/List;Landroid/view/View;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_c

    .line 7
    :cond_1a
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    invoke-virtual {p0, p1, p3}, Lb1/d;->b(Ljava/lang/Object;Ljava/util/ArrayList;)V

    return-void
.end method

.method public x(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lb1/l;

    if-eqz p1, :cond_11

    .line 2
    iget-object v0, p1, Lb1/g;->i:Ljava/util/ArrayList;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    iget-object v0, p1, Lb1/g;->i:Ljava/util/ArrayList;

    .line 5
    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lb1/d;->p(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    :cond_11
    return-void
.end method

.method public y(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    if-nez p1, :cond_4

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_4
    new-instance v0, Lb1/l;

    invoke-direct {v0}, Lb1/l;-><init>()V

    .line 2
    check-cast p1, Lb1/g;

    invoke-virtual {v0, p1}, Lb1/l;->I(Lb1/g;)Lb1/l;

    return-object v0
.end method

###### Class b1.d.a (b1.d$a)
.class public Lb1/d$a;
.super Lb1/g$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/d;->t(Ljava/lang/Object;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>(Lb1/d;Landroid/graphics/Rect;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Lb1/g$c;-><init>()V

    return-void
.end method

###### Class b1.d.b (b1.d$b)
.class public Lb1/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb1/g$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/d;->q(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lb1/d;Landroid/view/View;Ljava/util/ArrayList;)V
    .registers 4

    .line 1
    iput-object p2, p0, Lb1/d$b;->a:Landroid/view/View;

    iput-object p3, p0, Lb1/d$b;->b:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lb1/g;)V
    .registers 2

    return-void
.end method

.method public b(Lb1/g;)V
    .registers 2

    .line 1
    invoke-virtual {p1, p0}, Lb1/g;->w(Lb1/g$d;)Lb1/g;

    .line 2
    invoke-virtual {p1, p0}, Lb1/g;->a(Lb1/g$d;)Lb1/g;

    return-void
.end method

.method public c(Lb1/g;)V
    .registers 2

    return-void
.end method

.method public d(Lb1/g;)V
    .registers 5

    .line 1
    invoke-virtual {p1, p0}, Lb1/g;->w(Lb1/g$d;)Lb1/g;

    .line 2
    iget-object p1, p0, Lb1/d$b;->a:Landroid/view/View;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 3
    iget-object p1, p0, Lb1/d$b;->b:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    const/4 v0, 0x0

    move v1, v0

    :goto_12
    if-ge v1, p1, :cond_22

    .line 4
    iget-object v2, p0, Lb1/d$b;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_12

    :cond_22
    return-void
.end method

.method public e(Lb1/g;)V
    .registers 2

    return-void
.end method

###### Class b1.d.c (b1.d$c)
.class public Lb1/d$c;
.super Lb1/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/d;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/util/ArrayList;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/util/ArrayList;

.field public final synthetic g:Lb1/d;


# direct methods
.method public constructor <init>(Lb1/d;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V
    .registers 8

    .line 1
    iput-object p1, p0, Lb1/d$c;->g:Lb1/d;

    iput-object p2, p0, Lb1/d$c;->a:Ljava/lang/Object;

    iput-object p3, p0, Lb1/d$c;->b:Ljava/util/ArrayList;

    iput-object p4, p0, Lb1/d$c;->c:Ljava/lang/Object;

    iput-object p5, p0, Lb1/d$c;->d:Ljava/util/ArrayList;

    iput-object p6, p0, Lb1/d$c;->e:Ljava/lang/Object;

    iput-object p7, p0, Lb1/d$c;->f:Ljava/util/ArrayList;

    invoke-direct {p0}, Lb1/j;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Lb1/g;)V
    .registers 5

    .line 1
    iget-object p1, p0, Lb1/d$c;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    if-eqz p1, :cond_c

    .line 2
    iget-object v1, p0, Lb1/d$c;->g:Lb1/d;

    iget-object v2, p0, Lb1/d$c;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, p1, v2, v0}, Lb1/d;->p(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 3
    :cond_c
    iget-object p1, p0, Lb1/d$c;->c:Ljava/lang/Object;

    if-eqz p1, :cond_17

    .line 4
    iget-object v1, p0, Lb1/d$c;->g:Lb1/d;

    iget-object v2, p0, Lb1/d$c;->d:Ljava/util/ArrayList;

    invoke-virtual {v1, p1, v2, v0}, Lb1/d;->p(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 5
    :cond_17
    iget-object p1, p0, Lb1/d$c;->e:Ljava/lang/Object;

    if-eqz p1, :cond_22

    .line 6
    iget-object v1, p0, Lb1/d$c;->g:Lb1/d;

    iget-object v2, p0, Lb1/d$c;->f:Ljava/util/ArrayList;

    invoke-virtual {v1, p1, v2, v0}, Lb1/d;->p(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    :cond_22
    return-void
.end method

.method public d(Lb1/g;)V
    .registers 2

    .line 1
    invoke-virtual {p1, p0}, Lb1/g;->w(Lb1/g$d;)Lb1/g;

    return-void
.end method

###### Class b1.d.C0027d (b1.d$d)
.class public Lb1/d$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le0/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/d;->u(Landroidx/fragment/app/n;Ljava/lang/Object;Le0/a;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb1/g;


# direct methods
.method public constructor <init>(Lb1/d;Lb1/g;)V
    .registers 3

    .line 1
    iput-object p2, p0, Lb1/d$d;->a:Lb1/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .registers 2

    .line 1
    iget-object v0, p0, Lb1/d$d;->a:Lb1/g;

    invoke-virtual {v0}, Lb1/g;->d()V

    return-void
.end method

###### Class b1.d.e (b1.d$e)
.class public Lb1/d$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb1/g$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/d;->u(Landroidx/fragment/app/n;Ljava/lang/Object;Le0/a;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lb1/d;Ljava/lang/Runnable;)V
    .registers 3

    .line 1
    iput-object p2, p0, Lb1/d$e;->a:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lb1/g;)V
    .registers 2

    return-void
.end method

.method public b(Lb1/g;)V
    .registers 2

    return-void
.end method

.method public c(Lb1/g;)V
    .registers 2

    return-void
.end method

.method public d(Lb1/g;)V
    .registers 2

    .line 1
    iget-object p1, p0, Lb1/d$e;->a:Ljava/lang/Runnable;

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public e(Lb1/g;)V
    .registers 2

    return-void
.end method

###### Class b1.d.f (b1.d$f)
.class public Lb1/d$f;
.super Lb1/g$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/d;->s(Ljava/lang/Object;Landroid/graphics/Rect;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>(Lb1/d;Landroid/graphics/Rect;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Lb1/g$c;-><init>()V

    return-void
.end method
