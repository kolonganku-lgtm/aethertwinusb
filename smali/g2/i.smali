###### Class g2.i (g2.i)
.class public Lg2/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg2/i$b;
    }
.end annotation


# static fields
.field public static final m:Lg2/c;


# instance fields
.field public a:Lu/d;

.field public b:Lu/d;

.field public c:Lu/d;

.field public d:Lu/d;

.field public e:Lg2/c;

.field public f:Lg2/c;

.field public g:Lg2/c;

.field public h:Lg2/c;

.field public i:Lg2/e;

.field public j:Lg2/e;

.field public k:Lg2/e;

.field public l:Lg2/e;


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Lg2/g;

    const/high16 v1, 0x3f000000    # 0.5f

    invoke-direct {v0, v1}, Lg2/g;-><init>(F)V

    sput-object v0, Lg2/i;->m:Lg2/c;

    return-void
.end method

.method public constructor <init>()V
    .registers 3

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 28
    iput-object v0, p0, Lg2/i;->a:Lu/d;

    .line 29
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 30
    iput-object v0, p0, Lg2/i;->b:Lu/d;

    .line 31
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 32
    iput-object v0, p0, Lg2/i;->c:Lu/d;

    .line 33
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 34
    iput-object v0, p0, Lg2/i;->d:Lu/d;

    .line 35
    new-instance v0, Lg2/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i;->e:Lg2/c;

    .line 36
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i;->f:Lg2/c;

    .line 37
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i;->g:Lg2/c;

    .line 38
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i;->h:Lg2/c;

    .line 39
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i;->i:Lg2/e;

    .line 40
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i;->j:Lg2/e;

    .line 41
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i;->k:Lg2/e;

    .line 42
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i;->l:Lg2/e;

    return-void
.end method

