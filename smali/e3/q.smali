###### Class e3.q (e3.q)
.class public final synthetic Le3/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/preference/ListPreference;)V
    .registers 3

    const/4 v0, 0x2

    iput v0, p0, Le3/q;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/q;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/ControllerBindingPreference;)V
    .registers 3

    const/4 v0, 0x0

    iput v0, p0, Le3/q;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/q;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/b$a;)V
    .registers 3

    const/4 v0, 0x1

    iput v0, p0, Le3/q;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/q;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lxyz/aethersx2/android/j;)V
    .registers 3

    const/4 v0, 0x3

    iput v0, p0, Le3/q;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/q;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 8

    iget v0, p0, Le3/q;->d:I

    const/4 v1, 0x1

    packed-switch v0, :pswitch_data_1d0

    goto/16 :goto_8c

    :pswitch_8
    iget-object v0, p0, Le3/q;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/preference/ListPreference;

    sget v1, Lxyz/aethersx2/android/f$a;->g0:I

    if-nez p2, :cond_15

    const/4 p2, 0x0

    .line 1
    invoke-virtual {v0, p2}, Landroidx/preference/ListPreference;->W(Ljava/lang/String;)V

    goto :goto_22

    .line 2
    :cond_15
    iget-object v1, v0, Landroidx/preference/ListPreference;->Y:[Ljava/lang/CharSequence;

    add-int/lit8 p2, p2, -0x1

    .line 3
    aget-object p2, v1, p2

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroidx/preference/ListPreference;->W(Ljava/lang/String;)V

    .line 4
    :goto_22
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void

    .line 5
    :pswitch_26
    iget-object p2, p0, Le3/q;->e:Ljava/lang/Object;

    check-cast p2, Lxyz/aethersx2/android/b$a;

    sget v0, Lxyz/aethersx2/android/b$a;->k0:I

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 7
    iget-object p1, p2, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 8
    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 9
    iget-object v0, p2, Lxyz/aethersx2/android/b$a;->h0:Landroidx/preference/PreferenceCategory;

    invoke-static {p1, v0}, Lxyz/aethersx2/android/b$a;->v0(Landroid/content/SharedPreferences$Editor;Landroidx/preference/PreferenceCategory;)V

    .line 10
    iget-object v0, p2, Lxyz/aethersx2/android/b$a;->j0:Landroidx/preference/PreferenceCategory;

    invoke-static {p1, v0}, Lxyz/aethersx2/android/b$a;->v0(Landroid/content/SharedPreferences$Editor;Landroidx/preference/PreferenceCategory;)V

    .line 11
    iget-object v0, p2, Lxyz/aethersx2/android/b$a;->i0:Landroidx/preference/PreferenceCategory;

    invoke-static {p1, v0}, Lxyz/aethersx2/android/b$a;->v0(Landroid/content/SharedPreferences$Editor;Landroidx/preference/PreferenceCategory;)V

    .line 12
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 13
    iget-object p1, p2, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    invoke-virtual {p1}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p1

    iget-object v0, p2, Lxyz/aethersx2/android/b$a;->f0:Lxyz/aethersx2/android/b;

    const v2, 0x7f100050

    new-array v3, v1, [Ljava/lang/Object;

    iget p2, p2, Lxyz/aethersx2/android/b$a;->g0:I

    .line 14
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const/4 v4, 0x0

    aput-object p2, v3, v4

    .line 15
    invoke-virtual {v0, v2, v3}, Landroidx/fragment/app/n;->E(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    .line 16
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    .line 17
    :pswitch_70
    iget-object p2, p0, Le3/q;->e:Ljava/lang/Object;

    check-cast p2, Lxyz/aethersx2/android/ControllerBindingPreference;

    .line 18
    invoke-virtual {p2}, Landroidx/preference/Preference;->k()Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 19
    iget-object v1, p2, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 20
    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 21
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 22
    invoke-virtual {p2}, Lxyz/aethersx2/android/ControllerBindingPreference;->T()V

    .line 23
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void

    .line 24
    :goto_8c
    iget-object p1, p0, Le3/q;->e:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/j;

    sget v0, Lxyz/aethersx2/android/j;->w:I

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p2, :cond_195

    if-eq p2, v1, :cond_185

    const/4 v0, 0x2

    if-eq p2, v0, :cond_182

    const/4 v0, 0x3

    if-eq p2, v0, :cond_17f

    const/4 v0, 0x4

    if-eq p2, v0, :cond_ac

    const/4 v0, 0x5

    if-eq p2, v0, :cond_a7

    goto/16 :goto_1ce

    .line 25
    :cond_a7
    invoke-virtual {p1}, Lxyz/aethersx2/android/j;->c()V

    goto/16 :goto_1ce

    .line 26
    :cond_ac
    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroidx/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p2

    .line 27
    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    .line 28
    iget-object v0, p1, Lxyz/aethersx2/android/j;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_be
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    if-eqz v1, :cond_fb

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lxyz/aethersx2/android/TouchscreenControllerButtonView;

    .line 29
    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lxyz/aethersx2/android/j;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {p2, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 30
    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lxyz/aethersx2/android/j;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {p2, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 31
    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerButtonView;->getConfigName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {p2, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 32
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 33
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 34
    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleX(F)V

    .line 35
    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleY(F)V

    goto :goto_be

    .line 36
    :cond_fb
    iget-object v0, p1, Lxyz/aethersx2/android/j;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_101
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_13b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lxyz/aethersx2/android/TouchscreenControllerAxisView;

    .line 37
    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lxyz/aethersx2/android/j;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {p2, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 38
    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lxyz/aethersx2/android/j;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {p2, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 39
    invoke-virtual {v1}, Lxyz/aethersx2/android/TouchscreenControllerAxisView;->getConfigName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {p2, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 40
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 41
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 42
    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleX(F)V

    .line 43
    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleY(F)V

    goto :goto_101

    .line 44
    :cond_13b
    iget-object v0, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    if-eqz v0, :cond_178

    .line 45
    invoke-virtual {v0}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 46
    iget-object v0, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v0}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 47
    iget-object v0, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v0}, Lxyz/aethersx2/android/TouchscreenControllerDPadView;->getConfigName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lxyz/aethersx2/android/j;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 48
    iget-object v0, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 49
    iget-object v0, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 50
    iget-object v0, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v0, v2}, Landroid/view/View;->setScaleX(F)V

    .line 51
    iget-object v0, p1, Lxyz/aethersx2/android/j;->k:Lxyz/aethersx2/android/TouchscreenControllerDPadView;

    invoke-virtual {v0, v2}, Landroid/view/View;->setScaleY(F)V

    .line 52
    :cond_178
    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 53
    invoke-virtual {p1}, Landroid/widget/FrameLayout;->requestLayout()V

    goto :goto_1ce

    .line 54
    :cond_17f
    iput v0, p1, Lxyz/aethersx2/android/j;->n:I

    goto :goto_1ce

    .line 55
    :cond_182
    iput v0, p1, Lxyz/aethersx2/android/j;->n:I

    goto :goto_1ce

    .line 56
    :cond_185
    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Lxyz/aethersx2/android/j;->b(Landroid/content/Context;)Landroidx/appcompat/app/d$a;

    move-result-object p1

    .line 57
    invoke-virtual {p1}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    goto :goto_1ce

    .line 58
    :cond_195
    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p2

    .line 59
    new-instance v0, Landroid/widget/SeekBar;

    invoke-direct {v0, p2}, Landroid/widget/SeekBar;-><init>(Landroid/content/Context;)V

    const/16 v1, 0x64

    .line 60
    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setMax(I)V

    .line 61
    iget v1, p1, Lxyz/aethersx2/android/j;->u:I

    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 62
    new-instance v1, Le3/j1;

    invoke-direct {v1, p1}, Le3/j1;-><init>(Lxyz/aethersx2/android/j;)V

    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 63
    new-instance p1, Landroidx/appcompat/app/d$a;

    invoke-direct {p1, p2}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    const p2, 0x7f10005e

    .line 64
    invoke-virtual {p1, p2}, Landroidx/appcompat/app/d$a;->h(I)Landroidx/appcompat/app/d$a;

    .line 65
    iget-object p2, p1, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, p2, Landroidx/appcompat/app/AlertController$b;->s:Landroid/view/View;

    const p2, 0x7f10005a

    .line 66
    sget-object v0, Le3/d;->x:Le3/d;

    invoke-virtual {p1, p2, v0}, Landroidx/appcompat/app/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 67
    invoke-virtual {p1}, Landroidx/appcompat/app/d$a;->a()Landroidx/appcompat/app/d;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    :goto_1ce
    return-void

    nop

    :pswitch_data_1d0
    .packed-switch 0x0
        :pswitch_70
        :pswitch_26
        :pswitch_8
    .end packed-switch
.end method
