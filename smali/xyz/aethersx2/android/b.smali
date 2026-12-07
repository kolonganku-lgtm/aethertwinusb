###### Class xyz.aethersx2.android.b (xyz.aethersx2.android.b)
.class public Lxyz/aethersx2/android/b;
.super Landroidx/fragment/app/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/b$d;,
        Lxyz/aethersx2/android/b$b;,
        Lxyz/aethersx2/android/b$a;,
        Lxyz/aethersx2/android/b$e;,
        Lxyz/aethersx2/android/b$c;
    }
.end annotation


# static fields
.field public static final synthetic d0:I


# instance fields
.field public X:Lxyz/aethersx2/android/b$d;

.field public Y:Landroidx/viewpager2/widget/ViewPager2;

.field public Z:Lxyz/aethersx2/android/b$c;

.field public a0:Lxyz/aethersx2/android/j;

.field public b0:Landroidx/preference/Preference$d;

.field public final c0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lxyz/aethersx2/android/ControllerBindingPreference;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/n;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    return-void
.end method

.method public static r0(Landroid/content/SharedPreferences;I)Ljava/lang/String;
    .registers 3

    const/4 v0, 0x1

    if-ne p1, v0, :cond_6

    const-string v0, "DualShock2"

    goto :goto_8

    :cond_6
    const-string v0, "None"

    .line 1
    :goto_8
    invoke-static {p1}, Lxyz/aethersx2/android/b;->s0(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static s0(I)Ljava/lang/String;
    .registers 3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const-string p0, "Pad%d/Type"

    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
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
    new-instance p2, Lxyz/aethersx2/android/b$d;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, Lxyz/aethersx2/android/b$d;-><init>(Lxyz/aethersx2/android/b;I)V

    iput-object p2, p0, Lxyz/aethersx2/android/b;->X:Lxyz/aethersx2/android/b$d;

    const p2, 0x7f09024a

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroidx/viewpager2/widget/ViewPager2;

    iput-object p2, p0, Lxyz/aethersx2/android/b;->Y:Landroidx/viewpager2/widget/ViewPager2;

    .line 3
    iget-object v0, p0, Lxyz/aethersx2/android/b;->X:Lxyz/aethersx2/android/b$d;

    invoke-virtual {p2, v0}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    const p2, 0x7f09020c

    .line 4
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/tabs/TabLayout;

    .line 5
    new-instance p2, Lcom/google/android/material/tabs/c;

    iget-object v0, p0, Lxyz/aethersx2/android/b;->Y:Landroidx/viewpager2/widget/ViewPager2;

    new-instance v1, Le3/s;

    invoke-direct {v1, p0}, Le3/s;-><init>(Lxyz/aethersx2/android/b;)V

    invoke-direct {p2, p1, v0, v1}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/c$b;)V

    .line 6
    invoke-virtual {p2}, Lcom/google/android/material/tabs/c;->a()V

    return-void
.end method

###### Class xyz.aethersx2.android.b.a (xyz.aethersx2.android.b$a)
.class public Lxyz/aethersx2/android/b$a;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final synthetic k0:I


# instance fields
.field public final f0:Lxyz/aethersx2/android/b;

.field public final g0:I

.field public h0:Landroidx/preference/PreferenceCategory;

.field public i0:Landroidx/preference/PreferenceCategory;

.field public j0:Landroidx/preference/PreferenceCategory;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/b;I)V
    .registers 3

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    .line 3
    iput p2, p0, Lxyz/aethersx2/android/b$a;->g0:I

    return-void
.end method

