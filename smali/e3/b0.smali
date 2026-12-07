###### Class e3.b0 (e3.b0)
.class public final synthetic Le3/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/EmulationActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity;I)V
    .registers 3

    iput p2, p0, Le3/b0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/b0;->e:Lxyz/aethersx2/android/EmulationActivity;

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .registers 3

    iget p1, p0, Le3/b0;->d:I

    packed-switch p1, :pswitch_data_16

    goto :goto_e

    :pswitch_6
    iget-object p1, p0, Le3/b0;->e:Lxyz/aethersx2/android/EmulationActivity;

    sget v0, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 1
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    return-void

    .line 2
    :goto_e
    iget-object p1, p0, Le3/b0;->e:Lxyz/aethersx2/android/EmulationActivity;

    sget v0, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 3
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    return-void

    :pswitch_data_16
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method
