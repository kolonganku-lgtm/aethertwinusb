###### Class y2.r (y2.r)
.class public final Ly2/r;
.super Ly2/d;
.source "SourceFile"


# static fields
.field public static final e:Ly2/r;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Ly2/r;

    invoke-direct {v0}, Ly2/r;-><init>()V

    sput-object v0, Ly2/r;->e:Ly2/r;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ly2/d;-><init>()V

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .registers 2

    const-string v0, "Dispatchers.Unconfined"

    return-object v0
.end method
