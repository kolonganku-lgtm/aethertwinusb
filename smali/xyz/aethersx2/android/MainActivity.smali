###### Class xyz.aethersx2.android.MainActivity (xyz.aethersx2.android.MainActivity)
.class public Lxyz/aethersx2/android/MainActivity;
.super Le3/k;
.source "SourceFile"


# static fields
.field public static final synthetic E:I


# instance fields
.field public A:Ljava/lang/String;

.field public B:Ljava/lang/String;

.field public C:Ljava/lang/String;

.field public D:Landroid/graphics/drawable/Drawable;

.field public t:Landroidx/drawerlayout/widget/DrawerLayout;

.field public u:Lxyz/aethersx2/android/d;

.field public v:Lxyz/aethersx2/android/e;

.field public w:Lxyz/aethersx2/android/c;

.field public x:Landroidx/fragment/app/n;

.field public y:Landroidx/fragment/app/n;

.field public z:Z


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Le3/k;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lxyz/aethersx2/android/MainActivity;->z:Z

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lxyz/aethersx2/android/MainActivity;->A:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lxyz/aethersx2/android/MainActivity;->B:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lxyz/aethersx2/android/MainActivity;->C:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lxyz/aethersx2/android/MainActivity;->D:Landroid/graphics/drawable/Drawable;

    return-void
.end method

