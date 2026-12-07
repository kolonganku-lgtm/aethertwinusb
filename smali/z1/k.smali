###### Class z1.k (z1.k)
.class public Lz1/k;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# instance fields
.field public d:Landroid/graphics/drawable/Drawable;

.field public e:Landroid/graphics/Rect;

.field public f:Landroid/graphics/Rect;

.field public g:Z

.field public h:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lz1/k;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .registers 14

    .line 2
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lz1/k;->f:Landroid/graphics/Rect;

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lz1/k;->g:Z

    .line 5
    iput-boolean v0, p0, Lz1/k;->h:Z

    .line 6
    sget-object v7, Lh1/a;->C:[I

    const/4 v8, 0x0

    new-array v6, v8, [I

    const v9, 0x7f110281

    .line 7
    invoke-static {p1, p2, p3, v9}, Lz1/p;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const v5, 0x7f110281

    move-object v1, p1

    move-object v2, p2

    move-object v3, v7

    move v4, p3

    .line 8
    invoke-static/range {v1 .. v6}, Lz1/p;->b(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 9
    invoke-virtual {p1, p2, v7, p3, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 10
    invoke-virtual {p1, v8}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    iput-object p2, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    .line 11
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 12
    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->setWillNotDraw(Z)V

    .line 13
    new-instance p1, Lz1/k$a;

    invoke-direct {p1, p0}, Lz1/k$a;-><init>(Lz1/k;)V

    sget-object p2, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 14
    invoke-static {p0, p1}, Li0/o$c;->c(Landroid/view/View;Li0/k;)V

    return-void
.end method


# virtual methods
.method public a(Li0/v;)V
    .registers 2

    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .registers 10

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 2
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getWidth()I

    move-result v0

    .line 3
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getHeight()I

    move-result v1

    .line 4
    iget-object v2, p0, Lz1/k;->e:Landroid/graphics/Rect;

    if-eqz v2, :cond_93

    iget-object v2, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    if-eqz v2, :cond_93

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    move-result v2

    .line 6
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getScrollX()I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getScrollY()I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {p1, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 7
    iget-boolean v3, p0, Lz1/k;->g:Z

    const/4 v4, 0x0

    if-eqz v3, :cond_3e

    .line 8
    iget-object v3, p0, Lz1/k;->f:Landroid/graphics/Rect;

    iget-object v5, p0, Lz1/k;->e:Landroid/graphics/Rect;

    iget v5, v5, Landroid/graphics/Rect;->top:I

    invoke-virtual {v3, v4, v4, v0, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 9
    iget-object v3, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    iget-object v5, p0, Lz1/k;->f:Landroid/graphics/Rect;

    invoke-virtual {v3, v5}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 10
    iget-object v3, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 11
    :cond_3e
    iget-boolean v3, p0, Lz1/k;->h:Z

    if-eqz v3, :cond_59

    .line 12
    iget-object v3, p0, Lz1/k;->f:Landroid/graphics/Rect;

    iget-object v5, p0, Lz1/k;->e:Landroid/graphics/Rect;

    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    sub-int v5, v1, v5

    invoke-virtual {v3, v4, v5, v0, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 13
    iget-object v3, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    iget-object v5, p0, Lz1/k;->f:Landroid/graphics/Rect;

    invoke-virtual {v3, v5}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 14
    iget-object v3, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 15
    :cond_59
    iget-object v3, p0, Lz1/k;->f:Landroid/graphics/Rect;

    iget-object v5, p0, Lz1/k;->e:Landroid/graphics/Rect;

    iget v6, v5, Landroid/graphics/Rect;->top:I

    iget v7, v5, Landroid/graphics/Rect;->left:I

    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    sub-int v5, v1, v5

    invoke-virtual {v3, v4, v6, v7, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 16
    iget-object v3, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    iget-object v4, p0, Lz1/k;->f:Landroid/graphics/Rect;

    invoke-virtual {v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 17
    iget-object v3, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 18
    iget-object v3, p0, Lz1/k;->f:Landroid/graphics/Rect;

    iget-object v4, p0, Lz1/k;->e:Landroid/graphics/Rect;

    iget v5, v4, Landroid/graphics/Rect;->right:I

    sub-int v5, v0, v5

    iget v6, v4, Landroid/graphics/Rect;->top:I

    iget v4, v4, Landroid/graphics/Rect;->bottom:I

    sub-int/2addr v1, v4

    invoke-virtual {v3, v5, v6, v0, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 19
    iget-object v0, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    iget-object v1, p0, Lz1/k;->f:Landroid/graphics/Rect;

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 20
    iget-object v0, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 21
    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    :cond_93
    return-void
.end method

.method public onAttachedToWindow()V
    .registers 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    iget-object v0, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_a

    .line 3
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    :cond_a
    return-void
.end method

.method public onDetachedFromWindow()V
    .registers 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 2
    iget-object v0, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_b

    const/4 v1, 0x0

    .line 3
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    :cond_b
    return-void
.end method

.method public setDrawBottomInsetForeground(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lz1/k;->h:Z

    return-void
.end method

.method public setDrawTopInsetForeground(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lz1/k;->g:Z

    return-void
.end method

.method public setScrimInsetForeground(Landroid/graphics/drawable/Drawable;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    return-void
.end method

###### Class z1.k.a (z1.k$a)
.class public Lz1/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li0/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz1/k;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lz1/k;


# direct methods
.method public constructor <init>(Lz1/k;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lz1/k$a;->a:Lz1/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Li0/v;)Li0/v;
    .registers 7

    .line 1
    iget-object p1, p0, Lz1/k$a;->a:Lz1/k;

    iget-object v0, p1, Lz1/k;->e:Landroid/graphics/Rect;

    if-nez v0, :cond_d

    .line 2
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p1, Lz1/k;->e:Landroid/graphics/Rect;

    .line 3
    :cond_d
    iget-object p1, p0, Lz1/k$a;->a:Lz1/k;

    iget-object p1, p1, Lz1/k;->e:Landroid/graphics/Rect;

    .line 4
    invoke-virtual {p2}, Li0/v;->c()I

    move-result v0

    .line 5
    invoke-virtual {p2}, Li0/v;->e()I

    move-result v1

    .line 6
    invoke-virtual {p2}, Li0/v;->d()I

    move-result v2

    .line 7
    invoke-virtual {p2}, Li0/v;->b()I

    move-result v3

    .line 8
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 9
    iget-object p1, p0, Lz1/k$a;->a:Lz1/k;

    invoke-virtual {p1, p2}, Lz1/k;->a(Li0/v;)V

    .line 10
    iget-object p1, p0, Lz1/k$a;->a:Lz1/k;

    .line 11
    iget-object v0, p2, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->i()Lb0/b;

    move-result-object v0

    sget-object v1, Lb0/b;->e:Lb0/b;

    invoke-virtual {v0, v1}, Lb0/b;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-eqz v0, :cond_43

    .line 12
    iget-object v0, p0, Lz1/k$a;->a:Lz1/k;

    iget-object v0, v0, Lz1/k;->d:Landroid/graphics/drawable/Drawable;

    if-nez v0, :cond_42

    goto :goto_43

    :cond_42
    const/4 v1, 0x0

    :cond_43
    :goto_43
    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->setWillNotDraw(Z)V

    .line 13
    iget-object p1, p0, Lz1/k$a;->a:Lz1/k;

    sget-object v0, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 15
    invoke-virtual {p2}, Li0/v;->a()Li0/v;

    move-result-object p1

    return-object p1
.end method
