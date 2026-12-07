###### Class w1.a (w1.a)
.class public Lw1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public final b:I

.field public final c:I

.field public final d:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7f040158

    const/4 v1, 0x0

    .line 2
    invoke-static {p1, v0, v1}, Ld2/b;->b(Landroid/content/Context;IZ)Z

    move-result v0

    iput-boolean v0, p0, Lw1/a;->a:Z

    const v0, 0x7f040157

    .line 3
    invoke-static {p1, v0, v1}, Lu0/a;->c(Landroid/content/Context;II)I

    move-result v0

    iput v0, p0, Lw1/a;->b:I

    const v0, 0x7f0400e6

    .line 4
    invoke-static {p1, v0, v1}, Lu0/a;->c(Landroid/content/Context;II)I

    move-result v0

    iput v0, p0, Lw1/a;->c:I

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    iput p1, p0, Lw1/a;->d:F

    return-void
.end method