.method public static v0(Landroid/content/SharedPreferences$Editor;Landroidx/preference/PreferenceCategory;)V
    .registers 5

    const/4 v0, 0x0

    .line 1
    :goto_1
    invoke-virtual {p1}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v1

    if-ge v0, v1, :cond_20

    .line 2
    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v1

    .line 3
    instance-of v2, v1, Lxyz/aethersx2/android/ControllerBindingPreference;

    if-eqz v2, :cond_1d

    .line 4
    check-cast v1, Lxyz/aethersx2/android/ControllerBindingPreference;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    :try_start_14
    iget-object v2, v1, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 6
    invoke-interface {p0, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_19} :catch_19

    :catch_19
    const/4 v2, 0x0

    .line 7
    invoke-virtual {v1, v2}, Lxyz/aethersx2/android/ControllerBindingPreference;->U(Ljava/lang/String;)V

    :cond_1d
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_20
    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 8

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
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p1

    .line 5
    iget-object p2, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 6
    invoke-virtual {p2}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object p2

    .line 7
    iget v0, p0, Lxyz/aethersx2/android/b$a;->g0:I

    invoke-static {p2, v0}, Lxyz/aethersx2/android/b;->r0(Landroid/content/SharedPreferences;I)Ljava/lang/String;

    move-result-object p2

    .line 8
    new-instance v0, Landroidx/preference/ListPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Landroidx/preference/ListPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const v1, 0x7f030037

    .line 10
    invoke-virtual {v0, v1}, Landroidx/preference/ListPreference;->T(I)V

    const v1, 0x7f030038

    .line 11
    invoke-virtual {v0, v1}, Landroidx/preference/ListPreference;->V(I)V

    .line 12
    iget v1, p0, Lxyz/aethersx2/android/b$a;->g0:I

    invoke-static {v1}, Lxyz/aethersx2/android/b;->s0(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    .line 13
    invoke-virtual {v0, p2}, Landroidx/preference/ListPreference;->W(Ljava/lang/String;)V

    const v1, 0x7f100150

    .line 14
    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->M(I)V

    .line 15
    invoke-static {}, Landroidx/preference/ListPreference$b;->b()Landroidx/preference/ListPreference$b;

    move-result-object v1

    .line 16
    iput-object v1, v0, Landroidx/preference/Preference;->P:Landroidx/preference/Preference$g;

    .line 17
    invoke-virtual {v0}, Landroidx/preference/Preference;->o()V

    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->I(Z)V

    .line 19
    new-instance v3, Le3/t;

    invoke-direct {v3, p0, v1}, Le3/t;-><init>(Lxyz/aethersx2/android/b$a;I)V

    .line 20
    iput-object v3, v0, Landroidx/preference/Preference;->h:Landroidx/preference/Preference$d;

    .line 21
    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 22
    new-instance v3, Landroidx/preference/Preference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v4

    invoke-direct {v3, v4}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;)V

    const v4, 0x7f10004a

    .line 23
    invoke-virtual {v3, v4}, Landroidx/preference/Preference;->M(I)V

    const v4, 0x7f100051

    .line 24
    invoke-virtual {v3, v4}, Landroidx/preference/Preference;->K(I)V

    .line 25
    invoke-virtual {v3, v1}, Landroidx/preference/Preference;->I(Z)V

    .line 26
    new-instance v4, Le3/u;

    invoke-direct {v4, p0, v0, v1}, Le3/u;-><init>(Lxyz/aethersx2/android/b$a;Landroidx/preference/ListPreference;I)V

    .line 27
    iput-object v4, v3, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 28
    invoke-virtual {p1, v3}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 29
    new-instance v0, Landroidx/preference/Preference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v0, v3}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;)V

    const v3, 0x7f10004e

    .line 30
    invoke-virtual {v0, v3}, Landroidx/preference/Preference;->M(I)V

    const v3, 0x7f100052

    .line 31
    invoke-virtual {v0, v3}, Landroidx/preference/Preference;->K(I)V

    .line 32
    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->I(Z)V

    .line 33
    new-instance v3, Le3/t;

    const/4 v4, 0x1

    invoke-direct {v3, p0, v4}, Le3/t;-><init>(Lxyz/aethersx2/android/b$a;I)V

    .line 34
    iput-object v3, v0, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 35
    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 36
    new-instance v0, Landroidx/preference/PreferenceCategory;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v3

    .line 37
    invoke-direct {v0, v3, v2}, Landroidx/preference/PreferenceCategory;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 38
    iput-object v0, p0, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    const v3, 0x7f10004b

    .line 39
    invoke-virtual {v0, v3}, Landroidx/preference/Preference;->M(I)V

    .line 40
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->I(Z)V

    .line 41
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 42
    new-instance v0, Landroidx/preference/PreferenceCategory;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v3

    .line 43
    invoke-direct {v0, v3, v2}, Landroidx/preference/PreferenceCategory;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 44
    iput-object v0, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    const v3, 0x7f10004d

    .line 45
    invoke-virtual {v0, v3}, Landroidx/preference/Preference;->M(I)V

    .line 46
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->I(Z)V

    .line 47
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 48
    new-instance v0, Landroidx/preference/PreferenceCategory;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v3

    .line 49
    invoke-direct {v0, v3, v2}, Landroidx/preference/PreferenceCategory;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 50
    iput-object v0, p0, Lxyz/aethersx2/android/b$a;->i0:Landroidx/preference/PreferenceCategory;

    const v2, 0x7f10004c

    .line 51
    invoke-virtual {v0, v2}, Landroidx/preference/Preference;->M(I)V

    .line 52
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->i0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->I(Z)V

    .line 53
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->i0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 54
    invoke-virtual {p0, p2}, Lxyz/aethersx2/android/b$a;->x0(Ljava/lang/String;)V

    return-void
