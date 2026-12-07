###### Class e3.f (e3.f)
.class public final synthetic Le3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/AndroidProgressCallback$b;)V
    .registers 3

    const/4 v0, 0x0

    iput v0, p0, Le3/f;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/f;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/ControllerBindingPreference;)V
    .registers 3

    const/4 v0, 0x1

    iput v0, p0, Le3/f;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/f;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/MainActivity;)V
    .registers 3

    const/4 v0, 0x2

    iput v0, p0, Le3/f;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/f;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .registers 3

    iget p1, p0, Le3/f;->d:I

    packed-switch p1, :pswitch_data_26

    goto :goto_1b

    :pswitch_6
    iget-object p1, p0, Le3/f;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/ControllerBindingPreference;

    .line 1
    invoke-virtual {p1}, Lxyz/aethersx2/android/ControllerBindingPreference;->T()V

    return-void

    .line 2
    :pswitch_e
    iget-object p1, p0, Le3/f;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/AndroidProgressCallback$b;

    .line 3
    monitor-enter p1

    .line 4
    :try_start_13
    invoke-virtual {p1}, Ljava/lang/Object;->notify()V

    .line 5
    monitor-exit p1

    return-void

    :catchall_18
    move-exception v0

    monitor-exit p1
    :try_end_1a
    .catchall {:try_start_13 .. :try_end_1a} :catchall_18

    throw v0

    .line 6
    :goto_1b
    iget-object p1, p0, Le3/f;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/MainActivity;

    sget v0, Lxyz/aethersx2/android/MainActivity;->E:I

    .line 7
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void

    nop

    :pswitch_data_26
    .packed-switch 0x0
        :pswitch_e
        :pswitch_6
    .end packed-switch
.end method
