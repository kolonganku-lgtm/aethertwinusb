###### Class e3.g (e3.g)
.class public final synthetic Le3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroid/os/Vibrator;I)V
    .registers 4

    const/4 v0, 0x2

    iput v0, p0, Le3/g;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/g;->e:Ljava/lang/Object;

    iput p2, p0, Le3/g;->f:I

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/AndroidProgressCallback;II)V
    .registers 4

    iput p3, p0, Le3/g;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/g;->e:Ljava/lang/Object;

    iput p2, p0, Le3/g;->f:I

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 4

    iget v0, p0, Le3/g;->d:I

    packed-switch v0, :pswitch_data_2e

    goto :goto_24

    :pswitch_6
    iget-object v0, p0, Le3/g;->e:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/AndroidProgressCallback;

    iget v1, p0, Le3/g;->f:I

    .line 1
    iget-object v2, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->b:Landroid/app/ProgressDialog;

    invoke-virtual {v2, v1}, Landroid/app/ProgressDialog;->setProgress(I)V

    .line 2
    invoke-virtual {v0}, Lxyz/aethersx2/android/AndroidProgressCallback;->a()V

    return-void

    .line 3
    :pswitch_15
    iget-object v0, p0, Le3/g;->e:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/AndroidProgressCallback;

    iget v1, p0, Le3/g;->f:I

    .line 4
    iget-object v2, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->b:Landroid/app/ProgressDialog;

    invoke-virtual {v2, v1}, Landroid/app/ProgressDialog;->setMax(I)V

    .line 5
    invoke-virtual {v0}, Lxyz/aethersx2/android/AndroidProgressCallback;->a()V

    return-void

    .line 6
    :goto_24
    iget-object v0, p0, Le3/g;->e:Ljava/lang/Object;

    check-cast v0, Landroid/os/Vibrator;

    iget v1, p0, Le3/g;->f:I

    invoke-static {v0, v1}, Lxyz/aethersx2/android/NativeLibrary;->a(Landroid/os/Vibrator;I)V

    return-void

    :pswitch_data_2e
    .packed-switch 0x0
        :pswitch_15
        :pswitch_6
    .end packed-switch
.end method
