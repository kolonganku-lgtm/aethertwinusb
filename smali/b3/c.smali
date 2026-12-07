###### Class b3.c (b3.c)
.class public Lb3/c;
.super Ly2/o;
.source "SourceFile"


# instance fields
.field public e:Lb3/a;

.field public final f:I

.field public final g:I

.field public final h:J

.field public final i:Ljava/lang/String;


# direct methods
.method public constructor <init>(IILjava/lang/String;I)V
    .registers 11

    and-int/lit8 p3, p4, 0x1

    if-eqz p3, :cond_6

    .line 1
    sget p1, Lb3/k;->b:I

    :cond_6
    move v1, p1

    and-int/lit8 p1, p4, 0x2

    if-eqz p1, :cond_d

    .line 2
    sget p2, Lb3/k;->c:I

    :cond_d
    move v2, p2

    and-int/lit8 p1, p4, 0x4

    if-eqz p1, :cond_15

    const-string p1, "DefaultDispatcher"

    goto :goto_16

    :cond_15
    const/4 p1, 0x0

    :goto_16
    move-object v5, p1

    .line 3
    sget-wide v3, Lb3/k;->d:J

    .line 4
    invoke-direct {p0}, Ly2/o;-><init>()V

    iput v1, p0, Lb3/c;->f:I

    iput v2, p0, Lb3/c;->g:I

    iput-wide v3, p0, Lb3/c;->h:J

    iput-object v5, p0, Lb3/c;->i:Ljava/lang/String;

    .line 5
    new-instance p1, Lb3/a;

    move-object v0, p1

    invoke-direct/range {v0 .. v5}, Lb3/a;-><init>(IIJLjava/lang/String;)V

    .line 6
    iput-object p1, p0, Lb3/c;->e:Lb3/a;

    return-void
.end method
