###### Class e3.l0 (e3.l0)
.class public Le3/l0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .registers 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Le3/l0;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Le3/l0;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Le3/l0;->c:Ljava/lang/String;

    .line 5
    iput p4, p0, Le3/l0;->e:I

    .line 6
    iput-object p5, p0, Le3/l0;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Ljava/nio/file/Path;
    .registers 2

    .line 1
    iget v0, p0, Le3/l0;->e:I

    if-eqz v0, :cond_9

    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->getPnachPath(I)Ljava/nio/file/Path;

    move-result-object v0

    goto :goto_a

    :cond_9
    const/4 v0, 0x0

    :goto_a
    return-object v0
.end method

.method public b()Z
    .registers 2

    .line 1
    iget v0, p0, Le3/l0;->e:I

    if-eqz v0, :cond_a

    iget-object v0, p0, Le3/l0;->b:Ljava/lang/String;

    if-eqz v0, :cond_a

    const/4 v0, 0x1

    goto :goto_b

    :cond_a
    const/4 v0, 0x0

    :goto_b
    return v0
.end method
