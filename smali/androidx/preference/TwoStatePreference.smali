###### Class androidx.preference.TwoStatePreference (androidx.preference.TwoStatePreference)
.class public abstract Landroidx/preference/TwoStatePreference;
.super Landroidx/preference/Preference;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/preference/TwoStatePreference$a;
    }
.end annotation


# instance fields
.field public R:Z

.field public S:Ljava/lang/CharSequence;

.field public T:Ljava/lang/CharSequence;

.field public U:Z

.field public V:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .registers 5

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public A()Landroid/os/Parcelable;
    .registers 3

    .line 1
    invoke-super {p0}, Landroidx/preference/Preference;->A()Landroid/os/Parcelable;

    move-result-object v0

    .line 2
    iget-boolean v1, p0, Landroidx/preference/Preference;->v:Z

    if-eqz v1, :cond_9

    return-object v0

    .line 3
    :cond_9
    new-instance v1, Landroidx/preference/TwoStatePreference$a;

    invoke-direct {v1, v0}, Landroidx/preference/TwoStatePreference$a;-><init>(Landroid/os/Parcelable;)V

    .line 4
    iget-boolean v0, p0, Landroidx/preference/TwoStatePreference;->R:Z

    .line 5
    iput-boolean v0, v1, Landroidx/preference/TwoStatePreference$a;->d:Z

    return-object v1
.end method

.method public B(Ljava/lang/Object;)V
    .registers 2

    if-nez p1, :cond_4

    .line 1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    :cond_4
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->e(Z)Z

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/preference/TwoStatePreference;->R(Z)V

    return-void
.end method

.method public O()Z
    .registers 4

    .line 1
    iget-boolean v0, p0, Landroidx/preference/TwoStatePreference;->V:Z

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_9

    iget-boolean v0, p0, Landroidx/preference/TwoStatePreference;->R:Z

    goto :goto_10

    :cond_9
    iget-boolean v0, p0, Landroidx/preference/TwoStatePreference;->R:Z

    if-nez v0, :cond_f

    move v0, v1

    goto :goto_10

    :cond_f
    move v0, v2

    :goto_10
    if-nez v0, :cond_1a

    .line 2
    invoke-super {p0}, Landroidx/preference/Preference;->O()Z

    move-result v0

    if-eqz v0, :cond_19

    goto :goto_1a

    :cond_19
    move v1, v2

    :cond_1a
    :goto_1a
    return v1
.end method

.method public R(Z)V
    .registers 7

    .line 1
    iget-boolean v0, p0, Landroidx/preference/TwoStatePreference;->R:Z

    const/4 v1, 0x1

    if-eq v0, p1, :cond_7

    move v0, v1

    goto :goto_8

    :cond_7
    const/4 v0, 0x0

    :goto_8
    if-nez v0, :cond_e

    .line 2
    iget-boolean v2, p0, Landroidx/preference/TwoStatePreference;->U:Z

    if-nez v2, :cond_66

    .line 3
    :cond_e
    iput-boolean p1, p0, Landroidx/preference/TwoStatePreference;->R:Z

    .line 4
    iput-boolean v1, p0, Landroidx/preference/TwoStatePreference;->U:Z

    .line 5
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_5a

    :cond_19
    xor-int/lit8 v1, p1, 0x1

    .line 6
    invoke-virtual {p0, v1}, Landroidx/preference/Preference;->e(Z)Z

    move-result v1

    if-ne p1, v1, :cond_22

    goto :goto_5a

    .line 7
    :cond_22
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v1

    if-eqz v1, :cond_44

    .line 8
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    check-cast v1, Le3/s0;

    .line 9
    invoke-static {v2}, Le3/s0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 10
    invoke-static {v2}, Le3/s0;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 11
    iget-object v4, v1, Le3/s0;->b:Lc3/h;

    if-eqz p1, :cond_3b

    const-string p1, "true"

    goto :goto_3d

    :cond_3b
    const-string p1, "false"

    :goto_3d
    invoke-virtual {v4, v3, v2, p1}, Lc3/c;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    invoke-virtual {v1}, Le3/s0;->h()V

    goto :goto_5a

    .line 13
    :cond_44
    iget-object v1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v1}, Landroidx/preference/PreferenceManager;->getEditor()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 14
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v1, v2, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 15
    iget-object p1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->shouldCommit()Z

    move-result p1

    if-eqz p1, :cond_5a

    .line 16
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_5a
    :goto_5a
    if-eqz v0, :cond_66

    .line 17
    invoke-virtual {p0}, Landroidx/preference/TwoStatePreference;->O()Z

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->p(Z)V

    .line 18
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    :cond_66
    return-void
.end method

