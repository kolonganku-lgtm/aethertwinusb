###### Class c3.g (c3.g)
.class public Lc3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;
.implements Ljava/io/Serializable;


# static fields
.field public static final x:Ljava/lang/String;

.field public static final y:Ljava/nio/charset/Charset;

.field public static final z:Lc3/g;


# instance fields
.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:Ljava/nio/charset/Charset;

.field public k:Z

.field public l:Ljava/lang/String;

.field public m:Z

.field public n:Z

.field public o:Ljava/lang/String;

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:C

.field public u:Z

.field public v:Z

.field public w:Z


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    const-string v0, "line.separator"

    const-string v1, "\n"

    .line 1
    invoke-static {v0, v1}, Lc3/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lc3/g;->x:Ljava/lang/String;

    const-string v0, "UTF-8"

    .line 2
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Lc3/g;->y:Ljava/nio/charset/Charset;

    .line 3
    new-instance v0, Lc3/g;

    invoke-direct {v0}, Lc3/g;-><init>()V

    sput-object v0, Lc3/g;->z:Lc3/g;

    return-void
.end method

.method public constructor <init>()V
    .registers 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    const-string v1, "emptyOption"

    .line 2
    invoke-virtual {p0, v1, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lc3/g;->e:Z

    const-string v1, "emptySection"

    .line 3
    invoke-virtual {p0, v1, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lc3/g;->f:Z

    const-string v1, "globalSection"

    .line 4
    invoke-virtual {p0, v1, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lc3/g;->k:Z

    const-string v1, "org.ini4j.config.globalSectionName"

    const-string v2, "?"

    .line 5
    invoke-static {v1, v2}, Lc3/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 6
    iput-object v1, p0, Lc3/g;->l:Ljava/lang/String;

    const-string v1, "include"

    .line 7
    invoke-virtual {p0, v1, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lc3/g;->n:Z

    const-string v1, "lowerCaseOption"

    .line 8
    invoke-virtual {p0, v1, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lc3/g;->p:Z

    const-string v1, "lowerCaseSection"

    .line 9
    invoke-virtual {p0, v1, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lc3/g;->q:Z

    const/4 v1, 0x1

    const-string v2, "multiOption"

    .line 10
    invoke-virtual {p0, v2, v1}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, p0, Lc3/g;->r:Z

    const-string v2, "multiSection"

    .line 11
    invoke-virtual {p0, v2, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, p0, Lc3/g;->s:Z

    const-string v2, "strictOperator"

    .line 12
    invoke-virtual {p0, v2, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, p0, Lc3/g;->u:Z

    const-string v2, "unnamedSection"

    .line 13
    invoke-virtual {p0, v2, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, p0, Lc3/g;->w:Z

    const-string v2, "escape"

    .line 14
    invoke-virtual {p0, v2, v1}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, p0, Lc3/g;->g:Z

    const-string v2, "escapeKey"

    .line 15
    invoke-virtual {p0, v2, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, p0, Lc3/g;->h:Z

    const-string v2, "escapeNewline"

    .line 16
    invoke-virtual {p0, v2, v1}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, p0, Lc3/g;->i:Z

    const/16 v2, 0x2f

    const-string v3, "org.ini4j.config.pathSeparator"

    .line 17
    invoke-static {v3}, Lc3/g;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_82

    goto :goto_86

    .line 18
    :cond_82
    invoke-virtual {v3, v0}, Ljava/lang/String;->charAt(I)C

    move-result v2

    .line 19
    :goto_86
    iput-char v2, p0, Lc3/g;->t:C

    const-string v2, "tree"

    .line 20
    invoke-virtual {p0, v2, v1}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, p0, Lc3/g;->v:Z

    const-string v2, "propertyFirstUpper"

    .line 21
    invoke-virtual {p0, v2, v0}, Lc3/g;->a(Ljava/lang/String;Z)Z

    .line 22
    sget-object v0, Lc3/g;->x:Ljava/lang/String;

    const-string v2, "org.ini4j.config.lineSeparator"

    .line 23
    invoke-static {v2, v0}, Lc3/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 24
    iput-object v0, p0, Lc3/g;->o:Ljava/lang/String;

    .line 25
    sget-object v0, Lc3/g;->y:Ljava/nio/charset/Charset;

    const-string v2, "org.ini4j.config.fileEncoding"

    .line 26
    invoke-static {v2}, Lc3/g;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_aa

    goto :goto_ae

    .line 27
    :cond_aa
    invoke-static {v2}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    .line 28
    :goto_ae
    iput-object v0, p0, Lc3/g;->j:Ljava/nio/charset/Charset;

    const-string v0, "comment"

    .line 29
    invoke-virtual {p0, v0, v1}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lc3/g;->d:Z

    const-string v0, "headerComment"

    .line 30
    invoke-virtual {p0, v0, v1}, Lc3/g;->a(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lc3/g;->m:Z

    return-void
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, v0}, Lc3/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 1
    :try_start_0
    invoke-static {p0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_4} :catch_5

    goto :goto_6

    :catch_5
    const/4 p0, 0x0

    :goto_6
    if-nez p0, :cond_9

    goto :goto_a

    :cond_9
    move-object p1, p0

    :goto_a
    return-object p1
.end method


# virtual methods
.method public final a(Ljava/lang/String;Z)Z
    .registers 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "org.ini4j.config."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lc3/g;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_18

    goto :goto_1c

    .line 2
    :cond_18
    invoke-static {p1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p2

    :goto_1c
    return p2
.end method

.method public clone()Ljava/lang/Object;
    .registers 3

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc3/g;
    :try_end_6
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_6} :catch_7

    return-object v0

    :catch_7
    move-exception v0

    .line 2
    new-instance v1, Ljava/lang/AssertionError;

    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v1
.end method
