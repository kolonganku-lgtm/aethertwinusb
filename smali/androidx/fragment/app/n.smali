###### Class androidx.fragment.app.n (androidx.fragment.app.n)
.class public Landroidx/fragment/app/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ComponentCallbacks;
.implements Landroid/view/View$OnCreateContextMenuListener;
.implements Landroidx/lifecycle/g;
.implements Landroidx/lifecycle/t;
.implements Landroidx/savedstate/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/n$b;,
        Landroidx/fragment/app/n$e;,
        Landroidx/fragment/app/n$c;,
        Landroidx/fragment/app/n$f;,
        Landroidx/fragment/app/n$d;
    }
.end annotation


# static fields
.field public static final W:Ljava/lang/Object;


# instance fields
.field public A:Ljava/lang/String;

.field public B:Z

.field public C:Z

.field public D:Z

.field public E:Z

.field public F:Z

.field public G:Landroid/view/ViewGroup;

.field public H:Landroid/view/View;

.field public I:Z

.field public J:Z

.field public K:Landroidx/fragment/app/n$b;

.field public L:Z

.field public M:F

.field public N:Landroid/view/LayoutInflater;

.field public O:Z

.field public P:Landroidx/lifecycle/d$c;

.field public Q:Landroidx/lifecycle/h;

.field public R:Landroidx/fragment/app/v0;

.field public S:Landroidx/lifecycle/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/k<",
            "Landroidx/lifecycle/g;",
            ">;"
        }
    .end annotation
.end field

.field public T:Landroidx/savedstate/b;

.field public U:I

.field public final V:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/n$d;",
            ">;"
        }
    .end annotation
.end field

.field public d:I

.field public e:Landroid/os/Bundle;

.field public f:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/os/Parcelable;",
            ">;"
        }
    .end annotation
.end field

.field public g:Landroid/os/Bundle;

.field public h:Ljava/lang/String;

.field public i:Landroid/os/Bundle;

.field public j:Landroidx/fragment/app/n;

.field public k:Ljava/lang/String;

.field public l:I

.field public m:Ljava/lang/Boolean;

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:I

.field public u:Landroidx/fragment/app/b0;

.field public v:Landroidx/fragment/app/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/fragment/app/y<",
            "*>;"
        }
    .end annotation
.end field

.field public w:Landroidx/fragment/app/b0;

.field public x:Landroidx/fragment/app/n;

.field public y:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/fragment/app/n;->W:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/fragment/app/n;->d:I

    .line 3
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Landroidx/fragment/app/n;->k:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Landroidx/fragment/app/n;->m:Ljava/lang/Boolean;

    .line 6
    new-instance v0, Landroidx/fragment/app/c0;

    invoke-direct {v0}, Landroidx/fragment/app/c0;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/fragment/app/n;->E:Z

    .line 8
    iput-boolean v0, p0, Landroidx/fragment/app/n;->J:Z

    .line 9
    sget-object v0, Landroidx/lifecycle/d$c;->h:Landroidx/lifecycle/d$c;

    iput-object v0, p0, Landroidx/fragment/app/n;->P:Landroidx/lifecycle/d$c;

    .line 10
    new-instance v0, Landroidx/lifecycle/k;

    invoke-direct {v0}, Landroidx/lifecycle/k;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/n;->S:Landroidx/lifecycle/k;

    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/n;->V:Ljava/util/ArrayList;

    .line 13
    new-instance v0, Landroidx/lifecycle/h;

    invoke-direct {v0, p0}, Landroidx/lifecycle/h;-><init>(Landroidx/lifecycle/g;)V

    iput-object v0, p0, Landroidx/fragment/app/n;->Q:Landroidx/lifecycle/h;

    .line 14
    new-instance v0, Landroidx/savedstate/b;

    invoke-direct {v0, p0}, Landroidx/savedstate/b;-><init>(Landroidx/savedstate/c;)V

    .line 15
    iput-object v0, p0, Landroidx/fragment/app/n;->T:Landroidx/savedstate/b;

    return-void
.end method


# virtual methods
.method public A()Ljava/lang/Object;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return-object v1

    .line 2
    :cond_6
    iget-object v0, v0, Landroidx/fragment/app/n$b;->k:Ljava/lang/Object;

    sget-object v2, Landroidx/fragment/app/n;->W:Ljava/lang/Object;

    if-ne v0, v2, :cond_10

    invoke-virtual {p0}, Landroidx/fragment/app/n;->o()Ljava/lang/Object;

    goto :goto_11

    :cond_10
    move-object v1, v0

    :goto_11
    return-object v1
.end method

.method public B()Ljava/lang/Object;
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return-object v1

    .line 2
    :cond_6
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1
.end method

.method public C()Ljava/lang/Object;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return-object v1

    .line 2
    :cond_6
    iget-object v0, v0, Landroidx/fragment/app/n$b;->m:Ljava/lang/Object;

    sget-object v2, Landroidx/fragment/app/n;->W:Ljava/lang/Object;

    if-ne v0, v2, :cond_10

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/n;->B()Ljava/lang/Object;

    goto :goto_11

    :cond_10
    move-object v1, v0

    :goto_11
    return-object v1
