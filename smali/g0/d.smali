###### Class g0.d (g0.d)
.class public final Lg0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg0/d$a;,
        Lg0/d$b;,
        Lg0/d$d;,
        Lg0/d$c;
    }
.end annotation


# static fields
.field public static final a:Lg0/c;

.field public static final b:Lg0/c;

.field public static final c:Lg0/c;

.field public static final d:Lg0/c;


# direct methods
.method public static constructor <clinit>()V
    .registers 4

    .line 1
    new-instance v0, Lg0/d$d;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg0/d$d;-><init>(Lg0/d$b;Z)V

    sput-object v0, Lg0/d;->a:Lg0/c;

    .line 2
    new-instance v0, Lg0/d$d;

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lg0/d$d;-><init>(Lg0/d$b;Z)V

    sput-object v0, Lg0/d;->b:Lg0/c;

    .line 3
    new-instance v0, Lg0/d$d;

    sget-object v1, Lg0/d$a;->a:Lg0/d$a;

    invoke-direct {v0, v1, v2}, Lg0/d$d;-><init>(Lg0/d$b;Z)V

    sput-object v0, Lg0/d;->c:Lg0/c;

    .line 4
    new-instance v0, Lg0/d$d;

    invoke-direct {v0, v1, v3}, Lg0/d$d;-><init>(Lg0/d$b;Z)V

    sput-object v0, Lg0/d;->d:Lg0/c;

    return-void
.end method

###### Class g0.d.a (g0.d$a)
.class public Lg0/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg0/d$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final a:Lg0/d$a;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Lg0/d$a;

    invoke-direct {v0}, Lg0/d$a;-><init>()V

    sput-object v0, Lg0/d$a;->a:Lg0/d$a;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/CharSequence;II)I
    .registers 7

    add-int/2addr p3, p2

    const/4 v0, 0x2

    move v1, v0

    :goto_3
    if-ge p2, p3, :cond_23

    if-ne v1, v0, :cond_23

    .line 1
    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->getDirectionality(C)B

    move-result v1

    sget-object v2, Lg0/d;->a:Lg0/c;

    const/4 v2, 0x1

    if-eqz v1, :cond_1f

    if-eq v1, v2, :cond_1d

    if-eq v1, v0, :cond_1d

    packed-switch v1, :pswitch_data_24

    move v1, v0

    goto :goto_20

    :cond_1d
    :pswitch_1d
    const/4 v1, 0x0

    goto :goto_20

    :cond_1f
    :pswitch_1f
    move v1, v2

    :goto_20
    add-int/lit8 p2, p2, 0x1

    goto :goto_3

    :cond_23
    return v1

    :pswitch_data_24
    .packed-switch 0xe
        :pswitch_1f
        :pswitch_1f
        :pswitch_1d
        :pswitch_1d
    .end packed-switch
.end method

###### Class g0.d.b (g0.d$b)
.class public interface abstract Lg0/d$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation


# virtual methods
.method public abstract a(Ljava/lang/CharSequence;II)I
.end method

###### Class g0.d.c (g0.d$c)
.class public abstract Lg0/d$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg0/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation


# instance fields
.field public final a:Lg0/d$b;


# direct methods
.method public constructor <init>(Lg0/d$b;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lg0/d$c;->a:Lg0/d$b;

    return-void
.end method


# virtual methods
.method public abstract a()Z
.end method

.method public b(Ljava/lang/CharSequence;II)Z
    .registers 5

    if-ltz p2, :cond_24

    if-ltz p3, :cond_24

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    sub-int/2addr v0, p3

    if-lt v0, p2, :cond_24

    .line 2
    iget-object v0, p0, Lg0/d$c;->a:Lg0/d$b;

    if-nez v0, :cond_14

    .line 3
    invoke-virtual {p0}, Lg0/d$c;->a()Z

    move-result p1

    return p1

    .line 4
    :cond_14
    invoke-interface {v0, p1, p2, p3}, Lg0/d$b;->a(Ljava/lang/CharSequence;II)I

    move-result p1

    const/4 p2, 0x1

    if-eqz p1, :cond_23

    if-eq p1, p2, :cond_22

    .line 5
    invoke-virtual {p0}, Lg0/d$c;->a()Z

    move-result p2

    goto :goto_23

    :cond_22
    const/4 p2, 0x0

    :cond_23
    :goto_23
    return p2

    .line 6
    :cond_24
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

###### Class g0.d.C0052d (g0.d$d)
.class public Lg0/d$d;
.super Lg0/d$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final b:Z


# direct methods
.method public constructor <init>(Lg0/d$b;Z)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Lg0/d$c;-><init>(Lg0/d$b;)V

    .line 2
    iput-boolean p2, p0, Lg0/d$d;->b:Z

    return-void
.end method


# virtual methods
.method public a()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lg0/d$d;->b:Z

    return v0
.end method
