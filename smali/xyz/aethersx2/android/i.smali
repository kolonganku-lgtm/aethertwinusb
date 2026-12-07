###### Class xyz.aethersx2.android.i (xyz.aethersx2.android.i)
.class public Lxyz/aethersx2/android/i;
.super Landroidx/fragment/app/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/i$d;,
        Lxyz/aethersx2/android/i$a;,
        Lxyz/aethersx2/android/i$c;,
        Lxyz/aethersx2/android/i$b;,
        Lxyz/aethersx2/android/i$e;
    }
.end annotation


# static fields
.field public static final synthetic Z:I


# instance fields
.field public X:Lxyz/aethersx2/android/i$d;

.field public Y:Landroidx/viewpager2/widget/ViewPager2;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/n;-><init>()V

    return-void
.end method


# virtual methods
.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 5

    const p3, 0x7f0c003a

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public X(Landroid/view/View;Landroid/os/Bundle;)V
    .registers 5

    .line 1
    new-instance p2, Lxyz/aethersx2/android/i$d;

    invoke-direct {p2, p0}, Lxyz/aethersx2/android/i$d;-><init>(Landroidx/fragment/app/n;)V

    iput-object p2, p0, Lxyz/aethersx2/android/i;->X:Lxyz/aethersx2/android/i$d;

    const p2, 0x7f09024a

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/viewpager2/widget/ViewPager2;

    iput-object p2, p0, Lxyz/aethersx2/android/i;->Y:Landroidx/viewpager2/widget/ViewPager2;

    .line 3
    iget-object v0, p0, Lxyz/aethersx2/android/i;->X:Lxyz/aethersx2/android/i$d;

    invoke-virtual {p2, v0}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    const p2, 0x7f09020c

    .line 4
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/tabs/TabLayout;

    .line 5
    new-instance p2, Lcom/google/android/material/tabs/c;

    iget-object v0, p0, Lxyz/aethersx2/android/i;->Y:Landroidx/viewpager2/widget/ViewPager2;

    new-instance v1, Le3/s;

    invoke-direct {v1, p0}, Le3/s;-><init>(Lxyz/aethersx2/android/i;)V

    invoke-direct {p2, p1, v0, v1}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/c$b;)V

    .line 6
    invoke-virtual {p2}, Lcom/google/android/material/tabs/c;->a()V

    return-void
.end method

