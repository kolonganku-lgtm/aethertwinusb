###### Class e3.x (e3.x)
.class public Le3/x;
.super Landroidx/fragment/app/n;
.source "SourceFile"


# instance fields
.field public X:Lxyz/aethersx2/android/MainActivity;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/MainActivity;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/n;-><init>()V

    const v0, 0x7f0c0035

    .line 2
    iput v0, p0, Landroidx/fragment/app/n;->U:I

    .line 3
    iput-object p1, p0, Le3/x;->X:Lxyz/aethersx2/android/MainActivity;

    return-void
.end method


# virtual methods
.method public X(Landroid/view/View;Landroid/os/Bundle;)V
    .registers 6

    const p2, 0x7f090208

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    const-string v2, ".bin/.iso (ISO Disc Images)\n.chd (Compressed Hunks of Data)\n.cso (Compressed ISO)\n.gz (Gzip Compressed ISO)"

    aput-object v2, v0, v1

    const v1, 0x7f1000a6

    .line 2
    invoke-virtual {p0, v1, v0}, Landroidx/fragment/app/n;->E(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 3
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p2, 0x7f090059

    .line 4
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance p2, Le3/n;

    invoke-direct {p2, p0}, Le3/n;-><init>(Le3/x;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
