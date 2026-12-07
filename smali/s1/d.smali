###### Class s1.d (s1.d)
.class public interface abstract Ls1/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls1/d$d;,
        Ls1/d$b;,
        Ls1/d$c;,
        Ls1/d$e;
    }
.end annotation


# virtual methods
.method public abstract a()V
.end method

.method public abstract b()V
.end method

.method public abstract getCircularRevealScrimColor()I
.end method

.method public abstract getRevealInfo()Ls1/d$e;
.end method

.method public abstract setCircularRevealOverlayDrawable(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract setCircularRevealScrimColor(I)V
.end method

.method public abstract setRevealInfo(Ls1/d$e;)V
.end method

###### Class s1.d.a (s1.d$a)
.class public synthetic Ls1/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation

###### Class s1.d.b (s1.d$b)
.class public Ls1/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/TypeEvaluator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/animation/TypeEvaluator<",
        "Ls1/d$e;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Landroid/animation/TypeEvaluator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/animation/TypeEvaluator<",
            "Ls1/d$e;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ls1/d$e;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Ls1/d$b;

    invoke-direct {v0}, Ls1/d$b;-><init>()V

    sput-object v0, Ls1/d$b;->b:Landroid/animation/TypeEvaluator;

    return-void
.end method

.method public constructor <init>()V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ls1/d$e;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ls1/d$e;-><init>(Ls1/d$a;)V

    iput-object v0, p0, Ls1/d$b;->a:Ls1/d$e;

    return-void
.end method


# virtual methods
.method public evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 8

    .line 1
    check-cast p2, Ls1/d$e;

    check-cast p3, Ls1/d$e;

    .line 2
    iget-object v0, p0, Ls1/d$b;->a:Ls1/d$e;

    iget v1, p2, Ls1/d$e;->a:F

    iget v2, p3, Ls1/d$e;->a:F

    .line 3
    invoke-static {v1, v2, p1}, Lz1/q;->m(FFF)F

    move-result v1

    iget v2, p2, Ls1/d$e;->b:F

    iget v3, p3, Ls1/d$e;->b:F

    .line 4
    invoke-static {v2, v3, p1}, Lz1/q;->m(FFF)F

    move-result v2

    iget p2, p2, Ls1/d$e;->c:F

    iget p3, p3, Ls1/d$e;->c:F

    .line 5
    invoke-static {p2, p3, p1}, Lz1/q;->m(FFF)F

    move-result p1

    .line 6
    iput v1, v0, Ls1/d$e;->a:F

    .line 7
    iput v2, v0, Ls1/d$e;->b:F

    .line 8
    iput p1, v0, Ls1/d$e;->c:F

    .line 9
    iget-object p1, p0, Ls1/d$b;->a:Ls1/d$e;

    return-object p1
.end method

###### Class s1.d.c (s1.d$c)
.class public Ls1/d$c;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Ls1/d;",
        "Ls1/d$e;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Ls1/d;",
            "Ls1/d$e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Ls1/d$c;

    const-string v1, "circularReveal"

    invoke-direct {v0, v1}, Ls1/d$c;-><init>(Ljava/lang/String;)V

    sput-object v0, Ls1/d$c;->a:Landroid/util/Property;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    .line 1
    const-class v0, Ls1/d$e;

    invoke-direct {p0, v0, p1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 1
    check-cast p1, Ls1/d;

    .line 2
    invoke-interface {p1}, Ls1/d;->getRevealInfo()Ls1/d$e;

    move-result-object p1

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 3

    .line 1
    check-cast p1, Ls1/d;

    check-cast p2, Ls1/d$e;

    .line 2
    invoke-interface {p1, p2}, Ls1/d;->setRevealInfo(Ls1/d$e;)V

    return-void
.end method

###### Class s1.d.C0078d (s1.d$d)
.class public Ls1/d$d;
.super Landroid/util/Property;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Ls1/d;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Ls1/d;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    .line 1
    new-instance v0, Ls1/d$d;

    const-string v1, "circularRevealScrimColor"

    invoke-direct {v0, v1}, Ls1/d$d;-><init>(Ljava/lang/String;)V

    sput-object v0, Ls1/d$d;->a:Landroid/util/Property;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    .line 1
    const-class v0, Ljava/lang/Integer;

    invoke-direct {p0, v0, p1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2

    .line 1
    check-cast p1, Ls1/d;

    .line 2
    invoke-interface {p1}, Ls1/d;->getCircularRevealScrimColor()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 3

    .line 1
    check-cast p1, Ls1/d;

    check-cast p2, Ljava/lang/Integer;

    .line 2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-interface {p1, p2}, Ls1/d;->setCircularRevealScrimColor(I)V

    return-void
.end method

###### Class s1.d.e (s1.d$e)
.class public Ls1/d$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public a:F

.field public b:F

.field public c:F


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(FFF)V
    .registers 4

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Ls1/d$e;->a:F

    .line 5
    iput p2, p0, Ls1/d$e;->b:F

    .line 6
    iput p3, p0, Ls1/d$e;->c:F

    return-void
.end method

.method public constructor <init>(Ls1/d$a;)V
    .registers 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
