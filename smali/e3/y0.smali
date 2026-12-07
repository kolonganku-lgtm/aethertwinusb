###### Class e3.y0 (e3.y0)
.class public final synthetic Le3/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/widget/q0$a;
.implements Landroidx/preference/Preference$e;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/MainActivity;Lxyz/aethersx2/android/GameListEntry;)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/y0;->a:Ljava/lang/Object;

    iput-object p2, p0, Le3/y0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/i$b;Ljava/lang/String;)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/y0;->a:Ljava/lang/Object;

    iput-object p2, p0, Le3/y0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public b(Landroidx/preference/Preference;)Z
    .registers 7

    iget-object v0, p0, Le3/y0;->a:Ljava/lang/Object;

    check-cast v0, Lxyz/aethersx2/android/i$b;

    iget-object v1, p0, Le3/y0;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    .line 1
    iget-object v2, v0, Lxyz/aethersx2/android/i$b;->g0:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_22

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/preference/CheckBoxPreference;

    if-ne v3, p1, :cond_1d

    goto :goto_e

    :cond_1d
    const/4 v4, 0x0

    .line 2
    invoke-virtual {v3, v4}, Landroidx/preference/TwoStatePreference;->R(Z)V

    goto :goto_e

    .line 3
    :cond_22
    check-cast p1, Lxyz/aethersx2/android/RadioButtonPreference;

    const/4 v2, 0x1

    invoke-virtual {p1, v2}, Landroidx/preference/TwoStatePreference;->R(Z)V

    .line 4
    iget-object p1, v0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 5
    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const-string v0, "Filenames/BIOS"

    .line 6
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 7
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return v2
.end method
