###### Class p2.b (p2.b)
.class public abstract Lp2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp2/f$b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B::",
        "Lp2/f$a;",
        "E::TB;>",
        "Ljava/lang/Object;",
        "Lp2/f$b<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final a:Lp2/f$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/f$b<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:Lr2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr2/a<",
            "Lp2/f$a;",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lp2/f$b;Lr2/a;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/f$b<",
            "TB;>;",
            "Lr2/a<",
            "-",
            "Lp2/f$a;",
            "+TE;>;)V"
        }
    .end annotation

    const-string v0, "baseKey"

    invoke-static {p1, v0}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lp2/b;->b:Lr2/a;

    .line 2
    instance-of p2, p1, Lp2/b;

    if-eqz p2, :cond_12

    check-cast p1, Lp2/b;

    iget-object p1, p1, Lp2/b;->a:Lp2/f$b;

    :cond_12
    iput-object p1, p0, Lp2/b;->a:Lp2/f$b;

    return-void
.end method
