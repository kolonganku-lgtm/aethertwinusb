###### Class androidx.fragment.app.j0 (androidx.fragment.app.j0)
.class public abstract Landroidx/fragment/app/j0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/j0$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/j0$a;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:Z

.field public h:Z

.field public i:Ljava/lang/String;

.field public j:I

.field public k:Ljava/lang/CharSequence;

.field public l:I

.field public m:Ljava/lang/CharSequence;

.field public n:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public p:Z


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x;Ljava/lang/ClassLoader;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Landroidx/fragment/app/j0;->h:Z

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Landroidx/fragment/app/j0;->p:Z

    return-void
.end method


# virtual methods
.method public b(Landroidx/fragment/app/j0$a;)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/j0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2
    iget v0, p0, Landroidx/fragment/app/j0;->b:I

    iput v0, p1, Landroidx/fragment/app/j0$a;->c:I

    .line 3
    iget v0, p0, Landroidx/fragment/app/j0;->c:I

    iput v0, p1, Landroidx/fragment/app/j0$a;->d:I

    .line 4
    iget v0, p0, Landroidx/fragment/app/j0;->d:I

    iput v0, p1, Landroidx/fragment/app/j0$a;->e:I

    .line 5
    iget v0, p0, Landroidx/fragment/app/j0;->e:I

    iput v0, p1, Landroidx/fragment/app/j0$a;->f:I

    return-void
.end method

.method public c(Ljava/lang/String;)Landroidx/fragment/app/j0;
    .registers 3

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/j0;->h:Z

    if-eqz v0, :cond_a

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/j0;->g:Z

    .line 3
    iput-object p1, p0, Landroidx/fragment/app/j0;->i:Ljava/lang/String;

    return-object p0

    .line 4
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This FragmentTransaction is not allowed to be added to the back stack."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public abstract d()I
.end method

.method public abstract e()V
.end method

.method public abstract f(ILandroidx/fragment/app/n;Ljava/lang/String;I)V
.end method

.method public g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;
    .registers 5

    if-eqz p1, :cond_8

    const/4 v0, 0x2

    const/4 v1, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v1, v0}, Landroidx/fragment/app/j0;->f(ILandroidx/fragment/app/n;Ljava/lang/String;I)V

    return-object p0

    .line 2
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Must use non-zero containerViewId"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

###### Class androidx.fragment.app.j0.a (androidx.fragment.app.j0$a)
.class public final Landroidx/fragment/app/j0$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/j0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:Landroidx/fragment/app/n;

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:Landroidx/lifecycle/d$c;

.field public h:Landroidx/lifecycle/d$c;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILandroidx/fragment/app/n;)V
    .registers 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/fragment/app/j0$a;->a:I

    .line 4
    iput-object p2, p0, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    .line 5
    sget-object p1, Landroidx/lifecycle/d$c;->h:Landroidx/lifecycle/d$c;

    iput-object p1, p0, Landroidx/fragment/app/j0$a;->g:Landroidx/lifecycle/d$c;

    .line 6
    iput-object p1, p0, Landroidx/fragment/app/j0$a;->h:Landroidx/lifecycle/d$c;

    return-void
.end method

.method public constructor <init>(ILandroidx/fragment/app/n;Landroidx/lifecycle/d$c;)V
    .registers 4

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput p1, p0, Landroidx/fragment/app/j0$a;->a:I

    .line 9
    iput-object p2, p0, Landroidx/fragment/app/j0$a;->b:Landroidx/fragment/app/n;

    .line 10
    iget-object p1, p2, Landroidx/fragment/app/n;->P:Landroidx/lifecycle/d$c;

    iput-object p1, p0, Landroidx/fragment/app/j0$a;->g:Landroidx/lifecycle/d$c;

    .line 11
    iput-object p3, p0, Landroidx/fragment/app/j0$a;->h:Landroidx/lifecycle/d$c;

    return-void
.end method
