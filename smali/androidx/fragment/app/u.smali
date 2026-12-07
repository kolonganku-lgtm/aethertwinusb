###### Class androidx.fragment.app.u (androidx.fragment.app.u)
.class public Landroidx/fragment/app/u;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/u$b;,
        Landroidx/fragment/app/u$a;
    }
.end annotation


# direct methods
.method public static a(Landroid/content/Context;Landroidx/fragment/app/n;ZZ)Landroidx/fragment/app/u$a;
    .registers 9

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/n;->K:Landroidx/fragment/app/n$b;

    const/4 v1, 0x0

    if-nez v0, :cond_7

    move v0, v1

    goto :goto_9

    .line 2
    :cond_7
    iget v0, v0, Landroidx/fragment/app/n$b;->h:I

    :goto_9
    if-eqz p3, :cond_17

    if-eqz p2, :cond_12

    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/n;->w()I

    move-result p3

    goto :goto_22

    .line 4
    :cond_12
    invoke-virtual {p1}, Landroidx/fragment/app/n;->x()I

    move-result p3

    goto :goto_22

    :cond_17
    if-eqz p2, :cond_1e

    .line 5
    invoke-virtual {p1}, Landroidx/fragment/app/n;->n()I

    move-result p3

    goto :goto_22

    .line 6
    :cond_1e
    invoke-virtual {p1}, Landroidx/fragment/app/n;->q()I

    move-result p3

    .line 7
    :goto_22
    invoke-virtual {p1, v1, v1, v1, v1}, Landroidx/fragment/app/n;->i0(IIII)V

    .line 8
    iget-object v2, p1, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    const/4 v3, 0x0

    if-eqz v2, :cond_38

    const v4, 0x7f090250

    .line 9
    invoke-virtual {v2, v4}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_38

    .line 10
    iget-object v2, p1, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    invoke-virtual {v2, v4, v3}, Landroid/view/ViewGroup;->setTag(ILjava/lang/Object;)V

    .line 11
    :cond_38
    iget-object p1, p1, Landroidx/fragment/app/n;->G:Landroid/view/ViewGroup;

    if-eqz p1, :cond_43

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getLayoutTransition()Landroid/animation/LayoutTransition;

    move-result-object p1

    if-eqz p1, :cond_43

    return-object v3

    :cond_43
    if-nez p3, :cond_73

    if-eqz v0, :cond_73

    const/16 p1, 0x1001

    if-eq v0, p1, :cond_69

    const/16 p1, 0x1003

    if-eq v0, p1, :cond_5f

    const/16 p1, 0x2002

    if-eq v0, p1, :cond_55

    const/4 p1, -0x1

    goto :goto_72

    :cond_55
    if-eqz p2, :cond_5b

    const p1, 0x7f020003

    goto :goto_72

    :cond_5b
    const p1, 0x7f020004

    goto :goto_72

    :cond_5f
    if-eqz p2, :cond_65

    const p1, 0x7f020005

    goto :goto_72

    :cond_65
    const p1, 0x7f020006

    goto :goto_72

    :cond_69
    if-eqz p2, :cond_6f

    const p1, 0x7f020007

    goto :goto_72

    :cond_6f
    const p1, 0x7f020008

    :goto_72
    move p3, p1

    :cond_73
    if-eqz p3, :cond_b3

    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    move-result-object p1

    const-string p2, "anim"

    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_95

    .line 14
    :try_start_85
    invoke-static {p0, p3}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object p2

    if-eqz p2, :cond_91

    .line 15
    new-instance v0, Landroidx/fragment/app/u$a;

    invoke-direct {v0, p2}, Landroidx/fragment/app/u$a;-><init>(Landroid/view/animation/Animation;)V
    :try_end_90
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_85 .. :try_end_90} :catch_93
    .catch Ljava/lang/RuntimeException; {:try_start_85 .. :try_end_90} :catch_95

    return-object v0

    :cond_91
    const/4 v1, 0x1

    goto :goto_95

    :catch_93
    move-exception p0

    .line 16
    throw p0

    :catch_95
    :cond_95
    :goto_95
    if-nez v1, :cond_b3

    .line 17
    :try_start_97
    invoke-static {p0, p3}, Landroid/animation/AnimatorInflater;->loadAnimator(Landroid/content/Context;I)Landroid/animation/Animator;

    move-result-object p2

    if-eqz p2, :cond_b3

    .line 18
    new-instance v0, Landroidx/fragment/app/u$a;

    invoke-direct {v0, p2}, Landroidx/fragment/app/u$a;-><init>(Landroid/animation/Animator;)V
    :try_end_a2
    .catch Ljava/lang/RuntimeException; {:try_start_97 .. :try_end_a2} :catch_a3

    return-object v0

    :catch_a3
    move-exception p2

    if-nez p1, :cond_b2

    .line 19
    invoke-static {p0, p3}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object p0

    if-eqz p0, :cond_b3

    .line 20
    new-instance p1, Landroidx/fragment/app/u$a;

    invoke-direct {p1, p0}, Landroidx/fragment/app/u$a;-><init>(Landroid/view/animation/Animation;)V

    return-object p1

    .line 21
    :cond_b2
    throw p2

    :cond_b3
    return-object v3
