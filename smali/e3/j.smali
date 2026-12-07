###### Class e3.j (e3.j)
.class public final synthetic Le3/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/AndroidProgressCallback;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/AndroidProgressCallback;Ljava/lang/String;Ljava/lang/Object;I)V
    .registers 5

    iput p4, p0, Le3/j;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/j;->e:Lxyz/aethersx2/android/AndroidProgressCallback;

    iput-object p2, p0, Le3/j;->f:Ljava/lang/String;

    iput-object p3, p0, Le3/j;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 8

    iget v0, p0, Le3/j;->d:I

    const v1, 0x7f10002d

    packed-switch v0, :pswitch_data_74

    goto :goto_42

    :pswitch_9
    iget-object v0, p0, Le3/j;->e:Lxyz/aethersx2/android/AndroidProgressCallback;

    iget-object v2, p0, Le3/j;->f:Ljava/lang/String;

    iget-object v3, p0, Le3/j;->g:Ljava/lang/Object;

    .line 1
    new-instance v4, Landroidx/appcompat/app/d$a;

    iget-object v5, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    iget-object v5, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    const v6, 0x7f10002b

    .line 2
    invoke-virtual {v5, v6}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 3
    iget-object v6, v4, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v5, v6, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 4
    iput-object v2, v6, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    .line 5
    iget-object v0, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    .line 6
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Le3/d;->f:Le3/d;

    invoke-virtual {v4, v0, v1}, Landroidx/appcompat/app/d$a;->f(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    new-instance v0, Le3/e;

    const/4 v1, 0x1

    invoke-direct {v0, v3, v1}, Le3/e;-><init>(Ljava/lang/Object;I)V

    .line 7
    iget-object v1, v4, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->n:Landroid/content/DialogInterface$OnDismissListener;

    .line 8
    invoke-virtual {v4}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void

    .line 10
    :goto_42
    iget-object v0, p0, Le3/j;->e:Lxyz/aethersx2/android/AndroidProgressCallback;

    iget-object v2, p0, Le3/j;->f:Ljava/lang/String;

    iget-object v3, p0, Le3/j;->g:Ljava/lang/Object;

    .line 11
    new-instance v4, Landroidx/appcompat/app/d$a;

    iget-object v5, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 12
    iget-object v5, v4, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    const-string v6, "Error"

    iput-object v6, v5, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 13
    iput-object v2, v5, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    .line 14
    iget-object v0, v0, Lxyz/aethersx2/android/AndroidProgressCallback;->a:Landroid/app/Activity;

    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Le3/d;->e:Le3/d;

    invoke-virtual {v4, v0, v1}, Landroidx/appcompat/app/d$a;->f(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    new-instance v0, Le3/e;

    const/4 v1, 0x0

    invoke-direct {v0, v3, v1}, Le3/e;-><init>(Ljava/lang/Object;I)V

    .line 16
    iget-object v1, v4, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->n:Landroid/content/DialogInterface$OnDismissListener;

    .line 17
    invoke-virtual {v4}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void

    :pswitch_data_74
    .packed-switch 0x0
        :pswitch_9
    .end packed-switch
.end method

###### Class e3.e (e3.e)
.class public final synthetic Le3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .registers 4

    iput p2, p0, Le3/e;->d:I

    const/4 v0, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/e;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .registers 3

    iget p1, p0, Le3/e;->d:I

    packed-switch p1, :pswitch_data_1c

    goto :goto_11

    :pswitch_6
    iget-object p1, p0, Le3/e;->e:Ljava/lang/Object;

    .line 1
    monitor-enter p1

    .line 2
    :try_start_9
    invoke-virtual {p1}, Ljava/lang/Object;->notify()V

    .line 3
    monitor-exit p1

    return-void

    :catchall_e
    move-exception v0

    monitor-exit p1
    :try_end_10
    .catchall {:try_start_9 .. :try_end_10} :catchall_e

    throw v0

    .line 4
    :goto_11
    iget-object p1, p0, Le3/e;->e:Ljava/lang/Object;

    .line 5
    monitor-enter p1

    .line 6
    :try_start_14
    invoke-virtual {p1}, Ljava/lang/Object;->notify()V

    .line 7
    monitor-exit p1

    return-void

    :catchall_19
    move-exception v0

    monitor-exit p1
    :try_end_1b
    .catchall {:try_start_14 .. :try_end_1b} :catchall_19

    throw v0

    :pswitch_data_1c
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method
