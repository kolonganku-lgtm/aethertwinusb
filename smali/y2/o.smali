###### Class y2.o (y2.o)
.class public abstract Ly2/o;
.super Ly2/d;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# direct methods
.method static constructor <clinit>()V
    .registers 3

    .line 1
    sget-object v0, Ly2/d;->d:Ly2/d$a;

    .line 2
    sget-object v1, Ly2/n;->d:Ly2/n;

    const-string v2, "baseKey"

    .line 3
    invoke-static {v0, v2}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "safeCast"

    invoke-static {v1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ly2/d;-><init>()V

    return-void
.end method
