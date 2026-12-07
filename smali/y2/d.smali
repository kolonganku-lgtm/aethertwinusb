###### Class y2.d (y2.d)
.class public abstract Ly2/d;
.super Lp2/a;
.source "SourceFile"

# interfaces
.implements Lp2/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly2/d$a;
    }
.end annotation


# static fields
.field public static final d:Ly2/d$a;


# direct methods
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Ly2/d$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ly2/d$a;-><init>(Lz1/q;)V

    sput-object v0, Ly2/d;->d:Ly2/d$a;

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    .line 1
    sget-object v0, Lp2/e$a;->a:Lp2/e$a;

    invoke-direct {p0, v0}, Lp2/a;-><init>(Lp2/f$b;)V

    return-void
.end method


# virtual methods
.method public get(Lp2/f$b;)Lp2/f$a;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lp2/f$a;",
            ">(",
            "Lp2/f$b<",
            "TE;>;)TE;"
        }
    .end annotation

    const-string v0, "key"

    .line 1
    invoke-static {p1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v1, p1, Lp2/b;

    const/4 v2, 0x0

    if-eqz v1, :cond_33

    .line 3
    check-cast p1, Lp2/b;

    invoke-virtual {p0}, Lp2/a;->getKey()Lp2/f$b;

    move-result-object v1

    .line 4
    invoke-static {v1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eq v1, p1, :cond_1c

    .line 5
    iget-object v0, p1, Lp2/b;->a:Lp2/f$b;

    if-ne v0, v1, :cond_1a

    goto :goto_1c

    :cond_1a
    const/4 v0, 0x0

    goto :goto_1d

    :cond_1c
    :goto_1c
    const/4 v0, 0x1

    :goto_1d
    if-eqz v0, :cond_38

    const-string v0, "element"

    .line 6
    invoke-static {p0, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object p1, p1, Lp2/b;->b:Lr2/a;

    invoke-interface {p1, p0}, Lr2/a;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lp2/f$a;

    .line 8
    instance-of v0, p1, Lp2/f$a;

    if-nez v0, :cond_31

    goto :goto_38

    :cond_31
    move-object v2, p1

    goto :goto_38

    .line 9
    :cond_33
    sget-object v0, Lp2/e$a;->a:Lp2/e$a;

    if-ne v0, p1, :cond_38

    move-object v2, p0

    :cond_38
    :goto_38
    return-object v2
.end method

.method public minusKey(Lp2/f$b;)Lp2/f;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/f$b<",
            "*>;)",
            "Lp2/f;"
        }
    .end annotation

    const-string v0, "key"

    .line 1
    invoke-static {p1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v1, p1, Lp2/b;

    if-eqz v1, :cond_32

    .line 3
    check-cast p1, Lp2/b;

    invoke-virtual {p0}, Lp2/a;->getKey()Lp2/f$b;

    move-result-object v1

    .line 4
    invoke-static {v1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eq v1, p1, :cond_1b

    .line 5
    iget-object v0, p1, Lp2/b;->a:Lp2/f$b;

    if-ne v0, v1, :cond_19

    goto :goto_1b

    :cond_19
    const/4 v0, 0x0

    goto :goto_1c

    :cond_1b
    :goto_1b
    const/4 v0, 0x1

    :goto_1c
    if-eqz v0, :cond_30

    const-string v0, "element"

    .line 6
    invoke-static {p0, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object p1, p1, Lp2/b;->b:Lr2/a;

    invoke-interface {p1, p0}, Lr2/a;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lp2/f$a;

    if-eqz p1, :cond_30

    .line 8
    sget-object p1, Lp2/h;->d:Lp2/h;

    goto :goto_38

    :cond_30
    move-object p1, p0

    goto :goto_38

    .line 9
    :cond_32
    sget-object v0, Lp2/e$a;->a:Lp2/e$a;

    if-ne v0, p1, :cond_30

    sget-object p1, Lp2/h;->d:Lp2/h;

    :goto_38
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lz1/q;->k(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class y2.d.a (y2.d$a)
.class public final Ly2/d$a;
.super Lp2/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly2/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lp2/b<",
        "Lp2/e;",
        "Ly2/d;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lz1/q;)V
    .registers 3

    .line 1
    sget p1, Lp2/e;->c:I

    sget-object p1, Lp2/e$a;->a:Lp2/e$a;

    .line 2
    sget-object v0, Ly2/c;->d:Ly2/c;

    .line 3
    invoke-direct {p0, p1, v0}, Lp2/b;-><init>(Lp2/f$b;Lr2/a;)V

    return-void
.end method
