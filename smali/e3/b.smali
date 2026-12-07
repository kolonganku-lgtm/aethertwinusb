###### Class e3.b (e3.b)
.class public Le3/b;
.super Landroidx/fragment/app/l;
.source "SourceFile"


# static fields
.field public static final synthetic p0:I


# instance fields
.field public n0:Landroid/content/DialogInterface$OnDismissListener;

.field public o0:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/l;-><init>()V

    return-void
.end method


# virtual methods
.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 5

    const p3, 0x7f0c0033

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public X(Landroid/view/View;Landroid/os/Bundle;)V
    .registers 5

    const p2, 0x7f090058

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/Button;

    new-instance v0, Le3/a;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Le3/a;-><init>(Le3/b;I)V

    invoke-virtual {p2, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p2, 0x7f09012a

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/Button;

    new-instance v0, Le3/a;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Le3/a;-><init>(Le3/b;I)V

    invoke-virtual {p2, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p2, 0x7f090079

    .line 3
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance p2, Le3/a;

    const/4 v0, 0x2

    invoke-direct {p2, p0, v0}, Le3/a;-><init>(Le3/b;I)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    iget-object p1, p0, Le3/b;->n0:Landroid/content/DialogInterface$OnDismissListener;

    if-eqz p1, :cond_3f

    .line 5
    iget-object p2, p0, Landroidx/fragment/app/l;->i0:Landroid/app/Dialog;

    .line 6
    invoke-virtual {p2, p1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    :cond_3f
    return-void
.end method

###### Class e3.a (e3.a)
.class public final synthetic Le3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Le3/b;


# direct methods
.method public synthetic constructor <init>(Le3/b;I)V
    .registers 4

    iput p2, p0, Le3/a;->d:I

    const/4 v0, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/a;->e:Le3/b;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 8

    iget v0, p0, Le3/a;->d:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_ae

    goto/16 :goto_9f

    :pswitch_8
    iget-object v0, p0, Le3/a;->e:Le3/b;

    .line 1
    iget-object v2, v0, Le3/b;->n0:Landroid/content/DialogInterface$OnDismissListener;

    if-eqz v2, :cond_13

    .line 2
    iget-object v3, v0, Landroidx/fragment/app/l;->i0:Landroid/app/Dialog;

    .line 3
    invoke-interface {v2, v3}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    .line 4
    :cond_13
    iget-object v2, v0, Le3/b;->o0:Landroid/view/View$OnClickListener;

    if-eqz v2, :cond_1a

    .line 5
    invoke-interface {v2, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 6
    :cond_1a
    invoke-virtual {v0, v1, v1}, Landroidx/fragment/app/l;->r0(ZZ)V

    return-void

    .line 7
    :pswitch_1e
    iget-object p1, p0, Le3/a;->e:Le3/b;

    sget v0, Le3/b;->p0:I

    .line 8
    iget-object v0, p1, Landroidx/fragment/app/n;->H:Landroid/view/View;

    const v2, 0x7f090092

    .line 9
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const v3, 0x7f090091

    .line 10
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v2, :cond_90

    .line 11
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_90

    if-eqz v0, :cond_90

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_57

    goto :goto_90

    .line 12
    :cond_57
    invoke-static {v2, v0}, Lxyz/aethersx2/android/NativeLibrary;->addPatch(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_81

    .line 13
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v0

    const v3, 0x7f100029

    const/4 v4, 0x1

    new-array v5, v4, [Ljava/lang/Object;

    aput-object v2, v5, v1

    invoke-virtual {p1, v3, v5}, Landroidx/fragment/app/n;->E(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 15
    iget-object v0, p1, Le3/b;->n0:Landroid/content/DialogInterface$OnDismissListener;

    if-eqz v0, :cond_7d

    .line 16
    iget-object v2, p1, Landroidx/fragment/app/l;->i0:Landroid/app/Dialog;

    .line 17
    invoke-interface {v0, v2}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    .line 18
    :cond_7d
    invoke-virtual {p1, v1, v1}, Landroidx/fragment/app/l;->r0(ZZ)V

    goto :goto_9e

    .line 19
    :cond_81
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    const v0, 0x7f100026

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_9e

    .line 20
    :cond_90
    :goto_90
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    const v0, 0x7f100025

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_9e
    return-void

    .line 22
    :goto_9f
    iget-object p1, p0, Le3/a;->e:Le3/b;

    .line 23
    iget-object v0, p1, Le3/b;->n0:Landroid/content/DialogInterface$OnDismissListener;

    if-eqz v0, :cond_aa

    .line 24
    iget-object v2, p1, Landroidx/fragment/app/l;->i0:Landroid/app/Dialog;

    .line 25
    invoke-interface {v0, v2}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    .line 26
    :cond_aa
    invoke-virtual {p1, v1, v1}, Landroidx/fragment/app/l;->r0(ZZ)V

    return-void

    :pswitch_data_ae
    .packed-switch 0x0
        :pswitch_1e
        :pswitch_8
    .end packed-switch
.end method
