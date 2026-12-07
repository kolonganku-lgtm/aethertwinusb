###### Class androidx.recyclerview.widget.d0 (androidx.recyclerview.widget.d0)
.class public Landroidx/recyclerview/widget/d0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/d0$b;,
        Landroidx/recyclerview/widget/d0$a;
    }
.end annotation


# instance fields
.field public final a:Landroidx/recyclerview/widget/d0$b;

.field public b:Landroidx/recyclerview/widget/d0$a;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/d0$b;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    .line 3
    new-instance p1, Landroidx/recyclerview/widget/d0$a;

    invoke-direct {p1}, Landroidx/recyclerview/widget/d0$a;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/d0;->b:Landroidx/recyclerview/widget/d0$a;

    return-void
.end method


# virtual methods
.method public a(IIII)Landroid/view/View;
    .registers 13

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    invoke-interface {v0}, Landroidx/recyclerview/widget/d0$b;->b()I

    move-result v0

    .line 2
    iget-object v1, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    invoke-interface {v1}, Landroidx/recyclerview/widget/d0$b;->a()I

    move-result v1

    if-le p2, p1, :cond_10

    const/4 v2, 0x1

    goto :goto_11

    :cond_10
    const/4 v2, -0x1

    :goto_11
    const/4 v3, 0x0

    :goto_12
    if-eq p1, p2, :cond_53

    .line 3
    iget-object v4, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    invoke-interface {v4, p1}, Landroidx/recyclerview/widget/d0$b;->e(I)Landroid/view/View;

    move-result-object v4

    .line 4
    iget-object v5, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    invoke-interface {v5, v4}, Landroidx/recyclerview/widget/d0$b;->d(Landroid/view/View;)I

    move-result v5

    .line 5
    iget-object v6, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    invoke-interface {v6, v4}, Landroidx/recyclerview/widget/d0$b;->c(Landroid/view/View;)I

    move-result v6

    .line 6
    iget-object v7, p0, Landroidx/recyclerview/widget/d0;->b:Landroidx/recyclerview/widget/d0$a;

    .line 7
    iput v0, v7, Landroidx/recyclerview/widget/d0$a;->b:I

    .line 8
    iput v1, v7, Landroidx/recyclerview/widget/d0$a;->c:I

    .line 9
    iput v5, v7, Landroidx/recyclerview/widget/d0$a;->d:I

    .line 10
    iput v6, v7, Landroidx/recyclerview/widget/d0$a;->e:I

    const/4 v5, 0x0

    if-eqz p3, :cond_40

    .line 11
    iput v5, v7, Landroidx/recyclerview/widget/d0$a;->a:I

    or-int/lit8 v6, p3, 0x0

    .line 12
    iput v6, v7, Landroidx/recyclerview/widget/d0$a;->a:I

    .line 13
    invoke-virtual {v7}, Landroidx/recyclerview/widget/d0$a;->a()Z

    move-result v6

    if-eqz v6, :cond_40

    return-object v4

    :cond_40
    if-eqz p4, :cond_51

    .line 14
    iget-object v6, p0, Landroidx/recyclerview/widget/d0;->b:Landroidx/recyclerview/widget/d0$a;

    .line 15
    iput v5, v6, Landroidx/recyclerview/widget/d0$a;->a:I

    or-int/lit8 v5, p4, 0x0

    .line 16
    iput v5, v6, Landroidx/recyclerview/widget/d0$a;->a:I

    .line 17
    invoke-virtual {v6}, Landroidx/recyclerview/widget/d0$a;->a()Z

    move-result v5

    if-eqz v5, :cond_51

    move-object v3, v4

    :cond_51
    add-int/2addr p1, v2

    goto :goto_12

    :cond_53
    return-object v3
.end method

