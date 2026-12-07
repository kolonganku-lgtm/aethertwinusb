###### Class xyz.aethersx2.android.j (xyz.aethersx2.android.j)
.class public Lxyz/aethersx2/android/j;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# static fields
.field public static final synthetic w:I


# instance fields
.field public d:I

.field public e:Ljava/lang/String;

.field public f:[Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Landroid/view/View;

.field public i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lxyz/aethersx2/android/TouchscreenControllerButtonView;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lxyz/aethersx2/android/TouchscreenControllerAxisView;",
            ">;"
        }
    .end annotation
.end field

.field public k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

.field public l:Z

.field public m:Ljava/lang/String;

.field public n:I

.field public o:Landroid/view/View;

.field public p:Ljava/lang/String;

.field public q:F

.field public r:F

.field public s:F

.field public t:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public u:I

.field public v:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lxyz/aethersx2/android/j;->n:I

    .line 6
    iput-object p1, p0, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    .line 7
    iput-object p1, p0, Lxyz/aethersx2/android/j;->p:Ljava/lang/String;

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lxyz/aethersx2/android/j;->q:F

    .line 9
    iput v0, p0, Lxyz/aethersx2/android/j;->r:F

    .line 10
    iput v0, p0, Lxyz/aethersx2/android/j;->s:F

    .line 11
    iput-object p1, p0, Lxyz/aethersx2/android/j;->t:Landroidx/constraintlayout/widget/ConstraintLayout;

    const/16 p1, 0x64

    .line 12
    iput p1, p0, Lxyz/aethersx2/android/j;->u:I

    .line 13
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->setFocusable(Z)V

    .line 15
    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->setFocusableInTouchMode(Z)V

    return-void
.end method

.method public static synthetic a(Lxyz/aethersx2/android/j;I)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Lxyz/aethersx2/android/j;->setOpacity(I)V

    return-void
.end method

.method private getOrientationString()Ljava/lang/String;
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_14

    const-string v0, "Landscape"

    return-object v0

    :cond_14
    const-string v0, "Portrait"

    return-object v0
.end method

.method private setOpacity(I)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "TouchscreenController/Opacity"

    .line 3
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 4
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 5
    invoke-virtual {p0}, Lxyz/aethersx2/android/j;->r()V

    return-void
.end method


