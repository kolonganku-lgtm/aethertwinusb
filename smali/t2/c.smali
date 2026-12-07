###### Class t2.c (t2.c)
.class public abstract Lt2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt2/c$a;
    }
.end annotation


# static fields
.field public static final a:Lt2/c;

.field public static final b:Lt2/c$a;


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    new-instance v0, Lt2/c$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lt2/c$a;-><init>(Lz1/q;)V

    sput-object v0, Lt2/c;->b:Lt2/c$a;

    .line 1
    sget-object v0, Lq2/b;->a:Lq2/a;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lt2/b;

    invoke-direct {v0}, Lt2/b;-><init>()V

    .line 3
    sput-object v0, Lt2/c;->a:Lt2/c;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class t2.c.a (t2.c$a)
.class public final Lt2/c$a;
.super Lt2/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt2/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Lz1/q;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Lt2/c;-><init>()V

    return-void
.end method


# virtual methods
.method public a()I
    .registers 3

    .line 1
    sget-object v0, Lt2/c;->a:Lt2/c;

    .line 2
    check-cast v0, Lt2/a;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    check-cast v0, Lt2/b;

    .line 4
    iget-object v0, v0, Lt2/b;->c:Lt2/b$a;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "implStorage.get()"

    invoke-static {v0, v1}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Random;

    .line 5
    invoke-virtual {v0}, Ljava/util/Random;->nextInt()I

    move-result v0

    return v0
.end method
