###### Class e3.m (e3.m)
.class public final synthetic Le3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Le3/p;


# direct methods
.method public synthetic constructor <init>(Le3/p;I)V
    .registers 4

    iput p2, p0, Le3/m;->d:I

    const/4 v0, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/m;->e:Le3/p;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 5

    iget p1, p0, Le3/m;->d:I

    packed-switch p1, :pswitch_data_34

    goto :goto_18

    :pswitch_6
    iget-object p1, p0, Le3/m;->e:Le3/p;

    const/4 p2, 0x0

    .line 1
    iput-object p2, p1, Le3/p;->f:Ljava/lang/String;

    .line 2
    invoke-virtual {p1}, Le3/p;->c()V

    .line 3
    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    return-void

    .line 4
    :pswitch_12
    iget-object p1, p0, Le3/m;->e:Le3/p;

    .line 5
    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    return-void

    .line 6
    :goto_18
    iget-object p1, p0, Le3/m;->e:Le3/p;

    .line 7
    invoke-virtual {p1}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f030003

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v0

    .line 8
    aget-object p2, v0, p2

    iput-object p2, p1, Le3/p;->f:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Le3/p;->c()V

    .line 10
    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    return-void

    :pswitch_data_34
    .packed-switch 0x0
        :pswitch_12
        :pswitch_6
    .end packed-switch
.end method
