###### Class y2.m (y2.m)
.class public final Ly2/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Le/o;

.field public static final b:Le/o;


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Le/o;

    const-string v1, "REMOVED_TASK"

    invoke-direct {v0, v1}, Le/o;-><init>(Ljava/lang/String;)V

    sput-object v0, Ly2/m;->a:Le/o;

    .line 2
    new-instance v0, Le/o;

    const-string v1, "CLOSED_EMPTY"

    invoke-direct {v0, v1}, Le/o;-><init>(Ljava/lang/String;)V

    sput-object v0, Ly2/m;->b:Le/o;

    return-void
.end method
