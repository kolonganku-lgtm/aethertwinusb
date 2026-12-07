###### Class r.d (r.d)
.class public Lr/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr/d$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lr/d;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:Z

.field public final d:Lr/e;

.field public final e:Lr/d$a;

.field public f:Lr/d;

.field public g:I

.field public h:I

.field public i:Lp/h;


# direct methods
.method public constructor <init>(Lr/e;Lr/d$a;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lr/d;->a:Ljava/util/HashSet;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lr/d;->g:I

    const/high16 v0, -0x80000000

    .line 4
    iput v0, p0, Lr/d;->h:I

    .line 5
    iput-object p1, p0, Lr/d;->d:Lr/e;

    .line 6
    iput-object p2, p0, Lr/d;->e:Lr/d$a;

    return-void
.end method


# virtual methods
.method public a(Lr/d;IIZ)Z
    .registers 13

    const/4 v0, 0x1

    if-nez p1, :cond_7

    .line 1
    invoke-virtual {p0}, Lr/d;->h()V

    return v0

    :cond_7
    if-nez p4, :cond_77

    .line 2
    sget-object p4, Lr/d$a;->k:Lr/d$a;

    sget-object v1, Lr/d$a;->f:Lr/d$a;

    sget-object v2, Lr/d$a;->j:Lr/d$a;

    sget-object v3, Lr/d$a;->d:Lr/d$a;

    sget-object v4, Lr/d$a;->h:Lr/d$a;

    .line 3
    iget-object v5, p1, Lr/d;->e:Lr/d$a;

    .line 4
    iget-object v6, p0, Lr/d;->e:Lr/d$a;

    const/4 v7, 0x0

    if-ne v5, v6, :cond_29

    if-ne v6, v4, :cond_71

    .line 5
    iget-object p4, p1, Lr/d;->d:Lr/e;

    .line 6
    iget-boolean p4, p4, Lr/e;->D:Z

    if-eqz p4, :cond_73

    .line 7
    iget-object p4, p0, Lr/d;->d:Lr/e;

    .line 8
    iget-boolean p4, p4, Lr/e;->D:Z

    if-nez p4, :cond_71

    goto :goto_73

    .line 9
    :cond_29
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    packed-switch v6, :pswitch_data_92

    .line 10
    new-instance p1, Ljava/lang/AssertionError;

    iget-object p2, p0, Lr/d;->e:Lr/d$a;

    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1

    :pswitch_3c
    if-eq v5, v4, :cond_73

    if-eq v5, v2, :cond_73

    if-eq v5, p4, :cond_73

    goto :goto_71

    :pswitch_43
    if-eq v5, v3, :cond_73

    if-ne v5, v1, :cond_71

    goto :goto_73

    .line 11
    :pswitch_48
    sget-object v1, Lr/d$a;->e:Lr/d$a;

    if-eq v5, v1, :cond_53

    sget-object v1, Lr/d$a;->g:Lr/d$a;

    if-ne v5, v1, :cond_51

    goto :goto_53

    :cond_51
    move v1, v7

    goto :goto_54

    :cond_53
    :goto_53
    move v1, v0

    .line 12
    :goto_54
    iget-object v2, p1, Lr/d;->d:Lr/e;

    .line 13
    instance-of v2, v2, Lr/g;

    if-eqz v2, :cond_74

    if-nez v1, :cond_71

    if-ne v5, p4, :cond_73

    goto :goto_71

    :pswitch_5f
    if-eq v5, v3, :cond_66

    if-ne v5, v1, :cond_64

    goto :goto_66

    :cond_64
    move v1, v7

    goto :goto_67

    :cond_66
    :goto_66
    move v1, v0

    .line 14
    :goto_67
    iget-object p4, p1, Lr/d;->d:Lr/e;

    .line 15
    instance-of p4, p4, Lr/g;

    if-eqz p4, :cond_74

    if-nez v1, :cond_71

    if-ne v5, v2, :cond_73

    :cond_71
    :goto_71
    move v1, v0

    goto :goto_74

    :cond_73
    :goto_73
    :pswitch_73
    move v1, v7

    :cond_74
    :goto_74
    if-nez v1, :cond_77

    return v7

    .line 16
    :cond_77
    iput-object p1, p0, Lr/d;->f:Lr/d;

    .line 17
    iget-object p4, p1, Lr/d;->a:Ljava/util/HashSet;

    if-nez p4, :cond_84

    .line 18
    new-instance p4, Ljava/util/HashSet;

    invoke-direct {p4}, Ljava/util/HashSet;-><init>()V

    iput-object p4, p1, Lr/d;->a:Ljava/util/HashSet;

    .line 19
    :cond_84
    iget-object p1, p0, Lr/d;->f:Lr/d;

    iget-object p1, p1, Lr/d;->a:Ljava/util/HashSet;

    if-eqz p1, :cond_8d

    .line 20
    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 21
    :cond_8d
    iput p2, p0, Lr/d;->g:I

    .line 22
    iput p3, p0, Lr/d;->h:I

    return v0

    :pswitch_data_92
    .packed-switch 0x0
        :pswitch_73
        :pswitch_5f
        :pswitch_48
        :pswitch_5f
        :pswitch_48
        :pswitch_43
        :pswitch_3c
        :pswitch_73
        :pswitch_73
    .end packed-switch
.end method

.method public b(ILjava/util/ArrayList;Ls/p;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/ArrayList<",
            "Ls/p;",
            ">;",
            "Ls/p;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v0, :cond_1a

    .line 2
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr/d;

    .line 3
    iget-object v1, v1, Lr/d;->d:Lr/e;

    invoke-static {v1, p1, p2, p3}, Ls/j;->a(Lr/e;ILjava/util/ArrayList;Ls/p;)Ls/p;

    goto :goto_8

    :cond_1a
    return-void
.end method

.method public c()I
    .registers 2

    .line 1
    iget-boolean v0, p0, Lr/d;->c:Z

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_6
    iget v0, p0, Lr/d;->b:I

    return v0
.end method

.method public d()I
    .registers 4

    .line 1
    iget-object v0, p0, Lr/d;->d:Lr/e;

    .line 2
    iget v0, v0, Lr/e;->h0:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_a

    const/4 v0, 0x0

    return v0

    .line 3
    :cond_a
    iget v0, p0, Lr/d;->h:I

    const/high16 v2, -0x80000000

    if-eq v0, v2, :cond_1b

    iget-object v2, p0, Lr/d;->f:Lr/d;

    if-eqz v2, :cond_1b

    iget-object v2, v2, Lr/d;->d:Lr/e;

    .line 4
    iget v2, v2, Lr/e;->h0:I

    if-ne v2, v1, :cond_1b

    return v0

    .line 5
    :cond_1b
    iget v0, p0, Lr/d;->g:I

    return v0
.end method

.method public e()Z
    .registers 5

    .line 1
    iget-object v0, p0, Lr/d;->a:Ljava/util/HashSet;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    .line 2
    :cond_6
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_48

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr/d;

    .line 3
    iget-object v3, v2, Lr/d;->e:Lr/d$a;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    packed-switch v3, :pswitch_data_4a

    .line 4
    new-instance v0, Ljava/lang/AssertionError;

    iget-object v1, v2, Lr/d;->e:Lr/d$a;

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    .line 5
    :pswitch_2b
    iget-object v2, v2, Lr/d;->d:Lr/e;

    iget-object v2, v2, Lr/e;->J:Lr/d;

    goto :goto_40

    .line 6
    :pswitch_30
    iget-object v2, v2, Lr/d;->d:Lr/e;

    iget-object v2, v2, Lr/e;->I:Lr/d;

    goto :goto_40

    .line 7
    :pswitch_35
    iget-object v2, v2, Lr/d;->d:Lr/e;

    iget-object v2, v2, Lr/e;->L:Lr/d;

    goto :goto_40

    .line 8
    :pswitch_3a
    iget-object v2, v2, Lr/d;->d:Lr/e;

    iget-object v2, v2, Lr/e;->K:Lr/d;

    goto :goto_40

    :pswitch_3f
    const/4 v2, 0x0

    .line 9
    :goto_40
    invoke-virtual {v2}, Lr/d;->g()Z

    move-result v2

    if-eqz v2, :cond_a

    const/4 v0, 0x1

    return v0

    :cond_48
    return v1

    nop

    :pswitch_data_4a
    .packed-switch 0x0
        :pswitch_3f
        :pswitch_3a
        :pswitch_35
        :pswitch_30
        :pswitch_2b
        :pswitch_3f
        :pswitch_3f
        :pswitch_3f
        :pswitch_3f
    .end packed-switch
.end method

.method public f()Z
    .registers 3

    .line 1
    iget-object v0, p0, Lr/d;->a:Ljava/util/HashSet;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    .line 2
    :cond_6
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    if-lez v0, :cond_d

    const/4 v1, 0x1

    :cond_d
    return v1
.end method

.method public g()Z
    .registers 2

    .line 1
    iget-object v0, p0, Lr/d;->f:Lr/d;

    if-eqz v0, :cond_6

    const/4 v0, 0x1

    goto :goto_7

    :cond_6
    const/4 v0, 0x0

    :goto_7
    return v0
.end method

.method public h()V
    .registers 3

    .line 1
    iget-object v0, p0, Lr/d;->f:Lr/d;

    const/4 v1, 0x0

    if-eqz v0, :cond_1a

    iget-object v0, v0, Lr/d;->a:Ljava/util/HashSet;

    if-eqz v0, :cond_1a

    .line 2
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 3
    iget-object v0, p0, Lr/d;->f:Lr/d;

    iget-object v0, v0, Lr/d;->a:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    if-nez v0, :cond_1a

    .line 4
    iget-object v0, p0, Lr/d;->f:Lr/d;

    iput-object v1, v0, Lr/d;->a:Ljava/util/HashSet;

    .line 5
    :cond_1a
    iput-object v1, p0, Lr/d;->a:Ljava/util/HashSet;

    .line 6
    iput-object v1, p0, Lr/d;->f:Lr/d;

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lr/d;->g:I

    const/high16 v1, -0x80000000

    .line 8
    iput v1, p0, Lr/d;->h:I

    .line 9
    iput-boolean v0, p0, Lr/d;->c:Z

    .line 10
    iput v0, p0, Lr/d;->b:I

    return-void
.end method

.method public i()V
    .registers 3

    .line 1
    iget-object v0, p0, Lr/d;->i:Lp/h;

    if-nez v0, :cond_d

    .line 2
    new-instance v0, Lp/h;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lp/h;-><init>(I)V

    iput-object v0, p0, Lr/d;->i:Lp/h;

    goto :goto_10

    .line 3
    :cond_d
    invoke-virtual {v0}, Lp/h;->c()V

    :goto_10
    return-void
.end method

.method public j(I)V
    .registers 2

    .line 1
    iput p1, p0, Lr/d;->b:I

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lr/d;->c:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lr/d;->d:Lr/e;

    .line 2
    iget-object v1, v1, Lr/e;->i0:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lr/d;->e:Lr/d$a;

    invoke-virtual {v1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class r.d.a (r.d$a)
.class public final enum Lr/d$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lr/d$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum d:Lr/d$a;

.field public static final enum e:Lr/d$a;

.field public static final enum f:Lr/d$a;

.field public static final enum g:Lr/d$a;

.field public static final enum h:Lr/d$a;

.field public static final enum i:Lr/d$a;

.field public static final enum j:Lr/d$a;

.field public static final enum k:Lr/d$a;

.field public static final synthetic l:[Lr/d$a;


# direct methods
.method public static constructor <clinit>()V
    .registers 16

    .line 1
    new-instance v0, Lr/d$a;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    new-instance v1, Lr/d$a;

    const-string v3, "LEFT"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lr/d$a;->d:Lr/d$a;

    new-instance v3, Lr/d$a;

    const-string v5, "TOP"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lr/d$a;->e:Lr/d$a;

    new-instance v5, Lr/d$a;

    const-string v7, "RIGHT"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lr/d$a;->f:Lr/d$a;

    new-instance v7, Lr/d$a;

    const-string v9, "BOTTOM"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    sput-object v7, Lr/d$a;->g:Lr/d$a;

    new-instance v9, Lr/d$a;

    const-string v11, "BASELINE"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    sput-object v9, Lr/d$a;->h:Lr/d$a;

    new-instance v11, Lr/d$a;

    const-string v13, "CENTER"

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    sput-object v11, Lr/d$a;->i:Lr/d$a;

    new-instance v13, Lr/d$a;

    const-string v15, "CENTER_X"

    const/4 v14, 0x7

    invoke-direct {v13, v15, v14}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    sput-object v13, Lr/d$a;->j:Lr/d$a;

    new-instance v15, Lr/d$a;

    const-string v14, "CENTER_Y"

    const/16 v12, 0x8

    invoke-direct {v15, v14, v12}, Lr/d$a;-><init>(Ljava/lang/String;I)V

    sput-object v15, Lr/d$a;->k:Lr/d$a;

    const/16 v14, 0x9

    new-array v14, v14, [Lr/d$a;

    aput-object v0, v14, v2

    aput-object v1, v14, v4

    aput-object v3, v14, v6

    aput-object v5, v14, v8

    aput-object v7, v14, v10

    const/4 v0, 0x5

    aput-object v9, v14, v0

    const/4 v0, 0x6

    aput-object v11, v14, v0

    const/4 v0, 0x7

    aput-object v13, v14, v0

    aput-object v15, v14, v12

    sput-object v14, Lr/d$a;->l:[Lr/d$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lr/d$a;
    .registers 2

    .line 1
    const-class v0, Lr/d$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lr/d$a;

    return-object p0
.end method

.method public static values()[Lr/d$a;
    .registers 1

    .line 1
    sget-object v0, Lr/d$a;->l:[Lr/d$a;

    invoke-virtual {v0}, [Lr/d$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lr/d$a;

    return-object v0
.end method
