###### Class xyz.aethersx2.android.EmulationActivity (xyz.aethersx2.android.EmulationActivity)
.class public Lxyz/aethersx2/android/EmulationActivity;
.super Le3/k;
.source "SourceFile"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;
.implements Landroid/hardware/SensorEventListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/EmulationActivity$b;,
        Lxyz/aethersx2/android/EmulationActivity$a;
    }
.end annotation


# static fields
.field public static final synthetic D:I


# instance fields
.field public A:Z

.field public B:Lxyz/aethersx2/android/j;

.field public C:Landroid/hardware/input/InputManager$InputDeviceListener;

.field public t:Landroid/content/SharedPreferences;

.field public u:Z

.field public v:Landroidx/fragment/app/i0;

.field public w:Lxyz/aethersx2/android/EmulationSurfaceView;

.field public x:Landroid/hardware/SensorManager;

.field public y:Landroid/view/Display;

.field public z:Lxyz/aethersx2/android/EmulationActivity$a;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Le3/k;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lxyz/aethersx2/android/EmulationActivity;->u:Z

    .line 3
    iput-boolean v0, p0, Lxyz/aethersx2/android/EmulationActivity;->A:Z

    return-void
.end method

.method public static u(Lxyz/aethersx2/android/EmulationActivity;Z)V
    .registers 8

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getGameInfo()Le3/l0;

    move-result-object v0

    if-eqz v0, :cond_65

    .line 3
    invoke-virtual {v0}, Le3/l0;->b()Z

    move-result v1

    if-nez v1, :cond_10

    goto :goto_65

    .line 4
    :cond_10
    invoke-virtual {v0}, Le3/l0;->b()Z

    move-result v1

    if-nez v1, :cond_18

    const/4 v0, 0x0

    goto :goto_20

    .line 5
    :cond_18
    iget-object v1, v0, Le3/l0;->b:Ljava/lang/String;

    iget v0, v0, Le3/l0;->e:I

    invoke-static {p0, v1, v0, p1}, Lxyz/aethersx2/android/h;->a(Landroid/content/Context;Ljava/lang/String;IZ)Ljava/util/List;

    move-result-object v0

    :goto_20
    if-eqz v0, :cond_57

    .line 6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_29

    goto :goto_57

    .line 7
    :cond_29
    new-instance v1, Landroidx/appcompat/app/d$a;

    invoke-direct {v1, p0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 8
    new-instance v2, Landroid/widget/ListView;

    invoke-direct {v2, p0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    .line 9
    new-instance v3, Lxyz/aethersx2/android/h$a;

    invoke-direct {v3, p0, v0}, Lxyz/aethersx2/android/h$a;-><init>(Landroid/content/Context;Ljava/util/List;)V

    invoke-virtual {v2, v3}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 10
    iget-object v3, v1, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v2, v3, Landroidx/appcompat/app/AlertController$b;->s:Landroid/view/View;

    const/4 v4, 0x0

    .line 11
    new-instance v5, Le3/b0;

    invoke-direct {v5, p0, v4}, Le3/b0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    .line 12
    iput-object v5, v3, Landroidx/appcompat/app/AlertController$b;->n:Landroid/content/DialogInterface$OnDismissListener;

    .line 13
    invoke-virtual {v1}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p0

    .line 14
    new-instance v1, Le3/c0;

    invoke-direct {v1, v0, p1, p0}, Le3/c0;-><init>(Ljava/util/List;ZLandroidx/appcompat/app/d;)V

    invoke-virtual {v2, v1}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 15
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    goto :goto_65

    :cond_57
    :goto_57
    const p1, 0x7f10012a

    const/4 v0, 0x1

    .line 16
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 17
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    :cond_65
    :goto_65
    return-void
.end method


# virtual methods
.method public A()V
    .registers 4

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->isVMPaused()Z

    move-result v0

    if-nez v0, :cond_a

    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->pauseVM(Z)V

    .line 3
    :cond_a
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->z:Lxyz/aethersx2/android/EmulationActivity$a;

    if-eqz v0, :cond_12

    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    .line 5
    :cond_12
    new-instance v0, Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-direct {v0, p0}, Lxyz/aethersx2/android/EmulationActivity$a;-><init>(Lxyz/aethersx2/android/EmulationActivity;)V

    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->z:Lxyz/aethersx2/android/EmulationActivity$a;

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object v1

    const-string v2, "MenuDialogFragment"

    invoke-virtual {v0, v1, v2}, Landroidx/fragment/app/l;->u0(Landroidx/fragment/app/b0;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->z:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {v0}, Lxyz/aethersx2/android/EmulationActivity$a;->y0()V

    return-void
.end method

.method public B()V
    .registers 11

    const-string v0, "TouchscreenController/PortIndex"

    const/4 v1, 0x0

    .line 1
    :try_start_3
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    invoke-interface {v2, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0
    :try_end_9
    .catch Ljava/lang/ClassCastException; {:try_start_3 .. :try_end_9} :catch_b

    :goto_9
    move v3, v0

    goto :goto_1b

    .line 2
    :catch_b
    :try_start_b
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v0, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_19} :catch_1a

    goto :goto_9

    :catch_1a
    move v3, v1

    .line 4
    :goto_1b
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v2, "TouchscreenController/View"

    const-string v4, "analog_stick"

    invoke-interface {v0, v2, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 5
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v5, "TouchscreenController/AutoHide"

    invoke-interface {v2, v5, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    .line 6
    iget-object v5, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v6, "TouchscreenController/TouchGliding"

    invoke-interface {v5, v6, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    .line 7
    iget-object v5, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v6, "TouchscreenController/HapticFeedback"

    invoke-interface {v5, v6, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v6

    add-int/lit8 v1, v3, 0x1

    .line 8
    invoke-static {v1}, Lxyz/aethersx2/android/b;->s0(I)Ljava/lang/String;

    move-result-object v1

    const-string v5, "DualShock2"

    invoke-virtual {p0, v1, v5}, Lxyz/aethersx2/android/EmulationActivity;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 9
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Controller type: "

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v8, "EmulationActivity"

    invoke-static {v8, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "View type: "

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v8, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    iget-boolean v5, p0, Lxyz/aethersx2/android/EmulationActivity;->A:Z

    const-string v8, "digital"

    if-eqz v5, :cond_88

    .line 12
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_81

    move-object v4, v8

    goto :goto_89

    .line 13
    :cond_81
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_88

    goto :goto_89

    :cond_88
    move-object v4, v0

    :goto_89
    const-string v0, "none"

    if-eqz v2, :cond_95

    .line 14
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->w:Lxyz/aethersx2/android/EmulationSurfaceView;

    .line 15
    iget-boolean v2, v2, Lxyz/aethersx2/android/EmulationSurfaceView;->g:Z

    if-eqz v2, :cond_95

    move-object v5, v0

    goto :goto_96

    :cond_95
    move-object v5, v4

    :goto_96
    const-string v2, "None"

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c0

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a5

    goto :goto_c0

    .line 17
    :cond_a5
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->B:Lxyz/aethersx2/android/j;

    if-nez v0, :cond_b9

    .line 18
    new-instance v0, Lxyz/aethersx2/android/j;

    invoke-direct {v0, p0}, Lxyz/aethersx2/android/j;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->B:Lxyz/aethersx2/android/j;

    .line 19
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->v:Landroidx/fragment/app/i0;

    iget-object v2, v2, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v2, Landroid/widget/FrameLayout;

    invoke-virtual {v2, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 20
    :cond_b9
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->B:Lxyz/aethersx2/android/j;

    move-object v4, v1

    invoke-virtual/range {v2 .. v7}, Lxyz/aethersx2/android/j;->i(ILjava/lang/String;Ljava/lang/String;ZZ)V

    goto :goto_d0

    .line 21
    :cond_c0
    :goto_c0
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->B:Lxyz/aethersx2/android/j;

    if-eqz v0, :cond_d0

    .line 22
    iget-object v1, p0, Lxyz/aethersx2/android/EmulationActivity;->v:Landroidx/fragment/app/i0;

    iget-object v1, v1, Landroidx/fragment/app/i0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->B:Lxyz/aethersx2/android/j;

    :cond_d0
    :goto_d0
    return-void
.end method

.method public final C()V
    .registers 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ge v0, v1, :cond_7

    return-void

    .line 2
    :cond_7
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v1, "UI/ExpandToCutout"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    iget v1, v1, Landroid/view/WindowManager$LayoutParams;->layoutInDisplayCutoutMode:I

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1e

    move v2, v3

    :cond_1e
    if-ne v0, v2, :cond_21

    return-void

    .line 4
    :cond_21
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    .line 5
    iput v0, v1, Landroid/view/WindowManager$LayoutParams;->layoutInDisplayCutoutMode:I

    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method

.method public final D()V
    .registers 3

    .line 1
    invoke-virtual {p0}, Le/e;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_12

    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->setDisplayAlignment(I)V

    goto :goto_15

    .line 3
    :cond_12
    invoke-static {v1}, Lxyz/aethersx2/android/NativeLibrary;->setDisplayAlignment(I)V

    .line 4
    :goto_15
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->B:Lxyz/aethersx2/android/j;

    if-eqz v0, :cond_1c

    .line 5
    invoke-virtual {v0}, Lxyz/aethersx2/android/j;->s()V

    :cond_1c
    return-void
.end method

.method public final E()V
    .registers 4

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v1, "UI/EmulationActivityOrientation"

    const-string v2, "unspecified"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "portrait"

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_18

    const/16 v0, 0xc

    .line 3
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    goto :goto_37

    :cond_18
    const-string v1, "landscape"

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_26

    const/16 v0, 0xb

    .line 5
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    goto :goto_37

    :cond_26
    const-string v1, "sensor"

    .line 6
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_33

    const/4 v0, 0x4

    .line 7
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    goto :goto_37

    :cond_33
    const/4 v0, -0x1

    .line 8
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    :goto_37
    return-void
.end method

.method public onAccuracyChanged(Landroid/hardware/Sensor;I)V
    .registers 3

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .registers 5

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasEmulationThread()Z

    move-result v0

    if-eqz v0, :cond_3f

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2e

    const/4 v0, 0x2

    if-eq p1, v0, :cond_27

    const/4 v0, 0x3

    if-eq p1, v0, :cond_10

    goto :goto_3f

    :cond_10
    if-eqz p3, :cond_26

    .line 2
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    if-nez p1, :cond_19

    goto :goto_26

    .line 3
    :cond_19
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->importPatches(Landroid/net/Uri;)Z

    move-result p1

    if-eqz p1, :cond_26

    .line 4
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->reloadPatches()V

    :cond_26
    :goto_26
    return-void

    :cond_27
    const/4 p1, -0x1

    if-ne p2, p1, :cond_2d

    .line 5
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->reloadPatches()V

    :cond_2d
    return-void

    :cond_2e
    if-eqz p3, :cond_3e

    .line 6
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    if-nez p1, :cond_37

    goto :goto_3e

    .line 7
    :cond_37
    invoke-virtual {p3}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->changeDisc(Ljava/lang/String;)V

    :cond_3e
    :goto_3e
    return-void

    .line 8
    :cond_3f
    :goto_3f
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/q;->onActivityResult(IILandroid/content/Intent;)V

    return-void
.end method

.method public onBackPressed()V
    .registers 1

    .line 1
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->A()V

    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .registers 3

    .line 1
    invoke-super {p0, p1}, Le/e;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    const/4 v0, 0x1

    if-ne p1, v0, :cond_d

    const/4 p1, 0x0

    .line 3
    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->setDisplayAlignment(I)V

    goto :goto_10

    .line 4
    :cond_d
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->setDisplayAlignment(I)V

    .line 5
    :goto_10
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity;->B:Lxyz/aethersx2/android/j;

    if-eqz p1, :cond_17

    .line 6
    invoke-virtual {p1}, Lxyz/aethersx2/android/j;->s()V

    :cond_17
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .registers 7

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/q;->onCreate(Landroid/os/Bundle;)V

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->initializeOnce(Landroid/content/Context;)Z

    .line 3
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->y:Landroid/view/Display;

    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0c001d

    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    .line 7
    move-object v1, v0

    check-cast v1, Landroid/widget/FrameLayout;

    const v3, 0x7f0900ff

    .line 8
    invoke-static {v0, v3}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Lxyz/aethersx2/android/EmulationSurfaceView;

    if-eqz v4, :cond_ce

    .line 9
    new-instance v0, Landroidx/fragment/app/i0;

    invoke-direct {v0, v1, v1, v4}, Landroidx/fragment/app/i0;-><init>(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Lxyz/aethersx2/android/EmulationSurfaceView;)V

    .line 10
    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->v:Landroidx/fragment/app/i0;

    .line 11
    check-cast v1, Landroid/widget/FrameLayout;

    .line 12
    invoke-virtual {p0, v1}, Le/e;->setContentView(Landroid/view/View;)V

    .line 13
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->v:Landroidx/fragment/app/i0;

    iget-object v0, v0, Landroidx/fragment/app/i0;->d:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/EmulationSurfaceView;

    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->w:Lxyz/aethersx2/android/EmulationSurfaceView;

    .line 14
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0, p0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 15
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->w:Lxyz/aethersx2/android/EmulationSurfaceView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/view/SurfaceView;->setFocusableInTouchMode(Z)V

    .line 16
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->w:Lxyz/aethersx2/android/EmulationSurfaceView;

    invoke-virtual {v0, v1}, Landroid/view/SurfaceView;->setFocusable(Z)V

    .line 17
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->w:Lxyz/aethersx2/android/EmulationSurfaceView;

    invoke-virtual {v0, v1}, Landroid/view/SurfaceView;->setFocusedByDefault(Z)V

    .line 18
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->w:Lxyz/aethersx2/android/EmulationSurfaceView;

    invoke-virtual {v0}, Landroid/view/SurfaceView;->requestFocus()Z

    .line 19
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->E()V

    .line 20
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->D()V

    .line 21
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->C()V

    .line 22
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->B()V

    .line 23
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->C:Landroid/hardware/input/InputManager$InputDeviceListener;

    if-eqz v0, :cond_76

    goto :goto_8c

    .line 24
    :cond_76
    new-instance v0, Le3/e0;

    invoke-direct {v0, p0}, Le3/e0;-><init>(Lxyz/aethersx2/android/EmulationActivity;)V

    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->C:Landroid/hardware/input/InputManager$InputDeviceListener;

    const-string v0, "input"

    .line 25
    invoke-virtual {p0, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/input/InputManager;

    if-eqz v0, :cond_8c

    .line 26
    iget-object v3, p0, Lxyz/aethersx2/android/EmulationActivity;->C:Landroid/hardware/input/InputManager$InputDeviceListener;

    invoke-virtual {v0, v3, p1}, Landroid/hardware/input/InputManager;->registerInputDeviceListener(Landroid/hardware/input/InputManager$InputDeviceListener;Landroid/os/Handler;)V

    .line 27
    :cond_8c
    :goto_8c
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v3, "AndroidInputSource/EnableAccelerometer"

    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_b9

    .line 28
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->x:Landroid/hardware/SensorManager;

    if-nez v2, :cond_b9

    if-eqz v2, :cond_9d

    goto :goto_c4

    :cond_9d
    const-string v0, "sensor"

    .line 29
    invoke-virtual {p0, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/SensorManager;

    if-eqz v0, :cond_c4

    .line 30
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->y:Landroid/view/Display;

    if-nez v2, :cond_ac

    goto :goto_c4

    .line 31
    :cond_ac
    invoke-virtual {v0, v1}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object v2

    if-nez v2, :cond_b3

    goto :goto_c4

    .line 32
    :cond_b3
    invoke-virtual {v0, p0, v2, v1, p1}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z

    .line 33
    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->x:Landroid/hardware/SensorManager;

    goto :goto_c4

    :cond_b9
    if-nez v0, :cond_c4

    .line 34
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->x:Landroid/hardware/SensorManager;

    if-eqz v0, :cond_c4

    .line 35
    invoke-virtual {v0, p0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    .line 36
    iput-object p1, p0, Lxyz/aethersx2/android/EmulationActivity;->x:Landroid/hardware/SensorManager;

    .line 37
    :cond_c4
    :goto_c4
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity;->w:Lxyz/aethersx2/android/EmulationSurfaceView;

    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->x()Z

    move-result v0

    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/EmulationSurfaceView;->f(Z)V

    return-void

    .line 38
    :cond_ce
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    .line 39
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Missing required view with ID: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public onDestroy()V
    .registers 4

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->stopEmulationThread()V

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->x:Landroid/hardware/SensorManager;

    const/4 v1, 0x0

    if-nez v0, :cond_9

    goto :goto_e

    .line 3
    :cond_9
    invoke-virtual {v0, p0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    .line 4
    iput-object v1, p0, Lxyz/aethersx2/android/EmulationActivity;->x:Landroid/hardware/SensorManager;

    .line 5
    :goto_e
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->C:Landroid/hardware/input/InputManager$InputDeviceListener;

    if-nez v0, :cond_13

    goto :goto_24

    :cond_13
    const-string v0, "input"

    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/input/InputManager;

    if-eqz v0, :cond_22

    .line 7
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity;->C:Landroid/hardware/input/InputManager$InputDeviceListener;

    invoke-virtual {v0, v2}, Landroid/hardware/input/InputManager;->unregisterInputDeviceListener(Landroid/hardware/input/InputManager$InputDeviceListener;)V

    .line 8
    :cond_22
    iput-object v1, p0, Lxyz/aethersx2/android/EmulationActivity;->C:Landroid/hardware/input/InputManager$InputDeviceListener;

    .line 9
    :goto_24
    invoke-super {p0}, Le/e;->onDestroy()V

    return-void
.end method

.method public onPostCreate(Landroid/os/Bundle;)V
    .registers 2

    .line 1
    invoke-super {p0, p1}, Le/e;->onPostCreate(Landroid/os/Bundle;)V

    .line 2
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->v()V

    return-void
.end method

.method public onPostResume()V
    .registers 1

    .line 1
    invoke-super {p0}, Le/e;->onPostResume()V

    .line 2
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->v()V

    return-void
.end method

.method public onSensorChanged(Landroid/hardware/SensorEvent;)V
    .registers 10

    .line 1
    iget-object v0, p1, Landroid/hardware/SensorEvent;->sensor:Landroid/hardware/Sensor;

    invoke-virtual {v0}, Landroid/hardware/Sensor;->getType()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_a

    return-void

    .line 2
    :cond_a
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->y:Landroid/view/Display;

    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    move-result v0

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-eq v0, v1, :cond_30

    if-eq v0, v2, :cond_27

    const/4 v4, 0x3

    if-eq v0, v4, :cond_20

    .line 3
    iget-object v0, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v4, v0, v3

    .line 4
    aget v0, v0, v1

    goto :goto_37

    .line 5
    :cond_20
    iget-object v0, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v4, v0, v1

    .line 6
    aget v0, v0, v3

    goto :goto_2e

    .line 7
    :cond_27
    iget-object v0, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v4, v0, v3

    neg-float v4, v4

    .line 8
    aget v0, v0, v1

    :goto_2e
    neg-float v0, v0

    goto :goto_37

    .line 9
    :cond_30
    iget-object v0, p1, Landroid/hardware/SensorEvent;->values:[F

    aget v4, v0, v1

    neg-float v4, v4

    .line 10
    aget v0, v0, v3

    :goto_37
    neg-float v4, v4

    const v5, 0x411ce80a

    div-float/2addr v4, v5

    div-float/2addr v0, v5

    .line 11
    iget-object p1, p1, Landroid/hardware/SensorEvent;->values:[F

    aget p1, p1, v2

    div-float/2addr p1, v5

    .line 12
    iget-object v5, p0, Lxyz/aethersx2/android/EmulationActivity;->w:Lxyz/aethersx2/android/EmulationSurfaceView;

    .line 13
    iget v6, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->e:I

    if-gez v6, :cond_49

    goto :goto_7a

    .line 14
    :cond_49
    iget-object v7, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->f:[F

    aget v7, v7, v3

    cmpl-float v7, v7, v4

    if-eqz v7, :cond_58

    .line 15
    invoke-static {v6, v3, v4}, Lxyz/aethersx2/android/NativeLibrary;->handleControllerAxisEvent(IIF)V

    .line 16
    iget-object v6, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->f:[F

    aput v4, v6, v3

    .line 17
    :cond_58
    iget-object v3, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->f:[F

    aget v3, v3, v1

    cmpl-float v3, v3, v0

    if-eqz v3, :cond_69

    .line 18
    iget v3, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->e:I

    invoke-static {v3, v1, v0}, Lxyz/aethersx2/android/NativeLibrary;->handleControllerAxisEvent(IIF)V

    .line 19
    iget-object v0, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->f:[F

    aput v4, v0, v1

    .line 20
    :cond_69
    iget-object v0, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->f:[F

    aget v0, v0, v2

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_7a

    .line 21
    iget v0, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->e:I

    invoke-static {v0, v2, p1}, Lxyz/aethersx2/android/NativeLibrary;->handleControllerAxisEvent(IIF)V

    .line 22
    iget-object v0, v5, Lxyz/aethersx2/android/EmulationSurfaceView;->f:[F

    aput p1, v0, v2

    :cond_7a
    :goto_7a
    return-void
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .registers 5

    .line 1
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object p1

    invoke-static {p1, p3, p4}, Lxyz/aethersx2/android/NativeLibrary;->changeSurface(Landroid/view/Surface;II)V

    .line 2
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasEmulationThread()Z

    move-result p1

    const/4 p2, 0x0

    if-nez p1, :cond_26

    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    const-string p3, "bootPath"

    invoke-virtual {p1, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p3

    const-string p4, "saveStatePath"

    invoke-virtual {p3, p4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    .line 5
    invoke-static {p0, p1, p2, p3}, Lxyz/aethersx2/android/NativeLibrary;->startEmulationThread(Lxyz/aethersx2/android/EmulationActivity;Ljava/lang/String;ZLjava/lang/String;)V

    return-void

    .line 6
    :cond_26
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->D()V

    .line 7
    iget-boolean p1, p0, Lxyz/aethersx2/android/EmulationActivity;->u:Z

    if-eqz p1, :cond_3e

    .line 8
    iput-boolean p2, p0, Lxyz/aethersx2/android/EmulationActivity;->u:Z

    .line 9
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->applySettings()V

    .line 10
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->E()V

    .line 11
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->D()V

    .line 12
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->C()V

    .line 13
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->B()V

    :cond_3e
    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .registers 2

    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .registers 3

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasEmulationThread()Z

    move-result p1

    if-eqz p1, :cond_b

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0, v0}, Lxyz/aethersx2/android/NativeLibrary;->changeSurface(Landroid/view/Surface;II)V

    :cond_b
    return-void
.end method

.method public final v()V
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x1706

    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    return-void
.end method

.method public final w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    invoke-interface {v0, p1, p2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public x()Z
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity;->x:Landroid/hardware/SensorManager;

    if-eqz v0, :cond_6

    const/4 v0, 0x1

    goto :goto_7

    :cond_6
    const/4 v0, 0x0

    :goto_7
    return v0
.end method

.method public final y()V
    .registers 2

    .line 1
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity;->v()V

    .line 2
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->isVMPaused()Z

    move-result v0

    if-eqz v0, :cond_d

    const/4 v0, 0x0

    .line 3
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->pauseVM(Z)V

    :cond_d
    return-void
.end method

.method public final z()V
    .registers 6

    .line 1
    new-instance v0, Landroidx/appcompat/app/d$a;

    invoke-direct {v0, p0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v2, "EmuCore/EnableCheats"

    const/4 v3, 0x0

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 3
    invoke-virtual {p0}, Le/e;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f03000a

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v2

    if-eqz v1, :cond_1f

    const v3, 0x7f100113

    goto :goto_22

    :cond_1f
    const v3, 0x7f100114

    .line 4
    :goto_22
    invoke-virtual {p0, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x3

    aput-object v3, v2, v4

    .line 5
    new-instance v3, Le3/z;

    invoke-direct {v3, p0, v1}, Le3/z;-><init>(Lxyz/aethersx2/android/EmulationActivity;Z)V

    .line 6
    iget-object v1, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v2, v1, Landroidx/appcompat/app/AlertController$b;->p:[Ljava/lang/CharSequence;

    .line 7
    iput-object v3, v1, Landroidx/appcompat/app/AlertController$b;->r:Landroid/content/DialogInterface$OnClickListener;

    .line 8
    new-instance v2, Le3/y;

    invoke-direct {v2, p0}, Le3/y;-><init>(Lxyz/aethersx2/android/EmulationActivity;)V

    .line 9
    iput-object v2, v1, Landroidx/appcompat/app/AlertController$b;->m:Landroid/content/DialogInterface$OnCancelListener;

    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method

###### Class xyz.aethersx2.android.EmulationActivity.a (xyz.aethersx2.android.EmulationActivity$a)
.class public Lxyz/aethersx2/android/EmulationActivity$a;
.super Landroidx/fragment/app/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/EmulationActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public n0:Lxyz/aethersx2/android/EmulationActivity;

.field public o0:Lf3/a;

.field public p0:Z

.field public q0:Z

.field public r0:Le3/l0;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/EmulationActivity;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/l;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->p0:Z

    .line 3
    iput-boolean v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->q0:Z

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->r0:Le3/l0;

    .line 5
    iput-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    return-void
.end method


# virtual methods
.method public N(Landroid/os/Bundle;)V
    .registers 5

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/l;->N(Landroid/os/Bundle;)V

    const/4 p1, 0x2

    .line 2
    invoke-static {p1}, Landroidx/fragment/app/b0;->N(I)Z

    move-result v0

    const v1, 0x7f1100ec

    if-eqz v0, :cond_33

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Setting style and theme for DialogFragment "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " to "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "FragmentManager"

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    :cond_33
    iput p1, p0, Landroidx/fragment/app/l;->b0:I

    const p1, 0x1030059

    .line 5
    iput p1, p0, Landroidx/fragment/app/l;->c0:I

    .line 6
    iput v1, p0, Landroidx/fragment/app/l;->c0:I

    return-void
.end method

.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 16

    const p2, 0x7f0c0036

    const/4 p3, 0x0

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const p2, 0x7f090077

    .line 2
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v2, p3

    check-cast v2, Landroid/widget/LinearLayout;

    if-eqz v2, :cond_8d

    const p2, 0x7f09008f

    .line 3
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v3, p3

    check-cast v3, Landroid/widget/ImageButton;

    if-eqz v3, :cond_8d

    const p2, 0x7f090098

    .line 4
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v4, p3

    check-cast v4, Landroid/widget/FrameLayout;

    if-eqz v4, :cond_8d

    const p2, 0x7f0900b6

    .line 5
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v5, p3

    check-cast v5, Landroid/widget/ImageButton;

    if-eqz v5, :cond_8d

    const p2, 0x7f0900ba

    .line 6
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v6, p3

    check-cast v6, Landroid/widget/ImageView;

    if-eqz v6, :cond_8d

    const p2, 0x7f090111

    .line 7
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v7, p3

    check-cast v7, Landroid/widget/ImageButton;

    if-eqz v7, :cond_8d

    const p2, 0x7f09015c

    .line 8
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v8, p3

    check-cast v8, Landroid/widget/ImageButton;

    if-eqz v8, :cond_8d

    const p2, 0x7f0901d7

    .line 9
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v9, p3

    check-cast v9, Landroid/widget/ImageButton;

    if-eqz v9, :cond_8d

    const p2, 0x7f090204

    .line 10
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v10, p3

    check-cast v10, Landroid/widget/TextView;

    if-eqz v10, :cond_8d

    const p2, 0x7f090230

    .line 11
    invoke-static {p1, p2}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object p3

    move-object v11, p3

    check-cast v11, Landroid/widget/TextView;

    if-eqz v11, :cond_8d

    .line 12
    new-instance p2, Lf3/a;

    check-cast p1, Landroid/widget/LinearLayout;

    move-object v0, p2

    move-object v1, p1

    invoke-direct/range {v0 .. v11}, Lf3/a;-><init>(Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/ImageButton;Landroid/widget/FrameLayout;Landroid/widget/ImageButton;Landroid/widget/ImageView;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Landroid/widget/TextView;Landroid/widget/TextView;)V

    .line 13
    iput-object p2, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    return-object p1

    .line 14
    :cond_8d
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    .line 15
    new-instance p2, Ljava/lang/NullPointerException;

    const-string p3, "Missing required view with ID: "

    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public X(Landroid/view/View;Landroid/os/Bundle;)V
    .registers 5

    const/4 p1, 0x1

    const/4 p2, 0x0

    .line 1
    invoke-virtual {p0, p1, p2}, Lxyz/aethersx2/android/EmulationActivity$a;->x0(IZ)V

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object v0, v0, Lf3/a;->d:Landroid/widget/ImageView;

    new-instance v1, Le3/f0;

    invoke-direct {v1, p0, p2}, Le3/f0;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 3
    iget-object p2, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object p2, p2, Lf3/a;->f:Landroid/widget/ImageButton;

    new-instance v0, Le3/f0;

    invoke-direct {v0, p0, p1}, Le3/f0;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V

    invoke-virtual {p2, v0}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object p1, p1, Lf3/a;->c:Landroid/widget/ImageButton;

    new-instance p2, Le3/f0;

    const/4 v0, 0x2

    invoke-direct {p2, p0, v0}, Le3/f0;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 5
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object p1, p1, Lf3/a;->g:Landroid/widget/ImageButton;

    new-instance p2, Le3/f0;

    const/4 v0, 0x3

    invoke-direct {p2, p0, v0}, Le3/f0;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 6
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object p1, p1, Lf3/a;->e:Landroid/widget/ImageButton;

    new-instance p2, Le3/f0;

    const/4 v0, 0x4

    invoke-direct {p2, p0, v0}, Le3/f0;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object p1, p1, Lf3/a;->b:Landroid/widget/ImageButton;

    new-instance p2, Le3/f0;

    const/4 v0, 0x5

    invoke-direct {p2, p0, v0}, Le3/f0;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 8
    invoke-virtual {p0}, Lxyz/aethersx2/android/EmulationActivity$a;->y0()V

    return-void
.end method

.method public onCancel(Landroid/content/DialogInterface;)V
    .registers 2

    const/4 p1, 0x1

    .line 1
    invoke-virtual {p0, p1}, Lxyz/aethersx2/android/EmulationActivity$a;->w0(Z)V

    return-void
.end method

.method public v0(Z)V
    .registers 3

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v0}, Landroidx/fragment/app/l;->r0(ZZ)V

    .line 2
    invoke-virtual {p0, p1}, Lxyz/aethersx2/android/EmulationActivity$a;->w0(Z)V

    return-void
.end method

.method public final w0(Z)V
    .registers 5

    .line 1
    iget-boolean v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->p0:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_2b

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    sget v2, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasEmulationThread()Z

    move-result v2

    if-nez v2, :cond_13

    goto :goto_2b

    .line 5
    :cond_13
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasValidRenderSurface()Z

    move-result v2

    if-eqz v2, :cond_29

    .line 6
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->applySettings()V

    .line 7
    invoke-virtual {v0}, Lxyz/aethersx2/android/EmulationActivity;->E()V

    .line 8
    invoke-virtual {v0}, Lxyz/aethersx2/android/EmulationActivity;->D()V

    .line 9
    invoke-virtual {v0}, Lxyz/aethersx2/android/EmulationActivity;->C()V

    .line 10
    invoke-virtual {v0}, Lxyz/aethersx2/android/EmulationActivity;->B()V

    goto :goto_2b

    .line 11
    :cond_29
    iput-boolean v1, v0, Lxyz/aethersx2/android/EmulationActivity;->u:Z

    .line 12
    :cond_2b
    :goto_2b
    iget-boolean v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->q0:Z

    if-eqz v0, :cond_48

    .line 13
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    sget v2, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 14
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasEmulationThread()Z

    move-result v2

    if-nez v2, :cond_3d

    goto :goto_48

    .line 16
    :cond_3d
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->reloadGameSettings()V

    .line 17
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->hasValidRenderSurface()Z

    move-result v2

    if-nez v2, :cond_48

    .line 18
    iput-boolean v1, v0, Lxyz/aethersx2/android/EmulationActivity;->u:Z

    :cond_48
    :goto_48
    if-eqz p1, :cond_52

    .line 19
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    sget v0, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 20
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    goto :goto_59

    .line 21
    :cond_52
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    sget v0, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 22
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->v()V

    .line 23
    :goto_59
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    const/4 v0, 0x0

    .line 24
    iput-object v0, p1, Lxyz/aethersx2/android/EmulationActivity;->z:Lxyz/aethersx2/android/EmulationActivity$a;

    return-void
.end method

.method public final x0(IZ)V
    .registers 8

    .line 1
    invoke-static {p1}, Lp/g;->a(I)I

    move-result p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p1, v1, :cond_3a

    const/4 v2, 0x2

    if-eq p1, v2, :cond_32

    const/4 v2, 0x3

    if-eq p1, v2, :cond_16

    .line 2
    new-instance p1, Lxyz/aethersx2/android/EmulationActivity$b;

    iget-object v1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    invoke-direct {p1, p0, v1}, Lxyz/aethersx2/android/EmulationActivity$b;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;Lxyz/aethersx2/android/EmulationActivity;)V

    goto :goto_56

    .line 3
    :cond_16
    new-instance p1, Lxyz/aethersx2/android/b;

    invoke-direct {p1}, Lxyz/aethersx2/android/b;-><init>()V

    .line 4
    iget-object v2, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    iget-object v2, v2, Lxyz/aethersx2/android/EmulationActivity;->B:Lxyz/aethersx2/android/j;

    new-instance v3, Le3/g0;

    invoke-direct {v3, p0, v0}, Le3/g0;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V

    new-instance v4, Le3/g0;

    invoke-direct {v4, p0, v1}, Le3/g0;-><init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V

    .line 5
    iput-object v2, p1, Lxyz/aethersx2/android/b;->a0:Lxyz/aethersx2/android/j;

    .line 6
    iput-object v3, p1, Lxyz/aethersx2/android/b;->Z:Lxyz/aethersx2/android/b$c;

    .line 7
    iput-object v4, p1, Lxyz/aethersx2/android/b;->b0:Landroidx/preference/Preference$d;

    .line 8
    iput-boolean v1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->p0:Z

    goto :goto_56

    .line 9
    :cond_32
    new-instance p1, Lxyz/aethersx2/android/i;

    invoke-direct {p1}, Lxyz/aethersx2/android/i;-><init>()V

    .line 10
    iput-boolean v1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->p0:Z

    goto :goto_56

    .line 11
    :cond_3a
    iget-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->r0:Le3/l0;

    if-eqz p1, :cond_45

    .line 12
    iget-object p1, p1, Le3/l0;->a:Ljava/lang/String;

    .line 13
    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->getGameListEntry(Ljava/lang/String;)Lxyz/aethersx2/android/GameListEntry;

    move-result-object p1

    goto :goto_46

    :cond_45
    const/4 p1, 0x0

    :goto_46
    if-eqz p1, :cond_51

    .line 14
    new-instance v2, Lxyz/aethersx2/android/f;

    invoke-direct {v2, p1}, Lxyz/aethersx2/android/f;-><init>(Lxyz/aethersx2/android/GameListEntry;)V

    .line 15
    iput-boolean v1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->q0:Z

    move-object p1, v2

    goto :goto_56

    .line 16
    :cond_51
    new-instance p1, Landroidx/fragment/app/n;

    invoke-direct {p1}, Landroidx/fragment/app/n;-><init>()V

    .line 17
    :goto_56
    invoke-virtual {p0}, Landroidx/fragment/app/n;->l()Landroidx/fragment/app/b0;

    move-result-object v1

    .line 18
    new-instance v2, Landroidx/fragment/app/a;

    invoke-direct {v2, v1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    if-eqz p2, :cond_6e

    const/high16 p2, 0x10a0000

    const v1, 0x10a0001

    .line 19
    iput p2, v2, Landroidx/fragment/app/j0;->b:I

    .line 20
    iput v1, v2, Landroidx/fragment/app/j0;->c:I

    .line 21
    iput v0, v2, Landroidx/fragment/app/j0;->d:I

    .line 22
    iput v0, v2, Landroidx/fragment/app/j0;->e:I

    :cond_6e
    const p2, 0x7f090098

    .line 23
    invoke-virtual {v2, p2, p1}, Landroidx/fragment/app/j0;->g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;

    invoke-virtual {v2}, Landroidx/fragment/app/a;->d()I

    return-void
.end method

.method public y0()V
    .registers 9

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getGameInfo()Le3/l0;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->r0:Le3/l0;

    if-eqz v1, :cond_a

    if-eq v1, v0, :cond_e

    :cond_a
    iget-object v1, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    if-nez v1, :cond_f

    :cond_e
    return-void

    .line 3
    :cond_f
    iput-object v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->r0:Le3/l0;

    .line 4
    iget-object v1, v1, Lf3/a;->d:Landroid/widget/ImageView;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v2

    const v3, 0x7f0800ba

    invoke-virtual {v2, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    const/4 v1, 0x0

    if-eqz v0, :cond_8b

    .line 5
    iget-object v2, v0, Le3/l0;->d:Ljava/lang/String;

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_3c

    .line 6
    new-instance v5, Le3/r0;

    iget-object v6, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object v6, v6, Lf3/a;->d:Landroid/widget/ImageView;

    invoke-direct {v5, v6}, Le3/r0;-><init>(Landroid/widget/ImageView;)V

    sget-object v6, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    new-array v7, v4, [Ljava/lang/String;

    aput-object v2, v7, v3

    invoke-virtual {v5, v6, v7}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 7
    :cond_3c
    iget-object v2, v0, Le3/l0;->a:Ljava/lang/String;

    if-eqz v2, :cond_45

    .line 8
    :try_start_40
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v5

    goto :goto_46

    :cond_45
    move-object v5, v1

    :goto_46
    if-nez v5, :cond_49

    goto :goto_5c

    .line 9
    :cond_49
    iget-object v6, p0, Lxyz/aethersx2/android/EmulationActivity$a;->n0:Lxyz/aethersx2/android/EmulationActivity;

    invoke-static {v6, v5}, Lxyz/aethersx2/android/FileHelper;->getDocumentNameFromUri(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_53

    move-object v2, v6

    goto :goto_5c

    .line 10
    :cond_53
    invoke-virtual {v5}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v5
    :try_end_57
    .catch Ljava/lang/Exception; {:try_start_40 .. :try_end_57} :catch_5b

    if-eqz v5, :cond_5c

    move-object v2, v5

    goto :goto_5c

    :catch_5b
    move-object v2, v1

    .line 11
    :cond_5c
    :goto_5c
    iget-object v5, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object v5, v5, Lf3/a;->i:Landroid/widget/TextView;

    .line 12
    iget-object v6, v0, Le3/l0;->c:Ljava/lang/String;

    .line 13
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    iget-object v5, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object v5, v5, Lf3/a;->h:Landroid/widget/TextView;

    .line 15
    iget-object v6, v0, Le3/l0;->c:Ljava/lang/String;

    if-eqz v6, :cond_87

    .line 16
    iget-object v6, v0, Le3/l0;->b:Ljava/lang/String;

    if-eqz v6, :cond_87

    const/4 v1, 0x3

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v2, v1, v3

    aput-object v6, v1, v4

    const/4 v2, 0x2

    .line 17
    iget v0, v0, Le3/l0;->e:I

    .line 18
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    aput-object v0, v1, v2

    const-string v0, "%s (%s / %08X)"

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 19
    :cond_87
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_99

    .line 20
    :cond_8b
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object v0, v0, Lf3/a;->i:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    iget-object v0, p0, Lxyz/aethersx2/android/EmulationActivity$a;->o0:Lf3/a;

    iget-object v0, v0, Lf3/a;->h:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_99
    return-void
.end method

###### Class e3.f0 (e3.f0)
.class public final synthetic Le3/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/EmulationActivity$a;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity$a;I)V
    .registers 4

    iput p2, p0, Le3/f0;->d:I

    const/4 v0, 0x1

    if-eq p2, v0, :cond_c

    const/4 v0, 0x2

    if-eq p2, v0, :cond_c

    const/4 v0, 0x3

    if-eq p2, v0, :cond_c

    const/4 v0, 0x4

    :cond_c
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/f0;->e:Lxyz/aethersx2/android/EmulationActivity$a;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 4

    iget p1, p0, Le3/f0;->d:I

    const/4 v0, 0x1

    packed-switch p1, :pswitch_data_2e

    goto :goto_28

    :pswitch_7
    iget-object p1, p0, Le3/f0;->e:Lxyz/aethersx2/android/EmulationActivity$a;

    const/4 v1, 0x2

    .line 1
    invoke-virtual {p1, v1, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->x0(IZ)V

    return-void

    .line 2
    :pswitch_e
    iget-object p1, p0, Le3/f0;->e:Lxyz/aethersx2/android/EmulationActivity$a;

    const/4 v1, 0x3

    .line 3
    invoke-virtual {p1, v1, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->x0(IZ)V

    return-void

    .line 4
    :pswitch_15
    iget-object p1, p0, Le3/f0;->e:Lxyz/aethersx2/android/EmulationActivity$a;

    const/4 v1, 0x4

    .line 5
    invoke-virtual {p1, v1, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->x0(IZ)V

    return-void

    .line 6
    :pswitch_1c
    iget-object p1, p0, Le3/f0;->e:Lxyz/aethersx2/android/EmulationActivity$a;

    .line 7
    invoke-virtual {p1, v0, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->x0(IZ)V

    return-void

    .line 8
    :pswitch_22
    iget-object p1, p0, Le3/f0;->e:Lxyz/aethersx2/android/EmulationActivity$a;

    .line 9
    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    return-void

    .line 10
    :goto_28
    iget-object p1, p0, Le3/f0;->e:Lxyz/aethersx2/android/EmulationActivity$a;

    .line 11
    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    return-void

    :pswitch_data_2e
    .packed-switch 0x0
        :pswitch_22
        :pswitch_1c
        :pswitch_15
        :pswitch_e
        :pswitch_7
    .end packed-switch
.end method

###### Class xyz.aethersx2.android.EmulationActivity.b (xyz.aethersx2.android.EmulationActivity$b)
.class public Lxyz/aethersx2/android/EmulationActivity$b;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/EmulationActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public f0:Lxyz/aethersx2/android/EmulationActivity$a;

.field public g0:Lxyz/aethersx2/android/EmulationActivity;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/EmulationActivity$a;Lxyz/aethersx2/android/EmulationActivity;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    .line 3
    iput-object p2, p0, Lxyz/aethersx2/android/EmulationActivity$b;->g0:Lxyz/aethersx2/android/EmulationActivity;

    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 6

    .line 1
    iget-object p1, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceManager;->createPreferenceScreen(Landroid/content/Context;)Landroidx/preference/PreferenceScreen;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/preference/b;->t0(Landroidx/preference/PreferenceScreen;)V

    .line 3
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getGameInfo()Le3/l0;

    move-result-object p1

    const/4 p2, 0x0

    if-eqz p1, :cond_19

    .line 4
    invoke-virtual {p1}, Le3/l0;->b()Z

    move-result p1

    goto :goto_1a

    :cond_19
    move p1, p2

    :goto_1a
    const v0, 0x7f100066

    const v1, 0x7f080089

    .line 5
    new-instance v2, Le3/h0;

    invoke-direct {v2, p0, p2}, Le3/h0;-><init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V

    invoke-virtual {p0, v0, v1, p1, v2}, Lxyz/aethersx2/android/EmulationActivity$b;->v0(IIZLandroidx/preference/Preference$e;)V

    const p2, 0x7f100069

    const v0, 0x7f080092

    .line 6
    new-instance v1, Le3/h0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Le3/h0;-><init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V

    invoke-virtual {p0, p2, v0, p1, v1}, Lxyz/aethersx2/android/EmulationActivity$b;->v0(IIZLandroidx/preference/Preference$e;)V

    const p1, 0x7f10006a

    const p2, 0x7f080096

    .line 7
    new-instance v0, Le3/h0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Le3/h0;-><init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V

    invoke-virtual {p0, p1, p2, v2, v0}, Lxyz/aethersx2/android/EmulationActivity$b;->v0(IIZLandroidx/preference/Preference$e;)V

    const p1, 0x7f10006b

    const p2, 0x7f08007d

    .line 8
    new-instance v0, Le3/h0;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, Le3/h0;-><init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V

    invoke-virtual {p0, p1, p2, v2, v0}, Lxyz/aethersx2/android/EmulationActivity$b;->v0(IIZLandroidx/preference/Preference$e;)V

    const p1, 0x7f100065

    const p2, 0x7f080079

    .line 9
    new-instance v0, Le3/h0;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Le3/h0;-><init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V

    invoke-virtual {p0, p1, p2, v2, v0}, Lxyz/aethersx2/android/EmulationActivity$b;->v0(IIZLandroidx/preference/Preference$e;)V

    const p1, 0x7f100067

    const p2, 0x7f080078

    .line 10
    new-instance v0, Le3/h0;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, Le3/h0;-><init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V

    invoke-virtual {p0, p1, p2, v2, v0}, Lxyz/aethersx2/android/EmulationActivity$b;->v0(IIZLandroidx/preference/Preference$e;)V

    const p1, 0x7f100064

    const p2, 0x7f08006d

    .line 11
    new-instance v0, Le3/h0;

    const/4 v1, 0x6

    invoke-direct {v0, p0, v1}, Le3/h0;-><init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V

    invoke-virtual {p0, p1, p2, v2, v0}, Lxyz/aethersx2/android/EmulationActivity$b;->v0(IIZLandroidx/preference/Preference$e;)V

    const p1, 0x7f100068

    const p2, 0x7f080091

    .line 12
    new-instance v0, Le3/h0;

    const/4 v1, 0x7

    invoke-direct {v0, p0, v1}, Le3/h0;-><init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V

    invoke-virtual {p0, p1, p2, v2, v0}, Lxyz/aethersx2/android/EmulationActivity$b;->v0(IIZLandroidx/preference/Preference$e;)V

    return-void
.end method

.method public final v0(IIZLandroidx/preference/Preference$e;)V
    .registers 7

    .line 1
    new-instance v0, Landroidx/preference/Preference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 2
    iget-object v1, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    .line 3
    invoke-virtual {v0, p2}, Landroidx/preference/Preference;->H(I)V

    .line 4
    iput-object p4, v0, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 5
    iget-boolean p1, v0, Landroidx/preference/Preference;->s:Z

    if-eq p1, p3, :cond_27

    .line 6
    iput-boolean p3, v0, Landroidx/preference/Preference;->s:Z

    .line 7
    invoke-virtual {v0}, Landroidx/preference/Preference;->O()Z

    move-result p1

    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->p(Z)V

    .line 8
    invoke-virtual {v0}, Landroidx/preference/Preference;->o()V

    .line 9
    :cond_27
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    return-void
.end method

###### Class e3.h0 (e3.h0)
.class public final synthetic Le3/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/preference/Preference$e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lxyz/aethersx2/android/EmulationActivity$b;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity$b;I)V
    .registers 3

    iput p2, p0, Le3/h0;->a:I

    packed-switch p2, :pswitch_data_c

    :pswitch_5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    return-void

    nop

    :pswitch_data_c
    .packed-switch 0x1
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch
.end method


# virtual methods
.method public final b(Landroidx/preference/Preference;)Z
    .registers 7

    iget p1, p0, Le3/h0;->a:I

    const/4 v0, 0x0

    const/4 v1, 0x1

    packed-switch p1, :pswitch_data_d2

    goto/16 :goto_c3

    :pswitch_9
    iget-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    .line 1
    iget-object v0, p1, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {v0, v1}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    .line 2
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$b;->g0:Lxyz/aethersx2/android/EmulationActivity;

    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    new-instance v0, Landroid/content/Intent;

    const-string v2, "android.intent.action.GET_CONTENT"

    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v2, "*/*"

    .line 5
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "android.intent.category.OPENABLE"

    .line 6
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "Choose Disc Image"

    .line 7
    invoke-static {v0, v2}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p1, v0, v1}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    return v1

    .line 8
    :pswitch_30
    iget-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    .line 9
    iget-object v2, p1, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {v2, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    .line 10
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$b;->g0:Lxyz/aethersx2/android/EmulationActivity;

    .line 11
    iget-object v2, p1, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    const-string v3, "UI/DisplayPatchCodeWarning"

    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_47

    .line 12
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->z()V

    goto :goto_7b

    .line 13
    :cond_47
    new-instance v2, Landroidx/appcompat/app/d$a;

    invoke-direct {v2, p1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    const v3, 0x7f100062

    .line 14
    invoke-virtual {v2, v3}, Landroidx/appcompat/app/d$a;->b(I)Landroidx/appcompat/app/d$a;

    const v3, 0x7f1000ab

    .line 15
    new-instance v4, Le3/a0;

    invoke-direct {v4, p1, v0}, Le3/a0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    invoke-virtual {v2, v3, v4}, Landroidx/appcompat/app/d$a;->e(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    const v0, 0x7f1000aa

    .line 16
    new-instance v3, Le3/a0;

    invoke-direct {v3, p1, v1}, Le3/a0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    invoke-virtual {v2, v0, v3}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    const v0, 0x7f100063

    .line 17
    new-instance v3, Le3/a0;

    const/4 v4, 0x2

    invoke-direct {v3, p1, v4}, Le3/a0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    invoke-virtual {v2, v0, v3}, Landroidx/appcompat/app/d$a;->d(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 18
    invoke-virtual {v2}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    :goto_7b
    return v1

    .line 19
    :pswitch_7c
    iget-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    .line 20
    iget-object v2, p1, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {v2, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    .line 21
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->stopEmulationThread()V

    .line 22
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$b;->g0:Lxyz/aethersx2/android/EmulationActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return v1

    .line 23
    :pswitch_8c
    iget-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->toggleSoftwareRenderer()V

    .line 25
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {p1, v1}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    return v1

    .line 26
    :pswitch_9a
    iget-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x3

    .line 27
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->toggleLimiterMode(I)V

    .line 28
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {p1, v1}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    return v1

    .line 29
    :pswitch_a9
    iget-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    .line 30
    iget-object v2, p1, Lxyz/aethersx2/android/EmulationActivity$b;->g0:Lxyz/aethersx2/android/EmulationActivity;

    invoke-static {v2, v1}, Lxyz/aethersx2/android/EmulationActivity;->u(Lxyz/aethersx2/android/EmulationActivity;Z)V

    .line 31
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    return v1

    .line 32
    :pswitch_b6
    iget-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    .line 33
    iget-object v2, p1, Lxyz/aethersx2/android/EmulationActivity$b;->g0:Lxyz/aethersx2/android/EmulationActivity;

    invoke-static {v2, v0}, Lxyz/aethersx2/android/EmulationActivity;->u(Lxyz/aethersx2/android/EmulationActivity;Z)V

    .line 34
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    return v1

    .line 35
    :goto_c3
    iget-object p1, p0, Le3/h0;->b:Lxyz/aethersx2/android/EmulationActivity$b;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->resetVM()V

    .line 37
    iget-object p1, p1, Lxyz/aethersx2/android/EmulationActivity$b;->f0:Lxyz/aethersx2/android/EmulationActivity$a;

    invoke-virtual {p1, v1}, Lxyz/aethersx2/android/EmulationActivity$a;->v0(Z)V

    return v1

    nop

    :pswitch_data_d2
    .packed-switch 0x0
        :pswitch_b6
        :pswitch_a9
        :pswitch_9a
        :pswitch_8c
        :pswitch_7c
        :pswitch_30
        :pswitch_9
    .end packed-switch
.end method

###### Class e3.c0 (e3.c0)
.class public final synthetic Le3/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/appcompat/app/d;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;ZLandroidx/appcompat/app/d;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/c0;->d:Ljava/util/List;

    iput-boolean p2, p0, Le3/c0;->e:Z

    iput-object p3, p0, Le3/c0;->f:Landroidx/appcompat/app/d;

    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .registers 6

    iget-object p1, p0, Le3/c0;->d:Ljava/util/List;

    iget-boolean p2, p0, Le3/c0;->e:Z

    iget-object p4, p0, Le3/c0;->f:Landroidx/appcompat/app/d;

    sget p5, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 1
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lxyz/aethersx2/android/h;

    if-eqz p2, :cond_16

    .line 2
    iget p1, p1, Lxyz/aethersx2/android/h;->a:I

    .line 3
    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->saveStateSlot(I)V

    goto :goto_1b

    .line 4
    :cond_16
    iget p1, p1, Lxyz/aethersx2/android/h;->a:I

    .line 5
    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->loadStateSlot(I)V

    .line 6
    :goto_1b
    invoke-virtual {p4}, Le/m;->dismiss()V

    return-void
.end method

###### Class e3.y (e3.y)
.class public final synthetic Le3/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field public final synthetic d:Lxyz/aethersx2/android/EmulationActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity;)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/y;->d:Lxyz/aethersx2/android/EmulationActivity;

    return-void
.end method


# virtual methods
.method public final onCancel(Landroid/content/DialogInterface;)V
    .registers 3

    iget-object p1, p0, Le3/y;->d:Lxyz/aethersx2/android/EmulationActivity;

    sget v0, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 1
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    return-void
.end method
