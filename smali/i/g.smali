###### Class i.g (i.g)
.class public Li/g;
.super Landroid/view/MenuInflater;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li/g$b;,
        Li/g$a;
    }
.end annotation


# static fields
.field public static final e:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final f:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field public final a:[Ljava/lang/Object;

.field public final b:[Ljava/lang/Object;

.field public c:Landroid/content/Context;

.field public d:Ljava/lang/Object;


# direct methods
.method public static constructor <clinit>()V
    .registers 3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Class;

    const/4 v1, 0x0

    .line 1
    const-class v2, Landroid/content/Context;

    aput-object v2, v0, v1

    sput-object v0, Li/g;->e:[Ljava/lang/Class;

    .line 2
    sput-object v0, Li/g;->f:[Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .registers 4

    .line 1
    invoke-direct {p0, p1}, Landroid/view/MenuInflater;-><init>(Landroid/content/Context;)V

    .line 2
    iput-object p1, p0, Li/g;->c:Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 3
    iput-object v0, p0, Li/g;->a:[Ljava/lang/Object;

    .line 4
    iput-object v0, p0, Li/g;->b:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3

    .line 1
    instance-of v0, p1, Landroid/app/Activity;

    if-eqz v0, :cond_5

    return-object p1

    .line 2
    :cond_5
    instance-of v0, p1, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_13

    .line 3
    check-cast p1, Landroid/content/ContextWrapper;

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Li/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :cond_13
    return-object p1
.end method

.method public final b(Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/view/Menu;)V
    .registers 20

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    .line 1
    new-instance v2, Li/g$b;

    move-object/from16 v3, p3

    invoke-direct {v2, v0, v3}, Li/g$b;-><init>(Li/g;Landroid/view/Menu;)V

    .line 2
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v3

    :goto_f
    const-string v4, "menu"

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-ne v3, v5, :cond_30

    .line 3
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v3

    .line 4
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_24

    .line 5
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v3

    goto :goto_36

    .line 6
    :cond_24
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Expecting menu, got "

    invoke-static {v2, v3}, Li/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 7
    :cond_30
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v3

    if-ne v3, v6, :cond_23c

    :goto_36
    const/4 v7, 0x0

    const/4 v8, 0x0

    move v9, v7

    move v10, v9

    :goto_3a
    if-nez v9, :cond_23b

    if-eq v3, v6, :cond_233

    const-string v11, "item"

    const-string v12, "group"

    const/4 v13, 0x3

    if-eq v3, v5, :cond_a4

    if-eq v3, v13, :cond_49

    goto/16 :goto_e4

    .line 8
    :cond_49
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v3

    if-eqz v10, :cond_5c

    .line 9
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_5c

    const/4 v3, 0x0

    move-object/from16 v11, p1

    move-object v8, v3

    move v10, v7

    goto/16 :goto_22d

    .line 10
    :cond_5c
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_70

    .line 11
    iput v7, v2, Li/g$b;->b:I

    .line 12
    iput v7, v2, Li/g$b;->c:I

    .line 13
    iput v7, v2, Li/g$b;->d:I

    .line 14
    iput v7, v2, Li/g$b;->e:I

    .line 15
    iput-boolean v6, v2, Li/g$b;->f:Z

    .line 16
    iput-boolean v6, v2, Li/g$b;->g:Z

    goto/16 :goto_e4

    .line 17
    :cond_70
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9c

    .line 18
    iget-boolean v3, v2, Li/g$b;->h:Z

    if-nez v3, :cond_e4

    .line 19
    iget-object v3, v2, Li/g$b;->z:Li0/b;

    if-eqz v3, :cond_88

    .line 20
    invoke-virtual {v3}, Li0/b;->a()Z

    move-result v3

    if-eqz v3, :cond_88

    .line 21
    invoke-virtual {v2}, Li/g$b;->a()Landroid/view/SubMenu;

    goto :goto_e4

    .line 22
    :cond_88
    iput-boolean v6, v2, Li/g$b;->h:Z

    .line 23
    iget-object v3, v2, Li/g$b;->a:Landroid/view/Menu;

    iget v11, v2, Li/g$b;->b:I

    iget v12, v2, Li/g$b;->i:I

    iget v13, v2, Li/g$b;->j:I

    iget-object v14, v2, Li/g$b;->k:Ljava/lang/CharSequence;

    invoke-interface {v3, v11, v12, v13, v14}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    move-result-object v3

    invoke-virtual {v2, v3}, Li/g$b;->c(Landroid/view/MenuItem;)V

    goto :goto_e4

    .line 24
    :cond_9c
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_e4

    move v9, v6

    goto :goto_e4

    :cond_a4
    if-eqz v10, :cond_a7

    goto :goto_e4

    .line 25
    :cond_a7
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v3

    .line 26
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    const/4 v14, 0x5

    const/4 v15, 0x4

    if-eqz v12, :cond_e8

    .line 27
    iget-object v3, v2, Li/g$b;->E:Li/g;

    iget-object v3, v3, Li/g;->c:Landroid/content/Context;

    sget-object v11, Ld/b;->o:[I

    invoke-virtual {v3, v1, v11}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v3

    .line 28
    invoke-virtual {v3, v6, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    iput v11, v2, Li/g$b;->b:I

    .line 29
    invoke-virtual {v3, v13, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v11

    iput v11, v2, Li/g$b;->c:I

    .line 30
    invoke-virtual {v3, v15, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v11

    iput v11, v2, Li/g$b;->d:I

    .line 31
    invoke-virtual {v3, v14, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v11

    iput v11, v2, Li/g$b;->e:I

    .line 32
    invoke-virtual {v3, v5, v6}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v11

    iput-boolean v11, v2, Li/g$b;->f:Z

    .line 33
    invoke-virtual {v3, v7, v6}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v11

    iput-boolean v11, v2, Li/g$b;->g:Z

    .line 34
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    :cond_e4
    :goto_e4
    move-object/from16 v11, p1

    goto/16 :goto_22d

    .line 35
    :cond_e8
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_219

    .line 36
    iget-object v3, v2, Li/g$b;->E:Li/g;

    iget-object v3, v3, Li/g;->c:Landroid/content/Context;

    sget-object v11, Ld/b;->p:[I

    invoke-static {v3, v1, v11}, Landroidx/appcompat/widget/b1;->p(Landroid/content/Context;Landroid/util/AttributeSet;[I)Landroidx/appcompat/widget/b1;

    move-result-object v3

    .line 37
    invoke-virtual {v3, v5, v7}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v11

    iput v11, v2, Li/g$b;->i:I

    .line 38
    iget v11, v2, Li/g$b;->c:I

    invoke-virtual {v3, v14, v11}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v11

    .line 39
    iget v12, v2, Li/g$b;->d:I

    const/4 v14, 0x6

    invoke-virtual {v3, v14, v12}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v12

    const/high16 v14, -0x10000

    and-int/2addr v11, v14

    const v14, 0xffff

    and-int/2addr v12, v14

    or-int/2addr v11, v12

    .line 40
    iput v11, v2, Li/g$b;->j:I

    const/4 v11, 0x7

    .line 41
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->n(I)Ljava/lang/CharSequence;

    move-result-object v11

    iput-object v11, v2, Li/g$b;->k:Ljava/lang/CharSequence;

    const/16 v11, 0x8

    .line 42
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->n(I)Ljava/lang/CharSequence;

    move-result-object v11

    iput-object v11, v2, Li/g$b;->l:Ljava/lang/CharSequence;

    .line 43
    invoke-virtual {v3, v7, v7}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v11

    iput v11, v2, Li/g$b;->m:I

    const/16 v11, 0x9

    .line 44
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v11

    if-nez v11, :cond_134

    move v11, v7

    goto :goto_138

    .line 45
    :cond_134
    invoke-virtual {v11, v7}, Ljava/lang/String;->charAt(I)C

    move-result v11

    .line 46
    :goto_138
    iput-char v11, v2, Li/g$b;->n:C

    const/16 v11, 0x10

    const/16 v12, 0x1000

    .line 47
    invoke-virtual {v3, v11, v12}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v11

    iput v11, v2, Li/g$b;->o:I

    const/16 v11, 0xa

    .line 48
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v11

    if-nez v11, :cond_14e

    move v11, v7

    goto :goto_152

    .line 49
    :cond_14e
    invoke-virtual {v11, v7}, Ljava/lang/String;->charAt(I)C

    move-result v11

    .line 50
    :goto_152
    iput-char v11, v2, Li/g$b;->p:C

    const/16 v11, 0x14

    .line 51
    invoke-virtual {v3, v11, v12}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v11

    iput v11, v2, Li/g$b;->q:I

    const/16 v11, 0xb

    .line 52
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v12

    if-eqz v12, :cond_16b

    .line 53
    invoke-virtual {v3, v11, v7}, Landroidx/appcompat/widget/b1;->a(IZ)Z

    move-result v11

    iput v11, v2, Li/g$b;->r:I

    goto :goto_16f

    .line 54
    :cond_16b
    iget v11, v2, Li/g$b;->e:I

    iput v11, v2, Li/g$b;->r:I

    .line 55
    :goto_16f
    invoke-virtual {v3, v13, v7}, Landroidx/appcompat/widget/b1;->a(IZ)Z

    move-result v11

    iput-boolean v11, v2, Li/g$b;->s:Z

    .line 56
    iget-boolean v11, v2, Li/g$b;->f:Z

    invoke-virtual {v3, v15, v11}, Landroidx/appcompat/widget/b1;->a(IZ)Z

    move-result v11

    iput-boolean v11, v2, Li/g$b;->t:Z

    .line 57
    iget-boolean v11, v2, Li/g$b;->g:Z

    invoke-virtual {v3, v6, v11}, Landroidx/appcompat/widget/b1;->a(IZ)Z

    move-result v11

    iput-boolean v11, v2, Li/g$b;->u:Z

    const/16 v11, 0x15

    const/4 v12, -0x1

    .line 58
    invoke-virtual {v3, v11, v12}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v11

    iput v11, v2, Li/g$b;->v:I

    const/16 v11, 0xc

    .line 59
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v11

    iput-object v11, v2, Li/g$b;->y:Ljava/lang/String;

    const/16 v11, 0xd

    .line 60
    invoke-virtual {v3, v11, v7}, Landroidx/appcompat/widget/b1;->l(II)I

    move-result v11

    iput v11, v2, Li/g$b;->w:I

    const/16 v11, 0xf

    .line 61
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v11

    iput-object v11, v2, Li/g$b;->x:Ljava/lang/String;

    const/16 v11, 0xe

    .line 62
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->m(I)Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_1b0

    move v13, v6

    goto :goto_1b1

    :cond_1b0
    move v13, v7

    :goto_1b1
    if-eqz v13, :cond_1ca

    .line 63
    iget v14, v2, Li/g$b;->w:I

    if-nez v14, :cond_1ca

    iget-object v14, v2, Li/g$b;->x:Ljava/lang/String;

    if-nez v14, :cond_1ca

    .line 64
    sget-object v13, Li/g;->f:[Ljava/lang/Class;

    iget-object v14, v2, Li/g$b;->E:Li/g;

    iget-object v14, v14, Li/g;->b:[Ljava/lang/Object;

    invoke-virtual {v2, v11, v13, v14}, Li/g$b;->b(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Li0/b;

    iput-object v11, v2, Li/g$b;->z:Li0/b;

    goto :goto_1d6

    :cond_1ca
    if-eqz v13, :cond_1d3

    const-string v11, "SupportMenuInflater"

    const-string v13, "Ignoring attribute \'actionProviderClass\'. Action view already specified."

    .line 65
    invoke-static {v11, v13}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1d3
    const/4 v11, 0x0

    .line 66
    iput-object v11, v2, Li/g$b;->z:Li0/b;

    :goto_1d6
    const/16 v11, 0x11

    .line 67
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->n(I)Ljava/lang/CharSequence;

    move-result-object v11

    iput-object v11, v2, Li/g$b;->A:Ljava/lang/CharSequence;

    const/16 v11, 0x16

    .line 68
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->n(I)Ljava/lang/CharSequence;

    move-result-object v11

    iput-object v11, v2, Li/g$b;->B:Ljava/lang/CharSequence;

    const/16 v11, 0x13

    .line 69
    invoke-virtual {v3, v11}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v13

    if-eqz v13, :cond_1fc

    .line 70
    invoke-virtual {v3, v11, v12}, Landroidx/appcompat/widget/b1;->j(II)I

    move-result v11

    iget-object v12, v2, Li/g$b;->D:Landroid/graphics/PorterDuff$Mode;

    invoke-static {v11, v12}, Landroidx/appcompat/widget/f0;->c(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v11

    iput-object v11, v2, Li/g$b;->D:Landroid/graphics/PorterDuff$Mode;

    const/4 v11, 0x0

    goto :goto_1ff

    :cond_1fc
    const/4 v11, 0x0

    .line 71
    iput-object v11, v2, Li/g$b;->D:Landroid/graphics/PorterDuff$Mode;

    :goto_1ff
    const/16 v12, 0x12

    .line 72
    invoke-virtual {v3, v12}, Landroidx/appcompat/widget/b1;->o(I)Z

    move-result v13

    if-eqz v13, :cond_20e

    .line 73
    invoke-virtual {v3, v12}, Landroidx/appcompat/widget/b1;->c(I)Landroid/content/res/ColorStateList;

    move-result-object v11

    iput-object v11, v2, Li/g$b;->C:Landroid/content/res/ColorStateList;

    goto :goto_210

    .line 74
    :cond_20e
    iput-object v11, v2, Li/g$b;->C:Landroid/content/res/ColorStateList;

    .line 75
    :goto_210
    iget-object v3, v3, Landroidx/appcompat/widget/b1;->b:Landroid/content/res/TypedArray;

    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 76
    iput-boolean v7, v2, Li/g$b;->h:Z

    goto/16 :goto_e4

    .line 77
    :cond_219
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_229

    .line 78
    invoke-virtual {v2}, Li/g$b;->a()Landroid/view/SubMenu;

    move-result-object v3

    move-object/from16 v11, p1

    .line 79
    invoke-virtual {v0, v11, v1, v3}, Li/g;->b(Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/view/Menu;)V

    goto :goto_22d

    :cond_229
    move-object/from16 v11, p1

    move-object v8, v3

    move v10, v6

    .line 80
    :goto_22d
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v3

    goto/16 :goto_3a

    .line 81
    :cond_233
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Unexpected end of document"

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_23b
    return-void

    :cond_23c
    move-object/from16 v11, p1

    goto/16 :goto_f
.end method

.method public inflate(ILandroid/view/Menu;)V
    .registers 6

    const-string v0, "Error inflating menu XML"

    .line 1
    instance-of v1, p2, Ld0/a;

    if-nez v1, :cond_a

    .line 2
    invoke-super {p0, p1, p2}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    return-void

    :cond_a
    const/4 v1, 0x0

    .line 3
    :try_start_b
    iget-object v2, p0, Li/g;->c:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, p1}, Landroid/content/res/Resources;->getLayout(I)Landroid/content/res/XmlResourceParser;

    move-result-object v1

    .line 4
    invoke-static {v1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object p1

    .line 5
    invoke-virtual {p0, v1, p1, p2}, Li/g;->b(Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/view/Menu;)V
    :try_end_1c
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_b .. :try_end_1c} :catch_29
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_1c} :catch_22
    .catchall {:try_start_b .. :try_end_1c} :catchall_20

    .line 6
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V

    return-void

    :catchall_20
    move-exception p1

    goto :goto_30

    :catch_22
    move-exception p1

    .line 7
    :try_start_23
    new-instance p2, Landroid/view/InflateException;

    invoke-direct {p2, v0, p1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :catch_29
    move-exception p1

    .line 8
    new-instance p2, Landroid/view/InflateException;

    invoke-direct {p2, v0, p1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
    :try_end_30
    .catchall {:try_start_23 .. :try_end_30} :catchall_20

    :goto_30
    if-eqz v1, :cond_35

    .line 9
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V

    .line 10
    :cond_35
    throw p1
.end method

###### Class i.g.a (i.g$a)
.class public Li/g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/MenuItem$OnMenuItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final f:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/reflect/Method;


# direct methods
.method public static constructor <clinit>()V
    .registers 3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Class;

    const/4 v1, 0x0

    .line 1
    const-class v2, Landroid/view/MenuItem;

    aput-object v2, v0, v1

    sput-object v0, Li/g$a;->f:[Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/String;)V
    .registers 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Li/g$a;->d:Ljava/lang/Object;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    .line 4
    :try_start_9
    sget-object v0, Li/g$a;->f:[Ljava/lang/Class;

    invoke-virtual {p1, p2, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iput-object v0, p0, Li/g$a;->e:Ljava/lang/reflect/Method;
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_11} :catch_12

    return-void

    :catch_12
    move-exception v0

    .line 5
    new-instance v1, Landroid/view/InflateException;

    const-string v2, "Couldn\'t resolve menu item onClick handler "

    const-string v3, " in class "

    invoke-static {v2, p2, v3}, Landroidx/activity/result/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 7
    invoke-virtual {v1, v0}, Landroid/view/InflateException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 8
    throw v1
.end method


# virtual methods
.method public onMenuItemClick(Landroid/view/MenuItem;)Z
    .registers 7

    .line 1
    :try_start_0
    iget-object v0, p0, Li/g$a;->e:Ljava/lang/reflect/Method;

    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_1f

    .line 2
    iget-object v0, p0, Li/g$a;->e:Ljava/lang/reflect/Method;

    iget-object v1, p0, Li/g$a;->d:Ljava/lang/Object;

    new-array v3, v3, [Ljava/lang/Object;

    aput-object p1, v3, v2

    invoke-virtual {v0, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1

    .line 3
    :cond_1f
    iget-object v0, p0, Li/g$a;->e:Ljava/lang/reflect/Method;

    iget-object v1, p0, Li/g$a;->d:Ljava/lang/Object;

    new-array v4, v3, [Ljava/lang/Object;

    aput-object p1, v4, v2

    invoke-virtual {v0, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2a
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_2a} :catch_2b

    return v3

    :catch_2b
    move-exception p1

    .line 4
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

###### Class i.g.b (i.g$b)
.class public Li/g$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public A:Ljava/lang/CharSequence;

.field public B:Ljava/lang/CharSequence;

.field public C:Landroid/content/res/ColorStateList;

.field public D:Landroid/graphics/PorterDuff$Mode;

.field public final synthetic E:Li/g;

.field public a:Landroid/view/Menu;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:I

.field public j:I

.field public k:Ljava/lang/CharSequence;

.field public l:Ljava/lang/CharSequence;

.field public m:I

.field public n:C

.field public o:I

.field public p:C

.field public q:I

.field public r:I

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:I

.field public w:I

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public z:Li0/b;


# direct methods
.method public constructor <init>(Li/g;Landroid/view/Menu;)V
    .registers 3

    .line 1
    iput-object p1, p0, Li/g$b;->E:Li/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Li/g$b;->C:Landroid/content/res/ColorStateList;

    .line 3
    iput-object p1, p0, Li/g$b;->D:Landroid/graphics/PorterDuff$Mode;

    .line 4
    iput-object p2, p0, Li/g$b;->a:Landroid/view/Menu;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Li/g$b;->b:I

    .line 6
    iput p1, p0, Li/g$b;->c:I

    .line 7
    iput p1, p0, Li/g$b;->d:I

    .line 8
    iput p1, p0, Li/g$b;->e:I

    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Li/g$b;->f:Z

    .line 10
    iput-boolean p1, p0, Li/g$b;->g:Z

    return-void
.end method


# virtual methods
.method public a()Landroid/view/SubMenu;
    .registers 6

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Li/g$b;->h:Z

    .line 2
    iget-object v0, p0, Li/g$b;->a:Landroid/view/Menu;

    iget v1, p0, Li/g$b;->b:I

    iget v2, p0, Li/g$b;->i:I

    iget v3, p0, Li/g$b;->j:I

    iget-object v4, p0, Li/g$b;->k:Ljava/lang/CharSequence;

    invoke-interface {v0, v1, v2, v3, v4}, Landroid/view/Menu;->addSubMenu(IIILjava/lang/CharSequence;)Landroid/view/SubMenu;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Landroid/view/SubMenu;->getItem()Landroid/view/MenuItem;

    move-result-object v1

    invoke-virtual {p0, v1}, Li/g$b;->c(Landroid/view/MenuItem;)V

    return-object v0
.end method

.method public final b(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Class<",
            "*>;[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Li/g$b;->E:Li/g;

    iget-object v0, v0, Li/g;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1, v1, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p2

    const/4 v0, 0x1

    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/reflect/Constructor;->setAccessible(Z)V

    .line 4
    invoke-virtual {p2, p3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_19} :catch_1a

    return-object p1

    :catch_1a
    move-exception p2

    .line 5
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Cannot instantiate class: "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p3, "SupportMenuInflater"

    invoke-static {p3, p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 p1, 0x0

    return-object p1
.end method

.method public final c(Landroid/view/MenuItem;)V
    .registers 9

    .line 1
    iget-boolean v0, p0, Li/g$b;->s:Z

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    move-result-object v0

    iget-boolean v1, p0, Li/g$b;->t:Z

    .line 2
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    move-result-object v0

    iget-boolean v1, p0, Li/g$b;->u:Z

    .line 3
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    move-result-object v0

    iget v1, p0, Li/g$b;->r:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-lt v1, v3, :cond_1a

    move v1, v3

    goto :goto_1b

    :cond_1a
    move v1, v2

    .line 4
    :goto_1b
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setCheckable(Z)Landroid/view/MenuItem;

    move-result-object v0

    iget-object v1, p0, Li/g$b;->l:Ljava/lang/CharSequence;

    .line 5
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setTitleCondensed(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    move-result-object v0

    iget v1, p0, Li/g$b;->m:I

    .line 6
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 7
    iget v0, p0, Li/g$b;->v:I

    if-ltz v0, :cond_31

    .line 8
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 9
    :cond_31
    iget-object v0, p0, Li/g$b;->y:Ljava/lang/String;

    if-eqz v0, :cond_62

    .line 10
    iget-object v0, p0, Li/g$b;->E:Li/g;

    iget-object v0, v0, Li/g;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->isRestricted()Z

    move-result v0

    if-nez v0, :cond_5a

    .line 11
    new-instance v0, Li/g$a;

    iget-object v1, p0, Li/g$b;->E:Li/g;

    .line 12
    iget-object v4, v1, Li/g;->d:Ljava/lang/Object;

    if-nez v4, :cond_4f

    .line 13
    iget-object v4, v1, Li/g;->c:Landroid/content/Context;

    invoke-virtual {v1, v4}, Li/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    iput-object v4, v1, Li/g;->d:Ljava/lang/Object;

    .line 14
    :cond_4f
    iget-object v1, v1, Li/g;->d:Ljava/lang/Object;

    .line 15
    iget-object v4, p0, Li/g$b;->y:Ljava/lang/String;

    invoke-direct {v0, v1, v4}, Li/g$a;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    goto :goto_62

    .line 17
    :cond_5a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "The android:onClick attribute cannot be used within a restricted context"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 18
    :cond_62
    :goto_62
    iget v0, p0, Li/g$b;->r:I

    const/4 v1, 0x2

    if-lt v0, v1, :cond_a7

    .line 19
    instance-of v0, p1, Landroidx/appcompat/view/menu/g;

    if-eqz v0, :cond_72

    .line 20
    move-object v0, p1

    check-cast v0, Landroidx/appcompat/view/menu/g;

    invoke-virtual {v0, v3}, Landroidx/appcompat/view/menu/g;->k(Z)V

    goto :goto_a7

    .line 21
    :cond_72
    instance-of v0, p1, Lj/c;

    if-eqz v0, :cond_a7

    .line 22
    move-object v0, p1

    check-cast v0, Lj/c;

    .line 23
    :try_start_79
    iget-object v1, v0, Lj/c;->e:Ljava/lang/reflect/Method;

    if-nez v1, :cond_91

    .line 24
    iget-object v1, v0, Lj/c;->d:Ld0/b;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v4, "setExclusiveCheckable"

    new-array v5, v3, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v6, v5, v2

    .line 25
    invoke-virtual {v1, v4, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    iput-object v1, v0, Lj/c;->e:Ljava/lang/reflect/Method;

    .line 26
    :cond_91
    iget-object v1, v0, Lj/c;->e:Ljava/lang/reflect/Method;

    iget-object v0, v0, Lj/c;->d:Ld0/b;

    new-array v4, v3, [Ljava/lang/Object;

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    aput-object v5, v4, v2

    invoke-virtual {v1, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_9e
    .catch Ljava/lang/Exception; {:try_start_79 .. :try_end_9e} :catch_9f

    goto :goto_a7

    :catch_9f
    move-exception v0

    const-string v1, "MenuItemWrapper"

    const-string v4, "Error while calling setExclusiveCheckable"

    .line 27
    invoke-static {v1, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 28
    :cond_a7
    :goto_a7
    iget-object v0, p0, Li/g$b;->x:Ljava/lang/String;

    if-eqz v0, :cond_bb

    .line 29
    sget-object v1, Li/g;->e:[Ljava/lang/Class;

    iget-object v2, p0, Li/g$b;->E:Li/g;

    iget-object v2, v2, Li/g;->a:[Ljava/lang/Object;

    invoke-virtual {p0, v0, v1, v2}, Li/g$b;->b(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 30
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    move v2, v3

    .line 31
    :cond_bb
    iget v0, p0, Li/g$b;->w:I

    if-lez v0, :cond_cc

    if-nez v2, :cond_c5

    .line 32
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(I)Landroid/view/MenuItem;

    goto :goto_cc

    :cond_c5
    const-string v0, "SupportMenuInflater"

    const-string v1, "Ignoring attribute \'itemActionViewLayout\'. Action view already specified."

    .line 33
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    :cond_cc
    :goto_cc
    iget-object v0, p0, Li/g$b;->z:Li0/b;

    if-eqz v0, :cond_e2

    .line 35
    instance-of v1, p1, Ld0/b;

    if-eqz v1, :cond_db

    .line 36
    move-object v1, p1

    check-cast v1, Ld0/b;

    invoke-interface {v1, v0}, Ld0/b;->b(Li0/b;)Ld0/b;

    goto :goto_e2

    :cond_db
    const-string v0, "MenuItemCompat"

    const-string v1, "setActionProvider: item does not implement SupportMenuItem; ignoring"

    .line 37
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 38
    :cond_e2
    :goto_e2
    iget-object v0, p0, Li/g$b;->A:Ljava/lang/CharSequence;

    .line 39
    instance-of v1, p1, Ld0/b;

    if-eqz v1, :cond_ef

    .line 40
    move-object v2, p1

    check-cast v2, Ld0/b;

    invoke-interface {v2, v0}, Ld0/b;->setContentDescription(Ljava/lang/CharSequence;)Ld0/b;

    goto :goto_f2

    .line 41
    :cond_ef
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setContentDescription(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 42
    :goto_f2
    iget-object v0, p0, Li/g$b;->B:Ljava/lang/CharSequence;

    if-eqz v1, :cond_fd

    .line 43
    move-object v2, p1

    check-cast v2, Ld0/b;

    invoke-interface {v2, v0}, Ld0/b;->setTooltipText(Ljava/lang/CharSequence;)Ld0/b;

    goto :goto_100

    .line 44
    :cond_fd
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setTooltipText(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 45
    :goto_100
    iget-char v0, p0, Li/g$b;->n:C

    iget v2, p0, Li/g$b;->o:I

    if-eqz v1, :cond_10d

    .line 46
    move-object v3, p1

    check-cast v3, Ld0/b;

    invoke-interface {v3, v0, v2}, Ld0/b;->setAlphabeticShortcut(CI)Landroid/view/MenuItem;

    goto :goto_110

    .line 47
    :cond_10d
    invoke-interface {p1, v0, v2}, Landroid/view/MenuItem;->setAlphabeticShortcut(CI)Landroid/view/MenuItem;

    .line 48
    :goto_110
    iget-char v0, p0, Li/g$b;->p:C

    iget v2, p0, Li/g$b;->q:I

    if-eqz v1, :cond_11d

    .line 49
    move-object v3, p1

    check-cast v3, Ld0/b;

    invoke-interface {v3, v0, v2}, Ld0/b;->setNumericShortcut(CI)Landroid/view/MenuItem;

    goto :goto_120

    .line 50
    :cond_11d
    invoke-interface {p1, v0, v2}, Landroid/view/MenuItem;->setNumericShortcut(CI)Landroid/view/MenuItem;

    .line 51
    :goto_120
    iget-object v0, p0, Li/g$b;->D:Landroid/graphics/PorterDuff$Mode;

    if-eqz v0, :cond_130

    if-eqz v1, :cond_12d

    .line 52
    move-object v2, p1

    check-cast v2, Ld0/b;

    invoke-interface {v2, v0}, Ld0/b;->setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;

    goto :goto_130

    .line 53
    :cond_12d
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;

    .line 54
    :cond_130
    :goto_130
    iget-object v0, p0, Li/g$b;->C:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_13f

    if-eqz v1, :cond_13c

    .line 55
    check-cast p1, Ld0/b;

    invoke-interface {p1, v0}, Ld0/b;->setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;

    goto :goto_13f

    .line 56
    :cond_13c
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;

    :cond_13f
    :goto_13f
    return-void
.end method
