###### Class e3.s0 (e3.s0)
.class public Le3/s0;
.super Lx0/e;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Lc3/h;

.field public c:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Lx0/e;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Le3/s0;->c:Z

    .line 3
    iput-object p1, p0, Le3/s0;->a:Ljava/lang/String;

    .line 4
    invoke-virtual {p0}, Le3/s0;->g()V

    return-void
.end method

.method public static e(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    const/16 v0, 0x2f

    .line 1
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v0

    if-ltz v0, :cond_16

    .line 2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-ge v0, v1, :cond_16

    add-int/lit8 v0, v0, 0x1

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    :cond_16
    return-object p0
.end method

.method public static f(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    const/16 v0, 0x2f

    .line 1
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v0

    if-ltz v0, :cond_e

    const/4 v1, 0x0

    .line 2
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_e
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public a(Ljava/lang/String;F)F
    .registers 5

    .line 1
    invoke-static {p1}, Le3/s0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {p1}, Le3/s0;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v1, p0, Le3/s0;->b:Lc3/h;

    invoke-virtual {v1, v0, p1}, Lc3/c;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_11

    return p2

    .line 4
    :cond_11
    :try_start_11
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p1
    :try_end_15
    .catch Ljava/lang/NumberFormatException; {:try_start_11 .. :try_end_15} :catch_16

    return p1

    :catch_16
    return p2
.end method

.method public b(Ljava/lang/String;I)I
    .registers 5

    .line 1
    invoke-static {p1}, Le3/s0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {p1}, Le3/s0;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v1, p0, Le3/s0;->b:Lc3/h;

    invoke-virtual {v1, v0, p1}, Lc3/c;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_11

    return p2

    .line 4
    :cond_11
    :try_start_11
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1
    :try_end_15
    .catch Ljava/lang/NumberFormatException; {:try_start_11 .. :try_end_15} :catch_16

    return p1

    :catch_16
    return p2
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    .line 1
    invoke-static {p1}, Le3/s0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {p1}, Le3/s0;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v1, p0, Le3/s0;->b:Lc3/h;

    invoke-virtual {v1, v0, p1}, Lc3/c;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_11

    move-object p2, p1

    :cond_11
    return-object p2
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    .line 1
    invoke-static {p1}, Le3/s0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {p1}, Le3/s0;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_20

    .line 4
    iget-object p2, p0, Le3/s0;->b:Lc3/h;

    .line 5
    invoke-virtual {p2, v0}, Lc3/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc3/l;

    if-nez p2, :cond_19

    goto :goto_25

    .line 6
    :cond_19
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    goto :goto_25

    .line 7
    :cond_20
    iget-object v1, p0, Le3/s0;->b:Lc3/h;

    invoke-virtual {v1, v0, p1, p2}, Lc3/c;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    :goto_25
    invoke-virtual {p0}, Le3/s0;->h()V

    return-void
.end method

.method public g()V
    .registers 4

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Le3/s0;->c:Z

    .line 2
    new-instance v1, Lc3/h;

    invoke-direct {v1}, Lc3/h;-><init>()V

    iput-object v1, p0, Le3/s0;->b:Lc3/h;

    .line 3
    iget-object v1, v1, Lc3/h;->g:Lc3/g;

    .line 4
    iput-boolean v0, v1, Lc3/g;->g:Z

    const/4 v0, 0x1

    .line 5
    :try_start_f
    new-instance v1, Ljava/io/File;

    iget-object v2, p0, Le3/s0;->a:Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_2f

    .line 7
    iget-object v2, p0, Le3/s0;->b:Lc3/h;

    invoke-virtual {v2, v1}, Lc3/h;->n(Ljava/io/File;)V
    :try_end_21
    .catch Lc3/i; {:try_start_f .. :try_end_21} :catch_29
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_21} :catch_22

    goto :goto_2f

    :catch_22
    move-exception v1

    .line 8
    invoke-virtual {v1}, Ljava/io/IOException;->printStackTrace()V

    .line 9
    iput-boolean v0, p0, Le3/s0;->c:Z

    goto :goto_2f

    :catch_29
    move-exception v1

    .line 10
    invoke-virtual {v1}, Ljava/io/IOException;->printStackTrace()V

    .line 11
    iput-boolean v0, p0, Le3/s0;->c:Z

    :cond_2f
    :goto_2f
    return-void
.end method

.method public final h()V
    .registers 3

    .line 1
    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Le3/s0;->a:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2
    :try_start_7
    iget-object v1, p0, Le3/s0;->b:Lc3/h;

    invoke-virtual {v1, v0}, Lc3/h;->o(Ljava/io/File;)V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_c} :catch_d

    goto :goto_14

    :catch_d
    move-exception v0

    .line 3
    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Le3/s0;->c:Z

    :goto_14
    return-void
.end method