# virtual methods
.method public b(Landroid/content/Context;)Landroidx/appcompat/app/d$a;
    .registers 10

    .line 1
    new-instance v0, Landroidx/appcompat/app/d$a;

    invoke-direct {v0, p1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 2
    iget-object p1, p0, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    iget-object v1, p0, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/2addr v1, p1

    iget-object p1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz p1, :cond_1a

    move p1, v2

    goto :goto_1b

    :cond_1a
    move p1, v3

    :goto_1b
    add-int/2addr v1, p1

    new-array p1, v1, [Ljava/lang/CharSequence;

    .line 3
    iget-object v1, p0, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget-object v4, p0, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    add-int/2addr v4, v1

    iget-object v1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz v1, :cond_31

    move v1, v2

    goto :goto_32

    :cond_31
    move v1, v3

    :goto_32
    add-int/2addr v4, v1

    new-array v1, v4, [Z

    .line 4
    iget-object v4, p0, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move v5, v3

    :goto_3c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    .line 5
    invoke-virtual {v6}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    aput-object v7, p1, v5

    .line 6
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v6

    if-nez v6, :cond_56

    move v6, v2

    goto :goto_57

    :cond_56
    move v6, v3

    :goto_57
    aput-boolean v6, v1, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_3c

    .line 7
    :cond_5c
    iget-object v4, p0, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_62
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_82

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    .line 8
    invoke-virtual {v6}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    aput-object v7, p1, v5

    .line 9
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v6

    if-nez v6, :cond_7c

    move v6, v2

    goto :goto_7d

    :cond_7c
    move v6, v3

    :goto_7d
    aput-boolean v6, v1, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_62

    .line 10
    :cond_82
    iget-object v4, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz v4, :cond_97

    .line 11
    invoke-virtual {v4}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v4

    aput-object v4, p1, v5

    .line 12
    iget-object v4, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    move-result v4

    if-nez v4, :cond_95

    move v3, v2

    :cond_95
    aput-boolean v3, v1, v5

    :cond_97
    const v3, 0x7f10005d

    .line 13
    invoke-virtual {v0, v3}, Landroidx/appcompat/app/d$a;->h(I)Landroidx/appcompat/app/d$a;

    .line 14
    new-instance v3, Le3/h1;

    invoke-direct {v3, p0}, Le3/h1;-><init>(Lxyz/aethersx2/android/j;)V

    .line 15
    iget-object v4, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object p1, v4, Landroidx/appcompat/app/AlertController$b;->p:[Ljava/lang/CharSequence;

    .line 16
    iput-object v3, v4, Landroidx/appcompat/app/AlertController$b;->x:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    .line 17
    iput-object v1, v4, Landroidx/appcompat/app/AlertController$b;->t:[Z

    .line 18
    iput-boolean v2, v4, Landroidx/appcompat/app/AlertController$b;->u:Z

    const p1, 0x7f10005a

    .line 19
    sget-object v1, Le3/d;->w:Le3/d;

    invoke-virtual {v0, p1, v1}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    return-object v0
.end method

.method public c()V
    .registers 4

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/j;->t:Landroidx/constraintlayout/widget/ConstraintLayout;

    const/4 v1, 0x0

    if-eqz v0, :cond_10

    .line 2
    iget-object v2, p0, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    if-eqz v2, :cond_e

    .line 3
    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 4
    :cond_e
    iput-object v1, p0, Lxyz/aethersx2/android/j;->t:Landroidx/constraintlayout/widget/ConstraintLayout;

    :cond_10
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lxyz/aethersx2/android/j;->n:I

    .line 6
    iput-object v1, p0, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    .line 7
    iput-object v1, p0, Lxyz/aethersx2/android/j;->p:Ljava/lang/String;

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lxyz/aethersx2/android/j;->q:F

    .line 9
    iput v0, p0, Lxyz/aethersx2/android/j;->r:F

    .line 10
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->isVMPaused()Z

    move-result v0

    if-eqz v0, :cond_26

    const/4 v0, 0x0

    .line 11
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->pauseVM(Z)V

    :cond_26
    return-void
.end method

.method public final d(Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    iget-object v1, p0, Lxyz/aethersx2/android/j;->g:Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const/4 v1, 0x1

    aput-object p1, v0, v1

    iget-object p1, p0, Lxyz/aethersx2/android/j;->m:Ljava/lang/String;

    const/4 v1, 0x2

    aput-object p1, v0, v1

    const-string p1, "TouchscreenController/%s/%s%sScale"

    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final e(Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    iget-object v1, p0, Lxyz/aethersx2/android/j;->g:Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const/4 v1, 0x1

    aput-object p1, v0, v1

    iget-object p1, p0, Lxyz/aethersx2/android/j;->m:Ljava/lang/String;

    const/4 v1, 0x2

    aput-object p1, v0, v1

    const-string p1, "TouchscreenController/%s/%s%sVisible"

    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final f(Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    iget-object v1, p0, Lxyz/aethersx2/android/j;->g:Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const/4 v1, 0x1

    aput-object p1, v0, v1

    iget-object p1, p0, Lxyz/aethersx2/android/j;->m:Ljava/lang/String;

    const/4 v1, 0x2

    aput-object p1, v0, v1

    const-string p1, "TouchscreenController/%s/%s%sXTranslation"

    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final g(Ljava/lang/String;)Ljava/lang/String;
    .registers 5

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    iget-object v1, p0, Lxyz/aethersx2/android/j;->g:Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const/4 v1, 0x1

    aput-object p1, v0, v1

    iget-object p1, p0, Lxyz/aethersx2/android/j;->m:Ljava/lang/String;

    const/4 v1, 0x2

    aput-object p1, v0, v1

    const-string p1, "TouchscreenController/%s/%s%sYTranslation"

    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final h(Ljava/lang/String;)I
    .registers 6

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/j;->f:[Ljava/lang/String;

    const/4 v1, -0x1

    if-nez v0, :cond_6

    return v1

    :cond_6
    const/4 v0, 0x0

    .line 2
    :goto_7
    iget-object v2, p0, Lxyz/aethersx2/android/j;->f:[Ljava/lang/String;

    array-length v3, v2

    if-ge v0, v3, :cond_18

    .line 3
    aget-object v2, v2, v0

    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_15

    return v0

    :cond_15
    add-int/lit8 v0, v0, 0x1

    goto :goto_7

    :cond_18
    return v1
.end method

.method public i(ILjava/lang/String;Ljava/lang/String;ZZ)V
    .registers 19

    move-object v7, p0

    move-object/from16 v0, p3

    move v1, p1

    .line 1
    iput v1, v7, Lxyz/aethersx2/android/j;->d:I

    move-object v1, p2

    .line 2
    iput-object v1, v7, Lxyz/aethersx2/android/j;->e:Ljava/lang/String;

    .line 3
    invoke-static {p2}, Lxyz/aethersx2/android/NativeLibrary;->getPadBindNames(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    iput-object v1, v7, Lxyz/aethersx2/android/j;->f:[Ljava/lang/String;

    .line 4
    iput-object v0, v7, Lxyz/aethersx2/android/j;->g:Ljava/lang/String;

    move/from16 v1, p4

    .line 5
    iput-boolean v1, v7, Lxyz/aethersx2/android/j;->l:Z

    .line 6
    invoke-direct {p0}, Lxyz/aethersx2/android/j;->getOrientationString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v7, Lxyz/aethersx2/android/j;->m:Ljava/lang/String;

    .line 7
    iget v1, v7, Lxyz/aethersx2/android/j;->n:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_23

    .line 8
    invoke-virtual {p0}, Lxyz/aethersx2/android/j;->c()V

    .line 9
    :cond_23
    iget-object v1, v7, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 10
    iget-object v1, v7, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 11
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 12
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const/4 v3, -0x1

    .line 13
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->hashCode()I

    move-result v4

    const/4 v5, 0x0

    const/4 v6, 0x3

    const/4 v8, 0x2

    sparse-switch v4, :sswitch_data_24c

    goto :goto_6b

    :sswitch_44
    const-string v4, "digital"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6b

    move v3, v5

    goto :goto_6b

    :sswitch_4e
    const-string v4, "none"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6b

    move v3, v6

    goto :goto_6b

    :sswitch_58
    const-string v4, "analog_stick"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6b

    move v3, v2

    goto :goto_6b

    :sswitch_62
    const-string v4, "analog_sticks"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6b

    move v3, v8

    :cond_6b
    :goto_6b
    if-eqz v3, :cond_89

    if-eq v3, v2, :cond_7f

    if-eq v3, v8, :cond_75

    const/4 v0, 0x0

    .line 14
    iput-object v0, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    goto :goto_92

    :cond_75
    const v0, 0x7f0c004f

    .line 15
    invoke-virtual {v1, v0, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    iput-object v0, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    goto :goto_92

    :cond_7f
    const v0, 0x7f0c004e

    .line 16
    invoke-virtual {v1, v0, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    iput-object v0, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    goto :goto_92

    :cond_89
    const v0, 0x7f0c0050

    .line 17
    invoke-virtual {v1, v0, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    iput-object v0, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    .line 18
    :goto_92
    iget-object v0, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    if-nez v0, :cond_97

    return-void

    .line 19
    :cond_97
    new-instance v1, Le3/i1;

    invoke-direct {v1, p0}, Le3/i1;-><init>(Lxyz/aethersx2/android/j;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 20
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 21
    iget-object v0, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v1, 0x7f0900b5

    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-nez v0, :cond_b4

    goto :goto_11d

    :cond_b4
    const-string v1, "DPad"

    .line 23
    invoke-virtual {v0, v1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->setConfigName(Ljava/lang/String;)V

    .line 24
    invoke-virtual {v0, v2}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->setDefaultVisibility(Z)V

    .line 25
    iget-boolean v1, v7, Lxyz/aethersx2/android/j;->l:Z

    invoke-virtual {v0, v1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->setHapticFeedback(Z)V

    .line 26
    iput-object v0, v7, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    const-string v1, "Left"

    .line 27
    invoke-virtual {p0, v1}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result v1

    const-string v3, "Right"

    .line 28
    invoke-virtual {p0, v3}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result v3

    const-string v4, "Up"

    .line 29
    invoke-virtual {p0, v4}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result v4

    const-string v9, "Down"

    .line 30
    invoke-virtual {p0, v9}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result v9

    const/4 v10, 0x5

    new-array v10, v10, [Ljava/lang/Object;

    const-string v11, ""

    aput-object v11, v10, v5

    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v10, v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v10, v8

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v10, v6

    const/4 v11, 0x4

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    aput-object v12, v10, v11

    const-string v11, "%s(DPad) -> %d,%d,%d,%d"

    invoke-static {v11, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    const-string v11, "TouchscreenController"

    invoke-static {v11, v10}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    if-gez v1, :cond_10f

    if-gez v3, :cond_10f

    if-gez v4, :cond_10f

    if-gez v9, :cond_10f

    goto :goto_11d

    .line 32
    :cond_10f
    iget v10, v7, Lxyz/aethersx2/android/j;->d:I

    .line 33
    iput v10, v0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->n:I

    .line 34
    iget-object v0, v0, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->e:[I

    aput v1, v0, v6

    .line 35
    aput v3, v0, v2

    .line 36
    aput v4, v0, v5

    .line 37
    aput v9, v0, v8

    .line 38
    :goto_11d
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900a5

    const/4 v8, 0x1

    const/4 v5, 0x1

    const-string v3, "L1Button"

    const-string v4, "L1"

    move-object v0, p0

    move/from16 v6, p5

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 39
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900a6

    const-string v3, "L2Button"

    const-string v4, "L2"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 40
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900ae

    const-string v3, "SelectButton"

    const-string v4, "Select"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 41
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900b0

    const-string v3, "StartButton"

    const-string v4, "Start"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 42
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900b4

    const-string v3, "TriangleButton"

    const-string v4, "Triangle"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 43
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900a3

    const-string v3, "CircleButton"

    const-string v4, "Circle"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 44
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900a4

    const-string v3, "CrossButton"

    const-string v4, "Cross"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 45
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900af

    const-string v3, "SquareButton"

    const-string v4, "Square"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 46
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900ab

    const-string v3, "R1Button"

    const-string v4, "R1"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 47
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900ac

    const-string v3, "R2Button"

    const-string v4, "R2"

    move v5, v8

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 48
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900a7

    const/4 v8, 0x0

    const/4 v5, 0x0

    const-string v3, "L3Button"

    const-string v4, "L3"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 49
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900ad

    const-string v3, "R3Button"

    const-string v4, "R3"

    move v5, v8

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 50
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f09009d

    const/4 v5, 0x1

    const/4 v6, 0x1

    const-string v3, "LeftAxis"

    const-string v4, "L"

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->k(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)Z

    move-result v0

    if-nez v0, :cond_1d6

    .line 51
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f09009d

    const/4 v5, 0x0

    const/4 v6, 0x1

    const-string v3, "LeftAxis"

    const-string v4, ""

    move-object v0, p0

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->k(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)Z

    .line 52
    :cond_1d6
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f09009e

    const/4 v5, 0x1

    const/4 v6, 0x1

    const-string v3, "RightAxis"

    const-string v4, "R"

    move-object v0, p0

    invoke-virtual/range {v0 .. v6}, Lxyz/aethersx2/android/j;->k(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)Z

    .line 53
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900b2

    sget-object v4, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->g:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const/4 v6, 0x0

    const/4 v5, 0x0

    const-string v3, "ToggleFastForward"

    invoke-virtual/range {v0 .. v5}, Lxyz/aethersx2/android/j;->m(Landroid/view/View;ILjava/lang/String;Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;Z)V

    .line 54
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900b3

    sget-object v4, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->e:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v3, "ToggleTurbo"

    invoke-virtual/range {v0 .. v5}, Lxyz/aethersx2/android/j;->m(Landroid/view/View;ILjava/lang/String;Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;Z)V

    .line 55
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900b1

    sget-object v4, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->f:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v3, "ToggleSlowmo"

    move v5, v6

    invoke-virtual/range {v0 .. v5}, Lxyz/aethersx2/android/j;->m(Landroid/view/View;ILjava/lang/String;Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;Z)V

    .line 56
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900a2

    sget-object v4, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->h:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const/4 v6, 0x1

    const/4 v5, 0x1

    const-string v3, "AnalogToggle"

    invoke-virtual/range {v0 .. v5}, Lxyz/aethersx2/android/j;->m(Landroid/view/View;ILjava/lang/String;Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;Z)V

    .line 57
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900a8

    sget-object v4, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->i:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v3, "OpenPauseMenu"

    move v5, v6

    invoke-virtual/range {v0 .. v5}, Lxyz/aethersx2/android/j;->m(Landroid/view/View;ILjava/lang/String;Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;Z)V

    .line 58
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900a9

    sget-object v4, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->j:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const/4 v6, 0x0

    const/4 v5, 0x0

    const-string v3, "QuickLoad"

    invoke-virtual/range {v0 .. v5}, Lxyz/aethersx2/android/j;->m(Landroid/view/View;ILjava/lang/String;Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;Z)V

    .line 59
    iget-object v1, v7, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    const v2, 0x7f0900aa

    sget-object v4, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->k:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v3, "QuickSave"

    move v5, v6

    invoke-virtual/range {v0 .. v5}, Lxyz/aethersx2/android/j;->m(Landroid/view/View;ILjava/lang/String;Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;Z)V

    .line 60
    invoke-virtual {p0}, Lxyz/aethersx2/android/j;->n()V

    .line 61
    invoke-virtual {p0}, Lxyz/aethersx2/android/j;->r()V

    .line 62
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->requestLayout()V

    return-void

    :sswitch_data_24c
    .sparse-switch
        -0x56dba7ee -> :sswitch_62
        -0x2cd477f -> :sswitch_58
        0x33af38 -> :sswitch_4e
        0x62f8ee18 -> :sswitch_44
    .end sparse-switch
.end method

.method public final j(I)Z
    .registers 5

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    .line 2
    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getPointerId()I

    move-result v1

    if-ne v1, p1, :cond_6

    return v2

    .line 3
    :cond_1a
    iget-object v0, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz v0, :cond_25

    invoke-virtual {v0}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getPointerId()I

    move-result v0

    if-ne v0, p1, :cond_25

    return v2

    :cond_25
    const/4 p1, 0x0

    return p1
.end method

.method public final k(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)Z
    .registers 12

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    const/4 p2, 0x0

    if-nez p1, :cond_a

    return p2

    .line 2
    :cond_a
    invoke-virtual {p1, p3}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->setConfigName(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1, p6}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->setDefaultVisibility(Z)V

    .line 4
    iget-object p3, p0, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "Left"

    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, p3}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result p3

    .line 6
    new-instance p6, Ljava/lang/StringBuilder;

    invoke-direct {p6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p6, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "Right"

    invoke-virtual {p6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p6

    invoke-virtual {p0, p6}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result p6

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "Up"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result v0

    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "Down"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result v1

    const/4 v2, 0x5

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p4, v2, p2

    .line 9
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    const/4 v3, 0x1

    aput-object p4, v2, v3

    const/4 p4, 0x2

    invoke-static {p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v2, p4

    const/4 p4, 0x3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v2, p4

    const/4 p4, 0x4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v2, p4

    const-string p4, "%s(ButtonAxis) -> %d,%d,%d,%d"

    invoke-static {p4, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p4

    const-string v2, "TouchscreenController"

    invoke-static {v2, p4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    if-gez p3, :cond_9e

    if-gez p6, :cond_9e

    if-gez v0, :cond_9e

    if-gez v1, :cond_9e

    return p2

    .line 10
    :cond_9e
    iget p2, p0, Lxyz/aethersx2/android/j;->d:I

    .line 11
    iput p2, p1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->n:I

    .line 12
    iput p3, p1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->o:I

    .line 13
    iput p6, p1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->p:I

    .line 14
    iput v0, p1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->q:I

    .line 15
    iput v1, p1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->r:I

    .line 16
    iput-boolean p5, p1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->s:Z

    return v3
.end method

.method public final l(Landroid/view/View;ILjava/lang/String;Ljava/lang/String;ZZ)V
    .registers 9

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    if-nez p1, :cond_9

    return-void

    .line 2
    :cond_9
    invoke-virtual {p1, p3}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setConfigName(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1, p5}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setDefaultVisibility(Z)V

    .line 4
    invoke-virtual {p1, p6}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setIsGlidable(Z)V

    .line 5
    iget-object p2, p0, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {p0, p4}, Lxyz/aethersx2/android/j;->h(Ljava/lang/String;)I

    move-result p2

    const/4 p3, 0x2

    new-array p5, p3, [Ljava/lang/Object;

    const/4 p6, 0x0

    aput-object p4, p5, p6

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x1

    aput-object v0, p5, v1

    const-string v0, "%s -> %d"

    invoke-static {v0, p5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p5

    const-string v0, "TouchscreenController"

    invoke-static {v0, p5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    if-ltz p2, :cond_41

    .line 8
    iget p3, p0, Lxyz/aethersx2/android/j;->d:I

    .line 9
    iput p3, p1, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->h:I

    .line 10
    iput p2, p1, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->i:I

    .line 11
    iget-boolean p2, p0, Lxyz/aethersx2/android/j;->l:Z

    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setHapticFeedback(Z)V

    goto :goto_52

    :cond_41
    new-array p1, p3, [Ljava/lang/Object;

    aput-object p4, p1, p6

    .line 12
    iget-object p2, p0, Lxyz/aethersx2/android/j;->e:Ljava/lang/String;

    aput-object p2, p1, v1

    const-string p2, "Unknown button name \'%s\' for \'%s\'"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_52
    return-void
.end method

.method public final m(Landroid/view/View;ILjava/lang/String;Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;Z)V
    .registers 6

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    if-nez p1, :cond_9

    return-void

    .line 2
    :cond_9
    invoke-virtual {p1, p3}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setConfigName(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1, p5}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setDefaultVisibility(Z)V

    .line 4
    invoke-virtual {p1, p4}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setHotkey(Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;)V

    const/4 p2, 0x0

    .line 5
    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setIsGlidable(Z)V

    .line 6
    iget-object p2, p0, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final n()V
    .registers 10

    .line 1
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :catch_e
    :goto_e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x4

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    if-eqz v2, :cond_73

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    .line 3
    :try_start_1f
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lxyz/aethersx2/android/j;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v7

    invoke-virtual {v2, v7}, Landroid/view/View;->setTranslationX(F)V

    .line 4
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lxyz/aethersx2/android/j;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v6

    invoke-virtual {v2, v6}, Landroid/view/View;->setTranslationY(F)V

    .line 5
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v6, v5}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v6

    invoke-virtual {v2, v6}, Landroid/view/View;->setScaleX(F)V

    .line 6
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v6, v5}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v5

    invoke-virtual {v2, v5}, Landroid/view/View;->setScaleY(F)V

    .line 7
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lxyz/aethersx2/android/j;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getDefaultVisibility()Z

    move-result v6

    invoke-interface {v0, v5, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_6e

    goto :goto_6f

    :cond_6e
    move v3, v4

    .line 8
    :goto_6f
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V
    :try_end_72
    .catch Ljava/lang/ClassCastException; {:try_start_1f .. :try_end_72} :catch_e

    goto :goto_e

    .line 9
    :cond_73
    iget-object v1, p0, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :catch_79
    :goto_79
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_da

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    .line 10
    :try_start_85
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lxyz/aethersx2/android/j;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v7

    invoke-virtual {v2, v7}, Landroid/view/View;->setTranslationX(F)V

    .line 11
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lxyz/aethersx2/android/j;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v7

    invoke-virtual {v2, v7}, Landroid/view/View;->setTranslationY(F)V

    .line 12
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7, v5}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v7

    invoke-virtual {v2, v7}, Landroid/view/View;->setScaleX(F)V

    .line 13
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7, v5}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v7

    invoke-virtual {v2, v7}, Landroid/view/View;->setScaleY(F)V

    .line 14
    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lxyz/aethersx2/android/j;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getDefaultVisibility()Z

    move-result v8

    invoke-interface {v0, v7, v8}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_d5

    move v7, v3

    goto :goto_d6

    :cond_d5
    move v7, v4

    .line 15
    :goto_d6
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V
    :try_end_d9
    .catch Ljava/lang/ClassCastException; {:try_start_85 .. :try_end_d9} :catch_79

    goto :goto_79

    .line 16
    :cond_da
    iget-object v1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz v1, :cond_13d

    .line 17
    :try_start_de
    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lxyz/aethersx2/android/j;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 18
    iget-object v1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lxyz/aethersx2/android/j;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 19
    iget-object v1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2, v5}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleX(F)V

    .line 20
    iget-object v1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2, v5}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleY(F)V

    .line 21
    iget-object v1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lxyz/aethersx2/android/j;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v2}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getDefaultVisibility()Z

    move-result v2

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    .line 22
    iget-object v1, p0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz v0, :cond_139

    goto :goto_13a

    :cond_139
    move v3, v4

    :goto_13a
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V
    :try_end_13d
    .catch Ljava/lang/ClassCastException; {:try_start_de .. :try_end_13d} :catch_13d

    :catch_13d
    :cond_13d
    return-void
.end method

.method public final o(Ljava/lang/String;Z)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 3
    invoke-virtual {p0, p1}, Lxyz/aethersx2/android/j;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 4
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void
.end method

.method public final p(F)F
    .registers 5

    .line 1
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    const/4 v1, 0x1

    const/high16 v2, 0x41a00000    # 20.0f

    invoke-static {v1, v2, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v0

    div-float/2addr p1, v0

    .line 2
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    int-to-float p1, p1

    mul-float/2addr p1, v0

    return p1
.end method

.method public q(I)V
    .registers 5

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/j;->t:Landroidx/constraintlayout/widget/ConstraintLayout;

    if-nez v0, :cond_2e

    .line 2
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0c0051

    const/4 v2, 0x0

    .line 3
    invoke-virtual {v0, v1, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    iput-object v0, p0, Lxyz/aethersx2/android/j;->t:Landroidx/constraintlayout/widget/ConstraintLayout;

    const v1, 0x7f090197

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    new-instance v1, Le3/n;

    invoke-direct {v1, p0}, Le3/n;-><init>(Lxyz/aethersx2/android/j;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 5
    iget-object v0, p0, Lxyz/aethersx2/android/j;->t:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 6
    :cond_2e
    iput p1, p0, Lxyz/aethersx2/android/j;->n:I

    return-void
.end method

.method public final r()V
    .registers 5

    .line 1
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "TouchscreenController/Opacity"

    const/16 v2, 0x4b

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lxyz/aethersx2/android/j;->u:I

    int-to-float v0, v0

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v0, v1

    const/4 v1, 0x0

    cmpg-float v2, v0, v1

    const/high16 v3, 0x3f800000    # 1.0f

    if-gez v2, :cond_1f

    move v0, v1

    goto :goto_24

    :cond_1f
    cmpl-float v1, v0, v3

    if-lez v1, :cond_24

    move v0, v3

    .line 2
    :cond_24
    :goto_24
    invoke-virtual {p0, v0}, Landroid/widget/FrameLayout;->setAlpha(F)V

    return-void
.end method

.method public s()V
    .registers 4

    .line 1
    invoke-direct {p0}, Lxyz/aethersx2/android/j;->getOrientationString()Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/j;->m:Ljava/lang/String;

    if-eqz v1, :cond_f

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_f

    return-void

    .line 3
    :cond_f
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "New orientation: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "TouchscreenController"

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    iput-object v0, p0, Lxyz/aethersx2/android/j;->m:Ljava/lang/String;

    .line 5
    invoke-virtual {p0}, Lxyz/aethersx2/android/j;->n()V

    .line 6
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->requestLayout()V

    return-void
.end method

.method public final t(Landroid/view/MotionEvent;)Z
    .registers 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasEmulationThread()Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_c

    return v3

    .line 2
    :cond_c
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 3
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v4

    .line 4
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v5

    const/4 v6, 0x6

    if-ne v4, v6, :cond_21

    .line 5
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v4

    goto :goto_22

    :cond_21
    const/4 v4, -0x1

    .line 6
    :goto_22
    iget-object v6, v0, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_28
    :goto_28
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v7, :cond_a4

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    .line 7
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    move-result v10

    if-eqz v10, :cond_3d

    goto :goto_28

    .line 8
    :cond_3d
    invoke-virtual {v7, v2}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    move v10, v3

    :goto_41
    if-ge v10, v5, :cond_95

    if-ne v10, v4, :cond_46

    goto :goto_92

    .line 9
    :cond_46
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getX(I)F

    move-result v11

    float-to-int v11, v11

    .line 10
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getY(I)F

    move-result v12

    float-to-int v12, v12

    .line 11
    invoke-virtual {v2, v11, v12}, Landroid/graphics/Rect;->contains(II)Z

    move-result v11

    if-eqz v11, :cond_92

    .line 12
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v11

    .line 13
    invoke-virtual {v0, v11}, Lxyz/aethersx2/android/j;->j(I)Z

    move-result v12

    if-eqz v12, :cond_61

    goto :goto_92

    .line 14
    :cond_61
    invoke-virtual {v7, v9}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setPressed(Z)V

    .line 15
    iget-object v10, v0, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v10, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_96

    iget-object v10, v0, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-interface {v10, v7}, Ljava/util/Map;->containsValue(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_96

    .line 16
    invoke-virtual {v7}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getIsGlidable()Z

    move-result v10

    if-eqz v10, :cond_88

    .line 17
    iget-object v8, v0, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v8, v10, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_96

    .line 18
    :cond_88
    iget-object v10, v0, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-interface {v10, v11, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_96

    :cond_92
    :goto_92
    add-int/lit8 v10, v10, 0x1

    goto :goto_41

    :cond_95
    move v9, v3

    :cond_96
    :goto_96
    if-nez v9, :cond_28

    .line 19
    iget-object v8, v0, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-interface {v8, v7}, Ljava/util/Map;->containsValue(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_28

    .line 20
    invoke-virtual {v7, v9}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setPressed(Z)V

    goto :goto_28

    .line 21
    :cond_a4
    iget-object v6, v0, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_aa
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1e2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    .line 22
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    move-result v10

    if-eqz v10, :cond_bd

    goto :goto_aa

    .line 23
    :cond_bd
    invoke-virtual {v7, v2}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    move v10, v3

    :goto_c1
    if-ge v10, v5, :cond_1d2

    if-ne v10, v4, :cond_ca

    :cond_c5
    :goto_c5
    move/from16 v16, v4

    move-object v9, v8

    goto/16 :goto_1c9

    .line 24
    :cond_ca
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v11

    .line 25
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getX(I)F

    move-result v12

    float-to-int v12, v12

    .line 26
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getY(I)F

    move-result v13

    float-to-int v13, v13

    .line 27
    invoke-virtual {v7}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getPointerId()I

    move-result v14

    if-eq v14, v11, :cond_e5

    invoke-virtual {v0, v11}, Lxyz/aethersx2/android/j;->j(I)Z

    move-result v14

    if-eqz v14, :cond_e5

    goto :goto_c5

    .line 28
    :cond_e5
    invoke-virtual {v2, v12, v13}, Landroid/graphics/Rect;->contains(II)Z

    move-result v14

    if-eqz v14, :cond_ef

    .line 29
    iget-boolean v14, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->f:Z

    if-eqz v14, :cond_f9

    .line 30
    :cond_ef
    iget-boolean v14, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->f:Z

    if-eqz v14, :cond_c5

    .line 31
    invoke-virtual {v7}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getPointerId()I

    move-result v14

    if-ne v14, v11, :cond_c5

    .line 32
    :cond_f9
    iget v10, v2, Landroid/graphics/Rect;->left:I

    sub-int/2addr v12, v10

    int-to-float v10, v12

    iget v12, v2, Landroid/graphics/Rect;->top:I

    sub-int/2addr v13, v12

    int-to-float v12, v13

    .line 33
    invoke-virtual {v7}, Landroid/view/View;->getScaleX()F

    move-result v13

    div-float/2addr v10, v13

    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v13

    div-int/lit8 v13, v13, 0x2

    int-to-float v13, v13

    sub-float/2addr v10, v13

    .line 34
    invoke-virtual {v7}, Landroid/view/View;->getScaleY()F

    move-result v13

    div-float/2addr v12, v13

    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    move-result v13

    div-int/lit8 v13, v13, 0x2

    int-to-float v13, v13

    sub-float/2addr v12, v13

    .line 35
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    move-result v13

    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    move-result v14

    invoke-static {v13, v14}, Ljava/lang/Math;->max(FF)F

    move-result v13

    float-to-double v14, v12

    move/from16 v16, v4

    float-to-double v3, v10

    .line 36
    invoke-static {v14, v15, v3, v4}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v3

    double-to-float v3, v3

    .line 37
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {v7}, Landroid/view/View;->getPaddingLeft()I

    move-result v10

    sub-int/2addr v4, v10

    invoke-virtual {v7}, Landroid/view/View;->getPaddingRight()I

    move-result v10

    sub-int/2addr v4, v10

    div-int/lit8 v4, v4, 0x2

    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    move-result v10

    invoke-virtual {v7}, Landroid/view/View;->getPaddingTop()I

    move-result v14

    sub-int/2addr v10, v14

    invoke-virtual {v7}, Landroid/view/View;->getPaddingBottom()I

    move-result v14

    sub-int/2addr v10, v14

    div-int/lit8 v10, v10, 0x2

    invoke-static {v4, v10}, Ljava/lang/Math;->min(II)I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v13, v4

    const/high16 v10, 0x3f800000    # 1.0f

    .line 38
    invoke-static {v13, v10}, Ljava/lang/Math;->min(FF)F

    move-result v13

    float-to-double v14, v3

    .line 39
    invoke-static {v14, v15}, Ljava/lang/Math;->cos(D)D

    move-result-wide v8

    double-to-float v8, v8

    mul-float/2addr v8, v13

    .line 40
    invoke-static {v14, v15}, Ljava/lang/Math;->sin(D)D

    move-result-wide v14

    double-to-float v9, v14

    mul-float/2addr v9, v13

    mul-float v13, v8, v4

    float-to-int v13, v13

    .line 41
    iput v13, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->j:I

    mul-float/2addr v4, v9

    float-to-int v4, v4

    .line 42
    iput v4, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->k:I

    .line 43
    iget v4, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->g:I

    if-ne v11, v4, :cond_189

    iget-boolean v4, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->f:Z

    if-eqz v4, :cond_189

    iget v4, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    cmpl-float v4, v8, v4

    if-nez v4, :cond_189

    iget v4, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    cmpl-float v4, v9, v4

    if-eqz v4, :cond_187

    goto :goto_189

    :cond_187
    const/4 v4, 0x0

    goto :goto_18a

    :cond_189
    :goto_189
    const/4 v4, 0x1

    .line 44
    :goto_18a
    iput v11, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->g:I

    const/4 v3, 0x1

    .line 45
    iput-boolean v3, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->f:Z

    const v13, 0x3f99999a    # 1.2f

    mul-float/2addr v8, v13

    .line 46
    iput v8, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    const/high16 v14, -0x40800000    # -1.0f

    cmpg-float v15, v8, v14

    if-gez v15, :cond_19d

    move v8, v14

    goto :goto_1a2

    :cond_19d
    cmpl-float v15, v8, v10

    if-lez v15, :cond_1a2

    move v8, v10

    .line 47
    :cond_1a2
    :goto_1a2
    iput v8, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->h:F

    mul-float/2addr v9, v13

    .line 48
    iput v9, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    cmpg-float v8, v9, v14

    if-gez v8, :cond_1ad

    move v10, v14

    goto :goto_1b3

    :cond_1ad
    cmpl-float v8, v9, v10

    if-lez v8, :cond_1b2

    goto :goto_1b3

    :cond_1b2
    move v10, v9

    .line 49
    :goto_1b3
    iput v10, v7, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->i:F

    if-eqz v4, :cond_1bd

    .line 50
    invoke-virtual {v7}, Landroid/view/View;->invalidate()V

    .line 51
    invoke-virtual {v7}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->b()V

    .line 52
    :cond_1bd
    iget-object v4, v0, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/4 v9, 0x0

    invoke-interface {v4, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, 0x1

    goto :goto_1d6

    :goto_1c9
    add-int/lit8 v10, v10, 0x1

    move-object v8, v9

    move/from16 v4, v16

    const/4 v3, 0x0

    const/4 v9, 0x1

    goto/16 :goto_c1

    :cond_1d2
    move/from16 v16, v4

    move-object v9, v8

    const/4 v4, 0x0

    :goto_1d6
    if-nez v4, :cond_1db

    .line 53
    invoke-virtual {v7}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->a()V

    :cond_1db
    move-object v8, v9

    move/from16 v4, v16

    const/4 v3, 0x0

    const/4 v9, 0x1

    goto/16 :goto_aa

    :cond_1e2
    move/from16 v16, v4

    .line 54
    iget-object v4, v0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz v4, :cond_27a

    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    move-result v4

    if-nez v4, :cond_27a

    .line 55
    iget-object v4, v0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v4, v2}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    const/4 v4, 0x0

    const/4 v6, 0x0

    :goto_1f5
    if-ge v6, v5, :cond_273

    move/from16 v7, v16

    if-ne v6, v7, :cond_1fd

    goto/16 :goto_26e

    .line 56
    :cond_1fd
    invoke-virtual {v1, v6}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v8

    .line 57
    invoke-virtual {v1, v6}, Landroid/view/MotionEvent;->getX(I)F

    move-result v9

    float-to-int v9, v9

    .line 58
    invoke-virtual {v1, v6}, Landroid/view/MotionEvent;->getY(I)F

    move-result v10

    float-to-int v10, v10

    .line 59
    invoke-virtual {v2, v9, v10}, Landroid/graphics/Rect;->contains(II)Z

    move-result v11

    if-eqz v11, :cond_217

    iget-object v11, v0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    .line 60
    iget-boolean v11, v11, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    if-eqz v11, :cond_223

    .line 61
    :cond_217
    iget-object v11, v0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    .line 62
    iget-boolean v13, v11, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    if-eqz v13, :cond_26e

    .line 63
    invoke-virtual {v11}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getPointerId()I

    move-result v11

    if-ne v11, v8, :cond_26e

    .line 64
    :cond_223
    iget-object v11, v0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v11}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getPointerId()I

    move-result v11

    if-eq v11, v8, :cond_232

    invoke-virtual {v0, v8}, Lxyz/aethersx2/android/j;->j(I)Z

    move-result v11

    if-eqz v11, :cond_232

    goto :goto_26e

    .line 65
    :cond_232
    iget-object v4, v0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    iget v11, v2, Landroid/graphics/Rect;->left:I

    sub-int/2addr v9, v11

    iget v11, v2, Landroid/graphics/Rect;->top:I

    sub-int/2addr v10, v11

    int-to-float v9, v9

    .line 66
    invoke-virtual {v4}, Landroid/view/View;->getScaleX()F

    move-result v11

    div-float/2addr v9, v11

    float-to-int v9, v9

    int-to-float v10, v10

    .line 67
    invoke-virtual {v4}, Landroid/view/View;->getScaleY()F

    move-result v11

    div-float/2addr v10, v11

    float-to-int v10, v10

    .line 68
    iget v11, v4, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->h:I

    if-ne v8, v11, :cond_25b

    iget-boolean v11, v4, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    if-eqz v11, :cond_25b

    iget v11, v4, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->i:I

    if-ne v9, v11, :cond_25b

    iget v11, v4, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->j:I

    if-eq v10, v11, :cond_259

    goto :goto_25b

    :cond_259
    const/4 v11, 0x0

    goto :goto_25c

    :cond_25b
    :goto_25b
    const/4 v11, 0x1

    .line 69
    :goto_25c
    iput v8, v4, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->h:I

    .line 70
    iput v9, v4, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->i:I

    .line 71
    iput v10, v4, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->j:I

    const/4 v3, 0x1

    .line 72
    iput-boolean v3, v4, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->g:Z

    if-eqz v11, :cond_26d

    .line 73
    invoke-virtual {v4}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->c()V

    .line 74
    invoke-virtual {v4}, Landroid/view/View;->invalidate()V

    :cond_26d
    const/4 v4, 0x1

    :cond_26e
    :goto_26e
    add-int/lit8 v6, v6, 0x1

    move/from16 v16, v7

    goto :goto_1f5

    :cond_273
    if-nez v4, :cond_27a

    .line 75
    iget-object v1, v0, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->b()V

    :cond_27a
    const/4 v1, 0x1

    return v1
.end method

###### Class e3.h1 (e3.h1)
.class public final synthetic Le3/h1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnMultiChoiceClickListener;


# instance fields
.field public final synthetic a:Lxyz/aethersx2/android/j;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/j;)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/h1;->a:Lxyz/aethersx2/android/j;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;IZ)V
    .registers 8

    iget-object p1, p0, Le3/h1;->a:Lxyz/aethersx2/android/j;

    .line 1
    iget-object v0, p1, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x4

    if-ge p2, v0, :cond_23

    .line 2
    iget-object v0, p1, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    if-eqz p3, :cond_17

    goto :goto_18

    :cond_17
    move v1, v2

    .line 3
    :goto_18
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 4
    invoke-virtual {p2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, p3}, Lxyz/aethersx2/android/j;->o(Ljava/lang/String;Z)V

    goto :goto_65

    .line 5
    :cond_23
    iget-object v0, p1, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    sub-int v0, p2, v0

    iget-object v3, p1, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v0, v3, :cond_51

    .line 6
    iget-object v0, p1, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    iget-object v3, p1, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    sub-int/2addr p2, v3

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    if-eqz p3, :cond_45

    goto :goto_46

    :cond_45
    move v1, v2

    .line 7
    :goto_46
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    invoke-virtual {p2}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, p3}, Lxyz/aethersx2/android/j;->o(Ljava/lang/String;Z)V

    goto :goto_65

    .line 9
    :cond_51
    iget-object p2, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz p2, :cond_65

    if-eqz p3, :cond_58

    goto :goto_59

    :cond_58
    move v1, v2

    .line 10
    :goto_59
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    iget-object p2, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {p2}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, p3}, Lxyz/aethersx2/android/j;->o(Ljava/lang/String;Z)V

    :cond_65
    :goto_65
    return-void
.end method

###### Class e3.i1 (e3.i1)
.class public final synthetic Le3/i1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic d:Lxyz/aethersx2/android/j;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/j;)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/i1;->d:Lxyz/aethersx2/android/j;

    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .registers 10

    iget-object p1, p0, Le3/i1;->d:Lxyz/aethersx2/android/j;

    .line 1
    iget v0, p1, Lxyz/aethersx2/android/j;->n:I

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v0, v2, :cond_1c4

    .line 2
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    if-eqz v0, :cond_110

    if-eq v0, v2, :cond_cc

    if-eq v0, v1, :cond_15

    goto/16 :goto_1e0

    .line 3
    :cond_15
    iget-object v0, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    if-nez v0, :cond_1b

    goto/16 :goto_23c

    .line 4
    :cond_1b
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->p(F)F

    move-result v0

    .line 5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p2

    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/j;->p(F)F

    move-result p2

    .line 6
    iget v3, p1, Lxyz/aethersx2/android/j;->n:I

    if-ne v3, v1, :cond_54

    .line 7
    iget v1, p1, Lxyz/aethersx2/android/j;->q:F

    sub-float v1, v0, v1

    .line 8
    iget v3, p1, Lxyz/aethersx2/android/j;->r:F

    sub-float v3, p2, v3

    .line 9
    iput v0, p1, Lxyz/aethersx2/android/j;->q:F

    .line 10
    iput p2, p1, Lxyz/aethersx2/android/j;->r:F

    .line 11
    iget-object p2, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getX()F

    move-result p2

    add-float/2addr p2, v1

    .line 12
    iget-object v0, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getY()F

    move-result v0

    add-float/2addr v0, v3

    .line 13
    iget-object v1, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {v1, p2}, Landroid/view/View;->setX(F)V

    .line 14
    iget-object p2, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {p2, v0}, Landroid/view/View;->setY(F)V

    goto :goto_c0

    .line 15
    :cond_54
    iget v1, p1, Lxyz/aethersx2/android/j;->q:F

    iget-object v3, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getX()F

    move-result v3

    sub-float/2addr v1, v3

    .line 16
    iget v3, p1, Lxyz/aethersx2/android/j;->r:F

    iget-object v4, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getY()F

    move-result v4

    sub-float/2addr v3, v4

    .line 17
    iget-object v4, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getX()F

    move-result v4

    sub-float/2addr v0, v4

    .line 18
    iget-object v4, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getY()F

    move-result v4

    sub-float/2addr p2, v4

    .line 19
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    move-result v1

    .line 20
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    move-result p2

    const/high16 v0, 0x42480000    # 50.0f

    .line 21
    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    invoke-static {v2, v0, v3}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v0

    sub-float/2addr p2, v1

    div-float/2addr p2, v0

    const v0, 0x3dcccccd    # 0.1f

    div-float/2addr p2, v0

    .line 22
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    int-to-float p2, p2

    mul-float/2addr p2, v0

    .line 23
    iget v0, p1, Lxyz/aethersx2/android/j;->s:F

    mul-float/2addr p2, v0

    add-float/2addr p2, v0

    const/high16 v0, 0x41200000    # 10.0f

    invoke-static {p2, v0}, Ljava/lang/Math;->min(FF)F

    move-result p2

    const/high16 v0, 0x3e800000    # 0.25f

    invoke-static {p2, v0}, Ljava/lang/Math;->max(FF)F

    move-result p2

    .line 24
    iget-object v0, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {v0, p2}, Landroid/view/View;->setScaleX(F)V

    .line 25
    iget-object v0, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {v0, p2}, Landroid/view/View;->setScaleY(F)V

    .line 26
    :goto_c0
    iget-object p2, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    .line 27
    iget-object p1, p1, Lxyz/aethersx2/android/j;->h:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    goto/16 :goto_23c

    .line 28
    :cond_cc
    iget-object p2, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    if-eqz p2, :cond_23c

    .line 29
    iget-object v0, p1, Lxyz/aethersx2/android/j;->p:Ljava/lang/String;

    .line 30
    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 31
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 32
    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    move-result v4

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 33
    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    move-result v4

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 34
    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Landroid/view/View;->getScaleX()F

    move-result p2

    invoke-interface {v1, v0, p2}, Landroid/content/SharedPreferences$Editor;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 35
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    const/4 p2, 0x0

    .line 36
    iput-object p2, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    .line 37
    iput-object p2, p1, Lxyz/aethersx2/android/j;->p:Ljava/lang/String;

    const/4 p2, 0x0

    .line 38
    iput p2, p1, Lxyz/aethersx2/android/j;->q:F

    .line 39
    iput p2, p1, Lxyz/aethersx2/android/j;->r:F

    .line 40
    iput p2, p1, Lxyz/aethersx2/android/j;->s:F

    goto/16 :goto_23c

    .line 41
    :cond_110
    iget-object v0, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    if-eqz v0, :cond_116

    goto/16 :goto_23c

    .line 42
    :cond_116
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 43
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    .line 44
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p2

    .line 45
    iget-object v3, p1, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_129
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_15c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    .line 46
    invoke-virtual {v4, v0}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    float-to-int v5, v1

    float-to-int v6, p2

    .line 47
    invoke-virtual {v0, v5, v6}, Landroid/graphics/Rect;->contains(II)Z

    move-result v5

    if-eqz v5, :cond_129

    .line 48
    iput-object v4, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    .line 49
    invoke-virtual {v4}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lxyz/aethersx2/android/j;->p:Ljava/lang/String;

    .line 50
    invoke-virtual {p1, v1}, Lxyz/aethersx2/android/j;->p(F)F

    move-result v0

    iput v0, p1, Lxyz/aethersx2/android/j;->q:F

    .line 51
    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/j;->p(F)F

    move-result p2

    iput p2, p1, Lxyz/aethersx2/android/j;->r:F

    .line 52
    invoke-virtual {v4}, Landroid/view/View;->getScaleX()F

    move-result p2

    iput p2, p1, Lxyz/aethersx2/android/j;->s:F

    goto/16 :goto_23c

    .line 53
    :cond_15c
    iget-object v3, p1, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_162
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_195

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    .line 54
    invoke-virtual {v4, v0}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    float-to-int v5, v1

    float-to-int v6, p2

    .line 55
    invoke-virtual {v0, v5, v6}, Landroid/graphics/Rect;->contains(II)Z

    move-result v5

    if-eqz v5, :cond_162

    .line 56
    iput-object v4, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    .line 57
    invoke-virtual {v4}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lxyz/aethersx2/android/j;->p:Ljava/lang/String;

    .line 58
    invoke-virtual {p1, v1}, Lxyz/aethersx2/android/j;->p(F)F

    move-result v0

    iput v0, p1, Lxyz/aethersx2/android/j;->q:F

    .line 59
    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/j;->p(F)F

    move-result p2

    iput p2, p1, Lxyz/aethersx2/android/j;->r:F

    .line 60
    invoke-virtual {v4}, Landroid/view/View;->getScaleX()F

    move-result p2

    iput p2, p1, Lxyz/aethersx2/android/j;->s:F

    goto/16 :goto_23c

    .line 61
    :cond_195
    iget-object v3, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz v3, :cond_23c

    .line 62
    invoke-virtual {v3, v0}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    float-to-int v3, v1

    float-to-int v4, p2

    .line 63
    invoke-virtual {v0, v3, v4}, Landroid/graphics/Rect;->contains(II)Z

    move-result v0

    if-eqz v0, :cond_23c

    .line 64
    iget-object v0, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    iput-object v0, p1, Lxyz/aethersx2/android/j;->o:Landroid/view/View;

    .line 65
    invoke-virtual {v0}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lxyz/aethersx2/android/j;->p:Ljava/lang/String;

    .line 66
    invoke-virtual {p1, v1}, Lxyz/aethersx2/android/j;->p(F)F

    move-result v0

    iput v0, p1, Lxyz/aethersx2/android/j;->q:F

    .line 67
    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/j;->p(F)F

    move-result p2

    iput p2, p1, Lxyz/aethersx2/android/j;->r:F

    .line 68
    iget-object p2, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {p2}, Landroid/view/View;->getScaleX()F

    move-result p2

    iput p2, p1, Lxyz/aethersx2/android/j;->s:F

    goto/16 :goto_23c

    .line 69
    :cond_1c4
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    if-eqz v0, :cond_21b

    if-eq v0, v2, :cond_1da

    if-eq v0, v1, :cond_1d5

    const/4 v1, 0x5

    if-eq v0, v1, :cond_21b

    const/4 v1, 0x6

    if-eq v0, v1, :cond_21b

    goto :goto_1e0

    .line 70
    :cond_1d5
    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/j;->t(Landroid/view/MotionEvent;)Z

    move-result v2

    goto :goto_23c

    .line 71
    :cond_1da
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasEmulationThread()Z

    move-result p2

    if-nez p2, :cond_1e2

    :goto_1e0
    move v2, v3

    goto :goto_23c

    .line 72
    :cond_1e2
    iget-object p2, p1, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-interface {p2}, Ljava/util/Map;->clear()V

    .line 73
    iget-object p2, p1, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1ed
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1fd

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    .line 74
    invoke-virtual {v0, v3}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->setPressed(Z)V

    goto :goto_1ed

    .line 75
    :cond_1fd
    iget-object p2, p1, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_203
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_213

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    .line 76
    invoke-virtual {v0}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->a()V

    goto :goto_203

    .line 77
    :cond_213
    iget-object p1, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz p1, :cond_23c

    .line 78
    invoke-virtual {p1}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->b()V

    goto :goto_23c

    .line 79
    :cond_21b
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {p2, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v0

    .line 80
    iget-object v1, p1, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_238

    .line 81
    iget-object v1, p1, Lxyz/aethersx2/android/j;->v:Ljava/util/Map;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    :cond_238
    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/j;->t(Landroid/view/MotionEvent;)Z

    move-result v2

    :cond_23c
    :goto_23c
    return v2
.end method
