###### Class b1.c (b1.c)
.class public Lb1/c;
.super Lb1/x;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb1/c$b;
    }
.end annotation


# direct methods
.method public constructor <init>(I)V
    .registers 3

    .line 1
    invoke-direct {p0}, Lb1/x;-><init>()V

    and-int/lit8 v0, p1, -0x4

    if-nez v0, :cond_a

    .line 2
    iput p1, p0, Lb1/x;->A:I

    return-void

    .line 3
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Only MODE_IN and MODE_OUT flags are allowed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public K(Landroid/view/ViewGroup;Landroid/view/View;Lb1/n;Lb1/n;)Landroid/animation/Animator;
    .registers 5

    .line 1
    sget-object p1, Lb1/p;->a:Lb1/v;

    invoke-virtual {p1, p2}, Lb1/v;->c(Landroid/view/View;)V

    .line 2
    iget-object p1, p3, Lb1/n;->a:Ljava/util/Map;

    const-string p3, "android:fade:transitionAlpha"

    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    if-eqz p1, :cond_16

    .line 3
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    goto :goto_18

    :cond_16
    const/high16 p1, 0x3f800000    # 1.0f

    :goto_18
    const/4 p3, 0x0

    .line 4
    invoke-virtual {p0, p2, p1, p3}, Lb1/c;->L(Landroid/view/View;FF)Landroid/animation/Animator;

    move-result-object p1

    return-object p1
.end method

.method public final L(Landroid/view/View;FF)Landroid/animation/Animator;
    .registers 6

    cmpl-float v0, p2, p3

    if-nez v0, :cond_6

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_6
    sget-object v0, Lb1/p;->a:Lb1/v;

    invoke-virtual {v0, p1, p2}, Lb1/v;->e(Landroid/view/View;F)V

    .line 2
    sget-object p2, Lb1/p;->b:Landroid/util/Property;

    const/4 v0, 0x1

    new-array v0, v0, [F

    const/4 v1, 0x0

    aput p3, v0, v1

    invoke-static {p1, p2, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object p2

    .line 3
    new-instance p3, Lb1/c$b;

    invoke-direct {p3, p1}, Lb1/c$b;-><init>(Landroid/view/View;)V

    .line 4
    invoke-virtual {p2, p3}, Landroid/animation/ObjectAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 5
    new-instance p3, Lb1/c$a;

    invoke-direct {p3, p0, p1}, Lb1/c$a;-><init>(Lb1/c;Landroid/view/View;)V

    invoke-virtual {p0, p3}, Lb1/g;->a(Lb1/g$d;)Lb1/g;

    return-object p2
.end method

.method public h(Lb1/n;)V
    .registers 4

    .line 1
    invoke-virtual {p0, p1}, Lb1/x;->I(Lb1/n;)V

    .line 2
    iget-object v0, p1, Lb1/n;->a:Ljava/util/Map;

    iget-object p1, p1, Lb1/n;->b:Landroid/view/View;

    .line 3
    invoke-static {p1}, Lb1/p;->a(Landroid/view/View;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    const-string v1, "android:fade:transitionAlpha"

    .line 4
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

###### Class b1.c.a (b1.c$a)
.class public Lb1/c$a;
.super Lb1/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/c;->L(Landroid/view/View;FF)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;


# direct methods
.method public constructor <init>(Lb1/c;Landroid/view/View;)V
    .registers 3

    .line 1
    iput-object p2, p0, Lb1/c$a;->a:Landroid/view/View;

    invoke-direct {p0}, Lb1/j;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Lb1/g;)V
    .registers 5

    .line 1
    iget-object v0, p0, Lb1/c$a;->a:Landroid/view/View;

    .line 2
    sget-object v1, Lb1/p;->a:Lb1/v;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-virtual {v1, v0, v2}, Lb1/v;->e(Landroid/view/View;F)V

    .line 3
    iget-object v0, p0, Lb1/c$a;->a:Landroid/view/View;

    .line 4
    invoke-virtual {v1, v0}, Lb1/v;->a(Landroid/view/View;)V

    .line 5
    invoke-virtual {p1, p0}, Lb1/g;->w(Lb1/g$d;)Lb1/g;

    return-void
.end method

###### Class b1.c.b (b1.c$b)
.class public Lb1/c$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Landroid/view/View;

.field public b:Z


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lb1/c$b;->b:Z

    .line 3
    iput-object p1, p0, Lb1/c$b;->a:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .registers 4

    .line 1
    iget-object p1, p0, Lb1/c$b;->a:Landroid/view/View;

    .line 2
    sget-object v0, Lb1/p;->a:Lb1/v;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, p1, v1}, Lb1/v;->e(Landroid/view/View;F)V

    .line 3
    iget-boolean p1, p0, Lb1/c$b;->b:Z

    if-eqz p1, :cond_14

    .line 4
    iget-object p1, p0, Lb1/c$b;->a:Landroid/view/View;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    :cond_14
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .registers 4

    .line 1
    iget-object p1, p0, Lb1/c$b;->a:Landroid/view/View;

    sget-object v0, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->hasOverlappingRendering()Z

    move-result p1

    if-eqz p1, :cond_1c

    .line 3
    iget-object p1, p0, Lb1/c$b;->a:Landroid/view/View;

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getLayerType()I

    move-result p1

    if-nez p1, :cond_1c

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lb1/c$b;->b:Z

    .line 6
    iget-object p1, p0, Lb1/c$b;->a:Landroid/view/View;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    :cond_1c
    return-void
.end method
