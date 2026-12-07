###### Class e3.h (e3.h)
.class public final synthetic Le3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/os/Vibrator;Landroid/os/Vibrator;)V
    .registers 4

    const/4 v0, 0x2

    iput v0, p0, Le3/h;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/h;->e:Ljava/lang/Object;

    iput-object p2, p0, Le3/h;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/AndroidProgressCallback;Ljava/lang/String;I)V
    .registers 4

    iput p3, p0, Le3/h;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/h;->e:Ljava/lang/Object;

    iput-object p2, p0, Le3/h;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 4

    iget v0, p0, Le3/h;->d:I

    packed-switch v0, :pswitch_data_34

    goto :goto_28

    :pswitch_6
    iget-object v0, p0, Le3/h;->e:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/AndroidProgressCallback;

    iget-object v1, p0, Le3/h;->f:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    .line 1
    iget-object v2, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->b:Landroid/app/ProgressDialog;

    invoke-virtual {v2, v1}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    .line 2
    invoke-virtual {v0}, Lxyz/aethersx2/android/AndroidProgressCallback;->a()V

    return-void

    .line 3
    :pswitch_17
    iget-object v0, p0, Le3/h;->e:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/AndroidProgressCallback;

    iget-object v1, p0, Le3/h;->f:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    .line 4
    iget-object v2, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->b:Landroid/app/ProgressDialog;

    invoke-virtual {v2, v1}, Landroid/app/ProgressDialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 5
    invoke-virtual {v0}, Lxyz/aethersx2/android/AndroidProgressCallback;->a()V

    return-void

    .line 6
    :goto_28
    iget-object v0, p0, Le3/h;->e:Ljava/lang/Object;

    check-cast v0, Landroid/os/Vibrator;

    iget-object v1, p0, Le3/h;->f:Ljava/lang/Object;

    check-cast v1, Landroid/os/Vibrator;

    invoke-static {v0, v1}, Lxyz/aethersx2/android/NativeLibrary;->h(Landroid/os/Vibrator;Landroid/os/Vibrator;)V

    return-void

    :pswitch_data_34
    .packed-switch 0x0
        :pswitch_17
        :pswitch_6
    .end packed-switch
.end method
