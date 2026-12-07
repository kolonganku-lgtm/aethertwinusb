###### Class xyz.aethersx2.android.CreateMemoryCardActivity (xyz.aethersx2.android.CreateMemoryCardActivity)
.class public Lxyz/aethersx2/android/CreateMemoryCardActivity;
.super Le/e;
.source "SourceFile"


# static fields
.field public static final synthetic u:I


# instance fields
.field public q:Lcom/google/android/material/datepicker/c;

.field public r:[Landroid/widget/RadioButton;

.field public s:I

.field public t:I


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Le/e;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    .line 3
    iput v0, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .registers 2

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .registers 14

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/q;->onCreate(Landroid/os/Bundle;)V

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    const v0, 0x7f0c001c

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 3
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const v0, 0x7f0900bb

    .line 4
    invoke-static {p1, v0}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Landroid/widget/Button;

    if-eqz v5, :cond_d6

    const v0, 0x7f090156

    .line 5
    invoke-static {p1, v0}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Landroid/widget/RadioButton;

    if-eqz v6, :cond_d6

    const v0, 0x7f090157

    .line 6
    invoke-static {p1, v0}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Landroid/widget/RadioButton;

    if-eqz v7, :cond_d6

    const v0, 0x7f090158

    .line 7
    invoke-static {p1, v0}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Landroid/widget/RadioButton;

    if-eqz v8, :cond_d6

    const v0, 0x7f090159

    .line 8
    invoke-static {p1, v0}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/RadioButton;

    if-eqz v9, :cond_d6

    const v0, 0x7f09015a

    .line 9
    invoke-static {p1, v0}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Landroid/widget/RadioButton;

    if-eqz v10, :cond_d6

    const v0, 0x7f090180

    .line 10
    invoke-static {p1, v0}, Lu0/a;->b(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v11, v1

    check-cast v11, Landroid/widget/EditText;

    if-eqz v11, :cond_d6

    .line 11
    new-instance v0, Lcom/google/android/material/datepicker/c;

    check-cast p1, Landroid/widget/LinearLayout;

    move-object v3, v0

    move-object v4, p1

    invoke-direct/range {v3 .. v11}, Lcom/google/android/material/datepicker/c;-><init>(Landroid/widget/LinearLayout;Landroid/widget/Button;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/EditText;)V

    .line 12
    iput-object v0, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    .line 13
    check-cast p1, Landroid/widget/LinearLayout;

    .line 14
    invoke-virtual {p0, p1}, Le/e;->setContentView(Landroid/view/View;)V

    .line 15
    invoke-virtual {p0}, Le/e;->s()Le/a;

    move-result-object p1

    const/4 v0, 0x1

    if-eqz p1, :cond_7e

    .line 16
    invoke-virtual {p1, v0}, Le/a;->m(Z)V

    .line 17
    :cond_7e
    iget-object p1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->h:Ljava/lang/Object;

    check-cast p1, Landroid/widget/EditText;

    new-instance v1, Lxyz/aethersx2/android/CreateMemoryCardActivity$a;

    invoke-direct {v1, p0}, Lxyz/aethersx2/android/CreateMemoryCardActivity$a;-><init>(Lxyz/aethersx2/android/CreateMemoryCardActivity;)V

    invoke-virtual {p1, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    const/4 p1, 0x5

    new-array p1, p1, [Landroid/widget/RadioButton;

    .line 18
    iget-object v1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object v3, v1, Lcom/google/android/material/datepicker/c;->f:Ljava/lang/Object;

    check-cast v3, Landroid/widget/RadioButton;

    aput-object v3, p1, v2

    iget-object v3, v1, Lcom/google/android/material/datepicker/c;->c:Ljava/lang/Object;

    check-cast v3, Landroid/widget/RadioButton;

    aput-object v3, p1, v0

    const/4 v0, 0x2

    iget-object v3, v1, Lcom/google/android/material/datepicker/c;->d:Ljava/lang/Object;

    check-cast v3, Landroid/widget/RadioButton;

    aput-object v3, p1, v0

    const/4 v0, 0x3

    iget-object v3, v1, Lcom/google/android/material/datepicker/c;->e:Ljava/lang/Object;

    check-cast v3, Landroid/widget/RadioButton;

    aput-object v3, p1, v0

    const/4 v0, 0x4

    iget-object v1, v1, Lcom/google/android/material/datepicker/c;->g:Ljava/lang/Object;

    check-cast v1, Landroid/widget/RadioButton;

    aput-object v1, p1, v0

    iput-object p1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->r:[Landroid/widget/RadioButton;

    .line 19
    array-length v0, p1

    :goto_b5
    if-ge v2, v0, :cond_c4

    aget-object v1, p1, v2

    .line 20
    new-instance v3, Le3/w;

    invoke-direct {v3, p0}, Le3/w;-><init>(Lxyz/aethersx2/android/CreateMemoryCardActivity;)V

    invoke-virtual {v1, v3}, Landroid/widget/RadioButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_b5

    .line 21
    :cond_c4
    iget-object p1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->b:Ljava/lang/Object;

    check-cast p1, Landroid/widget/Button;

    new-instance v0, Le3/n;

    invoke-direct {v0, p0}, Le3/n;-><init>(Lxyz/aethersx2/android/CreateMemoryCardActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    invoke-virtual {p0}, Lxyz/aethersx2/android/CreateMemoryCardActivity;->u()V

    return-void

    .line 23
    :cond_d6
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    .line 24
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Missing required view with ID: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .registers 4

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x102002c

    if-ne v0, v1, :cond_e

    .line 2
    invoke-virtual {p0}, Lxyz/aethersx2/android/CreateMemoryCardActivity;->onBackPressed()V

    const/4 p1, 0x1

    return p1

    .line 3
    :cond_e
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public final u()V
    .registers 3

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    if-ltz v0, :cond_24

    iget-object v0, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object v0, v0, Lcom/google/android/material/datepicker/c;->h:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_19

    goto :goto_24

    .line 2
    :cond_19
    iget-object v0, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object v0, v0, Lcom/google/android/material/datepicker/c;->b:Ljava/lang/Object;

    check-cast v0, Landroid/widget/Button;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setEnabled(Z)V

    goto :goto_2e

    .line 3
    :cond_24
    :goto_24
    iget-object v0, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object v0, v0, Lcom/google/android/material/datepicker/c;->b:Ljava/lang/Object;

    check-cast v0, Landroid/widget/Button;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setEnabled(Z)V

    :goto_2e
    return-void
.end method

###### Class xyz.aethersx2.android.CreateMemoryCardActivity.a (xyz.aethersx2.android.CreateMemoryCardActivity$a)
.class public Lxyz/aethersx2/android/CreateMemoryCardActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxyz/aethersx2/android/CreateMemoryCardActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lxyz/aethersx2/android/CreateMemoryCardActivity;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/CreateMemoryCardActivity;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity$a;->d:Lxyz/aethersx2/android/CreateMemoryCardActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .registers 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_78

    const-string v0, ".ps2"

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_54

    .line 4
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_42

    .line 5
    iget-object v1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity$a;->d:Lxyz/aethersx2/android/CreateMemoryCardActivity;

    .line 6
    iget-object v1, v1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    .line 7
    iget-object v1, v1, Lcom/google/android/material/datepicker/c;->h:Ljava/lang/Object;

    check-cast v1, Landroid/widget/EditText;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_78

    .line 8
    :cond_42
    iget-object v0, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity$a;->d:Lxyz/aethersx2/android/CreateMemoryCardActivity;

    .line 9
    iget-object v0, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    .line 10
    iget-object v0, v0, Lcom/google/android/material/datepicker/c;->h:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    add-int/lit8 p1, p1, -0x4

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    goto :goto_78

    .line 11
    :cond_54
    iget-object v1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity$a;->d:Lxyz/aethersx2/android/CreateMemoryCardActivity;

    .line 12
    iget-object v1, v1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    .line 13
    iget-object v1, v1, Lcom/google/android/material/datepicker/c;->h:Ljava/lang/Object;

    check-cast v1, Landroid/widget/EditText;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, -0x4

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setSelection(I)V

    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_78

    .line 15
    iget-object p1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity$a;->d:Lxyz/aethersx2/android/CreateMemoryCardActivity;

    .line 16
    iget-object p1, p1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    .line 17
    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->h:Ljava/lang/Object;

    check-cast p1, Landroid/widget/EditText;

    const-string v0, ""

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 18
    :cond_78
    :goto_78
    iget-object p1, p0, Lxyz/aethersx2/android/CreateMemoryCardActivity$a;->d:Lxyz/aethersx2/android/CreateMemoryCardActivity;

    sget v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->u:I

    .line 19
    invoke-virtual {p1}, Lxyz/aethersx2/android/CreateMemoryCardActivity;->u()V

    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .registers 5

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .registers 5

    return-void
.end method

###### Class e3.w (e3.w)
.class public final synthetic Le3/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lxyz/aethersx2/android/CreateMemoryCardActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/CreateMemoryCardActivity;)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/w;->a:Lxyz/aethersx2/android/CreateMemoryCardActivity;

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .registers 8

    iget-object v0, p0, Le3/w;->a:Lxyz/aethersx2/android/CreateMemoryCardActivity;

    sget v1, Lxyz/aethersx2/android/CreateMemoryCardActivity;->u:I

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p2, :cond_b

    goto/16 :goto_7e

    .line 1
    :cond_b
    iget-object p2, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->r:[Landroid/widget/RadioButton;

    array-length v1, p2

    const/4 v2, 0x0

    move v3, v2

    :goto_10
    if-ge v3, v1, :cond_1d

    aget-object v4, p2, v3

    if-ne v4, p1, :cond_17

    goto :goto_1a

    .line 2
    :cond_17
    invoke-virtual {v4, v2}, Landroid/widget/RadioButton;->setChecked(Z)V

    :goto_1a
    add-int/lit8 v3, v3, 0x1

    goto :goto_10

    .line 3
    :cond_1d
    iget-object p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->f:Ljava/lang/Object;

    check-cast p1, Landroid/widget/RadioButton;

    invoke-virtual {p1}, Landroid/widget/RadioButton;->isChecked()Z

    move-result p1

    const/4 p2, 0x1

    if-eqz p1, :cond_2f

    .line 4
    iput p2, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    .line 5
    iput p2, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    goto :goto_7b

    .line 6
    :cond_2f
    iget-object p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->c:Ljava/lang/Object;

    check-cast p1, Landroid/widget/RadioButton;

    invoke-virtual {p1}, Landroid/widget/RadioButton;->isChecked()Z

    move-result p1

    const/4 v1, 0x2

    if-eqz p1, :cond_41

    .line 7
    iput p2, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    .line 8
    iput v1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    goto :goto_7b

    .line 9
    :cond_41
    iget-object p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->d:Ljava/lang/Object;

    check-cast p1, Landroid/widget/RadioButton;

    invoke-virtual {p1}, Landroid/widget/RadioButton;->isChecked()Z

    move-result p1

    if-eqz p1, :cond_53

    .line 10
    iput p2, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    const/4 p1, 0x3

    .line 11
    iput p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    goto :goto_7b

    .line 12
    :cond_53
    iget-object p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->e:Ljava/lang/Object;

    check-cast p1, Landroid/widget/RadioButton;

    invoke-virtual {p1}, Landroid/widget/RadioButton;->isChecked()Z

    move-result p1

    if-eqz p1, :cond_65

    .line 13
    iput p2, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    const/4 p1, 0x4

    .line 14
    iput p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    goto :goto_7b

    .line 15
    :cond_65
    iget-object p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->q:Lcom/google/android/material/datepicker/c;

    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->g:Ljava/lang/Object;

    check-cast p1, Landroid/widget/RadioButton;

    invoke-virtual {p1}, Landroid/widget/RadioButton;->isChecked()Z

    move-result p1

    if-eqz p1, :cond_76

    .line 16
    iput v1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    .line 17
    iput v2, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    goto :goto_7b

    :cond_76
    const/4 p1, -0x1

    .line 18
    iput p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->s:I

    .line 19
    iput p1, v0, Lxyz/aethersx2/android/CreateMemoryCardActivity;->t:I

    .line 20
    :goto_7b
    invoke-virtual {v0}, Lxyz/aethersx2/android/CreateMemoryCardActivity;->u()V

    :goto_7e
    return-void
.end method
