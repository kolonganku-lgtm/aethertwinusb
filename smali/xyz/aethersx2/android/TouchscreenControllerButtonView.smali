###### Class xyz.aethersx2.android.TouchscreenControllerButtonView (xyz.aethersx2.android.TouchscreenControllerButtonView)
.class public final Lxyz/aethersx2/android/TouchscreenControllerButtonView;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;
    }
.end annotation


# static fields
.field public static final synthetic n:I


# instance fields
.field public d:Landroid/graphics/drawable/Drawable;

.field public e:Landroid/graphics/drawable/Drawable;

.field public f:Z

.field public g:Z

.field public h:I

.field public i:I

.field public j:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public k:Ljava/lang/String;

.field public l:Z

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 6

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    .line 3
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->g:Z

    const/4 v0, -0x1

    .line 4
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->h:I

    .line 5
    iput v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->i:I

    .line 6
    sget-object v0, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->d:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    iput-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->j:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->l:Z

    .line 8
    iput-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->m:Z

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Le3/c1;->d:[I

    invoke-virtual {v1, p2, v2, p1, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 10
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_2f

    .line 11
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->d:Landroid/graphics/drawable/Drawable;

    .line 12
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 13
    :cond_2f
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_3e

    .line 14
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->e:Landroid/graphics/drawable/Drawable;

    .line 15
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 16
    :cond_3e
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public getConfigName()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->k:Ljava/lang/String;

    return-object v0
.end method

.method public getDefaultVisibility()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->l:Z

    return v0
.end method

.method public getIsGlidable()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->m:Z

    return v0
.end method

.method public getPressedDrawable()Landroid/graphics/drawable/Drawable;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->e:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public getUnpressedDrawable()Landroid/graphics/drawable/Drawable;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->d:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public isPressed()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    return v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .registers 7

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    const/4 v1, 0x0

    add-int/2addr v0, v1

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    add-int/2addr v2, v1

    .line 4
    iget-boolean v3, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-eqz v3, :cond_28

    const/4 v1, 0x1

    const/high16 v3, 0x41200000    # 10.0f

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v4

    .line 6
    invoke-static {v1, v3, v4}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v1

    float-to-int v1, v1

    rsub-int/lit8 v3, v1, 0x0

    add-int/2addr v0, v1

    add-int/2addr v2, v1

    move v1, v3

    goto :goto_29

    :cond_28
    move v3, v1

    .line 7
    :goto_29
    iget-boolean v4, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-eqz v4, :cond_30

    iget-object v4, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->e:Landroid/graphics/drawable/Drawable;

    goto :goto_32

    :cond_30
    iget-object v4, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->d:Landroid/graphics/drawable/Drawable;

    :goto_32
    if-eqz v4, :cond_3a

    .line 8
    invoke-virtual {v4, v1, v3, v0, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 9
    invoke-virtual {v4, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_3a
    return-void
.end method

.method public setConfigName(Ljava/lang/String;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->k:Ljava/lang/String;

    return-void
.end method

.method public setDefaultVisibility(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->l:Z

    return-void
.end method

.method public setHapticFeedback(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->g:Z

    return-void
.end method

.method public setHotkey(Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->j:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    return-void
.end method

.method public setIsGlidable(Z)V
    .registers 2

    .line 1
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->m:Z

    return-void
.end method

.method public setPressed(Z)V
    .registers 6

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-ne p1, v0, :cond_5

    return-void

    .line 2
    :cond_5
    iput-boolean p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    iget v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->i:I

    if-ltz v0, :cond_1b

    .line 5
    iget v1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->h:I

    iget-boolean v2, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-eqz v2, :cond_17

    const/high16 v2, 0x3f800000    # 1.0f

    goto :goto_18

    :cond_17
    const/4 v2, 0x0

    :goto_18
    invoke-static {v1, v0, v2}, Lxyz/aethersx2/android/NativeLibrary;->setPadValue(IIF)V

    .line 6
    :cond_1b
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getEmulationActivity()Lxyz/aethersx2/android/EmulationActivity;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_23

    goto :goto_75

    .line 7
    :cond_23
    iget-object v2, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->j:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/4 v3, 0x0

    packed-switch v2, :pswitch_data_82

    goto :goto_75

    .line 8
    :pswitch_2e
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-nez v0, :cond_75

    .line 9
    invoke-static {v3}, Lxyz/aethersx2/android/NativeLibrary;->saveStateSlot(I)V

    goto :goto_75

    .line 10
    :pswitch_36
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-nez v0, :cond_75

    .line 11
    invoke-static {v3}, Lxyz/aethersx2/android/NativeLibrary;->loadStateSlot(I)V

    goto :goto_75

    .line 12
    :pswitch_3e
    iget-boolean v2, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-nez v2, :cond_75

    .line 13
    invoke-virtual {v0}, Lxyz/aethersx2/android/EmulationActivity;->A()V

    goto :goto_75

    .line 14
    :pswitch_46
    iget-boolean v2, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-nez v2, :cond_75

    .line 15
    new-instance v2, Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/app/Activity;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v3, Le3/d0;

    invoke-direct {v3, v0, v1}, Le3/d0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_75

    .line 16
    :pswitch_5c
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-nez v0, :cond_75

    const/4 v0, 0x3

    .line 17
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->toggleLimiterMode(I)V

    goto :goto_75

    .line 18
    :pswitch_65
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-nez v0, :cond_75

    const/4 v0, 0x2

    .line 19
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->toggleLimiterMode(I)V

    goto :goto_75

    .line 20
    :pswitch_6e
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->f:Z

    if-nez v0, :cond_75

    .line 21
    invoke-static {v1}, Lxyz/aethersx2/android/NativeLibrary;->toggleLimiterMode(I)V

    .line 22
    :cond_75
    :goto_75
    iget-boolean v0, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->g:Z

    if-eqz v0, :cond_81

    if-eqz p1, :cond_7c

    goto :goto_7e

    :cond_7c
    const/16 v1, 0x8

    .line 23
    :goto_7e
    invoke-virtual {p0, v1}, Landroid/view/View;->performHapticFeedback(I)Z

    :cond_81
    return-void

    :pswitch_data_82
    .packed-switch 0x1
        :pswitch_6e
        :pswitch_65
        :pswitch_5c
        :pswitch_46
        :pswitch_3e
        :pswitch_36
        :pswitch_2e
    .end packed-switch
.end method

.method public setPressedDrawable(Landroid/graphics/drawable/Drawable;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->e:Landroid/graphics/drawable/Drawable;

    return-void
.end method

.method public setUnpressedDrawable(Landroid/graphics/drawable/Drawable;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->d:Landroid/graphics/drawable/Drawable;

    return-void
.end method

###### Class xyz.aethersx2.android.TouchscreenControllerButtonView.a (xyz.aethersx2.android.TouchscreenControllerButtonView$a)
.class public final enum Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/TouchscreenControllerButtonView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum d:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public static final enum e:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public static final enum f:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public static final enum g:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public static final enum h:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public static final enum i:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public static final enum j:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public static final enum k:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

.field public static final synthetic l:[Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;


# direct methods
.method public static constructor <clinit>()V
    .registers 16

    .line 1
    new-instance v0, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->d:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    .line 2
    new-instance v1, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v3, "TOGGLE_TURBO"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->e:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    .line 3
    new-instance v3, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v5, "TOGGLE_SLOWMO"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->f:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    .line 4
    new-instance v5, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v7, "TOGGLE_SPEED_LIMIT"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->g:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    .line 5
    new-instance v7, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v9, "ANALOG_TOGGLE"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;-><init>(Ljava/lang/String;I)V

    sput-object v7, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->h:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    .line 6
    new-instance v9, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v11, "OPEN_PAUSE_MENU"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12}, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;-><init>(Ljava/lang/String;I)V

    sput-object v9, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->i:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    .line 7
    new-instance v11, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v13, "QUICK_LOAD"

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14}, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;-><init>(Ljava/lang/String;I)V

    sput-object v11, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->j:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    .line 8
    new-instance v13, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const-string v15, "QUICK_SAVE"

    const/4 v14, 0x7

    invoke-direct {v13, v15, v14}, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;-><init>(Ljava/lang/String;I)V

    sput-object v13, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->k:Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    const/16 v15, 0x8

    new-array v15, v15, [Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    aput-object v0, v15, v2

    aput-object v1, v15, v4

    aput-object v3, v15, v6

    aput-object v5, v15, v8

    aput-object v7, v15, v10

    aput-object v9, v15, v12

    const/4 v0, 0x6

    aput-object v11, v15, v0

    aput-object v13, v15, v14

    .line 9
    sput-object v15, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->l:[Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;
    .registers 2

    .line 1
    const-class v0, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    return-object p0
.end method

.method public static values()[Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;
    .registers 1

    .line 1
    sget-object v0, Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->l:[Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    invoke-virtual {v0}, [Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lxyz/aethersx2/android/TouchscreenControllerButtonView$a;

    return-object v0
.end method
