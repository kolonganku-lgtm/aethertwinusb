###### Class b2.m (b2.m)
.class public Lb2/m;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lb2/n;


# direct methods
.method public constructor <init>(Lb2/n;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lb2/m;->a:Lb2/n;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .registers 3

    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 2
    iget-object p1, p0, Lb2/m;->a:Lb2/n;

    .line 3
    iget-boolean v0, p1, Lb2/n;->j:Z

    if-eqz v0, :cond_1f

    .line 4
    iget-object p1, p1, Lb2/n;->d:Landroid/animation/ObjectAnimator;

    const/4 v0, -0x1

    .line 5
    invoke-virtual {p1, v0}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 6
    iget-object p1, p0, Lb2/m;->a:Lb2/n;

    iget-object v0, p1, Lb2/n;->k:Lc1/a;

    iget-object p1, p1, Lj/b;->a:Ljava/lang/Object;

    check-cast p1, Lb2/i;

    invoke-virtual {v0, p1}, Lc1/a;->a(Landroid/graphics/drawable/Drawable;)V

    .line 7
    iget-object p1, p0, Lb2/m;->a:Lb2/n;

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p1, Lb2/n;->j:Z

    :cond_1f
    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .registers 5

    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationRepeat(Landroid/animation/Animator;)V

    .line 2
    iget-object p1, p0, Lb2/m;->a:Lb2/n;

    .line 3
    iget v0, p1, Lb2/n;->g:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    .line 4
    iget-object v2, p1, Lb2/n;->f:Lb2/c;

    .line 5
    iget-object v2, v2, Lb2/c;->c:[I

    array-length v2, v2

    rem-int/2addr v0, v2

    .line 6
    iput v0, p1, Lb2/n;->g:I

    .line 7
    iput-boolean v1, p1, Lb2/n;->h:Z

    return-void
.end method
