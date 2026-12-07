###### Class androidx.recyclerview.widget.e0 (androidx.recyclerview.widget.e0)
.class public Landroidx/recyclerview/widget/e0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/e0$a;,
        Landroidx/recyclerview/widget/e0$b;
    }
.end annotation


# instance fields
.field public final a:Lo/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo/h<",
            "Landroidx/recyclerview/widget/RecyclerView$b0;",
            "Landroidx/recyclerview/widget/e0$a;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lo/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo/e<",
            "Landroidx/recyclerview/widget/RecyclerView$b0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lo/h;

    invoke-direct {v0}, Lo/h;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    .line 3
    new-instance v0, Lo/e;

    invoke-direct {v0}, Lo/e;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/e0;->b:Lo/e;

    return-void
.end method


# virtual methods
.method public a(Landroidx/recyclerview/widget/RecyclerView$b0;)V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, v1}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 3
    check-cast v0, Landroidx/recyclerview/widget/e0$a;

    if-nez v0, :cond_14

    .line 4
    invoke-static {}, Landroidx/recyclerview/widget/e0$a;->a()Landroidx/recyclerview/widget/e0$a;

    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    invoke-virtual {v1, p1, v0}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :cond_14
    iget p1, v0, Landroidx/recyclerview/widget/e0$a;->a:I

    or-int/lit8 p1, p1, 0x1

    iput p1, v0, Landroidx/recyclerview/widget/e0$a;->a:I

    return-void
.end method

.method public b(Landroidx/recyclerview/widget/RecyclerView$b0;Landroidx/recyclerview/widget/RecyclerView$j$c;)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, v1}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 3
    check-cast v0, Landroidx/recyclerview/widget/e0$a;

    if-nez v0, :cond_14

    .line 4
    invoke-static {}, Landroidx/recyclerview/widget/e0$a;->a()Landroidx/recyclerview/widget/e0$a;

    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    invoke-virtual {v1, p1, v0}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :cond_14
    iput-object p2, v0, Landroidx/recyclerview/widget/e0$a;->c:Landroidx/recyclerview/widget/RecyclerView$j$c;

    .line 7
    iget p1, v0, Landroidx/recyclerview/widget/e0$a;->a:I

    or-int/lit8 p1, p1, 0x8

    iput p1, v0, Landroidx/recyclerview/widget/e0$a;->a:I

    return-void
.end method

.method public c(Landroidx/recyclerview/widget/RecyclerView$b0;Landroidx/recyclerview/widget/RecyclerView$j$c;)V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, v1}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 3
    check-cast v0, Landroidx/recyclerview/widget/e0$a;

    if-nez v0, :cond_14

    .line 4
    invoke-static {}, Landroidx/recyclerview/widget/e0$a;->a()Landroidx/recyclerview/widget/e0$a;

    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    invoke-virtual {v1, p1, v0}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :cond_14
    iput-object p2, v0, Landroidx/recyclerview/widget/e0$a;->b:Landroidx/recyclerview/widget/RecyclerView$j$c;

    .line 7
    iget p1, v0, Landroidx/recyclerview/widget/e0$a;->a:I

    or-int/lit8 p1, p1, 0x4

    iput p1, v0, Landroidx/recyclerview/widget/e0$a;->a:I

    return-void
.end method

.method public d(Landroidx/recyclerview/widget/RecyclerView$b0;)Z
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, v1}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 3
    check-cast p1, Landroidx/recyclerview/widget/e0$a;

    const/4 v0, 0x1

    if-eqz p1, :cond_12

    .line 4
    iget p1, p1, Landroidx/recyclerview/widget/e0$a;->a:I

    and-int/2addr p1, v0

    if-eqz p1, :cond_12

    goto :goto_13

    :cond_12
    const/4 v0, 0x0

    :goto_13
    return v0
.end method

