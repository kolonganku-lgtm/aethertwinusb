###### Class d3.g (d3.g)
.class public Ld3/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/net/URL;

.field public b:Ld3/g;

.field public final c:Ljava/lang/String;

.field public final d:Lc3/g;

.field public final e:Ld3/c;

.field public final f:Ljava/io/LineNumberReader;


# direct methods
.method public constructor <init>(Ljava/net/URL;Ld3/c;Ljava/lang/String;Lc3/g;)V
    .registers 8

    .line 1
    new-instance v0, Ld3/h;

    invoke-virtual {p1}, Ljava/net/URL;->openStream()Ljava/io/InputStream;

    move-result-object v1

    .line 2
    iget-object v2, p4, Lc3/g;->j:Ljava/nio/charset/Charset;

    .line 3
    invoke-direct {v0, v1, v2}, Ld3/h;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v1, Ljava/io/LineNumberReader;

    invoke-direct {v1, v0}, Ljava/io/LineNumberReader;-><init>(Ljava/io/Reader;)V

    iput-object v1, p0, Ld3/g;->f:Ljava/io/LineNumberReader;

    .line 6
    iput-object p2, p0, Ld3/g;->e:Ld3/c;

    .line 7
    iput-object p3, p0, Ld3/g;->c:Ljava/lang/String;

    .line 8
    iput-object p4, p0, Ld3/g;->d:Lc3/g;

    .line 9
    iput-object p1, p0, Ld3/g;->a:Ljava/net/URL;

    return-void
.end method


# virtual methods
.method public a()I
    .registers 2

    .line 1
    iget-object v0, p0, Ld3/g;->b:Ld3/g;

    if-nez v0, :cond_b

    .line 2
    iget-object v0, p0, Ld3/g;->f:Ljava/io/LineNumberReader;

    invoke-virtual {v0}, Ljava/io/LineNumberReader;->getLineNumber()I

    move-result v0

    goto :goto_f

    .line 3
    :cond_b
    invoke-virtual {v0}, Ld3/g;->a()I

    move-result v0

    :goto_f
    return v0
.end method

