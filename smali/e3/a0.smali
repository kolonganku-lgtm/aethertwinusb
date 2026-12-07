###### Class e3.a0 (e3.a0)
.class public final synthetic Le3/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/EmulationActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity;I)V
    .registers 4

    iput p2, p0, Le3/a0;->d:I

    const/4 v0, 0x1

    if-eq p2, v0, :cond_9

    const/4 v0, 0x2

    if-eq p2, v0, :cond_9

    const/4 v0, 0x3

    :cond_9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/a0;->e:Lxyz/aethersx2/android/EmulationActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 5

    iget p1, p0, Le3/a0;->d:I

    packed-switch p1, :pswitch_data_5c

    goto :goto_53

    :pswitch_6
    iget-object p1, p0, Le3/a0;->e:Lxyz/aethersx2/android/EmulationActivity;

    sget p2, Lxyz/aethersx2/android/EmulationActivity;->D:I

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->deletePatches()Z

    move-result p2

    const/4 v0, 0x1

    if-eqz p2, :cond_21

    const-string p2, "Successfully deleted patches."

    .line 2
    invoke-static {p1, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p2

    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    .line 3
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->reloadPatches()V

    goto :goto_2a

    :cond_21
    const-string p2, "Failed to delete patches."

    .line 4
    invoke-static {p1, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p2

    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    .line 5
    :goto_2a
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    return-void

    .line 6
    :pswitch_2e
    iget-object p1, p0, Le3/a0;->e:Lxyz/aethersx2/android/EmulationActivity;

    .line 7
    iget-object p2, p1, Lxyz/aethersx2/android/EmulationActivity;->t:Landroid/content/SharedPreferences;

    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const/4 v0, 0x0

    const-string v1, "UI/DisplayPatchCodeWarning"

    .line 8
    invoke-interface {p2, v1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 9
    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 10
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->z()V

    return-void

    .line 11
    :pswitch_43
    iget-object p1, p0, Le3/a0;->e:Lxyz/aethersx2/android/EmulationActivity;

    sget p2, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 12
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    return-void

    .line 13
    :pswitch_4b
    iget-object p1, p0, Le3/a0;->e:Lxyz/aethersx2/android/EmulationActivity;

    sget p2, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 14
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->z()V

    return-void

    .line 15
    :goto_53
    iget-object p1, p0, Le3/a0;->e:Lxyz/aethersx2/android/EmulationActivity;

    sget p2, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 16
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    return-void

    nop

    :pswitch_data_5c
    .packed-switch 0x0
        :pswitch_4b
        :pswitch_43
        :pswitch_2e
        :pswitch_6
    .end packed-switch
.end method
