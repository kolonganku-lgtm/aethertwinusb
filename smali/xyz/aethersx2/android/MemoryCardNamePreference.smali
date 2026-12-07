###### Class xyz.aethersx2.android.MemoryCardNamePreference (xyz.aethersx2.android.MemoryCardNamePreference)
.class public Lxyz/aethersx2/android/MemoryCardNamePreference;
.super Landroidx/preference/Preference;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/MemoryCardNamePreference$a;
    }
.end annotation


# instance fields
.field public R:I

.field public S:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lxyz/aethersx2/android/MemoryCardNamePreference;->R:I

    .line 3
    iput-boolean p1, p0, Lxyz/aethersx2/android/MemoryCardNamePreference;->S:Z

    .line 4
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->I(Z)V

    .line 5
    new-instance v0, Lxyz/aethersx2/android/MemoryCardNamePreference$a;

    invoke-direct {v0}, Lxyz/aethersx2/android/MemoryCardNamePreference$a;-><init>()V

    .line 6
    iput-object v0, p0, Landroidx/preference/Preference;->P:Landroidx/preference/Preference$g;

    .line 7
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    .line 8
    invoke-virtual {p0, p1}, Lxyz/aethersx2/android/MemoryCardNamePreference;->T(I)V

    return-void
.end method

.method public static final R(I)Ljava/lang/String;
    .registers 3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const-string p0, "MemoryCards/Slot%d_Filename"

    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final S()Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_e

    .line 2
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, v2, v1}, Lx0/e;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    .line 4
    :cond_e
    invoke-virtual {p0}, Landroidx/preference/Preference;->k()Landroid/content/SharedPreferences;

    move-result-object v0

    if-eqz v0, :cond_1b

    .line 5
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 6
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1b
    return-object v1
.end method

