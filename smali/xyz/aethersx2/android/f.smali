###### Class xyz.aethersx2.android.f (xyz.aethersx2.android.f)
.class public Lxyz/aethersx2/android/f;
.super Landroidx/fragment/app/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/f$d;,
        Lxyz/aethersx2/android/f$c;,
        Lxyz/aethersx2/android/f$b;,
        Lxyz/aethersx2/android/f$a;,
        Lxyz/aethersx2/android/f$e;
    }
.end annotation


# static fields
.field public static final synthetic c0:I


# instance fields
.field public final X:Lxyz/aethersx2/android/GameListEntry;

.field public Y:Lxyz/aethersx2/android/f$d;

.field public Z:Landroidx/viewpager2/widget/ViewPager2;

.field public final a0:Le3/s0;

.field public final b0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lxyz/aethersx2/android/f$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/GameListEntry;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/n;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lxyz/aethersx2/android/f;->b0:Ljava/util/ArrayList;

    .line 3
    iput-object p1, p0, Lxyz/aethersx2/android/f;->X:Lxyz/aethersx2/android/GameListEntry;

    .line 4
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getCRC()I

    move-result p1

    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->getGameSettingsPath(I)Ljava/lang/String;

    move-result-object p1

    .line 5
    new-instance v0, Le3/s0;

    invoke-direct {v0, p1}, Le3/s0;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    .line 6
    iget-boolean p1, v0, Le3/s0;->c:Z

    if-eqz p1, :cond_2e

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    const v0, 0x7f10007e

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :cond_2e
    return-void
.end method

.method public static r0(Lxyz/aethersx2/android/f;Z)V
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    .line 2
    iget-object v0, v0, Le3/s0;->a:Ljava/lang/String;

    .line 3
    invoke-static {v0, p1}, Lxyz/aethersx2/android/NativeLibrary;->setDefaultSettingsToIni(Ljava/lang/String;Z)V

    .line 4
    iget-object p1, p0, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    invoke-virtual {p1}, Le3/s0;->g()V

    .line 5
    invoke-virtual {p0}, Lxyz/aethersx2/android/f;->u0()V

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p0

    const p1, 0x7f100081

    const/4 v0, 0x1

    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    return-void
.end method


# virtual methods
.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 5

    const p3, 0x7f0c0034

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public X(Landroid/view/View;Landroid/os/Bundle;)V
    .registers 5

    .line 1
    new-instance p2, Lxyz/aethersx2/android/f$d;

    invoke-direct {p2, p0}, Lxyz/aethersx2/android/f$d;-><init>(Lxyz/aethersx2/android/f;)V

    iput-object p2, p0, Lxyz/aethersx2/android/f;->Y:Lxyz/aethersx2/android/f$d;

    const p2, 0x7f09024a

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/viewpager2/widget/ViewPager2;

    iput-object p2, p0, Lxyz/aethersx2/android/f;->Z:Landroidx/viewpager2/widget/ViewPager2;

    .line 3
    iget-object v0, p0, Lxyz/aethersx2/android/f;->Y:Lxyz/aethersx2/android/f$d;

    invoke-virtual {p2, v0}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    const p2, 0x7f09020c

    .line 4
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/tabs/TabLayout;

    .line 5
    new-instance p2, Lcom/google/android/material/tabs/c;

    iget-object v0, p0, Lxyz/aethersx2/android/f;->Z:Landroidx/viewpager2/widget/ViewPager2;

    sget-object v1, Le3/o0;->a:Le3/o0;

    invoke-direct {p2, p1, v0, v1}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/c$b;)V

    .line 6
    invoke-virtual {p2}, Lcom/google/android/material/tabs/c;->a()V

    return-void
.end method

