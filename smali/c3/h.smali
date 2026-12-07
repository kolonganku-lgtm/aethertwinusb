###### Class c3.h (c3.h)
.class public Lc3/h;
.super Lc3/c;
.source "SourceFile"


# instance fields
.field public g:Lc3/g;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Lc3/c;-><init>()V

    .line 2
    sget-object v0, Lc3/g;->z:Lc3/g;

    .line 3
    iput-object v0, p0, Lc3/h;->g:Lc3/g;

    return-void
.end method


# virtual methods
.method public n(Ljava/io/File;)V
    .registers 12

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->toURI()Ljava/net/URI;

    move-result-object p1

    invoke-virtual {p1}, Ljava/net/URI;->toURL()Ljava/net/URL;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lc3/h;->g:Lc3/g;

    .line 3
    const-class v1, Ld3/f;

    invoke-static {v1}, Lz1/q;->h(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld3/f;

    .line 4
    iput-object v0, v1, Ld3/f;->b:Lc3/g;

    .line 5
    const-class v0, Ld3/d;

    invoke-static {v0}, Lz1/q;->h(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld3/d;

    .line 6
    iput-object p0, v0, Ld3/d;->d:Lc3/h;

    .line 7
    new-instance v2, Ld3/g;

    iget-object v3, v1, Ld3/f;->a:Ljava/lang/String;

    .line 8
    iget-object v4, v1, Ld3/f;->b:Lc3/g;

    .line 9
    invoke-direct {v2, p1, v0, v3, v4}, Ld3/g;-><init>(Ljava/net/URL;Ld3/c;Ljava/lang/String;Lc3/g;)V

    .line 10
    invoke-virtual {v0}, Ld3/a;->e()V

    .line 11
    invoke-virtual {v2}, Ld3/g;->c()Ljava/lang/String;

    move-result-object p1

    const/4 v3, 0x0

    move-object v4, v3

    :goto_30
    if-eqz p1, :cond_112

    const/4 v5, 0x0

    .line 12
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v6

    const/16 v7, 0x5b

    if-ne v6, v7, :cond_96

    if-eqz v4, :cond_3f

    .line 13
    iput-object v3, v0, Ld3/a;->a:Lc3/l;

    .line 14
    :cond_3f
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x1

    sub-int/2addr v4, v5

    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v6, 0x5d

    if-ne v4, v6, :cond_8e

    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    sub-int/2addr v4, v5

    invoke-virtual {p1, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    .line 16
    iget-object v5, v1, Ld3/f;->b:Lc3/g;

    .line 17
    iget-boolean v5, v5, Lc3/g;->g:Z

    if-eqz v5, :cond_66

    .line 18
    sget-object v5, Ld3/b;->b:Ld3/b;

    .line 19
    invoke-virtual {v5, v4}, Ld3/b;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 20
    :cond_66
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_7b

    .line 21
    iget-object v5, v1, Ld3/f;->b:Lc3/g;

    .line 22
    iget-boolean v5, v5, Lc3/g;->w:Z

    if-eqz v5, :cond_73

    goto :goto_7b

    .line 23
    :cond_73
    invoke-virtual {v2}, Ld3/g;->a()I

    move-result v0

    invoke-virtual {v1, p1, v0}, Ld3/f;->b(Ljava/lang/String;I)V

    throw v3

    .line 24
    :cond_7b
    :goto_7b
    iget-object p1, v1, Ld3/f;->b:Lc3/g;

    .line 25
    iget-boolean p1, p1, Lc3/g;->q:Z

    if-eqz p1, :cond_89

    .line 26
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    .line 27
    :cond_89
    invoke-virtual {v0, v4}, Ld3/a;->f(Ljava/lang/String;)V

    goto/16 :goto_108

    .line 28
    :cond_8e
    invoke-virtual {v2}, Ld3/g;->a()I

    move-result v0

    invoke-virtual {v1, p1, v0}, Ld3/f;->b(Ljava/lang/String;I)V

    throw v3

    :cond_96
    if-nez v4, :cond_ac

    .line 29
    iget-object v4, v1, Ld3/f;->b:Lc3/g;

    .line 30
    iget-boolean v6, v4, Lc3/g;->k:Z

    if-eqz v6, :cond_a4

    .line 31
    iget-object v4, v4, Lc3/g;->l:Ljava/lang/String;

    .line 32
    invoke-virtual {v0, v4}, Ld3/a;->f(Ljava/lang/String;)V

    goto :goto_ac

    .line 33
    :cond_a4
    invoke-virtual {v2}, Ld3/g;->a()I

    move-result v0

    invoke-virtual {v1, p1, v0}, Ld3/f;->b(Ljava/lang/String;I)V

    throw v3

    .line 34
    :cond_ac
    :goto_ac
    invoke-virtual {v2}, Ld3/g;->a()I

    move-result v6

    .line 35
    invoke-virtual {v1, p1}, Ld3/f;->a(Ljava/lang/String;)I

    move-result v7

    if-gez v7, :cond_c3

    .line 36
    iget-object v5, v1, Ld3/f;->b:Lc3/g;

    .line 37
    iget-boolean v5, v5, Lc3/g;->e:Z

    if-eqz v5, :cond_bf

    move-object v5, p1

    move-object v7, v3

    goto :goto_f1

    .line 38
    :cond_bf
    invoke-virtual {v1, p1, v6}, Ld3/f;->b(Ljava/lang/String;I)V

    throw v3

    .line 39
    :cond_c3
    invoke-virtual {p1, v5, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    .line 40
    iget-object v8, v1, Ld3/f;->b:Lc3/g;

    .line 41
    iget-boolean v8, v8, Lc3/g;->g:Z

    if-eqz v8, :cond_d3

    .line 42
    sget-object v8, Ld3/b;->b:Ld3/b;

    .line 43
    invoke-virtual {v8, v5}, Ld3/b;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 44
    :cond_d3
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    add-int/lit8 v7, v7, 0x1

    .line 45
    invoke-virtual {p1, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v7

    .line 46
    iget-object v8, v1, Ld3/f;->b:Lc3/g;

    .line 47
    iget-boolean v9, v8, Lc3/g;->g:Z

    if-eqz v9, :cond_ed

    .line 48
    iget-boolean v8, v8, Lc3/g;->h:Z

    if-nez v8, :cond_ed

    .line 49
    sget-object v8, Ld3/b;->b:Ld3/b;

    .line 50
    invoke-virtual {v8, v7}, Ld3/b;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 51
    :cond_ed
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v7

    .line 52
    :goto_f1
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v8

    if-eqz v8, :cond_10e

    .line 53
    iget-object p1, v1, Ld3/f;->b:Lc3/g;

    .line 54
    iget-boolean p1, p1, Lc3/g;->p:Z

    if-eqz p1, :cond_105

    .line 55
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p1

    invoke-virtual {v5, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    .line 56
    :cond_105
    invoke-virtual {v0, v5, v7}, Ld3/a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    :goto_108
    invoke-virtual {v2}, Ld3/g;->c()Ljava/lang/String;

    move-result-object p1

    goto/16 :goto_30

    .line 58
    :cond_10e
    invoke-virtual {v1, p1, v6}, Ld3/f;->b(Ljava/lang/String;I)V

    throw v3

    :cond_112
    if-eqz v4, :cond_116

    .line 59
    iput-object v3, v0, Ld3/a;->a:Lc3/l;

    .line 60
    :cond_116
    invoke-virtual {v0}, Ld3/a;->b()V

    return-void
.end method

.method public o(Ljava/io/File;)V
    .registers 10

    .line 1
    new-instance v0, Ljava/io/FileOutputStream;

    invoke-direct {v0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 2
    new-instance p1, Ljava/io/OutputStreamWriter;

    .line 3
    iget-object v1, p0, Lc3/h;->g:Lc3/g;

    .line 4
    iget-object v1, v1, Lc3/g;->j:Ljava/nio/charset/Charset;

    .line 5
    invoke-direct {p1, v0, v1}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 6
    iget-object v1, p0, Lc3/h;->g:Lc3/g;

    .line 7
    const-class v2, Ld3/e;

    invoke-static {v2}, Lz1/q;->h(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ld3/e;

    .line 8
    instance-of v3, p1, Ljava/io/PrintWriter;

    if-eqz v3, :cond_1f

    check-cast p1, Ljava/io/PrintWriter;

    goto :goto_25

    :cond_1f
    new-instance v3, Ljava/io/PrintWriter;

    invoke-direct {v3, p1}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    move-object p1, v3

    .line 9
    :goto_25
    iput-object p1, v2, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 10
    iput-object v1, v2, Ld3/e;->a:Lc3/g;

    .line 11
    iget-object p1, p0, Lc3/c;->f:Ljava/lang/String;

    .line 12
    invoke-virtual {v2, p1}, Ld3/e;->a(Ljava/lang/String;)V

    .line 13
    invoke-virtual {p0}, Lc3/a;->values()Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_38
    :goto_38
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc3/l;

    .line 14
    iget-object v3, p0, Lc3/h;->g:Lc3/g;

    .line 15
    iget-boolean v3, v3, Lc3/g;->f:Z

    if-nez v3, :cond_50

    .line 16
    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v3

    if-eqz v3, :cond_38

    .line 17
    :cond_50
    invoke-interface {v1}, Lc3/l;->f()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lc3/f;->g(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    .line 18
    invoke-virtual {v2, v3}, Ld3/e;->a(Ljava/lang/String;)V

    .line 19
    invoke-interface {v1}, Lc3/l;->f()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ld3/e;->d(Ljava/lang/String;)V

    .line 20
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_9e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 21
    invoke-interface {v1, v4}, Lc3/e;->g(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    .line 22
    invoke-virtual {v2, v5}, Ld3/e;->a(Ljava/lang/String;)V

    .line 23
    invoke-interface {v1, v4}, Lc3/j;->b(Ljava/lang/Object;)I

    move-result v5

    const/4 v6, 0x0

    :goto_82
    if-ge v6, v5, :cond_6a

    .line 24
    iget-object v7, p0, Lc3/h;->g:Lc3/g;

    .line 25
    iget-boolean v7, v7, Lc3/g;->r:Z

    if-nez v7, :cond_92

    .line 26
    invoke-interface {v1, v4}, Lc3/j;->b(Ljava/lang/Object;)I

    move-result v7

    add-int/lit8 v7, v7, -0x1

    if-ne v6, v7, :cond_9b

    .line 27
    :cond_92
    invoke-interface {v1, v4, v6}, Lc3/j;->c(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v2, v4, v7}, Ld3/e;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_9b
    add-int/lit8 v6, v6, 0x1

    goto :goto_82

    .line 28
    :cond_9e
    invoke-virtual {v2}, Ld3/e;->b()V

    goto :goto_38

    .line 29
    :cond_a2
    iget-object p1, v2, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 30
    invoke-virtual {p1}, Ljava/io/PrintWriter;->flush()V

    .line 31
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    return-void
.end method