.method public S(Ljava/lang/CharSequence;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/preference/TwoStatePreference;->T:Ljava/lang/CharSequence;

    .line 2
    iget-boolean p1, p0, Landroidx/preference/TwoStatePreference;->R:Z

    if-nez p1, :cond_9

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    :cond_9
    return-void
.end method

.method public T(Ljava/lang/CharSequence;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/preference/TwoStatePreference;->S:Ljava/lang/CharSequence;

    .line 2
    iget-boolean p1, p0, Landroidx/preference/TwoStatePreference;->R:Z

    if-eqz p1, :cond_9

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    :cond_9
    return-void
.end method

.method public U(Landroid/view/View;)V
    .registers 6

    .line 1
    instance-of v0, p1, Landroid/widget/TextView;

    if-nez v0, :cond_5

    return-void

    .line 2
    :cond_5
    check-cast p1, Landroid/widget/TextView;

    const/4 v0, 0x1

    .line 3
    iget-boolean v1, p0, Landroidx/preference/TwoStatePreference;->R:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_1c

    iget-object v1, p0, Landroidx/preference/TwoStatePreference;->S:Ljava/lang/CharSequence;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1c

    .line 4
    iget-object v0, p0, Landroidx/preference/TwoStatePreference;->S:Ljava/lang/CharSequence;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1a
    move v0, v2

    goto :goto_2e

    .line 5
    :cond_1c
    iget-boolean v1, p0, Landroidx/preference/TwoStatePreference;->R:Z

    if-nez v1, :cond_2e

    iget-object v1, p0, Landroidx/preference/TwoStatePreference;->T:Ljava/lang/CharSequence;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2e

    .line 6
    iget-object v0, p0, Landroidx/preference/TwoStatePreference;->T:Ljava/lang/CharSequence;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1a

    :cond_2e
    :goto_2e
    if-eqz v0, :cond_3e

    .line 7
    invoke-virtual {p0}, Landroidx/preference/Preference;->l()Ljava/lang/CharSequence;

    move-result-object v1

    .line 8
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_3e

    .line 9
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    move v0, v2

    :cond_3e
    const/16 v1, 0x8

    if-nez v0, :cond_43

    goto :goto_44

    :cond_43
    move v2, v1

    .line 10
    :goto_44
    invoke-virtual {p1}, Landroid/widget/TextView;->getVisibility()I

    move-result v0

    if-eq v2, v0, :cond_4d

    .line 11
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_4d
    return-void
.end method

.method public V(Lx0/h;)V
    .registers 3

    const v0, 0x1020010

    .line 1
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object p1

    .line 2
    invoke-virtual {p0, p1}, Landroidx/preference/TwoStatePreference;->U(Landroid/view/View;)V

    return-void
.end method

.method public u()V
    .registers 3

    .line 1
    iget-boolean v0, p0, Landroidx/preference/TwoStatePreference;->R:Z

    xor-int/lit8 v0, v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroidx/preference/Preference;->a(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_11

    .line 3
    invoke-virtual {p0, v0}, Landroidx/preference/TwoStatePreference;->R(Z)V

    :cond_11
    return-void
.end method

.method public x(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .registers 4

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public z(Landroid/os/Parcelable;)V
    .registers 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, Landroidx/preference/TwoStatePreference$a;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    .line 2
    invoke-super {p0, p1}, Landroidx/preference/Preference;->z(Landroid/os/Parcelable;)V

    return-void

    .line 3
    :cond_10
    check-cast p1, Landroidx/preference/TwoStatePreference$a;

    .line 4
    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, v0}, Landroidx/preference/Preference;->z(Landroid/os/Parcelable;)V

    .line 5
    iget-boolean p1, p1, Landroidx/preference/TwoStatePreference$a;->d:Z

    invoke-virtual {p0, p1}, Landroidx/preference/TwoStatePreference;->R(Z)V

    return-void
.end method

###### Class androidx.preference.TwoStatePreference.a (androidx.preference.TwoStatePreference$a)
.class public Landroidx/preference/TwoStatePreference$a;
.super Landroidx/preference/Preference$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/TwoStatePreference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/preference/TwoStatePreference$a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public d:Z


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Landroidx/preference/TwoStatePreference$a$a;

    invoke-direct {v0}, Landroidx/preference/TwoStatePreference$a$a;-><init>()V

    sput-object v0, Landroidx/preference/TwoStatePreference$a;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .registers 3

    .line 1
    invoke-direct {p0, p1}, Landroidx/preference/Preference$b;-><init>(Landroid/os/Parcel;)V

    .line 2
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_b

    goto :goto_c

    :cond_b
    const/4 v0, 0x0

    :goto_c
    iput-boolean v0, p0, Landroidx/preference/TwoStatePreference$a;->d:Z

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcelable;)V
    .registers 2

    .line 3
    invoke-direct {p0, p1}, Landroidx/preference/Preference$b;-><init>(Landroid/os/Parcelable;)V

    return-void
.end method


# virtual methods
.method public writeToParcel(Landroid/os/Parcel;I)V
    .registers 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/AbsSavedState;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    iget-boolean p2, p0, Landroidx/preference/TwoStatePreference$a;->d:Z

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void
.end method

###### Class androidx.preference.TwoStatePreference.a.C0021a (androidx.preference.TwoStatePreference$a$a)
.class public final Landroidx/preference/TwoStatePreference$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/TwoStatePreference$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Landroidx/preference/TwoStatePreference$a;",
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
.method public createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .registers 3

    .line 1
    new-instance v0, Landroidx/preference/TwoStatePreference$a;

    invoke-direct {v0, p1}, Landroidx/preference/TwoStatePreference$a;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public newArray(I)[Ljava/lang/Object;
    .registers 2

    .line 1
    new-array p1, p1, [Landroidx/preference/TwoStatePreference$a;

    return-object p1
.end method
