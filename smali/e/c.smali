###### Class e.c (e.c)
.class public Le/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/savedstate/a$b;


# instance fields
.field public final synthetic a:Le/e;


# direct methods
.method public constructor <init>(Le/e;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/c;->a:Le/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Landroid/os/Bundle;
    .registers 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 2
    iget-object v1, p0, Le/c;->a:Le/e;

    invoke-virtual {v1}, Le/e;->r()Le/g;

    move-result-object v1

    invoke-virtual {v1, v0}, Le/g;->q(Landroid/os/Bundle;)V

    return-object v0
.end method
