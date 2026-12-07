###### Class f0.k (f0.k)
.class public Lf0/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:[Lf0/l;


# direct methods
.method public constructor <init>(I[Lf0/l;)V
    .registers 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lf0/k;->a:I

    .line 3
    iput-object p2, p0, Lf0/k;->b:[Lf0/l;

    return-void
.end method
