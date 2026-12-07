###### Class e3.k0 (e3.k0)
.class public final synthetic Le3/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/os/Vibrator;)V
    .registers 3

    const/4 v0, 0x2

    iput v0, p0, Le3/k0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/k0;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/c;)V
    .registers 3

    const/4 v0, 0x0

    iput v0, p0, Le3/k0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/k0;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/e;)V
    .registers 3

    const/4 v0, 0x1

    iput v0, p0, Le3/k0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/k0;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 3

    iget v0, p0, Le3/k0;->d:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_24

    goto :goto_1b

    :pswitch_7
    iget-object v0, p0, Le3/k0;->e:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/e;

    .line 1
    iget-object v0, v0, Lxyz/aethersx2/android/e;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    return-void

    .line 2
    :pswitch_11
    iget-object v0, p0, Le3/k0;->e:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/c;

    .line 3
    iget-object v0, v0, Lxyz/aethersx2/android/c;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    return-void

    .line 4
    :goto_1b
    iget-object v0, p0, Le3/k0;->e:Ljava/lang/Object;

    check-cast v0, Landroid/os/Vibrator;

    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->b(Landroid/os/Vibrator;)V

    return-void

    nop

    :pswitch_data_24
    .packed-switch 0x0
        :pswitch_11
        :pswitch_7
    .end packed-switch
.end method