.method public constructor <init>(Lg2/i$b;Lg2/i$a;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget-object p2, p1, Lg2/i$b;->a:Lu/d;

    .line 3
    iput-object p2, p0, Lg2/i;->a:Lu/d;

    .line 4
    iget-object p2, p1, Lg2/i$b;->b:Lu/d;

    .line 5
    iput-object p2, p0, Lg2/i;->b:Lu/d;

    .line 6
    iget-object p2, p1, Lg2/i$b;->c:Lu/d;

    .line 7
    iput-object p2, p0, Lg2/i;->c:Lu/d;

    .line 8
    iget-object p2, p1, Lg2/i$b;->d:Lu/d;

    .line 9
    iput-object p2, p0, Lg2/i;->d:Lu/d;

    .line 10
    iget-object p2, p1, Lg2/i$b;->e:Lg2/c;

    .line 11
    iput-object p2, p0, Lg2/i;->e:Lg2/c;

    .line 12
    iget-object p2, p1, Lg2/i$b;->f:Lg2/c;

    .line 13
    iput-object p2, p0, Lg2/i;->f:Lg2/c;

    .line 14
    iget-object p2, p1, Lg2/i$b;->g:Lg2/c;

    .line 15
    iput-object p2, p0, Lg2/i;->g:Lg2/c;

    .line 16
    iget-object p2, p1, Lg2/i$b;->h:Lg2/c;

    .line 17
    iput-object p2, p0, Lg2/i;->h:Lg2/c;

    .line 18
    iget-object p2, p1, Lg2/i$b;->i:Lg2/e;

    .line 19
    iput-object p2, p0, Lg2/i;->i:Lg2/e;

    .line 20
    iget-object p2, p1, Lg2/i$b;->j:Lg2/e;

    .line 21
    iput-object p2, p0, Lg2/i;->j:Lg2/e;

    .line 22
    iget-object p2, p1, Lg2/i$b;->k:Lg2/e;

    .line 23
    iput-object p2, p0, Lg2/i;->k:Lg2/e;

    .line 24
    iget-object p1, p1, Lg2/i$b;->l:Lg2/e;

    .line 25
    iput-object p1, p0, Lg2/i;->l:Lg2/e;

    return-void
.end method

.method public static a(Landroid/content/Context;IILg2/c;)Lg2/i$b;
    .registers 10

    if-eqz p2, :cond_9

    .line 1
    new-instance v0, Landroid/view/ContextThemeWrapper;

    invoke-direct {v0, p0, p1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    move p1, p2

    move-object p0, v0

    .line 2
    :cond_9
    sget-object p2, Lh1/a;->E:[I

    .line 3
    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p0

    const/4 p1, 0x0

    .line 4
    :try_start_10
    invoke-virtual {p0, p1, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    const/4 p2, 0x3

    .line 5
    invoke-virtual {p0, p2, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    const/4 v0, 0x4

    .line 6
    invoke-virtual {p0, v0, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    const/4 v1, 0x2

    .line 7
    invoke-virtual {p0, v1, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    const/4 v2, 0x1

    .line 8
    invoke-virtual {p0, v2, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    const/4 v2, 0x5

    .line 9
    invoke-static {p0, v2, p3}, Lg2/i;->c(Landroid/content/res/TypedArray;ILg2/c;)Lg2/c;

    move-result-object p3

    const/16 v2, 0x8

    .line 10
    invoke-static {p0, v2, p3}, Lg2/i;->c(Landroid/content/res/TypedArray;ILg2/c;)Lg2/c;

    move-result-object v2

    const/16 v3, 0x9

    .line 11
    invoke-static {p0, v3, p3}, Lg2/i;->c(Landroid/content/res/TypedArray;ILg2/c;)Lg2/c;

    move-result-object v3

    const/4 v4, 0x7

    .line 12
    invoke-static {p0, v4, p3}, Lg2/i;->c(Landroid/content/res/TypedArray;ILg2/c;)Lg2/c;

    move-result-object v4

    const/4 v5, 0x6

    .line 13
    invoke-static {p0, v5, p3}, Lg2/i;->c(Landroid/content/res/TypedArray;ILg2/c;)Lg2/c;

    move-result-object p3

    .line 14
    new-instance v5, Lg2/i$b;

    invoke-direct {v5}, Lg2/i$b;-><init>()V

    .line 15
    invoke-static {p2}, Lz1/q;->c(I)Lu/d;

    move-result-object p2

    .line 16
    iput-object p2, v5, Lg2/i$b;->a:Lu/d;

    .line 17
    invoke-static {p2}, Lg2/i$b;->b(Lu/d;)F

    .line 18
    iput-object v2, v5, Lg2/i$b;->e:Lg2/c;

    .line 19
    invoke-static {v0}, Lz1/q;->c(I)Lu/d;

    move-result-object p2

    .line 20
    iput-object p2, v5, Lg2/i$b;->b:Lu/d;

    .line 21
    invoke-static {p2}, Lg2/i$b;->b(Lu/d;)F

    .line 22
    iput-object v3, v5, Lg2/i$b;->f:Lg2/c;

    .line 23
    invoke-static {v1}, Lz1/q;->c(I)Lu/d;

    move-result-object p2

    .line 24
    iput-object p2, v5, Lg2/i$b;->c:Lu/d;

    .line 25
    invoke-static {p2}, Lg2/i$b;->b(Lu/d;)F

    .line 26
    iput-object v4, v5, Lg2/i$b;->g:Lg2/c;

    .line 27
    invoke-static {p1}, Lz1/q;->c(I)Lu/d;

    move-result-object p1

    .line 28
    iput-object p1, v5, Lg2/i$b;->d:Lu/d;

    .line 29
    invoke-static {p1}, Lg2/i$b;->b(Lu/d;)F

    .line 30
    iput-object p3, v5, Lg2/i$b;->h:Lg2/c;
    :try_end_74
    .catchall {:try_start_10 .. :try_end_74} :catchall_78

    .line 31
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    return-object v5

    :catchall_78
    move-exception p1

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 32
    throw p1
.end method

.method public static b(Landroid/content/Context;Landroid/util/AttributeSet;IILg2/c;)Lg2/i$b;
    .registers 6

    .line 1
    sget-object v0, Lh1/a;->w:[I

    .line 2
    invoke-virtual {p0, p1, v0, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x0

    .line 3
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    .line 5
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 6
    invoke-static {p0, p3, p2, p4}, Lg2/i;->a(Landroid/content/Context;IILg2/c;)Lg2/i$b;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/res/TypedArray;ILg2/c;)Lg2/c;
    .registers 5

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object p1

    if-nez p1, :cond_7

    return-object p2

    .line 2
    :cond_7
    iget v0, p1, Landroid/util/TypedValue;->type:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_21

    .line 3
    new-instance p2, Lg2/a;

    iget p1, p1, Landroid/util/TypedValue;->data:I

    .line 4
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    invoke-static {p1, p0}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result p0

    int-to-float p0, p0

    invoke-direct {p2, p0}, Lg2/a;-><init>(F)V

    return-object p2

    :cond_21
    const/4 p0, 0x6

    if-ne v0, p0, :cond_30

    .line 5
    new-instance p0, Lg2/g;

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-virtual {p1, p2, p2}, Landroid/util/TypedValue;->getFraction(FF)F

    move-result p1

    invoke-direct {p0, p1}, Lg2/g;-><init>(F)V

    return-object p0

    :cond_30
    return-object p2
.end method


# virtual methods
.method public d(Landroid/graphics/RectF;)Z
    .registers 7

    .line 1
    const-class v0, Lg2/e;

    iget-object v1, p0, Lg2/i;->l:Lg2/e;

    .line 2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_36

    iget-object v1, p0, Lg2/i;->j:Lg2/e;

    .line 3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_36

    iget-object v1, p0, Lg2/i;->i:Lg2/e;

    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_36

    iget-object v1, p0, Lg2/i;->k:Lg2/e;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_36

    move v0, v2

    goto :goto_37

    :cond_36
    move v0, v3

    .line 6
    :goto_37
    iget-object v1, p0, Lg2/i;->e:Lg2/c;

    invoke-interface {v1, p1}, Lg2/c;->a(Landroid/graphics/RectF;)F

    move-result v1

    .line 7
    iget-object v4, p0, Lg2/i;->f:Lg2/c;

    .line 8
    invoke-interface {v4, p1}, Lg2/c;->a(Landroid/graphics/RectF;)F

    move-result v4

    cmpl-float v4, v4, v1

    if-nez v4, :cond_5d

    iget-object v4, p0, Lg2/i;->h:Lg2/c;

    .line 9
    invoke-interface {v4, p1}, Lg2/c;->a(Landroid/graphics/RectF;)F

    move-result v4

    cmpl-float v4, v4, v1

    if-nez v4, :cond_5d

    iget-object v4, p0, Lg2/i;->g:Lg2/c;

    .line 10
    invoke-interface {v4, p1}, Lg2/c;->a(Landroid/graphics/RectF;)F

    move-result p1

    cmpl-float p1, p1, v1

    if-nez p1, :cond_5d

    move p1, v2

    goto :goto_5e

    :cond_5d
    move p1, v3

    .line 11
    :goto_5e
    iget-object v1, p0, Lg2/i;->b:Lu/d;

    instance-of v1, v1, Lg2/h;

    if-eqz v1, :cond_78

    iget-object v1, p0, Lg2/i;->a:Lu/d;

    instance-of v1, v1, Lg2/h;

    if-eqz v1, :cond_78

    iget-object v1, p0, Lg2/i;->c:Lu/d;

    instance-of v1, v1, Lg2/h;

    if-eqz v1, :cond_78

    iget-object v1, p0, Lg2/i;->d:Lu/d;

    instance-of v1, v1, Lg2/h;

    if-eqz v1, :cond_78

    move v1, v2

    goto :goto_79

    :cond_78
    move v1, v3

    :goto_79
    if-eqz v0, :cond_80

    if-eqz p1, :cond_80

    if-eqz v1, :cond_80

    goto :goto_81

    :cond_80
    move v2, v3

    :goto_81
    return v2
.end method

.method public e(F)Lg2/i;
    .registers 3

    .line 1
    new-instance v0, Lg2/i$b;

    invoke-direct {v0, p0}, Lg2/i$b;-><init>(Lg2/i;)V

    .line 2
    invoke-virtual {v0, p1}, Lg2/i$b;->c(F)Lg2/i$b;

    invoke-virtual {v0}, Lg2/i$b;->a()Lg2/i;

    move-result-object p1

    return-object p1
.end method

###### Class g2.i.a (g2.i$a)
.class public synthetic Lg2/i$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg2/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation

###### Class g2.i.b (g2.i$b)
.class public final Lg2/i$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg2/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public a:Lu/d;

.field public b:Lu/d;

.field public c:Lu/d;

.field public d:Lu/d;

.field public e:Lg2/c;

.field public f:Lg2/c;

.field public g:Lg2/c;

.field public h:Lg2/c;

.field public i:Lg2/e;

.field public j:Lg2/e;

.field public k:Lg2/e;

.field public l:Lg2/e;


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 3
    iput-object v0, p0, Lg2/i$b;->a:Lu/d;

    .line 4
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 5
    iput-object v0, p0, Lg2/i$b;->b:Lu/d;

    .line 6
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 7
    iput-object v0, p0, Lg2/i$b;->c:Lu/d;

    .line 8
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 9
    iput-object v0, p0, Lg2/i$b;->d:Lu/d;

    .line 10
    new-instance v0, Lg2/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->e:Lg2/c;

    .line 11
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->f:Lg2/c;

    .line 12
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->g:Lg2/c;

    .line 13
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->h:Lg2/c;

    .line 14
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i$b;->i:Lg2/e;

    .line 15
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i$b;->j:Lg2/e;

    .line 16
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i$b;->k:Lg2/e;

    .line 17
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i$b;->l:Lg2/e;

    return-void
.end method

.method public constructor <init>(Lg2/i;)V
    .registers 4

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 20
    iput-object v0, p0, Lg2/i$b;->a:Lu/d;

    .line 21
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 22
    iput-object v0, p0, Lg2/i$b;->b:Lu/d;

    .line 23
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 24
    iput-object v0, p0, Lg2/i$b;->c:Lu/d;

    .line 25
    new-instance v0, Lg2/h;

    invoke-direct {v0}, Lg2/h;-><init>()V

    .line 26
    iput-object v0, p0, Lg2/i$b;->d:Lu/d;

    .line 27
    new-instance v0, Lg2/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->e:Lg2/c;

    .line 28
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->f:Lg2/c;

    .line 29
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->g:Lg2/c;

    .line 30
    new-instance v0, Lg2/a;

    invoke-direct {v0, v1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->h:Lg2/c;

    .line 31
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i$b;->i:Lg2/e;

    .line 32
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i$b;->j:Lg2/e;

    .line 33
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i$b;->k:Lg2/e;

    .line 34
    invoke-static {}, Lz1/q;->d()Lg2/e;

    move-result-object v0

    iput-object v0, p0, Lg2/i$b;->l:Lg2/e;

    .line 35
    iget-object v0, p1, Lg2/i;->a:Lu/d;

    iput-object v0, p0, Lg2/i$b;->a:Lu/d;

    .line 36
    iget-object v0, p1, Lg2/i;->b:Lu/d;

    iput-object v0, p0, Lg2/i$b;->b:Lu/d;

    .line 37
    iget-object v0, p1, Lg2/i;->c:Lu/d;

    iput-object v0, p0, Lg2/i$b;->c:Lu/d;

    .line 38
    iget-object v0, p1, Lg2/i;->d:Lu/d;

    iput-object v0, p0, Lg2/i$b;->d:Lu/d;

    .line 39
    iget-object v0, p1, Lg2/i;->e:Lg2/c;

    iput-object v0, p0, Lg2/i$b;->e:Lg2/c;

    .line 40
    iget-object v0, p1, Lg2/i;->f:Lg2/c;

    iput-object v0, p0, Lg2/i$b;->f:Lg2/c;

    .line 41
    iget-object v0, p1, Lg2/i;->g:Lg2/c;

    iput-object v0, p0, Lg2/i$b;->g:Lg2/c;

    .line 42
    iget-object v0, p1, Lg2/i;->h:Lg2/c;

    iput-object v0, p0, Lg2/i$b;->h:Lg2/c;

    .line 43
    iget-object v0, p1, Lg2/i;->i:Lg2/e;

    iput-object v0, p0, Lg2/i$b;->i:Lg2/e;

    .line 44
    iget-object v0, p1, Lg2/i;->j:Lg2/e;

    iput-object v0, p0, Lg2/i$b;->j:Lg2/e;

    .line 45
    iget-object v0, p1, Lg2/i;->k:Lg2/e;

    iput-object v0, p0, Lg2/i$b;->k:Lg2/e;

    .line 46
    iget-object p1, p1, Lg2/i;->l:Lg2/e;

    iput-object p1, p0, Lg2/i$b;->l:Lg2/e;

    return-void
.end method

.method public static b(Lu/d;)F
    .registers 3

    .line 1
    instance-of v0, p0, Lg2/h;

    const/high16 v1, -0x40800000    # -1.0f

    if-eqz v0, :cond_c

    .line 2
    check-cast p0, Lg2/h;

    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return v1

    .line 3
    :cond_c
    instance-of v0, p0, Lg2/d;

    if-eqz v0, :cond_15

    .line 4
    check-cast p0, Lg2/d;

    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_15
    return v1
.end method


# virtual methods
.method public a()Lg2/i;
    .registers 3

    .line 1
    new-instance v0, Lg2/i;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lg2/i;-><init>(Lg2/i$b;Lg2/i$a;)V

    return-object v0
.end method

.method public c(F)Lg2/i$b;
    .registers 3

    .line 1
    new-instance v0, Lg2/a;

    invoke-direct {v0, p1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->e:Lg2/c;

    .line 2
    new-instance v0, Lg2/a;

    invoke-direct {v0, p1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->f:Lg2/c;

    .line 3
    new-instance v0, Lg2/a;

    invoke-direct {v0, p1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->g:Lg2/c;

    .line 4
    new-instance v0, Lg2/a;

    invoke-direct {v0, p1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->h:Lg2/c;

    return-object p0
.end method

.method public d(F)Lg2/i$b;
    .registers 3

    .line 1
    new-instance v0, Lg2/a;

    invoke-direct {v0, p1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->h:Lg2/c;

    return-object p0
.end method

.method public e(F)Lg2/i$b;
    .registers 3

    .line 1
    new-instance v0, Lg2/a;

    invoke-direct {v0, p1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->g:Lg2/c;

    return-object p0
.end method

.method public f(F)Lg2/i$b;
    .registers 3

    .line 1
    new-instance v0, Lg2/a;

    invoke-direct {v0, p1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->e:Lg2/c;

    return-object p0
.end method

.method public g(F)Lg2/i$b;
    .registers 3

    .line 1
    new-instance v0, Lg2/a;

    invoke-direct {v0, p1}, Lg2/a;-><init>(F)V

    iput-object v0, p0, Lg2/i$b;->f:Lg2/c;

    return-object p0
.end method