.method public final e(Landroidx/recyclerview/widget/RecyclerView$b0;I)Landroidx/recyclerview/widget/RecyclerView$j$c;
    .registers 7

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    invoke-virtual {v0, p1}, Lo/h;->m(Ljava/lang/Object;)I

    move-result p1

    const/4 v0, 0x0

    if-gez p1, :cond_a

    return-object v0

    .line 2
    :cond_a
    iget-object v1, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    invoke-virtual {v1, p1}, Lo/h;->s(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/e0$a;

    if-eqz v1, :cond_3f

    .line 3
    iget v2, v1, Landroidx/recyclerview/widget/e0$a;->a:I

    and-int v3, v2, p2

    if-eqz v3, :cond_3f

    not-int v0, p2

    and-int/2addr v0, v2

    .line 4
    iput v0, v1, Landroidx/recyclerview/widget/e0$a;->a:I

    const/4 v2, 0x4

    if-ne p2, v2, :cond_24

    .line 5
    iget-object p2, v1, Landroidx/recyclerview/widget/e0$a;->b:Landroidx/recyclerview/widget/RecyclerView$j$c;

    goto :goto_2a

    :cond_24
    const/16 v2, 0x8

    if-ne p2, v2, :cond_37

    .line 6
    iget-object p2, v1, Landroidx/recyclerview/widget/e0$a;->c:Landroidx/recyclerview/widget/RecyclerView$j$c;

    :goto_2a
    and-int/lit8 v0, v0, 0xc

    if-nez v0, :cond_36

    .line 7
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    invoke-virtual {v0, p1}, Lo/h;->q(I)Ljava/lang/Object;

    .line 8
    invoke-static {v1}, Landroidx/recyclerview/widget/e0$a;->b(Landroidx/recyclerview/widget/e0$a;)V

    :cond_36
    return-object p2

    .line 9
    :cond_37
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Must provide flag PRE or POST"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3f
    return-object v0
.end method

.method public f(Landroidx/recyclerview/widget/RecyclerView$b0;)V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, v1}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 3
    check-cast p1, Landroidx/recyclerview/widget/e0$a;

    if-nez p1, :cond_c

    return-void

    .line 4
    :cond_c
    iget v0, p1, Landroidx/recyclerview/widget/e0$a;->a:I

    and-int/lit8 v0, v0, -0x2

    iput v0, p1, Landroidx/recyclerview/widget/e0$a;->a:I

    return-void
.end method

.method public g(Landroidx/recyclerview/widget/RecyclerView$b0;)V
    .registers 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->b:Lo/e;

    invoke-virtual {v0}, Lo/e;->k()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    :goto_8
    if-ltz v0, :cond_24

    .line 2
    iget-object v2, p0, Landroidx/recyclerview/widget/e0;->b:Lo/e;

    invoke-virtual {v2, v0}, Lo/e;->l(I)Ljava/lang/Object;

    move-result-object v2

    if-ne p1, v2, :cond_21

    .line 3
    iget-object v2, p0, Landroidx/recyclerview/widget/e0;->b:Lo/e;

    .line 4
    iget-object v3, v2, Lo/e;->f:[Ljava/lang/Object;

    aget-object v4, v3, v0

    sget-object v5, Lo/e;->h:Ljava/lang/Object;

    if-eq v4, v5, :cond_24

    .line 5
    aput-object v5, v3, v0

    .line 6
    iput-boolean v1, v2, Lo/e;->d:Z

    goto :goto_24

    :cond_21
    add-int/lit8 v0, v0, -0x1

    goto :goto_8

    .line 7
    :cond_24
    :goto_24
    iget-object v0, p0, Landroidx/recyclerview/widget/e0;->a:Lo/h;

    invoke-virtual {v0, p1}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/e0$a;

    if-eqz p1, :cond_31

    .line 8
    invoke-static {p1}, Landroidx/recyclerview/widget/e0$a;->b(Landroidx/recyclerview/widget/e0$a;)V

    :cond_31
    return-void
.end method

###### Class androidx.recyclerview.widget.e0.a (androidx.recyclerview.widget.e0$a)
.class public Landroidx/recyclerview/widget/e0$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static d:Lp/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp/e<",
            "Landroidx/recyclerview/widget/e0$a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:I

.field public b:Landroidx/recyclerview/widget/RecyclerView$j$c;

.field public c:Landroidx/recyclerview/widget/RecyclerView$j$c;


# direct methods
.method public static constructor <clinit>()V
    .registers 3

    .line 1
    new-instance v0, Lp/e;

    const/16 v1, 0x14

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lp/e;-><init>(II)V

    sput-object v0, Landroidx/recyclerview/widget/e0$a;->d:Lp/e;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Landroidx/recyclerview/widget/e0$a;
    .registers 1

    .line 1
    sget-object v0, Landroidx/recyclerview/widget/e0$a;->d:Lp/e;

    invoke-virtual {v0}, Lp/e;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/e0$a;

    if-nez v0, :cond_f

    .line 2
    new-instance v0, Landroidx/recyclerview/widget/e0$a;

    invoke-direct {v0}, Landroidx/recyclerview/widget/e0$a;-><init>()V

    :cond_f
    return-object v0
.end method

.method public static b(Landroidx/recyclerview/widget/e0$a;)V
    .registers 2

    const/4 v0, 0x0

    .line 1
    iput v0, p0, Landroidx/recyclerview/widget/e0$a;->a:I

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/recyclerview/widget/e0$a;->b:Landroidx/recyclerview/widget/RecyclerView$j$c;

    .line 3
    iput-object v0, p0, Landroidx/recyclerview/widget/e0$a;->c:Landroidx/recyclerview/widget/RecyclerView$j$c;

    .line 4
    sget-object v0, Landroidx/recyclerview/widget/e0$a;->d:Lp/e;

    invoke-virtual {v0, p0}, Lp/e;->c(Ljava/lang/Object;)Z

    return-void
.end method

###### Class androidx.recyclerview.widget.e0.b (androidx.recyclerview.widget.e0$b)
.class public interface abstract Landroidx/recyclerview/widget/e0$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation
