###### Class x2.d (x2.d)
.class public Lx2/d;
.super Lx2/c;
.source "SourceFile"


# direct methods
.method public static final v(Ljava/lang/CharSequence;)I
    .registers 2

    const-string v0, "$this$lastIndex"

    invoke-static {p0, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p0

    add-int/lit8 p0, p0, -0x1

    return p0
.end method

.method public static w(Ljava/lang/CharSequence;CIZI)I
    .registers 10

    and-int/lit8 v0, p4, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    move p2, v1

    :cond_6
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_b

    move p3, v1

    :cond_b
    if-nez p3, :cond_14

    .line 1
    check-cast p0, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->indexOf(II)I

    move-result p0

    goto :goto_4e

    :cond_14
    const/4 p4, 0x1

    new-array v0, p4, [C

    aput-char p1, v0, v1

    if-nez p3, :cond_26

    .line 2
    invoke-static {v0}, Lo2/a;->v([C)C

    move-result p1

    .line 3
    check-cast p0, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->indexOf(II)I

    move-result p0

    goto :goto_4e

    :cond_26
    if-gez p2, :cond_29

    move p2, v1

    .line 4
    :cond_29
    invoke-static {p0}, Lx2/d;->v(Ljava/lang/CharSequence;)I

    move-result p1

    if-gt p2, p1, :cond_4d

    .line 5
    :goto_2f
    invoke-interface {p0, p2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    move v3, v1

    :goto_34
    if-ge v3, p4, :cond_43

    .line 6
    aget-char v4, v0, v3

    .line 7
    invoke-static {v4, v2, p3}, Lz1/q;->g(CCZ)Z

    move-result v4

    if-eqz v4, :cond_40

    move v2, p4

    goto :goto_44

    :cond_40
    add-int/lit8 v3, v3, 0x1

    goto :goto_34

    :cond_43
    move v2, v1

    :goto_44
    if-eqz v2, :cond_48

    move p0, p2

    goto :goto_4e

    :cond_48
    if-eq p2, p1, :cond_4d

    add-int/lit8 p2, p2, 0x1

    goto :goto_2f

    :cond_4d
    const/4 p0, -0x1

    :goto_4e
    return p0
.end method
