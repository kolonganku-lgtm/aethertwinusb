###### Class c3.d (c3.d)
.class public Lc3/d;
.super Lc3/b;
.source "SourceFile"

# interfaces
.implements Lc3/l;


# instance fields
.field public final f:Ljava/lang/String;

.field public final g:Lc3/c;


# direct methods
.method public constructor <init>(Lc3/c;Ljava/lang/String;)V
    .registers 5

    .line 1
    invoke-direct {p0}, Lc3/b;-><init>()V

    .line 2
    iput-object p1, p0, Lc3/d;->g:Lc3/c;

    .line 3
    iput-object p2, p0, Lc3/d;->f:Ljava/lang/String;

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v1, 0x5e

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 6
    invoke-static {p2}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p2, 0x5c

    .line 7
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 8
    check-cast p1, Lc3/h;

    .line 9
    iget-object v1, p1, Lc3/h;->g:Lc3/g;

    .line 10
    iget-char v1, v1, Lc3/g;->t:C

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v1, "[^"

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 14
    iget-object p1, p1, Lc3/h;->g:Lc3/g;

    .line 15
    iget-char p1, p1, Lc3/g;->t:C

    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p1, "]+$"

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    return-void
.end method


# virtual methods
.method public f()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lc3/d;->f:Ljava/lang/String;

    return-object v0
.end method
