###### Class androidx.appcompat.widget.o0 (androidx.appcompat.widget.o0)
.class public Landroidx/appcompat/widget/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/e$a;


# instance fields
.field public final synthetic d:Landroidx/appcompat/widget/q0;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/q0;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/o0;->d:Landroidx/appcompat/widget/q0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/appcompat/view/menu/e;)V
    .registers 2

    return-void
.end method

.method public b(Landroidx/appcompat/view/menu/e;Landroid/view/MenuItem;)Z
    .registers 9

    .line 1
    iget-object p1, p0, Landroidx/appcompat/widget/o0;->d:Landroidx/appcompat/widget/q0;

    iget-object p1, p1, Landroidx/appcompat/widget/q0;->d:Landroidx/appcompat/widget/q0$a;

    const/4 v0, 0x0

    if-eqz p1, :cond_136

    .line 2
    check-cast p1, Le3/y0;

    iget-object v1, p1, Le3/y0;->a:Ljava/lang/Object;

    check-cast v1, Lxyz/aethersx2/android/MainActivity;

    iget-object p1, p1, Le3/y0;->b:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/GameListEntry;

    sget v2, Lxyz/aethersx2/android/MainActivity;->E:I

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-interface {p2}, Landroid/view/MenuItem;->getItemId()I

    move-result p2

    const/4 v2, 0x1

    const v3, 0x7f090105

    if-ne p2, v3, :cond_29

    .line 4
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lxyz/aethersx2/android/MainActivity;->C(Ljava/lang/String;)V

    goto/16 :goto_135

    :cond_29
    const v3, 0x7f090103

    if-ne p2, v3, :cond_84

    .line 5
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getSerial()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_135

    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getCRC()I

    move-result p2

    if-nez p2, :cond_3c

    goto/16 :goto_135

    .line 6
    :cond_3c
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getSerial()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getCRC()I

    move-result v3

    invoke-static {v1, p2, v3, v0}, Lxyz/aethersx2/android/h;->a(Landroid/content/Context;Ljava/lang/String;IZ)Ljava/util/List;

    move-result-object p2

    .line 7
    move-object v0, p2

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5d

    const p1, 0x7f10012a

    .line 8
    invoke-static {v1, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto/16 :goto_135

    .line 9
    :cond_5d
    new-instance v0, Landroidx/appcompat/app/d$a;

    invoke-direct {v0, v1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 10
    new-instance v3, Landroid/widget/ListView;

    invoke-direct {v3, v1}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    .line 11
    new-instance v4, Lxyz/aethersx2/android/h$a;

    invoke-direct {v4, v1, p2}, Lxyz/aethersx2/android/h$a;-><init>(Landroid/content/Context;Ljava/util/List;)V

    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 12
    iget-object v4, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v3, v4, Landroidx/appcompat/app/AlertController$b;->s:Landroid/view/View;

    .line 13
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object v0

    .line 14
    new-instance v4, Le3/x0;

    invoke-direct {v4, v1, p1, p2, v0}, Le3/x0;-><init>(Lxyz/aethersx2/android/MainActivity;Lxyz/aethersx2/android/GameListEntry;Ljava/util/List;Landroidx/appcompat/app/d;)V

    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 15
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    goto/16 :goto_135

    :cond_84
    const v3, 0x7f090104

    if-ne p2, v3, :cond_9e

    .line 16
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object p1

    .line 17
    new-instance p2, Landroid/content/Intent;

    const-class v0, Lxyz/aethersx2/android/GamePropertiesActivity;

    invoke-direct {p2, v1, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "path"

    .line 18
    invoke-virtual {p2, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    invoke-virtual {v1, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    goto/16 :goto_135

    :cond_9e
    const v3, 0x7f090101

    if-ne p2, v3, :cond_ca

    .line 20
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object p1

    .line 21
    new-instance p2, Landroid/content/Intent;

    const-string v0, "android.intent.action.GET_CONTENT"

    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v0, "image/*"

    .line 22
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "android.intent.category.OPENABLE"

    .line 23
    invoke-virtual {p2, v0}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    iput-object p1, v1, Lxyz/aethersx2/android/MainActivity;->A:Ljava/lang/String;

    const p1, 0x7f1000df

    .line 25
    invoke-virtual {v1, p1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object p1

    const/4 p2, 0x5

    invoke-virtual {v1, p1, p2}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    goto :goto_135

    :cond_ca
    const v3, 0x7f090102

    if-ne p2, v3, :cond_136

    .line 26
    const-class p2, Landroid/content/pm/ShortcutManager;

    invoke-virtual {v1, p2}, Landroid/app/Activity;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/content/pm/ShortcutManager;

    if-eqz p2, :cond_129

    .line 27
    invoke-virtual {p2}, Landroid/content/pm/ShortcutManager;->isRequestPinShortcutSupported()Z

    move-result v3

    if-nez v3, :cond_e0

    goto :goto_129

    .line 28
    :cond_e0
    new-instance v3, Landroid/content/Intent;

    const-class v4, Lxyz/aethersx2/android/EmulationActivity;

    invoke-direct {v3, v1, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v4, "android.intent.action.VIEW"

    .line 29
    invoke-virtual {v3, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 30
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object v4

    const-string v5, "bootPath"

    invoke-virtual {v3, v5, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    new-instance v4, Landroid/content/pm/ShortcutInfo$Builder;

    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v1, v5}, Landroid/content/pm/ShortcutInfo$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    invoke-virtual {v4, v3}, Landroid/content/pm/ShortcutInfo$Builder;->setIntent(Landroid/content/Intent;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 33
    invoke-virtual {p1, v1}, Lxyz/aethersx2/android/GameListEntry;->getIconForLauncher(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v3

    invoke-virtual {v4, v3}, Landroid/content/pm/ShortcutInfo$Builder;->setIcon(Landroid/graphics/drawable/Icon;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 34
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getTitle()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Landroid/content/pm/ShortcutInfo$Builder;->setShortLabel(Ljava/lang/CharSequence;)Landroid/content/pm/ShortcutInfo$Builder;

    new-array v3, v2, [Ljava/lang/Object;

    .line 35
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getTitle()Ljava/lang/String;

    move-result-object p1

    aput-object p1, v3, v0

    const-string p1, "%s (PCSX2)"

    invoke-static {p1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, p1}, Landroid/content/pm/ShortcutInfo$Builder;->setLongLabel(Ljava/lang/CharSequence;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 36
    invoke-virtual {v4}, Landroid/content/pm/ShortcutInfo$Builder;->build()Landroid/content/pm/ShortcutInfo;

    move-result-object p1

    const/4 v0, 0x0

    .line 37
    invoke-virtual {p2, p1, v0}, Landroid/content/pm/ShortcutManager;->requestPinShortcut(Landroid/content/pm/ShortcutInfo;Landroid/content/IntentSender;)Z

    move-result v0

    :cond_129
    :goto_129
    if-nez v0, :cond_135

    const p1, 0x7f100036

    .line 38
    invoke-static {v1, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :cond_135
    :goto_135
    move v0, v2

    :cond_136
    return v0
.end method

###### Class e3.x0 (e3.x0)
.class public final synthetic Le3/x0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic d:Lxyz/aethersx2/android/MainActivity;

.field public final synthetic e:Lxyz/aethersx2/android/GameListEntry;

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:Landroidx/appcompat/app/d;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/MainActivity;Lxyz/aethersx2/android/GameListEntry;Ljava/util/List;Landroidx/appcompat/app/d;)V
    .registers 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/x0;->d:Lxyz/aethersx2/android/MainActivity;

    iput-object p2, p0, Le3/x0;->e:Lxyz/aethersx2/android/GameListEntry;

    iput-object p3, p0, Le3/x0;->f:Ljava/util/List;

    iput-object p4, p0, Le3/x0;->g:Landroidx/appcompat/app/d;

    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .registers 8

    iget-object p1, p0, Le3/x0;->d:Lxyz/aethersx2/android/MainActivity;

    iget-object p2, p0, Le3/x0;->e:Lxyz/aethersx2/android/GameListEntry;

    iget-object p4, p0, Le3/x0;->f:Ljava/util/List;

    iget-object p5, p0, Le3/x0;->g:Landroidx/appcompat/app/d;

    sget v0, Lxyz/aethersx2/android/MainActivity;->E:I

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lxyz/aethersx2/android/EmulationActivity;

    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 2
    invoke-virtual {p2}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object p2

    const-string v1, "bootPath"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 3
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lxyz/aethersx2/android/h;

    .line 4
    iget-object p2, p2, Lxyz/aethersx2/android/h;->d:Ljava/lang/String;

    const-string p3, "saveStatePath"

    .line 5
    invoke-virtual {v0, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 6
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 7
    invoke-virtual {p5}, Le/m;->dismiss()V

    return-void
.end method
