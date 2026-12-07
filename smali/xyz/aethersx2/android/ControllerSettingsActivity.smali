###### Class xyz.aethersx2.android.ControllerSettingsActivity (xyz.aethersx2.android.ControllerSettingsActivity)
.class public Lxyz/aethersx2/android/ControllerSettingsActivity;
.super Le3/k;
.source "SourceFile"


# instance fields
.field public t:Lxyz/aethersx2/android/b;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Le3/k;-><init>()V

    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .registers 4

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/q;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c009f

    .line 2
    invoke-virtual {p0, p1}, Le/e;->setContentView(I)V

    .line 3
    new-instance p1, Lxyz/aethersx2/android/b;

    invoke-direct {p1}, Lxyz/aethersx2/android/b;-><init>()V

    iput-object p1, p0, Lxyz/aethersx2/android/ControllerSettingsActivity;->t:Lxyz/aethersx2/android/b;

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object p1

    .line 5
    new-instance v0, Landroidx/fragment/app/a;

    invoke-direct {v0, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    const p1, 0x7f0901d7

    .line 6
    iget-object v1, p0, Lxyz/aethersx2/android/ControllerSettingsActivity;->t:Lxyz/aethersx2/android/b;

    .line 7
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/j0;->g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;

    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/j0;->d()I

    .line 9
    invoke-virtual {p0}, Le/e;->s()Le/a;

    move-result-object p1

    if-eqz p1, :cond_35

    const/4 v0, 0x1

    .line 10
    invoke-virtual {p1, v0}, Le/a;->m(Z)V

    const v0, 0x7f100049

    .line 11
    invoke-virtual {p1, v0}, Le/a;->o(I)V

    :cond_35
    return-void
.end method
