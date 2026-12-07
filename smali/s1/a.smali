###### Class s1.a (s1.a)
.class public final Ls1/a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic a:Ls1/d;


# direct methods
.method public constructor <init>(Ls1/d;)V
    .registers 2

    .line 1
    iput-object p1, p0, Ls1/a;->a:Ls1/d;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .registers 2

    .line 1
    iget-object p1, p0, Ls1/a;->a:Ls1/d;

    invoke-interface {p1}, Ls1/d;->a()V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .registers 2

    .line 1
    iget-object p1, p0, Ls1/a;->a:Ls1/d;

    invoke-interface {p1}, Ls1/d;->b()V

    return-void
.end method
