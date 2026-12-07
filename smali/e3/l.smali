###### Class e3.l (e3.l)
.class public final synthetic Le3/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/MainActivity;Ljava/lang/StringBuilder;)V
    .registers 4

    const/4 v0, 0x1

    iput v0, p0, Le3/l;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/l;->e:Ljava/lang/Object;

    iput-object p2, p0, Le3/l;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/MemoryCardNamePreference;Ljava/util/ArrayList;)V
    .registers 4

    const/4 v0, 0x2

    iput v0, p0, Le3/l;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/l;->e:Ljava/lang/Object;

    iput-object p2, p0, Le3/l;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/SaveStateManagerActivity$a;Lxyz/aethersx2/android/h;)V
    .registers 4

    const/4 v0, 0x3

    iput v0, p0, Le3/l;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/l;->e:Ljava/lang/Object;

    iput-object p2, p0, Le3/l;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/a;Ljava/util/ArrayList;)V
    .registers 4

    const/4 v0, 0x0

    iput v0, p0, Le3/l;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/l;->e:Ljava/lang/Object;

    iput-object p2, p0, Le3/l;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 19

    move-object/from16 v0, p0

    move/from16 v1, p2

    iget v2, v0, Le3/l;->d:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    packed-switch v2, :pswitch_data_4fc

    goto/16 :goto_4bb

    :pswitch_d
    iget-object v2, v0, Le3/l;->e:Ljava/lang/Object;

    check-cast v2, Lxyz/aethersx2/android/MemoryCardNamePreference;

    iget-object v3, v0, Le3/l;->f:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 2
    invoke-virtual {v2}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v3

    if-eqz v3, :cond_2d

    .line 3
    iget-object v4, v2, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 4
    invoke-virtual {v3, v4, v1}, Lx0/e;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {v2}, Landroidx/preference/Preference;->o()V

    goto :goto_43

    .line 6
    :cond_2d
    invoke-virtual {v2}, Landroidx/preference/Preference;->k()Landroid/content/SharedPreferences;

    move-result-object v3

    if-eqz v3, :cond_43

    .line 7
    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 8
    iget-object v4, v2, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 9
    invoke-interface {v3, v4, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 10
    invoke-virtual {v2}, Landroidx/preference/Preference;->o()V

    .line 11
    :cond_43
    :goto_43
    invoke-interface/range {p1 .. p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void

    .line 12
    :pswitch_47
    iget-object v1, v0, Le3/l;->e:Ljava/lang/Object;

    check-cast v1, Lxyz/aethersx2/android/MainActivity;

    iget-object v2, v0, Le3/l;->f:Ljava/lang/Object;

    check-cast v2, Ljava/lang/StringBuilder;

    sget v3, Lxyz/aethersx2/android/MainActivity;->E:I

    const-string v3, "clipboard"

    .line 13
    invoke-virtual {v1, v3}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/ClipboardManager;

    if-eqz v1, :cond_64

    const-string v3, "App Version"

    .line 14
    invoke-static {v3, v2}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    :cond_64
    return-void

    .line 15
    :pswitch_65
    iget-object v2, v0, Le3/l;->e:Ljava/lang/Object;

    check-cast v2, Lxyz/aethersx2/android/a;

    iget-object v5, v0, Le3/l;->f:Ljava/lang/Object;

    check-cast v5, Ljava/util/ArrayList;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/InputDevice;

    .line 17
    iget-object v5, v2, Lxyz/aethersx2/android/a;->a:Landroid/content/Context;

    invoke-static {v5}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v5

    iput-object v5, v2, Lxyz/aethersx2/android/a;->e:Landroid/content/SharedPreferences;

    .line 18
    invoke-interface {v5}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v5

    iput-object v5, v2, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    .line 19
    iput-object v1, v2, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    new-array v1, v4, [Ljava/lang/Object;

    .line 20
    iget v5, v2, Lxyz/aethersx2/android/a;->b:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    aput-object v5, v1, v3

    const-string v5, "Pad%d/"

    invoke-static {v5, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v2, Lxyz/aethersx2/android/a;->g:Ljava/lang/String;

    .line 21
    iget-object v1, v2, Lxyz/aethersx2/android/a;->e:Landroid/content/SharedPreferences;

    iget v5, v2, Lxyz/aethersx2/android/a;->b:I

    invoke-static {v1, v5}, Lxyz/aethersx2/android/b;->r0(Landroid/content/SharedPreferences;I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v2, Lxyz/aethersx2/android/a;->h:Ljava/lang/String;

    .line 22
    invoke-static {v1}, Lxyz/aethersx2/android/NativeLibrary;->getPadBindNames(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    const/4 v5, 0x0

    const/4 v6, 0x2

    if-eqz v1, :cond_365

    .line 23
    array-length v7, v1

    if-nez v7, :cond_af

    goto/16 :goto_365

    .line 24
    :cond_af
    array-length v7, v1

    move v8, v3

    :goto_b1
    if-ge v8, v7, :cond_36c

    aget-object v9, v1, v8

    .line 25
    invoke-static {v9}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    move-result v10

    const/4 v11, -0x1

    const/16 v13, 0x14

    const/16 v14, 0x15

    const/16 v15, 0x16

    const/4 v12, 0x3

    sparse-switch v10, :sswitch_data_506

    :goto_c7
    move v10, v11

    goto/16 :goto_20a

    :sswitch_ca
    const-string v10, "Circle"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_d3

    goto :goto_c7

    :cond_d3
    const/16 v10, 0x18

    goto/16 :goto_20a

    :sswitch_d7
    const-string v10, "Analog"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_e0

    goto :goto_c7

    :cond_e0
    const/16 v10, 0x17

    goto/16 :goto_20a

    :sswitch_e4
    const-string v10, "Triangle"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_ed

    goto :goto_c7

    :cond_ed
    move v10, v15

    goto/16 :goto_20a

    :sswitch_f0
    const-string v10, "Start"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_f9

    goto :goto_c7

    :cond_f9
    move v10, v14

    goto/16 :goto_20a

    :sswitch_fc
    const-string v10, "Right"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_105

    goto :goto_c7

    :cond_105
    move v10, v13

    goto/16 :goto_20a

    :sswitch_108
    const-string v10, "RLeft"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_111

    goto :goto_c7

    :cond_111
    const/16 v10, 0x13

    goto/16 :goto_20a

    :sswitch_115
    const-string v10, "RDown"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_11e

    goto :goto_c7

    :cond_11e
    const/16 v10, 0x12

    goto/16 :goto_20a

    :sswitch_122
    const-string v10, "LLeft"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_12b

    goto :goto_c7

    :cond_12b
    const/16 v10, 0x11

    goto/16 :goto_20a

    :sswitch_12f
    const-string v10, "LDown"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_138

    goto :goto_c7

    :cond_138
    const/16 v10, 0x10

    goto/16 :goto_20a

    :sswitch_13c
    const-string v10, "Cross"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_145

    goto :goto_c7

    :cond_145
    const/16 v10, 0xf

    goto/16 :goto_20a

    :sswitch_149
    const-string v10, "Left"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_153

    goto/16 :goto_c7

    :cond_153
    const/16 v10, 0xe

    goto/16 :goto_20a

    :sswitch_157
    const-string v10, "Down"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_161

    goto/16 :goto_c7

    :cond_161
    const/16 v10, 0xd

    goto/16 :goto_20a

    :sswitch_165
    const-string v10, "RUp"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_16f

    goto/16 :goto_c7

    :cond_16f
    const/16 v10, 0xc

    goto/16 :goto_20a

    :sswitch_173
    const-string v10, "LUp"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_17d

    goto/16 :goto_c7

    :cond_17d
    const/16 v10, 0xb

    goto/16 :goto_20a

    :sswitch_181
    const-string v10, "Up"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_18b

    goto/16 :goto_c7

    :cond_18b
    const/16 v10, 0xa

    goto/16 :goto_20a

    :sswitch_18f
    const-string v10, "R3"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_199

    goto/16 :goto_c7

    :cond_199
    const/16 v10, 0x9

    goto/16 :goto_20a

    :sswitch_19d
    const-string v10, "R2"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1a7

    goto/16 :goto_c7

    :cond_1a7
    const/16 v10, 0x8

    goto/16 :goto_20a

    :sswitch_1ab
    const-string v10, "R1"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1b5

    goto/16 :goto_c7

    :cond_1b5
    const/4 v10, 0x7

    goto :goto_20a

    :sswitch_1b7
    const-string v10, "L3"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1c1

    goto/16 :goto_c7

    :cond_1c1
    const/4 v10, 0x6

    goto :goto_20a

    :sswitch_1c3
    const-string v10, "L2"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1cd

    goto/16 :goto_c7

    :cond_1cd
    const/4 v10, 0x5

    goto :goto_20a

    :sswitch_1cf
    const-string v10, "L1"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1d9

    goto/16 :goto_c7

    :cond_1d9
    const/4 v10, 0x4

    goto :goto_20a

    :sswitch_1db
    const-string v10, "Square"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1e5

    goto/16 :goto_c7

    :cond_1e5
    move v10, v12

    goto :goto_20a

    :sswitch_1e7
    const-string v10, "Select"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1f1

    goto/16 :goto_c7

    :cond_1f1
    move v10, v6

    goto :goto_20a

    :sswitch_1f3
    const-string v10, "RRight"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1fd

    goto/16 :goto_c7

    :cond_1fd
    move v10, v4

    goto :goto_20a

    :sswitch_1ff
    const-string v10, "LRight"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_209

    goto/16 :goto_c7

    :cond_209
    move v10, v3

    :goto_20a
    packed-switch v10, :pswitch_data_56c

    new-array v10, v4, [Ljava/lang/Object;

    aput-object v9, v10, v3

    const-string v9, "Binding \'%s\' not supported by auto mapping."

    .line 26
    invoke-virtual {v2, v9, v10}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_361

    :pswitch_218
    new-array v10, v4, [I

    const/16 v11, 0x61

    aput v11, v10, v3

    .line 27
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_223
    new-array v10, v4, [I

    const/16 v11, 0x6e

    aput v11, v10, v3

    .line 28
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_22e
    new-array v10, v4, [I

    const/16 v11, 0x64

    aput v11, v10, v3

    .line 29
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_239
    new-array v10, v4, [I

    const/16 v11, 0x6c

    aput v11, v10, v3

    .line 30
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_244
    new-array v10, v4, [I

    aput v15, v10, v3

    new-array v11, v4, [[I

    new-array v12, v6, [I

    .line 31
    fill-array-data v12, :array_5a2

    aput-object v12, v11, v3

    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_256
    new-array v10, v6, [I

    .line 32
    fill-array-data v10, :array_5aa

    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->a(Ljava/lang/String;[II)V

    goto/16 :goto_361

    :pswitch_260
    new-array v10, v6, [I

    .line 33
    fill-array-data v10, :array_5b2

    invoke-virtual {v2, v9, v10, v4}, Lxyz/aethersx2/android/a;->a(Ljava/lang/String;[II)V

    goto/16 :goto_361

    :pswitch_26a
    new-array v10, v4, [I

    aput v3, v10, v3

    .line 34
    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->a(Ljava/lang/String;[II)V

    goto/16 :goto_361

    :pswitch_273
    new-array v10, v4, [I

    aput v4, v10, v3

    .line 35
    invoke-virtual {v2, v9, v10, v4}, Lxyz/aethersx2/android/a;->a(Ljava/lang/String;[II)V

    goto/16 :goto_361

    :pswitch_27c
    new-array v10, v4, [I

    const/16 v11, 0x60

    aput v11, v10, v3

    .line 36
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_287
    new-array v10, v4, [I

    aput v14, v10, v3

    new-array v11, v4, [[I

    new-array v12, v6, [I

    .line 37
    fill-array-data v12, :array_5ba

    aput-object v12, v11, v3

    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_299
    new-array v10, v4, [I

    aput v13, v10, v3

    new-array v11, v4, [[I

    new-array v12, v6, [I

    .line 38
    fill-array-data v12, :array_5c2

    aput-object v12, v11, v3

    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_2ab
    new-array v10, v6, [I

    .line 39
    fill-array-data v10, :array_5ca

    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->a(Ljava/lang/String;[II)V

    goto/16 :goto_361

    :pswitch_2b5
    new-array v10, v4, [I

    aput v4, v10, v3

    .line 40
    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->a(Ljava/lang/String;[II)V

    goto/16 :goto_361

    :pswitch_2be
    new-array v10, v4, [I

    const/16 v11, 0x13

    aput v11, v10, v3

    new-array v11, v4, [[I

    new-array v12, v6, [I

    .line 41
    fill-array-data v12, :array_5d2

    aput-object v12, v11, v3

    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_2d2
    new-array v10, v4, [I

    const/16 v11, 0x6b

    aput v11, v10, v3

    .line 42
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto/16 :goto_361

    :pswitch_2dd
    new-array v10, v4, [I

    const/16 v11, 0x69

    aput v11, v10, v3

    new-array v11, v12, [[I

    new-array v12, v6, [I

    .line 43
    fill-array-data v12, :array_5da

    aput-object v12, v11, v3

    new-array v12, v6, [I

    fill-array-data v12, :array_5e2

    aput-object v12, v11, v4

    new-array v12, v6, [I

    fill-array-data v12, :array_5ea

    aput-object v12, v11, v6

    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto :goto_361

    :pswitch_2fe
    new-array v10, v4, [I

    const/16 v11, 0x67

    aput v11, v10, v3

    .line 44
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto :goto_361

    :pswitch_308
    new-array v10, v4, [I

    const/16 v11, 0x6a

    aput v11, v10, v3

    .line 45
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto :goto_361

    :pswitch_312
    new-array v10, v4, [I

    const/16 v11, 0x68

    aput v11, v10, v3

    new-array v11, v12, [[I

    new-array v12, v6, [I

    .line 46
    fill-array-data v12, :array_5f2

    aput-object v12, v11, v3

    new-array v12, v6, [I

    fill-array-data v12, :array_5fa

    aput-object v12, v11, v4

    new-array v12, v6, [I

    fill-array-data v12, :array_602

    aput-object v12, v11, v6

    invoke-virtual {v2, v9, v10, v11}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto :goto_361

    :pswitch_333
    new-array v10, v4, [I

    const/16 v11, 0x66

    aput v11, v10, v3

    .line 47
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto :goto_361

    :pswitch_33d
    new-array v10, v4, [I

    const/16 v11, 0x63

    aput v11, v10, v3

    .line 48
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto :goto_361

    :pswitch_347
    new-array v10, v4, [I

    const/16 v11, 0x6d

    aput v11, v10, v3

    .line 49
    invoke-virtual {v2, v9, v10, v5}, Lxyz/aethersx2/android/a;->b(Ljava/lang/String;[I[[I)V

    goto :goto_361

    :pswitch_351
    new-array v10, v6, [I

    .line 50
    fill-array-data v10, :array_60a

    invoke-virtual {v2, v9, v10, v4}, Lxyz/aethersx2/android/a;->a(Ljava/lang/String;[II)V

    goto :goto_361

    :pswitch_35a
    new-array v10, v4, [I

    aput v3, v10, v3

    .line 51
    invoke-virtual {v2, v9, v10, v4}, Lxyz/aethersx2/android/a;->a(Ljava/lang/String;[II)V

    :goto_361
    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_b1

    :cond_365
    :goto_365
    new-array v1, v3, [Ljava/lang/Object;

    const-string v7, "No bindings to bind."

    .line 52
    invoke-virtual {v2, v7, v1}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 53
    :cond_36c
    iget-object v1, v2, Lxyz/aethersx2/android/a;->h:Ljava/lang/String;

    invoke-static {v1}, Lxyz/aethersx2/android/NativeLibrary;->getPadVibrationCapabilities(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_37d

    new-array v1, v3, [Ljava/lang/Object;

    const-string v3, "No vibration motors to bind."

    .line 54
    invoke-virtual {v2, v3, v1}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_495

    .line 55
    :cond_37d
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 56
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x1f

    if-lt v8, v9, :cond_3ca

    .line 57
    iget-object v8, v2, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v8}, Landroid/view/InputDevice;->getVibratorManager()Landroid/os/VibratorManager;

    move-result-object v8

    if-eqz v8, :cond_3ca

    .line 58
    invoke-virtual {v8}, Landroid/os/VibratorManager;->getVibratorIds()[I

    move-result-object v9

    if-eqz v9, :cond_3ca

    .line 59
    array-length v10, v9

    move v11, v3

    move v12, v4

    :goto_399
    if-ge v11, v10, :cond_3cb

    aget v13, v9, v11

    .line 60
    invoke-virtual {v8, v13}, Landroid/os/VibratorManager;->getVibrator(I)Landroid/os/Vibrator;

    move-result-object v13

    if-eqz v13, :cond_3c7

    .line 61
    invoke-virtual {v13}, Landroid/os/Vibrator;->hasVibrator()Z

    move-result v13

    if-eqz v13, :cond_3c7

    new-array v12, v6, [Ljava/lang/Object;

    .line 62
    iget-object v13, v2, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v13}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v13

    aput-object v13, v12, v3

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v13

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    aput-object v13, v12, v4

    const-string v13, "%s/Vibrator%d"

    invoke-static {v13, v12}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v12, v3

    :cond_3c7
    add-int/lit8 v11, v11, 0x1

    goto :goto_399

    :cond_3ca
    move v12, v4

    :cond_3cb
    if-eqz v12, :cond_3ee

    .line 63
    iget-object v8, v2, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v8}, Landroid/view/InputDevice;->getVibrator()Landroid/os/Vibrator;

    move-result-object v8

    if-eqz v8, :cond_3ee

    .line 64
    invoke-virtual {v8}, Landroid/os/Vibrator;->hasVibrator()Z

    move-result v8

    if-eqz v8, :cond_3ee

    new-array v8, v4, [Ljava/lang/Object;

    .line 65
    iget-object v9, v2, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v9}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v9

    aput-object v9, v8, v3

    const-string v9, "%s/Vibrator0"

    invoke-static {v9, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    :cond_3ee
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_3fd

    new-array v1, v3, [Ljava/lang/Object;

    const-string v3, "No vibrators found."

    .line 67
    invoke-virtual {v2, v3, v1}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_495

    :cond_3fd
    new-array v8, v4, [Ljava/lang/Object;

    .line 68
    iget-object v9, v2, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v9}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v9

    aput-object v9, v8, v3

    const-string v9, "Binding vibration to device \'%s\'."

    invoke-virtual {v2, v9, v8}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    if-ne v1, v4, :cond_47c

    .line 69
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v1

    const-string v6, "%sSmallMotor"

    const-string v8, "%sLargeMotor"

    if-le v1, v4, :cond_44a

    new-array v1, v3, [Ljava/lang/Object;

    const-string v9, "Binding large/small motors separately"

    .line 70
    invoke-virtual {v2, v9, v1}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 71
    iget-object v1, v2, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    new-array v9, v4, [Ljava/lang/Object;

    iget-object v10, v2, Lxyz/aethersx2/android/a;->g:Ljava/lang/String;

    aput-object v10, v9, v3

    invoke-static {v8, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v1, v8, v9}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 72
    iget-object v1, v2, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    new-array v8, v4, [Ljava/lang/Object;

    iget-object v9, v2, Lxyz/aethersx2/android/a;->g:Ljava/lang/String;

    aput-object v9, v8, v3

    invoke-static {v6, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1, v6, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_495

    :cond_44a
    new-array v1, v3, [Ljava/lang/Object;

    const-string v9, "Combining motors bindings"

    .line 73
    invoke-virtual {v2, v9, v1}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 74
    iget-object v1, v2, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    new-array v9, v4, [Ljava/lang/Object;

    iget-object v10, v2, Lxyz/aethersx2/android/a;->g:Ljava/lang/String;

    aput-object v10, v9, v3

    invoke-static {v8, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v1, v8, v9}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 75
    iget-object v1, v2, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    new-array v8, v4, [Ljava/lang/Object;

    iget-object v9, v2, Lxyz/aethersx2/android/a;->g:Ljava/lang/String;

    aput-object v9, v8, v3

    invoke-static {v6, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1, v6, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_495

    :cond_47c
    if-ne v1, v6, :cond_495

    .line 76
    iget-object v1, v2, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    new-array v6, v4, [Ljava/lang/Object;

    iget-object v8, v2, Lxyz/aethersx2/android/a;->g:Ljava/lang/String;

    aput-object v8, v6, v3

    const-string v8, "%sMotor"

    invoke-static {v8, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1, v6, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 77
    :cond_495
    :goto_495
    iget-object v1, v2, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 78
    iput-object v5, v2, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    .line 79
    iget-object v1, v2, Lxyz/aethersx2/android/a;->a:Landroid/content/Context;

    const v3, 0x7f100041

    invoke-static {v1, v3, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 80
    iget-object v1, v2, Lxyz/aethersx2/android/a;->c:Lxyz/aethersx2/android/a$a;

    if-eqz v1, :cond_4ba

    .line 81
    check-cast v1, Le3/u;

    iget-object v2, v1, Le3/u;->a:Lxyz/aethersx2/android/b$a;

    iget-object v1, v1, Le3/u;->b:Landroidx/preference/ListPreference;

    .line 82
    invoke-virtual {v2}, Lxyz/aethersx2/android/b$a;->y0()V

    .line 83
    iget-object v1, v1, Landroidx/preference/ListPreference;->Z:Ljava/lang/String;

    .line 84
    invoke-virtual {v2, v1}, Lxyz/aethersx2/android/b$a;->x0(Ljava/lang/String;)V

    :cond_4ba
    return-void

    .line 85
    :goto_4bb
    iget-object v1, v0, Le3/l;->e:Ljava/lang/Object;

    check-cast v1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;

    iget-object v2, v0, Le3/l;->f:Ljava/lang/Object;

    check-cast v2, Lxyz/aethersx2/android/h;

    .line 86
    iget-object v5, v1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->e:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v5

    if-eqz v2, :cond_4fb

    if-gez v5, :cond_4ce

    goto :goto_4fb

    .line 87
    :cond_4ce
    new-instance v6, Ljava/io/File;

    iget-object v2, v2, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    invoke-direct {v6, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 88
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_4e2

    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    move-result v2

    if-eqz v2, :cond_4e2

    move v3, v4

    :cond_4e2
    if-nez v3, :cond_4f1

    .line 89
    iget-object v1, v1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->c:Lxyz/aethersx2/android/SaveStateManagerActivity;

    const v2, 0x7f100128

    invoke-static {v1, v2, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    goto :goto_4fb

    .line 90
    :cond_4f1
    iget-object v2, v1, Lxyz/aethersx2/android/SaveStateManagerActivity$a;->e:Ljava/util/List;

    invoke-interface {v2, v5}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 91
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {v1, v5, v4}, Landroidx/recyclerview/widget/RecyclerView$f;->d(II)V

    :cond_4fb
    :goto_4fb
    return-void

    :pswitch_data_4fc
    .packed-switch 0x0
        :pswitch_65
        :pswitch_47
        :pswitch_d
    .end packed-switch

    :sswitch_data_506
    .sparse-switch
        -0x799aded0 -> :sswitch_1ff
        -0x6f5dcb16 -> :sswitch_1f3
        -0x6c9bdee4 -> :sswitch_1e7
        -0x6beebac3 -> :sswitch_1db
        0x965 -> :sswitch_1cf
        0x966 -> :sswitch_1c3
        0x967 -> :sswitch_1b7
        0xa1f -> :sswitch_1ab
        0xa20 -> :sswitch_19d
        0xa21 -> :sswitch_18f
        0xabb -> :sswitch_181
        0x12807 -> :sswitch_173
        0x13e8d -> :sswitch_165
        0x2098c2 -> :sswitch_157
        0x241427 -> :sswitch_149
        0x3e5a820 -> :sswitch_13c
        0x44f930e -> :sswitch_12f
        0x4530e73 -> :sswitch_122
        0x4a42014 -> :sswitch_115
        0x4a79b79 -> :sswitch_108
        0x4b4d1fc -> :sswitch_fc
        0x4c7d442 -> :sswitch_f0
        0x5d206e28 -> :sswitch_e4
        0x7526d510 -> :sswitch_d7
        0x7851a8f0 -> :sswitch_ca
    .end sparse-switch

    :pswitch_data_56c
    .packed-switch 0x0
        :pswitch_35a
        :pswitch_351
        :pswitch_347
        :pswitch_33d
        :pswitch_333
        :pswitch_312
        :pswitch_308
        :pswitch_2fe
        :pswitch_2dd
        :pswitch_2d2
        :pswitch_2be
        :pswitch_2b5
        :pswitch_2ab
        :pswitch_299
        :pswitch_287
        :pswitch_27c
        :pswitch_273
        :pswitch_26a
        :pswitch_260
        :pswitch_256
        :pswitch_244
        :pswitch_239
        :pswitch_22e
        :pswitch_223
        :pswitch_218
    .end packed-switch

    :array_5a2
    .array-data 4
        0xf
        0x1
    .end array-data

    :array_5aa
    .array-data 4
        0xb
        0xc
    .end array-data

    :array_5b2
    .array-data 4
        0xe
        0xd
    .end array-data

    :array_5ba
    .array-data 4
        0xf
        -0x1
    .end array-data

    :array_5c2
    .array-data 4
        0x10
        0x1
    .end array-data

    :array_5ca
    .array-data 4
        0xe
        0xd
    .end array-data

    :array_5d2
    .array-data 4
        0x10
        -0x1
    .end array-data

    :array_5da
    .array-data 4
        0x16
        0x1
    .end array-data

    :array_5e2
    .array-data 4
        0x12
        0x1
    .end array-data

    :array_5ea
    .array-data 4
        0xe
        0x1
    .end array-data

    :array_5f2
    .array-data 4
        0x17
        0x1
    .end array-data

    :array_5fa
    .array-data 4
        0x11
        0x1
    .end array-data

    :array_602
    .array-data 4
        0xb
        0x1
    .end array-data

    :array_60a
    .array-data 4
        0xb
        0xc
    .end array-data
.end method
