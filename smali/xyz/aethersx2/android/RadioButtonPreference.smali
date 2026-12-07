###### Class xyz.aethersx2.android.RadioButtonPreference (xyz.aethersx2.android.RadioButtonPreference)
.class public Lxyz/aethersx2/android/RadioButtonPreference;
.super Landroidx/preference/CheckBoxPreference;
.source "SourceFile"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/preference/CheckBoxPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const p1, 0x7f0c004b

    .line 2
    iput p1, p0, Landroidx/preference/Preference;->J:I

    return-void
.end method


# virtual methods
.method public u()V
    .registers 3

    .line 1
    iget-boolean v0, p0, Landroidx/preference/TwoStatePreference;->R:Z

    if-eqz v0, :cond_5

    return-void

    :cond_5
    xor-int/lit8 v0, v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroidx/preference/Preference;->a(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    .line 3
    invoke-virtual {p0, v0}, Landroidx/preference/TwoStatePreference;->R(Z)V

    :cond_14
    return-void
.end method
