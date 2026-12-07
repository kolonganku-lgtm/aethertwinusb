###### Class xyz.aethersx2.android.SettingsActivity (xyz.aethersx2.android.SettingsActivity)
.class public Lxyz/aethersx2/android/SettingsActivity;
.super Le3/k;
.source "SourceFile"


# static fields
.field public static final synthetic t:I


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
    invoke-virtual {p0}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object p1

    .line 4
    new-instance v0, Landroidx/fragment/app/a;

    invoke-direct {v0, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    const p1, 0x7f0901d7

    .line 5
    new-instance v1, Lxyz/aethersx2/android/i;

    invoke-direct {v1}, Lxyz/aethersx2/android/i;-><init>()V

    .line 6
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/j0;->g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;

    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/j0;->d()I

    .line 8
    invoke-virtual {p0}, Le/e;->s()Le/a;

    move-result-object p1

    if-eqz p1, :cond_2b

    const/4 v0, 0x1

    .line 9
    invoke-virtual {p1, v0}, Le/a;->m(Z)V

    :cond_2b
    return-void
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;)Z
    .registers 4

    .line 1
    invoke-virtual {p0}, Le/e;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    const v1, 0x7f0d0005

    invoke-virtual {v0, v1, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const/4 p1, 0x1

    return p1
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .registers 5

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x102002c

    const/4 v2, 0x1

    if-eq v0, v1, :cond_26

    packed-switch v0, :pswitch_data_2a

    .line 2
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    move-result p1

    return p1

    .line 3
    :pswitch_12
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lxyz/aethersx2/android/SetupWizardActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1, v2}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    return v2

    .line 4
    :pswitch_1d
    invoke-virtual {p0, v2}, Lxyz/aethersx2/android/SettingsActivity;->u(Z)V

    return v2

    :pswitch_21
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Lxyz/aethersx2/android/SettingsActivity;->u(Z)V

    return v2

    .line 6
    :cond_26
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    return v2

    :pswitch_data_2a
    .packed-switch 0x7f0901d8
        :pswitch_21
        :pswitch_1d
        :pswitch_12
    .end packed-switch
.end method

.method public final u(Z)V
    .registers 5

    .line 1
    new-instance v0, Landroidx/appcompat/app/d$a;

    invoke-direct {v0, p0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f10012e

    .line 2
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/d$a;->h(I)Landroidx/appcompat/app/d$a;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const v2, 0x7f10012d

    .line 4
    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p1, :cond_26

    const v2, 0x7f10012f

    .line 5
    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    :cond_26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 7
    iget-object v2, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v1, v2, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    const v1, 0x7f10005f

    .line 8
    new-instance v2, Le3/z;

    invoke-direct {v2, p0, p1}, Le3/z;-><init>(Lxyz/aethersx2/android/SettingsActivity;Z)V

    invoke-virtual {v0, v1, v2}, Landroidx/appcompat/app/d$a;->e(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    const p1, 0x7f10005b

    .line 9
    sget-object v1, Le3/d;->v:Le3/d;

    invoke-virtual {v0, p1, v1}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method
