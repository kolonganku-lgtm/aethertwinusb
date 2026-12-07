###### Class b3.f (b3.f)
.class public final Lb3/f;
.super Lb3/l;
.source "SourceFile"


# static fields
.field public static final a:Lb3/f;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Lb3/f;

    invoke-direct {v0}, Lb3/f;-><init>()V

    sput-object v0, Lb3/f;->a:Lb3/f;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Lb3/l;-><init>()V

    return-void
.end method
