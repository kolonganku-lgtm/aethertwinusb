###### Class s.b (s.b)
.class public Ls/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls/b$a;,
        Ls/b$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lr/e;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ls/b$a;

.field public c:Lr/f;


# direct methods
.method public constructor <init>(Lr/f;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ls/b;->a:Ljava/util/ArrayList;

    .line 3
    new-instance v0, Ls/b$a;

    invoke-direct {v0}, Ls/b$a;-><init>()V

    iput-object v0, p0, Ls/b;->b:Ls/b$a;

    .line 4
    iput-object p1, p0, Ls/b;->c:Lr/f;

    return-void
.end method


# virtual methods
.method public final a(Ls/b$b;Lr/e;I)Z
    .registers 9

    .line 1
    iget-object v0, p0, Ls/b;->b:Ls/b$a;

    invoke-virtual {p2}, Lr/e;->m()I

    move-result v1

    iput v1, v0, Ls/b$a;->a:I

    .line 2
    iget-object v0, p0, Ls/b;->b:Ls/b$a;

    invoke-virtual {p2}, Lr/e;->q()I

    move-result v1

    iput v1, v0, Ls/b$a;->b:I

    .line 3
    iget-object v0, p0, Ls/b;->b:Ls/b$a;

    invoke-virtual {p2}, Lr/e;->r()I

    move-result v1

    iput v1, v0, Ls/b$a;->c:I

    .line 4
    iget-object v0, p0, Ls/b;->b:Ls/b$a;

    invoke-virtual {p2}, Lr/e;->l()I

    move-result v1

    iput v1, v0, Ls/b$a;->d:I

    .line 5
    iget-object v0, p0, Ls/b;->b:Ls/b$a;

    const/4 v1, 0x0

    iput-boolean v1, v0, Ls/b$a;->i:Z

    .line 6
    iput p3, v0, Ls/b$a;->j:I

    .line 7
    iget p3, v0, Ls/b$a;->a:I

    const/4 v2, 0x1

    const/4 v3, 0x3

    if-ne p3, v3, :cond_2f

    move p3, v2

    goto :goto_30

    :cond_2f
    move p3, v1

    .line 8
    :goto_30
    iget v4, v0, Ls/b$a;->b:I

    if-ne v4, v3, :cond_36

    move v3, v2

    goto :goto_37

    :cond_36
    move v3, v1

    :goto_37
    const/4 v4, 0x0

    if-eqz p3, :cond_42

    .line 9
    iget p3, p2, Lr/e;->X:F

    cmpl-float p3, p3, v4

    if-lez p3, :cond_42

    move p3, v2

    goto :goto_43

    :cond_42
    move p3, v1

    :goto_43
    if-eqz v3, :cond_4d

    .line 10
    iget v3, p2, Lr/e;->X:F

    cmpl-float v3, v3, v4

    if-lez v3, :cond_4d

    move v3, v2

    goto :goto_4e

    :cond_4d
    move v3, v1

    :goto_4e
    const/4 v4, 0x4

    if-eqz p3, :cond_59

    .line 11
    iget-object p3, p2, Lr/e;->s:[I

    aget p3, p3, v1

    if-ne p3, v4, :cond_59

    .line 12
    iput v2, v0, Ls/b$a;->a:I

    :cond_59
    if-eqz v3, :cond_63

    .line 13
    iget-object p3, p2, Lr/e;->s:[I

    aget p3, p3, v2

    if-ne p3, v4, :cond_63

    .line 14
    iput v2, v0, Ls/b$a;->b:I

    .line 15
    :cond_63
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {p1, p2, v0}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b(Lr/e;Ls/b$a;)V

    .line 16
    iget-object p1, p0, Ls/b;->b:Ls/b$a;

    iget p1, p1, Ls/b$a;->e:I

    invoke-virtual {p2, p1}, Lr/e;->N(I)V

    .line 17
    iget-object p1, p0, Ls/b;->b:Ls/b$a;

    iget p1, p1, Ls/b$a;->f:I

    invoke-virtual {p2, p1}, Lr/e;->I(I)V

    .line 18
    iget-object p1, p0, Ls/b;->b:Ls/b$a;

    iget-boolean p3, p1, Ls/b$a;->h:Z

    .line 19
    iput-boolean p3, p2, Lr/e;->D:Z

    .line 20
    iget p1, p1, Ls/b$a;->g:I

    invoke-virtual {p2, p1}, Lr/e;->F(I)V

    .line 21
    iget-object p1, p0, Ls/b;->b:Ls/b$a;

    iput v1, p1, Ls/b$a;->j:I

    .line 22
    iget-boolean p1, p1, Ls/b$a;->i:Z

    return p1
.end method

.method public final b(Lr/f;III)V
    .registers 8

    .line 1
    iget v0, p1, Lr/e;->c0:I

    .line 2
    iget v1, p1, Lr/e;->d0:I

    const/4 v2, 0x0

    .line 3
    invoke-virtual {p1, v2}, Lr/e;->L(I)V

    .line 4
    invoke-virtual {p1, v2}, Lr/e;->K(I)V

    .line 5
    iput p3, p1, Lr/e;->V:I

    .line 6
    iget v2, p1, Lr/e;->c0:I

    if-ge p3, v2, :cond_13

    .line 7
    iput v2, p1, Lr/e;->V:I

    .line 8
    :cond_13
    iput p4, p1, Lr/e;->W:I

    .line 9
    iget p3, p1, Lr/e;->d0:I

    if-ge p4, p3, :cond_1b

    .line 10
    iput p3, p1, Lr/e;->W:I

    .line 11
    :cond_1b
    invoke-virtual {p1, v0}, Lr/e;->L(I)V

    .line 12
    invoke-virtual {p1, v1}, Lr/e;->K(I)V

    .line 13
    iget-object p1, p0, Ls/b;->c:Lr/f;

    .line 14
    iput p2, p1, Lr/f;->t0:I

    .line 15
    invoke-virtual {p1}, Lr/f;->Q()V

    return-void
.end method

.method public c(Lr/f;)V
    .registers 7

    .line 1
    iget-object v0, p0, Ls/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 2
    iget-object v0, p1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_c
    if-ge v1, v0, :cond_2b

    .line 3
    iget-object v2, p1, Lr/l;->q0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr/e;

    .line 4
    invoke-virtual {v2}, Lr/e;->m()I

    move-result v3

    const/4 v4, 0x3

    if-eq v3, v4, :cond_23

    .line 5
    invoke-virtual {v2}, Lr/e;->q()I

    move-result v3

    if-ne v3, v4, :cond_28

    .line 6
    :cond_23
    iget-object v3, p0, Ls/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_28
    add-int/lit8 v1, v1, 0x1

    goto :goto_c

    .line 7
    :cond_2b
    invoke-virtual {p1}, Lr/f;->Y()V

    return-void
.end method

###### Class s.b.a (s.b$a)
.class public Ls/b$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls/b;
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

.field public f:I

.field public g:I

.field public h:Z

.field public i:Z

.field public j:I


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class s.b.InterfaceC0077b (s.b$b)
.class public interface abstract Ls/b$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation
