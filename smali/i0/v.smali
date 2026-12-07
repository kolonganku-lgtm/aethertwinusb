###### Class i0.v (i0.v)
.class public Li0/v;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li0/v$c;,
        Li0/v$b;,
        Li0/v$a;,
        Li0/v$d;,
        Li0/v$i;,
        Li0/v$h;,
        Li0/v$g;,
        Li0/v$f;,
        Li0/v$e;,
        Li0/v$j;
    }
.end annotation


# static fields
.field public static final b:Li0/v;


# instance fields
.field public final a:Li0/v$j;


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_b

    .line 2
    sget-object v0, Li0/v$i;->p:Li0/v;

    sput-object v0, Li0/v;->b:Li0/v;

    goto :goto_f

    .line 3
    :cond_b
    sget-object v0, Li0/v$j;->b:Li0/v;

    sput-object v0, Li0/v;->b:Li0/v;

    :goto_f
    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_11

    .line 3
    new-instance v0, Li0/v$i;

    invoke-direct {v0, p0, p1}, Li0/v$i;-><init>(Li0/v;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Li0/v;->a:Li0/v$j;

    goto :goto_30

    :cond_11
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1d

    .line 4
    new-instance v0, Li0/v$h;

    invoke-direct {v0, p0, p1}, Li0/v$h;-><init>(Li0/v;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Li0/v;->a:Li0/v$j;

    goto :goto_30

    :cond_1d
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_29

    .line 5
    new-instance v0, Li0/v$g;

    invoke-direct {v0, p0, p1}, Li0/v$g;-><init>(Li0/v;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Li0/v;->a:Li0/v$j;

    goto :goto_30

    .line 6
    :cond_29
    new-instance v0, Li0/v$f;

    invoke-direct {v0, p0, p1}, Li0/v$f;-><init>(Li0/v;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Li0/v;->a:Li0/v$j;

    :goto_30
    return-void
.end method

.method public constructor <init>(Li0/v;)V
    .registers 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance p1, Li0/v$j;

    invoke-direct {p1, p0}, Li0/v$j;-><init>(Li0/v;)V

    iput-object p1, p0, Li0/v;->a:Li0/v$j;

    return-void
.end method

.method public static f(Lb0/b;IIII)Lb0/b;
    .registers 10

    .line 1
    iget v0, p0, Lb0/b;->a:I

    sub-int/2addr v0, p1

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 2
    iget v2, p0, Lb0/b;->b:I

    sub-int/2addr v2, p2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 3
    iget v3, p0, Lb0/b;->c:I

    sub-int/2addr v3, p3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 4
    iget v4, p0, Lb0/b;->d:I

    sub-int/2addr v4, p4

    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v1

    if-ne v0, p1, :cond_26

    if-ne v2, p2, :cond_26

    if-ne v3, p3, :cond_26

    if-ne v1, p4, :cond_26

    return-object p0

    .line 5
    :cond_26
    invoke-static {v0, v2, v3, v1}, Lb0/b;->a(IIII)Lb0/b;

    move-result-object p0

    return-object p0
.end method

.method public static i(Landroid/view/WindowInsets;)Li0/v;
    .registers 2

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, v0}, Li0/v;->j(Landroid/view/WindowInsets;Landroid/view/View;)Li0/v;

    move-result-object p0

    return-object p0
.end method

.method public static j(Landroid/view/WindowInsets;Landroid/view/View;)Li0/v;
    .registers 4

    .line 1
    new-instance v0, Li0/v;

    .line 2
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-direct {v0, p0}, Li0/v;-><init>(Landroid/view/WindowInsets;)V

    if-eqz p1, :cond_24

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p0

    if-eqz p0, :cond_24

    .line 5
    sget-object p0, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 6
    invoke-static {p1}, Li0/o$d;->a(Landroid/view/View;)Li0/v;

    move-result-object p0

    .line 7
    iget-object v1, v0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v1, p0}, Li0/v$j;->n(Li0/v;)V

    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    .line 9
    iget-object p1, v0, Li0/v;->a:Li0/v$j;

    invoke-virtual {p1, p0}, Li0/v$j;->d(Landroid/view/View;)V

    :cond_24
    return-object v0
.end method


# virtual methods
.method public a()Li0/v;
    .registers 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->c()Li0/v;

    move-result-object v0

    return-object v0
.end method

.method public b()I
    .registers 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->i()Lb0/b;

    move-result-object v0

    iget v0, v0, Lb0/b;->d:I

    return v0
.end method

.method public c()I
    .registers 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->i()Lb0/b;

    move-result-object v0

    iget v0, v0, Lb0/b;->a:I

    return v0
.end method

.method public d()I
    .registers 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->i()Lb0/b;

    move-result-object v0

    iget v0, v0, Lb0/b;->c:I

    return v0
.end method

.method public e()I
    .registers 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->i()Lb0/b;

    move-result-object v0

    iget v0, v0, Lb0/b;->b:I

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 3

    if-ne p0, p1, :cond_4

    const/4 p1, 0x1

    return p1

    .line 1
    :cond_4
    instance-of v0, p1, Li0/v;

    if-nez v0, :cond_a

    const/4 p1, 0x0

    return p1

    .line 2
    :cond_a
    check-cast p1, Li0/v;

    .line 3
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    iget-object p1, p1, Li0/v;->a:Li0/v$j;

    .line 4
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public g()Z
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->k()Z

    move-result v0

    return v0
.end method

.method public h()Landroid/view/WindowInsets;
    .registers 3

    .line 1
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    instance-of v1, v0, Li0/v$e;

    if-eqz v1, :cond_b

    check-cast v0, Li0/v$e;

    iget-object v0, v0, Li0/v$e;->c:Landroid/view/WindowInsets;

    goto :goto_c

    :cond_b
    const/4 v0, 0x0

    :goto_c
    return-object v0
.end method

.method public hashCode()I
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v;->a:Li0/v$j;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    :cond_6
    invoke-virtual {v0}, Li0/v$j;->hashCode()I

    move-result v0

    :goto_a
    return v0
.end method

###### Class i0.v.a (i0.v$a)
.class public Li0/v$a;
.super Li0/v$d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static d:Ljava/lang/reflect/Field; = null

.field public static e:Z = false

.field public static f:Ljava/lang/reflect/Constructor; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "Landroid/view/WindowInsets;",
            ">;"
        }
    .end annotation
.end field

.field public static g:Z = false


# instance fields
.field public b:Landroid/view/WindowInsets;

.field public c:Lb0/b;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Li0/v$d;-><init>()V

    .line 2
    invoke-static {}, Li0/v$a;->e()Landroid/view/WindowInsets;

    move-result-object v0

    iput-object v0, p0, Li0/v$a;->b:Landroid/view/WindowInsets;

    return-void
.end method

.method public constructor <init>(Li0/v;)V
    .registers 2

    .line 3
    invoke-direct {p0}, Li0/v$d;-><init>()V

    .line 4
    invoke-virtual {p1}, Li0/v;->h()Landroid/view/WindowInsets;

    move-result-object p1

    iput-object p1, p0, Li0/v$a;->b:Landroid/view/WindowInsets;

    return-void
.end method

.method public static e()Landroid/view/WindowInsets;
    .registers 7

    .line 1
    sget-boolean v0, Li0/v$a;->e:Z

    const/4 v1, 0x1

    const-string v2, "WindowInsetsCompat"

    if-nez v0, :cond_1a

    .line 2
    :try_start_7
    const-class v0, Landroid/view/WindowInsets;

    const-string v3, "CONSUMED"

    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Li0/v$a;->d:Ljava/lang/reflect/Field;
    :try_end_11
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_7 .. :try_end_11} :catch_12

    goto :goto_18

    :catch_12
    move-exception v0

    const-string v3, "Could not retrieve WindowInsets.CONSUMED field"

    .line 3
    invoke-static {v2, v3, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 4
    :goto_18
    sput-boolean v1, Li0/v$a;->e:Z

    .line 5
    :cond_1a
    sget-object v0, Li0/v$a;->d:Ljava/lang/reflect/Field;

    const/4 v3, 0x0

    if-eqz v0, :cond_33

    .line 6
    :try_start_1f
    invoke-virtual {v0, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowInsets;

    if-eqz v0, :cond_33

    .line 7
    new-instance v4, Landroid/view/WindowInsets;

    invoke-direct {v4, v0}, Landroid/view/WindowInsets;-><init>(Landroid/view/WindowInsets;)V
    :try_end_2c
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1f .. :try_end_2c} :catch_2d

    return-object v4

    :catch_2d
    move-exception v0

    const-string v4, "Could not get value from WindowInsets.CONSUMED field"

    .line 8
    invoke-static {v2, v4, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 9
    :cond_33
    sget-boolean v0, Li0/v$a;->g:Z

    const/4 v4, 0x0

    if-nez v0, :cond_4f

    .line 10
    :try_start_38
    const-class v0, Landroid/view/WindowInsets;

    new-array v5, v1, [Ljava/lang/Class;

    const-class v6, Landroid/graphics/Rect;

    aput-object v6, v5, v4

    invoke-virtual {v0, v5}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    sput-object v0, Li0/v$a;->f:Ljava/lang/reflect/Constructor;
    :try_end_46
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_38 .. :try_end_46} :catch_47

    goto :goto_4d

    :catch_47
    move-exception v0

    const-string v5, "Could not retrieve WindowInsets(Rect) constructor"

    .line 11
    invoke-static {v2, v5, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 12
    :goto_4d
    sput-boolean v1, Li0/v$a;->g:Z

    .line 13
    :cond_4f
    sget-object v0, Li0/v$a;->f:Ljava/lang/reflect/Constructor;

    if-eqz v0, :cond_69

    :try_start_53
    new-array v1, v1, [Ljava/lang/Object;

    .line 14
    new-instance v5, Landroid/graphics/Rect;

    invoke-direct {v5}, Landroid/graphics/Rect;-><init>()V

    aput-object v5, v1, v4

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowInsets;
    :try_end_62
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_53 .. :try_end_62} :catch_63

    return-object v0

    :catch_63
    move-exception v0

    const-string v1, "Could not invoke WindowInsets(Rect) constructor"

    .line 15
    invoke-static {v2, v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_69
    return-object v3
.end method


# virtual methods
.method public b()Li0/v;
    .registers 4

    .line 1
    invoke-virtual {p0}, Li0/v$d;->a()V

    .line 2
    iget-object v0, p0, Li0/v$a;->b:Landroid/view/WindowInsets;

    invoke-static {v0}, Li0/v;->i(Landroid/view/WindowInsets;)Li0/v;

    move-result-object v0

    .line 3
    iget-object v1, v0, Li0/v;->a:Li0/v$j;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Li0/v$j;->m([Lb0/b;)V

    .line 4
    iget-object v1, p0, Li0/v$a;->c:Lb0/b;

    .line 5
    iget-object v2, v0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v2, v1}, Li0/v$j;->o(Lb0/b;)V

    return-object v0
.end method

.method public c(Lb0/b;)V
    .registers 2

    .line 1
    iput-object p1, p0, Li0/v$a;->c:Lb0/b;

    return-void
.end method

.method public d(Lb0/b;)V
    .registers 6

    .line 1
    iget-object v0, p0, Li0/v$a;->b:Landroid/view/WindowInsets;

    if-eqz v0, :cond_12

    .line 2
    iget v1, p1, Lb0/b;->a:I

    iget v2, p1, Lb0/b;->b:I

    iget v3, p1, Lb0/b;->c:I

    iget p1, p1, Lb0/b;->d:I

    invoke-virtual {v0, v1, v2, v3, p1}, Landroid/view/WindowInsets;->replaceSystemWindowInsets(IIII)Landroid/view/WindowInsets;

    move-result-object p1

    iput-object p1, p0, Li0/v$a;->b:Landroid/view/WindowInsets;

    :cond_12
    return-void
.end method

###### Class i0.v.b (i0.v$b)
.class public Li0/v$b;
.super Li0/v$d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final b:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Li0/v$d;-><init>()V

    .line 2
    new-instance v0, Landroid/view/WindowInsets$Builder;

    invoke-direct {v0}, Landroid/view/WindowInsets$Builder;-><init>()V

    iput-object v0, p0, Li0/v$b;->b:Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public constructor <init>(Li0/v;)V
    .registers 3

    .line 3
    invoke-direct {p0}, Li0/v$d;-><init>()V

    .line 4
    invoke-virtual {p1}, Li0/v;->h()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_f

    .line 5
    new-instance v0, Landroid/view/WindowInsets$Builder;

    invoke-direct {v0, p1}, Landroid/view/WindowInsets$Builder;-><init>(Landroid/view/WindowInsets;)V

    goto :goto_14

    .line 6
    :cond_f
    new-instance v0, Landroid/view/WindowInsets$Builder;

    invoke-direct {v0}, Landroid/view/WindowInsets$Builder;-><init>()V

    :goto_14
    iput-object v0, p0, Li0/v$b;->b:Landroid/view/WindowInsets$Builder;

    return-void
.end method


# virtual methods
.method public b()Li0/v;
    .registers 4

    .line 1
    invoke-virtual {p0}, Li0/v$d;->a()V

    .line 2
    iget-object v0, p0, Li0/v$b;->b:Landroid/view/WindowInsets$Builder;

    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets$Builder;->build()Landroid/view/WindowInsets;

    move-result-object v0

    .line 4
    invoke-static {v0}, Li0/v;->i(Landroid/view/WindowInsets;)Li0/v;

    move-result-object v0

    .line 5
    iget-object v1, v0, Li0/v;->a:Li0/v$j;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Li0/v$j;->m([Lb0/b;)V

    return-object v0
.end method

.method public c(Lb0/b;)V
    .registers 3

    .line 1
    iget-object v0, p0, Li0/v$b;->b:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, Lb0/b;->b()Landroid/graphics/Insets;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/WindowInsets$Builder;->setStableInsets(Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public d(Lb0/b;)V
    .registers 3

    .line 1
    iget-object v0, p0, Li0/v$b;->b:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, Lb0/b;->b()Landroid/graphics/Insets;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/WindowInsets$Builder;->setSystemWindowInsets(Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    return-void
.end method

###### Class i0.v.c (i0.v$c)
.class public Li0/v$c;
.super Li0/v$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Li0/v$b;-><init>()V

    return-void
.end method

.method public constructor <init>(Li0/v;)V
    .registers 2

    .line 2
    invoke-direct {p0, p1}, Li0/v$b;-><init>(Li0/v;)V

    return-void
.end method

###### Class i0.v.d (i0.v$d)
.class public Li0/v$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final a:Li0/v;


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 1
    new-instance v0, Li0/v;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Li0/v;-><init>(Li0/v;)V

    invoke-direct {p0, v0}, Li0/v$d;-><init>(Li0/v;)V

    return-void
.end method

.method public constructor <init>(Li0/v;)V
    .registers 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Li0/v$d;->a:Li0/v;

    return-void
.end method


# virtual methods
.method public final a()V
    .registers 1

    return-void
.end method

.method public b()Li0/v;
    .registers 1

    const p0, 0x0

    throw p0
.end method

.method public c(Lb0/b;)V
    .registers 2

    const p0, 0x0

    throw p0
.end method

.method public d(Lb0/b;)V
    .registers 2

    const p0, 0x0

    throw p0
.end method

###### Class i0.v.e (i0.v$e)
.class public Li0/v$e;
.super Li0/v$j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# static fields
.field public static g:Z = false

.field public static h:Ljava/lang/reflect/Method;

.field public static i:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static j:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static k:Ljava/lang/reflect/Field;

.field public static l:Ljava/lang/reflect/Field;


# instance fields
.field public final c:Landroid/view/WindowInsets;

.field public d:Lb0/b;

.field public e:Li0/v;

.field public f:Lb0/b;


# direct methods
.method public constructor <init>(Li0/v;Landroid/view/WindowInsets;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Li0/v$j;-><init>(Li0/v;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Li0/v$e;->d:Lb0/b;

    .line 3
    iput-object p2, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    return-void
.end method

.method public static q()V
    .registers 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "PrivateApi"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    :try_start_1
    const-class v1, Landroid/view/View;

    const-string v2, "getViewRootImpl"

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Class;

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    sput-object v1, Li0/v$e;->h:Ljava/lang/reflect/Method;

    const-string v1, "android.view.ViewRootImpl"

    .line 2
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    sput-object v1, Li0/v$e;->i:Ljava/lang/Class;

    const-string v1, "android.view.View$AttachInfo"

    .line 3
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    sput-object v1, Li0/v$e;->j:Ljava/lang/Class;

    const-string v2, "mVisibleInsets"

    .line 4
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    sput-object v1, Li0/v$e;->k:Ljava/lang/reflect/Field;

    .line 5
    sget-object v1, Li0/v$e;->i:Ljava/lang/Class;

    const-string v2, "mAttachInfo"

    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    sput-object v1, Li0/v$e;->l:Ljava/lang/reflect/Field;

    .line 6
    sget-object v1, Li0/v$e;->k:Ljava/lang/reflect/Field;

    invoke-virtual {v1, v0}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 7
    sget-object v1, Li0/v$e;->l:Ljava/lang/reflect/Field;

    invoke-virtual {v1, v0}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_3a
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1 .. :try_end_3a} :catch_3b

    goto :goto_52

    :catch_3b
    move-exception v1

    const-string v2, "Failed to get visible insets. (Reflection error). "

    .line 8
    invoke-static {v2}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/ReflectiveOperationException;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "WindowInsetsCompat"

    invoke-static {v3, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 9
    :goto_52
    sput-boolean v0, Li0/v$e;->g:Z

    return-void
.end method


# virtual methods
.method public d(Landroid/view/View;)V
    .registers 2

    .line 1
    invoke-virtual {p0, p1}, Li0/v$e;->p(Landroid/view/View;)Lb0/b;

    move-result-object p1

    if-nez p1, :cond_8

    .line 2
    sget-object p1, Lb0/b;->e:Lb0/b;

    .line 3
    :cond_8
    invoke-virtual {p0, p1}, Li0/v$e;->r(Lb0/b;)V

    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 3

    .line 1
    invoke-super {p0, p1}, Li0/v$j;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    const/4 p1, 0x0

    return p1

    .line 2
    :cond_8
    check-cast p1, Li0/v$e;

    .line 3
    iget-object v0, p0, Li0/v$e;->f:Lb0/b;

    iget-object p1, p1, Li0/v$e;->f:Lb0/b;

    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final i()Lb0/b;
    .registers 5

    .line 1
    iget-object v0, p0, Li0/v$e;->d:Lb0/b;

    if-nez v0, :cond_22

    .line 2
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    move-result v0

    iget-object v1, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 4
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    move-result v1

    iget-object v2, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 5
    invoke-virtual {v2}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    move-result v2

    iget-object v3, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 6
    invoke-virtual {v3}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    move-result v3

    .line 7
    invoke-static {v0, v1, v2, v3}, Lb0/b;->a(IIII)Lb0/b;

    move-result-object v0

    iput-object v0, p0, Li0/v$e;->d:Lb0/b;

    .line 8
    :cond_22
    iget-object v0, p0, Li0/v$e;->d:Lb0/b;

    return-object v0
.end method

.method public j(IIII)Li0/v;
    .registers 8

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Li0/v;->i(Landroid/view/WindowInsets;)Li0/v;

    move-result-object v0

    .line 2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_12

    .line 3
    new-instance v1, Li0/v$c;

    invoke-direct {v1, v0}, Li0/v$c;-><init>(Li0/v;)V

    goto :goto_21

    :cond_12
    const/16 v2, 0x1d

    if-lt v1, v2, :cond_1c

    .line 4
    new-instance v1, Li0/v$b;

    invoke-direct {v1, v0}, Li0/v$b;-><init>(Li0/v;)V

    goto :goto_21

    .line 5
    :cond_1c
    new-instance v1, Li0/v$a;

    invoke-direct {v1, v0}, Li0/v$a;-><init>(Li0/v;)V

    .line 6
    :goto_21
    invoke-virtual {p0}, Li0/v$e;->i()Lb0/b;

    move-result-object v0

    invoke-static {v0, p1, p2, p3, p4}, Li0/v;->f(Lb0/b;IIII)Lb0/b;

    move-result-object v0

    .line 7
    invoke-virtual {v1, v0}, Li0/v$d;->d(Lb0/b;)V

    .line 8
    invoke-virtual {p0}, Li0/v$j;->g()Lb0/b;

    move-result-object v0

    invoke-static {v0, p1, p2, p3, p4}, Li0/v;->f(Lb0/b;IIII)Lb0/b;

    move-result-object p1

    .line 9
    invoke-virtual {v1, p1}, Li0/v$d;->c(Lb0/b;)V

    .line 10
    invoke-virtual {v1}, Li0/v$d;->b()Li0/v;

    move-result-object p1

    return-object p1
.end method

.method public l()Z
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->isRound()Z

    move-result v0

    return v0
.end method

.method public m([Lb0/b;)V
    .registers 2

    return-void
.end method

.method public n(Li0/v;)V
    .registers 2

    .line 1
    iput-object p1, p0, Li0/v$e;->e:Li0/v;

    return-void
.end method

.method public final p(Landroid/view/View;)Lb0/b;
    .registers 7

    const-string v0, "WindowInsetsCompat"

    .line 1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-ge v1, v2, :cond_64

    .line 2
    sget-boolean v1, Li0/v$e;->g:Z

    if-nez v1, :cond_f

    .line 3
    invoke-static {}, Li0/v$e;->q()V

    .line 4
    :cond_f
    sget-object v1, Li0/v$e;->h:Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    if-eqz v1, :cond_63

    sget-object v3, Li0/v$e;->j:Ljava/lang/Class;

    if-eqz v3, :cond_63

    sget-object v3, Li0/v$e;->k:Ljava/lang/reflect/Field;

    if-nez v3, :cond_1d

    goto :goto_63

    :cond_1d
    const/4 v3, 0x0

    :try_start_1e
    new-array v3, v3, [Ljava/lang/Object;

    .line 5
    invoke-virtual {v1, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_31

    const-string p1, "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden"

    .line 6
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1}, Ljava/lang/NullPointerException;-><init>()V

    invoke-static {v0, p1, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v2

    .line 7
    :cond_31
    sget-object v1, Li0/v$e;->l:Ljava/lang/reflect/Field;

    invoke-virtual {v1, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 8
    sget-object v1, Li0/v$e;->k:Ljava/lang/reflect/Field;

    invoke-virtual {v1, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/Rect;

    if-eqz p1, :cond_4d

    .line 9
    iget v1, p1, Landroid/graphics/Rect;->left:I

    iget v3, p1, Landroid/graphics/Rect;->top:I

    iget v4, p1, Landroid/graphics/Rect;->right:I

    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    invoke-static {v1, v3, v4, p1}, Lb0/b;->a(IIII)Lb0/b;

    move-result-object v2
    :try_end_4d
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_1e .. :try_end_4d} :catch_4e

    :cond_4d
    return-object v2

    :catch_4e
    move-exception p1

    const-string v1, "Failed to get visible insets. (Reflection error). "

    .line 10
    invoke-static {v1}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/ReflectiveOperationException;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_63
    :goto_63
    return-object v2

    .line 11
    :cond_64
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public r(Lb0/b;)V
    .registers 2

    .line 1
    iput-object p1, p0, Li0/v$e;->f:Lb0/b;

    return-void
.end method

###### Class i0.v.f (i0.v$f)
.class public Li0/v$f;
.super Li0/v$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public m:Lb0/b;


# direct methods
.method public constructor <init>(Li0/v;Landroid/view/WindowInsets;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Li0/v$e;-><init>(Li0/v;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Li0/v$f;->m:Lb0/b;

    return-void
.end method


# virtual methods
.method public b()Li0/v;
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeStableInsets()Landroid/view/WindowInsets;

    move-result-object v0

    invoke-static {v0}, Li0/v;->i(Landroid/view/WindowInsets;)Li0/v;

    move-result-object v0

    return-object v0
.end method

.method public c()Li0/v;
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeSystemWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    invoke-static {v0}, Li0/v;->i(Landroid/view/WindowInsets;)Li0/v;

    move-result-object v0

    return-object v0
.end method

.method public final g()Lb0/b;
    .registers 5

    .line 1
    iget-object v0, p0, Li0/v$f;->m:Lb0/b;

    if-nez v0, :cond_22

    .line 2
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetLeft()I

    move-result v0

    iget-object v1, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 4
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getStableInsetTop()I

    move-result v1

    iget-object v2, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 5
    invoke-virtual {v2}, Landroid/view/WindowInsets;->getStableInsetRight()I

    move-result v2

    iget-object v3, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 6
    invoke-virtual {v3}, Landroid/view/WindowInsets;->getStableInsetBottom()I

    move-result v3

    .line 7
    invoke-static {v0, v1, v2, v3}, Lb0/b;->a(IIII)Lb0/b;

    move-result-object v0

    iput-object v0, p0, Li0/v$f;->m:Lb0/b;

    .line 8
    :cond_22
    iget-object v0, p0, Li0/v$f;->m:Lb0/b;

    return-object v0
.end method

.method public k()Z
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->isConsumed()Z

    move-result v0

    return v0
.end method

.method public o(Lb0/b;)V
    .registers 2

    .line 1
    iput-object p1, p0, Li0/v$f;->m:Lb0/b;

    return-void
.end method

###### Class i0.v.g (i0.v$g)
.class public Li0/v$g;
.super Li0/v$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "g"
.end annotation


# direct methods
.method public constructor <init>(Li0/v;Landroid/view/WindowInsets;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Li0/v$f;-><init>(Li0/v;Landroid/view/WindowInsets;)V

    return-void
.end method


# virtual methods
.method public a()Li0/v;
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeDisplayCutout()Landroid/view/WindowInsets;

    move-result-object v0

    invoke-static {v0}, Li0/v;->i(Landroid/view/WindowInsets;)Li0/v;

    move-result-object v0

    return-object v0
.end method

.method public e()Li0/d;
    .registers 3

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getDisplayCutout()Landroid/view/DisplayCutout;

    move-result-object v0

    if-nez v0, :cond_a

    const/4 v0, 0x0

    goto :goto_10

    .line 2
    :cond_a
    new-instance v1, Li0/d;

    invoke-direct {v1, v0}, Li0/d;-><init>(Ljava/lang/Object;)V

    move-object v0, v1

    :goto_10
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 6

    const/4 v0, 0x1

    if-ne p0, p1, :cond_4

    return v0

    .line 1
    :cond_4
    instance-of v1, p1, Li0/v$g;

    const/4 v2, 0x0

    if-nez v1, :cond_a

    return v2

    .line 2
    :cond_a
    check-cast p1, Li0/v$g;

    .line 3
    iget-object v1, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    iget-object v3, p1, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_21

    iget-object v1, p0, Li0/v$e;->f:Lb0/b;

    iget-object p1, p1, Li0/v$e;->f:Lb0/b;

    .line 4
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_21

    goto :goto_22

    :cond_21
    move v0, v2

    :goto_22
    return v0
.end method

.method public hashCode()I
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->hashCode()I

    move-result v0

    return v0
.end method

###### Class i0.v.h (i0.v$h)
.class public Li0/v$h;
.super Li0/v$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public n:Lb0/b;

.field public o:Lb0/b;


# direct methods
.method public constructor <init>(Li0/v;Landroid/view/WindowInsets;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Li0/v$g;-><init>(Li0/v;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Li0/v$h;->n:Lb0/b;

    .line 3
    iput-object p1, p0, Li0/v$h;->o:Lb0/b;

    return-void
.end method


# virtual methods
.method public f()Lb0/b;
    .registers 5

    .line 1
    iget-object v0, p0, Li0/v$h;->o:Lb0/b;

    if-nez v0, :cond_18

    .line 2
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getMandatorySystemGestureInsets()Landroid/graphics/Insets;

    move-result-object v0

    .line 4
    iget v1, v0, Landroid/graphics/Insets;->left:I

    iget v2, v0, Landroid/graphics/Insets;->top:I

    iget v3, v0, Landroid/graphics/Insets;->right:I

    iget v0, v0, Landroid/graphics/Insets;->bottom:I

    invoke-static {v1, v2, v3, v0}, Lb0/b;->a(IIII)Lb0/b;

    move-result-object v0

    .line 5
    iput-object v0, p0, Li0/v$h;->o:Lb0/b;

    .line 6
    :cond_18
    iget-object v0, p0, Li0/v$h;->o:Lb0/b;

    return-object v0
.end method

.method public h()Lb0/b;
    .registers 5

    .line 1
    iget-object v0, p0, Li0/v$h;->n:Lb0/b;

    if-nez v0, :cond_18

    .line 2
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemGestureInsets()Landroid/graphics/Insets;

    move-result-object v0

    .line 3
    iget v1, v0, Landroid/graphics/Insets;->left:I

    iget v2, v0, Landroid/graphics/Insets;->top:I

    iget v3, v0, Landroid/graphics/Insets;->right:I

    iget v0, v0, Landroid/graphics/Insets;->bottom:I

    invoke-static {v1, v2, v3, v0}, Lb0/b;->a(IIII)Lb0/b;

    move-result-object v0

    .line 4
    iput-object v0, p0, Li0/v$h;->n:Lb0/b;

    .line 5
    :cond_18
    iget-object v0, p0, Li0/v$h;->n:Lb0/b;

    return-object v0
.end method

.method public j(IIII)Li0/v;
    .registers 6

    .line 1
    iget-object v0, p0, Li0/v$e;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/view/WindowInsets;->inset(IIII)Landroid/view/WindowInsets;

    move-result-object p1

    invoke-static {p1}, Li0/v;->i(Landroid/view/WindowInsets;)Li0/v;

    move-result-object p1

    return-object p1
.end method

.method public o(Lb0/b;)V
    .registers 2

    return-void
.end method

###### Class i0.v.i (i0.v$i)
.class public Li0/v$i;
.super Li0/v$h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "i"
.end annotation


# static fields
.field public static final p:Li0/v;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    sget-object v0, Landroid/view/WindowInsets;->CONSUMED:Landroid/view/WindowInsets;

    invoke-static {v0}, Li0/v;->i(Landroid/view/WindowInsets;)Li0/v;

    move-result-object v0

    sput-object v0, Li0/v$i;->p:Li0/v;

    return-void
.end method

.method public constructor <init>(Li0/v;Landroid/view/WindowInsets;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Li0/v$h;-><init>(Li0/v;Landroid/view/WindowInsets;)V

    return-void
.end method


# virtual methods
.method public final d(Landroid/view/View;)V
    .registers 2

    return-void
.end method

###### Class i0.v.j (i0.v$j)
.class public Li0/v$j;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "j"
.end annotation


# static fields
.field public static final b:Li0/v;


# instance fields
.field public final a:Li0/v;


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_c

    .line 2
    new-instance v0, Li0/v$c;

    invoke-direct {v0}, Li0/v$c;-><init>()V

    goto :goto_1b

    :cond_c
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_16

    .line 3
    new-instance v0, Li0/v$b;

    invoke-direct {v0}, Li0/v$b;-><init>()V

    goto :goto_1b

    .line 4
    :cond_16
    new-instance v0, Li0/v$a;

    invoke-direct {v0}, Li0/v$a;-><init>()V

    .line 5
    :goto_1b
    invoke-virtual {v0}, Li0/v$d;->b()Li0/v;

    move-result-object v0

    .line 6
    iget-object v0, v0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->a()Li0/v;

    move-result-object v0

    .line 7
    iget-object v0, v0, Li0/v;->a:Li0/v$j;

    invoke-virtual {v0}, Li0/v$j;->b()Li0/v;

    move-result-object v0

    .line 8
    invoke-virtual {v0}, Li0/v;->a()Li0/v;

    move-result-object v0

    sput-object v0, Li0/v$j;->b:Li0/v;

    return-void
.end method

.method public constructor <init>(Li0/v;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Li0/v$j;->a:Li0/v;

    return-void
.end method


# virtual methods
.method public a()Li0/v;
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$j;->a:Li0/v;

    return-object v0
.end method

.method public b()Li0/v;
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$j;->a:Li0/v;

    return-object v0
.end method

.method public c()Li0/v;
    .registers 2

    .line 1
    iget-object v0, p0, Li0/v$j;->a:Li0/v;

    return-object v0
.end method

.method public d(Landroid/view/View;)V
    .registers 2

    return-void
.end method

.method public e()Li0/d;
    .registers 2

    const/4 v0, 0x0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 6

    const/4 v0, 0x1

    if-ne p0, p1, :cond_4

    return v0

    .line 1
    :cond_4
    instance-of v1, p1, Li0/v$j;

    const/4 v2, 0x0

    if-nez v1, :cond_a

    return v2

    .line 2
    :cond_a
    check-cast p1, Li0/v$j;

    .line 3
    invoke-virtual {p0}, Li0/v$j;->l()Z

    move-result v1

    invoke-virtual {p1}, Li0/v$j;->l()Z

    move-result v3

    if-ne v1, v3, :cond_4b

    .line 4
    invoke-virtual {p0}, Li0/v$j;->k()Z

    move-result v1

    invoke-virtual {p1}, Li0/v$j;->k()Z

    move-result v3

    if-ne v1, v3, :cond_4b

    .line 5
    invoke-virtual {p0}, Li0/v$j;->i()Lb0/b;

    move-result-object v1

    invoke-virtual {p1}, Li0/v$j;->i()Lb0/b;

    move-result-object v3

    .line 6
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4b

    .line 7
    invoke-virtual {p0}, Li0/v$j;->g()Lb0/b;

    move-result-object v1

    invoke-virtual {p1}, Li0/v$j;->g()Lb0/b;

    move-result-object v3

    .line 8
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4b

    .line 9
    invoke-virtual {p0}, Li0/v$j;->e()Li0/d;

    move-result-object v1

    invoke-virtual {p1}, Li0/v$j;->e()Li0/d;

    move-result-object p1

    .line 10
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4b

    goto :goto_4c

    :cond_4b
    move v0, v2

    :goto_4c
    return v0
.end method

.method public f()Lb0/b;
    .registers 2

    .line 1
    invoke-virtual {p0}, Li0/v$j;->i()Lb0/b;

    move-result-object v0

    return-object v0
.end method

.method public g()Lb0/b;
    .registers 2

    .line 1
    sget-object v0, Lb0/b;->e:Lb0/b;

    return-object v0
.end method

.method public h()Lb0/b;
    .registers 2

    .line 1
    invoke-virtual {p0}, Li0/v$j;->i()Lb0/b;

    move-result-object v0

    return-object v0
.end method

.method public hashCode()I
    .registers 4

    const/4 v0, 0x5

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    invoke-virtual {p0}, Li0/v$j;->l()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    invoke-virtual {p0}, Li0/v$j;->k()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    invoke-virtual {p0}, Li0/v$j;->i()Lb0/b;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 2
    invoke-virtual {p0}, Li0/v$j;->g()Lb0/b;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    invoke-virtual {p0}, Li0/v$j;->e()Li0/d;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public i()Lb0/b;
    .registers 2

    .line 1
    sget-object v0, Lb0/b;->e:Lb0/b;

    return-object v0
.end method

.method public j(IIII)Li0/v;
    .registers 5

    .line 1
    sget-object p1, Li0/v$j;->b:Li0/v;

    return-object p1
.end method

.method public k()Z
    .registers 2

    const/4 v0, 0x0

    return v0
.end method

.method public l()Z
    .registers 2

    const/4 v0, 0x0

    return v0
.end method

.method public m([Lb0/b;)V
    .registers 2

    return-void
.end method

.method public n(Li0/v;)V
    .registers 2

    return-void
.end method

.method public o(Lb0/b;)V
    .registers 2

    return-void
.end method
