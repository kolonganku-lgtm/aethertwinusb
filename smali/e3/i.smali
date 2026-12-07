###### Class e3.i (e3.i)
.class public final synthetic Le3/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Le3/k;)V
    .registers 5

    const/4 v0, 0x2

    iput v0, p0, Le3/i;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/i;->f:Ljava/lang/Object;

    iput-object p2, p0, Le3/i;->e:Ljava/lang/Object;

    iput-object p3, p0, Le3/i;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/AndroidProgressCallback;Ljava/lang/String;Lxyz/aethersx2/android/AndroidProgressCallback$b;)V
    .registers 5

    const/4 v0, 0x0

    iput v0, p0, Le3/i;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/i;->e:Ljava/lang/Object;

    iput-object p2, p0, Le3/i;->f:Ljava/lang/Object;

    iput-object p3, p0, Le3/i;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/d;Lxyz/aethersx2/android/AndroidProgressCallback;[Lxyz/aethersx2/android/GameListEntry;)V
    .registers 5

    const/4 v0, 0x1

    iput v0, p0, Le3/i;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/i;->f:Ljava/lang/Object;

    iput-object p2, p0, Le3/i;->e:Ljava/lang/Object;

    iput-object p3, p0, Le3/i;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 7

    iget v0, p0, Le3/i;->d:I

    packed-switch v0, :pswitch_data_94

    goto/16 :goto_83

    :pswitch_7
    iget-object v0, p0, Le3/i;->f:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/d;

    iget-object v1, p0, Le3/i;->e:Ljava/lang/Object;

    check-cast v1, Lxyz/aethersx2/android/AndroidProgressCallback;

    iget-object v2, p0, Le3/i;->g:Ljava/lang/Object;

    check-cast v2, [Lxyz/aethersx2/android/GameListEntry;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    :try_start_16
    invoke-virtual {v1}, Lxyz/aethersx2/android/AndroidProgressCallback;->dismiss()V
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_19} :catch_1a

    goto :goto_25

    :catch_1a
    move-exception v1

    const-string v3, "GameList"

    const-string v4, "Exception dismissing refresh progress"

    .line 2
    invoke-static {v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    invoke-virtual {v1}, Ljava/lang/Exception;->printStackTrace()V

    .line 4
    :goto_25
    iput-object v2, v0, Lxyz/aethersx2/android/d;->b:[Lxyz/aethersx2/android/GameListEntry;

    .line 5
    invoke-virtual {v0}, Lxyz/aethersx2/android/d;->a()V

    return-void

    .line 6
    :pswitch_2b
    iget-object v0, p0, Le3/i;->e:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/AndroidProgressCallback;

    iget-object v1, p0, Le3/i;->f:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Le3/i;->g:Ljava/lang/Object;

    check-cast v2, Lxyz/aethersx2/android/AndroidProgressCallback$b;

    .line 7
    new-instance v3, Landroidx/appcompat/app/d$a;

    iget-object v4, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    invoke-direct {v3, v4}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    iget-object v4, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    const v5, 0x7f10002a

    .line 8
    invoke-virtual {v4, v5}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 9
    iget-object v5, v3, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v4, v5, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 10
    iput-object v1, v5, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    .line 11
    iget-object v1, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    const v4, 0x7f10002f

    .line 12
    invoke-virtual {v1, v4}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    new-instance v4, Le3/c;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v5}, Le3/c;-><init>(Lxyz/aethersx2/android/AndroidProgressCallback$b;I)V

    invoke-virtual {v3, v1, v4}, Landroidx/appcompat/app/d$a;->f(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    iget-object v0, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    const v1, 0x7f10002c

    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Le3/c;

    const/4 v4, 0x1

    invoke-direct {v1, v2, v4}, Le3/c;-><init>(Lxyz/aethersx2/android/AndroidProgressCallback$b;I)V

    .line 14
    iget-object v4, v3, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v4, Landroidx/appcompat/app/AlertController$b;->i:Ljava/lang/CharSequence;

    .line 15
    iput-object v1, v4, Landroidx/appcompat/app/AlertController$b;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 16
    new-instance v0, Le3/f;

    invoke-direct {v0, v2}, Le3/f;-><init>(Lxyz/aethersx2/android/AndroidProgressCallback$b;)V

    .line 17
    iput-object v0, v4, Landroidx/appcompat/app/AlertController$b;->n:Landroid/content/DialogInterface$OnDismissListener;

    .line 18
    invoke-virtual {v3}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void

    .line 20
    :goto_83
    iget-object v0, p0, Le3/i;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Le3/i;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Le3/i;->g:Ljava/lang/Object;

    check-cast v2, Le3/k;

    invoke-static {v0, v1, v2}, Lxyz/aethersx2/android/NativeLibrary;->g(Ljava/lang/String;Ljava/lang/String;Le3/k;)V

    return-void

    nop

    :pswitch_data_94
    .packed-switch 0x0
        :pswitch_2b
        :pswitch_7
    .end packed-switch
.end method

###### Class e3.c (e3.c)
.class public final synthetic Le3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/AndroidProgressCallback$b;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/AndroidProgressCallback$b;I)V
    .registers 4

    iput p2, p0, Le3/c;->d:I

    const/4 v0, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/c;->e:Lxyz/aethersx2/android/AndroidProgressCallback$b;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 4

    iget p2, p0, Le3/c;->d:I

    packed-switch p2, :pswitch_data_18

    goto :goto_f

    :pswitch_6
    iget-object p2, p0, Le3/c;->e:Lxyz/aethersx2/android/AndroidProgressCallback$b;

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p2, Lxyz/aethersx2/android/AndroidProgressCallback$b;->a:Z

    .line 2
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void

    .line 3
    :goto_f
    iget-object p2, p0, Le3/c;->e:Lxyz/aethersx2/android/AndroidProgressCallback$b;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p2, Lxyz/aethersx2/android/AndroidProgressCallback$b;->a:Z

    .line 5
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void

    :pswitch_data_18
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method
