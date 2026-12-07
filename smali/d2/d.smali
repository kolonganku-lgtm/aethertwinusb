###### Class d2.d (d2.d)
.class public Ld2/d;
.super La0/b$a;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lk/c;

.field public final synthetic b:Ld2/f;


# direct methods
.method public constructor <init>(Ld2/f;Lk/c;)V
    .registers 3

    .line 1
    iput-object p1, p0, Ld2/d;->b:Ld2/f;

    iput-object p2, p0, Ld2/d;->a:Lk/c;

    invoke-direct {p0}, La0/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public d(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Ld2/d;->b:Ld2/f;

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, v0, Ld2/f;->m:Z

    .line 3
    iget-object v0, p0, Ld2/d;->a:Lk/c;

    invoke-virtual {v0, p1}, Lk/c;->c(I)V

    return-void
.end method

.method public e(Landroid/graphics/Typeface;)V
    .registers 4

    .line 1
    iget-object v0, p0, Ld2/d;->b:Ld2/f;

    iget v1, v0, Ld2/f;->d:I

    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    .line 2
    iput-object p1, v0, Ld2/f;->n:Landroid/graphics/Typeface;

    .line 3
    iget-object p1, p0, Ld2/d;->b:Ld2/f;

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p1, Ld2/f;->m:Z

    .line 5
    iget-object v0, p0, Ld2/d;->a:Lk/c;

    .line 6
    iget-object p1, p1, Ld2/f;->n:Landroid/graphics/Typeface;

    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, p1, v1}, Lk/c;->d(Landroid/graphics/Typeface;Z)V

    return-void
.end method
