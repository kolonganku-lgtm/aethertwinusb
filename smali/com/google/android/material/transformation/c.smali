###### Class com.google.android.material.transformation.c (com.google.android.material.transformation.c)
.class public Lcom/google/android/material/transformation/c;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic a:Ls1/d;


# direct methods
.method public constructor <init>(Lcom/google/android/material/transformation/FabTransformationBehavior;Ls1/d;)V
    .registers 3

    .line 1
    iput-object p2, p0, Lcom/google/android/material/transformation/c;->a:Ls1/d;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lcom/google/android/material/transformation/c;->a:Ls1/d;

    invoke-interface {p1}, Ls1/d;->getRevealInfo()Ls1/d$e;

    move-result-object p1

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 2
    iput v0, p1, Ls1/d$e;->c:F

    .line 3
    iget-object v0, p0, Lcom/google/android/material/transformation/c;->a:Ls1/d;

    invoke-interface {v0, p1}, Ls1/d;->setRevealInfo(Ls1/d$e;)V

    return-void
.end method
