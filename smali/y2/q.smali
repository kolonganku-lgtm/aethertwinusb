###### Class y2.q (y2.q)
.class public final Ly2/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ly2/j;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Ly2/q;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Ly2/q;->a:Ljava/lang/ThreadLocal;

    return-void
.end method