.method public final s0(Landroid/content/SharedPreferences;Ljava/lang/String;)Z
    .registers 9

    .line 1
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_67

    const/4 v0, 0x1

    const/4 v2, 0x0

    .line 2
    :try_start_9
    invoke-interface {p1, p2, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2
    :try_end_d
    .catch Ljava/lang/ClassCastException; {:try_start_9 .. :try_end_d} :catch_e

    goto :goto_5f

    .line 3
    :catch_e
    :try_start_e
    invoke-interface {p1, p2, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2
    :try_end_16
    .catch Ljava/lang/ClassCastException; {:try_start_e .. :try_end_16} :catch_17

    goto :goto_5f

    :catch_17
    const/4 v3, 0x0

    .line 4
    :try_start_18
    invoke-interface {p1, p2, v3}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v2
    :try_end_20
    .catch Ljava/lang/ClassCastException; {:try_start_18 .. :try_end_20} :catch_21

    goto :goto_5f

    .line 5
    :catch_21
    :try_start_21
    invoke-interface {p1, p2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_2a

    const-string p1, "true"

    goto :goto_2c

    :cond_2a
    const-string p1, "false"
    :try_end_2c
    .catch Ljava/lang/ClassCastException; {:try_start_21 .. :try_end_2c} :catch_2e

    :goto_2c
    move-object v2, p1

    goto :goto_5f

    .line 6
    :catch_2e
    :try_start_2e
    invoke-interface {p1, p2, v2}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object p1

    if-eqz p1, :cond_5f

    .line 7
    invoke-interface {p1}, Ljava/util/Set;->size()I

    move-result v3

    if-ne v3, v0, :cond_45

    .line 8
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    goto :goto_2c

    :cond_45
    const-string v3, "GameProperties"

    const-string v4, "%s has %d values, cannot copy"

    const/4 v5, 0x2

    new-array v5, v5, [Ljava/lang/Object;

    aput-object p2, v5, v1

    .line 9
    invoke-interface {p1}, Ljava/util/Set;->size()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    aput-object p1, v5, v0

    .line 10
    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5f
    .catch Ljava/lang/ClassCastException; {:try_start_2e .. :try_end_5f} :catch_5f

    :catch_5f
    :cond_5f
    :goto_5f
    if-eqz v2, :cond_67

    .line 11
    iget-object p1, p0, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    invoke-virtual {p1, p2, v2}, Le3/s0;->d(Ljava/lang/String;Ljava/lang/String;)V

    return v0

    :cond_67
    return v1
.end method

.method public final t0(Landroid/content/SharedPreferences;I)V
    .registers 10

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object p2

    .line 2
    :cond_c
    :try_start_c
    invoke-interface {p2}, Landroid/content/res/XmlResourceParser;->next()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-eq v0, v2, :cond_16

    if-ne v0, v1, :cond_c

    :cond_16
    if-eq v0, v2, :cond_19

    return-void

    .line 3
    :cond_19
    invoke-interface {p2}, Landroid/content/res/XmlResourceParser;->getDepth()I

    move-result v0

    .line 4
    :cond_1d
    :goto_1d
    invoke-interface {p2}, Landroid/content/res/XmlResourceParser;->next()I

    move-result v3

    const/4 v4, 0x3

    if-ne v3, v4, :cond_2a

    .line 5
    invoke-interface {p2}, Landroid/content/res/XmlResourceParser;->getDepth()I

    move-result v4

    if-le v4, v0, :cond_61

    :cond_2a
    if-eq v3, v1, :cond_61

    if-eq v3, v2, :cond_2f

    goto :goto_1d

    .line 6
    :cond_2f
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v3

    const/4 v4, 0x0

    .line 7
    :goto_34
    invoke-interface {v3}, Landroid/util/AttributeSet;->getAttributeCount()I

    move-result v5

    if-ge v4, v5, :cond_1d

    .line 8
    invoke-interface {v3, v4}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    move-result-object v5

    const-string v6, "key"

    .line 9
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_49

    add-int/lit8 v4, v4, 0x1

    goto :goto_34

    .line 10
    :cond_49
    invoke-interface {v3, v4}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    move-result-object v5

    const-string v6, "__"

    .line 11
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_1d

    .line 12
    invoke-interface {v3, v4}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, p1, v3}, Lxyz/aethersx2/android/f;->s0(Landroid/content/SharedPreferences;Ljava/lang/String;)Z
    :try_end_5c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_5c} :catch_5d

    goto :goto_1d

    :catch_5d
    move-exception p1

    .line 13
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    :cond_61
    return-void
.end method

.method public u0()V
    .registers 5

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/f;->b0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lxyz/aethersx2/android/f$a;

    .line 2
    invoke-virtual {v1}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/preference/PreferenceGroup;->V()V

    .line 3
    iget-object v2, v1, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 4
    iget-object v3, v1, Lxyz/aethersx2/android/f$a;->f0:Lxyz/aethersx2/android/f;

    .line 5
    iget-object v3, v3, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    .line 6
    invoke-virtual {v2, v3}, Landroidx/preference/PreferenceManager;->setPreferenceDataStore(Lx0/e;)V

    .line 7
    iget-object v2, v1, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 8
    invoke-virtual {v2, v1}, Landroidx/preference/PreferenceManager;->setOnDisplayPreferenceDialogListener(Landroidx/preference/PreferenceManager$a;)V

    .line 9
    invoke-virtual {v1}, Lxyz/aethersx2/android/f$a;->v0()V

    goto :goto_6

    :cond_2b
    return-void
.end method

###### Class xyz.aethersx2.android.f.a (xyz.aethersx2.android.f$a)
.class public abstract Lxyz/aethersx2/android/f$a;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# static fields
.field public static final synthetic g0:I


# instance fields
.field public final f0:Lxyz/aethersx2/android/f;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/f;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/f$a;->f0:Lxyz/aethersx2/android/f;

    return-void
.end method


# virtual methods
.method public P()V
    .registers 2

    .line 1
    invoke-super {p0}, Landroidx/preference/b;->P()V

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/f$a;->f0:Lxyz/aethersx2/android/f;

    .line 3
    iget-object v0, v0, Lxyz/aethersx2/android/f;->b0:Ljava/util/ArrayList;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public b(Landroidx/preference/Preference;)V
    .registers 8

    .line 1
    instance-of v0, p1, Landroidx/preference/ListPreference;

    if-nez v0, :cond_8

    .line 2
    invoke-super {p0, p1}, Landroidx/preference/b;->b(Landroidx/preference/Preference;)V

    return-void

    .line 3
    :cond_8
    check-cast p1, Landroidx/preference/ListPreference;

    .line 4
    new-instance v0, Landroidx/appcompat/app/d$a;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 5
    iget-object v1, p1, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    .line 6
    iget-object v2, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v1, v2, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 7
    iget-object v1, p1, Landroidx/preference/ListPreference;->X:[Ljava/lang/CharSequence;

    .line 8
    array-length v2, v1

    const/4 v3, 0x1

    add-int/2addr v2, v3

    new-array v2, v2, [Ljava/lang/CharSequence;

    const v4, 0x7f10008e

    .line 9
    invoke-virtual {p0, v4}, Landroidx/fragment/app/n;->D(I)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v2, v5

    .line 10
    array-length v4, v1

    invoke-static {v1, v5, v2, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    iget-object v1, p1, Landroidx/preference/ListPreference;->Z:Ljava/lang/String;

    .line 12
    invoke-virtual {p1, v1}, Landroidx/preference/ListPreference;->R(Ljava/lang/String;)I

    move-result v1

    add-int/2addr v1, v3

    .line 13
    new-instance v4, Le3/q;

    invoke-direct {v4, p1}, Le3/q;-><init>(Landroidx/preference/ListPreference;)V

    .line 14
    iget-object p1, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v2, p1, Landroidx/appcompat/app/AlertController$b;->p:[Ljava/lang/CharSequence;

    .line 15
    iput-object v4, p1, Landroidx/appcompat/app/AlertController$b;->r:Landroid/content/DialogInterface$OnClickListener;

    .line 16
    iput v1, p1, Landroidx/appcompat/app/AlertController$b;->w:I

    .line 17
    iput-boolean v3, p1, Landroidx/appcompat/app/AlertController$b;->v:Z

    const p1, 0x7f100058

    .line 18
    sget-object v1, Le3/d;->l:Le3/d;

    invoke-virtual {v0, p1, v1}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 19
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 3

    .line 1
    iget-object p1, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 2
    iget-object p2, p0, Lxyz/aethersx2/android/f$a;->f0:Lxyz/aethersx2/android/f;

    .line 3
    iget-object p2, p2, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    .line 4
    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceManager;->setPreferenceDataStore(Lx0/e;)V

    .line 5
    iget-object p1, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 6
    invoke-virtual {p1, p0}, Landroidx/preference/PreferenceManager;->setOnDisplayPreferenceDialogListener(Landroidx/preference/PreferenceManager$a;)V

    .line 7
    invoke-virtual {p0}, Lxyz/aethersx2/android/f$a;->v0()V

    .line 8
    iget-object p1, p0, Lxyz/aethersx2/android/f$a;->f0:Lxyz/aethersx2/android/f;

    .line 9
    iget-object p1, p1, Lxyz/aethersx2/android/f;->b0:Ljava/util/ArrayList;

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public abstract v0()V
.end method

###### Class xyz.aethersx2.android.f.b (xyz.aethersx2.android.f$b)
.class public Lxyz/aethersx2/android/f$b;
.super Lxyz/aethersx2/android/f$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final h0:I


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/f;I)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Lxyz/aethersx2/android/f$a;-><init>(Lxyz/aethersx2/android/f;)V

    .line 2
    iput p2, p0, Lxyz/aethersx2/android/f$b;->h0:I

    return-void
.end method


# virtual methods
.method public v0()V
    .registers 3

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/f$b;->h0:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroidx/preference/b;->u0(ILjava/lang/String;)V

    return-void
.end method

###### Class xyz.aethersx2.android.f.c (xyz.aethersx2.android.f$c)
.class public Lxyz/aethersx2/android/f$c;
.super Lxyz/aethersx2/android/f$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/f;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Lxyz/aethersx2/android/f$a;-><init>(Lxyz/aethersx2/android/f;)V

    return-void
.end method


# virtual methods
.method public v0()V
    .registers 10

    .line 1
    iget-object v0, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceManager;->createPreferenceScreen(Landroid/content/Context;)Landroidx/preference/PreferenceScreen;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Landroidx/preference/b;->t0(Landroidx/preference/PreferenceScreen;)V

    const/4 v0, 0x1

    move v1, v0

    :goto_f
    const/4 v2, 0x2

    if-gt v1, v2, :cond_93

    .line 4
    new-instance v2, Landroidx/preference/PreferenceCategory;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v3

    const/4 v4, 0x0

    .line 5
    invoke-direct {v2, v3, v4}, Landroidx/preference/PreferenceCategory;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v3

    const v5, 0x7f1000ca

    new-array v6, v0, [Ljava/lang/Object;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v8, 0x0

    aput-object v7, v6, v8

    invoke-virtual {v3, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    .line 7
    invoke-virtual {v2, v8}, Landroidx/preference/Preference;->I(Z)V

    .line 8
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 9
    new-instance v3, Landroidx/preference/ListPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v5

    .line 10
    invoke-direct {v3, v5, v4}, Landroidx/preference/ListPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-array v4, v0, [Ljava/lang/Object;

    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    aput-object v5, v4, v8

    const-string v5, "MemoryCards/Slot%d_Enable"

    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    const v4, 0x7f1000d4

    .line 12
    invoke-virtual {v3, v4}, Landroidx/preference/Preference;->M(I)V

    const v4, 0x7f030035

    .line 13
    invoke-virtual {v3, v4}, Landroidx/preference/ListPreference;->T(I)V

    const v4, 0x7f030036

    .line 14
    invoke-virtual {v3, v4}, Landroidx/preference/ListPreference;->V(I)V

    .line 15
    invoke-virtual {v3, v8}, Landroidx/preference/Preference;->I(Z)V

    .line 16
    invoke-static {}, Landroidx/preference/ListPreference$b;->b()Landroidx/preference/ListPreference$b;

    move-result-object v4

    .line 17
    iput-object v4, v3, Landroidx/preference/Preference;->P:Landroidx/preference/Preference$g;

    .line 18
    invoke-virtual {v3}, Landroidx/preference/Preference;->o()V

    .line 19
    invoke-virtual {v2, v3}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 20
    new-instance v3, Lxyz/aethersx2/android/MemoryCardNamePreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v4

    invoke-direct {v3, v4}, Lxyz/aethersx2/android/MemoryCardNamePreference;-><init>(Landroid/content/Context;)V

    const v4, 0x7f1000d9

    .line 21
    invoke-virtual {v3, v4}, Landroidx/preference/Preference;->M(I)V

    .line 22
    invoke-virtual {v3, v1}, Lxyz/aethersx2/android/MemoryCardNamePreference;->T(I)V

    .line 23
    iput-boolean v0, v3, Lxyz/aethersx2/android/MemoryCardNamePreference;->S:Z

    .line 24
    invoke-virtual {v2, v3}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_f

    :cond_93
    return-void
.end method

###### Class xyz.aethersx2.android.f.d (xyz.aethersx2.android.f$d)
.class public Lxyz/aethersx2/android/f$d;
.super Landroidx/viewpager2/adapter/FragmentStateAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final k:Lxyz/aethersx2/android/f;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/f;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Landroidx/viewpager2/adapter/FragmentStateAdapter;-><init>(Landroidx/fragment/app/n;)V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/f$d;->k:Lxyz/aethersx2/android/f;

    return-void
.end method


# virtual methods
.method public c()I
    .registers 2

    const/4 v0, 0x6

    return v0
.end method

.method public p(I)Landroidx/fragment/app/n;
    .registers 4

    if-eqz p1, :cond_46

    const/4 v0, 0x1

    if-eq p1, v0, :cond_3b

    const/4 v0, 0x2

    if-eq p1, v0, :cond_30

    const/4 v0, 0x3

    if-eq p1, v0, :cond_28

    const/4 v0, 0x4

    if-eq p1, v0, :cond_1d

    const/4 v0, 0x5

    if-eq p1, v0, :cond_13

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_13
    new-instance p1, Lxyz/aethersx2/android/f$b;

    iget-object v0, p0, Lxyz/aethersx2/android/f$d;->k:Lxyz/aethersx2/android/f;

    const/high16 v1, 0x7f130000

    invoke-direct {p1, v0, v1}, Lxyz/aethersx2/android/f$b;-><init>(Lxyz/aethersx2/android/f;I)V

    return-object p1

    .line 2
    :cond_1d
    new-instance p1, Lxyz/aethersx2/android/f$b;

    iget-object v0, p0, Lxyz/aethersx2/android/f$d;->k:Lxyz/aethersx2/android/f;

    const v1, 0x7f130003

    invoke-direct {p1, v0, v1}, Lxyz/aethersx2/android/f$b;-><init>(Lxyz/aethersx2/android/f;I)V

    return-object p1

    .line 3
    :cond_28
    new-instance p1, Lxyz/aethersx2/android/f$c;

    iget-object v0, p0, Lxyz/aethersx2/android/f$d;->k:Lxyz/aethersx2/android/f;

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/f$c;-><init>(Lxyz/aethersx2/android/f;)V

    return-object p1

    .line 4
    :cond_30
    new-instance p1, Lxyz/aethersx2/android/f$b;

    iget-object v0, p0, Lxyz/aethersx2/android/f$d;->k:Lxyz/aethersx2/android/f;

    const v1, 0x7f130006

    invoke-direct {p1, v0, v1}, Lxyz/aethersx2/android/f$b;-><init>(Lxyz/aethersx2/android/f;I)V

    return-object p1

    .line 5
    :cond_3b
    new-instance p1, Lxyz/aethersx2/android/f$b;

    iget-object v0, p0, Lxyz/aethersx2/android/f$d;->k:Lxyz/aethersx2/android/f;

    const v1, 0x7f13000e

    invoke-direct {p1, v0, v1}, Lxyz/aethersx2/android/f$b;-><init>(Lxyz/aethersx2/android/f;I)V

    return-object p1

    .line 6
    :cond_46
    new-instance p1, Lxyz/aethersx2/android/f$e;

    iget-object v0, p0, Lxyz/aethersx2/android/f$d;->k:Lxyz/aethersx2/android/f;

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/f$e;-><init>(Lxyz/aethersx2/android/f;)V

    return-object p1
.end method

###### Class xyz.aethersx2.android.f.e (xyz.aethersx2.android.f$e)
.class public Lxyz/aethersx2/android/f$e;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public final f0:Lxyz/aethersx2/android/f;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/f;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/f$e;->f0:Lxyz/aethersx2/android/f;

    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 7

    const p1, 0x7f130004

    const/4 p2, 0x0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/preference/b;->u0(ILjava/lang/String;)V

    .line 2
    new-instance p1, Le3/p0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Le3/p0;-><init>(Lxyz/aethersx2/android/f$e;I)V

    .line 3
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v0

    const-string v1, "__RESET_PRESET_SAFE__"

    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    if-eqz v0, :cond_1b

    .line 4
    iput-object p1, v0, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 5
    :cond_1b
    new-instance p1, Le3/p0;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Le3/p0;-><init>(Lxyz/aethersx2/android/f$e;I)V

    .line 6
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v1

    const-string v2, "__RESET_PRESET_UNSAFE__"

    invoke-virtual {v1, v2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v1

    if-eqz v1, :cond_2f

    .line 7
    iput-object p1, v1, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 8
    :cond_2f
    new-instance p1, Le3/p0;

    const/4 v1, 0x2

    invoke-direct {p1, p0, v1}, Le3/p0;-><init>(Lxyz/aethersx2/android/f$e;I)V

    .line 9
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v1

    const-string v2, "__CLEAR_GAME_SETTINGS__"

    invoke-virtual {v1, v2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v1

    if-eqz v1, :cond_43

    .line 10
    iput-object p1, v1, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 11
    :cond_43
    new-instance p1, Le3/p0;

    const/4 v1, 0x3

    invoke-direct {p1, p0, v1}, Le3/p0;-><init>(Lxyz/aethersx2/android/f$e;I)V

    .line 12
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v1

    const-string v2, "__COPY_GAME_SETTINGS__"

    invoke-virtual {v1, v2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v1

    if-eqz v1, :cond_57

    .line 13
    iput-object p1, v1, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 14
    :cond_57
    new-instance p1, Le3/p0;

    const/4 v1, 0x4

    invoke-direct {p1, p0, v1}, Le3/p0;-><init>(Lxyz/aethersx2/android/f$e;I)V

    .line 15
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v1

    const-string v2, "__COPY_CONTROLLER_BINDINGS__"

    invoke-virtual {v1, v2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v1

    if-eqz v1, :cond_6b

    .line 16
    iput-object p1, v1, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 17
    :cond_6b
    new-instance p1, Le3/p0;

    const/4 v1, 0x5

    invoke-direct {p1, p0, v1}, Le3/p0;-><init>(Lxyz/aethersx2/android/f$e;I)V

    .line 18
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v1

    const-string v2, "__COPY_HOTKEY_BINDINGS__"

    invoke-virtual {v1, v2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v1

    if-eqz v1, :cond_7f

    .line 19
    iput-object p1, v1, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 20
    :cond_7f
    iget-object p1, p0, Lxyz/aethersx2/android/f$e;->f0:Lxyz/aethersx2/android/f;

    .line 21
    iget-object p1, p1, Lxyz/aethersx2/android/f;->X:Lxyz/aethersx2/android/GameListEntry;

    if-nez p1, :cond_87

    goto/16 :goto_126

    .line 22
    :cond_87
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getTitle()Ljava/lang/String;

    move-result-object v1

    .line 23
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v2

    const-string v3, "__GAME_PROPERTIES_TITLE__"

    invoke-virtual {v2, v3}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v2

    if-eqz v2, :cond_9a

    .line 24
    invoke-static {v2, v1}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/Preference;Ljava/lang/String;)V

    .line 25
    :cond_9a
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getSerial()Ljava/lang/String;

    move-result-object v1

    .line 26
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v2

    const-string v3, "__GAME_PROPERTIES_SERIAL__"

    invoke-virtual {v2, v3}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v2

    if-eqz v2, :cond_ad

    .line 27
    invoke-static {v2, v1}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/Preference;Ljava/lang/String;)V

    :cond_ad
    new-array v0, v0, [Ljava/lang/Object;

    .line 28
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getCRC()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    aput-object v1, v0, p2

    const-string p2, "%08X"

    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    .line 29
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v0

    const-string v1, "__GAME_PROPERTIES_CRC__"

    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    if-eqz v0, :cond_ce

    .line 30
    invoke-static {v0, p2}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/Preference;Ljava/lang/String;)V

    .line 31
    :cond_ce
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getType()Lxyz/aethersx2/android/GameListEntry$c;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p2

    .line 32
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v0

    const-string v1, "__GAME_PROPERTIES_TYPE__"

    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    if-eqz v0, :cond_e5

    .line 33
    invoke-static {v0, p2}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/Preference;Ljava/lang/String;)V

    .line 34
    :cond_e5
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getRegion()Lxyz/aethersx2/android/GameListEntry$b;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p2

    .line 35
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v0

    const-string v1, "__GAME_PROPERTIES_REGION__"

    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    if-eqz v0, :cond_fc

    .line 36
    invoke-static {v0, p2}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/Preference;Ljava/lang/String;)V

    .line 37
    :cond_fc
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getCompatibilityRating()Lxyz/aethersx2/android/GameListEntry$a;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p2

    .line 38
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v0

    const-string v1, "__GAME_PROPERTIES_COMPATIBILITY_RATING__"

    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    if-eqz v0, :cond_113

    .line 39
    invoke-static {v0, p2}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/Preference;Ljava/lang/String;)V

    .line 40
    :cond_113
    invoke-virtual {p1}, Lxyz/aethersx2/android/GameListEntry;->getPath()Ljava/lang/String;

    move-result-object p1

    .line 41
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p2

    const-string v0, "__GAME_PROPERTIES_PATH__"

    invoke-virtual {p2, v0}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p2

    if-eqz p2, :cond_126

    .line 42
    invoke-static {p2, p1}, Lxyz/aethersx2/android/PreferenceHelpers;->fillInformationPreferenceAndMakeCopyable(Landroidx/preference/Preference;Ljava/lang/String;)V

    :cond_126
    :goto_126
    return-void
.end method

###### Class e3.p0 (e3.p0)
.class public final synthetic Le3/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/preference/Preference$e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lxyz/aethersx2/android/f$e;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/f$e;I)V
    .registers 4

    iput p2, p0, Le3/p0;->a:I

    const/4 v0, 0x1

    if-eq p2, v0, :cond_c

    const/4 v0, 0x2

    if-eq p2, v0, :cond_c

    const/4 v0, 0x3

    if-eq p2, v0, :cond_c

    const/4 v0, 0x4

    :cond_c
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/p0;->b:Lxyz/aethersx2/android/f$e;

    return-void
.end method


# virtual methods
.method public final b(Landroidx/preference/Preference;)Z
    .registers 13

    iget p1, p0, Le3/p0;->a:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    packed-switch p1, :pswitch_data_138

    goto/16 :goto_103

    :pswitch_9
    iget-object p1, p0, Le3/p0;->b:Lxyz/aethersx2/android/f$e;

    .line 1
    iget-object p1, p1, Lxyz/aethersx2/android/f$e;->f0:Lxyz/aethersx2/android/f;

    .line 2
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    move v3, v0

    :goto_16
    const/4 v4, 0x2

    if-gt v3, v4, :cond_7d

    .line 3
    invoke-static {v3}, Lxyz/aethersx2/android/b;->s0(I)Ljava/lang/String;

    move-result-object v4

    .line 4
    invoke-static {v2, v3}, Lxyz/aethersx2/android/b;->r0(Landroid/content/SharedPreferences;I)Ljava/lang/String;

    move-result-object v5

    .line 5
    iget-object v6, p1, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    invoke-virtual {v6, v4, v5}, Le3/s0;->d(Ljava/lang/String;Ljava/lang/String;)V

    const-string v4, "None"

    .line 6
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2f

    goto :goto_7a

    :cond_2f
    new-array v4, v0, [Ljava/lang/Object;

    .line 7
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v4, v1

    const-string v6, "Pad%d/"

    invoke-static {v6, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    .line 8
    invoke-static {v5}, Lxyz/aethersx2/android/NativeLibrary;->getPadBindNames(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_5e

    .line 9
    array-length v7, v6

    move v8, v1

    :goto_45
    if-ge v8, v7, :cond_5e

    aget-object v9, v6, v8

    .line 10
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {p1, v2, v9}, Lxyz/aethersx2/android/f;->s0(Landroid/content/SharedPreferences;Ljava/lang/String;)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_45

    :cond_5e
    const-string v6, "DualShock2"

    .line 11
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7a

    .line 12
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "AxisScale"

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v2, v4}, Lxyz/aethersx2/android/f;->s0(Landroid/content/SharedPreferences;Ljava/lang/String;)Z

    :cond_7a
    :goto_7a
    add-int/lit8 v3, v3, 0x1

    goto :goto_16

    .line 13
    :cond_7d
    invoke-virtual {p1}, Lxyz/aethersx2/android/f;->u0()V

    .line 14
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    const v1, 0x7f10007c

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return v0

    .line 15
    :pswitch_8f
    iget-object p1, p0, Le3/p0;->b:Lxyz/aethersx2/android/f$e;

    .line 16
    iget-object p1, p1, Lxyz/aethersx2/android/f$e;->f0:Lxyz/aethersx2/android/f;

    .line 17
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const v2, 0x7f13000e

    .line 18
    invoke-virtual {p1, v1, v2}, Lxyz/aethersx2/android/f;->t0(Landroid/content/SharedPreferences;I)V

    const v2, 0x7f130006

    .line 19
    invoke-virtual {p1, v1, v2}, Lxyz/aethersx2/android/f;->t0(Landroid/content/SharedPreferences;I)V

    const/high16 v2, 0x7f130000

    .line 20
    invoke-virtual {p1, v1, v2}, Lxyz/aethersx2/android/f;->t0(Landroid/content/SharedPreferences;I)V

    .line 21
    invoke-virtual {p1}, Lxyz/aethersx2/android/f;->u0()V

    .line 22
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    const v1, 0x7f100085

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return v0

    .line 23
    :pswitch_be
    iget-object p1, p0, Le3/p0;->b:Lxyz/aethersx2/android/f$e;

    .line 24
    iget-object p1, p1, Lxyz/aethersx2/android/f$e;->f0:Lxyz/aethersx2/android/f;

    .line 25
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    :try_start_c5
    new-instance v1, Ljava/io/File;

    iget-object v2, p1, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    .line 27
    iget-object v2, v2, Le3/s0;->a:Ljava/lang/String;

    .line 28
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 29
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_d7

    .line 30
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 31
    :cond_d7
    iget-object v1, p1, Lxyz/aethersx2/android/f;->a0:Le3/s0;

    invoke-virtual {v1}, Le3/s0;->g()V

    .line 32
    invoke-virtual {p1}, Lxyz/aethersx2/android/f;->u0()V

    .line 33
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    const v1, 0x7f100084

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_ed
    .catch Ljava/lang/Exception; {:try_start_c5 .. :try_end_ed} :catch_ee

    goto :goto_f2

    :catch_ee
    move-exception p1

    .line 34
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    :goto_f2
    return v0

    .line 35
    :pswitch_f3
    iget-object p1, p0, Le3/p0;->b:Lxyz/aethersx2/android/f$e;

    .line 36
    iget-object p1, p1, Lxyz/aethersx2/android/f$e;->f0:Lxyz/aethersx2/android/f;

    invoke-static {p1, v0}, Lxyz/aethersx2/android/f;->r0(Lxyz/aethersx2/android/f;Z)V

    return v0

    .line 37
    :pswitch_fb
    iget-object p1, p0, Le3/p0;->b:Lxyz/aethersx2/android/f$e;

    .line 38
    iget-object p1, p1, Lxyz/aethersx2/android/f$e;->f0:Lxyz/aethersx2/android/f;

    invoke-static {p1, v1}, Lxyz/aethersx2/android/f;->r0(Lxyz/aethersx2/android/f;Z)V

    return v0

    .line 39
    :goto_103
    iget-object p1, p0, Le3/p0;->b:Lxyz/aethersx2/android/f$e;

    .line 40
    iget-object p1, p1, Lxyz/aethersx2/android/f$e;->f0:Lxyz/aethersx2/android/f;

    .line 41
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 42
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getHotkeyInfoList()[Lxyz/aethersx2/android/HotkeyInfo;

    move-result-object v3

    if-nez v3, :cond_116

    goto :goto_136

    .line 43
    :cond_116
    array-length v4, v3

    :goto_117
    if-ge v1, v4, :cond_125

    aget-object v5, v3, v1

    .line 44
    invoke-virtual {v5}, Lxyz/aethersx2/android/HotkeyInfo;->getBindingConfigKey()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v2, v5}, Lxyz/aethersx2/android/f;->s0(Landroid/content/SharedPreferences;Ljava/lang/String;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_117

    .line 45
    :cond_125
    invoke-virtual {p1}, Lxyz/aethersx2/android/f;->u0()V

    .line 46
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    const v1, 0x7f10007f

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_136
    return v0

    nop

    :pswitch_data_138
    .packed-switch 0x0
        :pswitch_fb
        :pswitch_f3
        :pswitch_be
        :pswitch_8f
        :pswitch_9
    .end packed-switch
.end method

###### Class e3.o0 (e3.o0)
.class public final synthetic Le3/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/tabs/c$b;


# static fields
.field public static final synthetic a:Le3/o0;


# direct methods
.method public static synthetic constructor <clinit>()V
    .registers 1

    new-instance v0, Le3/o0;

    invoke-direct {v0}, Le3/o0;-><init>()V

    sput-object v0, Le3/o0;->a:Le3/o0;

    return-void
.end method

.method public synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/material/tabs/TabLayout$f;I)V
    .registers 4

    sget v0, Lxyz/aethersx2/android/f;->c0:I

    if-eqz p2, :cond_37

    const/4 v0, 0x1

    if-eq p2, v0, :cond_30

    const/4 v0, 0x2

    if-eq p2, v0, :cond_29

    const/4 v0, 0x3

    if-eq p2, v0, :cond_22

    const/4 v0, 0x4

    if-eq p2, v0, :cond_1b

    const/4 v0, 0x5

    if-eq p2, v0, :cond_14

    goto :goto_3d

    :cond_14
    const p2, 0x7f100086

    .line 1
    invoke-virtual {p1, p2}, Lcom/google/android/material/tabs/TabLayout$f;->a(I)Lcom/google/android/material/tabs/TabLayout$f;

    goto :goto_3d

    :cond_1b
    const p2, 0x7f100087

    .line 2
    invoke-virtual {p1, p2}, Lcom/google/android/material/tabs/TabLayout$f;->a(I)Lcom/google/android/material/tabs/TabLayout$f;

    goto :goto_3d

    :cond_22
    const p2, 0x7f100089

    .line 3
    invoke-virtual {p1, p2}, Lcom/google/android/material/tabs/TabLayout$f;->a(I)Lcom/google/android/material/tabs/TabLayout$f;

    goto :goto_3d

    :cond_29
    const p2, 0x7f100088

    .line 4
    invoke-virtual {p1, p2}, Lcom/google/android/material/tabs/TabLayout$f;->a(I)Lcom/google/android/material/tabs/TabLayout$f;

    goto :goto_3d

    :cond_30
    const p2, 0x7f10008b

    .line 5
    invoke-virtual {p1, p2}, Lcom/google/android/material/tabs/TabLayout$f;->a(I)Lcom/google/android/material/tabs/TabLayout$f;

    goto :goto_3d

    :cond_37
    const p2, 0x7f10008a

    .line 6
    invoke-virtual {p1, p2}, Lcom/google/android/material/tabs/TabLayout$f;->a(I)Lcom/google/android/material/tabs/TabLayout$f;

    :goto_3d
    return-void
.end method
