###### Class b2.f (b2.f)
.class public Lb2/f;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lb2/g;


# direct methods
.method public constructor <init>(Lb2/g;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lb2/f;->a:Lb2/g;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .registers 4

    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 2
    iget-object p1, p0, Lb2/f;->a:Lb2/g;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0}, Lb2/g;->a(Lb2/g;ZZ)Z

    .line 3
    iget-object p1, p0, Lb2/f;->a:Lb2/g;

    .line 4
    iget-object v0, p1, Lb2/g;->i:Ljava/util/List;

    if-eqz v0, :cond_27

    iget-boolean v1, p1, Lb2/g;->j:Z

    if-nez v1, :cond_27

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_27

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc1/a;

    .line 6
    invoke-virtual {v1, p1}, Lc1/a;->a(Landroid/graphics/drawable/Drawable;)V

    goto :goto_17

    :cond_27
    return-void
.end method
