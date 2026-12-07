###### Class androidx.preference.Preference (androidx.preference.Preference)
.class public Landroidx/preference/Preference;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/preference/Preference$f;,
        Landroidx/preference/Preference$b;,
        Landroidx/preference/Preference$g;,
        Landroidx/preference/Preference$c;,
        Landroidx/preference/Preference$e;,
        Landroidx/preference/Preference$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Landroidx/preference/Preference;",
        ">;"
    }
.end annotation


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public D:Z

.field public E:Z

.field public F:Z

.field public G:Z

.field public H:Z

.field public I:I

.field public J:I

.field public K:Landroidx/preference/Preference$c;

.field public L:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/preference/Preference;",
            ">;"
        }
    .end annotation
.end field

.field public M:Landroidx/preference/PreferenceGroup;

.field public N:Z

.field public O:Landroidx/preference/Preference$f;

.field public P:Landroidx/preference/Preference$g;

.field public final Q:Landroid/view/View$OnClickListener;

.field public d:Landroid/content/Context;

.field public e:Landroidx/preference/PreferenceManager;

.field public f:J

.field public g:Z

.field public h:Landroidx/preference/Preference$d;

.field public i:Landroidx/preference/Preference$e;

.field public j:I

.field public k:Ljava/lang/CharSequence;

.field public l:Ljava/lang/CharSequence;

.field public m:I

.field public n:Landroid/graphics/drawable/Drawable;

.field public o:Ljava/lang/String;

.field public p:Landroid/content/Intent;

.field public q:Ljava/lang/String;

.field public r:Landroid/os/Bundle;

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Ljava/lang/String;