.method public static u(Lxyz/aethersx2/android/MainActivity;Landroid/view/MenuItem;)Z
    .registers 14

    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    sget-object v0, Lxyz/aethersx2/android/GameListEntry$c;->d:Lxyz/aethersx2/android/GameListEntry$c;

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v1

    const v2, 0x7f09003b

    const/4 v3, 0x1

    if-eq v1, v2, :cond_1b5

    const v2, 0x7f090042

    if-eq v1, v2, :cond_196

    const v2, 0x7f090055

    const-string v4, "Close"

    const/4 v5, 0x0

    if-eq v1, v2, :cond_147

    packed-switch v1, :pswitch_data_1e2

    packed-switch v1, :pswitch_data_1ea

    packed-switch v1, :pswitch_data_1f6

    packed-switch v1, :pswitch_data_206

    goto/16 :goto_191

    .line 2
    :pswitch_2a
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    const-string v0, "https://www.aethersx2.com/discord.html"

    .line 3
    invoke-virtual {p0, v0}, Lxyz/aethersx2/android/MainActivity;->z(Ljava/lang/String;)V

    goto/16 :goto_191

    .line 4
    :pswitch_34
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 5
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lxyz/aethersx2/android/ControllerSettingsActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    goto/16 :goto_1e1

    .line 7
    :pswitch_43
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 8
    iget-object p0, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    invoke-virtual {p0, v5}, Lxyz/aethersx2/android/d;->c(Z)V

    goto/16 :goto_1e1

    .line 9
    :pswitch_4d
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 10
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lxyz/aethersx2/android/SaveStateManagerActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 11
    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    goto/16 :goto_1e1

    .line 12
    :pswitch_5c
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 13
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->D()V

    goto/16 :goto_191

    .line 14
    :pswitch_64
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 15
    iget-object p0, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    invoke-virtual {p0, v3}, Lxyz/aethersx2/android/d;->c(Z)V

    goto/16 :goto_1e1

    .line 16
    :pswitch_6e
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 17
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->E()V

    goto/16 :goto_1e1

    .line 18
    :pswitch_76
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    const/4 p1, 0x0

    .line 19
    invoke-virtual {p0, p1}, Lxyz/aethersx2/android/MainActivity;->C(Ljava/lang/String;)V

    goto/16 :goto_1e1

    .line 20
    :pswitch_7f
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 21
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Java Version:\n"

    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x2dc2

    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " "

    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "alpha-1452"

    .line 25
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "release"

    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\nNative Version:\n"

    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getFullScmVersion()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "App Version"

    .line 31
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 32
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    sget-object v1, Le3/d;->r:Le3/d;

    .line 33
    invoke-virtual {v0, v4, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, Le3/l;

    invoke-direct {v1, p0, p1}, Le3/l;-><init>(Lxyz/aethersx2/android/MainActivity;Ljava/lang/StringBuilder;)V

    const-string p0, "Copy"

    .line 34
    invoke-virtual {v0, p0, v1}, Landroid/app/AlertDialog$Builder;->setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p0

    .line 36
    invoke-virtual {p0}, Landroid/app/AlertDialog;->show()V

    goto/16 :goto_1e1

    .line 37
    :pswitch_dc
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    const-string v0, "https://www.aethersx2.com/updates.html"

    .line 38
    invoke-virtual {p0, v0}, Lxyz/aethersx2/android/MainActivity;->z(Ljava/lang/String;)V

    goto/16 :goto_191

    .line 39
    :pswitch_e6
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    const-string v0, "https://www.aethersx2.com/faq.html"

    .line 40
    invoke-virtual {p0, v0}, Lxyz/aethersx2/android/MainActivity;->z(Ljava/lang/String;)V

    goto/16 :goto_191

    .line 41
    :pswitch_f0
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 42
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lxyz/aethersx2/android/SettingsActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 43
    invoke-virtual {p0, p1, v3}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    goto/16 :goto_1e1

    .line 44
    :pswitch_ff
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 45
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    sget-object v0, Lxyz/aethersx2/android/GameListEntry$c;->f:Lxyz/aethersx2/android/GameListEntry$c;

    .line 46
    iput-object v0, p1, Lxyz/aethersx2/android/d;->g:Lxyz/aethersx2/android/GameListEntry$c;

    .line 47
    iput-boolean v3, p1, Lxyz/aethersx2/android/d;->h:Z

    .line 48
    invoke-virtual {p1}, Lxyz/aethersx2/android/d;->d()V

    .line 49
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->H()V

    goto/16 :goto_1e1

    .line 50
    :pswitch_112
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 51
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    sget-object v0, Lxyz/aethersx2/android/GameListEntry$c;->e:Lxyz/aethersx2/android/GameListEntry$c;

    .line 52
    iput-object v0, p1, Lxyz/aethersx2/android/d;->g:Lxyz/aethersx2/android/GameListEntry$c;

    .line 53
    iput-boolean v3, p1, Lxyz/aethersx2/android/d;->h:Z

    .line 54
    invoke-virtual {p1}, Lxyz/aethersx2/android/d;->d()V

    .line 55
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->H()V

    goto/16 :goto_1e1

    .line 56
    :pswitch_125
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 57
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 58
    iput-object v0, p1, Lxyz/aethersx2/android/d;->g:Lxyz/aethersx2/android/GameListEntry$c;

    .line 59
    iput-boolean v3, p1, Lxyz/aethersx2/android/d;->h:Z

    .line 60
    invoke-virtual {p1}, Lxyz/aethersx2/android/d;->d()V

    .line 61
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->H()V

    goto/16 :goto_1e1

    .line 62
    :pswitch_136
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 63
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 64
    iput-object v0, p1, Lxyz/aethersx2/android/d;->g:Lxyz/aethersx2/android/GameListEntry$c;

    .line 65
    iput-boolean v5, p1, Lxyz/aethersx2/android/d;->h:Z

    .line 66
    invoke-virtual {p1}, Lxyz/aethersx2/android/d;->d()V

    .line 67
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->H()V

    goto/16 :goto_1e1

    .line 68
    :cond_147
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    const-string v0, "3rdparty.html"

    .line 69
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->readPackageFileToString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_153

    goto :goto_191

    :cond_153
    const/high16 v0, 0x41200000    # 10.0f

    .line 70
    invoke-virtual {p0}, Le/e;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    .line 71
    invoke-static {v3, v0, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v0

    float-to-int v11, v0

    .line 72
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 73
    invoke-virtual {v0, v5}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    sget-object v1, Le3/d;->o:Le3/d;

    .line 74
    invoke-virtual {v0, v4, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 75
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 76
    new-instance v7, Landroid/webkit/WebView;

    invoke-direct {v7, p0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 77
    invoke-virtual {v7, v3}, Landroid/webkit/WebView;->setVerticalScrollBarEnabled(Z)V

    const-string v1, "file:///android_asset/3rdparty.html"

    .line 78
    invoke-virtual {v7, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    move-object v6, v0

    move v8, v11

    move v9, v11

    move v10, v11

    .line 79
    invoke-virtual/range {v6 .. v11}, Landroid/app/AlertDialog;->setView(Landroid/view/View;IIII)V

    .line 80
    sget-object v1, Le3/t0;->d:Le3/t0;

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    .line 81
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    .line 82
    :goto_191
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    move-result v3

    goto :goto_1e1

    .line 83
    :cond_196
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 84
    new-instance p1, Landroid/content/Intent;

    const-string v0, "android.intent.action.GET_CONTENT"

    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v0, "*/*"

    .line 85
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "android.intent.category.OPENABLE"

    .line 86
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "Choose Memory Card Image"

    .line 87
    invoke-static {p1, v0}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object p1

    const/4 v0, 0x4

    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    goto :goto_1e1

    .line 88
    :cond_1b5
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->v()V

    .line 89
    new-instance p1, Landroid/app/AlertDialog$Builder;

    invoke-direct {p1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const v0, 0x7f100077

    .line 90
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 91
    new-instance v0, Le3/u0;

    invoke-direct {v0, p0, v3}, Le3/u0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    const v1, 0x7f100078

    invoke-virtual {p1, v1, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 92
    new-instance v0, Le3/u0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Le3/u0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    const p0, 0x7f100079

    invoke-virtual {p1, p0, v0}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 93
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p0

    invoke-virtual {p0}, Landroid/app/AlertDialog;->show()V

    :goto_1e1
    return v3

    :pswitch_data_1e2
    .packed-switch 0x7f09003e
        :pswitch_34
        :pswitch_2a
    .end packed-switch

    :pswitch_data_1ea
    .packed-switch 0x7f090048
        :pswitch_64
        :pswitch_5c
        :pswitch_4d
        :pswitch_43
    .end packed-switch

    :pswitch_data_1f6
    .packed-switch 0x7f09004d
        :pswitch_f0
        :pswitch_e6
        :pswitch_dc
        :pswitch_7f
        :pswitch_76
        :pswitch_6e
    .end packed-switch

    :pswitch_data_206
    .packed-switch 0x7f090107
        :pswitch_136
        :pswitch_125
        :pswitch_112
        :pswitch_ff
    .end packed-switch
.end method


# virtual methods
.method public final A()Z
    .registers 4

    .line 1
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "UI/Language"

    const-string v2, "none"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1b

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/MainActivity;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_17

    goto :goto_1b

    .line 3
    :cond_17
    iput-object v0, p0, Lxyz/aethersx2/android/MainActivity;->C:Ljava/lang/String;

    const/4 v0, 0x1

    return v0

    :cond_1b
    :goto_1b
    const/4 v0, 0x0

    return v0
.end method

.method public final B()Z
    .registers 5

    .line 1
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "UI/Theme"

    const-string v2, "follow_system"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_44

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/MainActivity;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_17

    goto :goto_44

    .line 3
    :cond_17
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_29

    .line 4
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v1, v3, :cond_41

    const/4 v1, -0x1

    .line 5
    invoke-static {v1}, Le/g;->y(I)V

    goto :goto_41

    :cond_29
    const-string v1, "light"

    .line 6
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_35

    .line 7
    invoke-static {v2}, Le/g;->y(I)V

    goto :goto_41

    :cond_35
    const-string v1, "dark"

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_41

    const/4 v1, 0x2

    .line 9
    invoke-static {v1}, Le/g;->y(I)V

    .line 10
    :cond_41
    :goto_41
    iput-object v0, p0, Lxyz/aethersx2/android/MainActivity;->B:Ljava/lang/String;

    return v2

    :cond_44
    :goto_44
    const/4 v0, 0x0

    return v0
.end method

.method public C(Ljava/lang/String;)V
    .registers 6

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->isBIOSAvailable()Z

    move-result v0

    if-eqz v0, :cond_8

    const/4 v0, 0x1

    goto :goto_39

    .line 2
    :cond_8
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const v1, 0x7f1000a8

    .line 3
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const v1, 0x7f1000a9

    .line 4
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const v1, 0x7f10005f

    new-instance v2, Le3/u0;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Le3/u0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    .line 5
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const v1, 0x7f10005b

    sget-object v2, Le3/d;->n:Le3/d;

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    move v0, v3

    :goto_39
    if-nez v0, :cond_3c

    return-void

    .line 9
    :cond_3c
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lxyz/aethersx2/android/EmulationActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    if-eqz p1, :cond_4a

    const-string v1, "bootPath"

    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    :cond_4a
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public D()V
    .registers 4

    .line 1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const v1, 0x7f100120

    .line 2
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    const v1, 0x7f10011d

    .line 3
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 4
    new-instance v1, Le3/u0;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, Le3/u0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    const v2, 0x7f10011e

    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 5
    new-instance v1, Le3/u0;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, Le3/u0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    const v2, 0x7f100121

    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 6
    sget-object v1, Le3/d;->p:Le3/d;

    const v2, 0x7f100058

    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 7
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    return-void
.end method

.method public final E()V
    .registers 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.GET_CONTENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "*/*"

    .line 2
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "android.intent.category.OPENABLE"

    .line 3
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "Choose Disc Image"

    .line 4
    invoke-static {v0, v1}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {p0, v0, v1}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method public final F()V
    .registers 3

    .line 1
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->x()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    .line 2
    iput-object v1, p0, Lxyz/aethersx2/android/MainActivity;->D:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_25

    .line 3
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :cond_25

    .line 4
    invoke-static {v0}, Landroid/graphics/drawable/Drawable;->createFromPath(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Lxyz/aethersx2/android/MainActivity;->D:Landroid/graphics/drawable/Drawable;

    .line 5
    instance-of v1, v0, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v1, :cond_25

    .line 6
    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    const/16 v1, 0x77

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/BitmapDrawable;->setGravity(I)V

    .line 7
    :cond_25
    iget-object v0, p0, Lxyz/aethersx2/android/MainActivity;->w:Lxyz/aethersx2/android/c;

    iget-object v1, p0, Lxyz/aethersx2/android/MainActivity;->D:Landroid/graphics/drawable/Drawable;

    .line 8
    iput-object v1, v0, Lxyz/aethersx2/android/c;->d0:Landroid/graphics/drawable/Drawable;

    .line 9
    iget-object v0, v0, Lxyz/aethersx2/android/c;->Z:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v0, :cond_32

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 11
    :cond_32
    iget-object v0, p0, Lxyz/aethersx2/android/MainActivity;->v:Lxyz/aethersx2/android/e;

    iget-object v1, p0, Lxyz/aethersx2/android/MainActivity;->D:Landroid/graphics/drawable/Drawable;

    .line 12
    iput-object v1, v0, Lxyz/aethersx2/android/e;->b0:Landroid/graphics/drawable/Drawable;

    .line 13
    iget-object v0, v0, Lxyz/aethersx2/android/e;->Z:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v0, :cond_3f

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_3f
    return-void
.end method

.method public final G(Z)V
    .registers 5

    if-eqz p1, :cond_c

    .line 1
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 2
    iget-object p1, p1, Lxyz/aethersx2/android/d;->b:[Lxyz/aethersx2/android/GameListEntry;

    array-length p1, p1

    if-nez p1, :cond_c

    .line 3
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->x:Landroidx/fragment/app/n;

    goto :goto_15

    .line 4
    :cond_c
    iget-boolean p1, p0, Lxyz/aethersx2/android/MainActivity;->z:Z

    if-eqz p1, :cond_13

    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->w:Lxyz/aethersx2/android/c;

    goto :goto_15

    :cond_13
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->v:Lxyz/aethersx2/android/e;

    .line 5
    :goto_15
    iget-object v0, p0, Lxyz/aethersx2/android/MainActivity;->y:Landroidx/fragment/app/n;

    if-ne v0, p1, :cond_1a

    return-void

    .line 6
    :cond_1a
    iput-object p1, p0, Lxyz/aethersx2/android/MainActivity;->y:Landroidx/fragment/app/n;

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 8
    new-instance v1, Landroidx/fragment/app/a;

    invoke-direct {v1, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, v1, Landroidx/fragment/app/j0;->p:Z

    const v2, 0x7f09009a

    .line 10
    invoke-virtual {v1, v2, p1}, Landroidx/fragment/app/j0;->g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;

    .line 11
    invoke-virtual {v1, v0}, Landroidx/fragment/app/a;->i(Z)I

    return-void
.end method

.method public final H()V
    .registers 14

    .line 1
    sget-object v0, Lxyz/aethersx2/android/GameListEntry$c;->e:Lxyz/aethersx2/android/GameListEntry$c;

    sget-object v1, Lxyz/aethersx2/android/GameListEntry$c;->f:Lxyz/aethersx2/android/GameListEntry$c;

    sget-object v2, Lxyz/aethersx2/android/GameListEntry$c;->d:Lxyz/aethersx2/android/GameListEntry$c;

    const v3, 0x7f090183

    invoke-virtual {p0, v3}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/google/android/material/navigation/NavigationView;

    .line 2
    invoke-virtual {v3}, Lcom/google/android/material/navigation/NavigationView;->getMenu()Landroid/view/Menu;

    move-result-object v3

    .line 3
    iget-object v4, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 4
    iget-boolean v5, v4, Lxyz/aethersx2/android/d;->h:Z

    .line 5
    iget-object v4, v4, Lxyz/aethersx2/android/d;->g:Lxyz/aethersx2/android/GameListEntry$c;

    const v6, 0x7f090107

    .line 6
    invoke-interface {v3, v6}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v7

    xor-int/lit8 v8, v5, 0x1

    invoke-interface {v7, v8}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    const v7, 0x7f090108

    .line 7
    invoke-interface {v3, v7}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v8

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v5, :cond_34

    if-ne v4, v2, :cond_34

    move v11, v10

    goto :goto_35

    :cond_34
    move v11, v9

    :goto_35
    invoke-interface {v8, v11}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    const v8, 0x7f09010a

    .line 8
    invoke-interface {v3, v8}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v11

    if-eqz v5, :cond_45

    if-ne v4, v1, :cond_45

    move v12, v10

    goto :goto_46

    :cond_45
    move v12, v9

    :goto_46
    invoke-interface {v11, v12}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    const v11, 0x7f090109

    .line 9
    invoke-interface {v3, v11}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v12

    if-eqz v5, :cond_55

    if-ne v4, v0, :cond_55

    move v9, v10

    :cond_55
    invoke-interface {v12, v9}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    const v9, 0x7f090236

    .line 10
    invoke-virtual {p0, v9}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Landroid/widget/TextView;

    if-nez v5, :cond_6f

    .line 11
    invoke-interface {v3, v6}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/MenuItem;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_98

    :cond_6f
    if-ne v4, v2, :cond_7d

    .line 12
    invoke-interface {v3, v7}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/MenuItem;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_98

    :cond_7d
    if-ne v4, v1, :cond_8b

    .line 13
    invoke-interface {v3, v8}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/MenuItem;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_98

    :cond_8b
    if-ne v4, v0, :cond_98

    .line 14
    invoke-interface {v3, v11}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/MenuItem;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_98
    :goto_98
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .registers 14

    const/16 v0, 0x64

    const v1, 0x7f10003c

    const v2, 0x7f10003b

    const/4 v3, 0x0

    const/4 v4, -0x1

    const/4 v5, 0x1

    packed-switch p1, :pswitch_data_1d2

    goto/16 :goto_1ce

    :pswitch_10
    if-eq p2, v4, :cond_13

    return-void

    .line 1
    :cond_13
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v3

    .line 2
    invoke-static {p0, v3}, Lxyz/aethersx2/android/FileHelper;->loadBitmapFromUri(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;

    move-result-object v3

    if-nez v3, :cond_26

    .line 3
    invoke-static {p0, v2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto/16 :goto_1ce

    .line 4
    :cond_26
    :try_start_26
    new-instance v2, Ljava/io/File;

    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->x()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v4

    if-eqz v4, :cond_38

    .line 6
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 7
    :cond_38
    new-instance v4, Ljava/io/FileOutputStream;

    invoke-direct {v4, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 8
    sget-object v6, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    invoke-virtual {v3, v6, v0, v4}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    move-result v0

    .line 9
    invoke-virtual {v4}, Ljava/io/OutputStream;->close()V

    if-eqz v0, :cond_4c

    .line 10
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->F()V

    goto :goto_62

    .line 11
    :cond_4c
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 12
    new-instance v0, Ljava/lang/Exception;

    const-string v2, "Failed to compress bitmap."

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_57
    .catch Ljava/lang/Exception; {:try_start_26 .. :try_end_57} :catch_57

    :catch_57
    move-exception v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    .line 14
    invoke-static {p0, v1, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 15
    :goto_62
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    goto/16 :goto_1ce

    .line 16
    :pswitch_67
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    invoke-virtual {p1, v3}, Lxyz/aethersx2/android/d;->c(Z)V

    .line 17
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->B()Z

    move-result p1

    if-nez p1, :cond_78

    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->A()Z

    move-result p1

    if-eqz p1, :cond_1d1

    .line 18
    :cond_78
    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V

    goto/16 :goto_1d1

    :pswitch_7d
    if-ne p2, v4, :cond_ad

    .line 19
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    if-nez p1, :cond_86

    goto :goto_ad

    .line 20
    :cond_86
    :try_start_86
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p1, p2, v5}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V
    :try_end_91
    .catch Ljava/lang/Exception; {:try_start_86 .. :try_end_91} :catch_92

    goto :goto_9f

    :catch_92
    move-exception p1

    const-string p2, "Failed to take persistable permission."

    .line 21
    invoke-static {p0, p2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p2

    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    .line 22
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    .line 23
    :goto_9f
    invoke-virtual {p3}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v5}, Le3/n0;->r0(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 24
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    invoke-virtual {p1, v3}, Lxyz/aethersx2/android/d;->c(Z)V

    goto/16 :goto_1d1

    :cond_ad
    :goto_ad
    return-void

    .line 25
    :pswitch_ae
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    invoke-virtual {p1, v3}, Lxyz/aethersx2/android/d;->c(Z)V

    goto/16 :goto_1d1

    .line 26
    :pswitch_b5
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->A:Ljava/lang/String;

    const/4 v6, 0x0

    .line 27
    iput-object v6, p0, Lxyz/aethersx2/android/MainActivity;->A:Ljava/lang/String;

    if-eq p2, v4, :cond_bd

    return-void

    .line 28
    :cond_bd
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p2

    .line 29
    iget-object p3, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 30
    iget-object p3, p3, Lxyz/aethersx2/android/d;->b:[Lxyz/aethersx2/android/GameListEntry;

    array-length v4, p3

    move v7, v3

    :goto_c7
    if-ge v7, v4, :cond_d9

    aget-object v8, p3, v7

    .line 31
    invoke-virtual {v8}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_d6

    goto :goto_da

    :cond_d6
    add-int/lit8 v7, v7, 0x1

    goto :goto_c7

    :cond_d9
    move-object v8, v6

    :goto_da
    if-nez v8, :cond_de

    goto/16 :goto_1d1

    .line 32
    :cond_de
    invoke-static {p0, p2}, Lxyz/aethersx2/android/FileHelper;->loadBitmapFromUri(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;

    move-result-object p1

    if-nez p1, :cond_ed

    .line 33
    invoke-static {p0, v2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto/16 :goto_1d1

    .line 34
    :cond_ed
    invoke-virtual {v8}, Lxyz/aethersx2/android/GameListEntry;->getTitle()Ljava/lang/String;

    move-result-object p2

    .line 35
    invoke-virtual {p0, v6}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p3

    invoke-virtual {p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p3

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/String;

    const-string v4, "covers"

    aput-object v4, v2, v3

    new-array v4, v5, [Ljava/lang/Object;

    aput-object p2, v4, v3

    const-string p2, "%s.png"

    invoke-static {p2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    aput-object p2, v2, v5

    invoke-static {p3, v2}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object p2

    invoke-interface {p2}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object p2

    .line 36
    :try_start_114
    new-instance p3, Ljava/io/File;

    invoke-direct {p3, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 37
    new-instance v2, Ljava/io/FileOutputStream;

    invoke-direct {v2, p3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 38
    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    invoke-virtual {p1, v3, v0, v2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    move-result v0

    .line 39
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V

    if-eqz v0, :cond_144

    .line 40
    invoke-virtual {v8, p2}, Lxyz/aethersx2/android/GameListEntry;->setCoverPath(Ljava/lang/String;)V

    .line 41
    iget-object p2, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 42
    iget-object p3, p2, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    monitor-enter p3
    :try_end_131
    .catch Ljava/lang/Exception; {:try_start_114 .. :try_end_131} :catch_14f

    .line 43
    :try_start_131
    iget-object p2, p2, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    invoke-virtual {v8}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    monitor-exit p3
    :try_end_13b
    .catchall {:try_start_131 .. :try_end_13b} :catchall_141

    .line 45
    :try_start_13b
    iget-object p2, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    invoke-virtual {p2}, Lxyz/aethersx2/android/d;->a()V
    :try_end_140
    .catch Ljava/lang/Exception; {:try_start_13b .. :try_end_140} :catch_14f

    goto :goto_15a

    :catchall_141
    move-exception p2

    .line 46
    :try_start_142
    monitor-exit p3
    :try_end_143
    .catchall {:try_start_142 .. :try_end_143} :catchall_141

    :try_start_143
    throw p2

    .line 47
    :cond_144
    invoke-virtual {p3}, Ljava/io/File;->delete()Z

    .line 48
    new-instance p2, Ljava/lang/Exception;

    const-string p3, "Failed to compress bitmap."

    invoke-direct {p2, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_14f
    .catch Ljava/lang/Exception; {:try_start_143 .. :try_end_14f} :catch_14f

    :catch_14f
    move-exception p2

    .line 49
    invoke-virtual {p2}, Ljava/lang/Exception;->printStackTrace()V

    .line 50
    invoke-static {p0, v1, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p2

    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    .line 51
    :goto_15a
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    goto/16 :goto_1d1

    :pswitch_15f
    if-eq p2, v4, :cond_162

    return-void

    .line 52
    :cond_162
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    .line 53
    new-instance p2, Landroid/app/AlertDialog$Builder;

    invoke-direct {p2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const p3, 0x7f1000a2

    .line 54
    invoke-virtual {p2, p3}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    const p3, 0x7f10009f

    .line 55
    invoke-virtual {p2, p3}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 56
    new-instance p3, Le3/v0;

    invoke-direct {p3, p0, p1, v3}, Le3/v0;-><init>(Lxyz/aethersx2/android/MainActivity;Landroid/net/Uri;I)V

    const v0, 0x7f1000a0

    invoke-virtual {p2, v0, p3}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 57
    new-instance p3, Le3/v0;

    invoke-direct {p3, p0, p1, v5}, Le3/v0;-><init>(Lxyz/aethersx2/android/MainActivity;Landroid/net/Uri;I)V

    const p1, 0x7f1000a1

    invoke-virtual {p2, p1, p3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 58
    sget-object p1, Le3/d;->m:Le3/d;

    const p3, 0x7f100058

    invoke-virtual {p2, p3, p1}, Landroid/app/AlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 59
    invoke-virtual {p2}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog;->show()V

    goto :goto_1d1

    :pswitch_19d
    if-eq p2, v4, :cond_1a0

    return-void

    .line 60
    :cond_1a0
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    invoke-static {p0, p1}, Lxyz/aethersx2/android/NativeLibrary;->importBIOS(Landroid/content/Context;Landroid/net/Uri;)Z

    goto :goto_1d1

    :pswitch_1a8
    if-eqz p3, :cond_1bd

    .line 61
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    if-nez p1, :cond_1b1

    goto :goto_1bd

    .line 62
    :cond_1b1
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lxyz/aethersx2/android/MainActivity;->C(Ljava/lang/String;)V

    goto :goto_1d1

    :cond_1bd
    :goto_1bd
    return-void

    .line 64
    :pswitch_1be
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->B()Z

    move-result p1

    if-nez p1, :cond_1ca

    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->A()Z

    move-result p1

    if-eqz p1, :cond_1d1

    .line 65
    :cond_1ca
    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V

    goto :goto_1d1

    .line 66
    :goto_1ce
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/q;->onActivityResult(IILandroid/content/Intent;)V

    :cond_1d1
    :goto_1d1
    return-void

    :pswitch_data_1d2
    .packed-switch 0x1
        :pswitch_1be
        :pswitch_1a8
        :pswitch_19d
        :pswitch_15f
        :pswitch_b5
        :pswitch_ae
        :pswitch_7d
        :pswitch_67
        :pswitch_10
    .end packed-switch
.end method

.method public onBackPressed()V
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/MainActivity;->t:Landroidx/drawerlayout/widget/DrawerLayout;

    const v1, 0x800003

    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->m(I)Z

    move-result v0

    if-eqz v0, :cond_11

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/MainActivity;->t:Landroidx/drawerlayout/widget/DrawerLayout;

    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->b(I)V

    goto :goto_16

    .line 3
    :cond_11
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->i:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->b()V

    :goto_16
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .registers 5

    .line 1
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->B()Z

    .line 2
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->A()Z

    .line 3
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string v0, "UI/GameGridView"

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    iput-boolean p1, p0, Lxyz/aethersx2/android/MainActivity;->z:Z

    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 5
    invoke-super {p0, p1}, Landroidx/fragment/app/q;->onCreate(Landroid/os/Bundle;)V

    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->initializeOnce(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_3f

    .line 7
    new-instance p1, Landroid/app/AlertDialog$Builder;

    invoke-direct {p1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v0, "Failed to initialize native library"

    .line 8
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    new-instance v0, Le3/f;

    invoke-direct {v0, p0}, Le3/f;-><init>(Lxyz/aethersx2/android/MainActivity;)V

    .line 9
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :cond_3f
    const p1, 0x7f0c001f

    .line 12
    invoke-virtual {p0, p1}, Le/e;->setContentView(I)V

    const p1, 0x7f090235

    .line 13
    invoke-virtual {p0, p1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/Toolbar;

    .line 14
    invoke-virtual {p0}, Le/e;->r()Le/g;

    move-result-object v0

    invoke-virtual {v0, p1}, Le/g;->z(Landroidx/appcompat/widget/Toolbar;)V

    .line 15
    new-instance v0, Le3/w0;

    invoke-direct {v0, p0, v1}, Le3/w0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f0900df

    .line 16
    invoke-virtual {p0, p1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/drawerlayout/widget/DrawerLayout;

    iput-object p1, p0, Lxyz/aethersx2/android/MainActivity;->t:Landroidx/drawerlayout/widget/DrawerLayout;

    const p1, 0x7f090183

    .line 17
    invoke-virtual {p0, p1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/navigation/NavigationView;

    .line 18
    new-instance v0, Le3/s;

    invoke-direct {v0, p0}, Le3/s;-><init>(Lxyz/aethersx2/android/MainActivity;)V

    invoke-virtual {p1, v0}, Lcom/google/android/material/navigation/NavigationView;->setNavigationItemSelectedListener(Lcom/google/android/material/navigation/NavigationView$a;)V

    const p1, 0x7f0900f0

    .line 19
    invoke-virtual {p0, p1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance v0, Le3/w0;

    const/4 v2, 0x1

    invoke-direct {v0, p0, v2}, Le3/w0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    new-instance p1, Lxyz/aethersx2/android/d;

    invoke-direct {p1, p0}, Lxyz/aethersx2/android/d;-><init>(Landroid/app/Activity;)V

    iput-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 21
    new-instance v0, Le3/z0;

    invoke-direct {v0, p0}, Le3/z0;-><init>(Lxyz/aethersx2/android/MainActivity;)V

    .line 22
    iget-object p1, p1, Lxyz/aethersx2/android/d;->c:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    new-instance p1, Lxyz/aethersx2/android/e;

    invoke-direct {p1, p0}, Lxyz/aethersx2/android/e;-><init>(Lxyz/aethersx2/android/MainActivity;)V

    iput-object p1, p0, Lxyz/aethersx2/android/MainActivity;->v:Lxyz/aethersx2/android/e;

    .line 24
    new-instance p1, Lxyz/aethersx2/android/c;

    invoke-direct {p1, p0}, Lxyz/aethersx2/android/c;-><init>(Lxyz/aethersx2/android/MainActivity;)V

    iput-object p1, p0, Lxyz/aethersx2/android/MainActivity;->w:Lxyz/aethersx2/android/c;

    .line 25
    new-instance p1, Le3/x;

    invoke-direct {p1, p0}, Le3/x;-><init>(Lxyz/aethersx2/android/MainActivity;)V

    iput-object p1, p0, Lxyz/aethersx2/android/MainActivity;->x:Landroidx/fragment/app/n;

    .line 26
    invoke-virtual {p0, v1}, Lxyz/aethersx2/android/MainActivity;->G(Z)V

    .line 27
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->H()V

    .line 28
    invoke-virtual {p0}, Lxyz/aethersx2/android/MainActivity;->F()V

    .line 29
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    invoke-virtual {p1, v1}, Lxyz/aethersx2/android/d;->c(Z)V

    return-void
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;)Z
    .registers 4

    .line 1
    invoke-virtual {p0}, Le/e;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    const v1, 0x7f0d0002

    invoke-virtual {v0, v1, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const v0, 0x7f090053

    .line 2
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    if-eqz v0, :cond_2f

    .line 3
    iget-boolean v1, p0, Lxyz/aethersx2/android/MainActivity;->z:Z

    if-eqz v1, :cond_1b

    const v1, 0x7f10001f

    goto :goto_1e

    :cond_1b
    const v1, 0x7f10001e

    :goto_1e
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setTitle(I)Landroid/view/MenuItem;

    .line 4
    iget-boolean v1, p0, Lxyz/aethersx2/android/MainActivity;->z:Z

    if-eqz v1, :cond_29

    const v1, 0x7f08009a

    goto :goto_2c

    :cond_29
    const v1, 0x7f08007f

    :goto_2c
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    :cond_2f
    const v0, 0x7f09004c

    .line 5
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    if-eqz p1, :cond_53

    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/SearchView;

    const v0, 0x7f0901cf

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_4b

    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 9
    :cond_4b
    new-instance v0, Lxyz/aethersx2/android/MainActivity$a;

    invoke-direct {v0, p0}, Lxyz/aethersx2/android/MainActivity$a;-><init>(Lxyz/aethersx2/android/MainActivity;)V

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextListener(Landroidx/appcompat/widget/SearchView$l;)V

    :cond_53
    const/4 p1, 0x1

    return p1
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .registers 5

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x7f090053

    if-ne v0, v1, :cond_37

    .line 2
    iget-boolean p1, p0, Lxyz/aethersx2/android/MainActivity;->z:Z

    const/4 v0, 0x1

    xor-int/2addr p1, v0

    iput-boolean p1, p0, Lxyz/aethersx2/android/MainActivity;->z:Z

    .line 3
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 4
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const-string v1, "UI/GameGridView"

    iget-boolean v2, p0, Lxyz/aethersx2/android/MainActivity;->z:Z

    .line 5
    invoke-interface {p1, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 6
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 7
    iget-object p1, p0, Lxyz/aethersx2/android/MainActivity;->u:Lxyz/aethersx2/android/d;

    .line 8
    iget-object v1, p1, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    monitor-enter v1

    .line 9
    :try_start_27
    iget-object p1, p1, Lxyz/aethersx2/android/d;->e:Landroid/util/LruCache;

    invoke-virtual {p1}, Landroid/util/LruCache;->evictAll()V

    .line 10
    monitor-exit v1
    :try_end_2d
    .catchall {:try_start_27 .. :try_end_2d} :catchall_34

    .line 11
    invoke-virtual {p0, v0}, Lxyz/aethersx2/android/MainActivity;->G(Z)V

    .line 12
    invoke-virtual {p0}, Le/e;->invalidateOptionsMenu()V

    return v0

    :catchall_34
    move-exception p1

    .line 13
    :try_start_35
    monitor-exit v1
    :try_end_36
    .catchall {:try_start_35 .. :try_end_36} :catchall_34

    throw p1

    .line 14
    :cond_37
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public onStart()V
    .registers 9

    .line 1
    invoke-super {p0}, Le/e;->onStart()V

    .line 2
    invoke-static {p0}, Lxyz/aethersx2/android/NativeLibrary;->setMainActivity(Lxyz/aethersx2/android/MainActivity;)V

    .line 3
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "UI/HasRunWizard"

    const/4 v2, 0x0

    .line 4
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    const/4 v4, 0x6

    const/4 v5, 0x1

    if-eqz v3, :cond_87

    const-string v0, "Main/UpdateNotesVersion"

    const/4 v1, 0x2

    .line 5
    :try_start_18
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 6
    invoke-interface {v2, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2
    :try_end_20
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_20} :catch_21

    goto :goto_26

    :catch_21
    move-exception v2

    .line 7
    invoke-virtual {v2}, Ljava/lang/Exception;->printStackTrace()V

    move v2, v1

    :goto_26
    const v3, 0x7f1000aa

    const v6, 0x7f1000ab

    const v7, 0x7f100214

    if-ge v2, v5, :cond_53

    .line 8
    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 9
    invoke-virtual {v2, v7}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    const-string v5, "This AetherSX2 update includes support for multiple controllers.\n\nIf you experience performance loss after the update, please try resetting settings.\n\nIf you are using a gamepad controller, you must re-bind it, otherwise it will no longer function.\n\nDo you want to bind your controller now?"

    .line 10
    invoke-virtual {v2, v5}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 11
    new-instance v5, Le3/u0;

    invoke-direct {v5, p0, v4}, Le3/u0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    invoke-virtual {v2, v6, v5}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 12
    sget-object v4, Le3/d;->z:Le3/d;

    invoke-virtual {v2, v3, v4}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 13
    invoke-virtual {v2}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/AlertDialog;->show()V

    goto :goto_77

    :cond_53
    if-ge v2, v1, :cond_9f

    .line 14
    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 15
    invoke-virtual {v2, v7}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    const-string v4, "This AetherSX2 update includes automatic GS hardware fixes for some games.\n\nAll upscaling and hardware fixes have been moved from global to per-game settings only.\n\nWe recommend resetting settings if you have previously set any of these globally.\n\nDo you want to reset global settings now?"

    .line 16
    invoke-virtual {v2, v4}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 17
    new-instance v4, Le3/u0;

    const/4 v5, 0x5

    invoke-direct {v4, p0, v5}, Le3/u0;-><init>(Lxyz/aethersx2/android/MainActivity;I)V

    invoke-virtual {v2, v6, v4}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 18
    sget-object v4, Le3/d;->y:Le3/d;

    invoke-virtual {v2, v3, v4}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 19
    invoke-virtual {v2}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/AlertDialog;->show()V

    .line 20
    :goto_77
    invoke-static {p0}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 21
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    goto :goto_9f

    .line 22
    :cond_87
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v1, v5}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 23
    invoke-static {v2}, Lxyz/aethersx2/android/NativeLibrary;->setDefaultSettings(Z)V

    .line 24
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lxyz/aethersx2/android/SetupWizardActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 25
    invoke-virtual {p0, v0, v4}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    :cond_9f
    :goto_9f
    return-void
.end method

.method public onStop()V
    .registers 1

    .line 1
    invoke-super {p0}, Le/e;->onStop()V

    .line 2
    invoke-static {p0}, Lxyz/aethersx2/android/NativeLibrary;->clearMainActivity(Lxyz/aethersx2/android/MainActivity;)V

    return-void
.end method

.method public final v()V
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/MainActivity;->t:Landroidx/drawerlayout/widget/DrawerLayout;

    const v1, 0x800003

    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->m(I)Z

    move-result v0

    if-eqz v0, :cond_10

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/MainActivity;->t:Landroidx/drawerlayout/widget/DrawerLayout;

    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->b(I)V

    :cond_10
    return-void
.end method

.method public final w(Landroid/net/Uri;I)V
    .registers 9

    const/4 v0, 0x1

    .line 1
    :try_start_1
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p1
    :try_end_9
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_9} :catch_7f

    .line 2
    invoke-static {p2}, Lxyz/aethersx2/android/NativeLibrary;->getMemoryCardPath(I)Ljava/lang/String;

    move-result-object v1

    const/high16 v2, 0x80000

    :try_start_f
    new-array v2, v2, [B

    .line 3
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-direct {v3, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x0

    move v4, v1

    .line 4
    :goto_18
    invoke-virtual {p1, v2}, Ljava/io/InputStream;->read([B)I

    move-result v5

    if-lez v5, :cond_34

    .line 5
    invoke-virtual {v3, v2, v1, v5}, Ljava/io/FileOutputStream;->write([BII)V

    add-int/2addr v4, v5

    const/high16 v5, 0x4600000

    if-gt v4, v5, :cond_27

    goto :goto_18

    .line 6
    :cond_27
    new-instance p1, Ljava/io/IOException;

    const p2, 0x7f1000a3

    invoke-virtual {p0, p2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_34
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_34} :catch_4b

    :cond_34
    const p1, 0x7f1000d6

    new-array v2, v0, [Ljava/lang/Object;

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v2, v1

    invoke-virtual {p0, p1, v2}, Landroid/app/Activity;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :catch_4b
    move-exception p1

    .line 8
    new-instance p2, Landroid/app/AlertDialog$Builder;

    invoke-direct {p2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v1, 0x7f10009e

    .line 9
    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    sget-object p2, Le3/d;->q:Le3/d;

    const-string v0, "OK"

    .line 10
    invoke-virtual {p1, v0, p2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/app/AlertDialog;->show()V

    return-void

    :catch_7f
    const-string p1, "Failed to open BIOS image"

    .line 13
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public final x()Ljava/lang/String;
    .registers 3

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getDataDirectory()Ljava/lang/String;

    move-result-object v0

    const-string v1, "background.jpg"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object v0

    invoke-interface {v0}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public y(Landroid/view/View;Lxyz/aethersx2/android/GameListEntry;)V
    .registers 6

    .line 1
    new-instance v0, Landroidx/appcompat/widget/q0;

    const/16 v1, 0x35

    invoke-direct {v0, p0, p1, v1}, Landroidx/appcompat/widget/q0;-><init>(Landroid/content/Context;Landroid/view/View;I)V

    .line 2
    new-instance p1, Li/g;

    invoke-direct {p1, p0}, Li/g;-><init>(Landroid/content/Context;)V

    const v1, 0x7f0d0001

    .line 3
    iget-object v2, v0, Landroidx/appcompat/widget/q0;->b:Landroidx/appcompat/view/menu/e;

    .line 4
    invoke-virtual {p1, v1, v2}, Li/g;->inflate(ILandroid/view/Menu;)V

    .line 5
    new-instance p1, Le3/y0;

    invoke-direct {p1, p0, p2}, Le3/y0;-><init>(Lxyz/aethersx2/android/MainActivity;Lxyz/aethersx2/android/GameListEntry;)V

    .line 6
    iput-object p1, v0, Landroidx/appcompat/widget/q0;->d:Landroidx/appcompat/widget/q0$a;

    .line 7
    iget-object p1, v0, Landroidx/appcompat/widget/q0;->c:Landroidx/appcompat/view/menu/h;

    .line 8
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/h;->f()Z

    move-result p1

    if-eqz p1, :cond_24

    return-void

    .line 9
    :cond_24
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "MenuPopupHelper cannot be used without an anchor"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final z(Ljava/lang/String;)V
    .registers 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    const-string v1, "android.intent.action.VIEW"

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

###### Class xyz.aethersx2.android.MainActivity.a (xyz.aethersx2.android.MainActivity$a)
.class public Lxyz/aethersx2/android/MainActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/widget/SearchView$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxyz/aethersx2/android/MainActivity;->onCreateOptionsMenu(Landroid/view/Menu;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lxyz/aethersx2/android/MainActivity;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/MainActivity;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/MainActivity$a;->a:Lxyz/aethersx2/android/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class e3.t0 (e3.t0)
.class public final synthetic Le3/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# static fields
.field public static final synthetic d:Le3/t0;


# direct methods
.method public static synthetic constructor <clinit>()V
    .registers 1

    new-instance v0, Le3/t0;

    invoke-direct {v0}, Le3/t0;-><init>()V

    sput-object v0, Le3/t0;->d:Le3/t0;

    return-void
.end method

.method public synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCancel(Landroid/content/DialogInterface;)V
    .registers 3

    sget v0, Lxyz/aethersx2/android/MainActivity;->E:I

    .line 1
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method

###### Class e3.v0 (e3.v0)
.class public final synthetic Le3/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/MainActivity;

.field public final synthetic f:Landroid/net/Uri;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/MainActivity;Landroid/net/Uri;I)V
    .registers 4

    iput p3, p0, Le3/v0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/v0;->e:Lxyz/aethersx2/android/MainActivity;

    iput-object p2, p0, Le3/v0;->f:Landroid/net/Uri;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 4

    iget p1, p0, Le3/v0;->d:I

    packed-switch p1, :pswitch_data_1c

    goto :goto_11

    :pswitch_6
    iget-object p1, p0, Le3/v0;->e:Lxyz/aethersx2/android/MainActivity;

    iget-object p2, p0, Le3/v0;->f:Landroid/net/Uri;

    sget v0, Lxyz/aethersx2/android/MainActivity;->E:I

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p1, p2, v0}, Lxyz/aethersx2/android/MainActivity;->w(Landroid/net/Uri;I)V

    return-void

    .line 2
    :goto_11
    iget-object p1, p0, Le3/v0;->e:Lxyz/aethersx2/android/MainActivity;

    iget-object p2, p0, Le3/v0;->f:Landroid/net/Uri;

    sget v0, Lxyz/aethersx2/android/MainActivity;->E:I

    const/4 v0, 0x2

    .line 3
    invoke-virtual {p1, p2, v0}, Lxyz/aethersx2/android/MainActivity;->w(Landroid/net/Uri;I)V

    return-void

    :pswitch_data_1c
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method

###### Class e3.w0 (e3.w0)
.class public final synthetic Le3/w0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/MainActivity;I)V
    .registers 3

    iput p2, p0, Le3/w0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/w0;->e:Lxyz/aethersx2/android/MainActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 5

    iget p1, p0, Le3/w0;->d:I

    packed-switch p1, :pswitch_data_4a

    goto :goto_41

    :pswitch_6
    iget-object p1, p0, Le3/w0;->e:Lxyz/aethersx2/android/MainActivity;

    .line 1
    iget-object v0, p1, Lxyz/aethersx2/android/MainActivity;->t:Landroidx/drawerlayout/widget/DrawerLayout;

    const v1, 0x800003

    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->m(I)Z

    move-result v0

    if-eqz v0, :cond_19

    .line 2
    iget-object p1, p1, Lxyz/aethersx2/android/MainActivity;->t:Landroidx/drawerlayout/widget/DrawerLayout;

    invoke-virtual {p1, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->b(I)V

    goto :goto_25

    .line 3
    :cond_19
    iget-object p1, p1, Lxyz/aethersx2/android/MainActivity;->t:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 4
    invoke-virtual {p1, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->e(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_26

    const/4 v1, 0x1

    .line 5
    invoke-virtual {p1, v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->q(Landroid/view/View;Z)V

    :goto_25
    return-void

    .line 6
    :cond_26
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "No drawer view found with gravity "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    invoke-static {v1}, Landroidx/drawerlayout/widget/DrawerLayout;->j(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 8
    :goto_41
    iget-object p1, p0, Le3/w0;->e:Lxyz/aethersx2/android/MainActivity;

    sget v0, Lxyz/aethersx2/android/MainActivity;->E:I

    .line 9
    invoke-virtual {p1}, Lxyz/aethersx2/android/MainActivity;->E()V

    return-void

    nop

    :pswitch_data_4a
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method

###### Class e3.z0 (e3.z0)
.class public final synthetic Le3/z0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxyz/aethersx2/android/d$c;


# instance fields
.field public final synthetic d:Lxyz/aethersx2/android/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/MainActivity;)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/z0;->d:Lxyz/aethersx2/android/MainActivity;

    return-void
.end method


# virtual methods
.method public final c()V
    .registers 3

    iget-object v0, p0, Le3/z0;->d:Lxyz/aethersx2/android/MainActivity;

    sget v1, Lxyz/aethersx2/android/MainActivity;->E:I

    const/4 v1, 0x1

    .line 1
    invoke-virtual {v0, v1}, Lxyz/aethersx2/android/MainActivity;->G(Z)V

    return-void
.end method
