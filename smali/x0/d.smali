###### Class x0.d (x0.d)
.class public Lx0/d;
.super Landroidx/preference/a;
.source "SourceFile"


# instance fields
.field public v0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public w0:Z

.field public x0:[Ljava/lang/CharSequence;

.field public y0:[Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/preference/a;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lx0/d;->v0:Ljava/util/Set;

    return-void
.end method


# virtual methods
.method public N(Landroid/os/Bundle;)V
    .registers 5

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/a;->N(Landroid/os/Bundle;)V

    const/4 v0, 0x0

    if-nez p1, :cond_33

    .line 2
    invoke-virtual {p0}, Landroidx/preference/a;->v0()Landroidx/preference/DialogPreference;

    move-result-object p1

    check-cast p1, Landroidx/preference/MultiSelectListPreference;

    .line 3
    iget-object v1, p1, Landroidx/preference/MultiSelectListPreference;->X:[Ljava/lang/CharSequence;

    if-eqz v1, :cond_2b

    .line 4
    iget-object v1, p1, Landroidx/preference/MultiSelectListPreference;->Y:[Ljava/lang/CharSequence;

    if-eqz v1, :cond_2b

    .line 5
    iget-object v1, p0, Lx0/d;->v0:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 6
    iget-object v1, p0, Lx0/d;->v0:Ljava/util/Set;

    .line 7
    iget-object v2, p1, Landroidx/preference/MultiSelectListPreference;->Z:Ljava/util/Set;

    .line 8
    invoke-interface {v1, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 9
    iput-boolean v0, p0, Lx0/d;->w0:Z

    .line 10
    iget-object v0, p1, Landroidx/preference/MultiSelectListPreference;->X:[Ljava/lang/CharSequence;

    .line 11
    iput-object v0, p0, Lx0/d;->x0:[Ljava/lang/CharSequence;

    .line 12
    iget-object p1, p1, Landroidx/preference/MultiSelectListPreference;->Y:[Ljava/lang/CharSequence;

    .line 13
    iput-object p1, p0, Lx0/d;->y0:[Ljava/lang/CharSequence;

    goto :goto_5b

    .line 14
    :cond_2b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "MultiSelectListPreference requires an entries array and an entryValues array."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_33
    iget-object v1, p0, Lx0/d;->v0:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 16
    iget-object v1, p0, Lx0/d;->v0:Ljava/util/Set;

    const-string v2, "MultiSelectListPreferenceDialogFragmentCompat.values"

    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    const-string v1, "MultiSelectListPreferenceDialogFragmentCompat.changed"

    .line 17
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lx0/d;->w0:Z

    const-string v0, "MultiSelectListPreferenceDialogFragmentCompat.entries"

    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequenceArray(Ljava/lang/String;)[Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lx0/d;->x0:[Ljava/lang/CharSequence;

    const-string v0, "MultiSelectListPreferenceDialogFragmentCompat.entryValues"

    .line 19
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequenceArray(Ljava/lang/String;)[Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, p0, Lx0/d;->y0:[Ljava/lang/CharSequence;

    :goto_5b
    return-void
.end method

.method public U(Landroid/os/Bundle;)V
    .registers 4

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/a;->U(Landroid/os/Bundle;)V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Lx0/d;->v0:Ljava/util/Set;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v1, "MultiSelectListPreferenceDialogFragmentCompat.values"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 3
    iget-boolean v0, p0, Lx0/d;->w0:Z

    const-string v1, "MultiSelectListPreferenceDialogFragmentCompat.changed"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 4
    iget-object v0, p0, Lx0/d;->x0:[Ljava/lang/CharSequence;

    const-string v1, "MultiSelectListPreferenceDialogFragmentCompat.entries"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequenceArray(Ljava/lang/String;[Ljava/lang/CharSequence;)V

    .line 5
    iget-object v0, p0, Lx0/d;->y0:[Ljava/lang/CharSequence;

    const-string v1, "MultiSelectListPreferenceDialogFragmentCompat.entryValues"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequenceArray(Ljava/lang/String;[Ljava/lang/CharSequence;)V

    return-void
.end method

.method public x0(Z)V
    .registers 3

    if-eqz p1, :cond_19

    .line 1
    iget-boolean p1, p0, Lx0/d;->w0:Z

    if-eqz p1, :cond_19

    .line 2
    invoke-virtual {p0}, Landroidx/preference/a;->v0()Landroidx/preference/DialogPreference;

    move-result-object p1

    check-cast p1, Landroidx/preference/MultiSelectListPreference;

    .line 3
    iget-object v0, p0, Lx0/d;->v0:Ljava/util/Set;

    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->a(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_19

    .line 4
    iget-object v0, p0, Lx0/d;->v0:Ljava/util/Set;

    invoke-virtual {p1, v0}, Landroidx/preference/MultiSelectListPreference;->R(Ljava/util/Set;)V

    :cond_19
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lx0/d;->w0:Z

    return-void
.end method

.method public y0(Landroidx/appcompat/app/d$a;)V
    .registers 7

    .line 1
    iget-object v0, p0, Lx0/d;->y0:[Ljava/lang/CharSequence;

    array-length v0, v0

    .line 2
    new-array v1, v0, [Z

    const/4 v2, 0x0

    :goto_6
    if-ge v2, v0, :cond_1b

    .line 3
    iget-object v3, p0, Lx0/d;->v0:Ljava/util/Set;

    iget-object v4, p0, Lx0/d;->y0:[Ljava/lang/CharSequence;

    aget-object v4, v4, v2

    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    aput-boolean v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_6

    .line 4
    :cond_1b
    iget-object v0, p0, Lx0/d;->x0:[Ljava/lang/CharSequence;

    new-instance v2, Lx0/d$a;

    invoke-direct {v2, p0}, Lx0/d$a;-><init>(Lx0/d;)V

    .line 5
    iget-object p1, p1, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, p1, Landroidx/appcompat/app/AlertController$b;->p:[Ljava/lang/CharSequence;

    .line 6
    iput-object v2, p1, Landroidx/appcompat/app/AlertController$b;->x:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    .line 7
    iput-object v1, p1, Landroidx/appcompat/app/AlertController$b;->t:[Z

    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p1, Landroidx/appcompat/app/AlertController$b;->u:Z

    return-void
.end method

###### Class x0.d.a (x0.d$a)
.class public Lx0/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnMultiChoiceClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx0/d;->y0(Landroidx/appcompat/app/d$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lx0/d;


# direct methods
.method public constructor <init>(Lx0/d;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lx0/d$a;->a:Lx0/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;IZ)V
    .registers 6

    if-eqz p3, :cond_18

    .line 1
    iget-object p1, p0, Lx0/d$a;->a:Lx0/d;

    iget-boolean p3, p1, Lx0/d;->w0:Z

    iget-object v0, p1, Lx0/d;->v0:Ljava/util/Set;

    iget-object v1, p1, Lx0/d;->y0:[Ljava/lang/CharSequence;

    aget-object p2, v1, p2

    .line 2
    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p2

    .line 3
    invoke-interface {v0, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p2, p3

    iput-boolean p2, p1, Lx0/d;->w0:Z

    goto :goto_2d

    .line 4
    :cond_18
    iget-object p1, p0, Lx0/d$a;->a:Lx0/d;

    iget-boolean p3, p1, Lx0/d;->w0:Z

    iget-object v0, p1, Lx0/d;->v0:Ljava/util/Set;

    iget-object v1, p1, Lx0/d;->y0:[Ljava/lang/CharSequence;

    aget-object p2, v1, p2

    .line 5
    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p2

    .line 6
    invoke-interface {v0, p2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result p2

    or-int/2addr p2, p3

    iput-boolean p2, p1, Lx0/d;->w0:Z

    :goto_2d
    return-void
.end method
