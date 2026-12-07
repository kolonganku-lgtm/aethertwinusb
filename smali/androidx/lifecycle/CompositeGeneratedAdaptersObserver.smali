###### Class androidx.lifecycle.CompositeGeneratedAdaptersObserver (androidx.lifecycle.CompositeGeneratedAdaptersObserver)
.class Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/e;


# instance fields
.field public final a:[Landroidx/lifecycle/c;


# direct methods
.method public constructor <init>([Landroidx/lifecycle/c;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;->a:[Landroidx/lifecycle/c;

    return-void
.end method


# virtual methods
.method public g(Landroidx/lifecycle/g;Landroidx/lifecycle/d$b;)V
    .registers 10

    .line 1
    new-instance v0, Le/o;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Le/o;-><init>(I)V

    .line 2
    iget-object v2, p0, Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;->a:[Landroidx/lifecycle/c;

    array-length v3, v2

    const/4 v4, 0x0

    move v5, v4

    :goto_b
    if-ge v5, v3, :cond_15

    aget-object v6, v2, v5

    .line 3
    invoke-interface {v6, p1, p2, v4, v0}, Landroidx/lifecycle/c;->a(Landroidx/lifecycle/g;Landroidx/lifecycle/d$b;ZLe/o;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_b

    .line 4
    :cond_15
    iget-object v2, p0, Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;->a:[Landroidx/lifecycle/c;

    array-length v3, v2

    :goto_18
    if-ge v4, v3, :cond_22

    aget-object v5, v2, v4

    .line 5
    invoke-interface {v5, p1, p2, v1, v0}, Landroidx/lifecycle/c;->a(Landroidx/lifecycle/g;Landroidx/lifecycle/d$b;ZLe/o;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_18

    :cond_22
    return-void
.end method
