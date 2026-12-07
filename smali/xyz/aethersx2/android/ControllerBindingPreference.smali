###### Class xyz.aethersx2.android.ControllerBindingPreference (xyz.aethersx2.android.ControllerBindingPreference)
.class public Lxyz/aethersx2/android/ControllerBindingPreference;
.super Landroidx/preference/Preference;
.source "SourceFile"


# instance fields
.field public R:Ljava/lang/String;

.field public S:Ljava/lang/String;

.field public T:Ljava/lang/String;

.field public U:Landroid/widget/TextView;

.field public V:I

.field public W:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x1

    .line 2
    iput p1, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->V:I

    .line 3
    iput p1, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->W:I

    const p1, 0x7f0c0042

    .line 4
    iput p1, p0, Landroidx/preference/Preference;->J:I

    .line 5
    invoke-virtual {p0, v0}, Landroidx/preference/Preference;->I(Z)V

    .line 6
    iput p1, p0, Landroidx/preference/Preference;->J:I

    .line 7
    invoke-virtual {p0, v0}, Landroidx/preference/Preference;->I(Z)V

    return-void
.end method


# virtual methods
.method public R(ILjava/lang/String;Ljava/lang/String;)V
    .registers 5

    .line 1
    iput-object p2, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->R:Ljava/lang/String;

    .line 2
    iput-object p3, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->S:Ljava/lang/String;

    const/4 p3, 0x2

    .line 3
    iput p3, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->V:I

    .line 4
    iput p3, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->W:I

    new-array p3, p3, [Ljava/lang/Object;

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/4 v0, 0x0

    aput-object p1, p3, v0

    const/4 p1, 0x1

    aput-object p2, p3, p1

    const-string p1, "Pad%d/%s"

    invoke-static {p1, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lxyz/aethersx2/android/ControllerBindingPreference;->T()V

    return-void
.end method

.method public final S(Ljava/lang/String;)Ljava/lang/String;
    .registers 13

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, ""

    if-eqz v0, :cond_9

    return-object v1

    :cond_9
    const-string v0, "&"

    .line 2
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    .line 3
    array-length v0, p1

    new-array v0, v0, [Ljava/lang/String;

    const/4 v2, 0x0

    move v3, v2

    .line 4
    :goto_14
    array-length v4, p1

    if-ge v3, v4, :cond_b0

    .line 5
    aget-object v4, p1, v3

    const/16 v5, 0x2f

    .line 6
    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-ltz v5, :cond_32

    .line 7
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    .line 8
    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    goto :goto_37

    .line 9
    :cond_32
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    move-object v4, v1

    :goto_37
    const/4 v5, -0x1

    .line 10
    invoke-static {}, Landroid/view/InputDevice;->getDeviceIds()[I

    move-result-object v7

    move v8, v2

    .line 11
    :goto_3d
    array-length v9, v7

    if-ge v8, v9, :cond_5f

    .line 12
    aget v9, v7, v8

    invoke-static {v9}, Landroid/view/InputDevice;->getDevice(I)Landroid/view/InputDevice;

    move-result-object v9

    if-eqz v9, :cond_5c

    .line 13
    invoke-virtual {v9}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_53

    goto :goto_5c

    .line 14
    :cond_53
    invoke-virtual {v9}, Landroid/view/InputDevice;->getName()Ljava/lang/String;

    move-result-object v6

    .line 15
    invoke-virtual {v9}, Landroid/view/InputDevice;->getId()I

    move-result v5

    goto :goto_5f

    :cond_5c
    :goto_5c
    add-int/lit8 v8, v8, 0x1

    goto :goto_3d

    .line 16
    :cond_5f
    :goto_5f
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    const/16 v8, 0x28

    if-le v7, v8, :cond_86

    .line 17
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v8, 0x14

    .line 18
    invoke-virtual {v7, v6, v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    const-string v9, "..."

    .line 19
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v9

    sub-int/2addr v9, v8

    .line 21
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v8

    .line 22
    invoke-virtual {v7, v6, v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    :cond_86
    const/4 v7, 0x2

    const/4 v8, 0x1

    if-gez v5, :cond_97

    new-array v5, v7, [Ljava/lang/Object;

    aput-object v6, v5, v2

    aput-object v4, v5, v8

    const-string v4, "%s[??]%s"

    .line 24
    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    goto :goto_aa

    :cond_97
    const/4 v9, 0x3

    new-array v9, v9, [Ljava/lang/Object;

    aput-object v6, v9, v2

    .line 25
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    aput-object v5, v9, v8

    aput-object v4, v9, v7

    const-string v4, "%s[%d]%s"

    invoke-static {v4, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    .line 26
    :goto_aa
    aput-object v4, v0, v3

    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_14

    :cond_b0
    const-string p1, " & "

    .line 27
    invoke-static {p1, v0}, Ljava/lang/String;->join(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public T()V
    .registers 5

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 2
    invoke-static {v0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 3
    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 4
    invoke-static {v0, v1}, Lxyz/aethersx2/android/PreferenceHelpers;->getStringSet(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/util/Set;

    move-result-object v0

    if-eqz v0, :cond_3e

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_36

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 7
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    if-lez v3, :cond_2e

    const-string v3, ", "

    .line 8
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    :cond_2e
    invoke-virtual {p0, v2}, Lxyz/aethersx2/android/ControllerBindingPreference;->S(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_17

    .line 10
    :cond_36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lxyz/aethersx2/android/ControllerBindingPreference;->U(Ljava/lang/String;)V

    goto :goto_42

    :cond_3e
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Lxyz/aethersx2/android/ControllerBindingPreference;->U(Ljava/lang/String;)V

    :goto_42
    return-void
.end method

.method public final U(Ljava/lang/String;)V
    .registers 4

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->T:Ljava/lang/String;

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->U:Landroid/widget/TextView;

    if-eqz v0, :cond_18

    if-eqz p1, :cond_c

    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_18

    .line 4
    :cond_c
    iget-object p1, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v1, 0x7f100047

    .line 5
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_18
    :goto_18
    return-void
.end method

.method public t(Lx0/h;)V
    .registers 8

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->t(Lx0/h;)V

    const v0, 0x7f09009f

    .line 2
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    const v1, 0x7f0900a0

    .line 3
    invoke-virtual {p1, v1}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    const v2, 0x7f0900a1

    .line 4
    invoke-virtual {p1, v2}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->U:Landroid/widget/TextView;

    .line 5
    iget p1, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->W:I

    invoke-static {p1}, Lp/g;->a(I)I

    move-result p1

    if-eqz p1, :cond_ac

    const/4 v2, 0x1

    if-eq p1, v2, :cond_a7

    const/4 v3, 0x2

    if-eq p1, v3, :cond_33

    const p1, 0x7f08008e

    goto/16 :goto_1d4

    .line 6
    :cond_33
    iget-object p1, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->R:Ljava/lang/String;

    .line 7
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, -0x1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_1e8

    :goto_40
    move v2, v4

    goto :goto_81

    :sswitch_42
    const-string v2, "ToggleTurbo"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4b

    goto :goto_40

    :cond_4b
    const/4 v2, 0x5

    goto :goto_81

    :sswitch_4d
    const-string v2, "TogglePause"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_56

    goto :goto_40

    :cond_56
    const/4 v2, 0x4

    goto :goto_81

    :sswitch_58
    const-string v2, "ToggleFrameLimit"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_61

    goto :goto_40

    :cond_61
    const/4 v2, 0x3

    goto :goto_81

    :sswitch_63
    const-string v2, "QuickSave"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6c

    goto :goto_40

    :cond_6c
    move v2, v3

    goto :goto_81

    :sswitch_6e
    const-string v3, "QuickLoad"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_81

    goto :goto_40

    :sswitch_77
    const-string v2, "ToggleSlowMotion"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_80

    goto :goto_40

    :cond_80
    const/4 v2, 0x0

    :cond_81
    :goto_81
    packed-switch v2, :pswitch_data_202

    const p1, 0x7f08006e

    goto/16 :goto_1d4

    :pswitch_89
    const p1, 0x7f0800b4

    goto/16 :goto_1d4

    :pswitch_8e
    const p1, 0x7f0800a8

    goto/16 :goto_1d4

    :pswitch_93
    const p1, 0x7f0800b3

    goto/16 :goto_1d4

    :pswitch_98
    const p1, 0x7f0800aa

    goto/16 :goto_1d4

    :pswitch_9d
    const p1, 0x7f0800a9

    goto/16 :goto_1d4

    :pswitch_a2
    const p1, 0x7f0800b2

    goto/16 :goto_1d4

    :cond_a7
    const p1, 0x7f080099

    goto/16 :goto_1d4

    .line 8
    :cond_ac
    iget-object p1, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->R:Ljava/lang/String;

    const-string v2, "Up"

    .line 9
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_bb

    const p1, 0x7f0800b6

    goto/16 :goto_1d4

    :cond_bb
    const-string v2, "Right"

    .line 10
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c8

    const p1, 0x7f0800ae

    goto/16 :goto_1d4

    :cond_c8
    const-string v2, "Down"

    .line 11
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d5

    const p1, 0x7f0800a3

    goto/16 :goto_1d4

    :cond_d5
    const-string v2, "Left"

    .line 12
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e2

    const p1, 0x7f0800a7

    goto/16 :goto_1d4

    :cond_e2
    const-string v2, "Triangle"

    .line 13
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_ef

    const p1, 0x7f0800b5

    goto/16 :goto_1d4

    :cond_ef
    const-string v2, "Circle"

    .line 14
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_fc

    const p1, 0x7f0800a1

    goto/16 :goto_1d4

    :cond_fc
    const-string v2, "Cross"

    .line 15
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_109

    const p1, 0x7f0800a2

    goto/16 :goto_1d4

    :cond_109
    const-string v2, "Square"

    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_116

    const p1, 0x7f0800b0

    goto/16 :goto_1d4

    :cond_116
    const-string v2, "Start"

    .line 17
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_123

    const p1, 0x7f0800b1

    goto/16 :goto_1d4

    :cond_123
    const-string v2, "Select"

    .line 18
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_130

    const p1, 0x7f0800af

    goto/16 :goto_1d4

    :cond_130
    const-string v2, "L1"

    .line 19
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_13d

    const p1, 0x7f0800a4

    goto/16 :goto_1d4

    :cond_13d
    const-string v2, "L2"

    .line 20
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_14a

    const p1, 0x7f0800a5

    goto/16 :goto_1d4

    :cond_14a
    const-string v2, "R1"

    .line 21
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_157

    const p1, 0x7f0800ab

    goto/16 :goto_1d4

    :cond_157
    const-string v2, "R2"

    .line 22
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_164

    const p1, 0x7f0800ac

    goto/16 :goto_1d4

    :cond_164
    const-string v2, "L3"

    .line 23
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_171

    const p1, 0x7f0800a6

    goto/16 :goto_1d4

    :cond_171
    const-string v2, "R3"

    .line 24
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_17d

    const p1, 0x7f0800ad

    goto :goto_1d4

    :cond_17d
    const-string v2, "LLeft"

    .line 25
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1d1

    const-string v2, "RLeft"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_18e

    goto :goto_1d1

    :cond_18e
    const-string v2, "LRight"

    .line 26
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1cd

    const-string v2, "RRight"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_19f

    goto :goto_1cd

    :cond_19f
    const-string v2, "LUp"

    .line 27
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1c9

    const-string v2, "RUp"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1b0

    goto :goto_1c9

    :cond_1b0
    const-string v2, "LDown"

    .line 28
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1c5

    const-string v2, "RDown"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1c1

    goto :goto_1c5

    :cond_1c1
    const p1, 0x7f08008f

    goto :goto_1d4

    :cond_1c5
    :goto_1c5
    const p1, 0x7f08006f

    goto :goto_1d4

    :cond_1c9
    :goto_1c9
    const p1, 0x7f080072

    goto :goto_1d4

    :cond_1cd
    :goto_1cd
    const p1, 0x7f080085

    goto :goto_1d4

    :cond_1d1
    :goto_1d1
    const p1, 0x7f080084

    .line 29
    :goto_1d4
    iget-object v2, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 30
    sget-object v3, Lz/a;->a:Ljava/lang/Object;

    .line 31
    invoke-virtual {v2, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 33
    iget-object p1, p0, Lxyz/aethersx2/android/ControllerBindingPreference;->S:Ljava/lang/String;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    invoke-virtual {p0}, Lxyz/aethersx2/android/ControllerBindingPreference;->T()V

    return-void

    :sswitch_data_1e8
    .sparse-switch
        -0x45d1ec55 -> :sswitch_77
        -0x3b093fad -> :sswitch_6e
        -0x3b064316 -> :sswitch_63
        0x33c150e2 -> :sswitch_58
        0x3c1416e2 -> :sswitch_4d
        0x3c557f0a -> :sswitch_42
    .end sparse-switch

    :pswitch_data_202
    .packed-switch 0x0
        :pswitch_a2
        :pswitch_9d
        :pswitch_98
        :pswitch_93
        :pswitch_8e
        :pswitch_89
    .end packed-switch
.end method

.method public u()V
    .registers 21

    move-object/from16 v0, p0

    .line 1
    iget v1, v0, Lxyz/aethersx2/android/ControllerBindingPreference;->V:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_14b

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 4
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-static {}, Landroid/view/InputDevice;->getDeviceIds()[I

    move-result-object v5

    array-length v6, v5

    const/4 v7, -0x1

    const/4 v8, 0x0

    move v9, v8

    :goto_1e
    if-ge v9, v6, :cond_f6

    aget v11, v5, v9

    .line 6
    invoke-static {v11}, Landroid/view/InputDevice;->getDevice(I)Landroid/view/InputDevice;

    move-result-object v11

    if-eqz v11, :cond_eb

    .line 7
    invoke-static {v11}, Lxyz/aethersx2/android/EmulationSurfaceView;->c(Landroid/view/InputDevice;)Z

    move-result v12

    if-eqz v12, :cond_eb

    .line 8
    invoke-static {v11}, Lxyz/aethersx2/android/EmulationSurfaceView;->e(Landroid/view/InputDevice;)Z

    move-result v12

    if-nez v12, :cond_36

    goto/16 :goto_eb

    .line 9
    :cond_36
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v13, 0x1f

    if-lt v12, v13, :cond_a4

    .line 10
    invoke-virtual {v11}, Landroid/view/InputDevice;->getVibratorManager()Landroid/os/VibratorManager;

    move-result-object v12

    if-eqz v12, :cond_a4

    .line 11
    invoke-virtual {v12}, Landroid/os/VibratorManager;->getVibratorIds()[I

    move-result-object v13

    if-eqz v13, :cond_a4

    .line 12
    array-length v14, v13

    move v15, v8

    move/from16 v16, v15

    :goto_4c
    if-ge v15, v14, :cond_9e

    aget v10, v13, v15

    .line 13
    invoke-virtual {v12, v10}, Landroid/os/VibratorManager;->getVibrator(I)Landroid/os/Vibrator;

    move-result-object v10

    if-eqz v10, :cond_95

    .line 14
    invoke-virtual {v10}, Landroid/os/Vibrator;->hasVibrator()Z

    move-result v18

    if-eqz v18, :cond_95

    move-object/from16 v18, v5

    new-array v5, v2, [Ljava/lang/Object;

    .line 15
    invoke-virtual {v11}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v19

    aput-object v19, v5, v8

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    const/16 v17, 0x1

    aput-object v19, v5, v17

    const-string v2, "%s/Vibrator%d"

    invoke-static {v2, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 16
    invoke-virtual {v0, v2}, Lxyz/aethersx2/android/ControllerBindingPreference;->S(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 17
    iget-object v8, v0, Lxyz/aethersx2/android/ControllerBindingPreference;->T:Ljava/lang/String;

    invoke-static {v8, v5}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_84

    .line 18
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v7

    .line 19
    :cond_84
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    new-instance v2, Landroid/util/Pair;

    invoke-direct {v2, v12, v10}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v16, v16, 0x1

    goto :goto_97

    :cond_95
    move-object/from16 v18, v5

    :goto_97
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v5, v18

    const/4 v2, 0x2

    const/4 v8, 0x0

    goto :goto_4c

    :cond_9e
    move-object/from16 v18, v5

    if-lez v16, :cond_a6

    const/4 v2, 0x0

    goto :goto_a7

    :cond_a4
    move-object/from16 v18, v5

    :cond_a6
    const/4 v2, 0x1

    :goto_a7
    if-eqz v2, :cond_e9

    .line 22
    invoke-virtual {v11}, Landroid/view/InputDevice;->getVibrator()Landroid/os/Vibrator;

    move-result-object v2

    if-eqz v2, :cond_e9

    .line 23
    invoke-virtual {v2}, Landroid/os/Vibrator;->hasVibrator()Z

    move-result v5

    if-eqz v5, :cond_e9

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Object;

    .line 24
    invoke-virtual {v11}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v8

    const/4 v10, 0x0

    aput-object v8, v5, v10

    const-string v8, "%s/Vibrator0"

    invoke-static {v8, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    .line 25
    invoke-virtual {v0, v5}, Lxyz/aethersx2/android/ControllerBindingPreference;->S(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 26
    iget-object v12, v0, Lxyz/aethersx2/android/ControllerBindingPreference;->T:Ljava/lang/String;

    invoke-static {v12, v8}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_d5

    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v7

    .line 28
    :cond_d5
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    invoke-virtual {v11}, Landroid/view/InputDevice;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    new-instance v5, Landroid/util/Pair;

    const/4 v8, 0x0

    invoke-direct {v5, v8, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_ee

    :cond_e9
    const/4 v10, 0x0

    goto :goto_ee

    :cond_eb
    :goto_eb
    move-object/from16 v18, v5

    move v10, v8

    :goto_ee
    add-int/lit8 v9, v9, 0x1

    move v8, v10

    move-object/from16 v5, v18

    const/4 v2, 0x2

    goto/16 :goto_1e

    .line 31
    :cond_f6
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_10a

    .line 32
    iget-object v1, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v2, 0x7f100032

    const/4 v3, 0x1

    .line 33
    invoke-static {v1, v2, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    goto :goto_14a

    .line 34
    :cond_10a
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v2

    new-array v2, v2, [Ljava/lang/String;

    .line 35
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 36
    new-instance v3, Landroidx/appcompat/app/d$a;

    .line 37
    iget-object v5, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 38
    invoke-direct {v3, v5}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    const v5, 0x7f10012c

    .line 39
    invoke-virtual {v3, v5}, Landroidx/appcompat/app/d$a;->h(I)Landroidx/appcompat/app/d$a;

    new-instance v5, Le3/r;

    invoke-direct {v5, v0, v1, v4}, Le3/r;-><init>(Lxyz/aethersx2/android/ControllerBindingPreference;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 40
    iget-object v1, v3, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v2, v1, Landroidx/appcompat/app/AlertController$b;->p:[Ljava/lang/CharSequence;

    .line 41
    iput-object v5, v1, Landroidx/appcompat/app/AlertController$b;->r:Landroid/content/DialogInterface$OnClickListener;

    .line 42
    iput v7, v1, Landroidx/appcompat/app/AlertController$b;->w:I

    const/4 v2, 0x1

    .line 43
    iput-boolean v2, v1, Landroidx/appcompat/app/AlertController$b;->v:Z

    const v1, 0x7f100058

    .line 44
    sget-object v2, Le3/d;->i:Le3/d;

    .line 45
    invoke-virtual {v3, v1, v2}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    const v1, 0x7f100045

    new-instance v2, Le3/q;

    invoke-direct {v2, v0}, Le3/q;-><init>(Lxyz/aethersx2/android/ControllerBindingPreference;)V

    .line 46
    invoke-virtual {v3, v1, v2}, Landroidx/appcompat/app/d$a;->d(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 47
    invoke-virtual {v3}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object v1

    .line 48
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    :goto_14a
    return-void

    .line 49
    :cond_14b
    new-instance v1, Le3/p;

    .line 50
    iget-object v3, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 51
    iget-object v4, v0, Lxyz/aethersx2/android/ControllerBindingPreference;->R:Ljava/lang/String;

    .line 52
    iget-object v5, v0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 53
    iget-object v6, v0, Lxyz/aethersx2/android/ControllerBindingPreference;->T:Ljava/lang/String;

    iget v7, v0, Lxyz/aethersx2/android/ControllerBindingPreference;->V:I

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, Le3/p;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 54
    new-instance v2, Le3/f;

    invoke-direct {v2, v0}, Le3/f;-><init>(Lxyz/aethersx2/android/ControllerBindingPreference;)V

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 55
    invoke-virtual {v1}, Le3/p;->show()V

    return-void
.end method

###### Class e3.r (e3.r)
.class public final synthetic Le3/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:Lxyz/aethersx2/android/ControllerBindingPreference;

.field public final synthetic e:Ljava/util/ArrayList;

.field public final synthetic f:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/ControllerBindingPreference;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/r;->d:Lxyz/aethersx2/android/ControllerBindingPreference;

    iput-object p2, p0, Le3/r;->e:Ljava/util/ArrayList;

    iput-object p3, p0, Le3/r;->f:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 8

    iget-object v0, p0, Le3/r;->d:Lxyz/aethersx2/android/ControllerBindingPreference;

    iget-object v1, p0, Le3/r;->e:Ljava/util/ArrayList;

    iget-object v2, p0, Le3/r;->f:Ljava/util/ArrayList;

    .line 1
    invoke-virtual {v0}, Landroidx/preference/Preference;->k()Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 2
    iget-object v4, v0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 3
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v3, v4, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 4
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 5
    invoke-virtual {v0}, Lxyz/aethersx2/android/ControllerBindingPreference;->T()V

    .line 6
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 7
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/util/Pair;

    const-wide/16 v0, 0x1f4

    const/16 p2, 0xff

    .line 8
    invoke-static {v0, v1, p2}, Landroid/os/VibrationEffect;->createOneShot(JI)Landroid/os/VibrationEffect;

    move-result-object p2

    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_55

    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    if-eqz v0, :cond_55

    .line 10
    check-cast v0, Landroid/os/VibratorManager;

    .line 11
    invoke-static {}, Landroid/os/CombinedVibration;->startParallel()Landroid/os/CombinedVibration$ParallelCombination;

    move-result-object v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroid/os/Vibrator;

    .line 12
    invoke-virtual {p1}, Landroid/os/Vibrator;->getId()I

    move-result p1

    invoke-virtual {v1, p1, p2}, Landroid/os/CombinedVibration$ParallelCombination;->addVibrator(ILandroid/os/VibrationEffect;)Landroid/os/CombinedVibration$ParallelCombination;

    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroid/os/CombinedVibration$ParallelCombination;->combine()Landroid/os/CombinedVibration;

    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Landroid/os/VibratorManager;->vibrate(Landroid/os/CombinedVibration;)V

    goto :goto_5c

    .line 15
    :cond_55
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroid/os/Vibrator;

    invoke-virtual {p1, p2}, Landroid/os/Vibrator;->vibrate(Landroid/os/VibrationEffect;)V

    :goto_5c
    return-void
.end method
