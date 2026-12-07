###### Class e3.d0 (e3.d0)
.class public final synthetic Le3/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/EmulationActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity;I)V
    .registers 4

    iput p2, p0, Le3/d0;->d:I

    const/4 v0, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/d0;->e:Lxyz/aethersx2/android/EmulationActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 4

    iget v0, p0, Le3/d0;->d:I

    packed-switch v0, :pswitch_data_20

    goto :goto_e

    :pswitch_6
    iget-object v0, p0, Le3/d0;->e:Lxyz/aethersx2/android/EmulationActivity;

    sget v1, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 1
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    return-void

    .line 2
    :goto_e
    iget-object v0, p0, Le3/d0;->e:Lxyz/aethersx2/android/EmulationActivity;

    sget v1, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->n:I

    .line 3
    iget-boolean v1, v0, Lxyz/aethersx2/android/EmulationActivity;->A:Z

    xor-int/lit8 v2, v1, 0x1

    if-ne v1, v2, :cond_19

    goto :goto_1e

    .line 4
    :cond_19
    iput-boolean v2, v0, Lxyz/aethersx2/android/EmulationActivity;->A:Z

    .line 5
    invoke-virtual {v0}, Lxyz/aethersx2/android/EmulationActivity;->B()V

    :goto_1e
    return-void

    nop

    :pswitch_data_20
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method