.end method

###### Class androidx.fragment.app.u.a (androidx.fragment.app.u$a)
.class public Landroidx/fragment/app/u$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/view/animation/Animation;

.field public final b:Landroid/animation/Animator;


# direct methods
.method public constructor <init>(Landroid/animation/Animator;)V
    .registers 3

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/fragment/app/u$a;->a:Landroid/view/animation/Animation;

    .line 6
    iput-object p1, p0, Landroidx/fragment/app/u$a;->b:Landroid/animation/Animator;

    return-void
.end method

.method public constructor <init>(Landroid/view/animation/Animation;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/fragment/app/u$a;->a:Landroid/view/animation/Animation;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Landroidx/fragment/app/u$a;->b:Landroid/animation/Animator;

    return-void
.end method

###### Class androidx.fragment.app.u.b (androidx.fragment.app.u$b)
.class public Landroidx/fragment/app/u$b;
.super Landroid/view/animation/AnimationSet;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final d:Landroid/view/ViewGroup;

.field public final e:Landroid/view/View;

.field public f:Z

.field public g:Z

.field public h:Z


# direct methods
.method public constructor <init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V
    .registers 5

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroid/view/animation/AnimationSet;-><init>(Z)V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/u$b;->h:Z

    .line 3
    iput-object p2, p0, Landroidx/fragment/app/u$b;->d:Landroid/view/ViewGroup;

    .line 4
    iput-object p3, p0, Landroidx/fragment/app/u$b;->e:Landroid/view/View;

    .line 5
    invoke-virtual {p0, p1}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    .line 6
    invoke-virtual {p2, p0}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    return-void
.end method


# virtual methods
.method public getTransformation(JLandroid/view/animation/Transformation;)Z
    .registers 6

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/u$b;->h:Z

    .line 2
    iget-boolean v1, p0, Landroidx/fragment/app/u$b;->f:Z

    if-eqz v1, :cond_b

    .line 3
    iget-boolean p1, p0, Landroidx/fragment/app/u$b;->g:Z

    xor-int/2addr p1, v0

    return p1

    .line 4
    :cond_b
    invoke-super {p0, p1, p2, p3}, Landroid/view/animation/AnimationSet;->getTransformation(JLandroid/view/animation/Transformation;)Z

    move-result p1

    if-nez p1, :cond_18

    .line 5
    iput-boolean v0, p0, Landroidx/fragment/app/u$b;->f:Z

    .line 6
    iget-object p1, p0, Landroidx/fragment/app/u$b;->d:Landroid/view/ViewGroup;

    invoke-static {p1, p0}, Li0/n;->a(Landroid/view/View;Ljava/lang/Runnable;)Li0/n;

    :cond_18
    return v0
.end method

.method public getTransformation(JLandroid/view/animation/Transformation;F)Z
    .registers 7

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/fragment/app/u$b;->h:Z

    .line 8
    iget-boolean v1, p0, Landroidx/fragment/app/u$b;->f:Z

    if-eqz v1, :cond_b

    .line 9
    iget-boolean p1, p0, Landroidx/fragment/app/u$b;->g:Z

    xor-int/2addr p1, v0

    return p1

    .line 10
    :cond_b
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/animation/Animation;->getTransformation(JLandroid/view/animation/Transformation;F)Z

    move-result p1

    if-nez p1, :cond_18

    .line 11
    iput-boolean v0, p0, Landroidx/fragment/app/u$b;->f:Z

    .line 12
    iget-object p1, p0, Landroidx/fragment/app/u$b;->d:Landroid/view/ViewGroup;

    invoke-static {p1, p0}, Li0/n;->a(Landroid/view/View;Ljava/lang/Runnable;)Li0/n;

    :cond_18
    return v0
.end method

.method public run()V
    .registers 3

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/u$b;->f:Z

    if-nez v0, :cond_11

    iget-boolean v0, p0, Landroidx/fragment/app/u$b;->h:Z

    if-eqz v0, :cond_11

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/u$b;->h:Z

    .line 3
    iget-object v0, p0, Landroidx/fragment/app/u$b;->d:Landroid/view/ViewGroup;

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    goto :goto_1b

    .line 4
    :cond_11
    iget-object v0, p0, Landroidx/fragment/app/u$b;->d:Landroid/view/ViewGroup;

    iget-object v1, p0, Landroidx/fragment/app/u$b;->e:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/fragment/app/u$b;->g:Z

    :goto_1b
    return-void
.end method
