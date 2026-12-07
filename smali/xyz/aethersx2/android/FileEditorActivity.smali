###### Class xyz.aethersx2.android.FileEditorActivity (xyz.aethersx2.android.FileEditorActivity)
.class public Lxyz/aethersx2/android/FileEditorActivity;
.super Le3/k;
.source "SourceFile"


# static fields
.field public static final synthetic v:I


# instance fields
.field public t:Landroid/net/Uri;

.field public u:Landroid/widget/EditText;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Le3/k;-><init>()V

    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .registers 4

    .line 1
    new-instance v0, Landroidx/appcompat/app/d$a;

    invoke-direct {v0, p0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f10005c

    .line 2
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/d$a;->h(I)Landroidx/appcompat/app/d$a;

    const v1, 0x7f100071

    .line 3
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/d$a;->b(I)Landroidx/appcompat/app/d$a;

    .line 4
    new-instance v1, Le3/j0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Le3/j0;-><init>(Lxyz/aethersx2/android/FileEditorActivity;I)V

    const v2, 0x7f10005f

    invoke-virtual {v0, v2, v1}, Landroidx/appcompat/app/d$a;->e(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 5
    new-instance v1, Le3/j0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Le3/j0;-><init>(Lxyz/aethersx2/android/FileEditorActivity;I)V

    const v2, 0x7f10005b

    invoke-virtual {v0, v2, v1}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 6
    sget-object v1, Le3/d;->k:Le3/d;

    const v2, 0x7f100058

    invoke-virtual {v0, v2, v1}, Landroidx/appcompat/app/d$a;->d(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 7
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .registers 5

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/q;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c001e

    .line 2
    invoke-virtual {p0, p1}, Le/e;->setContentView(I)V

    .line 3
    invoke-virtual {p0}, Le/e;->s()Le/a;

    move-result-object p1

    if-eqz p1, :cond_14

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, Le/a;->m(Z)V

    :cond_14
    const p1, 0x7f09021e

    .line 5
    invoke-virtual {p0, p1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/EditText;

    iput-object p1, p0, Lxyz/aethersx2/android/FileEditorActivity;->u:Landroid/widget/EditText;

    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/FileEditorActivity;->t:Landroid/net/Uri;

    if-eqz p1, :cond_5d

    .line 7
    invoke-static {p0, p1}, Lxyz/aethersx2/android/FileHelper;->getDocumentNameFromUri(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_35

    .line 8
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    goto :goto_3e

    .line 9
    :cond_35
    iget-object p1, p0, Lxyz/aethersx2/android/FileEditorActivity;->t:Landroid/net/Uri;

    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 10
    :goto_3e
    iget-object p1, p0, Lxyz/aethersx2/android/FileEditorActivity;->t:Landroid/net/Uri;

    const/high16 v0, 0x100000

    invoke-static {p0, p1, v0}, Lxyz/aethersx2/android/FileHelper;->readBytesFromUri(Landroid/content/Context;Landroid/net/Uri;I)[B

    move-result-object p1

    if-eqz p1, :cond_55

    .line 11
    iget-object v0, p0, Lxyz/aethersx2/android/FileEditorActivity;->u:Landroid/widget/EditText;

    new-instance v1, Ljava/lang/String;

    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v1, p1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_5d

    .line 12
    :cond_55
    iget-object p1, p0, Lxyz/aethersx2/android/FileEditorActivity;->u:Landroid/widget/EditText;

    const v0, 0x7f100072

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setText(I)V

    :cond_5d
    :goto_5d
    return-void
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;)Z
    .registers 4

    .line 1
    invoke-virtual {p0}, Le/e;->getMenuInflater()Landroid/view/MenuInflater;

    move-result-object v0

    const/high16 v1, 0x7f0d0000

    invoke-virtual {v0, v1, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const/4 p1, 0x1

    return p1
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .registers 5

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x102002c

    const/4 v2, 0x1

    if-eq v0, v1, :cond_18

    const v1, 0x7f0901bc

    if-eq v0, v1, :cond_14

    .line 2
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    move-result p1

    return p1

    .line 3
    :cond_14
    invoke-virtual {p0}, Lxyz/aethersx2/android/FileEditorActivity;->u()V

    return v2

    .line 4
    :cond_18
    invoke-virtual {p0}, Lxyz/aethersx2/android/FileEditorActivity;->onBackPressed()V

    return v2
.end method

.method public final u()V
    .registers 4

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    iget-object v1, p0, Lxyz/aethersx2/android/FileEditorActivity;->t:Landroid/net/Uri;

    const-string v2, "wt"

    invoke-virtual {v0, v1, v2}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;Ljava/lang/String;)Ljava/io/OutputStream;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/FileEditorActivity;->u:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    .line 3
    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_1f} :catch_20

    goto :goto_2f

    :catch_20
    move-exception v0

    .line 4
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    const v0, 0x7f100073

    const/4 v1, 0x1

    .line 5
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    :goto_2f
    const/4 v0, -0x1

    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

###### Class e3.j0 (e3.j0)
.class public final synthetic Le3/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/FileEditorActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/FileEditorActivity;I)V
    .registers 3

    iput p2, p0, Le3/j0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/j0;->e:Lxyz/aethersx2/android/FileEditorActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 3

    iget p1, p0, Le3/j0;->d:I

    packed-switch p1, :pswitch_data_1a

    goto :goto_e

    :pswitch_6
    iget-object p1, p0, Le3/j0;->e:Lxyz/aethersx2/android/FileEditorActivity;

    sget p2, Lxyz/aethersx2/android/FileEditorActivity;->v:I

    .line 1
    invoke-virtual {p1}, Lxyz/aethersx2/android/FileEditorActivity;->u()V

    return-void

    .line 2
    :goto_e
    iget-object p1, p0, Le3/j0;->e:Lxyz/aethersx2/android/FileEditorActivity;

    sget p2, Lxyz/aethersx2/android/FileEditorActivity;->v:I

    const/4 p2, 0x0

    .line 3
    invoke-virtual {p1, p2}, Landroid/app/Activity;->setResult(I)V

    .line 4
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void

    :pswitch_data_1a
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method
