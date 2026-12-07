###### Class r0.a (r0.a)
.class public Lr0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr0/a$c;,
        Lr0/a$d;,
        Lr0/a$a;,
        Lr0/a$b;
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Lr0/a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lo/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo/h<",
            "Lr0/a$b;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lr0/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lr0/a$a;

.field public d:Lr0/a$c;

.field public e:J

.field public f:Z


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Lr0/a;->g:Ljava/lang/ThreadLocal;

    return-void
.end method

.method public constructor <init>()V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lo/h;

    invoke-direct {v0}, Lo/h;-><init>()V

    iput-object v0, p0, Lr0/a;->a:Lo/h;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lr0/a;->b:Ljava/util/ArrayList;

    .line 4
    new-instance v0, Lr0/a$a;

    invoke-direct {v0, p0}, Lr0/a$a;-><init>(Lr0/a;)V

    iput-object v0, p0, Lr0/a;->c:Lr0/a$a;

    const-wide/16 v0, 0x0

    .line 5
    iput-wide v0, p0, Lr0/a;->e:J

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lr0/a;->f:Z

    return-void
.end method

.method public static a()Lr0/a;
    .registers 2

    .line 1
    sget-object v0, Lr0/a;->g:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_10

    .line 2
    new-instance v1, Lr0/a;

    invoke-direct {v1}, Lr0/a;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 3
    :cond_10
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr0/a;

    return-object v0
.end method

###### Class r0.a.C0074a (r0.a$a)
.class public Lr0/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lr0/a;


# direct methods
.method public constructor <init>(Lr0/a;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lr0/a$a;->a:Lr0/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .registers 11

    .line 1
    iget-object v0, p0, Lr0/a$a;->a:Lr0/a;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, Lr0/a;->e:J

    .line 2
    iget-object v0, p0, Lr0/a$a;->a:Lr0/a;

    iget-wide v1, v0, Lr0/a;->e:J

    .line 3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    const/4 v5, 0x0

    move v6, v5

    .line 4
    :goto_12
    iget-object v7, v0, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-ge v6, v7, :cond_49

    .line 5
    iget-object v7, v0, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lr0/a$b;

    if-nez v7, :cond_25

    goto :goto_46

    .line 6
    :cond_25
    iget-object v8, v0, Lr0/a;->a:Lo/h;

    const/4 v9, 0x0

    .line 7
    invoke-virtual {v8, v7, v9}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    .line 8
    check-cast v8, Ljava/lang/Long;

    if-nez v8, :cond_31

    goto :goto_3e

    .line 9
    :cond_31
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    cmp-long v8, v8, v3

    if-gez v8, :cond_40

    .line 10
    iget-object v8, v0, Lr0/a;->a:Lo/h;

    invoke-virtual {v8, v7}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3e
    const/4 v8, 0x1

    goto :goto_41

    :cond_40
    move v8, v5

    :goto_41
    if-eqz v8, :cond_46

    .line 11
    invoke-interface {v7, v1, v2}, Lr0/a$b;->a(J)Z

    :cond_46
    :goto_46
    add-int/lit8 v6, v6, 0x1

    goto :goto_12

    .line 12
    :cond_49
    iget-boolean v1, v0, Lr0/a;->f:Z

    if-eqz v1, :cond_67

    .line 13
    iget-object v1, v0, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :cond_53
    :goto_53
    add-int/lit8 v1, v1, -0x1

    if-ltz v1, :cond_65

    .line 14
    iget-object v2, v0, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_53

    .line 15
    iget-object v2, v0, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_53

    .line 16
    :cond_65
    iput-boolean v5, v0, Lr0/a;->f:Z

    .line 17
    :cond_67
    iget-object v0, p0, Lr0/a$a;->a:Lr0/a;

    iget-object v0, v0, Lr0/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_8b

    .line 18
    iget-object v0, p0, Lr0/a$a;->a:Lr0/a;

    .line 19
    iget-object v1, v0, Lr0/a;->d:Lr0/a$c;

    if-nez v1, :cond_80

    .line 20
    new-instance v1, Lr0/a$d;

    iget-object v2, v0, Lr0/a;->c:Lr0/a$a;

    invoke-direct {v1, v2}, Lr0/a$d;-><init>(Lr0/a$a;)V

    iput-object v1, v0, Lr0/a;->d:Lr0/a$c;

    .line 21
    :cond_80
    iget-object v0, v0, Lr0/a;->d:Lr0/a$c;

    .line 22
    check-cast v0, Lr0/a$d;

    .line 23
    iget-object v1, v0, Lr0/a$d;->b:Landroid/view/Choreographer;

    iget-object v0, v0, Lr0/a$d;->c:Landroid/view/Choreographer$FrameCallback;

    invoke-virtual {v1, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    :cond_8b
    return-void
.end method

###### Class r0.a.b (r0.a$b)
.class public interface abstract Lr0/a$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation


# virtual methods
.method public abstract a(J)Z
.end method

###### Class r0.a.c (r0.a$c)
.class public abstract Lr0/a$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation


# instance fields
.field public final a:Lr0/a$a;


# direct methods
.method public constructor <init>(Lr0/a$a;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lr0/a$c;->a:Lr0/a$a;

    return-void
.end method

###### Class r0.a.d (r0.a$d)
.class public Lr0/a$d;
.super Lr0/a$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final b:Landroid/view/Choreographer;

.field public final c:Landroid/view/Choreographer$FrameCallback;


# direct methods
.method public constructor <init>(Lr0/a$a;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Lr0/a$c;-><init>(Lr0/a$a;)V

    .line 2
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object p1

    iput-object p1, p0, Lr0/a$d;->b:Landroid/view/Choreographer;

    .line 3
    new-instance p1, Lr0/a$d$a;

    invoke-direct {p1, p0}, Lr0/a$d$a;-><init>(Lr0/a$d;)V

    iput-object p1, p0, Lr0/a$d;->c:Landroid/view/Choreographer$FrameCallback;

    return-void
.end method

###### Class r0.a.d.ChoreographerFrameCallbackC0075a (r0.a$d$a)
.class public Lr0/a$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr0/a$d;-><init>(Lr0/a$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr0/a$d;


# direct methods
.method public constructor <init>(Lr0/a$d;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lr0/a$d$a;->a:Lr0/a$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public doFrame(J)V
    .registers 3

    .line 1
    iget-object p1, p0, Lr0/a$d$a;->a:Lr0/a$d;

    iget-object p1, p1, Lr0/a$c;->a:Lr0/a$a;

    invoke-virtual {p1}, Lr0/a$a;->a()V

    return-void
.end method