.method public T(I)V
    .registers 2

    .line 1
    iput p1, p0, Lxyz/aethersx2/android/MemoryCardNamePreference;->R:I

    .line 2
    invoke-static {p1}, Lxyz/aethersx2/android/MemoryCardNamePreference;->R(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    return-void
.end method

.method public t(Lx0/h;)V
    .registers 2

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->t(Lx0/h;)V

    return-void
.end method

.method public u()V
    .registers 17

    move-object/from16 v0, p0

    const/4 v1, 0x1

    .line 1
    invoke-static {v1}, Lxyz/aethersx2/android/NativeLibrary;->getAvailableMemoryCards(Z)[Lxyz/aethersx2/android/MemoryCardInfo;

    move-result-object v2

    .line 2
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-virtual/range {p0 .. p0}, Lxyz/aethersx2/android/MemoryCardNamePreference;->S()Ljava/lang/String;

    move-result-object v5

    .line 5
    iget-boolean v6, v0, Lxyz/aethersx2/android/MemoryCardNamePreference;->S:Z

    const/4 v7, 0x0

    const/4 v8, -0x1

    if-eqz v6, :cond_31

    if-nez v5, :cond_22

    .line 6
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v6

    move v8, v6

    .line 7
    :cond_22
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    iget-object v6, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v9, 0x7f10008e

    .line 9
    invoke-virtual {v6, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_31
    if-gez v8, :cond_3d

    .line 10
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_3d

    .line 11
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v8

    :cond_3d
    const-string v6, ""

    .line 12
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    iget-object v6, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v9, 0x7f1000d3

    .line 14
    invoke-virtual {v6, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v2, :cond_c4

    .line 15
    invoke-static {v2}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 16
    array-length v9, v2

    const/4 v10, 0x0

    :goto_55
    if-ge v10, v9, :cond_c4

    aget-object v11, v2, v10

    .line 17
    invoke-virtual {v11}, Lxyz/aethersx2/android/MemoryCardInfo;->getName()Ljava/lang/String;

    move-result-object v12

    .line 18
    invoke-virtual/range {p0 .. p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v13

    const/4 v14, 0x2

    if-eqz v13, :cond_7f

    move v15, v1

    :goto_65
    if-gt v15, v14, :cond_7f

    .line 19
    iget v6, v0, Lxyz/aethersx2/android/MemoryCardNamePreference;->R:I

    if-ne v15, v6, :cond_6c

    goto :goto_7c

    .line 20
    :cond_6c
    invoke-static {v15}, Lxyz/aethersx2/android/MemoryCardNamePreference;->R(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v13, v6, v7}, Lx0/e;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v12}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_7c

    :goto_7a
    move v6, v1

    goto :goto_a0

    :cond_7c
    :goto_7c
    add-int/lit8 v15, v15, 0x1

    goto :goto_65

    .line 21
    :cond_7f
    invoke-virtual/range {p0 .. p0}, Landroidx/preference/Preference;->k()Landroid/content/SharedPreferences;

    move-result-object v6

    if-eqz v6, :cond_9f

    move v13, v1

    :goto_86
    if-gt v13, v14, :cond_9f

    .line 22
    iget v15, v0, Lxyz/aethersx2/android/MemoryCardNamePreference;->R:I

    if-ne v13, v15, :cond_8d

    goto :goto_9c

    .line 23
    :cond_8d
    invoke-static {v13}, Lxyz/aethersx2/android/MemoryCardNamePreference;->R(I)Ljava/lang/String;

    move-result-object v15

    invoke-interface {v6, v15, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-static {v15, v12}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15

    if-eqz v15, :cond_9c

    goto :goto_7a

    :cond_9c
    :goto_9c
    add-int/lit8 v13, v13, 0x1

    goto :goto_86

    :cond_9f
    const/4 v6, 0x0

    :goto_a0
    if-eqz v6, :cond_a3

    goto :goto_c1

    .line 24
    :cond_a3
    invoke-virtual {v11}, Lxyz/aethersx2/android/MemoryCardInfo;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_b1

    .line 25
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v8

    .line 26
    :cond_b1
    invoke-virtual {v11}, Lxyz/aethersx2/android/MemoryCardInfo;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    iget-object v6, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 28
    invoke-virtual {v11, v6}, Lxyz/aethersx2/android/MemoryCardInfo;->getDescription(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_c1
    add-int/lit8 v10, v10, 0x1

    goto :goto_55

    .line 29
    :cond_c4
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v2

    new-array v2, v2, [Ljava/lang/String;

    .line 30
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 31
    new-instance v4, Landroidx/appcompat/app/d$a;

    .line 32
    iget-object v5, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 33
    invoke-direct {v4, v5}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 34
    iget-object v5, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v6, 0x7f1000da

    new-array v7, v1, [Ljava/lang/Object;

    .line 35
    iget v9, v0, Lxyz/aethersx2/android/MemoryCardNamePreference;->R:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x0

    aput-object v9, v7, v10

    invoke-virtual {v5, v6, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    .line 36
    iget-object v6, v4, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v5, v6, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 37
    new-instance v5, Le3/l;

    invoke-direct {v5, v0, v3}, Le3/l;-><init>(Lxyz/aethersx2/android/MemoryCardNamePreference;Ljava/util/ArrayList;)V

    .line 38
    iput-object v2, v6, Landroidx/appcompat/app/AlertController$b;->p:[Ljava/lang/CharSequence;

    .line 39
    iput-object v5, v6, Landroidx/appcompat/app/AlertController$b;->r:Landroid/content/DialogInterface$OnClickListener;

    .line 40
    iput v8, v6, Landroidx/appcompat/app/AlertController$b;->w:I

    .line 41
    iput-boolean v1, v6, Landroidx/appcompat/app/AlertController$b;->v:Z

    .line 42
    invoke-virtual {v4}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    .line 43
    invoke-virtual {v4}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    return-void
.end method

###### Class xyz.aethersx2.android.MemoryCardNamePreference.a (xyz.aethersx2.android.MemoryCardNamePreference$a)
.class public Lxyz/aethersx2/android/MemoryCardNamePreference$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/preference/Preference$g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/MemoryCardNamePreference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/preference/Preference$g<",
        "Lxyz/aethersx2/android/MemoryCardNamePreference;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/preference/Preference;)Ljava/lang/CharSequence;
    .registers 4

    .line 1
    check-cast p1, Lxyz/aethersx2/android/MemoryCardNamePreference;

    .line 2
    invoke-virtual {p1}, Lxyz/aethersx2/android/MemoryCardNamePreference;->S()Ljava/lang/String;

    move-result-object v0

    .line 3
    iget-boolean v1, p1, Lxyz/aethersx2/android/MemoryCardNamePreference;->S:Z

    if-eqz v1, :cond_16

    if-nez v0, :cond_16

    .line 4
    iget-object p1, p1, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v0, 0x7f10008e

    .line 5
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_40

    .line 6
    :cond_16
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_26

    .line 7
    iget-object p1, p1, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v0, 0x7f1000d3

    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_40

    .line 9
    :cond_26
    invoke-virtual {p1}, Lxyz/aethersx2/android/MemoryCardNamePreference;->S()Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-static {v0}, Lxyz/aethersx2/android/NativeLibrary;->getMemoryCardInfo(Ljava/lang/String;)Lxyz/aethersx2/android/MemoryCardInfo;

    move-result-object v0

    if-nez v0, :cond_3a

    .line 11
    iget-object p1, p1, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v0, 0x7f1000de

    .line 12
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_40

    .line 13
    :cond_3a
    iget-object p1, p1, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 14
    invoke-virtual {v0, p1}, Lxyz/aethersx2/android/MemoryCardInfo;->getDescription(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    :goto_40
    return-object p1
.end method
