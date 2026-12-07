###### Class p2.g (p2.g)
.class public final Lp2/g;
.super Ls2/b;
.source "SourceFile"

# interfaces
.implements Lr2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls2/b;",
        "Lr2/b<",
        "Lp2/f;",
        "Lp2/f$a;",
        "Lp2/f;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:Lp2/g;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    new-instance v0, Lp2/g;

    invoke-direct {v0}, Lp2/g;-><init>()V

    sput-object v0, Lp2/g;->d:Lp2/g;

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Ls2/b;-><init>(I)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 6

    .line 1
    check-cast p1, Lp2/f;

    check-cast p2, Lp2/f$a;

    const-string v0, "acc"

    .line 2
    invoke-static {p1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p2, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-interface {p2}, Lp2/f$a;->getKey()Lp2/f$b;

    move-result-object v0

    invoke-interface {p1, v0}, Lp2/f;->minusKey(Lp2/f$b;)Lp2/f;

    move-result-object p1

    .line 4
    sget-object v0, Lp2/h;->d:Lp2/h;

    if-ne p1, v0, :cond_1b

    goto :goto_46

    .line 5
    :cond_1b
    sget v1, Lp2/e;->c:I

    sget-object v1, Lp2/e$a;->a:Lp2/e$a;

    invoke-interface {p1, v1}, Lp2/f;->get(Lp2/f$b;)Lp2/f$a;

    move-result-object v2

    check-cast v2, Lp2/e;

    if-nez v2, :cond_2e

    .line 6
    new-instance v0, Lp2/c;

    invoke-direct {v0, p1, p2}, Lp2/c;-><init>(Lp2/f;Lp2/f$a;)V

    :goto_2c
    move-object p2, v0

    goto :goto_46

    .line 7
    :cond_2e
    invoke-interface {p1, v1}, Lp2/f;->minusKey(Lp2/f$b;)Lp2/f;

    move-result-object p1

    if-ne p1, v0, :cond_3b

    .line 8
    new-instance p1, Lp2/c;

    invoke-direct {p1, p2, v2}, Lp2/c;-><init>(Lp2/f;Lp2/f$a;)V

    move-object p2, p1

    goto :goto_46

    .line 9
    :cond_3b
    new-instance v0, Lp2/c;

    new-instance v1, Lp2/c;

    invoke-direct {v1, p1, p2}, Lp2/c;-><init>(Lp2/f;Lp2/f$a;)V

    invoke-direct {v0, v1, v2}, Lp2/c;-><init>(Lp2/f;Lp2/f$a;)V

    goto :goto_2c

    :goto_46
    return-object p2
.end method
