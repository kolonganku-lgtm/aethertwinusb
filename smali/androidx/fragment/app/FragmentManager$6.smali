###### Class androidx.fragment.app.FragmentManager$6 (androidx.fragment.app.FragmentManager$6)
.class Landroidx/fragment/app/FragmentManager$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/e;


# virtual methods
.method public g(Landroidx/lifecycle/g;Landroidx/lifecycle/d$b;)V
    .registers 4

    .line 1
    sget-object p1, Landroidx/lifecycle/d$b;->ON_START:Landroidx/lifecycle/d$b;

    const/4 v0, 0x0

    if-eq p2, p1, :cond_b

    .line 2
    sget-object p1, Landroidx/lifecycle/d$b;->ON_DESTROY:Landroidx/lifecycle/d$b;

    if-eq p2, p1, :cond_a

    return-void

    .line 3
    :cond_a
    throw v0

    .line 4
    :cond_b
    throw v0
.end method
