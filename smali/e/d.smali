###### Class e.d (e.d)
.class public Le/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb/b;


# instance fields
.field public final synthetic a:Le/e;


# direct methods
.method public constructor <init>(Le/e;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/d;->a:Le/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .registers 4

    .line 1
    iget-object p1, p0, Le/d;->a:Le/e;

    invoke-virtual {p1}, Le/e;->r()Le/g;

    move-result-object p1

    .line 2
    invoke-virtual {p1}, Le/g;->j()V

    .line 3
    iget-object v0, p0, Le/d;->a:Le/e;

    .line 4
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->g:Landroidx/savedstate/b;

    .line 5
    iget-object v0, v0, Landroidx/savedstate/b;->b:Landroidx/savedstate/a;

    const-string v1, "androidx:appcompat"

    .line 6
    invoke-virtual {v0, v1}, Landroidx/savedstate/a;->a(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Le/g;->m(Landroid/os/Bundle;)V

    return-void
.end method
