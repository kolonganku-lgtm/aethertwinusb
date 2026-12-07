###### Class d3.h (d3.h)
.class public Ld3/h;
.super Ljava/io/Reader;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld3/h$a;
    }
.end annotation


# instance fields
.field public final d:Ljava/nio/charset/Charset;

.field public e:Ljava/io/InputStreamReader;

.field public final f:Ljava/io/PushbackInputStream;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
    .registers 5

    .line 1
    invoke-direct {p0}, Ljava/io/Reader;-><init>()V

    .line 2
    new-instance v0, Ljava/io/PushbackInputStream;

    const/4 v1, 0x4

    invoke-direct {v0, p1, v1}, Ljava/io/PushbackInputStream;-><init>(Ljava/io/InputStream;I)V

    iput-object v0, p0, Ld3/h;->f:Ljava/io/PushbackInputStream;

    .line 3
    iput-object p2, p0, Ld3/h;->d:Ljava/nio/charset/Charset;

    return-void
.end method


# virtual methods
.method public a()V
    .registers 13

    .line 1
    iget-object v0, p0, Ld3/h;->e:Ljava/io/InputStreamReader;

    if-eqz v0, :cond_5

    return-void

    :cond_5
    const/4 v0, 0x4

    new-array v1, v0, [B

    .line 2
    iget-object v2, p0, Ld3/h;->f:Ljava/io/PushbackInputStream;

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v3, v0}, Ljava/io/PushbackInputStream;->read([BII)I

    move-result v2

    .line 3
    invoke-static {}, Ld3/h$a;->values()[Ld3/h$a;

    move-result-object v4

    array-length v5, v4

    move v6, v3

    :goto_15
    if-ge v6, v5, :cond_3a

    aget-object v7, v4, v6

    .line 4
    iget-object v8, v7, Ld3/h$a;->e:Ljava/nio/charset/Charset;

    const/4 v9, 0x1

    if-eqz v8, :cond_20

    move v8, v9

    goto :goto_21

    :cond_20
    move v8, v3

    :goto_21
    if-eqz v8, :cond_37

    move v8, v3

    .line 5
    :goto_24
    iget-object v10, v7, Ld3/h$a;->d:[B

    array-length v11, v10

    if-ge v8, v11, :cond_34

    .line 6
    aget-byte v11, v1, v8

    aget-byte v10, v10, v8

    if-eq v11, v10, :cond_31

    move v9, v3

    goto :goto_34

    :cond_31
    add-int/lit8 v8, v8, 0x1

    goto :goto_24

    :cond_34
    :goto_34
    if-eqz v9, :cond_37

    goto :goto_3b

    :cond_37
    add-int/lit8 v6, v6, 0x1

    goto :goto_15

    :cond_3a
    const/4 v7, 0x0

    :goto_3b
    if-nez v7, :cond_42

    .line 7
    iget-object v0, p0, Ld3/h;->d:Ljava/nio/charset/Charset;

    move-object v3, v0

    move v0, v2

    goto :goto_48

    .line 8
    :cond_42
    iget-object v3, v7, Ld3/h$a;->e:Ljava/nio/charset/Charset;

    .line 9
    iget-object v4, v7, Ld3/h$a;->d:[B

    .line 10
    array-length v4, v4

    sub-int/2addr v0, v4

    :goto_48
    if-lez v0, :cond_50

    .line 11
    iget-object v4, p0, Ld3/h;->f:Ljava/io/PushbackInputStream;

    sub-int/2addr v2, v0

    invoke-virtual {v4, v1, v2, v0}, Ljava/io/PushbackInputStream;->unread([BII)V

    .line 12
    :cond_50
    new-instance v0, Ljava/io/InputStreamReader;

    iget-object v1, p0, Ld3/h;->f:Ljava/io/PushbackInputStream;

    invoke-direct {v0, v1, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    iput-object v0, p0, Ld3/h;->e:Ljava/io/InputStreamReader;

    return-void
.end method

.method public close()V
    .registers 2

    .line 1
    invoke-virtual {p0}, Ld3/h;->a()V

    .line 2
    iget-object v0, p0, Ld3/h;->e:Ljava/io/InputStreamReader;

    invoke-virtual {v0}, Ljava/io/InputStreamReader;->close()V

    return-void
.end method

.method public read([CII)I
    .registers 5

    .line 1
    invoke-virtual {p0}, Ld3/h;->a()V

    .line 2
    iget-object v0, p0, Ld3/h;->e:Ljava/io/InputStreamReader;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStreamReader;->read([CII)I

    move-result p1

    return p1
.end method

###### Class d3.h.a (d3.h$a)
.class public final enum Ld3/h$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ld3/h$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic f:[Ld3/h$a;


# instance fields
.field public final d:[B

.field public e:Ljava/nio/charset/Charset;


# direct methods
.method public static constructor <clinit>()V
    .registers 13

    .line 1
    new-instance v0, Ld3/h$a;

    const/4 v1, 0x4

    new-array v2, v1, [B

    fill-array-data v2, :array_5c

    const-string v3, "UTF32BE"

    const/4 v4, 0x0

    const-string v5, "UTF-32BE"

    invoke-direct {v0, v3, v4, v5, v2}, Ld3/h$a;-><init>(Ljava/lang/String;ILjava/lang/String;[B)V

    .line 2
    new-instance v2, Ld3/h$a;

    new-array v3, v1, [B

    fill-array-data v3, :array_62

    const-string v5, "UTF32LE"

    const/4 v6, 0x1

    const-string v7, "UTF-32LE"

    invoke-direct {v2, v5, v6, v7, v3}, Ld3/h$a;-><init>(Ljava/lang/String;ILjava/lang/String;[B)V

    .line 3
    new-instance v3, Ld3/h$a;

    const/4 v5, 0x2

    new-array v7, v5, [B

    fill-array-data v7, :array_68

    const-string v8, "UTF16BE"

    const-string v9, "UTF-16BE"

    invoke-direct {v3, v8, v5, v9, v7}, Ld3/h$a;-><init>(Ljava/lang/String;ILjava/lang/String;[B)V

    .line 4
    new-instance v7, Ld3/h$a;

    new-array v8, v5, [B

    fill-array-data v8, :array_6e

    const-string v9, "UTF16LE"

    const/4 v10, 0x3

    const-string v11, "UTF-16LE"

    invoke-direct {v7, v9, v10, v11, v8}, Ld3/h$a;-><init>(Ljava/lang/String;ILjava/lang/String;[B)V

    .line 5
    new-instance v8, Ld3/h$a;

    new-array v9, v10, [B

    fill-array-data v9, :array_74

    const-string v11, "UTF8"

    const-string v12, "UTF-8"

    invoke-direct {v8, v11, v1, v12, v9}, Ld3/h$a;-><init>(Ljava/lang/String;ILjava/lang/String;[B)V

    const/4 v9, 0x5

    new-array v9, v9, [Ld3/h$a;

    aput-object v0, v9, v4

    aput-object v2, v9, v6

    aput-object v3, v9, v5

    aput-object v7, v9, v10

    aput-object v8, v9, v1

    .line 6
    sput-object v9, Ld3/h$a;->f:[Ld3/h$a;

    return-void

    nop

    :array_5c
    .array-data 1
        0x0t
        0x0t
        -0x2t
        -0x1t
    .end array-data

    :array_62
    .array-data 1
        -0x1t
        -0x2t
        0x0t
        0x0t
    .end array-data

    :array_68
    .array-data 1
        -0x2t
        -0x1t
    .end array-data

    nop

    :array_6e
    .array-data 1
        -0x1t
        -0x2t
    .end array-data

    nop

    :array_74
    .array-data 1
        -0x11t
        -0x45t
        -0x41t
    .end array-data
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;[B)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[B)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    :try_start_3
    invoke-static {p3}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object p1

    iput-object p1, p0, Ld3/h$a;->e:Ljava/nio/charset/Charset;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_9} :catch_a

    goto :goto_d

    :catch_a
    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Ld3/h$a;->e:Ljava/nio/charset/Charset;

    .line 4
    :goto_d
    iput-object p4, p0, Ld3/h$a;->d:[B

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ld3/h$a;
    .registers 2

    .line 1
    const-class v0, Ld3/h$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ld3/h$a;

    return-object p0
.end method

.method public static values()[Ld3/h$a;
    .registers 1

    .line 1
    sget-object v0, Ld3/h$a;->f:[Ld3/h$a;

    invoke-virtual {v0}, [Ld3/h$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ld3/h$a;

    return-object v0
.end method
