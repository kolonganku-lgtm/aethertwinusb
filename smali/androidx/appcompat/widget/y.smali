###### Class androidx.appcompat.widget.y (androidx.appcompat.widget.y)
.class public Landroidx/appcompat/widget/y;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/widget/TextView;

.field public b:Landroidx/appcompat/widget/z0;

.field public c:Landroidx/appcompat/widget/z0;

.field public d:Landroidx/appcompat/widget/z0;

.field public e:Landroidx/appcompat/widget/z0;

.field public f:Landroidx/appcompat/widget/z0;

.field public g:Landroidx/appcompat/widget/z0;

.field public h:Landroidx/appcompat/widget/z0;

.field public final i:Landroidx/appcompat/widget/b0;

.field public j:I

.field public k:I

.field public l:Landroid/graphics/Typeface;

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/appcompat/widget/y;->j:I

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Landroidx/appcompat/widget/y;->k:I

    .line 4
    iput-object p1, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    .line 5
    new-instance v0, Landroidx/appcompat/widget/b0;

    invoke-direct {v0, p1}, Landroidx/appcompat/widget/b0;-><init>(Landroid/widget/TextView;)V

    iput-object v0, p0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    return-void
.end method

.method public static c(Landroid/content/Context;Landroidx/appcompat/widget/j;I)Landroidx/appcompat/widget/z0;
    .registers 3

    .line 1
    invoke-virtual {p1, p0, p2}, Landroidx/appcompat/widget/j;->d(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object p0

    if-eqz p0, :cond_11

    .line 2
    new-instance p1, Landroidx/appcompat/widget/z0;

    invoke-direct {p1}, Landroidx/appcompat/widget/z0;-><init>()V

    const/4 p2, 0x1

    .line 3
    iput-boolean p2, p1, Landroidx/appcompat/widget/z0;->d:Z

    .line 4
    iput-object p0, p1, Landroidx/appcompat/widget/z0;->a:Landroid/content/res/ColorStateList;

    return-object p1

    :cond_11
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/z0;)V
    .registers 4

    if-eqz p1, :cond_d

    if-eqz p2, :cond_d

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getDrawableState()[I

    move-result-object v0

    invoke-static {p1, p2, v0}, Landroidx/appcompat/widget/j;->f(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/z0;[I)V

    :cond_d
    return-void
.end method

.method public b()V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->b:Landroidx/appcompat/widget/z0;

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-nez v0, :cond_12

    iget-object v0, p0, Landroidx/appcompat/widget/y;->c:Landroidx/appcompat/widget/z0;

    if-nez v0, :cond_12

    iget-object v0, p0, Landroidx/appcompat/widget/y;->d:Landroidx/appcompat/widget/z0;

    if-nez v0, :cond_12

    iget-object v0, p0, Landroidx/appcompat/widget/y;->e:Landroidx/appcompat/widget/z0;

    if-eqz v0, :cond_36

    .line 2
    :cond_12
    iget-object v0, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 3
    aget-object v3, v0, v2

    iget-object v4, p0, Landroidx/appcompat/widget/y;->b:Landroidx/appcompat/widget/z0;

    invoke-virtual {p0, v3, v4}, Landroidx/appcompat/widget/y;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/z0;)V

    const/4 v3, 0x1

    .line 4
    aget-object v3, v0, v3

    iget-object v4, p0, Landroidx/appcompat/widget/y;->c:Landroidx/appcompat/widget/z0;

    invoke-virtual {p0, v3, v4}, Landroidx/appcompat/widget/y;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/z0;)V

    .line 5
    aget-object v3, v0, v1

    iget-object v4, p0, Landroidx/appcompat/widget/y;->d:Landroidx/appcompat/widget/z0;

    invoke-virtual {p0, v3, v4}, Landroidx/appcompat/widget/y;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/z0;)V

    const/4 v3, 0x3

    .line 6
    aget-object v0, v0, v3

    iget-object v3, p0, Landroidx/appcompat/widget/y;->e:Landroidx/appcompat/widget/z0;

    invoke-virtual {p0, v0, v3}, Landroidx/appcompat/widget/y;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/z0;)V

    .line 7
    :cond_36
    iget-object v0, p0, Landroidx/appcompat/widget/y;->f:Landroidx/appcompat/widget/z0;

    if-nez v0, :cond_3e

    iget-object v0, p0, Landroidx/appcompat/widget/y;->g:Landroidx/appcompat/widget/z0;

    if-eqz v0, :cond_52

    .line 8
    :cond_3e
    iget-object v0, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 9
    aget-object v2, v0, v2

    iget-object v3, p0, Landroidx/appcompat/widget/y;->f:Landroidx/appcompat/widget/z0;

    invoke-virtual {p0, v2, v3}, Landroidx/appcompat/widget/y;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/z0;)V

    .line 10
    aget-object v0, v0, v1

    iget-object v1, p0, Landroidx/appcompat/widget/y;->g:Landroidx/appcompat/widget/z0;

    invoke-virtual {p0, v0, v1}, Landroidx/appcompat/widget/y;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/z0;)V

    :cond_52
    return-void
.end method

.method public d()Z
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 2
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->i()Z

    move-result v1

    if-eqz v1, :cond_e

    iget v0, v0, Landroidx/appcompat/widget/b0;->a:I

    if-eqz v0, :cond_e

    const/4 v0, 0x1

    goto :goto_f

    :cond_e
    const/4 v0, 0x0

    :goto_f
    return v0
.end method

