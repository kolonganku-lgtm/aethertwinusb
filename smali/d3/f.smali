###### Class d3.f (d3.f)
.class public Ld3/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Lc3/g;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lc3/g;->z:Lc3/g;

    .line 3
    iput-object v0, p0, Ld3/f;->b:Lc3/g;

    const-string v0, ":="

    .line 4
    iput-object v0, p0, Ld3/f;->c:Ljava/lang/String;

    const-string v0, ";#"

    .line 5
    iput-object v0, p0, Ld3/f;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)I
    .registers 11

    .line 1
    iget-object v0, p0, Ld3/f;->c:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, -0x1

    move v4, v3

    :goto_a
    if-ge v2, v1, :cond_3b

    aget-char v5, v0, v2

    .line 2
    invoke-virtual {p1, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v6

    :goto_12
    if-ltz v6, :cond_38

    if-ltz v6, :cond_28

    if-eqz v6, :cond_22

    add-int/lit8 v7, v6, -0x1

    .line 3
    invoke-virtual {p1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/16 v8, 0x5c

    if-eq v7, v8, :cond_28

    :cond_22
    if-eq v4, v3, :cond_26

    if-ge v6, v4, :cond_28

    :cond_26
    move v4, v6

    goto :goto_38

    .line 4
    :cond_28
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v7

    add-int/2addr v7, v3

    if-ne v6, v7, :cond_31

    move v6, v3

    goto :goto_12

    :cond_31
    add-int/lit8 v6, v6, 0x1

    invoke-virtual {p1, v5, v6}, Ljava/lang/String;->indexOf(II)I

    move-result v6

    goto :goto_12

    :cond_38
    :goto_38
    add-int/lit8 v2, v2, 0x1

    goto :goto_a

    :cond_3b
    return v4
.end method

.method public b(Ljava/lang/String;I)V
    .registers 6

    .line 1
    new-instance v0, Lc3/i;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "parse error (at line: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, "): "

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lc3/i;-><init>(Ljava/lang/String;)V

    throw v0
.end method
