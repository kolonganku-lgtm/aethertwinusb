###### Class b2.o (b2.o)
.class public final Lb2/o;
.super Lb2/c;
.source "SourceFile"


# instance fields
.field public g:I

.field public h:I

.field public i:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 13

    .line 1
    sget v0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->p:I

    const v0, 0x7f1102b9

    const v1, 0x7f040254

    .line 2
    invoke-direct {p0, p1, p2, v1, v0}, Lb2/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    sget-object v8, Lh1/a;->o:[I

    const/4 v9, 0x0

    new-array v7, v9, [I

    .line 4
    invoke-static {p1, p2, v1, v0}, Lz1/p;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const v5, 0x7f040254

    const v6, 0x7f1102b9

    move-object v2, p1

    move-object v3, p2

    move-object v4, v8

    .line 5
    invoke-static/range {v2 .. v7}, Lz1/p;->b(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 6
    invoke-virtual {p1, p2, v8, v1, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x1

    .line 7
    invoke-virtual {p1, v9, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, p0, Lb2/o;->g:I

    .line 8
    invoke-virtual {p1, p2, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, p0, Lb2/o;->h:I

    .line 9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 10
    invoke-virtual {p0}, Lb2/o;->a()V

    .line 11
    iget p1, p0, Lb2/o;->h:I

    if-ne p1, p2, :cond_3b

    move v9, p2

    :cond_3b
    iput-boolean v9, p0, Lb2/o;->i:Z

    return-void
.end method


# virtual methods
.method public a()V
    .registers 3

    .line 1
    iget v0, p0, Lb2/o;->g:I

    if-nez v0, :cond_1f

    .line 2
    iget v0, p0, Lb2/c;->b:I

    if-gtz v0, :cond_17

    .line 3
    iget-object v0, p0, Lb2/c;->c:[I

    array-length v0, v0

    const/4 v1, 0x3

    if-lt v0, v1, :cond_f

    goto :goto_1f

    .line 4
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Contiguous indeterminate animation must be used with 3 or more indicator colors."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 5
    :cond_17
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Rounded corners are not supported in contiguous indeterminate animation."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1f
    :goto_1f
    return-void
.end method