.method public e(Landroid/util/AttributeSet;I)V
    .registers 25
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    move/from16 v9, p2

    .line 1
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getContext()Landroid/content/Context;

    move-result-object v10

    .line 2
    invoke-static {}, Landroidx/appcompat/widget/j;->a()Landroidx/appcompat/widget/j;

    move-result-object v11

    .line 3
    sget-object v3, Ld/b;->h:[I

    const/4 v12, 0x0

    invoke-static {v10, v8, v3, v9, v12}, Landroidx/appcompat/widget/b1;->q(Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/b1;

    move-result-object v13

    .line 4
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getContext()Landroid/content/Context;

    move-result-object v2

    .line 5
    iget-object v5, v13, Landroidx/appcompat/widget/b1;->b:Landroid/content/res/TypedArray;

    const/4 v7, 0x0

    move-object/from16 v4, p1

    move/from16 v6, p2

    .line 6
    invoke-static/range {v1 .. v7}, Li0/o;->o(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    const/4 v14, -0x1

    .line 7
    invoke-virtual {v13, v12, v14}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v1

    const/4 v15, 0x3

    .line 8
    invoke-virtual {v13, v15}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v2

    if-eqz v2, :cond_3d

    .line 9
    invoke-virtual {v13, v15, v12}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v2

    .line 10
    invoke-static {v10, v11, v2}, Landroidx/appcompat/widget/y;->c(Landroid/content/Context;Landroidx/appcompat/widget/j;I)Landroidx/appcompat/widget/z0;

    move-result-object v2

    iput-object v2, v0, Landroidx/appcompat/widget/y;->b:Landroidx/appcompat/widget/z0;

    :cond_3d
    const/4 v7, 0x1

    .line 11
    invoke-virtual {v13, v7}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v2

    if-eqz v2, :cond_4e

    .line 12
    invoke-virtual {v13, v7, v12}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v2

    .line 13
    invoke-static {v10, v11, v2}, Landroidx/appcompat/widget/y;->c(Landroid/content/Context;Landroidx/appcompat/widget/j;I)Landroidx/appcompat/widget/z0;

    move-result-object v2

    iput-object v2, v0, Landroidx/appcompat/widget/y;->c:Landroidx/appcompat/widget/z0;

    :cond_4e
    const/4 v6, 0x4

    .line 14
    invoke-virtual {v13, v6}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v2

    if-eqz v2, :cond_5f

    .line 15
    invoke-virtual {v13, v6, v12}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v2

    .line 16
    invoke-static {v10, v11, v2}, Landroidx/appcompat/widget/y;->c(Landroid/content/Context;Landroidx/appcompat/widget/j;I)Landroidx/appcompat/widget/z0;

    move-result-object v2

    iput-object v2, v0, Landroidx/appcompat/widget/y;->d:Landroidx/appcompat/widget/z0;

    :cond_5f
    const/4 v5, 0x2

    .line 17
    invoke-virtual {v13, v5}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v2

    if-eqz v2, :cond_70

    .line 18
    invoke-virtual {v13, v5, v12}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v2

    .line 19
    invoke-static {v10, v11, v2}, Landroidx/appcompat/widget/y;->c(Landroid/content/Context;Landroidx/appcompat/widget/j;I)Landroidx/appcompat/widget/z0;

    move-result-object v2

    iput-object v2, v0, Landroidx/appcompat/widget/y;->e:Landroidx/appcompat/widget/z0;

    .line 20
    :cond_70
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v4, 0x5

    .line 21
    invoke-virtual {v13, v4}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v3

    if-eqz v3, :cond_83

    .line 22
    invoke-virtual {v13, v4, v12}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v3

    .line 23
    invoke-static {v10, v11, v3}, Landroidx/appcompat/widget/y;->c(Landroid/content/Context;Landroidx/appcompat/widget/j;I)Landroidx/appcompat/widget/z0;

    move-result-object v3

    iput-object v3, v0, Landroidx/appcompat/widget/y;->f:Landroidx/appcompat/widget/z0;

    :cond_83
    const/4 v3, 0x6

    .line 24
    invoke-virtual {v13, v3}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v16

    if-eqz v16, :cond_94

    .line 25
    invoke-virtual {v13, v3, v12}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v4

    .line 26
    invoke-static {v10, v11, v4}, Landroidx/appcompat/widget/y;->c(Landroid/content/Context;Landroidx/appcompat/widget/j;I)Landroidx/appcompat/widget/z0;

    move-result-object v4

    iput-object v4, v0, Landroidx/appcompat/widget/y;->g:Landroidx/appcompat/widget/z0;

    .line 27
    :cond_94
    iget-object v4, v13, Landroidx/appcompat/widget/b1;->b:Landroid/content/res/TypedArray;

    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 28
    iget-object v4, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    .line 29
    invoke-virtual {v4}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    move-result-object v4

    instance-of v4, v4, Landroid/text/method/PasswordTransformationMethod;

    const/16 v13, 0xf

    const/16 v15, 0xe

    if-eq v1, v14, :cond_e8

    .line 30
    sget-object v3, Ld/b;->w:[I

    .line 31
    new-instance v5, Landroidx/appcompat/widget/b1;

    invoke-virtual {v10, v1, v3}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v1

    invoke-direct {v5, v10, v1}, Landroidx/appcompat/widget/b1;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    if-nez v4, :cond_c1

    .line 32
    invoke-virtual {v5, v15}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v3

    if-eqz v3, :cond_c1

    .line 33
    invoke-virtual {v5, v15, v12}, Landroidx/appcompat/widget/b1;->a(IZ)Z

    move-result v3

    const/16 v19, 0x1

    goto :goto_c4

    :cond_c1
    move v3, v12

    move/from16 v19, v3

    .line 34
    :goto_c4
    invoke-virtual {v0, v10, v5}, Landroidx/appcompat/widget/y;->m(Landroid/content/Context;Landroidx/appcompat/widget/b1;)V

    .line 35
    invoke-virtual {v5, v13}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v20

    if-eqz v20, :cond_d4

    .line 36
    invoke-virtual {v5, v13}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v20

    const/16 v6, 0xd

    goto :goto_d8

    :cond_d4
    const/16 v6, 0xd

    const/16 v20, 0x0

    .line 37
    :goto_d8
    invoke-virtual {v5, v6}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v17

    if-eqz v17, :cond_e3

    .line 38
    invoke-virtual {v5, v6}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v5

    goto :goto_e4

    :cond_e3
    const/4 v5, 0x0

    .line 39
    :goto_e4
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_ee

    :cond_e8
    move v3, v12

    move/from16 v19, v3

    const/4 v5, 0x0

    const/16 v20, 0x0

    .line 40
    :goto_ee
    sget-object v1, Ld/b;->w:[I

    .line 41
    new-instance v6, Landroidx/appcompat/widget/b1;

    .line 42
    invoke-virtual {v10, v8, v1, v9, v12}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v1

    invoke-direct {v6, v10, v1}, Landroidx/appcompat/widget/b1;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    if-nez v4, :cond_107

    .line 43
    invoke-virtual {v6, v15}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v21

    if-eqz v21, :cond_107

    .line 44
    invoke-virtual {v6, v15, v12}, Landroidx/appcompat/widget/b1;->a(IZ)Z

    move-result v3

    const/16 v19, 0x1

    .line 45
    :cond_107
    invoke-virtual {v6, v13}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v21

    if-eqz v21, :cond_111

    .line 46
    invoke-virtual {v6, v13}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v20

    :cond_111
    const/16 v13, 0xd

    .line 47
    invoke-virtual {v6, v13}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v17

    if-eqz v17, :cond_11d

    .line 48
    invoke-virtual {v6, v13}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v5

    :cond_11d
    const/16 v7, 0x1c

    if-lt v2, v7, :cond_133

    .line 49
    invoke-virtual {v6, v12}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v2

    if-eqz v2, :cond_133

    .line 50
    invoke-virtual {v6, v12, v14}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v2

    if-nez v2, :cond_133

    .line 51
    iget-object v2, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    const/4 v7, 0x0

    invoke-virtual {v2, v12, v7}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 52
    :cond_133
    invoke-virtual {v0, v10, v6}, Landroidx/appcompat/widget/y;->m(Landroid/content/Context;Landroidx/appcompat/widget/b1;)V

    .line 53
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    if-nez v4, :cond_142

    if-eqz v19, :cond_142

    .line 54
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 55
    :cond_142
    iget-object v1, v0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    if-eqz v1, :cond_157

    .line 56
    iget v2, v0, Landroidx/appcompat/widget/y;->k:I

    if-ne v2, v14, :cond_152

    .line 57
    iget-object v2, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    iget v3, v0, Landroidx/appcompat/widget/y;->j:I

    invoke-virtual {v2, v1, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    goto :goto_157

    .line 58
    :cond_152
    iget-object v2, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_157
    :goto_157
    if-eqz v5, :cond_15e

    .line 59
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setFontVariationSettings(Ljava/lang/String;)Z

    :cond_15e
    if-eqz v20, :cond_169

    .line 60
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-static/range {v20 .. v20}, Landroid/os/LocaleList;->forLanguageTags(Ljava/lang/String;)Landroid/os/LocaleList;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextLocales(Landroid/os/LocaleList;)V

    .line 61
    :cond_169
    iget-object v7, v0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 62
    iget-object v1, v7, Landroidx/appcompat/widget/b0;->j:Landroid/content/Context;

    sget-object v3, Ld/b;->i:[I

    invoke-virtual {v1, v8, v3, v9, v12}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v6

    .line 63
    iget-object v1, v7, Landroidx/appcompat/widget/b0;->i:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getContext()Landroid/content/Context;

    move-result-object v2

    const/16 v19, 0x0

    const/4 v5, 0x6

    const/4 v13, 0x5

    move-object/from16 v4, p1

    const/4 v15, 0x2

    move-object v5, v6

    move-object v14, v6

    const/4 v15, 0x4

    move/from16 v6, p2

    move-object v9, v7

    move/from16 v7, v19

    invoke-static/range {v1 .. v7}, Li0/o;->o(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 64
    invoke-virtual {v14, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_197

    .line 65
    invoke-virtual {v14, v13, v12}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, v9, Landroidx/appcompat/widget/b0;->a:I

    .line 66
    :cond_197
    invoke-virtual {v14, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    const/high16 v2, -0x40800000    # -1.0f

    if-eqz v1, :cond_1a4

    .line 67
    invoke-virtual {v14, v15, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v1

    goto :goto_1a5

    :cond_1a4
    move v1, v2

    :goto_1a5
    const/4 v3, 0x2

    .line 68
    invoke-virtual {v14, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v4

    if-eqz v4, :cond_1b1

    .line 69
    invoke-virtual {v14, v3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v4

    goto :goto_1b2

    :cond_1b1
    move v4, v2

    :goto_1b2
    const/4 v3, 0x1

    .line 70
    invoke-virtual {v14, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    if-eqz v5, :cond_1be

    .line 71
    invoke-virtual {v14, v3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v5

    goto :goto_1bf

    :cond_1be
    move v5, v2

    :goto_1bf
    const/4 v6, 0x3

    .line 72
    invoke-virtual {v14, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v7

    if-eqz v7, :cond_1f6

    .line 73
    invoke-virtual {v14, v6, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v7

    if-lez v7, :cond_1f6

    .line 74
    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    .line 75
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    move-result-object v6

    .line 76
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->length()I

    move-result v7

    .line 77
    new-array v13, v7, [I

    if-lez v7, :cond_1f3

    move v15, v12

    :goto_1dd
    if-ge v15, v7, :cond_1ea

    const/4 v12, -0x1

    .line 78
    invoke-virtual {v6, v15, v12}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v18

    aput v18, v13, v15

    add-int/lit8 v15, v15, 0x1

    const/4 v12, 0x0

    goto :goto_1dd

    .line 79
    :cond_1ea
    invoke-virtual {v9, v13}, Landroidx/appcompat/widget/b0;->b([I)[I

    move-result-object v7

    iput-object v7, v9, Landroidx/appcompat/widget/b0;->f:[I

    .line 80
    invoke-virtual {v9}, Landroidx/appcompat/widget/b0;->h()Z

    .line 81
    :cond_1f3
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 82
    :cond_1f6
    invoke-virtual {v14}, Landroid/content/res/TypedArray;->recycle()V

    .line 83
    invoke-virtual {v9}, Landroidx/appcompat/widget/b0;->i()Z

    move-result v6

    if-eqz v6, :cond_235

    .line 84
    iget v6, v9, Landroidx/appcompat/widget/b0;->a:I

    if-ne v6, v3, :cond_238

    .line 85
    iget-boolean v6, v9, Landroidx/appcompat/widget/b0;->g:Z

    if-nez v6, :cond_231

    .line 86
    iget-object v6, v9, Landroidx/appcompat/widget/b0;->j:Landroid/content/Context;

    .line 87
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v6

    cmpl-float v7, v4, v2

    if-nez v7, :cond_21d

    const/high16 v4, 0x41400000    # 12.0f

    const/4 v7, 0x2

    .line 88
    invoke-static {v7, v4, v6}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v4

    goto :goto_21e

    :cond_21d
    const/4 v7, 0x2

    :goto_21e
    cmpl-float v12, v5, v2

    if-nez v12, :cond_228

    const/high16 v5, 0x42e00000    # 112.0f

    .line 89
    invoke-static {v7, v5, v6}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v5

    :cond_228
    cmpl-float v6, v1, v2

    if-nez v6, :cond_22e

    const/high16 v1, 0x3f800000    # 1.0f

    .line 90
    :cond_22e
    invoke-virtual {v9, v4, v5, v1}, Landroidx/appcompat/widget/b0;->j(FFF)V

    .line 91
    :cond_231
    invoke-virtual {v9}, Landroidx/appcompat/widget/b0;->g()Z

    goto :goto_238

    :cond_235
    const/4 v1, 0x0

    .line 92
    iput v1, v9, Landroidx/appcompat/widget/b0;->a:I

    .line 93
    :cond_238
    :goto_238
    sget-boolean v1, Ll0/b;->b:Z

    if-eqz v1, :cond_277

    .line 94
    iget-object v1, v0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 95
    iget v4, v1, Landroidx/appcompat/widget/b0;->a:I

    if-eqz v4, :cond_277

    .line 96
    iget-object v1, v1, Landroidx/appcompat/widget/b0;->f:[I

    .line 97
    array-length v4, v1

    if-lez v4, :cond_277

    .line 98
    iget-object v4, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v4}, Landroid/widget/TextView;->getAutoSizeStepGranularity()I

    move-result v4

    int-to-float v4, v4

    cmpl-float v2, v4, v2

    if-eqz v2, :cond_271

    .line 99
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    iget-object v2, v0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 100
    iget v2, v2, Landroidx/appcompat/widget/b0;->d:F

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    .line 101
    iget-object v4, v0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 102
    iget v4, v4, Landroidx/appcompat/widget/b0;->e:F

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    .line 103
    iget-object v5, v0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 104
    iget v5, v5, Landroidx/appcompat/widget/b0;->c:F

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    const/4 v6, 0x0

    .line 105
    invoke-virtual {v1, v2, v4, v5, v6}, Landroid/widget/TextView;->setAutoSizeTextTypeUniformWithConfiguration(IIII)V

    goto :goto_277

    :cond_271
    const/4 v6, 0x0

    .line 106
    iget-object v2, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v2, v1, v6}, Landroid/widget/TextView;->setAutoSizeTextTypeUniformWithPresetSizes([II)V

    .line 107
    :cond_277
    :goto_277
    sget-object v1, Ld/b;->i:[I

    .line 108
    invoke-virtual {v10, v8, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v1

    const/16 v2, 0x8

    const/4 v4, -0x1

    .line 109
    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    if-eq v2, v4, :cond_28d

    .line 110
    invoke-virtual {v11, v10, v2}, Landroidx/appcompat/widget/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    const/16 v2, 0xd

    goto :goto_290

    :cond_28d
    const/16 v2, 0xd

    const/4 v7, 0x0

    .line 111
    :goto_290
    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    if-eq v2, v4, :cond_29b

    .line 112
    invoke-virtual {v11, v10, v2}, Landroidx/appcompat/widget/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    goto :goto_29c

    :cond_29b
    const/4 v2, 0x0

    :goto_29c
    const/16 v5, 0x9

    .line 113
    invoke-virtual {v1, v5, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v5

    if-eq v5, v4, :cond_2a9

    .line 114
    invoke-virtual {v11, v10, v5}, Landroidx/appcompat/widget/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    goto :goto_2aa

    :cond_2a9
    const/4 v5, 0x0

    :goto_2aa
    const/4 v6, 0x6

    .line 115
    invoke-virtual {v1, v6, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    if-eq v6, v4, :cond_2b6

    .line 116
    invoke-virtual {v11, v10, v6}, Landroidx/appcompat/widget/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v6

    goto :goto_2b7

    :cond_2b6
    const/4 v6, 0x0

    :goto_2b7
    const/16 v8, 0xa

    .line 117
    invoke-virtual {v1, v8, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    if-eq v8, v4, :cond_2c4

    .line 118
    invoke-virtual {v11, v10, v8}, Landroidx/appcompat/widget/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v8

    goto :goto_2c5

    :cond_2c4
    const/4 v8, 0x0

    :goto_2c5
    const/4 v9, 0x7

    .line 119
    invoke-virtual {v1, v9, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    if-eq v9, v4, :cond_2d1

    .line 120
    invoke-virtual {v11, v10, v9}, Landroidx/appcompat/widget/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    goto :goto_2d2

    :cond_2d1
    const/4 v4, 0x0

    :goto_2d2
    if-nez v8, :cond_329

    if-eqz v4, :cond_2d7

    goto :goto_329

    :cond_2d7
    if-nez v7, :cond_2df

    if-nez v2, :cond_2df

    if-nez v5, :cond_2df

    if-eqz v6, :cond_34c

    .line 121
    :cond_2df
    iget-object v4, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v4}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    move-result-object v4

    const/4 v8, 0x0

    .line 122
    aget-object v9, v4, v8

    if-nez v9, :cond_312

    const/4 v9, 0x2

    aget-object v11, v4, v9

    if-eqz v11, :cond_2f0

    goto :goto_312

    .line 123
    :cond_2f0
    iget-object v4, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v4}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    move-result-object v4

    .line 124
    iget-object v9, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    if-eqz v7, :cond_2fb

    goto :goto_2fd

    .line 125
    :cond_2fb
    aget-object v7, v4, v8

    :goto_2fd
    if-eqz v2, :cond_300

    goto :goto_302

    .line 126
    :cond_300
    aget-object v2, v4, v3

    :goto_302
    if-eqz v5, :cond_305

    goto :goto_308

    :cond_305
    const/4 v3, 0x2

    .line 127
    aget-object v5, v4, v3

    :goto_308
    if-eqz v6, :cond_30b

    goto :goto_30e

    :cond_30b
    const/4 v3, 0x3

    .line 128
    aget-object v6, v4, v3

    .line 129
    :goto_30e
    invoke-virtual {v9, v7, v2, v5, v6}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    goto :goto_34c

    .line 130
    :cond_312
    :goto_312
    iget-object v5, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    const/4 v7, 0x0

    aget-object v8, v4, v7

    if-eqz v2, :cond_31a

    goto :goto_31c

    .line 131
    :cond_31a
    aget-object v2, v4, v3

    :goto_31c
    const/4 v3, 0x2

    aget-object v3, v4, v3

    if-eqz v6, :cond_322

    goto :goto_325

    :cond_322
    const/4 v6, 0x3

    .line 132
    aget-object v6, v4, v6

    .line 133
    :goto_325
    invoke-virtual {v5, v8, v2, v3, v6}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    goto :goto_34c

    .line 134
    :cond_329
    :goto_329
    iget-object v5, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    move-result-object v5

    .line 135
    iget-object v7, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    if-eqz v8, :cond_334

    goto :goto_338

    :cond_334
    const/4 v8, 0x0

    .line 136
    aget-object v9, v5, v8

    move-object v8, v9

    :goto_338
    if-eqz v2, :cond_33b

    goto :goto_33d

    .line 137
    :cond_33b
    aget-object v2, v5, v3

    :goto_33d
    if-eqz v4, :cond_340

    goto :goto_343

    :cond_340
    const/4 v3, 0x2

    .line 138
    aget-object v4, v5, v3

    :goto_343
    if-eqz v6, :cond_346

    goto :goto_349

    :cond_346
    const/4 v3, 0x3

    .line 139
    aget-object v6, v5, v3

    .line 140
    :goto_349
    invoke-virtual {v7, v8, v2, v4, v6}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    :cond_34c
    :goto_34c
    const/16 v2, 0xb

    .line 141
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_376

    .line 142
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_36a

    const/4 v3, 0x0

    .line 143
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    if-eqz v3, :cond_36a

    .line 144
    sget-object v4, Lf/a;->a:Ljava/lang/ThreadLocal;

    .line 145
    invoke-virtual {v10, v3}, Landroid/content/Context;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    if-eqz v3, :cond_36a

    goto :goto_36e

    .line 146
    :cond_36a
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    .line 147
    :goto_36e
    iget-object v2, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    .line 148
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setCompoundDrawableTintList(Landroid/content/res/ColorStateList;)V

    :cond_376
    const/16 v2, 0xc

    .line 150
    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_391

    const/4 v3, -0x1

    .line 151
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v2

    const/4 v4, 0x0

    .line 152
    invoke-static {v2, v4}, Landroidx/appcompat/widget/f0;->c(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v2

    .line 153
    iget-object v4, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    .line 154
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setCompoundDrawableTintMode(Landroid/graphics/PorterDuff$Mode;)V

    goto :goto_392

    :cond_391
    const/4 v3, -0x1

    :goto_392
    const/16 v2, 0xe

    .line 156
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    const/16 v4, 0x11

    .line 157
    invoke-virtual {v1, v4, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    const/16 v5, 0x12

    .line 158
    invoke-virtual {v1, v5, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    .line 159
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    if-eq v2, v3, :cond_3ae

    .line 160
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-static {v1, v2}, Ll0/d;->b(Landroid/widget/TextView;I)V

    :cond_3ae
    if-eq v4, v3, :cond_3b5

    .line 161
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-static {v1, v4}, Ll0/d;->c(Landroid/widget/TextView;I)V

    :cond_3b5
    if-eq v5, v3, :cond_3bc

    .line 162
    iget-object v1, v0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-static {v1, v5}, Ll0/d;->d(Landroid/widget/TextView;I)V

    :cond_3bc
    return-void
.end method

.method public f(Landroid/content/Context;I)V
    .registers 7

    .line 1
    sget-object v0, Ld/b;->w:[I

    .line 2
    new-instance v1, Landroidx/appcompat/widget/b1;

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p2

    invoke-direct {v1, p1, p2}, Landroidx/appcompat/widget/b1;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    const/16 v0, 0xe

    .line 3
    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1d

    .line 4
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/b1;->a(IZ)Z

    move-result v0

    .line 5
    iget-object v2, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 6
    :cond_1d
    invoke-virtual {v1, v3}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v0

    if-eqz v0, :cond_30

    const/4 v0, -0x1

    .line 7
    invoke-virtual {v1, v3, v0}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v0

    if-nez v0, :cond_30

    .line 8
    iget-object v0, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    const/4 v2, 0x0

    invoke-virtual {v0, v3, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 9
    :cond_30
    invoke-virtual {p0, p1, v1}, Landroidx/appcompat/widget/y;->m(Landroid/content/Context;Landroidx/appcompat/widget/b1;)V

    const/16 p1, 0xd

    .line 10
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v0

    if-eqz v0, :cond_46

    .line 11
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_46

    .line 12
    iget-object v0, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setFontVariationSettings(Ljava/lang/String;)Z

    .line 13
    :cond_46
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 14
    iget-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    if-eqz p1, :cond_54

    .line 15
    iget-object p2, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    iget v0, p0, Landroidx/appcompat/widget/y;->j:I

    invoke-virtual {p2, p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    :cond_54
    return-void
.end method

.method public g(Landroid/widget/TextView;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)V
    .registers 15

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-ge v0, v1, :cond_c5

    if-eqz p2, :cond_c5

    .line 2
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    const/4 p2, 0x0

    if-lt v0, v1, :cond_14

    .line 3
    invoke-virtual {p3, p1, p2}, Landroid/view/inputmethod/EditorInfo;->setInitialSurroundingSubText(Ljava/lang/CharSequence;I)V

    goto/16 :goto_c5

    .line 4
    :cond_14
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-lt v0, v1, :cond_1e

    .line 5
    invoke-virtual {p3, p1, p2}, Landroid/view/inputmethod/EditorInfo;->setInitialSurroundingSubText(Ljava/lang/CharSequence;I)V

    goto/16 :goto_c5

    .line 6
    :cond_1e
    iget v0, p3, Landroid/view/inputmethod/EditorInfo;->initialSelStart:I

    iget v1, p3, Landroid/view/inputmethod/EditorInfo;->initialSelEnd:I

    if-le v0, v1, :cond_27

    add-int/lit8 v2, v1, 0x0

    goto :goto_29

    :cond_27
    add-int/lit8 v2, v0, 0x0

    :goto_29
    if-le v0, v1, :cond_2d

    sub-int/2addr v0, p2

    goto :goto_2f

    :cond_2d
    add-int/lit8 v0, v1, 0x0

    .line 7
    :goto_2f
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v3, 0x0

    if-ltz v2, :cond_c2

    if-le v0, v1, :cond_3a

    goto/16 :goto_c2

    .line 8
    :cond_3a
    iget v4, p3, Landroid/view/inputmethod/EditorInfo;->inputType:I

    and-int/lit16 v4, v4, 0xfff

    const/16 v5, 0x81

    const/4 v6, 0x1

    if-eq v4, v5, :cond_4e

    const/16 v5, 0xe1

    if-eq v4, v5, :cond_4e

    const/16 v5, 0x12

    if-ne v4, v5, :cond_4c

    goto :goto_4e

    :cond_4c
    move v4, p2

    goto :goto_4f

    :cond_4e
    :goto_4e
    move v4, v6

    :goto_4f
    if-eqz v4, :cond_56

    .line 9
    invoke-static {p3, v3, p2, p2}, Lk0/a;->b(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V

    goto/16 :goto_c5

    :cond_56
    const/16 v3, 0x800

    if-gt v1, v3, :cond_5e

    .line 10
    invoke-static {p3, p1, v2, v0}, Lk0/a;->b(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V

    goto :goto_c5

    :cond_5e
    sub-int v1, v0, v2

    const/16 v3, 0x400

    if-le v1, v3, :cond_66

    move v3, p2

    goto :goto_67

    :cond_66
    move v3, v1

    .line 11
    :goto_67
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v4

    sub-int/2addr v4, v0

    rsub-int v5, v3, 0x800

    const-wide v7, 0x3fe999999999999aL    # 0.8

    int-to-double v9, v5

    mul-double/2addr v9, v7

    double-to-int v7, v9

    .line 12
    invoke-static {v2, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    sub-int v7, v5, v7

    .line 13
    invoke-static {v4, v7}, Ljava/lang/Math;->min(II)I

    move-result v4

    sub-int/2addr v5, v4

    .line 14
    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    sub-int/2addr v2, v5

    .line 15
    invoke-static {p1, v2, p2}, Lk0/a;->a(Ljava/lang/CharSequence;II)Z

    move-result v7

    if-eqz v7, :cond_90

    add-int/lit8 v2, v2, 0x1

    add-int/lit8 v5, v5, -0x1

    :cond_90
    add-int v7, v0, v4

    sub-int/2addr v7, v6

    .line 16
    invoke-static {p1, v7, v6}, Lk0/a;->a(Ljava/lang/CharSequence;II)Z

    move-result v7

    if-eqz v7, :cond_9b

    add-int/lit8 v4, v4, -0x1

    :cond_9b
    add-int v7, v5, v3

    add-int/2addr v7, v4

    if-eq v3, v1, :cond_b7

    add-int v1, v2, v5

    .line 17
    invoke-interface {p1, v2, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v1

    add-int/2addr v4, v0

    .line 18
    invoke-interface {p1, v0, v4}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/CharSequence;

    aput-object v1, v0, p2

    aput-object p1, v0, v6

    .line 19
    invoke-static {v0}, Landroid/text/TextUtils;->concat([Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_bc

    :cond_b7
    add-int/2addr v7, v2

    .line 20
    invoke-interface {p1, v2, v7}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    :goto_bc
    add-int/2addr v5, p2

    add-int/2addr v3, v5

    .line 21
    invoke-static {p3, p1, v5, v3}, Lk0/a;->b(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V

    goto :goto_c5

    .line 22
    :cond_c2
    :goto_c2
    invoke-static {p3, v3, p2, p2}, Lk0/a;->b(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V

    :cond_c5
    :goto_c5
    return-void
.end method

.method public h(IIII)V
    .registers 7

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 2
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->i()Z

    move-result v1

    if-eqz v1, :cond_2d

    .line 3
    iget-object v1, v0, Landroidx/appcompat/widget/b0;->j:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    int-to-float p1, p1

    .line 4
    invoke-static {p4, p1, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    int-to-float p2, p2

    .line 5
    invoke-static {p4, p2, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p2

    int-to-float p3, p3

    .line 6
    invoke-static {p4, p3, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p3

    .line 7
    invoke-virtual {v0, p1, p2, p3}, Landroidx/appcompat/widget/b0;->j(FFF)V

    .line 8
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->g()Z

    move-result p1

    if-eqz p1, :cond_2d

    .line 9
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->a()V

    :cond_2d
    return-void
.end method

.method public i([II)V
    .registers 9

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 2
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->i()Z

    move-result v1

    if-eqz v1, :cond_60

    .line 3
    array-length v1, p1

    const/4 v2, 0x0

    if-lez v1, :cond_55

    .line 4
    new-array v3, v1, [I

    if-nez p2, :cond_15

    .line 5
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    goto :goto_31

    .line 6
    :cond_15
    iget-object v4, v0, Landroidx/appcompat/widget/b0;->j:Landroid/content/Context;

    .line 7
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v4

    :goto_1f
    if-ge v2, v1, :cond_31

    .line 8
    aget v5, p1, v2

    int-to-float v5, v5

    invoke-static {p2, v5, v4}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    aput v5, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1f

    .line 9
    :cond_31
    :goto_31
    invoke-virtual {v0, v3}, Landroidx/appcompat/widget/b0;->b([I)[I

    move-result-object p2

    iput-object p2, v0, Landroidx/appcompat/widget/b0;->f:[I

    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->h()Z

    move-result p2

    if-eqz p2, :cond_3e

    goto :goto_57

    .line 11
    :cond_3e
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string v0, "None of the preset sizes is valid: "

    invoke-static {v0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 12
    invoke-static {p1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 13
    :cond_55
    iput-boolean v2, v0, Landroidx/appcompat/widget/b0;->g:Z

    .line 14
    :goto_57
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->g()Z

    move-result p1

    if-eqz p1, :cond_60

    .line 15
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->a()V

    :cond_60
    return-void
.end method

.method public j(I)V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->i:Landroidx/appcompat/widget/b0;

    .line 2
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->i()Z

    move-result v1

    if-eqz v1, :cond_5b

    if-eqz p1, :cond_4a

    const/4 v1, 0x1

    if-ne p1, v1, :cond_33

    .line 3
    iget-object p1, v0, Landroidx/appcompat/widget/b0;->j:Landroid/content/Context;

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    const/high16 v1, 0x41400000    # 12.0f

    const/4 v2, 0x2

    .line 5
    invoke-static {v2, v1, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    const/high16 v3, 0x42e00000    # 112.0f

    .line 6
    invoke-static {v2, v3, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    invoke-virtual {v0, v1, p1, v2}, Landroidx/appcompat/widget/b0;->j(FFF)V

    .line 8
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->g()Z

    move-result p1

    if-eqz p1, :cond_5b

    .line 9
    invoke-virtual {v0}, Landroidx/appcompat/widget/b0;->a()V

    goto :goto_5b

    .line 10
    :cond_33
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unknown auto-size text type: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4a
    const/4 p1, 0x0

    .line 11
    iput p1, v0, Landroidx/appcompat/widget/b0;->a:I

    const/high16 v1, -0x40800000    # -1.0f

    .line 12
    iput v1, v0, Landroidx/appcompat/widget/b0;->d:F

    .line 13
    iput v1, v0, Landroidx/appcompat/widget/b0;->e:F

    .line 14
    iput v1, v0, Landroidx/appcompat/widget/b0;->c:F

    new-array v1, p1, [I

    .line 15
    iput-object v1, v0, Landroidx/appcompat/widget/b0;->f:[I

    .line 16
    iput-boolean p1, v0, Landroidx/appcompat/widget/b0;->b:Z

    :cond_5b
    :goto_5b
    return-void
.end method

.method public k(Landroid/content/res/ColorStateList;)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->h:Landroidx/appcompat/widget/z0;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Landroidx/appcompat/widget/z0;

    invoke-direct {v0}, Landroidx/appcompat/widget/z0;-><init>()V

    iput-object v0, p0, Landroidx/appcompat/widget/y;->h:Landroidx/appcompat/widget/z0;

    .line 3
    :cond_b
    iget-object v0, p0, Landroidx/appcompat/widget/y;->h:Landroidx/appcompat/widget/z0;

    iput-object p1, v0, Landroidx/appcompat/widget/z0;->a:Landroid/content/res/ColorStateList;

    if-eqz p1, :cond_13

    const/4 p1, 0x1

    goto :goto_14

    :cond_13
    const/4 p1, 0x0

    .line 4
    :goto_14
    iput-boolean p1, v0, Landroidx/appcompat/widget/z0;->d:Z

    .line 5
    iput-object v0, p0, Landroidx/appcompat/widget/y;->b:Landroidx/appcompat/widget/z0;

    .line 6
    iput-object v0, p0, Landroidx/appcompat/widget/y;->c:Landroidx/appcompat/widget/z0;

    .line 7
    iput-object v0, p0, Landroidx/appcompat/widget/y;->d:Landroidx/appcompat/widget/z0;

    .line 8
    iput-object v0, p0, Landroidx/appcompat/widget/y;->e:Landroidx/appcompat/widget/z0;

    .line 9
    iput-object v0, p0, Landroidx/appcompat/widget/y;->f:Landroidx/appcompat/widget/z0;

    .line 10
    iput-object v0, p0, Landroidx/appcompat/widget/y;->g:Landroidx/appcompat/widget/z0;

    return-void
.end method

.method public l(Landroid/graphics/PorterDuff$Mode;)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/y;->h:Landroidx/appcompat/widget/z0;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Landroidx/appcompat/widget/z0;

    invoke-direct {v0}, Landroidx/appcompat/widget/z0;-><init>()V

    iput-object v0, p0, Landroidx/appcompat/widget/y;->h:Landroidx/appcompat/widget/z0;

    .line 3
    :cond_b
    iget-object v0, p0, Landroidx/appcompat/widget/y;->h:Landroidx/appcompat/widget/z0;

    iput-object p1, v0, Landroidx/appcompat/widget/z0;->b:Landroid/graphics/PorterDuff$Mode;

    if-eqz p1, :cond_13

    const/4 p1, 0x1

    goto :goto_14

    :cond_13
    const/4 p1, 0x0

    .line 4
    :goto_14
    iput-boolean p1, v0, Landroidx/appcompat/widget/z0;->c:Z

    .line 5
    iput-object v0, p0, Landroidx/appcompat/widget/y;->b:Landroidx/appcompat/widget/z0;

    .line 6
    iput-object v0, p0, Landroidx/appcompat/widget/y;->c:Landroidx/appcompat/widget/z0;

    .line 7
    iput-object v0, p0, Landroidx/appcompat/widget/y;->d:Landroidx/appcompat/widget/z0;

    .line 8
    iput-object v0, p0, Landroidx/appcompat/widget/y;->e:Landroidx/appcompat/widget/z0;

    .line 9
    iput-object v0, p0, Landroidx/appcompat/widget/y;->f:Landroidx/appcompat/widget/z0;

    .line 10
    iput-object v0, p0, Landroidx/appcompat/widget/y;->g:Landroidx/appcompat/widget/z0;

    return-void
.end method

.method public final m(Landroid/content/Context;Landroidx/appcompat/widget/b1;)V
    .registers 13

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/y;->j:I

    const/4 v1, 0x2

    invoke-virtual {p2, v1, v0}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v0

    iput v0, p0, Landroidx/appcompat/widget/y;->j:I

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    const/4 v3, -0x1

    const/4 v4, 0x0

    if-lt v0, v2, :cond_21

    const/16 v5, 0xb

    .line 3
    invoke-virtual {p2, v5, v3}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v5

    iput v5, p0, Landroidx/appcompat/widget/y;->k:I

    if-eq v5, v3, :cond_21

    .line 4
    iget v5, p0, Landroidx/appcompat/widget/y;->j:I

    and-int/2addr v5, v1

    or-int/2addr v5, v4

    iput v5, p0, Landroidx/appcompat/widget/y;->j:I

    :cond_21
    const/16 v5, 0xa

    .line 5
    invoke-virtual {p2, v5}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v6

    const/16 v7, 0xc

    const/4 v8, 0x1

    if-nez v6, :cond_56

    .line 6
    invoke-virtual {p2, v7}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v6

    if-eqz v6, :cond_33

    goto :goto_56

    .line 7
    :cond_33
    invoke-virtual {p2, v8}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result p1

    if-eqz p1, :cond_55

    .line 8
    iput-boolean v4, p0, Landroidx/appcompat/widget/y;->m:Z

    .line 9
    invoke-virtual {p2, v8, v8}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result p1

    if-eq p1, v8, :cond_51

    if-eq p1, v1, :cond_4c

    const/4 p2, 0x3

    if-eq p1, p2, :cond_47

    goto :goto_55

    .line 10
    :cond_47
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    iput-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    goto :goto_55

    .line 11
    :cond_4c
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    iput-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    goto :goto_55

    .line 12
    :cond_51
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    iput-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    :cond_55
    :goto_55
    return-void

    :cond_56
    :goto_56
    const/4 v6, 0x0

    .line 13
    iput-object v6, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    .line 14
    invoke-virtual {p2, v7}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v6

    if-eqz v6, :cond_60

    move v5, v7

    .line 15
    :cond_60
    iget v6, p0, Landroidx/appcompat/widget/y;->k:I

    .line 16
    iget v7, p0, Landroidx/appcompat/widget/y;->j:I

    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    move-result p1

    if-nez p1, :cond_a4

    .line 18
    new-instance p1, Ljava/lang/ref/WeakReference;

    iget-object v9, p0, Landroidx/appcompat/widget/y;->a:Landroid/widget/TextView;

    invoke-direct {p1, v9}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    new-instance v9, Landroidx/appcompat/widget/y$a;

    invoke-direct {v9, p0, v6, v7, p1}, Landroidx/appcompat/widget/y$a;-><init>(Landroidx/appcompat/widget/y;IILjava/lang/ref/WeakReference;)V

    .line 20
    :try_start_76
    iget p1, p0, Landroidx/appcompat/widget/y;->j:I

    invoke-virtual {p2, v5, p1, v9}, Landroidx/appcompat/widget/b1;->i(IILa0/b$a;)Landroid/graphics/Typeface;

    move-result-object p1

    if-eqz p1, :cond_9b

    if-lt v0, v2, :cond_99

    .line 21
    iget v0, p0, Landroidx/appcompat/widget/y;->k:I

    if-eq v0, v3, :cond_99

    .line 22
    invoke-static {p1, v4}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    iget v0, p0, Landroidx/appcompat/widget/y;->k:I

    iget v6, p0, Landroidx/appcompat/widget/y;->j:I

    and-int/2addr v6, v1

    if-eqz v6, :cond_91

    move v6, v8

    goto :goto_92

    :cond_91
    move v6, v4

    .line 23
    :goto_92
    invoke-static {p1, v0, v6}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object p1

    iput-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    goto :goto_9b

    .line 24
    :cond_99
    iput-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    .line 25
    :cond_9b
    :goto_9b
    iget-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    if-nez p1, :cond_a1

    move p1, v8

    goto :goto_a2

    :cond_a1
    move p1, v4

    :goto_a2
    iput-boolean p1, p0, Landroidx/appcompat/widget/y;->m:Z
    :try_end_a4
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_76 .. :try_end_a4} :catch_a4
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_76 .. :try_end_a4} :catch_a4

    .line 26
    :catch_a4
    :cond_a4
    iget-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    if-nez p1, :cond_d1

    .line 27
    invoke-virtual {p2, v5}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_d1

    .line 28
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt p2, v2, :cond_c9

    iget p2, p0, Landroidx/appcompat/widget/y;->k:I

    if-eq p2, v3, :cond_c9

    .line 29
    invoke-static {p1, v4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p1

    iget p2, p0, Landroidx/appcompat/widget/y;->k:I

    iget v0, p0, Landroidx/appcompat/widget/y;->j:I

    and-int/2addr v0, v1

    if-eqz v0, :cond_c2

    move v4, v8

    .line 30
    :cond_c2
    invoke-static {p1, p2, v4}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object p1

    iput-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    goto :goto_d1

    .line 31
    :cond_c9
    iget p2, p0, Landroidx/appcompat/widget/y;->j:I

    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p1

    iput-object p1, p0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    :cond_d1
    :goto_d1
    return-void
.end method

###### Class androidx.appcompat.widget.y.a (androidx.appcompat.widget.y$a)
.class public Landroidx/appcompat/widget/y$a;
.super La0/b$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/y;->m(Landroid/content/Context;Landroidx/appcompat/widget/b1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/ref/WeakReference;

.field public final synthetic d:Landroidx/appcompat/widget/y;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/y;IILjava/lang/ref/WeakReference;)V
    .registers 5

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/y$a;->d:Landroidx/appcompat/widget/y;

    iput p2, p0, Landroidx/appcompat/widget/y$a;->a:I

    iput p3, p0, Landroidx/appcompat/widget/y$a;->b:I

    iput-object p4, p0, Landroidx/appcompat/widget/y$a;->c:Ljava/lang/ref/WeakReference;

    invoke-direct {p0}, La0/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public d(I)V
    .registers 2

    return-void
.end method

.method public e(Landroid/graphics/Typeface;)V
    .registers 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_18

    .line 2
    iget v0, p0, Landroidx/appcompat/widget/y$a;->a:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_18

    .line 3
    iget v1, p0, Landroidx/appcompat/widget/y$a;->b:I

    and-int/lit8 v1, v1, 0x2

    if-eqz v1, :cond_13

    const/4 v1, 0x1

    goto :goto_14

    :cond_13
    const/4 v1, 0x0

    :goto_14
    invoke-static {p1, v0, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object p1

    .line 4
    :cond_18
    iget-object v0, p0, Landroidx/appcompat/widget/y$a;->d:Landroidx/appcompat/widget/y;

    iget-object v1, p0, Landroidx/appcompat/widget/y$a;->c:Ljava/lang/ref/WeakReference;

    .line 5
    iget-boolean v2, v0, Landroidx/appcompat/widget/y;->m:Z

    if-eqz v2, :cond_42

    .line 6
    iput-object p1, v0, Landroidx/appcompat/widget/y;->l:Landroid/graphics/Typeface;

    .line 7
    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :cond_42

    .line 8
    sget-object v2, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 9
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v2

    if-eqz v2, :cond_3d

    .line 10
    iget v2, v0, Landroidx/appcompat/widget/y;->j:I

    .line 11
    new-instance v3, Landroidx/appcompat/widget/z;

    invoke-direct {v3, v0, v1, p1, v2}, Landroidx/appcompat/widget/z;-><init>(Landroidx/appcompat/widget/y;Landroid/widget/TextView;Landroid/graphics/Typeface;I)V

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->post(Ljava/lang/Runnable;)Z

    goto :goto_42

    .line 12
    :cond_3d
    iget v0, v0, Landroidx/appcompat/widget/y;->j:I

    invoke-virtual {v1, p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    :cond_42
    :goto_42
    return-void
.end method
