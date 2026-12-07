###### Class com.google.android.material.navigation.NavigationView (com.google.android.material.navigation.NavigationView)
.class public Lcom/google/android/material/navigation/NavigationView;
.super Lz1/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/navigation/NavigationView$b;,
        Lcom/google/android/material/navigation/NavigationView$a;
    }
.end annotation


# static fields
.field public static final p:[I

.field public static final q:[I


# instance fields
.field public final i:Lz1/g;

.field public final j:Lz1/h;

.field public k:Lcom/google/android/material/navigation/NavigationView$a;

.field public final l:I

.field public final m:[I

.field public n:Landroid/view/MenuInflater;

.field public o:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# direct methods
.method public static constructor <clinit>()V
    .registers 4

    const/4 v0, 0x1

    new-array v1, v0, [I

    const v2, 0x10100a0

    const/4 v3, 0x0

    aput v2, v1, v3

    .line 1
    sput-object v1, Lcom/google/android/material/navigation/NavigationView;->p:[I

    new-array v0, v0, [I

    const v1, -0x101009e

    aput v1, v0, v3

    .line 2
    sput-object v0, Lcom/google/android/material/navigation/NavigationView;->q:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 26

    move-object/from16 v0, p0

    move-object/from16 v7, p2

    const v8, 0x7f110280

    const v9, 0x7f0402c5

    move-object/from16 v1, p1

    .line 1
    invoke-static {v1, v7, v9, v8}, Ll2/a;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v7, v9}, Lz1/k;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    new-instance v10, Lz1/h;

    invoke-direct {v10}, Lz1/h;-><init>()V

    iput-object v10, v0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    const/4 v11, 0x2

    new-array v1, v11, [I

    .line 3
    iput-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->m:[I

    .line 4
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v12

    .line 5
    new-instance v13, Lz1/g;

    invoke-direct {v13, v12}, Lz1/g;-><init>(Landroid/content/Context;)V

    iput-object v13, v0, Lcom/google/android/material/navigation/NavigationView;->i:Lz1/g;

    .line 6
    sget-object v14, Lh1/a;->A:[I

    const/4 v15, 0x0

    new-array v6, v15, [I

    .line 7
    invoke-static {v12, v7, v9, v8}, Lz1/p;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const v5, 0x7f110280

    const v4, 0x7f0402c5

    move-object v1, v12

    move-object/from16 v2, p2

    move-object v3, v14

    .line 8
    invoke-static/range {v1 .. v6}, Lz1/p;->b(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 9
    new-instance v1, Landroidx/appcompat/widget/b1;

    .line 10
    invoke-virtual {v12, v7, v14, v9, v8}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    invoke-direct {v1, v12, v2}, Landroidx/appcompat/widget/b1;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 11
    invoke-virtual {v1, v15}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v3

    if-eqz v3, :cond_57

    .line 12
    invoke-virtual {v1, v15}, Landroidx/appcompat/widget/b1;->g(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    sget-object v4, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 13
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 14
    :cond_57
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    if-eqz v3, :cond_65

    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    instance-of v3, v3, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v3, :cond_9e

    .line 15
    :cond_65
    new-instance v3, Lg2/a;

    int-to-float v4, v15

    invoke-direct {v3, v4}, Lg2/a;-><init>(F)V

    invoke-static {v12, v7, v9, v8, v3}, Lg2/i;->b(Landroid/content/Context;Landroid/util/AttributeSet;IILg2/c;)Lg2/i$b;

    move-result-object v3

    .line 16
    invoke-virtual {v3}, Lg2/i$b;->a()Lg2/i;

    move-result-object v3

    .line 17
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    .line 18
    new-instance v5, Lg2/f;

    invoke-direct {v5, v3}, Lg2/f;-><init>(Lg2/i;)V

    .line 19
    instance-of v3, v4, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v3, :cond_8d

    .line 20
    check-cast v4, Landroid/graphics/drawable/ColorDrawable;

    .line 21
    invoke-virtual {v4}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    move-result v3

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    .line 22
    invoke-virtual {v5, v3}, Lg2/f;->p(Landroid/content/res/ColorStateList;)V

    .line 23
    :cond_8d
    iget-object v3, v5, Lg2/f;->d:Lg2/f$b;

    new-instance v4, Lw1/a;

    invoke-direct {v4, v12}, Lw1/a;-><init>(Landroid/content/Context;)V

    iput-object v4, v3, Lg2/f$b;->b:Lw1/a;

    .line 24
    invoke-virtual {v5}, Lg2/f;->w()V

    .line 25
    sget-object v3, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 26
    invoke-virtual {v0, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_9e
    const/4 v3, 0x3

    .line 27
    invoke-virtual {v1, v3}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v4

    if-eqz v4, :cond_ad

    .line 28
    invoke-virtual {v1, v3, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v0, v3}, Lcom/google/android/material/navigation/NavigationView;->setElevation(F)V

    :cond_ad
    const/4 v3, 0x1

    .line 29
    invoke-virtual {v1, v3, v15}, Landroidx/appcompat/widget/b1;->a(IZ)Z

    move-result v4

    invoke-virtual {v0, v4}, Landroid/widget/FrameLayout;->setFitsSystemWindows(Z)V

    .line 30
    invoke-virtual {v1, v11, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v4

    iput v4, v0, Lcom/google/android/material/navigation/NavigationView;->l:I

    const/16 v4, 0x9

    .line 31
    invoke-virtual {v1, v4}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v5

    if-eqz v5, :cond_c8

    .line 32
    invoke-virtual {v1, v4}, Landroidx/appcompat/widget/b1;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    goto :goto_cf

    :cond_c8
    const v4, 0x1010038

    .line 33
    invoke-virtual {v0, v4}, Lcom/google/android/material/navigation/NavigationView;->b(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    :goto_cf
    const/16 v5, 0x12

    .line 34
    invoke-virtual {v1, v5}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v6

    if-eqz v6, :cond_dd

    .line 35
    invoke-virtual {v1, v5, v15}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v5

    move v6, v3

    goto :goto_df

    :cond_dd
    move v5, v15

    move v6, v5

    :goto_df
    const/16 v7, 0x8

    .line 36
    invoke-virtual {v1, v7}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v8

    if-eqz v8, :cond_ee

    .line 37
    invoke-virtual {v1, v7, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v7

    invoke-virtual {v0, v7}, Lcom/google/android/material/navigation/NavigationView;->setItemIconSize(I)V

    :cond_ee
    const/4 v7, 0x0

    const/16 v8, 0x13

    .line 38
    invoke-virtual {v1, v8}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v9

    if-eqz v9, :cond_fb

    .line 39
    invoke-virtual {v1, v8}, Landroidx/appcompat/widget/b1;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v7

    :cond_fb
    if-nez v6, :cond_106

    if-nez v7, :cond_106

    const v7, 0x1010036

    .line 40
    invoke-virtual {v0, v7}, Lcom/google/android/material/navigation/NavigationView;->b(I)Landroid/content/res/ColorStateList;

    move-result-object v7

    :cond_106
    const/4 v8, 0x5

    .line 41
    invoke-virtual {v1, v8}, Landroidx/appcompat/widget/b1;->g(I)Landroid/graphics/drawable/Drawable;

    move-result-object v8

    if-nez v8, :cond_173

    const/16 v9, 0xb

    .line 42
    invoke-virtual {v1, v9}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v11

    const/16 v14, 0xc

    if-nez v11, :cond_120

    .line 43
    invoke-virtual {v1, v14}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v11

    if-eqz v11, :cond_11e

    goto :goto_120

    :cond_11e
    move v11, v15

    goto :goto_121

    :cond_120
    :goto_120
    move v11, v3

    :goto_121
    if-eqz v11, :cond_173

    .line 44
    invoke-virtual {v1, v9, v15}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v8

    .line 45
    invoke-virtual {v1, v14, v15}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v9

    .line 46
    new-instance v11, Lg2/f;

    .line 47
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v14

    .line 48
    new-instance v3, Lg2/a;

    move-object/from16 v22, v2

    int-to-float v2, v15

    invoke-direct {v3, v2}, Lg2/a;-><init>(F)V

    invoke-static {v14, v8, v9, v3}, Lg2/i;->a(Landroid/content/Context;IILg2/c;)Lg2/i$b;

    move-result-object v2

    .line 49
    invoke-virtual {v2}, Lg2/i$b;->a()Lg2/i;

    move-result-object v2

    invoke-direct {v11, v2}, Lg2/f;-><init>(Lg2/i;)V

    .line 50
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v2

    const/16 v3, 0xd

    .line 51
    invoke-static {v2, v1, v3}, Ld2/c;->b(Landroid/content/Context;Landroidx/appcompat/widget/b1;I)Landroid/content/res/ColorStateList;

    move-result-object v2

    .line 52
    invoke-virtual {v11, v2}, Lg2/f;->p(Landroid/content/res/ColorStateList;)V

    const/16 v2, 0x10

    .line 53
    invoke-virtual {v1, v2, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v18

    const/16 v2, 0x11

    .line 54
    invoke-virtual {v1, v2, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v19

    const/16 v2, 0xf

    .line 55
    invoke-virtual {v1, v2, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v20

    const/16 v2, 0xe

    .line 56
    invoke-virtual {v1, v2, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v21

    .line 57
    new-instance v8, Landroid/graphics/drawable/InsetDrawable;

    move-object/from16 v16, v8

    move-object/from16 v17, v11

    invoke-direct/range {v16 .. v21}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    goto :goto_175

    :cond_173
    move-object/from16 v22, v2

    :goto_175
    const/4 v2, 0x6

    .line 58
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v3

    if-eqz v3, :cond_183

    .line 59
    invoke-virtual {v1, v2, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v2

    .line 60
    invoke-virtual {v10, v2}, Lz1/h;->a(I)V

    :cond_183
    const/4 v2, 0x7

    .line 61
    invoke-virtual {v1, v2, v15}, Landroidx/appcompat/widget/b1;->f(II)I

    move-result v2

    const/16 v3, 0xa

    const/4 v9, 0x1

    .line 62
    invoke-virtual {v1, v3, v9}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v3

    invoke-virtual {v0, v3}, Lcom/google/android/material/navigation/NavigationView;->setItemMaxLines(I)V

    .line 63
    new-instance v3, Lcom/google/android/material/navigation/a;

    invoke-direct {v3, v0}, Lcom/google/android/material/navigation/a;-><init>(Lcom/google/android/material/navigation/NavigationView;)V

    .line 64
    iput-object v3, v13, Landroidx/appcompat/view/menu/e;->e:Landroidx/appcompat/view/menu/e$a;

    .line 65
    iput v9, v10, Lz1/h;->g:I

    .line 66
    invoke-virtual {v10, v12, v13}, Lz1/h;->l(Landroid/content/Context;Landroidx/appcompat/view/menu/e;)V

    .line 67
    iput-object v4, v10, Lz1/h;->m:Landroid/content/res/ColorStateList;

    .line 68
    invoke-virtual {v10, v15}, Lz1/h;->k(Z)V

    .line 69
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getOverScrollMode()I

    move-result v3

    .line 70
    iput v3, v10, Lz1/h;->w:I

    .line 71
    iget-object v4, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    if-eqz v4, :cond_1b0

    .line 72
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->setOverScrollMode(I)V

    :cond_1b0
    if-eqz v6, :cond_1ba

    .line 73
    iput v5, v10, Lz1/h;->j:I

    const/4 v3, 0x1

    .line 74
    iput-boolean v3, v10, Lz1/h;->k:Z

    .line 75
    invoke-virtual {v10, v15}, Lz1/h;->k(Z)V

    .line 76
    :cond_1ba
    iput-object v7, v10, Lz1/h;->l:Landroid/content/res/ColorStateList;

    .line 77
    invoke-virtual {v10, v15}, Lz1/h;->k(Z)V

    .line 78
    iput-object v8, v10, Lz1/h;->n:Landroid/graphics/drawable/Drawable;

    .line 79
    invoke-virtual {v10, v15}, Lz1/h;->k(Z)V

    .line 80
    invoke-virtual {v10, v2}, Lz1/h;->e(I)V

    .line 81
    iget-object v2, v13, Landroidx/appcompat/view/menu/e;->a:Landroid/content/Context;

    invoke-virtual {v13, v10, v2}, Landroidx/appcompat/view/menu/e;->b(Landroidx/appcompat/view/menu/i;Landroid/content/Context;)V

    .line 82
    iget-object v2, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    if-nez v2, :cond_212

    .line 83
    iget-object v2, v10, Lz1/h;->i:Landroid/view/LayoutInflater;

    const v3, 0x7f0c002e

    .line 84
    invoke-virtual {v2, v3, v0, v15}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/internal/NavigationMenuView;

    iput-object v2, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    .line 85
    new-instance v3, Lz1/h$h;

    iget-object v4, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    invoke-direct {v3, v10, v4}, Lz1/h$h;-><init>(Lz1/h;Landroidx/recyclerview/widget/RecyclerView;)V

    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAccessibilityDelegateCompat(Landroidx/recyclerview/widget/z;)V

    .line 86
    iget-object v2, v10, Lz1/h;->h:Lz1/h$c;

    if-nez v2, :cond_1f2

    .line 87
    new-instance v2, Lz1/h$c;

    invoke-direct {v2, v10}, Lz1/h$c;-><init>(Lz1/h;)V

    iput-object v2, v10, Lz1/h;->h:Lz1/h$c;

    .line 88
    :cond_1f2
    iget v2, v10, Lz1/h;->w:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_1fc

    .line 89
    iget-object v3, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->setOverScrollMode(I)V

    .line 90
    :cond_1fc
    iget-object v2, v10, Lz1/h;->i:Landroid/view/LayoutInflater;

    const v3, 0x7f0c002b

    iget-object v4, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    .line 91
    invoke-virtual {v2, v3, v4, v15}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    iput-object v2, v10, Lz1/h;->e:Landroid/widget/LinearLayout;

    .line 92
    iget-object v2, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    iget-object v3, v10, Lz1/h;->h:Lz1/h$c;

    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    .line 93
    :cond_212
    iget-object v2, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    .line 94
    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    const/16 v2, 0x14

    .line 95
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v3

    if-eqz v3, :cond_234

    .line 96
    invoke-virtual {v1, v2, v15}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v2

    const/4 v3, 0x1

    .line 97
    invoke-virtual {v10, v3}, Lz1/h;->i(Z)V

    .line 98
    invoke-direct/range {p0 .. p0}, Lcom/google/android/material/navigation/NavigationView;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v3

    invoke-virtual {v3, v2, v13}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 99
    invoke-virtual {v10, v15}, Lz1/h;->i(Z)V

    .line 100
    invoke-virtual {v10, v15}, Lz1/h;->k(Z)V

    :cond_234
    const/4 v2, 0x4

    .line 101
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v3

    if-eqz v3, :cond_255

    .line 102
    invoke-virtual {v1, v2, v15}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v1

    .line 103
    iget-object v2, v10, Lz1/h;->i:Landroid/view/LayoutInflater;

    iget-object v3, v10, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1, v3, v15}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    .line 104
    iget-object v2, v10, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 105
    iget-object v1, v10, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getPaddingBottom()I

    move-result v2

    invoke-virtual {v1, v15, v15, v15, v2}, Landroid/view/ViewGroup;->setPadding(IIII)V

    .line 106
    :cond_255
    invoke-virtual/range {v22 .. v22}, Landroid/content/res/TypedArray;->recycle()V

    .line 107
    new-instance v1, La2/a;

    invoke-direct {v1, v0}, La2/a;-><init>(Lcom/google/android/material/navigation/NavigationView;)V

    iput-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->o:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 108
    invoke-virtual/range {p0 .. p0}, Landroid/widget/FrameLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    iget-object v2, v0, Lcom/google/android/material/navigation/NavigationView;->o:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 109
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    return-void
.end method

.method private getMenuInflater()Landroid/view/MenuInflater;
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->n:Landroid/view/MenuInflater;

    if-nez v0, :cond_f

    .line 2
    new-instance v0, Li/g;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Li/g;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->n:Landroid/view/MenuInflater;

    .line 3
    :cond_f
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->n:Landroid/view/MenuInflater;

    return-object v0
.end method


# virtual methods
.method public a(Li0/v;)V
    .registers 7

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-virtual {p1}, Li0/v;->e()I

    move-result v1

    .line 3
    iget v2, v0, Lz1/h;->u:I

    if-eq v2, v1, :cond_12

    .line 4
    iput v1, v0, Lz1/h;->u:I

    .line 5
    invoke-virtual {v0}, Lz1/h;->o()V

    .line 6
    :cond_12
    iget-object v1, v0, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getPaddingTop()I

    move-result v2

    invoke-virtual {p1}, Li0/v;->b()I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v2, v4, v3}, Landroid/view/ViewGroup;->setPadding(IIII)V

    .line 7
    iget-object v0, v0, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-static {v0, p1}, Li0/o;->c(Landroid/view/View;Li0/v;)Li0/v;

    return-void
.end method

.method public final b(I)Landroid/content/res/ColorStateList;
    .registers 12

    .line 1
    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 2
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result p1

    const/4 v1, 0x0

    if-nez p1, :cond_16

    return-object v1

    .line 3
    :cond_16
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p1

    iget v3, v0, Landroid/util/TypedValue;->resourceId:I

    sget-object v4, Lf/a;->a:Ljava/lang/ThreadLocal;

    .line 4
    invoke-virtual {p1, v3}, Landroid/content/Context;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    .line 5
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v3

    .line 6
    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v3

    const v4, 0x7f0400e0

    .line 7
    invoke-virtual {v3, v4, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v3

    if-nez v3, :cond_34

    return-object v1

    .line 8
    :cond_34
    iget v0, v0, Landroid/util/TypedValue;->data:I

    .line 9
    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v1

    .line 10
    new-instance v3, Landroid/content/res/ColorStateList;

    const/4 v4, 0x3

    new-array v5, v4, [[I

    sget-object v6, Lcom/google/android/material/navigation/NavigationView;->q:[I

    const/4 v7, 0x0

    aput-object v6, v5, v7

    sget-object v8, Lcom/google/android/material/navigation/NavigationView;->p:[I

    aput-object v8, v5, v2

    sget-object v8, Landroid/widget/FrameLayout;->EMPTY_STATE_SET:[I

    const/4 v9, 0x2

    aput-object v8, v5, v9

    new-array v4, v4, [I

    .line 11
    invoke-virtual {p1, v6, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result p1

    aput p1, v4, v7

    aput v0, v4, v2

    aput v1, v4, v9

    invoke-direct {v3, v5, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    return-object v3
.end method

.method public getCheckedItem()Landroid/view/MenuItem;
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget-object v0, v0, Lz1/h;->h:Lz1/h$c;

    .line 3
    iget-object v0, v0, Lz1/h$c;->d:Landroidx/appcompat/view/menu/g;

    return-object v0
.end method

.method public getHeaderCount()I
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget-object v0, v0, Lz1/h;->e:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    return v0
.end method

.method public getItemBackground()Landroid/graphics/drawable/Drawable;
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget-object v0, v0, Lz1/h;->n:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public getItemHorizontalPadding()I
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget v0, v0, Lz1/h;->o:I

    return v0
.end method

.method public getItemIconPadding()I
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget v0, v0, Lz1/h;->p:I

    return v0
.end method

.method public getItemIconTintList()Landroid/content/res/ColorStateList;
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget-object v0, v0, Lz1/h;->m:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getItemMaxLines()I
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget v0, v0, Lz1/h;->t:I

    return v0
.end method

.method public getItemTextColor()Landroid/content/res/ColorStateList;
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget-object v0, v0, Lz1/h;->l:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getMenu()Landroid/view/Menu;
    .registers 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lz1/g;

    return-object v0
.end method

.method public onAttachedToWindow()V
    .registers 3

    .line 1
    invoke-super {p0}, Lz1/k;->onAttachedToWindow()V

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 3
    instance-of v1, v0, Lg2/f;

    if-eqz v1, :cond_10

    .line 4
    check-cast v0, Lg2/f;

    invoke-static {p0, v0}, Lz1/q;->q(Landroid/view/View;Lg2/f;)V

    :cond_10
    return-void
.end method

.method public onDetachedFromWindow()V
    .registers 3

    .line 1
    invoke-super {p0}, Lz1/k;->onDetachedFromWindow()V

    .line 2
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationView;->o:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    return-void
.end method

.method public onMeasure(II)V
    .registers 6

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    const/high16 v1, -0x80000000

    const/high16 v2, 0x40000000    # 2.0f

    if-eq v0, v1, :cond_14

    if-eqz v0, :cond_d

    goto :goto_22

    .line 2
    :cond_d
    iget p1, p0, Lcom/google/android/material/navigation/NavigationView;->l:I

    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    goto :goto_22

    .line 3
    :cond_14
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    iget v0, p0, Lcom/google/android/material/navigation/NavigationView;->l:I

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    .line 4
    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    .line 5
    :goto_22
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .registers 6

    .line 1
    instance-of v0, p1, Lcom/google/android/material/navigation/NavigationView$b;

    if-nez v0, :cond_8

    .line 2
    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    .line 3
    :cond_8
    check-cast p1, Lcom/google/android/material/navigation/NavigationView$b;

    .line 4
    iget-object v0, p1, Ln0/a;->d:Landroid/os/Parcelable;

    .line 5
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lz1/g;

    iget-object p1, p1, Lcom/google/android/material/navigation/NavigationView$b;->f:Landroid/os/Bundle;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "android:menu:presenters"

    .line 7
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    move-result-object p1

    if-eqz p1, :cond_59

    .line 8
    iget-object v1, v0, Landroidx/appcompat/view/menu/e;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_27

    goto :goto_59

    .line 9
    :cond_27
    iget-object v1, v0, Landroidx/appcompat/view/menu/e;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2d
    :goto_2d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_59

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 10
    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/appcompat/view/menu/i;

    if-nez v3, :cond_47

    .line 11
    iget-object v3, v0, Landroidx/appcompat/view/menu/e;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v3, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_2d

    .line 12
    :cond_47
    invoke-interface {v3}, Landroidx/appcompat/view/menu/i;->c()I

    move-result v2

    if-lez v2, :cond_2d

    .line 13
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Parcelable;

    if-eqz v2, :cond_2d

    .line 14
    invoke-interface {v3, v2}, Landroidx/appcompat/view/menu/i;->m(Landroid/os/Parcelable;)V

    goto :goto_2d

    :cond_59
    :goto_59
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .registers 8

    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/google/android/material/navigation/NavigationView$b;

    invoke-direct {v1, v0}, Lcom/google/android/material/navigation/NavigationView$b;-><init>(Landroid/os/Parcelable;)V

    .line 3
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iput-object v0, v1, Lcom/google/android/material/navigation/NavigationView$b;->f:Landroid/os/Bundle;

    .line 4
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lz1/g;

    .line 5
    iget-object v3, v2, Landroidx/appcompat/view/menu/e;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1b

    goto :goto_55

    .line 6
    :cond_1b
    new-instance v3, Landroid/util/SparseArray;

    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    .line 7
    iget-object v4, v2, Landroidx/appcompat/view/menu/e;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_26
    :goto_26
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_50

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/WeakReference;

    .line 8
    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/appcompat/view/menu/i;

    if-nez v6, :cond_40

    .line 9
    iget-object v6, v2, Landroidx/appcompat/view/menu/e;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v6, v5}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_26

    .line 10
    :cond_40
    invoke-interface {v6}, Landroidx/appcompat/view/menu/i;->c()I

    move-result v5

    if-lez v5, :cond_26

    .line 11
    invoke-interface {v6}, Landroidx/appcompat/view/menu/i;->j()Landroid/os/Parcelable;

    move-result-object v6

    if-eqz v6, :cond_26

    .line 12
    invoke-virtual {v3, v5, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_26

    :cond_50
    const-string v2, "android:menu:presenters"

    .line 13
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    :goto_55
    return-object v1
.end method

.method public setCheckedItem(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lz1/g;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/e;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    if-eqz p1, :cond_11

    .line 2
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    check-cast p1, Landroidx/appcompat/view/menu/g;

    .line 3
    iget-object v0, v0, Lz1/h;->h:Lz1/h$c;

    invoke-virtual {v0, p1}, Lz1/h$c;->o(Landroidx/appcompat/view/menu/g;)V

    :cond_11
    return-void
.end method

.method public setCheckedItem(Landroid/view/MenuItem;)V
    .registers 3

    .line 4
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->i:Lz1/g;

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result p1

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/e;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    if-eqz p1, :cond_16

    .line 5
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    check-cast p1, Landroidx/appcompat/view/menu/g;

    .line 6
    iget-object v0, v0, Lz1/h;->h:Lz1/h$c;

    invoke-virtual {v0, p1}, Lz1/h$c;->o(Landroidx/appcompat/view/menu/g;)V

    return-void

    .line 7
    :cond_16
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Called setCheckedItem(MenuItem) with an item that is not in the current menu."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setElevation(F)V
    .registers 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setElevation(F)V

    .line 2
    invoke-static {p0, p1}, Lz1/q;->p(Landroid/view/View;F)V

    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iput-object p1, v0, Lz1/h;->n:Landroid/graphics/drawable/Drawable;

    const/4 p1, 0x0

    .line 3
    invoke-virtual {v0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public setItemBackgroundResource(I)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lz/a;->a:Ljava/lang/Object;

    .line 2
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationView;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setItemHorizontalPadding(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iput p1, v0, Lz1/h;->o:I

    const/4 p1, 0x0

    .line 3
    invoke-virtual {v0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public setItemHorizontalPaddingResource(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-virtual {v0, p1}, Lz1/h;->a(I)V

    return-void
.end method

.method public setItemIconPadding(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iput p1, v0, Lz1/h;->p:I

    const/4 p1, 0x0

    .line 3
    invoke-virtual {v0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public setItemIconPaddingResource(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-virtual {v0, p1}, Lz1/h;->e(I)V

    return-void
.end method

.method public setItemIconSize(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iget v1, v0, Lz1/h;->q:I

    if-eq v1, p1, :cond_f

    .line 3
    iput p1, v0, Lz1/h;->q:I

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, v0, Lz1/h;->r:Z

    const/4 p1, 0x0

    .line 5
    invoke-virtual {v0, p1}, Lz1/h;->k(Z)V

    :cond_f
    return-void
.end method

.method public setItemIconTintList(Landroid/content/res/ColorStateList;)V
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iput-object p1, v0, Lz1/h;->m:Landroid/content/res/ColorStateList;

    const/4 p1, 0x0

    .line 3
    invoke-virtual {v0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public setItemMaxLines(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iput p1, v0, Lz1/h;->t:I

    const/4 p1, 0x0

    .line 3
    invoke-virtual {v0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public setItemTextAppearance(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iput p1, v0, Lz1/h;->j:I

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, v0, Lz1/h;->k:Z

    const/4 p1, 0x0

    .line 4
    invoke-virtual {v0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public setItemTextColor(Landroid/content/res/ColorStateList;)V
    .registers 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 2
    iput-object p1, v0, Lz1/h;->l:Landroid/content/res/ColorStateList;

    const/4 p1, 0x0

    .line 3
    invoke-virtual {v0, p1}, Lz1/h;->k(Z)V

    return-void
.end method

.method public setNavigationItemSelectedListener(Lcom/google/android/material/navigation/NavigationView$a;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationView;->k:Lcom/google/android/material/navigation/NavigationView$a;

    return-void
.end method

.method public setOverScrollMode(I)V
    .registers 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setOverScrollMode(I)V

    .line 2
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    if-eqz v0, :cond_10

    .line 3
    iput p1, v0, Lz1/h;->w:I

    .line 4
    iget-object v0, v0, Lz1/h;->d:Lcom/google/android/material/internal/NavigationMenuView;

    if-eqz v0, :cond_10

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setOverScrollMode(I)V

    :cond_10
    return-void
.end method

###### Class com.google.android.material.navigation.NavigationView.a (com.google.android.material.navigation.NavigationView$a)
.class public interface abstract Lcom/google/android/material/navigation/NavigationView$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/navigation/NavigationView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation

###### Class com.google.android.material.navigation.NavigationView.b (com.google.android.material.navigation.NavigationView$b)
.class public Lcom/google/android/material/navigation/NavigationView$b;
.super Ln0/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/navigation/NavigationView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/material/navigation/NavigationView$b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public f:Landroid/os/Bundle;


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Lcom/google/android/material/navigation/NavigationView$b$a;

    invoke-direct {v0}, Lcom/google/android/material/navigation/NavigationView$b$a;-><init>()V

    sput-object v0, Lcom/google/android/material/navigation/NavigationView$b;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Ln0/a;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    .line 2
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->readBundle(Ljava/lang/ClassLoader;)Landroid/os/Bundle;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationView$b;->f:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcelable;)V
    .registers 2

    .line 3
    invoke-direct {p0, p1}, Ln0/a;-><init>(Landroid/os/Parcelable;)V

    return-void
.end method


# virtual methods
.method public writeToParcel(Landroid/os/Parcel;I)V
    .registers 4

    .line 1
    iget-object v0, p0, Ln0/a;->d:Landroid/os/Parcelable;

    invoke-virtual {p1, v0, p2}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    .line 2
    iget-object p2, p0, Lcom/google/android/material/navigation/NavigationView$b;->f:Landroid/os/Bundle;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeBundle(Landroid/os/Bundle;)V

    return-void
.end method

###### Class com.google.android.material.navigation.NavigationView.b.a (com.google.android.material.navigation.NavigationView$b$a)
.class public final Lcom/google/android/material/navigation/NavigationView$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$ClassLoaderCreator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/navigation/NavigationView$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$ClassLoaderCreator<",
        "Lcom/google/android/material/navigation/NavigationView$b;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .registers 4

    .line 2
    new-instance v0, Lcom/google/android/material/navigation/NavigationView$b;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/google/android/material/navigation/NavigationView$b;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0
.end method

.method public createFromParcel(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Ljava/lang/Object;
    .registers 4

    .line 1
    new-instance v0, Lcom/google/android/material/navigation/NavigationView$b;

    invoke-direct {v0, p1, p2}, Lcom/google/android/material/navigation/NavigationView$b;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0
.end method

.method public newArray(I)[Ljava/lang/Object;
    .registers 2

    .line 1
    new-array p1, p1, [Lcom/google/android/material/navigation/NavigationView$b;

    return-object p1
.end method
