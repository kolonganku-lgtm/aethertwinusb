###### Class f0.g (f0.g)
.class public Lf0/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh0/a<",
        "Lf0/j$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lf0/c;


# direct methods
.method public constructor <init>(Lf0/c;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lf0/g;->a:Lf0/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .registers 3

    .line 1
    check-cast p1, Lf0/j$a;

    .line 2
    iget-object v0, p0, Lf0/g;->a:Lf0/c;

    invoke-virtual {v0, p1}, Lf0/c;->a(Lf0/j$a;)V

    return-void
.end method
