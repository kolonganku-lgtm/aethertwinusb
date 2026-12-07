###### Class p2.f (p2.f)
.class public interface abstract Lp2/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp2/f$b;,
        Lp2/f$a;
    }
.end annotation


# virtual methods
.method public abstract fold(Ljava/lang/Object;Lr2/b;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lr2/b<",
            "-TR;-",
            "Lp2/f$a;",
            "+TR;>;)TR;"
        }
    .end annotation
.end method

.method public abstract get(Lp2/f$b;)Lp2/f$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lp2/f$a;",
            ">(",
            "Lp2/f$b<",
            "TE;>;)TE;"
        }
    .end annotation
.end method

.method public abstract minusKey(Lp2/f$b;)Lp2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/f$b<",
            "*>;)",
            "Lp2/f;"
        }
    .end annotation
.end method

###### Class p2.f.a (p2.f$a)
.class public interface abstract Lp2/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp2/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp2/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp2/f$a$a;
    }
.end annotation


# virtual methods
.method public abstract get(Lp2/f$b;)Lp2/f$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lp2/f$a;",
            ">(",
            "Lp2/f$b<",
            "TE;>;)TE;"
        }
    .end annotation
.end method

.method public abstract getKey()Lp2/f$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lp2/f$b<",
            "*>;"
        }
    .end annotation
.end method

###### Class p2.f.a.C0072a (p2.f$a$a)
.class public final Lp2/f$a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp2/f$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Lp2/f$a;Lp2/f;)Lp2/f;
    .registers 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lp2/h;->d:Lp2/h;

    if-ne p1, v0, :cond_d

    goto :goto_15

    .line 3
    :cond_d
    sget-object v0, Lp2/g;->d:Lp2/g;

    invoke-interface {p1, p0, v0}, Lp2/f;->fold(Ljava/lang/Object;Lr2/b;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lp2/f;

    :goto_15
    return-object p0
.end method

###### Class p2.f.b (p2.f$b)
.class public interface abstract Lp2/f$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp2/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E::",
        "Lp2/f$a;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation
