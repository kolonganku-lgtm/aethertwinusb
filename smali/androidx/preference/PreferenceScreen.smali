###### Class androidx.preference.PreferenceScreen (androidx.preference.PreferenceScreen)
.class public final Landroidx/preference/PreferenceScreen;
.super Landroidx/preference/PreferenceGroup;
.source "SourceFile"


# instance fields
.field public Z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 5

    const v0, 0x7f040304

    const v1, 0x101008b

    .line 1
    invoke-static {p1, v0, v1}, La0/d;->a(Landroid/content/Context;II)I

    move-result v0

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/preference/PreferenceGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Landroidx/preference/PreferenceScreen;->Z:Z

    return-void
.end method


# virtual methods
.method public u()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->p:Landroid/content/Intent;

    if-nez v0, :cond_2a

    .line 2
    iget-object v0, p0, Landroidx/preference/Preference;->q:Ljava/lang/String;

    if-nez v0, :cond_2a

    .line 3
    invoke-virtual {p0}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v0

    if-nez v0, :cond_f

    goto :goto_2a

    .line 4
    :cond_f
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    .line 5
    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getOnNavigateToScreenListener()Landroidx/preference/PreferenceManager$b;

    move-result-object v0

    if-eqz v0, :cond_2a

    .line 6
    check-cast v0, Landroidx/preference/b;

    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/n;->j()Landroidx/fragment/app/q;

    move-result-object v1

    instance-of v1, v1, Landroidx/preference/b$f;

    if-eqz v1, :cond_2a

    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/n;->j()Landroidx/fragment/app/q;

    move-result-object v1

    check-cast v1, Landroidx/preference/b$f;

    .line 9
    invoke-interface {v1, v0, p0}, Landroidx/preference/b$f;->a(Landroidx/preference/b;Landroidx/preference/PreferenceScreen;)Z

    :cond_2a
    :goto_2a
    return-void
.end method
