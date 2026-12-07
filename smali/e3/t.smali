###### Class e3.t (e3.t)
.class public final synthetic Le3/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/preference/Preference$d;
.implements Landroidx/preference/Preference$e;


# instance fields
.field public final synthetic a:Lxyz/aethersx2/android/b$a;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/b$a;I)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/t;->a:Lxyz/aethersx2/android/b$a;

    return-void
.end method


# virtual methods
.method public a(Landroidx/preference/Preference;Ljava/lang/Object;)Z
    .registers 3

    iget-object p1, p0, Le3/t;->a:Lxyz/aethersx2/android/b$a;

    .line 1
    invoke-virtual {p1}, Lxyz/aethersx2/android/b$a;->y0()V

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/b$a;->x0(Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method

.method public b(Landroidx/preference/Preference;)Z
    .registers 4

    iget-object p1, p0, Le3/t;->a:Lxyz/aethersx2/android/b$a;

    .line 1
    new-instance v0, Landroidx/appcompat/app/d$a;

    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f10004f

    .line 2
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/d$a;->b(I)Landroidx/appcompat/app/d$a;

    .line 3
    new-instance v1, Le3/q;

    invoke-direct {v1, p1}, Le3/q;-><init>(Lxyz/aethersx2/android/b$a;)V

    const p1, 0x7f1000ab

    invoke-virtual {v0, p1, v1}, Landroidx/appcompat/app/d$a;->e(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 4
    sget-object p1, Le3/d;->j:Le3/d;

    const v1, 0x7f1000aa

    invoke-virtual {v0, v1, p1}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    const/4 p1, 0x1

    return p1
.end method
