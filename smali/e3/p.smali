###### Class e3.p (e3.p)
.class public Le3/p;
.super Landroid/app/AlertDialog;
.source "SourceFile"


# static fields
.field public static final synthetic k:I


# instance fields
.field public final d:I

.field public final e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:I

.field public final i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "[F>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .registers 9

    .line 1
    invoke-direct {p0, p1}, Landroid/app/AlertDialog;-><init>(Landroid/content/Context;)V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Le3/p;->h:I

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Le3/p;->i:Ljava/util/ArrayList;

    .line 4
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Le3/p;->j:Ljava/util/HashMap;

    .line 5
    invoke-static {p1}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 6
    iput p5, p0, Le3/p;->d:I

    .line 7
    iput-object p3, p0, Le3/p;->e:Ljava/lang/String;

    const/4 p3, 0x0

    .line 8
    iput-object p3, p0, Le3/p;->f:Ljava/lang/String;

    .line 9
    iput-object p4, p0, Le3/p;->g:Ljava/lang/String;

    if-nez p4, :cond_30

    .line 10
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object p4

    const p5, 0x7f100047

    invoke-virtual {p4, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p4

    iput-object p4, p0, Le3/p;->g:Ljava/lang/String;

    .line 11
    :cond_30
    invoke-virtual {p0, p2}, Landroid/app/AlertDialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 12
    invoke-virtual {p0}, Le3/p;->d()V

    const p2, 0x7f100058

    .line 13
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    new-instance p4, Le3/m;

    const/4 p5, 0x0

    invoke-direct {p4, p0, p5}, Le3/m;-><init>(Le3/p;I)V

    invoke-virtual {p0, v0, p2, p4}, Landroid/app/AlertDialog;->setButton(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    const/4 p2, -0x2

    const p4, 0x7f100045

    .line 14
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p4

    new-instance v0, Le3/m;

    const/4 v2, 0x1

    invoke-direct {v0, p0, v2}, Le3/m;-><init>(Le3/p;I)V

    invoke-virtual {p0, p2, p4, v0}, Landroid/app/AlertDialog;->setButton(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    .line 15
    new-instance p2, Le3/o;

    invoke-direct {p2, p0}, Le3/o;-><init>(Le3/p;)V

    invoke-virtual {p0, p2}, Landroid/app/AlertDialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    const-string p2, "AndroidInputSource/EnableAccelerometer"

    .line 16
    invoke-interface {v1, p2, p5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p2

    if-eqz p2, :cond_72

    const/4 p2, -0x3

    const p4, 0x7f100048

    .line 17
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p2, p1, p3}, Landroid/app/AlertDialog;->setButton(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    :cond_72
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Z
    .registers 4

    .line 1
    iget-object v0, p0, Le3/p;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 2
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/4 p1, 0x1

    return p1

    :cond_1a
    const/4 p1, 0x0

    return p1
.end method

.method public final b(Landroid/view/InputDevice;IZ)V
    .registers 6

    .line 1
    iget v0, p0, Le3/p;->h:I

    if-ltz v0, :cond_5

    return-void

    .line 2
    :cond_5
    iput p2, p0, Le3/p;->h:I

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    .line 3
    invoke-virtual {p1}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object p1

    aput-object p1, v0, v1

    const/4 p1, 0x1

    if-eqz p3, :cond_17

    const/16 p3, 0x2b

    goto :goto_19

    :cond_17
    const/16 p3, 0x2d

    :goto_19
    invoke-static {p3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object p3

    aput-object p3, v0, p1

    const/4 p1, 0x2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v0, p1

    const-string p1, "%s/%cAxis%d"

    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 4
    iget-object p2, p0, Le3/p;->i:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_4d

    .line 5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p3, p0, Le3/p;->f:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " & "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Le3/p;->f:Ljava/lang/String;

    goto :goto_4f

    .line 6
    :cond_4d
    iput-object p1, p0, Le3/p;->f:Ljava/lang/String;

    .line 7
    :goto_4f
    invoke-virtual {p0}, Le3/p;->c()V

    .line 8
    invoke-virtual {p0}, Landroid/app/AlertDialog;->dismiss()V

    return-void
.end method

.method public final c()V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 2
    iget-object v1, p0, Le3/p;->f:Ljava/lang/String;

    if-eqz v1, :cond_20

    .line 3
    new-instance v1, Landroid/util/ArraySet;

    invoke-direct {v1}, Landroid/util/ArraySet;-><init>()V

    .line 4
    iget-object v2, p0, Le3/p;->f:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/util/ArraySet;->add(Ljava/lang/Object;)Z

    .line 5
    iget-object v2, p0, Le3/p;->e:Ljava/lang/String;

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    goto :goto_25

    .line 6
    :cond_20
    :try_start_20
    iget-object v1, p0, Le3/p;->e:Ljava/lang/String;

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;
    :try_end_25
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_25} :catch_25

    .line 7
    :catch_25
    :goto_25
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void
.end method

.method public final d()V
    .registers 5

    .line 1
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object v0

    const v1, 0x7f100046

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v2, p0, Le3/p;->g:Ljava/lang/String;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/app/AlertDialog;->setMessage(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .registers 14

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v0

    invoke-static {v0}, Lxyz/aethersx2/android/EmulationSurfaceView;->c(Landroid/view/InputDevice;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_13e

    .line 2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    move-result v0

    const/16 v3, 0x10

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_17

    move v0, v2

    goto :goto_18

    :cond_17
    move v0, v1

    :goto_18
    if-nez v0, :cond_1c

    goto/16 :goto_13e

    .line 3
    :cond_1c
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Landroid/view/InputDevice;->isVirtual()Z

    move-result v0

    const/16 v4, 0xf

    const/high16 v5, 0x3e800000    # 0.25f

    const/4 v6, 0x0

    if-eqz v0, :cond_a1

    .line 5
    sget-object v0, Lxyz/aethersx2/android/EmulationSurfaceView;->h:[I

    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDeviceId()I

    move-result v7

    .line 7
    iget-object v8, p0, Le3/p;->j:Ljava/util/HashMap;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_6d

    .line 8
    array-length v8, v0

    new-array v8, v8, [F

    move v9, v1

    .line 9
    :goto_41
    array-length v10, v0

    if-ge v9, v10, :cond_64

    .line 10
    aget v10, v0, v9

    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getHistorySize()I

    move-result v11

    if-lez v11, :cond_53

    .line 12
    invoke-virtual {p1, v10, v1}, Landroid/view/MotionEvent;->getHistoricalAxisValue(II)F

    move-result v10

    aput v10, v8, v9

    goto :goto_61

    :cond_53
    if-eq v10, v4, :cond_5f

    if-ne v10, v3, :cond_58

    goto :goto_5f

    .line 13
    :cond_58
    invoke-virtual {p1, v10}, Landroid/view/MotionEvent;->getAxisValue(I)F

    move-result v10

    aput v10, v8, v9

    goto :goto_61

    .line 14
    :cond_5f
    :goto_5f
    aput v6, v8, v9

    :goto_61
    add-int/lit8 v9, v9, 0x1

    goto :goto_41

    .line 15
    :cond_64
    iget-object v3, p0, Le3/p;->j:Ljava/util/HashMap;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    :cond_6d
    iget-object v3, p0, Le3/p;->j:Ljava/util/HashMap;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [F

    move v4, v1

    .line 17
    :goto_7a
    array-length v7, v0

    if-ge v4, v7, :cond_9e

    .line 18
    aget v7, v0, v4

    .line 19
    invoke-virtual {p1, v7}, Landroid/view/MotionEvent;->getAxisValue(I)F

    move-result v8

    .line 20
    aget v9, v3, v4

    sub-float/2addr v8, v9

    .line 21
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    move-result v9

    cmpl-float v9, v9, v5

    if-ltz v9, :cond_9b

    .line 22
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v0

    cmpl-float v3, v8, v6

    if-ltz v3, :cond_97

    move v1, v2

    :cond_97
    invoke-virtual {p0, v0, v7, v1}, Le3/p;->b(Landroid/view/InputDevice;IZ)V

    goto :goto_9e

    :cond_9b
    add-int/lit8 v4, v4, 0x1

    goto :goto_7a

    :cond_9e
    :goto_9e
    move v1, v2

    goto/16 :goto_13e

    .line 23
    :cond_a1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/InputDevice;->getMotionRanges()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_13e

    .line 24
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_b3

    goto/16 :goto_13e

    .line 25
    :cond_b3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDeviceId()I

    move-result v7

    .line 26
    iget-object v8, p0, Le3/p;->j:Ljava/util/HashMap;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_101

    .line 27
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    new-array v8, v8, [F

    move v9, v1

    .line 28
    :goto_ca
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v10

    if-ge v9, v10, :cond_f8

    .line 29
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/view/InputDevice$MotionRange;

    invoke-virtual {v10}, Landroid/view/InputDevice$MotionRange;->getAxis()I

    move-result v10

    .line 30
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getHistorySize()I

    move-result v11

    if-lez v11, :cond_e7

    .line 31
    invoke-virtual {p1, v10, v1}, Landroid/view/MotionEvent;->getHistoricalAxisValue(II)F

    move-result v10

    aput v10, v8, v9

    goto :goto_f5

    :cond_e7
    if-eq v10, v4, :cond_f3

    if-ne v10, v3, :cond_ec

    goto :goto_f3

    .line 32
    :cond_ec
    invoke-virtual {p1, v10}, Landroid/view/MotionEvent;->getAxisValue(I)F

    move-result v10

    aput v10, v8, v9

    goto :goto_f5

    .line 33
    :cond_f3
    :goto_f3
    aput v6, v8, v9

    :goto_f5
    add-int/lit8 v9, v9, 0x1

    goto :goto_ca

    .line 34
    :cond_f8
    iget-object v3, p0, Le3/p;->j:Ljava/util/HashMap;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    :cond_101
    iget-object v3, p0, Le3/p;->j:Ljava/util/HashMap;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [F

    move v4, v1

    .line 36
    :goto_10e
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v7

    if-ge v4, v7, :cond_9e

    .line 37
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/view/InputDevice$MotionRange;

    invoke-virtual {v7}, Landroid/view/InputDevice$MotionRange;->getAxis()I

    move-result v7

    .line 38
    invoke-virtual {p1, v7}, Landroid/view/MotionEvent;->getAxisValue(I)F

    move-result v8

    .line 39
    aget v9, v3, v4

    sub-float/2addr v8, v9

    .line 40
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    move-result v9

    cmpl-float v9, v9, v5

    if-ltz v9, :cond_13b

    .line 41
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v0

    cmpl-float v3, v8, v6

    if-ltz v3, :cond_136

    move v1, v2

    :cond_136
    invoke-virtual {p0, v0, v7, v1}, Le3/p;->b(Landroid/view/InputDevice;IZ)V

    goto/16 :goto_9e

    :cond_13b
    add-int/lit8 v4, v4, 0x1

    goto :goto_10e

    :cond_13e
    :goto_13e
    if-eqz v1, :cond_141

    return v2

    .line 42
    :cond_141
    invoke-super {p0, p1}, Landroid/app/Dialog;->onGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .registers 9

    .line 1
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v0

    .line 2
    invoke-static {v0}, Lxyz/aethersx2/android/EmulationSurfaceView;->c(Landroid/view/InputDevice;)Z

    move-result v1

    if-eqz v1, :cond_de

    invoke-static {p2}, Lxyz/aethersx2/android/EmulationSurfaceView;->d(Landroid/view/KeyEvent;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_de

    .line 3
    :cond_12
    iget v1, p0, Le3/p;->d:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-ne v1, v3, :cond_9f

    new-array p1, v2, [Ljava/lang/Object;

    .line 4
    invoke-virtual {v0}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x0

    aput-object v1, p1, v4

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    aput-object v1, p1, v3

    const-string v1, "%s/Button%d"

    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x3

    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    invoke-virtual {v0}, Landroid/view/InputDevice;->getName()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v1, v4

    invoke-virtual {v0}, Landroid/view/InputDevice;->getId()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    aput-object v0, v1, v3

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v1, v2

    const-string p2, "%s[%d]/Button%d"

    invoke-static {p2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    .line 6
    invoke-virtual {p0, p1}, Le3/p;->a(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5b

    return v3

    .line 7
    :cond_5b
    iget-object v0, p0, Le3/p;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_68

    .line 8
    iput-object p1, p0, Le3/p;->f:Ljava/lang/String;

    .line 9
    iput-object p2, p0, Le3/p;->g:Ljava/lang/String;

    goto :goto_96

    .line 10
    :cond_68
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Le3/p;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " & "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Le3/p;->f:Ljava/lang/String;

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Le3/p;->g:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Le3/p;->g:Ljava/lang/String;

    .line 12
    :goto_96
    iget-object p2, p0, Le3/p;->i:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    invoke-virtual {p0}, Le3/p;->d()V

    return v3

    :cond_9f
    if-ne v1, v2, :cond_d9

    .line 14
    invoke-virtual {v0}, Landroid/view/InputDevice;->getVibrator()Landroid/os/Vibrator;

    move-result-object p1

    if-eqz p1, :cond_bf

    invoke-virtual {v0}, Landroid/view/InputDevice;->getVibrator()Landroid/os/Vibrator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Vibrator;->hasVibrator()Z

    move-result p1

    if-nez p1, :cond_b2

    goto :goto_bf

    .line 15
    :cond_b2
    invoke-virtual {v0}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Le3/p;->f:Ljava/lang/String;

    .line 16
    invoke-virtual {p0}, Le3/p;->c()V

    .line 17
    invoke-virtual {p0}, Landroid/app/AlertDialog;->dismiss()V

    return v3

    .line 18
    :cond_bf
    :goto_bf
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object p2

    const v0, 0x7f100056

    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 19
    invoke-virtual {p0}, Landroid/app/AlertDialog;->dismiss()V

    return v3

    .line 20
    :cond_d9
    invoke-super {p0, p1, p2}, Landroid/app/AlertDialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1

    .line 21
    :cond_de
    :goto_de
    invoke-super {p0, p1, p2}, Landroid/app/AlertDialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .registers 6

    .line 1
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v0

    .line 2
    invoke-static {v0}, Lxyz/aethersx2/android/EmulationSurfaceView;->c(Landroid/view/InputDevice;)Z

    move-result v1

    if-eqz v1, :cond_42

    invoke-static {p2}, Lxyz/aethersx2/android/EmulationSurfaceView;->d(Landroid/view/KeyEvent;)Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_42

    .line 3
    :cond_11
    iget v1, p0, Le3/p;->d:I

    const/4 v2, 0x1

    if-ne v1, v2, :cond_3d

    const/4 p1, 0x2

    new-array p1, p1, [Ljava/lang/Object;

    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v0

    aput-object v0, p1, v1

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, p1, v2

    const-string p2, "%s/Button%d"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Le3/p;->a(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3c

    .line 6
    invoke-virtual {p0}, Le3/p;->c()V

    .line 7
    invoke-virtual {p0}, Landroid/app/AlertDialog;->dismiss()V

    :cond_3c
    return v2

    .line 8
    :cond_3d
    invoke-super {p0, p1, p2}, Landroid/app/AlertDialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1

    .line 9
    :cond_42
    :goto_42
    invoke-super {p0, p1, p2}, Landroid/app/AlertDialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public show()V
    .registers 3

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->show()V

    const/4 v0, -0x3

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v0

    if-eqz v0, :cond_12

    .line 3
    new-instance v1, Le3/n;

    invoke-direct {v1, p0}, Le3/n;-><init>(Le3/p;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_12
    return-void
.end method
