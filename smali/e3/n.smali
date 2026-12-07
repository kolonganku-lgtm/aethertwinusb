###### Class e3.n (e3.n)
.class public final synthetic Le3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Le3/n0;)V
    .registers 3

    const/4 v0, 0x5

    iput v0, p0, Le3/n;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Le3/p;)V
    .registers 3

    const/4 v0, 0x0

    iput v0, p0, Le3/n;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Le3/x;)V
    .registers 3

    const/4 v0, 0x2

    iput v0, p0, Le3/n;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/CreateMemoryCardActivity;)V
    .registers 3

    const/4 v0, 0x1

    iput v0, p0, Le3/n;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/EmulationActivity;)V
    .registers 3

    const/4 v0, 0x3

    iput v0, p0, Le3/n;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/FloatSpinBoxPreference;)V
    .registers 3

    const/4 v0, 0x4

    iput v0, p0, Le3/n;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/IntSpinBoxPreference;)V
    .registers 3

    const/4 v0, 0x6

    iput v0, p0, Le3/n;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/j;)V
    .registers 3

    const/4 v0, 0x7

    iput v0, p0, Le3/n;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 8

    iget p1, p0, Le3/n;->d:I

    const/4 v0, 0x0

    const-string v1, "Failed to start ACTION_OPEN_DOCUMENT_TREE intent."

    const/16 v2, 0x40

    const-string v3, "android.intent.extra.LOCAL_ONLY"

    const-string v4, "android.intent.action.OPEN_DOCUMENT_TREE"

    const/4 v5, 0x1

    packed-switch p1, :pswitch_data_19c

    goto/16 :goto_16a

    :pswitch_11
    iget-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/IntSpinBoxPreference;

    .line 1
    iget-object v1, p1, Lxyz/aethersx2/android/IntSpinBoxPreference;->Y:Landroid/widget/CheckBox;

    invoke-virtual {v1}, Landroid/widget/CheckBox;->isChecked()Z

    move-result v1

    if-eqz v1, :cond_2d

    .line 2
    iget v0, p1, Lxyz/aethersx2/android/IntSpinBoxPreference;->U:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p1, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->E(I)Z

    goto :goto_32

    .line 4
    :cond_2d
    iput-object v0, p1, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    .line 5
    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->F(Ljava/lang/String;)Z

    .line 6
    :goto_32
    invoke-virtual {p1}, Lxyz/aethersx2/android/IntSpinBoxPreference;->R()V

    return-void

    .line 7
    :pswitch_36
    iget-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    check-cast p1, Le3/n0;

    sget v0, Le3/n0;->Z:I

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 9
    invoke-virtual {v0, v3, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 10
    invoke-virtual {v0, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 11
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 12
    :try_start_4d
    invoke-virtual {p1, v0, v5}, Landroidx/fragment/app/n;->q0(Landroid/content/Intent;I)V
    :try_end_50
    .catch Ljava/lang/Exception; {:try_start_4d .. :try_end_50} :catch_51

    goto :goto_5c

    .line 13
    :catch_51
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, v1, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_5c
    return-void

    .line 14
    :pswitch_5d
    iget-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/FloatSpinBoxPreference;

    .line 15
    iget-object v1, p1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Z:Landroid/widget/CheckBox;

    invoke-virtual {v1}, Landroid/widget/CheckBox;->isChecked()Z

    move-result v1

    if-eqz v1, :cond_79

    .line 16
    iget v0, p1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->U:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iput-object v0, p1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->D(F)Z

    goto :goto_7e

    .line 18
    :cond_79
    iput-object v0, p1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    .line 19
    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->F(Ljava/lang/String;)Z

    .line 20
    :goto_7e
    invoke-virtual {p1}, Lxyz/aethersx2/android/FloatSpinBoxPreference;->R()V

    return-void

    .line 21
    :pswitch_82
    iget-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/EmulationActivity;

    sget v0, Lxyz/aethersx2/android/EmulationActivity;->D:I

    .line 22
    invoke-virtual {p1}, Lxyz/aethersx2/android/EmulationActivity;->y()V

    .line 23
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.GET_CONTENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "*/*"

    .line 24
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "android.intent.category.OPENABLE"

    .line 25
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    const v1, 0x7f100115

    .line 26
    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v0

    const/4 v1, 0x3

    invoke-virtual {p1, v0, v1}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void

    .line 27
    :pswitch_ac
    iget-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    check-cast p1, Le3/x;

    .line 28
    iget-object p1, p1, Le3/x;->X:Lxyz/aethersx2/android/MainActivity;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {v0, v3, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 31
    invoke-virtual {v0, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 32
    invoke-virtual {v0, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const/4 v2, 0x7

    .line 33
    :try_start_c4
    invoke-virtual {p1, v0, v2}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_c7
    .catch Ljava/lang/Exception; {:try_start_c4 .. :try_end_c7} :catch_c8

    goto :goto_cf

    .line 34
    :catch_c8
    invoke-static {p1, v1, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_cf
    return-void

    .line 35
    :pswitch_d0
    iget-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/CreateMemoryCardActivity;

    .line 36
    iget-object v0, p1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object v0, v0, Lcom/google/android/material/datepicker/c;->h:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 37
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_134

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x5

    if-lt v1, v2, :cond_134

    iget v1, p1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    if-ltz v1, :cond_134

    iget v1, p1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    if-gez v1, :cond_f8

    goto :goto_134

    .line 38
    :cond_f8
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->getMemoryCardInfo(Ljava/lang/String;)Lxyz/aethersx2/android/MemoryCardInfo;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_111

    new-array v1, v5, [Ljava/lang/Object;

    aput-object v0, v1, v2

    const-string v0, "A memory card named \'%s\' already exists."

    .line 39
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 40
    invoke-static {p1, v0, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_134

    .line 42
    :cond_111
    iget v1, p1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    iget v3, p1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    invoke-static {v0, v1, v3}, Lxyz/aethersx2/android/NativeLibrary;->createMemoryCard(Ljava/lang/String;II)Z

    move-result v1

    if-nez v1, :cond_11c

    goto :goto_134

    :cond_11c
    new-array v1, v5, [Ljava/lang/Object;

    aput-object v0, v1, v2

    const-string v0, "Memory card \'%s\' created."

    .line 43
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    const/4 v0, -0x1

    .line 44
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setResult(I)V

    .line 45
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    :cond_134
    :goto_134
    return-void

    .line 46
    :pswitch_135
    iget-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    check-cast p1, Le3/p;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-virtual {p1}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const v1, 0x7f100044

    .line 48
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, Le3/m;

    const/4 v2, 0x2

    invoke-direct {v1, p1, v2}, Le3/m;-><init>(Le3/p;I)V

    const p1, 0x7f030002

    .line 49
    invoke-virtual {v0, p1, v1}, Landroid/app/AlertDialog$Builder;->setItems(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    sget-object v0, Le3/d;->h:Le3/d;

    const v1, 0x7f100058

    .line 50
    invoke-virtual {p1, v1, v0}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p1

    .line 52
    invoke-virtual {p1}, Landroid/app/AlertDialog;->show()V

    return-void

    .line 53
    :goto_16a
    iget-object p1, p0, Le3/n;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/j;

    sget v0, Lxyz/aethersx2/android/j;->w:I

    .line 54
    new-instance v0, Landroidx/appcompat/app/d$a;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 55
    new-instance v1, Le3/q;

    invoke-direct {v1, p1}, Le3/q;-><init>(Lxyz/aethersx2/android/j;)V

    .line 56
    iget-object p1, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iget-object v2, p1, Landroidx/appcompat/app/AlertController$b;->a:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f030046

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object v2

    iput-object v2, p1, Landroidx/appcompat/app/AlertController$b;->p:[Ljava/lang/CharSequence;

    .line 57
    iget-object p1, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v1, p1, Landroidx/appcompat/app/AlertController$b;->r:Landroid/content/DialogInterface$OnClickListener;

    .line 58
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void

    nop

    :pswitch_data_19c
    .packed-switch 0x0
        :pswitch_135
        :pswitch_d0
        :pswitch_ac
        :pswitch_82
        :pswitch_5d
        :pswitch_36
        :pswitch_11
    .end packed-switch
.end method