.end method

.method public final w0(Ljava/lang/String;IFFFFLjava/lang/String;)Lxyz/aethersx2/android/FloatSeekBarPreference;
    .registers 11

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/n;->z()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 2
    new-instance v0, Lxyz/aethersx2/android/FloatSeekBarPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    .line 3
    invoke-direct {v0, v1, v2}, Lxyz/aethersx2/android/FloatSeekBarPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v0, p2}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 6
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->I(Z)V

    .line 7
    iput p3, v0, Lxyz/aethersx2/android/FloatSeekBarPreference;->R:F

    .line 8
    iput p4, v0, Lxyz/aethersx2/android/FloatSeekBarPreference;->S:F

    .line 9
    iput p5, v0, Lxyz/aethersx2/android/FloatSeekBarPreference;->T:F

    .line 10
    invoke-static {p6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    .line 11
    iput-object p1, v0, Landroidx/preference/Preference;->x:Ljava/lang/Object;

    .line 12
    iput-object p7, v0, Lxyz/aethersx2/android/FloatSeekBarPreference;->V:Ljava/lang/String;

    return-object v0
.end method

.method public final x0(Ljava/lang/String;)V
    .registers 16
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "DefaultLocale"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    .line 2
    iget-object v0, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 3
    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    .line 4
    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->getPadBindNames(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-static {p1}, Lxyz/aethersx2/android/NativeLibrary;->getPadVibrationCapabilities(Ljava/lang/String;)I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-eqz v0, :cond_54

    .line 6
    array-length v6, v0

    move v7, v5

    :goto_18
    if-ge v7, v6, :cond_54

    aget-object v8, v0, v7

    .line 7
    new-instance v9, Lxyz/aethersx2/android/ControllerBindingPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v10

    invoke-direct {v9, v10, v4}, Lxyz/aethersx2/android/ControllerBindingPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    iget v10, p0, Lxyz/aethersx2/android/b$a;->g0:I

    .line 9
    iput-object v8, v9, Lxyz/aethersx2/android/ControllerBindingPreference;->R:Ljava/lang/String;

    .line 10
    iput-object v8, v9, Lxyz/aethersx2/android/ControllerBindingPreference;->S:Ljava/lang/String;

    .line 11
    iput v2, v9, Lxyz/aethersx2/android/ControllerBindingPreference;->V:I

    .line 12
    iput v2, v9, Lxyz/aethersx2/android/ControllerBindingPreference;->W:I

    new-array v11, v3, [Ljava/lang/Object;

    .line 13
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    aput-object v10, v11, v5

    aput-object v8, v11, v2

    const-string v8, "Pad%d/%s"

    invoke-static {v8, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v8}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v9}, Lxyz/aethersx2/android/ControllerBindingPreference;->T()V

    .line 15
    iget-object v8, p0, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v8, v9}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 16
    iget-object v8, p0, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    .line 17
    iget-object v8, v8, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    .line 18
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v7, v7, 0x1

    goto :goto_18

    :cond_54
    if-ne v1, v2, :cond_e3

    .line 19
    new-instance v0, Lxyz/aethersx2/android/ControllerBindingPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v4}, Lxyz/aethersx2/android/ControllerBindingPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 20
    iget v1, p0, Lxyz/aethersx2/android/b$a;->g0:I

    const v3, 0x7f100031

    invoke-virtual {p0, v3}, Landroidx/fragment/app/n;->D(I)Ljava/lang/String;

    move-result-object v3

    const-string v6, "LargeMotor"

    invoke-virtual {v0, v1, v6, v3}, Lxyz/aethersx2/android/ControllerBindingPreference;->R(ILjava/lang/String;Ljava/lang/String;)V

    .line 21
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 22
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    .line 23
    iget-object v1, v1, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    .line 24
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    new-array v1, v2, [Ljava/lang/Object;

    iget v3, p0, Lxyz/aethersx2/android/b$a;->g0:I

    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v1, v5

    const-string v3, "Pad%d/LargeMotorScale"

    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    const v8, 0x7f100182

    const/high16 v9, 0x3e800000    # 0.25f

    const/high16 v10, 0x40800000    # 4.0f

    const v11, 0x3dcccccd    # 0.1f

    const/high16 v12, 0x3f800000    # 1.0f

    const-string v13, "%.2fx"

    move-object v6, p0

    invoke-virtual/range {v6 .. v13}, Lxyz/aethersx2/android/b$a;->w0(Ljava/lang/String;IFFFFLjava/lang/String;)Lxyz/aethersx2/android/FloatSeekBarPreference;

    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 28
    new-instance v0, Lxyz/aethersx2/android/ControllerBindingPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v4}, Lxyz/aethersx2/android/ControllerBindingPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 29
    iget v1, p0, Lxyz/aethersx2/android/b$a;->g0:I

    const v3, 0x7f100033

    invoke-virtual {p0, v3}, Landroidx/fragment/app/n;->D(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "SmallMotor"

    invoke-virtual {v0, v1, v4, v3}, Lxyz/aethersx2/android/ControllerBindingPreference;->R(ILjava/lang/String;Ljava/lang/String;)V

    .line 30
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 31
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    .line 32
    iget-object v1, v1, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    .line 33
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    new-array v1, v2, [Ljava/lang/Object;

    iget v3, p0, Lxyz/aethersx2/android/b$a;->g0:I

    .line 35
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v1, v5

    const-string v3, "Pad%d/SmallMotorScale"

    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    const v8, 0x7f1001a3

    const-string v13, "%.2fx"

    invoke-virtual/range {v6 .. v13}, Lxyz/aethersx2/android/b$a;->w0(Ljava/lang/String;IFFFFLjava/lang/String;)Lxyz/aethersx2/android/FloatSeekBarPreference;

    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    goto :goto_103

    :cond_e3
    if-ne v1, v3, :cond_103

    .line 37
    new-instance v0, Lxyz/aethersx2/android/ControllerBindingPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v4}, Lxyz/aethersx2/android/ControllerBindingPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 38
    iget v1, p0, Lxyz/aethersx2/android/b$a;->g0:I

    const-string v3, "Motor"

    const-string v4, "Vibration Motor"

    invoke-virtual {v0, v1, v3, v4}, Lxyz/aethersx2/android/ControllerBindingPreference;->R(ILjava/lang/String;Ljava/lang/String;)V

    .line 39
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->i0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 40
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    .line 41
    iget-object v1, v1, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    .line 42
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_103
    :goto_103
    const-string v0, "DualShock2"

    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_133

    .line 44
    iget-object p1, p0, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    new-array v0, v2, [Ljava/lang/Object;

    iget v1, p0, Lxyz/aethersx2/android/b$a;->g0:I

    .line 45
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    aput-object v1, v0, v5

    const-string v1, "Pad%d/AxisScale"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const v4, 0x7f100139

    const/high16 v5, 0x3e800000    # 0.25f

    const/high16 v6, 0x40000000    # 2.0f

    const v7, 0x3c23d70a    # 0.01f

    const/high16 v8, 0x3f800000    # 1.0f

    const-string v9, "%.2fx"

    move-object v2, p0

    invoke-virtual/range {v2 .. v9}, Lxyz/aethersx2/android/b$a;->w0(Ljava/lang/String;IFFFFLjava/lang/String;)Lxyz/aethersx2/android/FloatSeekBarPreference;

    move-result-object v0

    .line 46
    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    :cond_133
    return-void
.end method

.method public final y0()V
    .registers 5

    const/4 v0, 0x0

    move v1, v0

    .line 1
    :goto_2
    iget-object v2, p0, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v2}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v2

    if-ge v1, v2, :cond_1a

    .line 2
    iget-object v2, p0, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    .line 3
    iget-object v2, v2, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    .line 4
    iget-object v3, p0, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v3, v1}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 5
    :cond_1a
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v1}, Landroidx/preference/PreferenceGroup;->V()V

    move v1, v0

    .line 6
    :goto_20
    iget-object v2, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v2}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v2

    if-ge v1, v2, :cond_38

    .line 7
    iget-object v2, p0, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    .line 8
    iget-object v2, v2, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    .line 9
    iget-object v3, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v3, v1}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_20

    .line 10
    :cond_38
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v1}, Landroidx/preference/PreferenceGroup;->V()V

    .line 11
    :goto_3d
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->i0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v1}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v1

    if-ge v0, v1, :cond_55

    .line 12
    iget-object v1, p0, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    .line 13
    iget-object v1, v1, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    .line 14
    iget-object v2, p0, Lxyz/aethersx2/android/b$a;->i0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v2, v0}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_3d

    .line 15
    :cond_55
    iget-object v0, p0, Lxyz/aethersx2/android/b$a;->i0:Landroidx/preference/PreferenceCategory;

    invoke-virtual {v0}, Landroidx/preference/PreferenceGroup;->V()V

    return-void
