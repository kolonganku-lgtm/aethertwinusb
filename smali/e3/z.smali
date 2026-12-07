###### Class e3.z (e3.z)
.class public final synthetic Le3/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity;Z)V
    .registers 4

    const/4 v0, 0x0

    iput v0, p0, Le3/z;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/z;->e:Ljava/lang/Object;

    iput-boolean p2, p0, Le3/z;->f:Z

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/SettingsActivity;Z)V
    .registers 4

    const/4 v0, 0x1

    iput v0, p0, Le3/z;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/z;->e:Ljava/lang/Object;

    iput-boolean p2, p0, Le3/z;->f:Z

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 8

    iget p1, p0, Le3/z;->d:I

    const/4 v0, 0x1

    packed-switch p1, :pswitch_data_e6

    goto/16 :goto_c4

    :pswitch_8
    iget-object p1, p0, Le3/z;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/EmulationActivity;

    iget-boolean v1, p0, Le3/z;->f:Z

    sget v2, Lxyz/aethersx2/android/EmulationActivity;->D:I

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p2, :cond_a0

    const/4 v2, 0x2

    if-eq p2, v0, :cond_6e

    const/4 v3, 0x4

    const/4 v4, 0x3

    if-eq p2, v2, :cond_3f

    if-eq p2, v4, :cond_27

    if-eq p2, v3, :cond_22

    goto/16 :goto_c3

    .line 1
    :cond_22
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    goto/16 :goto_c3

    :cond_27
    xor-int/lit8 p2, v1, 0x1

    .line 2
    iget-object v0, p1, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "EmuCore/EnableCheats"

    .line 3
    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 4
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 5
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->applySettings()V

    .line 6
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    goto/16 :goto_c3

    .line 7
    :cond_3f
    new-instance p2, Landroidx/appcompat/app/d$a;

    invoke-direct {p2, p1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    const v0, 0x7f10003e

    .line 8
    invoke-virtual {p2, v0}, Landroidx/appcompat/app/d$a;->h(I)Landroidx/appcompat/app/d$a;

    const v0, 0x7f100112

    .line 9
    invoke-virtual {p2, v0}, Landroidx/appcompat/app/d$a;->b(I)Landroidx/appcompat/app/d$a;

    const v0, 0x7f10005f

    new-instance v1, Le3/a0;

    invoke-direct {v1, p1, v4}, Le3/a0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    .line 10
    invoke-virtual {p2, v0, v1}, Landroidx/appcompat/app/d$a;->e(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    const v0, 0x7f10005b

    new-instance v1, Le3/a0;

    invoke-direct {v1, p1, v3}, Le3/a0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    .line 11
    invoke-virtual {p2, v0, v1}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 12
    invoke-virtual {p2}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    goto :goto_c3

    .line 13
    :cond_6e
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getGameInfo()Le3/l0;

    move-result-object p2

    if-eqz p2, :cond_79

    .line 14
    invoke-virtual {p2}, Le3/l0;->a()Ljava/nio/file/Path;

    move-result-object p2

    goto :goto_7a

    :cond_79
    const/4 p2, 0x0

    :goto_7a
    if-nez p2, :cond_87

    const p2, 0x7f100116

    .line 15
    invoke-static {p1, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_c3

    .line 16
    :cond_87
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    .line 17
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lxyz/aethersx2/android/FileEditorActivity;

    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 18
    invoke-interface {p2}, Ljava/nio/file/Path;->toFile()Ljava/io/File;

    move-result-object p2

    invoke-static {p2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 19
    invoke-virtual {p1, v0, v2}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    goto :goto_c3

    .line 20
    :cond_a0
    new-instance p2, Le3/b;

    invoke-direct {p2}, Le3/b;-><init>()V

    .line 21
    new-instance v1, Le3/b0;

    invoke-direct {v1, p1, v0}, Le3/b0;-><init>(Lxyz/aethersx2/android/EmulationActivity;I)V

    .line 22
    iput-object v1, p2, Le3/b;->n0:Landroid/content/DialogInterface$OnDismissListener;

    .line 23
    iget-object v0, p2, Landroidx/fragment/app/l;->i0:Landroid/app/Dialog;

    if-eqz v0, :cond_b3

    .line 24
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 25
    :cond_b3
    new-instance v0, Le3/n;

    invoke-direct {v0, p1}, Le3/n;-><init>(Lxyz/aethersx2/android/EmulationActivity;)V

    .line 26
    iput-object v0, p2, Le3/b;->o0:Landroid/view/View$OnClickListener;

    .line 27
    invoke-virtual {p1}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object p1

    const-string v0, "fragment_add_patch_code"

    invoke-virtual {p2, p1, v0}, Landroidx/fragment/app/l;->u0(Landroidx/fragment/app/b0;Ljava/lang/String;)V

    :goto_c3
    return-void

    .line 28
    :goto_c4
    iget-object p1, p0, Le3/z;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/SettingsActivity;

    iget-boolean p2, p0, Le3/z;->f:Z

    sget v1, Lxyz/aethersx2/android/SettingsActivity;->t:I

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    invoke-static {p2}, Lxyz/aethersx2/android/NativeLibrary;->setDefaultSettings(Z)V

    if-eqz p2, :cond_d8

    const p2, 0x7f100122

    goto :goto_db

    :cond_d8
    const p2, 0x7f10011f

    .line 30
    :goto_db
    invoke-static {p1, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p2

    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    .line 31
    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    return-void

    :pswitch_data_e6
    .packed-switch 0x0
        :pswitch_8
    .end packed-switch
.end method
