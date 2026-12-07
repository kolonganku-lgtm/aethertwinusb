###### Class f0.f (f0.f)
.class public Lf0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lf0/j$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lf0/e;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lf0/e;I)V
    .registers 5

    .line 1
    iput-object p1, p0, Lf0/f;->a:Ljava/lang/String;

    iput-object p2, p0, Lf0/f;->b:Landroid/content/Context;

    iput-object p3, p0, Lf0/f;->c:Lf0/e;

    iput p4, p0, Lf0/f;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public call()Ljava/lang/Object;
    .registers 5

    .line 1
    iget-object v0, p0, Lf0/f;->a:Ljava/lang/String;

    iget-object v1, p0, Lf0/f;->b:Landroid/content/Context;

    iget-object v2, p0, Lf0/f;->c:Lf0/e;

    iget v3, p0, Lf0/f;->d:I

    invoke-static {v0, v1, v2, v3}, Lf0/j;->a(Ljava/lang/String;Landroid/content/Context;Lf0/e;I)Lf0/j$a;

    move-result-object v0

    return-object v0
.end method
