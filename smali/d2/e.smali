###### Class d2.e (d2.e)
.class public Ld2/e;
.super Lk/c;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroid/text/TextPaint;

.field public final synthetic b:Lk/c;

.field public final synthetic c:Ld2/f;


# direct methods
.method public constructor <init>(Ld2/f;Landroid/text/TextPaint;Lk/c;)V
    .registers 4

    .line 1
    iput-object p1, p0, Ld2/e;->c:Ld2/f;

    iput-object p2, p0, Ld2/e;->a:Landroid/text/TextPaint;

    iput-object p3, p0, Ld2/e;->b:Lk/c;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lk/c;-><init>(I)V

    return-void
.end method


# virtual methods
.method public c(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Ld2/e;->b:Lk/c;

    invoke-virtual {v0, p1}, Lk/c;->c(I)V

    return-void
.end method

.method public d(Landroid/graphics/Typeface;Z)V
    .registers 5

    .line 1
    iget-object v0, p0, Ld2/e;->c:Ld2/f;

    iget-object v1, p0, Ld2/e;->a:Landroid/text/TextPaint;

    invoke-virtual {v0, v1, p1}, Ld2/f;->g(Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    .line 2
    iget-object v0, p0, Ld2/e;->b:Lk/c;

    invoke-virtual {v0, p1, p2}, Lk/c;->d(Landroid/graphics/Typeface;Z)V

    return-void
.end method
