###### Class c3.b (c3.b)
.class public Lc3/b;
.super Lc3/f;
.source "SourceFile"

# interfaces
.implements Lc3/k;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc3/f<",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        ">;",
        "Lc3/k;"
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const-string v0, "(?<!\\\\)\\$\\{(([^\\[\\}]+)(\\[([0-9]+)\\])?)\\}"

    .line 1
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Lc3/f;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
    .registers 4

    if-eqz p2, :cond_c

    .line 1
    instance-of v0, p2, Ljava/lang/String;

    if-eqz v0, :cond_7

    goto :goto_c

    :cond_7
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    goto :goto_e

    :cond_c
    :goto_c
    check-cast p2, Ljava/lang/String;

    :goto_e
    invoke-virtual {p0, p1, p2}, Lc3/a;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1
.end method
