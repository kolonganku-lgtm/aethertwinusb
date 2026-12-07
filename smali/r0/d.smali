###### Class r0.d (r0.d)
.class public final Lr0/d;
.super Lr0/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lr0/b<",
        "Lr0/d;",
        ">;"
    }
.end annotation


# instance fields
.field public r:Lr0/e;

.field public s:F


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lr0/c;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(TK;",
            "Lr0/c<",
            "TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lr0/b;-><init>(Ljava/lang/Object;Lr0/c;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lr0/d;->r:Lr0/e;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    iput p1, p0, Lr0/d;->s:F

    return-void
.end method