.method public b(Landroid/view/View;I)Z
    .registers 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/d0;->b:Landroidx/recyclerview/widget/d0$a;

    iget-object v1, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    invoke-interface {v1}, Landroidx/recyclerview/widget/d0$b;->b()I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    invoke-interface {v2}, Landroidx/recyclerview/widget/d0$b;->a()I

    move-result v2

    iget-object v3, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    .line 2
    invoke-interface {v3, p1}, Landroidx/recyclerview/widget/d0$b;->d(Landroid/view/View;)I

    move-result v3

    iget-object v4, p0, Landroidx/recyclerview/widget/d0;->a:Landroidx/recyclerview/widget/d0$b;

    invoke-interface {v4, p1}, Landroidx/recyclerview/widget/d0$b;->c(Landroid/view/View;)I

    move-result p1

    .line 3
    iput v1, v0, Landroidx/recyclerview/widget/d0$a;->b:I

    .line 4
    iput v2, v0, Landroidx/recyclerview/widget/d0$a;->c:I

    .line 5
    iput v3, v0, Landroidx/recyclerview/widget/d0$a;->d:I

    .line 6
    iput p1, v0, Landroidx/recyclerview/widget/d0$a;->e:I

    const/4 p1, 0x0

    if-eqz p2, :cond_30

    .line 7
    iget-object v0, p0, Landroidx/recyclerview/widget/d0;->b:Landroidx/recyclerview/widget/d0$a;

    .line 8
    iput p1, v0, Landroidx/recyclerview/widget/d0$a;->a:I

    or-int/2addr p1, p2

    .line 9
    iput p1, v0, Landroidx/recyclerview/widget/d0$a;->a:I

    .line 10
    invoke-virtual {v0}, Landroidx/recyclerview/widget/d0$a;->a()Z

    move-result p1

    :cond_30
    return p1
.end method

###### Class androidx.recyclerview.widget.d0.a (androidx.recyclerview.widget.d0$a)
.class public Landroidx/recyclerview/widget/d0$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/recyclerview/widget/d0$a;->a:I

    return-void
.end method


# virtual methods
.method public a()Z
    .registers 5

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/d0$a;->a:I

    and-int/lit8 v1, v0, 0x7

    const/4 v2, 0x0

    if-eqz v1, :cond_14

    .line 2
    iget v1, p0, Landroidx/recyclerview/widget/d0$a;->d:I

    iget v3, p0, Landroidx/recyclerview/widget/d0$a;->b:I

    invoke-virtual {p0, v1, v3}, Landroidx/recyclerview/widget/d0$a;->b(II)I

    move-result v1

    shl-int/2addr v1, v2

    and-int/2addr v0, v1

    if-nez v0, :cond_14

    return v2

    .line 3
    :cond_14
    iget v0, p0, Landroidx/recyclerview/widget/d0$a;->a:I

    and-int/lit8 v1, v0, 0x70

    if-eqz v1, :cond_28

    .line 4
    iget v1, p0, Landroidx/recyclerview/widget/d0$a;->d:I

    iget v3, p0, Landroidx/recyclerview/widget/d0$a;->c:I

    invoke-virtual {p0, v1, v3}, Landroidx/recyclerview/widget/d0$a;->b(II)I

    move-result v1

    shl-int/lit8 v1, v1, 0x4

    and-int/2addr v0, v1

    if-nez v0, :cond_28

    return v2

    .line 5
    :cond_28
    iget v0, p0, Landroidx/recyclerview/widget/d0$a;->a:I

    and-int/lit16 v1, v0, 0x700

    if-eqz v1, :cond_3c

    .line 6
    iget v1, p0, Landroidx/recyclerview/widget/d0$a;->e:I

    iget v3, p0, Landroidx/recyclerview/widget/d0$a;->b:I

    invoke-virtual {p0, v1, v3}, Landroidx/recyclerview/widget/d0$a;->b(II)I

    move-result v1

    shl-int/lit8 v1, v1, 0x8

    and-int/2addr v0, v1

    if-nez v0, :cond_3c

    return v2

    .line 7
    :cond_3c
    iget v0, p0, Landroidx/recyclerview/widget/d0$a;->a:I

    and-int/lit16 v1, v0, 0x7000

    if-eqz v1, :cond_50

    .line 8
    iget v1, p0, Landroidx/recyclerview/widget/d0$a;->e:I

    iget v3, p0, Landroidx/recyclerview/widget/d0$a;->c:I

    invoke-virtual {p0, v1, v3}, Landroidx/recyclerview/widget/d0$a;->b(II)I

    move-result v1

    shl-int/lit8 v1, v1, 0xc

    and-int/2addr v0, v1

    if-nez v0, :cond_50

    return v2

    :cond_50
    const/4 v0, 0x1

    return v0
.end method

.method public b(II)I
    .registers 3

    if-le p1, p2, :cond_4

    const/4 p1, 0x1

    return p1

    :cond_4
    if-ne p1, p2, :cond_8

    const/4 p1, 0x2

    return p1

    :cond_8
    const/4 p1, 0x4

    return p1
.end method

###### Class androidx.recyclerview.widget.d0.b (androidx.recyclerview.widget.d0$b)
.class public interface abstract Landroidx/recyclerview/widget/d0$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation


# virtual methods
.method public abstract a()I
.end method

.method public abstract b()I
.end method

.method public abstract c(Landroid/view/View;)I
.end method

.method public abstract d(Landroid/view/View;)I
.end method

.method public abstract e(I)Landroid/view/View;
.end method