.end method

###### Class xyz.aethersx2.android.b.C0083b (xyz.aethersx2.android.b$b)
.class public Lxyz/aethersx2/android/b$b;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final f0:Lxyz/aethersx2/android/b;

.field public final g0:[Lxyz/aethersx2/android/HotkeyInfo;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/b;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/b$b;->f0:Lxyz/aethersx2/android/b;

    .line 3
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getHotkeyInfoList()[Lxyz/aethersx2/android/HotkeyInfo;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/b$b;->g0:[Lxyz/aethersx2/android/HotkeyInfo;

    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 12

    .line 1
    iget-object p1, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceManager;->createPreferenceScreen(Landroid/content/Context;)Landroidx/preference/PreferenceScreen;

    move-result-object p1

    .line 3
    iget-object p2, p0, Lxyz/aethersx2/android/b$b;->g0:[Lxyz/aethersx2/android/HotkeyInfo;

    if-eqz p2, :cond_84

    .line 4
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 5
    iget-object v0, p0, Lxyz/aethersx2/android/b$b;->g0:[Lxyz/aethersx2/android/HotkeyInfo;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_18
    if-ge v3, v1, :cond_84

    aget-object v4, v0, v3

    .line 6
    invoke-virtual {v4}, Lxyz/aethersx2/android/HotkeyInfo;->getCategory()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_32

    .line 7
    invoke-virtual {v4}, Lxyz/aethersx2/android/HotkeyInfo;->getCategory()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/preference/PreferenceCategory;

    goto :goto_33

    :cond_32
    move-object v5, v6

    :goto_33
    if-nez v5, :cond_52

    .line 8
    new-instance v5, Landroidx/preference/PreferenceCategory;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v7

    .line 9
    invoke-direct {v5, v7, v6}, Landroidx/preference/PreferenceCategory;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    invoke-virtual {v4}, Lxyz/aethersx2/android/HotkeyInfo;->getCategory()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    .line 11
    invoke-virtual {v5, v2}, Landroidx/preference/Preference;->I(Z)V

    .line 12
    invoke-virtual {v4}, Lxyz/aethersx2/android/HotkeyInfo;->getCategory()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p2, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-virtual {p1, v5}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 14
    :cond_52
    new-instance v7, Lxyz/aethersx2/android/ControllerBindingPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v8

    invoke-direct {v7, v8, v6}, Lxyz/aethersx2/android/ControllerBindingPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 15
    invoke-virtual {v4}, Lxyz/aethersx2/android/HotkeyInfo;->getName()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v7, Lxyz/aethersx2/android/ControllerBindingPreference;->R:Ljava/lang/String;

    .line 16
    invoke-virtual {v4}, Lxyz/aethersx2/android/HotkeyInfo;->getDisplayName()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v7, Lxyz/aethersx2/android/ControllerBindingPreference;->S:Ljava/lang/String;

    const/4 v6, 0x1

    .line 17
    iput v6, v7, Lxyz/aethersx2/android/ControllerBindingPreference;->V:I

    const/4 v6, 0x3

    .line 18
    iput v6, v7, Lxyz/aethersx2/android/ControllerBindingPreference;->W:I

    .line 19
    invoke-virtual {v4}, Lxyz/aethersx2/android/HotkeyInfo;->getBindingConfigKey()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v7}, Lxyz/aethersx2/android/ControllerBindingPreference;->T()V

    .line 21
    invoke-virtual {v5, v7}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 22
    iget-object v4, p0, Lxyz/aethersx2/android/b$b;->f0:Lxyz/aethersx2/android/b;

    .line 23
    iget-object v4, v4, Lxyz/aethersx2/android/b;->c0:Ljava/util/ArrayList;

    .line 24
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_18

    .line 25
    :cond_84
    invoke-virtual {p0, p1}, Landroidx/preference/b;->t0(Landroidx/preference/PreferenceScreen;)V

    return-void
.end method

###### Class xyz.aethersx2.android.b.c (xyz.aethersx2.android.b$c)
.class public interface abstract Lxyz/aethersx2/android/b$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "c"
.end annotation

###### Class xyz.aethersx2.android.b.d (xyz.aethersx2.android.b$d)
.class public Lxyz/aethersx2/android/b$d;
.super Landroidx/viewpager2/adapter/FragmentStateAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final k:Lxyz/aethersx2/android/b;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/b;I)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Landroidx/viewpager2/adapter/FragmentStateAdapter;-><init>(Landroidx/fragment/app/n;)V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/b$d;->k:Lxyz/aethersx2/android/b;

    return-void
.end method


# virtual methods
.method public c()I
    .registers 2

    const/4 v0, 0x4

    return v0
.end method

.method public p(I)Landroidx/fragment/app/n;
    .registers 4

    if-nez p1, :cond_a

    .line 1
    new-instance p1, Lxyz/aethersx2/android/b$e;

    iget-object v0, p0, Lxyz/aethersx2/android/b$d;->k:Lxyz/aethersx2/android/b;

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/b$e;-><init>(Lxyz/aethersx2/android/b;)V

    return-object p1

    :cond_a
    const/4 v0, 0x2

    if-gt p1, v0, :cond_15

    .line 2
    new-instance v0, Lxyz/aethersx2/android/b$a;

    iget-object v1, p0, Lxyz/aethersx2/android/b$d;->k:Lxyz/aethersx2/android/b;

    invoke-direct {v0, v1, p1}, Lxyz/aethersx2/android/b$a;-><init>(Lxyz/aethersx2/android/b;I)V

    return-object v0

    .line 3
    :cond_15
    new-instance p1, Lxyz/aethersx2/android/b$b;

    iget-object v0, p0, Lxyz/aethersx2/android/b$d;->k:Lxyz/aethersx2/android/b;

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/b$b;-><init>(Lxyz/aethersx2/android/b;)V

    return-object p1
.end method

###### Class xyz.aethersx2.android.b.e (xyz.aethersx2.android.b$e)
.class public Lxyz/aethersx2/android/b$e;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public final f0:Lxyz/aethersx2/android/b;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/b;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/b$e;->f0:Lxyz/aethersx2/android/b;

    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 7

    const p1, 0x7f130010

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/preference/b;->u0(ILjava/lang/String;)V

    .line 2
    iget-object p1, p0, Lxyz/aethersx2/android/b$e;->f0:Lxyz/aethersx2/android/b;

    .line 3
    iget-object p1, p1, Lxyz/aethersx2/android/b;->a0:Lxyz/aethersx2/android/j;

    const/4 p2, 0x1

    const/4 v0, 0x0

    if-eqz p1, :cond_10

    move p1, p2

    goto :goto_11

    :cond_10
    move p1, v0

    :goto_11
    const-string v1, "TouchscreenController/AddRemoveButtons"

    .line 4
    invoke-virtual {p0, v1, p1}, Lxyz/aethersx2/android/b$e;->v0(Ljava/lang/String;Z)V

    const-string v2, "TouchscreenController/EditPositions"

    .line 5
    invoke-virtual {p0, v2, p1}, Lxyz/aethersx2/android/b$e;->v0(Ljava/lang/String;Z)V

    const-string v3, "TouchscreenController/EditScale"

    .line 6
    invoke-virtual {p0, v3, p1}, Lxyz/aethersx2/android/b$e;->v0(Ljava/lang/String;Z)V

    .line 7
    new-instance p1, Le3/v;

    invoke-direct {p1, p0, v0}, Le3/v;-><init>(Lxyz/aethersx2/android/b$e;I)V

    .line 8
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    if-eqz v0, :cond_31

    .line 9
    iput-object p1, v0, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 10
    :cond_31
    new-instance p1, Le3/v;

    invoke-direct {p1, p0, p2}, Le3/v;-><init>(Lxyz/aethersx2/android/b$e;I)V

    .line 11
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p2

    invoke-virtual {p2, v2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p2

    if-eqz p2, :cond_42

    .line 12
    iput-object p1, p2, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 13
    :cond_42
    new-instance p1, Le3/v;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, Le3/v;-><init>(Lxyz/aethersx2/android/b$e;I)V

    .line 14
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p2

    invoke-virtual {p2, v3}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p2

    if-eqz p2, :cond_54

    .line 15
    iput-object p1, p2, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 16
    :cond_54
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p1

    const-string p2, "TouchscreenController/View"

    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p1

    if-eqz p1, :cond_68

    .line 17
    iget-object p2, p0, Lxyz/aethersx2/android/b$e;->f0:Lxyz/aethersx2/android/b;

    .line 18
    iget-object p2, p2, Lxyz/aethersx2/android/b;->b0:Landroidx/preference/Preference$d;

    if-eqz p2, :cond_68

    .line 19
    iput-object p2, p1, Landroidx/preference/Preference;->h:Landroidx/preference/Preference$d;

    :cond_68
    return-void
.end method

.method public final v0(Ljava/lang/String;Z)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p1

    if-eqz p1, :cond_1a

    .line 2
    iget-boolean v0, p1, Landroidx/preference/Preference;->s:Z

    if-eq v0, p2, :cond_1a

    .line 3
    iput-boolean p2, p1, Landroidx/preference/Preference;->s:Z

    .line 4
    invoke-virtual {p1}, Landroidx/preference/Preference;->O()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroidx/preference/Preference;->p(Z)V

    .line 5
    invoke-virtual {p1}, Landroidx/preference/Preference;->o()V

    :cond_1a
    return-void
.end method

###### Class e3.v (e3.v)
.class public final synthetic Le3/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/preference/Preference$e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lxyz/aethersx2/android/b$e;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/b$e;I)V
    .registers 4

    iput p2, p0, Le3/v;->a:I

    const/4 v0, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/v;->b:Lxyz/aethersx2/android/b$e;

    return-void
.end method


# virtual methods
.method public final b(Landroidx/preference/Preference;)Z
    .registers 5

    iget p1, p0, Le3/v;->a:I

    const/4 v0, 0x0

    const/4 v1, 0x1

    packed-switch p1, :pswitch_data_54

    goto :goto_39

    :pswitch_8
    iget-object p1, p0, Le3/v;->b:Lxyz/aethersx2/android/b$e;

    .line 1
    iget-object v2, p1, Lxyz/aethersx2/android/b$e;->f0:Lxyz/aethersx2/android/b;

    .line 2
    iget-object v2, v2, Lxyz/aethersx2/android/b;->Z:Lxyz/aethersx2/android/b$c;

    if-eqz v2, :cond_1a

    .line 3
    check-cast v2, Le3/g0;

    iget-object v2, v2, Le3/g0;->a:Lxyz/aethersx2/android/EmulationActivity$a;

    .line 4
    invoke-virtual {v2, v0, v0}, Landroidx/fragment/app/l;->r0(ZZ)V

    .line 5
    invoke-virtual {v2, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->w0(Z)V

    .line 6
    :cond_1a
    iget-object p1, p1, Lxyz/aethersx2/android/b$e;->f0:Lxyz/aethersx2/android/b;

    .line 7
    iget-object p1, p1, Lxyz/aethersx2/android/b;->a0:Lxyz/aethersx2/android/j;

    const/4 v0, 0x2

    .line 8
    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->q(I)V

    return v1

    .line 9
    :pswitch_23
    iget-object p1, p0, Le3/v;->b:Lxyz/aethersx2/android/b$e;

    .line 10
    iget-object v0, p1, Lxyz/aethersx2/android/b$e;->f0:Lxyz/aethersx2/android/b;

    .line 11
    iget-object v0, v0, Lxyz/aethersx2/android/b;->a0:Lxyz/aethersx2/android/j;

    .line 12
    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {v0, p1}, Lxyz/aethersx2/android/j;->b(Landroid/content/Context;)Landroidx/appcompat/app/d$a;

    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return v1

    .line 14
    :goto_39
    iget-object p1, p0, Le3/v;->b:Lxyz/aethersx2/android/b$e;

    .line 15
    iget-object v2, p1, Lxyz/aethersx2/android/b$e;->f0:Lxyz/aethersx2/android/b;

    .line 16
    iget-object v2, v2, Lxyz/aethersx2/android/b;->Z:Lxyz/aethersx2/android/b$c;

    if-eqz v2, :cond_4b

    .line 17
    check-cast v2, Le3/g0;

    iget-object v2, v2, Le3/g0;->a:Lxyz/aethersx2/android/EmulationActivity$a;

    .line 18
    invoke-virtual {v2, v0, v0}, Landroidx/fragment/app/l;->r0(ZZ)V

    .line 19
    invoke-virtual {v2, v0}, Lxyz/aethersx2/android/EmulationActivity$a;->w0(Z)V

    .line 20
    :cond_4b
    iget-object p1, p1, Lxyz/aethersx2/android/b$e;->f0:Lxyz/aethersx2/android/b;

    .line 21
    iget-object p1, p1, Lxyz/aethersx2/android/b;->a0:Lxyz/aethersx2/android/j;

    const/4 v0, 0x3

    .line 22
    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->q(I)V

    return v1

    :pswitch_data_54
    .packed-switch 0x0
        :pswitch_23
        :pswitch_8
    .end packed-switch
.end method