.method public final b(Ljava/lang/StringBuilder;)V
    .registers 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    if-eqz v0, :cond_20

    .line 2
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->deleteCharAt(I)Ljava/lang/StringBuilder;

    .line 3
    iget-object v0, p0, Ld3/g;->e:Ld3/c;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ld3/c;->a(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_20
    return-void
.end method

.method public c()Ljava/lang/String;
    .registers 10

    .line 1
    iget-object v0, p0, Ld3/g;->b:Ld3/g;

    if-nez v0, :cond_113

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    :goto_e
    iget-object v2, p0, Ld3/g;->f:Ljava/io/LineNumberReader;

    invoke-virtual {v2}, Ljava/io/LineNumberReader;->readLine()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_7f

    .line 5
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 6
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_26

    .line 7
    invoke-virtual {p0, v0}, Ld3/g;->b(Ljava/lang/StringBuilder;)V

    goto :goto_e

    .line 8
    :cond_26
    iget-object v5, p0, Ld3/g;->c:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-ltz v5, :cond_47

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v5

    if-nez v5, :cond_47

    .line 9
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    iget-object v2, p0, Ld3/g;->d:Lc3/g;

    .line 11
    iget-object v2, v2, Lc3/g;->o:Ljava/lang/String;

    .line 12
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_e

    .line 13
    :cond_47
    invoke-virtual {p0, v0}, Ld3/g;->b(Ljava/lang/StringBuilder;)V

    .line 14
    iget-object v5, p0, Ld3/g;->d:Lc3/g;

    .line 15
    iget-boolean v5, v5, Lc3/g;->i:Z

    if-eqz v5, :cond_78

    .line 16
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    move v6, v3

    :goto_57
    if-ltz v5, :cond_66

    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/16 v8, 0x5c

    if-ne v7, v8, :cond_66

    add-int/lit8 v6, v6, 0x1

    add-int/lit8 v5, v5, -0x1

    goto :goto_57

    :cond_66
    and-int/lit8 v5, v6, 0x1

    if-nez v5, :cond_6b

    goto :goto_78

    .line 17
    :cond_6b
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    sub-int/2addr v5, v4

    invoke-virtual {v2, v3, v5}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    goto :goto_e

    .line 18
    :cond_78
    :goto_78
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    :cond_7f
    if-nez v2, :cond_8a

    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    if-eqz v1, :cond_8a

    .line 21
    invoke-virtual {p0, v0}, Ld3/g;->b(Ljava/lang/StringBuilder;)V

    :cond_8a
    if-nez v2, :cond_93

    .line 22
    iget-object v0, p0, Ld3/g;->f:Ljava/io/LineNumberReader;

    invoke-virtual {v0}, Ljava/io/LineNumberReader;->close()V

    goto/16 :goto_120

    .line 23
    :cond_93
    iget-object v0, p0, Ld3/g;->d:Lc3/g;

    .line 24
    iget-boolean v0, v0, Lc3/g;->n:Z

    if-eqz v0, :cond_120

    .line 25
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x2

    if-le v0, v1, :cond_120

    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x3c

    if-ne v0, v1, :cond_120

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr v0, v4

    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x3e

    if-ne v0, v1, :cond_120

    .line 26
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr v0, v4

    invoke-virtual {v2, v4, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 27
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x3f

    if-ne v1, v2, :cond_cb

    move v3, v4

    :cond_cb
    if-eqz v3, :cond_d5

    .line 28
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 29
    :cond_d5
    iget-object v1, p0, Ld3/g;->a:Ljava/net/URL;

    if-nez v1, :cond_df

    new-instance v1, Ljava/net/URL;

    invoke-direct {v1, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    goto :goto_e6

    :cond_df
    new-instance v1, Ljava/net/URL;

    iget-object v2, p0, Ld3/g;->a:Ljava/net/URL;

    invoke-direct {v1, v2, v0}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V

    :goto_e6
    if-eqz v3, :cond_100

    .line 30
    :try_start_e8
    new-instance v0, Ld3/g;

    iget-object v2, p0, Ld3/g;->e:Ld3/c;

    iget-object v3, p0, Ld3/g;->c:Ljava/lang/String;

    iget-object v4, p0, Ld3/g;->d:Lc3/g;

    invoke-direct {v0, v1, v2, v3, v4}, Ld3/g;-><init>(Ljava/net/URL;Ld3/c;Ljava/lang/String;Lc3/g;)V

    iput-object v0, p0, Ld3/g;->b:Ld3/g;
    :try_end_f5
    .catch Ljava/io/IOException; {:try_start_e8 .. :try_end_f5} :catch_fb
    .catchall {:try_start_e8 .. :try_end_f5} :catchall_f6

    goto :goto_fb

    :catchall_f6
    move-exception v0

    .line 31
    invoke-virtual {p0}, Ld3/g;->c()Ljava/lang/String;

    throw v0

    :catch_fb
    :goto_fb
    invoke-virtual {p0}, Ld3/g;->c()Ljava/lang/String;

    move-result-object v0

    goto :goto_111

    .line 32
    :cond_100
    new-instance v0, Ld3/g;

    iget-object v2, p0, Ld3/g;->e:Ld3/c;

    iget-object v3, p0, Ld3/g;->c:Ljava/lang/String;

    iget-object v4, p0, Ld3/g;->d:Lc3/g;

    invoke-direct {v0, v1, v2, v3, v4}, Ld3/g;-><init>(Ljava/net/URL;Ld3/c;Ljava/lang/String;Lc3/g;)V

    iput-object v0, p0, Ld3/g;->b:Ld3/g;

    .line 33
    invoke-virtual {p0}, Ld3/g;->c()Ljava/lang/String;

    move-result-object v0

    :goto_111
    move-object v2, v0

    goto :goto_120

    .line 34
    :cond_113
    invoke-virtual {v0}, Ld3/g;->c()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_120

    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Ld3/g;->b:Ld3/g;

    .line 36
    invoke-virtual {p0}, Ld3/g;->c()Ljava/lang/String;

    move-result-object v2

    :cond_120
    :goto_120
    return-object v2
.end method