.field public x:Ljava/lang/Object;

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 3

    const/4 v0, 0x0

    .line 82
    invoke-direct {p0, p1, v0}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 5

    const v0, 0x7f040305

    const v1, 0x101008e

    .line 81
    invoke-static {p1, v0, v1}, La0/d;->a(Landroid/content/Context;II)I

    move-result v0

    invoke-direct {p0, p1, p2, v0}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .registers 5

    const/4 v0, 0x0

    .line 80
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .registers 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7fffffff

    .line 2
    iput v0, p0, Landroidx/preference/Preference;->j:I

    const/4 v1, 0x1

    .line 3
    iput-boolean v1, p0, Landroidx/preference/Preference;->s:Z

    .line 4
    iput-boolean v1, p0, Landroidx/preference/Preference;->t:Z

    .line 5
    iput-boolean v1, p0, Landroidx/preference/Preference;->v:Z

    .line 6
    iput-boolean v1, p0, Landroidx/preference/Preference;->y:Z

    .line 7
    iput-boolean v1, p0, Landroidx/preference/Preference;->z:Z

    .line 8
    iput-boolean v1, p0, Landroidx/preference/Preference;->A:Z

    .line 9
    iput-boolean v1, p0, Landroidx/preference/Preference;->B:Z

    .line 10
    iput-boolean v1, p0, Landroidx/preference/Preference;->C:Z

    .line 11
    iput-boolean v1, p0, Landroidx/preference/Preference;->E:Z

    .line 12
    iput-boolean v1, p0, Landroidx/preference/Preference;->H:Z

    const v2, 0x7f0c008c

    .line 13
    iput v2, p0, Landroidx/preference/Preference;->I:I

    .line 14
    new-instance v3, Landroidx/preference/Preference$a;

    invoke-direct {v3, p0}, Landroidx/preference/Preference$a;-><init>(Landroidx/preference/Preference;)V

    iput-object v3, p0, Landroidx/preference/Preference;->Q:Landroid/view/View$OnClickListener;

    .line 15
    iput-object p1, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 16
    sget-object v3, Lx0/i;->g:[I

    invoke-virtual {p1, p2, v3, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/16 p2, 0x17

    const/4 p3, 0x0

    .line 17
    invoke-static {p1, p2, p3, p3}, La0/d;->c(Landroid/content/res/TypedArray;III)I

    move-result p2

    iput p2, p0, Landroidx/preference/Preference;->m:I

    const/16 p2, 0x1a

    .line 18
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_47

    const/4 p2, 0x6

    .line 19
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 20
    :cond_47
    iput-object p2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    const/16 p2, 0x22

    const/4 p4, 0x4

    .line 21
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    if-nez p2, :cond_56

    .line 22
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    .line 23
    :cond_56
    iput-object p2, p0, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    const/16 p2, 0x21

    const/4 p4, 0x7

    .line 24
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    if-nez p2, :cond_65

    .line 25
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    .line 26
    :cond_65
    iput-object p2, p0, Landroidx/preference/Preference;->l:Ljava/lang/CharSequence;

    const/16 p2, 0x1c

    const/16 p4, 0x8

    .line 27
    invoke-virtual {p1, p4, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p4

    .line 28
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    .line 29
    iput p2, p0, Landroidx/preference/Preference;->j:I

    const/16 p2, 0x16

    const/16 p4, 0xd

    .line 30
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_83

    .line 31
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 32
    :cond_83
    iput-object p2, p0, Landroidx/preference/Preference;->q:Ljava/lang/String;

    const/16 p2, 0x1b

    const/4 p4, 0x3

    .line 33
    invoke-virtual {p1, p4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    .line 34
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    .line 35
    iput p2, p0, Landroidx/preference/Preference;->I:I

    const/16 p2, 0x23

    const/16 p4, 0x9

    .line 36
    invoke-virtual {p1, p4, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    .line 37
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    .line 38
    iput p2, p0, Landroidx/preference/Preference;->J:I

    const/16 p2, 0x15

    const/4 p4, 0x2

    .line 39
    invoke-virtual {p1, p4, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p4

    .line 40
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 41
    iput-boolean p2, p0, Landroidx/preference/Preference;->s:Z

    const/16 p2, 0x1e

    const/4 p4, 0x5

    .line 42
    invoke-virtual {p1, p4, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p4

    .line 43
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 44
    iput-boolean p2, p0, Landroidx/preference/Preference;->t:Z

    const/16 p2, 0x1d

    .line 45
    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p4

    .line 46
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 47
    iput-boolean p2, p0, Landroidx/preference/Preference;->v:Z

    const/16 p2, 0x13

    const/16 p4, 0xa

    .line 48
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_d4

    .line 49
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 50
    :cond_d4
    iput-object p2, p0, Landroidx/preference/Preference;->w:Ljava/lang/String;

    .line 51
    iget-boolean p2, p0, Landroidx/preference/Preference;->t:Z

    const/16 p4, 0x10

    .line 52
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 53
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 54
    iput-boolean p2, p0, Landroidx/preference/Preference;->B:Z

    .line 55
    iget-boolean p2, p0, Landroidx/preference/Preference;->t:Z

    const/16 p4, 0x11

    .line 56
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 57
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 58
    iput-boolean p2, p0, Landroidx/preference/Preference;->C:Z

    const/16 p2, 0x12

    .line 59
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p4

    if-eqz p4, :cond_101

    .line 60
    invoke-virtual {p0, p1, p2}, Landroidx/preference/Preference;->x(Landroid/content/res/TypedArray;I)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, p0, Landroidx/preference/Preference;->x:Ljava/lang/Object;

    goto :goto_10f

    :cond_101
    const/16 p2, 0xb

    .line 61
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p4

    if-eqz p4, :cond_10f

    .line 62
    invoke-virtual {p0, p1, p2}, Landroidx/preference/Preference;->x(Landroid/content/res/TypedArray;I)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, p0, Landroidx/preference/Preference;->x:Ljava/lang/Object;

    :cond_10f
    :goto_10f
    const/16 p2, 0x1f

    const/16 p4, 0xc

    .line 63
    invoke-virtual {p1, p4, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p4

    .line 64
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 65
    iput-boolean p2, p0, Landroidx/preference/Preference;->H:Z

    const/16 p2, 0x20

    .line 66
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p4

    iput-boolean p4, p0, Landroidx/preference/Preference;->D:Z

    if-eqz p4, :cond_133

    const/16 p4, 0xe

    .line 67
    invoke-virtual {p1, p4, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p4

    .line 68
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 69
    iput-boolean p2, p0, Landroidx/preference/Preference;->E:Z

    :cond_133
    const/16 p2, 0x18

    const/16 p4, 0xf

    .line 70
    invoke-virtual {p1, p4, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p4

    .line 71
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 72
    iput-boolean p2, p0, Landroidx/preference/Preference;->F:Z

    const/16 p2, 0x19

    .line 73
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p4

    .line 74
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 75
    iput-boolean p2, p0, Landroidx/preference/Preference;->A:Z

    const/16 p2, 0x14

    .line 76
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    .line 77
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 78
    iput-boolean p2, p0, Landroidx/preference/Preference;->G:Z

    .line 79
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public A()Landroid/os/Parcelable;
    .registers 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/preference/Preference;->N:Z

    .line 2
    sget-object v0, Landroid/view/AbsSavedState;->EMPTY_STATE:Landroid/view/AbsSavedState;

    return-object v0
.end method

.method public B(Ljava/lang/Object;)V
    .registers 2

    return-void
.end method

.method public C(Landroid/view/View;)V
    .registers 8

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p1

    if-eqz p1, :cond_9e

    .line 2
    iget-boolean p1, p0, Landroidx/preference/Preference;->t:Z

    if-nez p1, :cond_c

    goto/16 :goto_9e

    .line 3
    :cond_c
    invoke-virtual {p0}, Landroidx/preference/Preference;->u()V

    .line 4
    iget-object p1, p0, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    if-eqz p1, :cond_1b

    invoke-interface {p1, p0}, Landroidx/preference/Preference$e;->b(Landroidx/preference/Preference;)Z

    move-result p1

    if-eqz p1, :cond_1b

    goto/16 :goto_9e

    .line 5
    :cond_1b
    iget-object p1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    if-eqz p1, :cond_95

    .line 6
    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->getOnPreferenceTreeClickListener()Landroidx/preference/PreferenceManager$c;

    move-result-object p1

    if-eqz p1, :cond_95

    .line 7
    check-cast p1, Landroidx/preference/b;

    .line 8
    iget-object v0, p0, Landroidx/preference/Preference;->q:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_92

    .line 9
    invoke-virtual {p1}, Landroidx/fragment/app/n;->j()Landroidx/fragment/app/q;

    move-result-object v0

    instance-of v0, v0, Landroidx/preference/b$e;

    if-eqz v0, :cond_3f

    .line 10
    invoke-virtual {p1}, Landroidx/fragment/app/n;->j()Landroidx/fragment/app/q;

    move-result-object v0

    check-cast v0, Landroidx/preference/b$e;

    .line 11
    invoke-interface {v0, p1, p0}, Landroidx/preference/b$e;->a(Landroidx/preference/b;Landroidx/preference/Preference;)Z

    move-result v0

    goto :goto_40

    :cond_3f
    move v0, v1

    :goto_40
    if-nez v0, :cond_91

    const-string v0, "PreferenceFragment"

    const-string v2, "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments."

    .line 12
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    invoke-virtual {p1}, Landroidx/fragment/app/n;->e0()Landroidx/fragment/app/q;

    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object v0

    .line 15
    iget-object v2, p0, Landroidx/preference/Preference;->r:Landroid/os/Bundle;

    if-nez v2, :cond_5c

    .line 16
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, p0, Landroidx/preference/Preference;->r:Landroid/os/Bundle;

    .line 17
    :cond_5c
    iget-object v2, p0, Landroidx/preference/Preference;->r:Landroid/os/Bundle;

    .line 18
    invoke-virtual {v0}, Landroidx/fragment/app/b0;->K()Landroidx/fragment/app/x;

    move-result-object v3

    .line 19
    invoke-virtual {p1}, Landroidx/fragment/app/n;->e0()Landroidx/fragment/app/q;

    move-result-object v4

    invoke-virtual {v4}, Landroid/app/Activity;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v4

    .line 20
    iget-object v5, p0, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 21
    invoke-virtual {v3, v4, v5}, Landroidx/fragment/app/x;->a(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object v3

    .line 22
    invoke-virtual {v3, v2}, Landroidx/fragment/app/n;->k0(Landroid/os/Bundle;)V

    .line 23
    invoke-virtual {v3, p1, v1}, Landroidx/fragment/app/n;->p0(Landroidx/fragment/app/n;I)V

    .line 24
    new-instance v1, Landroidx/fragment/app/a;

    invoke-direct {v1, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    .line 25
    iget-object p1, p1, Landroidx/fragment/app/n;->H:Landroid/view/View;

    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-virtual {v1, p1, v3}, Landroidx/fragment/app/j0;->g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;

    const/4 p1, 0x0

    .line 27
    invoke-virtual {v1, p1}, Landroidx/fragment/app/j0;->c(Ljava/lang/String;)Landroidx/fragment/app/j0;

    .line 28
    invoke-virtual {v1}, Landroidx/fragment/app/a;->d()I

    :cond_91
    const/4 v1, 0x1

    :cond_92
    if-eqz v1, :cond_95

    goto :goto_9e

    .line 29
    :cond_95
    iget-object p1, p0, Landroidx/preference/Preference;->p:Landroid/content/Intent;

    if-eqz p1, :cond_9e

    .line 30
    iget-object v0, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 31
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    :cond_9e
    :goto_9e
    return-void
.end method

.method public D(F)Z
    .registers 7

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v0

    if-nez v0, :cond_8

    const/4 p1, 0x0

    return p1

    :cond_8
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 2
    invoke-virtual {p0, v0}, Landroidx/preference/Preference;->f(F)F

    move-result v0

    cmpl-float v0, p1, v0

    const/4 v1, 0x1

    if-nez v0, :cond_14

    return v1

    .line 3
    :cond_14
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_33

    .line 4
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    check-cast v0, Le3/s0;

    .line 5
    invoke-static {v2}, Le3/s0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-static {v2}, Le3/s0;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 7
    iget-object v4, v0, Le3/s0;->b:Lc3/h;

    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, v3, v2, p1}, Lc3/c;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    invoke-virtual {v0}, Le3/s0;->h()V

    goto :goto_49

    .line 9
    :cond_33
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getEditor()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 10
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v0, v2, p1}, Landroid/content/SharedPreferences$Editor;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 11
    iget-object p1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->shouldCommit()Z

    move-result p1

    if-eqz p1, :cond_49

    .line 12
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_49
    :goto_49
    return v1
.end method

.method public E(I)Z
    .registers 7

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v0

    if-nez v0, :cond_8

    const/4 p1, 0x0

    return p1

    :cond_8
    not-int v0, p1

    .line 2
    invoke-virtual {p0, v0}, Landroidx/preference/Preference;->g(I)I

    move-result v0

    const/4 v1, 0x1

    if-ne p1, v0, :cond_11

    return v1

    .line 3
    :cond_11
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_30

    .line 4
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    check-cast v0, Le3/s0;

    .line 5
    invoke-static {v2}, Le3/s0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-static {v2}, Le3/s0;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 7
    iget-object v4, v0, Le3/s0;->b:Lc3/h;

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, v3, v2, p1}, Lc3/c;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    invoke-virtual {v0}, Le3/s0;->h()V

    goto :goto_46

    .line 9
    :cond_30
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getEditor()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 10
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v0, v2, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 11
    iget-object p1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->shouldCommit()Z

    move-result p1

    if-eqz p1, :cond_46

    .line 12
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_46
    :goto_46
    return v1
.end method

.method public F(Ljava/lang/String;)Z
    .registers 5

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v0

    if-nez v0, :cond_8

    const/4 p1, 0x0

    return p1

    :cond_8
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/preference/Preference;->h(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_15

    return v1

    .line 3
    :cond_15
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_21

    .line 4
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-virtual {v0, v2, p1}, Lx0/e;->d(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_37

    .line 5
    :cond_21
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getEditor()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 6
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v0, v2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 7
    iget-object p1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->shouldCommit()Z

    move-result p1

    if-eqz p1, :cond_37

    .line 8
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_37
    :goto_37
    return v1
.end method

.method public final G(Landroid/view/View;Z)V
    .registers 5

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 2
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1b

    .line 3
    check-cast p1, Landroid/view/ViewGroup;

    .line 4
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_f
    if-ltz v0, :cond_1b

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {p0, v1, p2}, Landroidx/preference/Preference;->G(Landroid/view/View;Z)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_f

    :cond_1b
    return-void
.end method

.method public H(I)V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    invoke-static {v0, p1}, Lf/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 2
    iget-object v1, p0, Landroidx/preference/Preference;->n:Landroid/graphics/drawable/Drawable;

    if-eq v1, v0, :cond_12

    .line 3
    iput-object v0, p0, Landroidx/preference/Preference;->n:Landroid/graphics/drawable/Drawable;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Landroidx/preference/Preference;->m:I

    .line 5
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    .line 6
    :cond_12
    iput p1, p0, Landroidx/preference/Preference;->m:I

    return-void
.end method

.method public I(Z)V
    .registers 3

    .line 1
    iget-boolean v0, p0, Landroidx/preference/Preference;->F:Z

    if-eq v0, p1, :cond_9

    .line 2
    iput-boolean p1, p0, Landroidx/preference/Preference;->F:Z

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    :cond_9
    return-void
.end method

.method public J(Ljava/lang/String;)V
    .registers 3

    .line 1
    iput-object p1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 2
    iget-boolean p1, p0, Landroidx/preference/Preference;->u:Z

    if-eqz p1, :cond_20

    invoke-virtual {p0}, Landroidx/preference/Preference;->m()Z

    move-result p1

    if-nez p1, :cond_20

    .line 3
    iget-object p1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_18

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/preference/Preference;->u:Z

    goto :goto_20

    .line 5
    :cond_18
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Preference does not have a key assigned."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_20
    :goto_20
    return-void
.end method

.method public K(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->L(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public L(Ljava/lang/CharSequence;)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->P:Landroidx/preference/Preference$g;

    if-nez v0, :cond_12

    .line 2
    iget-object v0, p0, Landroidx/preference/Preference;->l:Ljava/lang/CharSequence;

    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_11

    .line 3
    iput-object p1, p0, Landroidx/preference/Preference;->l:Ljava/lang/CharSequence;

    .line 4
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    :cond_11
    return-void

    .line 5
    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Preference already has a SummaryProvider set."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public M(I)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public N(Ljava/lang/CharSequence;)V
    .registers 3

    if-nez p1, :cond_6

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    if-nez v0, :cond_10

    :cond_6
    if-eqz p1, :cond_15

    iget-object v0, p0, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    .line 2
    :cond_10
    iput-object p1, p0, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    :cond_15
    return-void
.end method

.method public O()Z
    .registers 2

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public P()Z
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    if-eqz v0, :cond_10

    .line 2
    iget-boolean v0, p0, Landroidx/preference/Preference;->v:Z

    if-eqz v0, :cond_10

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->m()Z

    move-result v0

    if-eqz v0, :cond_10

    const/4 v0, 0x1

    goto :goto_11

    :cond_10
    const/4 v0, 0x0

    :goto_11
    return v0
.end method

.method public final Q()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->w:Ljava/lang/String;

    if-eqz v0, :cond_17

    .line 2
    iget-object v1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    if-nez v1, :cond_a

    const/4 v0, 0x0

    goto :goto_e

    .line 3
    :cond_a
    invoke-virtual {v1, v0}, Landroidx/preference/PreferenceManager;->findPreference(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    :goto_e
    if-eqz v0, :cond_17

    .line 4
    iget-object v0, v0, Landroidx/preference/Preference;->L:Ljava/util/List;

    if-eqz v0, :cond_17

    .line 5
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    :cond_17
    return-void
.end method

.method public a(Ljava/lang/Object;)Z
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->h:Landroidx/preference/Preference$d;

    if-eqz v0, :cond_d

    invoke-interface {v0, p0, p1}, Landroidx/preference/Preference$d;->a(Landroidx/preference/Preference;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    goto :goto_d

    :cond_b
    const/4 p1, 0x0

    goto :goto_e

    :cond_d
    :goto_d
    const/4 p1, 0x1

    :goto_e
    return p1
.end method

.method public b(Landroid/os/Bundle;)V
    .registers 3

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->m()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 2
    iget-object v0, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    if-eqz p1, :cond_21

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Landroidx/preference/Preference;->N:Z

    .line 4
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->z(Landroid/os/Parcelable;)V

    .line 5
    iget-boolean p1, p0, Landroidx/preference/Preference;->N:Z

    if-eqz p1, :cond_19

    goto :goto_21

    .line 6
    :cond_19
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Derived class did not call super.onRestoreInstanceState()"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_21
    :goto_21
    return-void
.end method

.method public c(Landroid/os/Bundle;)V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->m()Z

    move-result v0

    if-eqz v0, :cond_21

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/preference/Preference;->N:Z

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->A()Landroid/os/Parcelable;

    move-result-object v0

    .line 4
    iget-boolean v1, p0, Landroidx/preference/Preference;->N:Z

    if-eqz v1, :cond_19

    if-eqz v0, :cond_21

    .line 5
    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    goto :goto_21

    .line 6
    :cond_19
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Derived class did not call super.onSaveInstanceState()"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_21
    :goto_21
    return-void
.end method

.method public compareTo(Ljava/lang/Object;)I
    .registers 4

    .line 1
    check-cast p1, Landroidx/preference/Preference;

    .line 2
    iget v0, p0, Landroidx/preference/Preference;->j:I

    iget v1, p1, Landroidx/preference/Preference;->j:I

    if-eq v0, v1, :cond_a

    sub-int/2addr v0, v1

    goto :goto_28

    .line 3
    :cond_a
    iget-object v0, p0, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    iget-object v1, p1, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    if-ne v0, v1, :cond_12

    const/4 v0, 0x0

    goto :goto_28

    :cond_12
    if-nez v0, :cond_16

    const/4 v0, 0x1

    goto :goto_28

    :cond_16
    if-nez v1, :cond_1a

    const/4 v0, -0x1

    goto :goto_28

    .line 4
    :cond_1a
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    move-result v0

    :goto_28
    return v0
.end method

.method public d()J
    .registers 3

    .line 1
    iget-wide v0, p0, Landroidx/preference/Preference;->f:J

    return-wide v0
.end method

.method public e(Z)Z
    .registers 5

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v0

    if-nez v0, :cond_7

    return p1

    .line 2
    :cond_7
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_4b

    .line 3
    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    check-cast v0, Le3/s0;

    .line 4
    invoke-static {v1}, Le3/s0;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 5
    invoke-static {v1}, Le3/s0;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 6
    iget-object v0, v0, Le3/s0;->b:Lc3/h;

    invoke-virtual {v0, v2, v1}, Lc3/c;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_22

    goto :goto_4a

    .line 7
    :cond_22
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p1

    const-string v0, "yes"

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_49

    const-string v0, "true"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_49

    const-string v0, "enabled"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_49

    const-string v0, "1"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_47

    goto :goto_49

    :cond_47
    const/4 p1, 0x0

    goto :goto_4a

    :cond_49
    :goto_49
    const/4 p1, 0x1

    :goto_4a
    return p1

    .line 9
    :cond_4b
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object v0

    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    return p1
.end method

.method public f(F)F
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v0

    if-nez v0, :cond_7

    return p1

    .line 2
    :cond_7
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_14

    .line 3
    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, Lx0/e;->a(Ljava/lang/String;F)F

    move-result p1

    return p1

    .line 4
    :cond_14
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object v0

    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result p1

    return p1
.end method

.method public g(I)I
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v0

    if-nez v0, :cond_7

    return p1

    .line 2
    :cond_7
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_14

    .line 3
    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, Lx0/e;->b(Ljava/lang/String;I)I

    move-result p1

    return p1

    .line 4
    :cond_14
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object v0

    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p1

    return p1
.end method

.method public h(Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v0

    if-nez v0, :cond_7

    return-object p1

    .line 2
    :cond_7
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_14

    .line 3
    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, Lx0/e;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 4
    :cond_14
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object v0

    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public i(Ljava/util/Set;)Ljava/util/Set;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result v0

    if-nez v0, :cond_7

    return-object p1

    .line 2
    :cond_7
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_e

    return-object p1

    .line 3
    :cond_e
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object v0

    iget-object v1, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public j()Lx0/e;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    if-eqz v0, :cond_9

    .line 2
    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getPreferenceDataStore()Lx0/e;

    move-result-object v0

    return-object v0

    :cond_9
    const/4 v0, 0x0

    return-object v0
.end method

.method public k()Landroid/content/SharedPreferences;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    if-eqz v0, :cond_12

    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object v0

    if-eqz v0, :cond_b

    goto :goto_12

    .line 2
    :cond_b
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0

    :cond_12
    :goto_12
    const/4 v0, 0x0

    return-object v0
.end method

.method public l()Ljava/lang/CharSequence;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->P:Landroidx/preference/Preference$g;

    if-eqz v0, :cond_9

    .line 2
    invoke-interface {v0, p0}, Landroidx/preference/Preference$g;->a(Landroidx/preference/Preference;)Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0

    .line 3
    :cond_9
    iget-object v0, p0, Landroidx/preference/Preference;->l:Ljava/lang/CharSequence;

    return-object v0
.end method

.method public m()Z
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public n()Z
    .registers 2

    .line 1
    iget-boolean v0, p0, Landroidx/preference/Preference;->s:Z

    if-eqz v0, :cond_e

    iget-boolean v0, p0, Landroidx/preference/Preference;->y:Z

    if-eqz v0, :cond_e

    iget-boolean v0, p0, Landroidx/preference/Preference;->z:Z

    if-eqz v0, :cond_e

    const/4 v0, 0x1

    goto :goto_f

    :cond_e
    const/4 v0, 0x0

    :goto_f
    return v0
.end method

.method public o()V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->K:Landroidx/preference/Preference$c;

    if-eqz v0, :cond_15

    .line 2
    check-cast v0, Landroidx/preference/c;

    .line 3
    iget-object v1, v0, Landroidx/preference/c;->e:Ljava/util/List;

    invoke-interface {v1, p0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_15

    .line 4
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->c(IILjava/lang/Object;)V

    :cond_15
    return-void
.end method

.method public p(Z)V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->L:Ljava/util/List;

    if-nez v0, :cond_5

    return-void

    .line 2
    :cond_5
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_a
    if-ge v2, v1, :cond_18

    .line 3
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/preference/Preference;

    invoke-virtual {v3, p0, p1}, Landroidx/preference/Preference;->v(Landroidx/preference/Preference;Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_a

    :cond_18
    return-void
.end method

.method public q()V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->K:Landroidx/preference/Preference$c;

    if-eqz v0, :cond_14

    .line 2
    check-cast v0, Landroidx/preference/c;

    .line 3
    iget-object v1, v0, Landroidx/preference/c;->g:Landroid/os/Handler;

    iget-object v2, v0, Landroidx/preference/c;->h:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 4
    iget-object v1, v0, Landroidx/preference/c;->g:Landroid/os/Handler;

    iget-object v0, v0, Landroidx/preference/c;->h:Ljava/lang/Runnable;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_14
    return-void
.end method

.method public r()V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->w:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_2e

    .line 2
    :cond_9
    iget-object v0, p0, Landroidx/preference/Preference;->w:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    if-nez v1, :cond_11

    const/4 v0, 0x0

    goto :goto_15

    .line 4
    :cond_11
    invoke-virtual {v1, v0}, Landroidx/preference/PreferenceManager;->findPreference(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    :goto_15
    if-eqz v0, :cond_2f

    .line 5
    iget-object v1, v0, Landroidx/preference/Preference;->L:Ljava/util/List;

    if-nez v1, :cond_22

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Landroidx/preference/Preference;->L:Ljava/util/List;

    .line 7
    :cond_22
    iget-object v1, v0, Landroidx/preference/Preference;->L:Ljava/util/List;

    invoke-interface {v1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    invoke-virtual {v0}, Landroidx/preference/Preference;->O()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Landroidx/preference/Preference;->v(Landroidx/preference/Preference;Z)V

    :goto_2e
    return-void

    .line 9
    :cond_2f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Dependency \""

    invoke-static {v1}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Landroidx/preference/Preference;->w:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\" not found for preference \""

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\" (title: \""

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "\""

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public s(Landroidx/preference/PreferenceManager;)V
    .registers 4

    .line 1
    iput-object p1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    .line 2
    iget-boolean v0, p0, Landroidx/preference/Preference;->g:Z

    if-nez v0, :cond_c

    .line 3
    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->getNextId()J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/preference/Preference;->f:J

    .line 4
    :cond_c
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object p1

    if-eqz p1, :cond_18

    .line 5
    iget-object p1, p0, Landroidx/preference/Preference;->x:Ljava/lang/Object;

    .line 6
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->B(Ljava/lang/Object;)V

    goto :goto_37

    .line 7
    :cond_18
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result p1

    if-eqz p1, :cond_30

    .line 8
    invoke-virtual {p0}, Landroidx/preference/Preference;->k()Landroid/content/SharedPreferences;

    move-result-object p1

    iget-object v0, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    invoke-interface {p1, v0}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_2b

    goto :goto_30

    :cond_2b
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->B(Ljava/lang/Object;)V

    goto :goto_37

    .line 10
    :cond_30
    :goto_30
    iget-object p1, p0, Landroidx/preference/Preference;->x:Ljava/lang/Object;

    if-eqz p1, :cond_37

    .line 11
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->B(Ljava/lang/Object;)V

    :cond_37
    :goto_37
    return-void
.end method

.method public t(Lx0/h;)V
    .registers 10

    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$b0;->d:Landroid/view/View;

    .line 2
    iget-object v1, p0, Landroidx/preference/Preference;->Q:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 v1, 0x0

    .line 3
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    const v2, 0x1020010

    .line 4
    invoke-virtual {p1, v2}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    const/4 v3, 0x0

    const/16 v4, 0x8

    if-eqz v2, :cond_35

    .line 5
    invoke-virtual {p0}, Landroidx/preference/Preference;->l()Ljava/lang/CharSequence;

    move-result-object v5

    .line 6
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_32

    .line 7
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 9
    invoke-virtual {v2}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_36

    .line 10
    :cond_32
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_35
    move-object v2, v3

    :goto_36
    const v5, 0x1020016

    .line 11
    invoke-virtual {p1, v5}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    if-eqz v5, :cond_6f

    .line 12
    iget-object v6, p0, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    .line 13
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_6c

    .line 14
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 16
    iget-boolean v6, p0, Landroidx/preference/Preference;->D:Z

    if-eqz v6, :cond_58

    .line 17
    iget-boolean v6, p0, Landroidx/preference/Preference;->E:Z

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 18
    :cond_58
    iget-boolean v6, p0, Landroidx/preference/Preference;->t:Z

    if-nez v6, :cond_6f

    .line 19
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v6

    if-eqz v6, :cond_6f

    if-eqz v2, :cond_6f

    .line 20
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_6f

    .line 21
    :cond_6c
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_6f
    :goto_6f
    const v2, 0x1020006

    .line 22
    invoke-virtual {p1, v2}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    const/4 v5, 0x4

    if-eqz v2, :cond_a8

    .line 23
    iget v6, p0, Landroidx/preference/Preference;->m:I

    if-nez v6, :cond_83

    iget-object v7, p0, Landroidx/preference/Preference;->n:Landroid/graphics/drawable/Drawable;

    if-eqz v7, :cond_96

    .line 24
    :cond_83
    iget-object v7, p0, Landroidx/preference/Preference;->n:Landroid/graphics/drawable/Drawable;

    if-nez v7, :cond_8f

    .line 25
    iget-object v7, p0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    invoke-static {v7, v6}, Lf/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v6

    iput-object v6, p0, Landroidx/preference/Preference;->n:Landroid/graphics/drawable/Drawable;

    .line 26
    :cond_8f
    iget-object v6, p0, Landroidx/preference/Preference;->n:Landroid/graphics/drawable/Drawable;

    if-eqz v6, :cond_96

    .line 27
    invoke-virtual {v2, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 28
    :cond_96
    iget-object v6, p0, Landroidx/preference/Preference;->n:Landroid/graphics/drawable/Drawable;

    if-eqz v6, :cond_9e

    .line 29
    invoke-virtual {v2, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_a8

    .line 30
    :cond_9e
    iget-boolean v6, p0, Landroidx/preference/Preference;->F:Z

    if-eqz v6, :cond_a4

    move v6, v5

    goto :goto_a5

    :cond_a4
    move v6, v4

    :goto_a5
    invoke-virtual {v2, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    :cond_a8
    :goto_a8
    const v2, 0x7f090122

    .line 31
    invoke-virtual {p1, v2}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v2

    if-nez v2, :cond_b8

    const v2, 0x102003e

    .line 32
    invoke-virtual {p1, v2}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v2

    :cond_b8
    if-eqz v2, :cond_ca

    .line 33
    iget-object v6, p0, Landroidx/preference/Preference;->n:Landroid/graphics/drawable/Drawable;

    if-eqz v6, :cond_c2

    .line 34
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_ca

    .line 35
    :cond_c2
    iget-boolean v1, p0, Landroidx/preference/Preference;->F:Z

    if-eqz v1, :cond_c7

    move v4, v5

    :cond_c7
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 36
    :cond_ca
    :goto_ca
    iget-boolean v1, p0, Landroidx/preference/Preference;->H:Z

    if-eqz v1, :cond_d6

    .line 37
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Landroidx/preference/Preference;->G(Landroid/view/View;Z)V

    goto :goto_da

    :cond_d6
    const/4 v1, 0x1

    .line 38
    invoke-virtual {p0, v0, v1}, Landroidx/preference/Preference;->G(Landroid/view/View;Z)V

    .line 39
    :goto_da
    iget-boolean v1, p0, Landroidx/preference/Preference;->t:Z

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 42
    iget-boolean v2, p0, Landroidx/preference/Preference;->B:Z

    .line 43
    iput-boolean v2, p1, Lx0/h;->x:Z

    .line 44
    iget-boolean v2, p0, Landroidx/preference/Preference;->C:Z

    .line 45
    iput-boolean v2, p1, Lx0/h;->y:Z

    .line 46
    iget-boolean p1, p0, Landroidx/preference/Preference;->G:Z

    if-eqz p1, :cond_f9

    .line 47
    iget-object v2, p0, Landroidx/preference/Preference;->O:Landroidx/preference/Preference$f;

    if-nez v2, :cond_f9

    .line 48
    new-instance v2, Landroidx/preference/Preference$f;

    invoke-direct {v2, p0}, Landroidx/preference/Preference$f;-><init>(Landroidx/preference/Preference;)V

    iput-object v2, p0, Landroidx/preference/Preference;->O:Landroidx/preference/Preference$f;

    :cond_f9
    if-eqz p1, :cond_fe

    .line 49
    iget-object v2, p0, Landroidx/preference/Preference;->O:Landroidx/preference/Preference$f;

    goto :goto_ff

    :cond_fe
    move-object v2, v3

    :goto_ff
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnCreateContextMenuListener(Landroid/view/View$OnCreateContextMenuListener;)V

    .line 50
    invoke-virtual {v0, p1}, Landroid/view/View;->setLongClickable(Z)V

    if-eqz p1, :cond_10e

    if-nez v1, :cond_10e

    .line 51
    sget-object p1, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 52
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_10e
    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    iget-object v1, p0, Landroidx/preference/Preference;->k:Ljava/lang/CharSequence;

    .line 3
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    const/16 v3, 0x20

    if-nez v2, :cond_15

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 5
    :cond_15
    invoke-virtual {p0}, Landroidx/preference/Preference;->l()Ljava/lang/CharSequence;

    move-result-object v1

    .line 6
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_25

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 8
    :cond_25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    if-lez v1, :cond_34

    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 10
    :cond_34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u()V
    .registers 1

    return-void
.end method

.method public v(Landroidx/preference/Preference;Z)V
    .registers 3

    .line 1
    iget-boolean p1, p0, Landroidx/preference/Preference;->y:Z

    if-ne p1, p2, :cond_12

    xor-int/lit8 p1, p2, 0x1

    .line 2
    iput-boolean p1, p0, Landroidx/preference/Preference;->y:Z

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->O()Z

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->p(Z)V

    .line 4
    invoke-virtual {p0}, Landroidx/preference/Preference;->o()V

    :cond_12
    return-void
.end method

.method public w()V
    .registers 1

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->Q()V

    return-void
.end method

.method public x(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .registers 3

    const/4 p1, 0x0

    return-object p1
.end method

.method public y(Lj0/b;)V
    .registers 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    return-void
.end method

.method public z(Landroid/os/Parcelable;)V
    .registers 3

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/preference/Preference;->N:Z

    .line 2
    sget-object v0, Landroid/view/AbsSavedState;->EMPTY_STATE:Landroid/view/AbsSavedState;

    if-eq p1, v0, :cond_12

    if-nez p1, :cond_a

    goto :goto_12

    .line 3
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Wrong state class -- expecting Preference State"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_12
    :goto_12
    return-void
.end method

###### Class androidx.preference.Preference.a (androidx.preference.Preference$a)
.class public Landroidx/preference/Preference$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/Preference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroidx/preference/Preference;


# direct methods
.method public constructor <init>(Landroidx/preference/Preference;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/preference/Preference$a;->d:Landroidx/preference/Preference;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference$a;->d:Landroidx/preference/Preference;

    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->C(Landroid/view/View;)V

    return-void
.end method

###### Class androidx.preference.Preference.b (androidx.preference.Preference$b)
.class public Landroidx/preference/Preference$b;
.super Landroid/view/AbsSavedState;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/Preference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/preference/Preference$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Landroidx/preference/Preference$b$a;

    invoke-direct {v0}, Landroidx/preference/Preference$b$a;-><init>()V

    sput-object v0, Landroidx/preference/Preference$b;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Landroid/view/AbsSavedState;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcelable;)V
    .registers 2

    .line 2
    invoke-direct {p0, p1}, Landroid/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V

    return-void
.end method

###### Class androidx.preference.Preference.b.a (androidx.preference.Preference$b$a)
.class public final Landroidx/preference/Preference$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/Preference$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Landroidx/preference/Preference$b;",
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
    new-instance v0, Landroidx/preference/Preference$b;

    invoke-direct {v0, p1}, Landroidx/preference/Preference$b;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public newArray(I)[Ljava/lang/Object;
    .registers 2

    .line 1
    new-array p1, p1, [Landroidx/preference/Preference$b;

    return-object p1
.end method

###### Class androidx.preference.Preference.c (androidx.preference.Preference$c)
.class public interface abstract Landroidx/preference/Preference$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/Preference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "c"
.end annotation

###### Class androidx.preference.Preference.d (androidx.preference.Preference$d)
.class public interface abstract Landroidx/preference/Preference$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/Preference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "d"
.end annotation


# virtual methods
.method public abstract a(Landroidx/preference/Preference;Ljava/lang/Object;)Z
.end method

###### Class androidx.preference.Preference.e (androidx.preference.Preference$e)
.class public interface abstract Landroidx/preference/Preference$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/Preference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "e"
.end annotation


# virtual methods
.method public abstract b(Landroidx/preference/Preference;)Z
.end method

###### Class androidx.preference.Preference.f (androidx.preference.Preference$f)
.class public Landroidx/preference/Preference$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnCreateContextMenuListener;
.implements Landroid/view/MenuItem$OnMenuItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/Preference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public final d:Landroidx/preference/Preference;


# direct methods
.method public constructor <init>(Landroidx/preference/Preference;)V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/preference/Preference$f;->d:Landroidx/preference/Preference;

    return-void
.end method


# virtual methods
.method public onCreateContextMenu(Landroid/view/ContextMenu;Landroid/view/View;Landroid/view/ContextMenu$ContextMenuInfo;)V
    .registers 4

    .line 1
    iget-object p2, p0, Landroidx/preference/Preference$f;->d:Landroidx/preference/Preference;

    invoke-virtual {p2}, Landroidx/preference/Preference;->l()Ljava/lang/CharSequence;

    move-result-object p2

    .line 2
    iget-object p3, p0, Landroidx/preference/Preference$f;->d:Landroidx/preference/Preference;

    .line 3
    iget-boolean p3, p3, Landroidx/preference/Preference;->G:Z

    if-eqz p3, :cond_21

    .line 4
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p3

    if-eqz p3, :cond_13

    goto :goto_21

    .line 5
    :cond_13
    invoke-interface {p1, p2}, Landroid/view/ContextMenu;->setHeaderTitle(Ljava/lang/CharSequence;)Landroid/view/ContextMenu;

    const p2, 0x7f100057

    const/4 p3, 0x0

    .line 6
    invoke-interface {p1, p3, p3, p3, p2}, Landroid/view/ContextMenu;->add(IIII)Landroid/view/MenuItem;

    move-result-object p1

    .line 7
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    :cond_21
    :goto_21
    return-void
.end method

.method public onMenuItemClick(Landroid/view/MenuItem;)Z
    .registers 7

    .line 1
    iget-object p1, p0, Landroidx/preference/Preference$f;->d:Landroidx/preference/Preference;

    .line 2
    iget-object p1, p1, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const-string v0, "clipboard"

    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/ClipboardManager;

    .line 4
    iget-object v0, p0, Landroidx/preference/Preference$f;->d:Landroidx/preference/Preference;

    invoke-virtual {v0}, Landroidx/preference/Preference;->l()Ljava/lang/CharSequence;

    move-result-object v0

    const-string v1, "Preference"

    .line 5
    invoke-static {v1, v0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v1

    .line 6
    invoke-virtual {p1, v1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 7
    iget-object p1, p0, Landroidx/preference/Preference$f;->d:Landroidx/preference/Preference;

    .line 8
    iget-object p1, p1, Landroidx/preference/Preference;->d:Landroid/content/Context;

    const v1, 0x7f10011b

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    .line 9
    invoke-virtual {p1, v1, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-static {p1, v0, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return v2
.end method

###### Class androidx.preference.Preference.g (androidx.preference.Preference$g)
.class public interface abstract Landroidx/preference/Preference$g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/Preference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/preference/Preference;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public abstract a(Landroidx/preference/Preference;)Ljava/lang/CharSequence;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/CharSequence;"
        }
    .end annotation
.end method
