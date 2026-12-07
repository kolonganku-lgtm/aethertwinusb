###### Class d3.e (d3.e)
.class public Ld3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/c;


# instance fields
.field public a:Lc3/g;

.field public b:Z

.field public c:Ljava/io/PrintWriter;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lc3/g;->z:Lc3/g;

    .line 3
    iput-object v0, p0, Ld3/e;->a:Lc3/g;

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Ld3/e;->b:Z

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .registers 8

    .line 1
    iget-object v0, p0, Ld3/e;->a:Lc3/g;

    .line 2
    iget-boolean v1, v0, Lc3/g;->d:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_4a

    .line 3
    iget-boolean v1, p0, Ld3/e;->b:Z

    if-eqz v1, :cond_f

    .line 4
    iget-boolean v0, v0, Lc3/g;->m:Z

    if-eqz v0, :cond_4a

    :cond_f
    if-eqz p1, :cond_4a

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_4a

    .line 6
    iget-object v0, p0, Ld3/e;->a:Lc3/g;

    .line 7
    iget-object v0, v0, Lc3/g;->o:Ljava/lang/String;

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v0, p1

    move v1, v2

    :goto_21
    if-ge v1, v0, :cond_3d

    aget-object v3, p1, v1

    .line 9
    iget-object v4, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    const/16 v5, 0x23

    .line 10
    invoke-virtual {v4, v5}, Ljava/io/PrintWriter;->print(C)V

    .line 11
    iget-object v4, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 12
    invoke-virtual {v4, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 13
    iget-object v3, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 14
    iget-object v4, p0, Ld3/e;->a:Lc3/g;

    .line 15
    iget-object v4, v4, Lc3/g;->o:Ljava/lang/String;

    .line 16
    invoke-virtual {v3, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_21

    .line 17
    :cond_3d
    iget-boolean p1, p0, Ld3/e;->b:Z

    if-eqz p1, :cond_4a

    .line 18
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 19
    iget-object v0, p0, Ld3/e;->a:Lc3/g;

    .line 20
    iget-object v0, v0, Lc3/g;->o:Ljava/lang/String;

    .line 21
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 22
    :cond_4a
    iput-boolean v2, p0, Ld3/e;->b:Z

    return-void
.end method

.method public b()V
    .registers 3

    .line 1
    iget-object v0, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 2
    iget-object v1, p0, Ld3/e;->a:Lc3/g;

    .line 3
    iget-object v1, v1, Lc3/g;->o:Ljava/lang/String;

    .line 4
    invoke-virtual {v0, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    return-void
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;)V
    .registers 6

    .line 1
    iget-object v0, p0, Ld3/e;->a:Lc3/g;

    .line 2
    iget-boolean v1, v0, Lc3/g;->u:Z

    const/16 v2, 0x3d

    if-eqz v1, :cond_4b

    .line 3
    iget-boolean v1, v0, Lc3/g;->e:Z

    if-nez v1, :cond_e

    if-eqz p2, :cond_22

    .line 4
    :cond_e
    iget-object v1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 5
    iget-boolean v0, v0, Lc3/g;->g:Z

    if-eqz v0, :cond_1a

    .line 6
    sget-object v0, Ld3/b;->b:Ld3/b;

    .line 7
    invoke-virtual {v0, p1}, Ld3/b;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    :cond_1a
    invoke-virtual {v1, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 9
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 10
    invoke-virtual {p1, v2}, Ljava/io/PrintWriter;->print(C)V

    :cond_22
    if-eqz p2, :cond_3b

    .line 11
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 12
    iget-object v0, p0, Ld3/e;->a:Lc3/g;

    .line 13
    iget-boolean v1, v0, Lc3/g;->g:Z

    if-eqz v1, :cond_37

    .line 14
    iget-boolean v0, v0, Lc3/g;->h:Z

    if-nez v0, :cond_37

    .line 15
    sget-object v0, Ld3/b;->b:Ld3/b;

    .line 16
    invoke-virtual {v0, p2}, Ld3/b;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_38

    :cond_37
    move-object v0, p2

    .line 17
    :goto_38
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 18
    :cond_3b
    iget-object p1, p0, Ld3/e;->a:Lc3/g;

    .line 19
    iget-boolean v0, p1, Lc3/g;->e:Z

    if-nez v0, :cond_43

    if-eqz p2, :cond_93

    .line 20
    :cond_43
    iget-object p2, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 21
    iget-object p1, p1, Lc3/g;->o:Ljava/lang/String;

    .line 22
    invoke-virtual {p2, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    goto :goto_93

    :cond_4b
    if-nez p2, :cond_53

    .line 23
    iget-boolean v1, v0, Lc3/g;->e:Z

    if-eqz v1, :cond_53

    const-string p2, ""

    :cond_53
    if-eqz p2, :cond_93

    .line 24
    iget-object v1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 25
    iget-boolean v0, v0, Lc3/g;->g:Z

    if-eqz v0, :cond_61

    .line 26
    sget-object v0, Ld3/b;->b:Ld3/b;

    .line 27
    invoke-virtual {v0, p1}, Ld3/b;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 28
    :cond_61
    invoke-virtual {v1, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 29
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    const/16 v0, 0x20

    .line 30
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->print(C)V

    .line 31
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 32
    invoke-virtual {p1, v2}, Ljava/io/PrintWriter;->print(C)V

    .line 33
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 34
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->print(C)V

    .line 35
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 36
    iget-object v0, p0, Ld3/e;->a:Lc3/g;

    .line 37
    iget-boolean v1, v0, Lc3/g;->g:Z

    if-eqz v1, :cond_87

    .line 38
    iget-boolean v0, v0, Lc3/g;->h:Z

    if-nez v0, :cond_87

    .line 39
    sget-object v0, Ld3/b;->b:Ld3/b;

    .line 40
    invoke-virtual {v0, p2}, Ld3/b;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 41
    :cond_87
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 42
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 43
    iget-object p2, p0, Ld3/e;->a:Lc3/g;

    .line 44
    iget-object p2, p2, Lc3/g;->o:Ljava/lang/String;

    .line 45
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    :cond_93
    :goto_93
    const/4 p1, 0x0

    .line 46
    iput-boolean p1, p0, Ld3/e;->b:Z

    return-void
.end method

.method public d(Ljava/lang/String;)V
    .registers 4

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Ld3/e;->b:Z

    .line 2
    iget-object v0, p0, Ld3/e;->a:Lc3/g;

    .line 3
    iget-boolean v1, v0, Lc3/g;->k:Z

    if-eqz v1, :cond_11

    .line 4
    iget-object v0, v0, Lc3/g;->l:Ljava/lang/String;

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_39

    .line 6
    :cond_11
    iget-object v0, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    const/16 v1, 0x5b

    .line 7
    invoke-virtual {v0, v1}, Ljava/io/PrintWriter;->print(C)V

    .line 8
    iget-object v0, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 9
    iget-object v1, p0, Ld3/e;->a:Lc3/g;

    .line 10
    iget-boolean v1, v1, Lc3/g;->g:Z

    if-eqz v1, :cond_26

    .line 11
    sget-object v1, Ld3/b;->b:Ld3/b;

    .line 12
    invoke-virtual {v1, p1}, Ld3/b;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 13
    :cond_26
    invoke-virtual {v0, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 14
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    const/16 v0, 0x5d

    .line 15
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->print(C)V

    .line 16
    iget-object p1, p0, Ld3/e;->c:Ljava/io/PrintWriter;

    .line 17
    iget-object v0, p0, Ld3/e;->a:Lc3/g;

    .line 18
    iget-object v0, v0, Lc3/g;->o:Ljava/lang/String;

    .line 19
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    :cond_39
    return-void
.end method
