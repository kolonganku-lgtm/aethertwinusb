###### Class z1.n (z1.n)
.class public Lz1/n;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz1/n$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/text/TextPaint;

.field public final b:Lk/c;

.field public c:F

.field public d:Z

.field public e:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lz1/n$b;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ld2/f;


# direct methods
.method public constructor <init>(Lz1/n$b;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroid/text/TextPaint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    iput-object v0, p0, Lz1/n;->a:Landroid/text/TextPaint;

    .line 3
    new-instance v0, Lz1/n$a;

    invoke-direct {v0, p0}, Lz1/n$a;-><init>(Lz1/n;)V

    iput-object v0, p0, Lz1/n;->b:Lk/c;

    .line 4
    iput-boolean v1, p0, Lz1/n;->d:Z

    .line 5
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lz1/n;->e:Ljava/lang/ref/WeakReference;

    .line 6
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lz1/n;->e:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)F
    .registers 5

    .line 1
    iget-boolean v0, p0, Lz1/n;->d:Z

    if-nez v0, :cond_7

    .line 2
    iget p1, p0, Lz1/n;->c:F

    return p1

    :cond_7
    const/4 v0, 0x0

    if-nez p1, :cond_c

    const/4 p1, 0x0

    goto :goto_16

    .line 3
    :cond_c
    iget-object v1, p0, Lz1/n;->a:Landroid/text/TextPaint;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {v1, p1, v0, v2}, Landroid/text/TextPaint;->measureText(Ljava/lang/CharSequence;II)F

    move-result p1

    .line 4
    :goto_16
    iput p1, p0, Lz1/n;->c:F

    .line 5
    iput-boolean v0, p0, Lz1/n;->d:Z

    return p1
.end method

.method public b(Ld2/f;Landroid/content/Context;)V
    .registers 5

    .line 1
    iget-object v0, p0, Lz1/n;->f:Ld2/f;

    if-eq v0, p1, :cond_3f

    .line 2
    iput-object p1, p0, Lz1/n;->f:Ld2/f;

    if-eqz p1, :cond_2b

    .line 3
    iget-object v0, p0, Lz1/n;->a:Landroid/text/TextPaint;

    iget-object v1, p0, Lz1/n;->b:Lk/c;

    invoke-virtual {p1, p2, v0, v1}, Ld2/f;->f(Landroid/content/Context;Landroid/text/TextPaint;Lk/c;)V

    .line 4
    iget-object v0, p0, Lz1/n;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz1/n$b;

    if-eqz v0, :cond_21

    .line 5
    iget-object v1, p0, Lz1/n;->a:Landroid/text/TextPaint;

    invoke-interface {v0}, Lz1/n$b;->getState()[I

    move-result-object v0

    iput-object v0, v1, Landroid/text/TextPaint;->drawableState:[I

    .line 6
    :cond_21
    iget-object v0, p0, Lz1/n;->a:Landroid/text/TextPaint;

    iget-object v1, p0, Lz1/n;->b:Lk/c;

    invoke-virtual {p1, p2, v0, v1}, Ld2/f;->e(Landroid/content/Context;Landroid/text/TextPaint;Lk/c;)V

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lz1/n;->d:Z

    .line 8
    :cond_2b
    iget-object p1, p0, Lz1/n;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lz1/n$b;

    if-eqz p1, :cond_3f

    .line 9
    invoke-interface {p1}, Lz1/n$b;->a()V

    .line 10
    invoke-interface {p1}, Lz1/n$b;->getState()[I

    move-result-object p2

    invoke-interface {p1, p2}, Lz1/n$b;->onStateChange([I)Z

    :cond_3f
    return-void
.end method

###### Class z1.n.a (z1.n$a)
.class public Lz1/n$a;
.super Lk/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lz1/n;


# direct methods
.method public constructor <init>(Lz1/n;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lz1/n$a;->a:Lz1/n;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lk/c;-><init>(I)V

    return-void
.end method


# virtual methods
.method public c(I)V
    .registers 3

    .line 1
    iget-object p1, p0, Lz1/n$a;->a:Lz1/n;

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p1, Lz1/n;->d:Z

    .line 3
    iget-object p1, p1, Lz1/n;->e:Ljava/lang/ref/WeakReference;

    .line 4
    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lz1/n$b;

    if-eqz p1, :cond_12

    .line 5
    invoke-interface {p1}, Lz1/n$b;->a()V

    :cond_12
    return-void
.end method

.method public d(Landroid/graphics/Typeface;Z)V
    .registers 3

    if-eqz p2, :cond_3

    return-void

    .line 1
    :cond_3
    iget-object p1, p0, Lz1/n$a;->a:Lz1/n;

    const/4 p2, 0x1

    .line 2
    iput-boolean p2, p1, Lz1/n;->d:Z

    .line 3
    iget-object p1, p1, Lz1/n;->e:Ljava/lang/ref/WeakReference;

    .line 4
    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lz1/n$b;

    if-eqz p1, :cond_15

    .line 5
    invoke-interface {p1}, Lz1/n$b;->a()V

    :cond_15
    return-void
.end method

###### Class z1.n.b (z1.n$b)
.class public interface abstract Lz1/n$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation


# virtual methods
.method public abstract a()V
.end method

.method public abstract getState()[I
.end method

.method public abstract onStateChange([I)Z
.end method