.end method

.method public final D(I)Ljava/lang/String;
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->z()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final varargs E(I[Ljava/lang/Object;)Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->z()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final F()Landroidx/fragment/app/n;
    .registers 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->j:Landroidx/fragment/app/n;

    if-eqz v0, :cond_5

    return-object v0

    .line 2
    :cond_5
    iget-object v0, p0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v0, :cond_12

    iget-object v1, p0, Landroidx/fragment/app/n;->k:Ljava/lang/String;

    if-eqz v1, :cond_12

    .line 3
    invoke-virtual {v0, v1}, Landroidx/fragment/app/b0;->G(Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v0

    return-object v0

    :cond_12
    const/4 v0, 0x0

    return-object v0
.end method

.method public final G()Z
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-eqz v0, :cond_a

    iget-boolean v0, p0, Landroidx/fragment/app/n;->n:Z

    if-eqz v0, :cond_a

    const/4 v0, 0x1

    goto :goto_b

    :cond_a
    const/4 v0, 0x0

    :goto_b
    return v0
.end method

.method public final H()Z
    .registers 2

    .line 1
    iget v0, p0, Landroidx/fragment/app/n;->t:I

    if-lez v0, :cond_6

    const/4 v0, 0x1

    goto :goto_7

    :cond_6
    const/4 v0, 0x0

    :goto_7
    return v0
.end method

.method public I()Z
    .registers 2

    const/4 v0, 0x0

    return v0
.end method

.method public final J()Z
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->x:Landroidx/fragment/app/n;

    if-eqz v0, :cond_10

    .line 2
    iget-boolean v1, v0, Landroidx/fragment/app/n;->o:Z

    if-nez v1, :cond_e

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/n;->J()Z

    move-result v0

    if-eqz v0, :cond_10

    :cond_e
    const/4 v0, 0x1

    goto :goto_11

    :cond_10
    const/4 v0, 0x0

    :goto_11
    return v0
.end method

.method public K(IILandroid/content/Intent;)V
    .registers 6
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    if-eqz v0, :cond_35

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Fragment "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " received the following in onActivityResult(): requestCode: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " resultCode: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " data: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "FragmentManager"

    invoke-static {p2, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_35
    return-void
.end method

.method public L(Landroid/content/Context;)V
    .registers 3

    const/4 p1, 0x1

    .line 1
    iput-boolean p1, p0, Landroidx/fragment/app/n;->F:Z

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-nez v0, :cond_9

    const/4 v0, 0x0

    goto :goto_b

    .line 3
    :cond_9
    iget-object v0, v0, Landroidx/fragment/app/y;->d:Landroid/app/Activity;

    :goto_b
    if-eqz v0, :cond_12

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    .line 5
    iput-boolean p1, p0, Landroidx/fragment/app/n;->F:Z

    :cond_12
    return-void
.end method

.method public M(Landroidx/fragment/app/n;)V
    .registers 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    return-void
.end method

.method public N(Landroid/os/Bundle;)V
    .registers 4

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    if-eqz p1, :cond_17

    const-string v1, "android:support:fragments"

    .line 2
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    if-eqz p1, :cond_17

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v1, p1}, Landroidx/fragment/app/b0;->Z(Landroid/os/Parcelable;)V

    .line 4
    iget-object p1, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {p1}, Landroidx/fragment/app/b0;->m()V

    .line 5
    :cond_17
    iget-object p1, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    .line 6
    iget v1, p1, Landroidx/fragment/app/b0;->p:I

    if-lt v1, v0, :cond_1e

    goto :goto_1f

    :cond_1e
    const/4 v0, 0x0

    :goto_1f
    if-nez v0, :cond_24

    .line 7
    invoke-virtual {p1}, Landroidx/fragment/app/b0;->m()V

    :cond_24
    return-void
.end method

.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 5

    .line 1
    iget p3, p0, Landroidx/fragment/app/n;->U:I

    if-eqz p3, :cond_a

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_a
    const/4 p1, 0x0

    return-object p1
.end method

.method public P()V
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    return-void
.end method

.method public Q()V
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    return-void
.end method

.method public R(Landroid/os/Bundle;)Landroid/view/LayoutInflater;
    .registers 3

    .line 1
    iget-object p1, p0, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-eqz p1, :cond_10

    .line 2
    invoke-virtual {p1}, Landroidx/fragment/app/y;->k()Landroid/view/LayoutInflater;

    move-result-object p1

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->f:Landroidx/fragment/app/z;

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/LayoutInflater;->setFactory2(Landroid/view/LayoutInflater$Factory2;)V

    return-object p1

    .line 6
    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public S(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V
    .registers 4

    const/4 p1, 0x1

    .line 1
    iput-boolean p1, p0, Landroidx/fragment/app/n;->F:Z

    .line 2
    iget-object p2, p0, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-nez p2, :cond_9

    const/4 p2, 0x0

    goto :goto_b

    .line 3
    :cond_9
    iget-object p2, p2, Landroidx/fragment/app/y;->d:Landroid/app/Activity;

    :goto_b
    if-eqz p2, :cond_12

    const/4 p2, 0x0

    .line 4
    iput-boolean p2, p0, Landroidx/fragment/app/n;->F:Z

    .line 5
    iput-boolean p1, p0, Landroidx/fragment/app/n;->F:Z

    :cond_12
    return-void
.end method

.method public T(Z)V
    .registers 2

    return-void
.end method

.method public U(Landroid/os/Bundle;)V
    .registers 2

    return-void
.end method

.method public V()V
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    return-void
.end method

.method public W()V
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    return-void
.end method

.method public X(Landroid/view/View;Landroid/os/Bundle;)V
    .registers 3

    return-void
.end method

.method public Y(Landroid/os/Bundle;)V
    .registers 2

    const/4 p1, 0x1

    .line 1
    iput-boolean p1, p0, Landroidx/fragment/app/n;->F:Z

    return-void
.end method

.method public Z(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V
    .registers 7

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v0}, Landroidx/fragment/app/b0;->U()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/n;->s:Z

    .line 3
    new-instance v1, Landroidx/fragment/app/v0;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->f()Landroidx/lifecycle/s;

    move-result-object v2

    invoke-direct {v1, p0, v2}, Landroidx/fragment/app/v0;-><init>(Landroidx/fragment/app/n;Landroidx/lifecycle/s;)V

    iput-object v1, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    .line 4
    invoke-virtual {p0, p1, p2, p3}, Landroidx/fragment/app/n;->O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-eqz p1, :cond_46

    .line 5
    iget-object p1, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    invoke-virtual {p1}, Landroidx/fragment/app/v0;->c()V

    .line 6
    iget-object p1, p0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    iget-object p2, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    const p3, 0x7f09024c

    .line 7
    invoke-virtual {p1, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 8
    iget-object p1, p0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    iget-object p2, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    const p3, 0x7f09024e

    .line 9
    invoke-virtual {p1, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 10
    iget-object p1, p0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    iget-object p2, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    const p3, 0x7f09024d

    .line 11
    invoke-virtual {p1, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 12
    iget-object p1, p0, Landroidx/fragment/app/n;->S:Landroidx/lifecycle/k;

    iget-object p2, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/k;->h(Ljava/lang/Object;)V

    goto :goto_53

    .line 13
    :cond_46
    iget-object p1, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    .line 14
    iget-object p1, p1, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    if-eqz p1, :cond_4d

    goto :goto_4e

    :cond_4d
    const/4 v0, 0x0

    :goto_4e
    if-nez v0, :cond_54

    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    :goto_53
    return-void

    .line 16
    :cond_54
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Called getViewLifecycleOwner() but onCreateView() returned null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public a()Landroidx/lifecycle/d;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->Q:Landroidx/lifecycle/h;

    return-object v0
.end method

.method public a0()V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    const/4 v1, 0x1

    .line 2
    invoke-virtual {v0, v1}, Landroidx/fragment/app/b0;->w(I)V

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    const/4 v2, 0x0

    if-eqz v0, :cond_28

    iget-object v0, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    .line 4
    invoke-virtual {v0}, Landroidx/fragment/app/v0;->c()V

    .line 5
    iget-object v0, v0, Landroidx/fragment/app/v0;->e:Landroidx/lifecycle/h;

    .line 6
    iget-object v0, v0, Landroidx/lifecycle/h;->b:Landroidx/lifecycle/d$c;

    .line 7
    sget-object v3, Landroidx/lifecycle/d$c;->f:Landroidx/lifecycle/d$c;

    .line 8
    invoke-virtual {v0, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-ltz v0, :cond_1e

    move v0, v1

    goto :goto_1f

    :cond_1e
    move v0, v2

    :goto_1f
    if-eqz v0, :cond_28

    .line 9
    iget-object v0, p0, Landroidx/fragment/app/n;->R:Landroidx/fragment/app/v0;

    sget-object v3, Landroidx/lifecycle/d$b;->ON_DESTROY:Landroidx/lifecycle/d$b;

    invoke-virtual {v0, v3}, Landroidx/fragment/app/v0;->b(Landroidx/lifecycle/d$b;)V

    .line 10
    :cond_28
    iput v1, p0, Landroidx/fragment/app/n;->d:I

    .line 11
    iput-boolean v2, p0, Landroidx/fragment/app/n;->F:Z

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/n;->P()V

    .line 13
    iget-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    if-eqz v0, :cond_55

    .line 14
    invoke-static {p0}, Lv0/a;->b(Landroidx/lifecycle/g;)Lv0/a;

    move-result-object v0

    check-cast v0, Lv0/b;

    .line 15
    iget-object v0, v0, Lv0/b;->b:Lv0/b$b;

    .line 16
    iget-object v1, v0, Lv0/b$b;->b:Lo/i;

    invoke-virtual {v1}, Lo/i;->h()I

    move-result v1

    move v3, v2

    :goto_42
    if-ge v3, v1, :cond_52

    .line 17
    iget-object v4, v0, Lv0/b$b;->b:Lo/i;

    invoke-virtual {v4, v3}, Lo/i;->i(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lv0/b$a;

    .line 18
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_42

    .line 19
    :cond_52
    iput-boolean v2, p0, Landroidx/fragment/app/n;->s:Z

    return-void

    .line 20
    :cond_55
    new-instance v0, Landroidx/fragment/app/z0;

    const-string v1, "Fragment "

    const-string v2, " did not call through to super.onDestroyView()"

    invoke-static {v1, p0, v2}, Landroidx/fragment/app/m;->a(Ljava/lang/String;Landroidx/fragment/app/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/fragment/app/z0;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public b0(Landroid/os/Bundle;)Landroid/view/LayoutInflater;
    .registers 2

    .line 1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/n;->R(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/n;->N:Landroid/view/LayoutInflater;

    return-object p1
.end method

.method public c0()V
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->onLowMemory()V

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v0}, Landroidx/fragment/app/b0;->p()V

    return-void
.end method

.method public d0(Landroid/view/Menu;)Z
    .registers 4

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/n;->B:Z

    const/4 v1, 0x0

    if-nez v0, :cond_c

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/b0;->v(Landroid/view/Menu;)Z

    move-result p1

    or-int/2addr v1, p1

    :cond_c
    return v1
.end method

.method public final e()Landroidx/savedstate/a;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->T:Landroidx/savedstate/b;

    .line 2
    iget-object v0, v0, Landroidx/savedstate/b;->b:Landroidx/savedstate/a;

    return-object v0
.end method

.method public final e0()Landroidx/fragment/app/q;
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->j()Landroidx/fragment/app/q;

    move-result-object v0

    if-eqz v0, :cond_7

    return-object v0

    .line 2
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Fragment "

    const-string v2, " not attached to an activity."

    invoke-static {v1, p0, v2}, Landroidx/fragment/app/m;->a(Ljava/lang/String;Landroidx/fragment/app/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .registers 2

    .line 1
    invoke-super {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public f()Landroidx/lifecycle/s;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v0, :cond_30

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/n;->t()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_28

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    .line 4
    iget-object v0, v0, Landroidx/fragment/app/b0;->J:Landroidx/fragment/app/e0;

    .line 5
    iget-object v1, v0, Landroidx/fragment/app/e0;->d:Ljava/util/HashMap;

    iget-object v2, p0, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/s;

    if-nez v1, :cond_27

    .line 6
    new-instance v1, Landroidx/lifecycle/s;

    invoke-direct {v1}, Landroidx/lifecycle/s;-><init>()V

    .line 7
    iget-object v0, v0, Landroidx/fragment/app/e0;->d:Ljava/util/HashMap;

    iget-object v2, p0, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_27
    return-object v1

    .line 8
    :cond_28
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 9
    :cond_30
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Can\'t access ViewModels from detached fragment"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final f0()Landroid/content/Context;
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_7

    return-object v0

    .line 2
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Fragment "

    const-string v2, " not attached to a context."

    invoke-static {v1, p0, v2}, Landroidx/fragment/app/m;->a(Ljava/lang/String;Landroidx/fragment/app/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final g0()Landroid/view/View;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-eqz v0, :cond_5

    return-object v0

    .line 2
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Fragment "

    const-string v2, " did not return a View from onCreateView() or this was called before onCreateView()."

    invoke-static {v1, p0, v2}, Landroidx/fragment/app/m;->a(Ljava/lang/String;Landroidx/fragment/app/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public h()Landroidx/fragment/app/v;
    .registers 2

    .line 1
    new-instance v0, Landroidx/fragment/app/n$a;

    invoke-direct {v0, p0}, Landroidx/fragment/app/n$a;-><init>(Landroidx/fragment/app/n;)V

    return-object v0
.end method

.method public h0(Landroid/view/View;)V
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object v0

    iput-object p1, v0, Landroidx/fragment/app/n$b;->a:Landroid/view/View;

    return-void
.end method

.method public final hashCode()I
    .registers 2

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final i()Landroidx/fragment/app/n$b;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Landroidx/fragment/app/n$b;

    invoke-direct {v0}, Landroidx/fragment/app/n$b;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    .line 3
    :cond_b
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    return-object v0
.end method

.method public i0(IIII)V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_d

    if-nez p1, :cond_d

    if-nez p2, :cond_d

    if-nez p3, :cond_d

    if-nez p4, :cond_d

    return-void

    .line 2
    :cond_d
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object v0

    iput p1, v0, Landroidx/fragment/app/n$b;->d:I

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object p1

    iput p2, p1, Landroidx/fragment/app/n$b;->e:I

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object p1

    iput p3, p1, Landroidx/fragment/app/n$b;->f:I

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object p1

    iput p4, p1, Landroidx/fragment/app/n$b;->g:I

    return-void
.end method

.method public final j()Landroidx/fragment/app/q;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    .line 2
    :cond_6
    iget-object v0, v0, Landroidx/fragment/app/y;->d:Landroid/app/Activity;

    .line 3
    check-cast v0, Landroidx/fragment/app/q;

    :goto_a
    return-object v0
.end method

.method public j0(Landroid/animation/Animator;)V
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object v0

    iput-object p1, v0, Landroidx/fragment/app/n$b;->b:Landroid/animation/Animator;

    return-void
.end method

.method public k()Landroid/view/View;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return-object v0

    .line 2
    :cond_6
    iget-object v0, v0, Landroidx/fragment/app/n$b;->a:Landroid/view/View;

    return-object v0
.end method

.method public k0(Landroid/os/Bundle;)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v0, :cond_17

    if-nez v0, :cond_8

    const/4 v0, 0x0

    goto :goto_c

    .line 2
    :cond_8
    invoke-virtual {v0}, Landroidx/fragment/app/b0;->R()Z

    move-result v0

    :goto_c
    if-nez v0, :cond_f

    goto :goto_17

    .line 3
    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Fragment already added and state has been saved"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 4
    :cond_17
    :goto_17
    iput-object p1, p0, Landroidx/fragment/app/n;->i:Landroid/os/Bundle;

    return-void
.end method

.method public final l()Landroidx/fragment/app/b0;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-eqz v0, :cond_7

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/n;->w:Landroidx/fragment/app/b0;

    return-object v0

    .line 3
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Fragment "

    const-string v2, " has not been attached yet."

    invoke-static {v1, p0, v2}, Landroidx/fragment/app/m;->a(Ljava/lang/String;Landroidx/fragment/app/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public l0(Landroid/view/View;)V
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object p1

    const/4 v0, 0x0

    iput-object v0, p1, Landroidx/fragment/app/n$b;->o:Landroid/view/View;

    return-void
.end method

.method public m()Landroid/content/Context;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_8

    .line 2
    :cond_6
    iget-object v0, v0, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    :goto_8
    return-object v0
.end method

.method public m0(Z)V
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object v0

    iput-boolean p1, v0, Landroidx/fragment/app/n$b;->q:Z

    return-void
.end method

.method public n()I
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_6
    iget v0, v0, Landroidx/fragment/app/n$b;->d:I

    return v0
.end method

.method public n0(Landroidx/fragment/app/n$e;)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    .line 2
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    iget-object v0, v0, Landroidx/fragment/app/n$b;->p:Landroidx/fragment/app/n$e;

    if-ne p1, v0, :cond_a

    return-void

    :cond_a
    if-eqz p1, :cond_26

    if-nez v0, :cond_f

    goto :goto_26

    .line 3
    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Trying to set a replacement startPostponedEnterTransition on "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_26
    :goto_26
    if-eqz p1, :cond_30

    .line 4
    check-cast p1, Landroidx/fragment/app/b0$o;

    .line 5
    iget v0, p1, Landroidx/fragment/app/b0$o;->c:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p1, Landroidx/fragment/app/b0$o;->c:I

    :cond_30
    return-void
.end method

.method public o()Ljava/lang/Object;
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return-object v1

    .line 2
    :cond_6
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1
.end method

.method public o0(Z)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_5

    return-void

    .line 2
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/n;->i()Landroidx/fragment/app/n$b;

    move-result-object v0

    iput-boolean p1, v0, Landroidx/fragment/app/n$b;->c:Z

    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .registers 2

    const/4 p1, 0x1

    .line 1
    iput-boolean p1, p0, Landroidx/fragment/app/n;->F:Z

    return-void
.end method

.method public onCreateContextMenu(Landroid/view/ContextMenu;Landroid/view/View;Landroid/view/ContextMenu$ContextMenuInfo;)V
    .registers 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->e0()Landroidx/fragment/app/q;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Landroid/app/Activity;->onCreateContextMenu(Landroid/view/ContextMenu;Landroid/view/View;Landroid/view/ContextMenu$ContextMenuInfo;)V

    return-void
.end method

.method public onLowMemory()V
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/n;->F:Z

    return-void
.end method

.method public p()V
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_5

    return-void

    .line 2
    :cond_5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public p0(Landroidx/fragment/app/n;I)V
    .registers 5
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    .line 2
    iget-object v1, p1, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v0, :cond_19

    if-eqz v1, :cond_19

    if-ne v0, v1, :cond_b

    goto :goto_19

    .line 3
    :cond_b
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string v0, "Fragment "

    const-string v1, " must share the same FragmentManager to be set as a target fragment"

    invoke-static {v0, p1, v1}, Landroidx/fragment/app/m;->a(Ljava/lang/String;Landroidx/fragment/app/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_19
    :goto_19
    move-object v0, p1

    :goto_1a
    if-eqz v0, :cond_4b

    .line 4
    invoke-virtual {v0, p0}, Landroidx/fragment/app/n;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_27

    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/n;->F()Landroidx/fragment/app/n;

    move-result-object v0

    goto :goto_1a

    .line 6
    :cond_27
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Setting "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " as the target of "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " would create a target cycle"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 7
    :cond_4b
    iget-object v0, p0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    const/4 v1, 0x0

    if-eqz v0, :cond_5b

    iget-object v0, p1, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v0, :cond_5b

    .line 8
    iget-object p1, p1, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    iput-object p1, p0, Landroidx/fragment/app/n;->k:Ljava/lang/String;

    .line 9
    iput-object v1, p0, Landroidx/fragment/app/n;->j:Landroidx/fragment/app/n;

    goto :goto_5f

    .line 10
    :cond_5b
    iput-object v1, p0, Landroidx/fragment/app/n;->k:Ljava/lang/String;

    .line 11
    iput-object p1, p0, Landroidx/fragment/app/n;->j:Landroidx/fragment/app/n;

    .line 12
    :goto_5f
    iput p2, p0, Landroidx/fragment/app/n;->l:I

    return-void
.end method

.method public q()I
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_6
    iget v0, v0, Landroidx/fragment/app/n$b;->e:I

    return v0
.end method

.method public q0(Landroid/content/Intent;I)V
    .registers 15
    .param p1    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->v:Landroidx/fragment/app/y;

    if-eqz v0, :cond_12a

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/n;->u()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 3
    iget-object v1, v0, Landroidx/fragment/app/b0;->w:Landroidx/activity/result/c;

    const/4 v2, 0x0

    if-eqz v1, :cond_112

    .line 4
    new-instance v1, Landroidx/fragment/app/b0$l;

    iget-object v3, p0, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-direct {v1, v3, p2}, Landroidx/fragment/app/b0$l;-><init>(Ljava/lang/String;I)V

    .line 5
    iget-object p2, v0, Landroidx/fragment/app/b0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {p2, v1}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    const-string p2, "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"

    .line 6
    iget-object v0, v0, Landroidx/fragment/app/b0;->w:Landroidx/activity/result/c;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    check-cast v0, Landroidx/activity/result/e$a;

    .line 8
    iget-object v1, v0, Landroidx/activity/result/e$a;->d:Landroidx/activity/result/e;

    iget-object v1, v1, Landroidx/activity/result/e;->e:Ljava/util/ArrayList;

    iget-object v3, v0, Landroidx/activity/result/e$a;->a:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    iget-object v1, v0, Landroidx/activity/result/e$a;->d:Landroidx/activity/result/e;

    iget-object v1, v1, Landroidx/activity/result/e;->c:Ljava/util/Map;

    iget-object v3, v0, Landroidx/activity/result/e$a;->a:Ljava/lang/String;

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    .line 10
    iget-object v3, v0, Landroidx/activity/result/e$a;->d:Landroidx/activity/result/e;

    if-eqz v1, :cond_40

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_42

    :cond_40
    iget v1, v0, Landroidx/activity/result/e$a;->b:I

    :goto_42
    iget-object v0, v0, Landroidx/activity/result/e$a;->c:Lc/a;

    check-cast v3, Landroidx/activity/ComponentActivity$b;

    .line 11
    iget-object v4, v3, Landroidx/activity/ComponentActivity$b;->i:Landroidx/activity/ComponentActivity;

    .line 12
    invoke-virtual {v0, v4, p1}, Lc/a;->b(Landroid/content/Context;Ljava/lang/Object;)Lc/a$a;

    move-result-object v5

    if-eqz v5, :cond_61

    .line 13
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p2, Landroidx/activity/c;

    invoke-direct {p2, v3, v1, v5}, Landroidx/activity/c;-><init>(Landroidx/activity/ComponentActivity$b;ILc/a$a;)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto/16 :goto_121

    .line 14
    :cond_61
    invoke-virtual {v0, v4, p1}, Lc/a;->a(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent;

    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_7c

    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Bundle;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    if-nez v0, :cond_7c

    .line 16
    invoke-virtual {v4}, Landroid/app/Activity;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    .line 17
    :cond_7c
    invoke-virtual {p1, p2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_89

    .line 18
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    .line 19
    invoke-virtual {p1, p2}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    :cond_89
    move-object v11, v2

    .line 20
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    const-string v0, "androidx.activity.result.contract.action.REQUEST_PERMISSIONS"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_d5

    const-string p2, "androidx.activity.result.contract.extra.PERMISSIONS"

    .line 21
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getStringArrayExtra(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    if-nez p1, :cond_a1

    new-array p1, p2, [Ljava/lang/String;

    .line 22
    :cond_a1
    sget v0, Ly/a;->b:I

    .line 23
    array-length v0, p1

    :goto_a4
    if-ge p2, v0, :cond_c7

    aget-object v2, p1, p2

    .line 24
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_b1

    add-int/lit8 p2, p2, 0x1

    goto :goto_a4

    .line 25
    :cond_b1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string v0, "Permission request for permissions "

    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 26
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, " must not contain null or empty values"

    invoke-static {v0, p1, v1}, Landroidx/activity/b;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 27
    :cond_c7
    instance-of p2, v4, Ly/a$a;

    if-eqz p2, :cond_d1

    .line 28
    move-object p2, v4

    check-cast p2, Ly/a$a;

    .line 29
    invoke-interface {p2, v1}, Ly/a$a;->b(I)V

    .line 30
    :cond_d1
    invoke-virtual {v4, p1, v1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    goto :goto_121

    .line 31
    :cond_d5
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    const-string v0, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_10c

    const-string p2, "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST"

    .line 32
    invoke-virtual {p1, p2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroidx/activity/result/g;

    .line 33
    :try_start_e9
    iget-object v5, p1, Landroidx/activity/result/g;->d:Landroid/content/IntentSender;

    .line 34
    iget-object v7, p1, Landroidx/activity/result/g;->e:Landroid/content/Intent;

    .line 35
    iget v8, p1, Landroidx/activity/result/g;->f:I

    .line 36
    iget v9, p1, Landroidx/activity/result/g;->g:I

    const/4 v10, 0x0

    .line 37
    sget p1, Ly/a;->b:I

    move v6, v1

    .line 38
    invoke-virtual/range {v4 .. v11}, Landroidx/activity/ComponentActivity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    :try_end_f8
    .catch Landroid/content/IntentSender$SendIntentException; {:try_start_e9 .. :try_end_f8} :catch_f9

    goto :goto_121

    :catch_f9
    move-exception p1

    .line 39
    new-instance p2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Landroidx/activity/d;

    invoke-direct {v0, v3, v1, p1}, Landroidx/activity/d;-><init>(Landroidx/activity/ComponentActivity$b;ILandroid/content/IntentSender$SendIntentException;)V

    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_121

    .line 40
    :cond_10c
    sget p2, Ly/a;->b:I

    .line 41
    invoke-virtual {v4, p1, v1, v11}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    goto :goto_121

    .line 42
    :cond_112
    iget-object v0, v0, Landroidx/fragment/app/b0;->q:Landroidx/fragment/app/y;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, -0x1

    if-ne p2, v1, :cond_122

    .line 43
    iget-object p2, v0, Landroidx/fragment/app/y;->e:Landroid/content/Context;

    sget-object v0, Lz/a;->a:Ljava/lang/Object;

    .line 44
    invoke-virtual {p2, p1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V

    :goto_121
    return-void

    .line 45
    :cond_122
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Starting activity with a requestCode requires a FragmentActivity host"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 46
    :cond_12a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Fragment "

    const-string v0, " not attached to Activity"

    invoke-static {p2, p0, v0}, Landroidx/fragment/app/m;->a(Ljava/lang/String;Landroidx/fragment/app/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public r()Ljava/lang/Object;
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return-object v1

    .line 2
    :cond_6
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1
.end method

.method public s()V
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_5

    return-void

    .line 2
    :cond_5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final t()I
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->P:Landroidx/lifecycle/d$c;

    sget-object v1, Landroidx/lifecycle/d$c;->e:Landroidx/lifecycle/d$c;

    if-eq v0, v1, :cond_1a

    iget-object v1, p0, Landroidx/fragment/app/n;->x:Landroidx/fragment/app/n;

    if-nez v1, :cond_b

    goto :goto_1a

    .line 2
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    iget-object v1, p0, Landroidx/fragment/app/n;->x:Landroidx/fragment/app/n;

    invoke-virtual {v1}, Landroidx/fragment/app/n;->t()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    return v0

    .line 3
    :cond_1a
    :goto_1a
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x80

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    .line 3
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "{"

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    .line 6
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " ("

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    iget-object v1, p0, Landroidx/fragment/app/n;->h:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    iget v1, p0, Landroidx/fragment/app/n;->y:I

    if-eqz v1, :cond_43

    const-string v1, " id=0x"

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    iget v1, p0, Landroidx/fragment/app/n;->y:I

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    :cond_43
    iget-object v1, p0, Landroidx/fragment/app/n;->A:Ljava/lang/String;

    if-eqz v1, :cond_51

    const-string v1, " tag="

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    iget-object v1, p0, Landroidx/fragment/app/n;->A:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_51
    const-string v1, ")"

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u()Landroidx/fragment/app/b0;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->u:Landroidx/fragment/app/b0;

    if-eqz v0, :cond_5

    return-object v0

    .line 2
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Fragment "

    const-string v2, " not associated with a fragment manager."

    invoke-static {v1, p0, v2}, Landroidx/fragment/app/m;->a(Ljava/lang/String;Landroidx/fragment/app/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public v()Z
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_6
    iget-boolean v0, v0, Landroidx/fragment/app/n$b;->c:Z

    return v0
.end method

.method public w()I
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_6
    iget v0, v0, Landroidx/fragment/app/n$b;->f:I

    return v0
.end method

.method public x()I
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_6
    iget v0, v0, Landroidx/fragment/app/n$b;->g:I

    return v0
.end method

.method public y()Ljava/lang/Object;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return-object v1

    .line 2
    :cond_6
    iget-object v0, v0, Landroidx/fragment/app/n$b;->l:Ljava/lang/Object;

    sget-object v2, Landroidx/fragment/app/n;->W:Ljava/lang/Object;

    if-ne v0, v2, :cond_10

    invoke-virtual {p0}, Landroidx/fragment/app/n;->r()Ljava/lang/Object;

    goto :goto_11

    :cond_10
    move-object v1, v0

    :goto_11
    return-object v1
.end method

.method public final z()Landroid/content/res/Resources;
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->f0()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    return-object v0
.end method

###### Class androidx.fragment.app.n.a (androidx.fragment.app.n$a)
.class public Landroidx/fragment/app/n$a;
.super Landroidx/fragment/app/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/n;->h()Landroidx/fragment/app/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/n;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/n;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/n$a;->a:Landroidx/fragment/app/n;

    invoke-direct {p0}, Landroidx/fragment/app/v;-><init>()V

    return-void
.end method


# virtual methods
.method public c(I)Landroid/view/View;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n$a;->a:Landroidx/fragment/app/n;

    iget-object v0, v0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-eqz v0, :cond_b

    .line 2
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1

    .line 3
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Fragment "

    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/n$a;->a:Landroidx/fragment/app/n;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " does not have a view"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public g()Z
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n$a;->a:Landroidx/fragment/app/n;

    iget-object v0, v0, Landroidx/fragment/app/n;->H:Landroid/view/View;

    if-eqz v0, :cond_8

    const/4 v0, 0x1

    goto :goto_9

    :cond_8
    const/4 v0, 0x0

    :goto_9
    return v0
.end method

###### Class androidx.fragment.app.n.b (androidx.fragment.app.n$b)
.class public Landroidx/fragment/app/n$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/animation/Animator;

.field public c:Z

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/lang/Object;

.field public l:Ljava/lang/Object;

.field public m:Ljava/lang/Object;

.field public n:F

.field public o:Landroid/view/View;

.field public p:Landroidx/fragment/app/n$e;

.field public q:Z


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Landroidx/fragment/app/n;->W:Ljava/lang/Object;

    iput-object v0, p0, Landroidx/fragment/app/n$b;->k:Ljava/lang/Object;

    .line 3
    iput-object v0, p0, Landroidx/fragment/app/n$b;->l:Ljava/lang/Object;

    .line 4
    iput-object v0, p0, Landroidx/fragment/app/n$b;->m:Ljava/lang/Object;

    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    iput v0, p0, Landroidx/fragment/app/n$b;->n:F

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Landroidx/fragment/app/n$b;->o:Landroid/view/View;

    return-void
.end method

###### Class androidx.fragment.app.n.c (androidx.fragment.app.n$c)
.class public Landroidx/fragment/app/n$c;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Exception;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

###### Class androidx.fragment.app.n.d (androidx.fragment.app.n$d)
.class public abstract Landroidx/fragment/app/n$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "d"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a()V
.end method

###### Class androidx.fragment.app.n.e (androidx.fragment.app.n$e)
.class public interface abstract Landroidx/fragment/app/n$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "e"
.end annotation

###### Class androidx.fragment.app.n.f (androidx.fragment.app.n$f)
.class public Landroidx/fragment/app/n$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "BanParcelableUsage, ParcelClassLoader"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/fragment/app/n$f;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final d:Landroid/os/Bundle;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Landroidx/fragment/app/n$f$a;

    invoke-direct {v0}, Landroidx/fragment/app/n$f$a;-><init>()V

    sput-object v0, Landroidx/fragment/app/n$f;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/fragment/app/n$f;->d:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V
    .registers 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readBundle()Landroid/os/Bundle;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/n$f;->d:Landroid/os/Bundle;

    if-eqz p2, :cond_10

    if-eqz p1, :cond_10

    .line 5
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    :cond_10
    return-void
.end method


# virtual methods
.method public describeContents()I
    .registers 2

    const/4 v0, 0x0

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .registers 3

    .line 1
    iget-object p2, p0, Landroidx/fragment/app/n$f;->d:Landroid/os/Bundle;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeBundle(Landroid/os/Bundle;)V

    return-void
.end method

###### Class androidx.fragment.app.n.f.a (androidx.fragment.app.n$f$a)
.class public Landroidx/fragment/app/n$f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$ClassLoaderCreator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/n$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$ClassLoaderCreator<",
        "Landroidx/fragment/app/n$f;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .registers 4

    .line 1
    new-instance v0, Landroidx/fragment/app/n$f;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Landroidx/fragment/app/n$f;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0
.end method

.method public createFromParcel(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Ljava/lang/Object;
    .registers 4

    .line 2
    new-instance v0, Landroidx/fragment/app/n$f;

    invoke-direct {v0, p1, p2}, Landroidx/fragment/app/n$f;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0
.end method

.method public newArray(I)[Ljava/lang/Object;
    .registers 2

    .line 1
    new-array p1, p1, [Landroidx/fragment/app/n$f;

    return-object p1
.end method