###### Class xyz.aethersx2.android.i.a (xyz.aethersx2.android.i$a)
.class public Lxyz/aethersx2/android/i$a;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 5

    const p1, 0x7f130001

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/preference/b;->u0(ILjava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p1

    const/4 p2, 0x2

    new-array p2, p2, [Ljava/lang/Object;

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const/4 v1, 0x0

    aput-object v0, p2, v1

    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    const/4 v1, 0x1

    aput-object v0, p2, v1

    const-string v0, "%s %s"

    .line 3
    invoke-static {v0, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "__DEVICE_INFO__"

    .line 4
    invoke-static {p1, v0, p2}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/PreferenceScreen;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getDriverInfo()Ljava/lang/String;

    move-result-object p1

    .line 6
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p2

    if-nez p1, :cond_37

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    const v0, 0x7f10015b

    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    :cond_37
    const-string v0, "__DRIVER_INFO__"

    .line 8
    invoke-static {p2, v0, p1}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/PreferenceScreen;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

###### Class xyz.aethersx2.android.i.b (xyz.aethersx2.android.i$b)
.class public Lxyz/aethersx2/android/i$b;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final synthetic h0:I


# instance fields
.field public f0:I

.field public g0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lxyz/aethersx2/android/RadioButtonPreference;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lxyz/aethersx2/android/i$b;->f0:I

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lxyz/aethersx2/android/i$b;->g0:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public K(IILandroid/content/Intent;)V
    .registers 5

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/i$b;->f0:I

    if-eq p1, v0, :cond_8

    .line 2
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/n;->K(IILandroid/content/Intent;)V

    return-void

    :cond_8
    const/4 p1, -0x1

    if-ne p2, p1, :cond_1c

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p2

    invoke-static {p1, p2}, Lxyz/aethersx2/android/NativeLibrary;->importBIOS(Landroid/content/Context;Landroid/net/Uri;)Z

    move-result p1

    if-eqz p1, :cond_1c

    .line 4
    invoke-virtual {p0}, Lxyz/aethersx2/android/i$b;->v0()V

    :cond_1c
    return-void
.end method

.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 3

    .line 1
    iget-object p1, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceManager;->createPreferenceScreen(Landroid/content/Context;)Landroidx/preference/PreferenceScreen;

    move-result-object p1

    .line 3
    invoke-virtual {p0, p1}, Landroidx/preference/b;->t0(Landroidx/preference/PreferenceScreen;)V

    .line 4
    invoke-virtual {p0}, Lxyz/aethersx2/android/i$b;->v0()V

    return-void
.end method

.method public final v0()V
    .registers 10

    .line 1
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/preference/PreferenceGroup;->V()V

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/i$b;->g0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 3
    new-instance v0, Landroidx/preference/Preference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;)V

    const v1, 0x7f10017c

    .line 4
    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->M(I)V

    const v1, 0x7f1001bc

    .line 5
    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->K(I)V

    const v1, 0x108002b

    .line 6
    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->H(I)V

    .line 7
    new-instance v1, Le3/s;

    invoke-direct {v1, p0}, Le3/s;-><init>(Lxyz/aethersx2/android/i$b;)V

    .line 8
    iput-object v1, v0, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 9
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 10
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getDataDirectory()Ljava/lang/String;

    move-result-object v0

    const-string v1, "bios"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object v0

    invoke-interface {v0}, Ljava/nio/file/Path;->toAbsolutePath()Ljava/nio/file/Path;

    move-result-object v0

    invoke-interface {v0}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 12
    invoke-virtual {v1}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "Filenames/BIOS"

    const/4 v3, 0x0

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 13
    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v2}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_d7

    .line 15
    array-length v2, v0

    const/4 v4, 0x0

    :goto_65
    if-ge v4, v2, :cond_d7

    aget-object v5, v0, v4

    .line 16
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lxyz/aethersx2/android/NativeLibrary;->getBIOSDescription(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_74

    goto :goto_d4

    .line 17
    :cond_74
    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    .line 18
    new-instance v7, Lxyz/aethersx2/android/RadioButtonPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v8

    .line 19
    invoke-direct {v7, v8, v3}, Lxyz/aethersx2/android/RadioButtonPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 20
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    .line 21
    invoke-virtual {v7, v6}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    .line 22
    invoke-virtual {v7, v5}, Landroidx/preference/Preference;->L(Ljava/lang/CharSequence;)V

    .line 23
    invoke-virtual {v7, v8}, Landroidx/preference/TwoStatePreference;->R(Z)V

    .line 24
    new-instance v8, Le3/y0;

    invoke-direct {v8, p0, v5}, Le3/y0;-><init>(Lxyz/aethersx2/android/i$b;Ljava/lang/String;)V

    .line 25
    iput-object v8, v7, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    const-string v5, "USA"

    .line 26
    invoke-virtual {v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_a4

    const v5, 0x7f08006b

    .line 27
    invoke-virtual {v7, v5}, Landroidx/preference/Preference;->H(I)V

    goto :goto_c8

    :cond_a4
    const-string v5, "Europe"

    .line 28
    invoke-virtual {v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_b3

    const v5, 0x7f080069

    .line 29
    invoke-virtual {v7, v5}, Landroidx/preference/Preference;->H(I)V

    goto :goto_c8

    :cond_b3
    const-string v5, "Japan"

    .line 30
    invoke-virtual {v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_c2

    const v5, 0x7f08006a

    .line 31
    invoke-virtual {v7, v5}, Landroidx/preference/Preference;->H(I)V

    goto :goto_c8

    :cond_c2
    const v5, 0x7f080080

    .line 32
    invoke-virtual {v7, v5}, Landroidx/preference/Preference;->H(I)V

    .line 33
    :goto_c8
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v5

    invoke-virtual {v5, v7}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 34
    iget-object v5, p0, Lxyz/aethersx2/android/i$b;->g0:Ljava/util/ArrayList;

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_d4
    add-int/lit8 v4, v4, 0x1

    goto :goto_65

    :cond_d7
    return-void
.end method

###### Class xyz.aethersx2.android.i.c (xyz.aethersx2.android.i$c)
.class public Lxyz/aethersx2/android/i$c;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# static fields
.field public static final synthetic f0:I


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 11

    const p1, 0x7f130008

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/preference/b;->u0(ILjava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p1

    const-string p2, "__CREATE_NEW_MEMORY_CARD__"

    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p1

    if-eqz p1, :cond_19

    .line 3
    new-instance p2, Le3/s;

    invoke-direct {p2, p0}, Le3/s;-><init>(Lxyz/aethersx2/android/i$c;)V

    .line 4
    iput-object p2, p1, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    :cond_19
    const/4 p1, 0x1

    move p2, p1

    :goto_1b
    const/4 v0, 0x2

    if-gt p2, v0, :cond_98

    .line 5
    new-instance v1, Landroidx/preference/PreferenceCategory;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    .line 6
    invoke-direct {v1, v2, v3}, Landroidx/preference/PreferenceCategory;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v2

    const v4, 0x7f1000ca

    new-array v5, p1, [Ljava/lang/Object;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v7, 0x0

    aput-object v6, v5, v7

    invoke-virtual {v2, v4, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    .line 8
    invoke-virtual {v1, v7}, Landroidx/preference/Preference;->I(Z)V

    .line 9
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 10
    new-instance v2, Landroidx/preference/SwitchPreferenceCompat;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v4

    .line 11
    invoke-direct {v2, v4, v3}, Landroidx/preference/SwitchPreferenceCompat;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-array v3, p1, [Ljava/lang/Object;

    .line 12
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v3, v7

    const-string v4, "MemoryCards/Slot%d_Enable"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    if-gt p2, v0, :cond_67

    move v0, p1

    goto :goto_68

    :cond_67
    move v0, v7

    .line 13
    :goto_68
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 14
    iput-object v0, v2, Landroidx/preference/Preference;->x:Ljava/lang/Object;

    const v0, 0x7f1000d4

    .line 15
    invoke-virtual {v2, v0}, Landroidx/preference/Preference;->M(I)V

    const v0, 0x7f1000d5

    .line 16
    invoke-virtual {v2, v0}, Landroidx/preference/Preference;->K(I)V

    .line 17
    invoke-virtual {v2, v7}, Landroidx/preference/Preference;->I(Z)V

    .line 18
    invoke-virtual {v1, v2}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 19
    new-instance v0, Lxyz/aethersx2/android/MemoryCardNamePreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v0, v2}, Lxyz/aethersx2/android/MemoryCardNamePreference;-><init>(Landroid/content/Context;)V

    const v2, 0x7f1000d9

    .line 20
    invoke-virtual {v0, v2}, Landroidx/preference/Preference;->M(I)V

    .line 21
    invoke-virtual {v0, p2}, Lxyz/aethersx2/android/MemoryCardNamePreference;->T(I)V

    .line 22
    invoke-virtual {v1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_1b

    :cond_98
    return-void
.end method

###### Class xyz.aethersx2.android.i.d (xyz.aethersx2.android.i$d)
.class public Lxyz/aethersx2/android/i$d;
.super Landroidx/viewpager2/adapter/FragmentStateAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# direct methods
.method public constructor <init>(Landroidx/fragment/app/n;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Landroidx/viewpager2/adapter/FragmentStateAdapter;-><init>(Landroidx/fragment/app/n;)V

    return-void
.end method


# virtual methods
.method public c()I
    .registers 2

    const/16 v0, 0x8

    return v0
.end method

.method public p(I)Landroidx/fragment/app/n;
    .registers 3

    packed-switch p1, :pswitch_data_46

    .line 1
    new-instance p1, Landroidx/fragment/app/n;

    invoke-direct {p1}, Landroidx/fragment/app/n;-><init>()V

    return-object p1

    .line 2
    :pswitch_9
    new-instance p1, Lxyz/aethersx2/android/i$a;

    invoke-direct {p1}, Lxyz/aethersx2/android/i$a;-><init>()V

    return-object p1

    .line 3
    :pswitch_f
    new-instance p1, Lxyz/aethersx2/android/i$b;

    invoke-direct {p1}, Lxyz/aethersx2/android/i$b;-><init>()V

    return-object p1

    .line 4
    :pswitch_15
    new-instance p1, Le3/n0;

    invoke-direct {p1}, Le3/n0;-><init>()V

    return-object p1

    .line 5
    :pswitch_1b
    new-instance p1, Lxyz/aethersx2/android/i$c;

    invoke-direct {p1}, Lxyz/aethersx2/android/i$c;-><init>()V

    return-object p1

    .line 6
    :pswitch_21
    new-instance p1, Lxyz/aethersx2/android/i$e;

    const v0, 0x7f130002

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/i$e;-><init>(I)V

    return-object p1

    .line 7
    :pswitch_2a
    new-instance p1, Lxyz/aethersx2/android/i$e;

    const v0, 0x7f130007

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/i$e;-><init>(I)V

    return-object p1

    .line 8
    :pswitch_33
    new-instance p1, Lxyz/aethersx2/android/i$e;

    const v0, 0x7f13000f

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/i$e;-><init>(I)V

    return-object p1

    .line 9
    :pswitch_3c
    new-instance p1, Lxyz/aethersx2/android/i$e;

    const v0, 0x7f130005

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/i$e;-><init>(I)V

    return-object p1

    nop

    :pswitch_data_46
    .packed-switch 0x0
        :pswitch_3c
        :pswitch_33
        :pswitch_2a
        :pswitch_21
        :pswitch_1b
        :pswitch_15
        :pswitch_f
        :pswitch_9
    .end packed-switch
.end method

###### Class xyz.aethersx2.android.i.e (xyz.aethersx2.android.i$e)
.class public Lxyz/aethersx2/android/i$e;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public final f0:I


# direct methods
.method public constructor <init>(I)V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    .line 2
    iput p1, p0, Lxyz/aethersx2/android/i$e;->f0:I

    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 3

    .line 1
    iget p1, p0, Lxyz/aethersx2/android/i$e;->f0:I

    invoke-virtual {p0, p1, p2}, Landroidx/preference/b;->u0(ILjava/lang/String;)V

    return-void
.end method
