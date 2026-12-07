###### Class c3.f (c3.f)
.class public Lc3/f;
.super Lc3/a;
.source "SourceFile"

# interfaces
.implements Lc3/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lc3/a<",
        "TK;TV;>;",
        "Lc3/e<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public e:Ljava/util/SortedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/SortedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Lc3/a;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc3/f;->e:Ljava/util/SortedMap;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Ljava/util/TreeMap;

    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    iput-object v0, p0, Lc3/f;->e:Ljava/util/SortedMap;

    .line 3
    :cond_b
    iget-object v0, p0, Lc3/f;->e:Ljava/util/SortedMap;

    const-string v1, "comment"

    .line 4
    invoke-virtual {p0, v1, p1}, Lc3/f;->j(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/String;

    return-object p1
.end method

.method public clear()V
    .registers 2

    .line 1
    iget-object v0, p0, Lc3/a;->d:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 2
    iget-object v0, p0, Lc3/f;->e:Ljava/util/SortedMap;

    if-eqz v0, :cond_c

    .line 3
    invoke-interface {v0}, Ljava/util/SortedMap;->clear()V

    :cond_c
    return-void
.end method

.method public g(Ljava/lang/Object;)Ljava/lang/String;
    .registers 4

    .line 1
    iget-object v0, p0, Lc3/f;->e:Ljava/util/SortedMap;

    if-nez v0, :cond_6

    const/4 p1, 0x0

    goto :goto_10

    :cond_6
    const-string v1, "comment"

    invoke-virtual {p0, v1, p1}, Lc3/f;->j(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/SortedMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 2
    :goto_10
    check-cast p1, Ljava/lang/String;

    return-object p1
.end method

.method public final j(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
    .registers 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ";#;"

    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public putAll(Ljava/util/Map;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lc3/a;->putAll(Ljava/util/Map;)V

    .line 2
    instance-of v0, p1, Lc3/f;

    if-eqz v0, :cond_1d

    .line 3
    check-cast p1, Lc3/f;

    iget-object p1, p1, Lc3/f;->e:Ljava/util/SortedMap;

    if-eqz p1, :cond_1d

    .line 4
    iget-object v0, p0, Lc3/f;->e:Ljava/util/SortedMap;

    if-nez v0, :cond_18

    .line 5
    new-instance v0, Ljava/util/TreeMap;

    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    iput-object v0, p0, Lc3/f;->e:Ljava/util/SortedMap;

    .line 6
    :cond_18
    iget-object v0, p0, Lc3/f;->e:Ljava/util/SortedMap;

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_1d
    return-void
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lc3/a;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lc3/f;->e:Ljava/util/SortedMap;

    if-eqz v1, :cond_1b

    const-string v2, ""

    .line 3
    invoke-virtual {p0, v2, p1}, Lc3/f;->j(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "zzzzzzzzzzzzzzzzzzzzzz"

    invoke-virtual {p0, v3, p1}, Lc3/f;->j(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v1, v2, p1}, Ljava/util/SortedMap;->subMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/SortedMap;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/SortedMap;->clear()V

    :cond_1b
    return-object v0
.end method
