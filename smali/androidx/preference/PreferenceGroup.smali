###### Class androidx.preference.PreferenceGroup (androidx.preference.PreferenceGroup)
.class public abstract Landroidx/preference/PreferenceGroup;
.super Landroidx/preference/Preference;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/preference/PreferenceGroup$b;
    }
.end annotation


# instance fields
.field public final R:Lo/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo/h<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final S:Landroid/os/Handler;

.field public T:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/preference/Preference;",
            ">;"
        }
    .end annotation
.end field

.field public U:Z

.field public V:I

.field public W:Z

.field public X:I

.field public final Y:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    const/4 v0, 0x0

    .line 17
    invoke-direct {p0, p1, p2, v0, v0}, Landroidx/preference/PreferenceGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .registers 8

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    new-instance v0, Lo/h;

    invoke-direct {v0}, Lo/h;-><init>()V

    iput-object v0, p0, Landroidx/preference/PreferenceGroup;->R:Lo/h;

    .line 3
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Landroidx/preference/PreferenceGroup;->S:Landroid/os/Handler;

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Landroidx/preference/PreferenceGroup;->U:Z

    const/4 v1, 0x0

    .line 5
    iput v1, p0, Landroidx/preference/PreferenceGroup;->V:I

    .line 6
    iput-boolean v1, p0, Landroidx/preference/PreferenceGroup;->W:Z

    const v1, 0x7fffffff

    .line 7
    iput v1, p0, Landroidx/preference/PreferenceGroup;->X:I

    .line 8
    new-instance v2, Landroidx/preference/PreferenceGroup$a;

    invoke-direct {v2, p0}, Landroidx/preference/PreferenceGroup$a;-><init>(Landroidx/preference/PreferenceGroup;)V

    iput-object v2, p0, Landroidx/preference/PreferenceGroup;->Y:Ljava/lang/Runnable;

    .line 9
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    .line 10
    sget-object v2, Lx0/i;->i:[I

    invoke-virtual {p1, p2, v2, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x2

    .line 11
    invoke-static {p1, p2, p2, v0}, La0/d;->b(Landroid/content/res/TypedArray;IIZ)Z

    move-result p2

    iput-boolean p2, p0, Landroidx/preference/PreferenceGroup;->U:Z

    .line 12
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_4a

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    .line 14
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    .line 15
    invoke-virtual {p0, p2}, Landroidx/preference/PreferenceGroup;->X(I)V

    .line 16
    :cond_4a
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public A()Landroid/os/Parcelable;
    .registers 4

    .line 1
    invoke-super {p0}, Landroidx/preference/Preference;->A()Landroid/os/Parcelable;

    move-result-object v0

    .line 2
    new-instance v1, Landroidx/preference/PreferenceGroup$b;

    iget v2, p0, Landroidx/preference/PreferenceGroup;->X:I

    invoke-direct {v1, v0, v2}, Landroidx/preference/PreferenceGroup$b;-><init>(Landroid/os/Parcelable;I)V

    return-object v1
.end method

.method public R(Landroidx/preference/Preference;)Z
    .registers 9

    .line 1
    iget-object v0, p0, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_a

    return v1

    .line 2
    :cond_a
    iget-object v0, p1, Landroidx/preference/Preference;->o:Ljava/lang/String;

    if-eqz v0, :cond_38

    move-object v0, p0

    .line 3
    :goto_f
    iget-object v2, v0, Landroidx/preference/Preference;->M:Landroidx/preference/PreferenceGroup;

    if-eqz v2, :cond_15

    move-object v0, v2

    goto :goto_f

    .line 4
    :cond_15
    iget-object v2, p1, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v2}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v0

    if-eqz v0, :cond_38

    const-string v0, "PreferenceGroup"

    .line 6
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Found duplicated key: \""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\". This can cause unintended behaviour, please use unique keys for every preference."

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 7
    :cond_38
    iget v0, p1, Landroidx/preference/Preference;->j:I

    const v2, 0x7fffffff

    if-ne v0, v2, :cond_5b

    .line 8
    iget-boolean v2, p0, Landroidx/preference/PreferenceGroup;->U:Z

    if-eqz v2, :cond_50

    .line 9
    iget v2, p0, Landroidx/preference/PreferenceGroup;->V:I

    add-int/lit8 v3, v2, 0x1

    iput v3, p0, Landroidx/preference/PreferenceGroup;->V:I

    if-eq v2, v0, :cond_50

    .line 10
    iput v2, p1, Landroidx/preference/Preference;->j:I

    .line 11
    invoke-virtual {p1}, Landroidx/preference/Preference;->q()V

    .line 12
    :cond_50
    instance-of v0, p1, Landroidx/preference/PreferenceGroup;

    if-eqz v0, :cond_5b

    .line 13
    move-object v0, p1

    check-cast v0, Landroidx/preference/PreferenceGroup;

    iget-boolean v2, p0, Landroidx/preference/PreferenceGroup;->U:Z

    .line 14
    iput-boolean v2, v0, Landroidx/preference/PreferenceGroup;->U:Z

    .line 15
    :cond_5b
    iget-object v0, p0, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    invoke-static {v0, p1}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    move-result v0

    if-gez v0, :cond_66

    mul-int/lit8 v0, v0, -0x1

    sub-int/2addr v0, v1

    .line 16
    :cond_66
    invoke-virtual {p0}, Landroidx/preference/Preference;->O()Z

    move-result v2

    .line 17
    iget-boolean v3, p1, Landroidx/preference/Preference;->z:Z

    if-ne v3, v2, :cond_7b

    xor-int/2addr v2, v1

    .line 18
    iput-boolean v2, p1, Landroidx/preference/Preference;->z:Z

    .line 19
    invoke-virtual {p1}, Landroidx/preference/Preference;->O()Z

    move-result v2

    invoke-virtual {p1, v2}, Landroidx/preference/Preference;->p(Z)V

    .line 20
    invoke-virtual {p1}, Landroidx/preference/Preference;->o()V

    .line 21
    :cond_7b
    monitor-enter p0

    .line 22
    :try_start_7c
    iget-object v2, p0, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    invoke-interface {v2, v0, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 23
    monitor-exit p0
    :try_end_82
    .catchall {:try_start_7c .. :try_end_82} :catchall_d3

    .line 24
    iget-object v0, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    .line 25
    iget-object v2, p1, Landroidx/preference/Preference;->o:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v2, :cond_a9

    .line 26
    iget-object v4, p0, Landroidx/preference/PreferenceGroup;->R:Lo/h;

    .line 27
    invoke-virtual {v4, v2}, Lo/h;->m(Ljava/lang/Object;)I

    move-result v4

    if-ltz v4, :cond_93

    move v4, v1

    goto :goto_94

    :cond_93
    move v4, v3

    :goto_94
    if-eqz v4, :cond_a9

    .line 28
    iget-object v4, p0, Landroidx/preference/PreferenceGroup;->R:Lo/h;

    const/4 v5, 0x0

    .line 29
    invoke-virtual {v4, v2, v5}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 30
    check-cast v4, Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    .line 31
    iget-object v6, p0, Landroidx/preference/PreferenceGroup;->R:Lo/h;

    invoke-virtual {v6, v2}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_ad

    .line 32
    :cond_a9
    invoke-virtual {v0}, Landroidx/preference/PreferenceManager;->getNextId()J

    move-result-wide v4

    .line 33
    :goto_ad
    iput-wide v4, p1, Landroidx/preference/Preference;->f:J

    .line 34
    iput-boolean v1, p1, Landroidx/preference/Preference;->g:Z

    .line 35
    :try_start_b1
    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->s(Landroidx/preference/PreferenceManager;)V
    :try_end_b4
    .catchall {:try_start_b1 .. :try_end_b4} :catchall_cf

    .line 36
    iput-boolean v3, p1, Landroidx/preference/Preference;->g:Z

    .line 37
    iget-object v0, p1, Landroidx/preference/Preference;->M:Landroidx/preference/PreferenceGroup;

    if-nez v0, :cond_c7

    .line 38
    iput-object p0, p1, Landroidx/preference/Preference;->M:Landroidx/preference/PreferenceGroup;

    .line 39
    iget-boolean v0, p0, Landroidx/preference/PreferenceGroup;->W:Z

    if-eqz v0, :cond_c3

    .line 40
    invoke-virtual {p1}, Landroidx/preference/Preference;->r()V

    .line 41
    :cond_c3
    invoke-virtual {p0}, Landroidx/preference/Preference;->q()V

    return v1

    .line 42
    :cond_c7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This preference already has a parent. You must remove the existing parent before assigning a new one."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_cf
    move-exception v0

    .line 43
    iput-boolean v3, p1, Landroidx/preference/Preference;->g:Z

    .line 44
    throw v0

    :catchall_d3
    move-exception p1

    .line 45
    :try_start_d4
    monitor-exit p0
    :try_end_d5
    .catchall {:try_start_d4 .. :try_end_d5} :catchall_d3

    throw p1
.end method

.method public S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/preference/Preference;",
            ">(",
            "Ljava/lang/CharSequence;",
            ")TT;"
        }
    .end annotation

    if-eqz p1, :cond_31

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 2
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_b

    return-object p0

    .line 3
    :cond_b
    invoke-virtual {p0}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v0

    const/4 v1, 0x0

    :goto_10
    if-ge v1, v0, :cond_2f

    .line 4
    invoke-virtual {p0, v1}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v2

    .line 5
    iget-object v3, v2, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 6
    invoke-static {v3, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_1f

    return-object v2

    .line 7
    :cond_1f
    instance-of v3, v2, Landroidx/preference/PreferenceGroup;

    if-eqz v3, :cond_2c

    .line 8
    check-cast v2, Landroidx/preference/PreferenceGroup;

    invoke-virtual {v2, p1}, Landroidx/preference/PreferenceGroup;->S(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v2

    if-eqz v2, :cond_2c

    return-object v2

    :cond_2c
    add-int/lit8 v1, v1, 0x1

    goto :goto_10

    :cond_2f
    const/4 p1, 0x0

    return-object p1

    .line 9
    :cond_31
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Key cannot be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public T(I)Landroidx/preference/Preference;
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/preference/Preference;

    return-object p1
.end method

.method public U()I
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public V()V
    .registers 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_1
    iget-object v0, p0, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    :goto_9
    if-ltz v1, :cond_18

    const/4 v2, 0x0

    .line 4
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/preference/Preference;

    invoke-virtual {p0, v2}, Landroidx/preference/PreferenceGroup;->W(Landroidx/preference/Preference;)Z

    add-int/lit8 v1, v1, -0x1

    goto :goto_9

    .line 5
    :cond_18
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_1 .. :try_end_19} :catchall_1d

    .line 6
    invoke-virtual {p0}, Landroidx/preference/Preference;->q()V

    return-void

    :catchall_1d
    move-exception v0

    .line 7
    :try_start_1e
    monitor-exit p0
    :try_end_1f
    .catchall {:try_start_1e .. :try_end_1f} :catchall_1d

    throw v0
.end method

.method public final W(Landroidx/preference/Preference;)Z
    .registers 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_1
    invoke-virtual {p1}, Landroidx/preference/Preference;->Q()V

    .line 3
    iget-object v0, p1, Landroidx/preference/Preference;->M:Landroidx/preference/PreferenceGroup;

    if-ne v0, p0, :cond_b

    const/4 v0, 0x0

    .line 4
    iput-object v0, p1, Landroidx/preference/Preference;->M:Landroidx/preference/PreferenceGroup;

    .line 5
    :cond_b
    iget-object v0, p0, Landroidx/preference/PreferenceGroup;->T:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_39

    .line 6
    iget-object v1, p1, Landroidx/preference/Preference;->o:Ljava/lang/String;

    if-eqz v1, :cond_32

    .line 7
    iget-object v2, p0, Landroidx/preference/PreferenceGroup;->R:Lo/h;

    invoke-virtual {p1}, Landroidx/preference/Preference;->d()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    iget-object v1, p0, Landroidx/preference/PreferenceGroup;->S:Landroid/os/Handler;

    iget-object v2, p0, Landroidx/preference/PreferenceGroup;->Y:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    iget-object v1, p0, Landroidx/preference/PreferenceGroup;->S:Landroid/os/Handler;

    iget-object v2, p0, Landroidx/preference/PreferenceGroup;->Y:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 10
    :cond_32
    iget-boolean v1, p0, Landroidx/preference/PreferenceGroup;->W:Z

    if-eqz v1, :cond_39

    .line 11
    invoke-virtual {p1}, Landroidx/preference/Preference;->w()V

    .line 12
    :cond_39
    monitor-exit p0

    return v0

    :catchall_3b
    move-exception p1

    .line 13
    monitor-exit p0
    :try_end_3d
    .catchall {:try_start_1 .. :try_end_3d} :catchall_3b

    throw p1
.end method

.method public X(I)V
    .registers 4

    const v0, 0x7fffffff

    if-eq p1, v0, :cond_29

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->m()Z

    move-result v0

    if-nez v0, :cond_29

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " should have a key defined if it contains an expandable preference"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "PreferenceGroup"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    :cond_29
    iput p1, p0, Landroidx/preference/PreferenceGroup;->X:I

    return-void
.end method

.method public b(Landroid/os/Bundle;)V
    .registers 5

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->b(Landroid/os/Bundle;)V

    .line 2
    invoke-virtual {p0}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v0

    const/4 v1, 0x0

    :goto_8
    if-ge v1, v0, :cond_14

    .line 3
    invoke-virtual {p0, v1}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v2

    invoke-virtual {v2, p1}, Landroidx/preference/Preference;->b(Landroid/os/Bundle;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    :cond_14
    return-void
.end method

.method public c(Landroid/os/Bundle;)V
    .registers 5

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->c(Landroid/os/Bundle;)V

    .line 2
    invoke-virtual {p0}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v0

    const/4 v1, 0x0

    :goto_8
    if-ge v1, v0, :cond_14

    .line 3
    invoke-virtual {p0, v1}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v2

    invoke-virtual {v2, p1}, Landroidx/preference/Preference;->c(Landroid/os/Bundle;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    :cond_14
    return-void
.end method

.method public p(Z)V
    .registers 6

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->p(Z)V

    .line 2
    invoke-virtual {p0}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v0

    const/4 v1, 0x0

    :goto_8
    if-ge v1, v0, :cond_23

    .line 3
    invoke-virtual {p0, v1}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v2

    .line 4
    iget-boolean v3, v2, Landroidx/preference/Preference;->z:Z

    if-ne v3, p1, :cond_20

    xor-int/lit8 v3, p1, 0x1

    .line 5
    iput-boolean v3, v2, Landroidx/preference/Preference;->z:Z

    .line 6
    invoke-virtual {v2}, Landroidx/preference/Preference;->O()Z

    move-result v3

    invoke-virtual {v2, v3}, Landroidx/preference/Preference;->p(Z)V

    .line 7
    invoke-virtual {v2}, Landroidx/preference/Preference;->o()V

    :cond_20
    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    :cond_23
    return-void
.end method

.method public r()V
    .registers 4

    .line 1
    invoke-super {p0}, Landroidx/preference/Preference;->r()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/preference/PreferenceGroup;->W:Z

    .line 3
    invoke-virtual {p0}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v0

    const/4 v1, 0x0

    :goto_b
    if-ge v1, v0, :cond_17

    .line 4
    invoke-virtual {p0, v1}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/preference/Preference;->r()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_b

    :cond_17
    return-void
.end method

.method public w()V
    .registers 4

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->Q()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/preference/PreferenceGroup;->W:Z

    .line 3
    invoke-virtual {p0}, Landroidx/preference/PreferenceGroup;->U()I

    move-result v1

    :goto_a
    if-ge v0, v1, :cond_16

    .line 4
    invoke-virtual {p0, v0}, Landroidx/preference/PreferenceGroup;->T(I)Landroidx/preference/Preference;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/preference/Preference;->w()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_a

    :cond_16
    return-void
.end method

.method public z(Landroid/os/Parcelable;)V
    .registers 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, Landroidx/preference/PreferenceGroup$b;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    .line 2
    invoke-super {p0, p1}, Landroidx/preference/Preference;->z(Landroid/os/Parcelable;)V

    return-void

    .line 3
    :cond_10
    check-cast p1, Landroidx/preference/PreferenceGroup$b;

    .line 4
    iget v0, p1, Landroidx/preference/PreferenceGroup$b;->d:I

    iput v0, p0, Landroidx/preference/PreferenceGroup;->X:I

    .line 5
    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    move-result-object p1

    invoke-super {p0, p1}, Landroidx/preference/Preference;->z(Landroid/os/Parcelable;)V

    return-void
.end method

###### Class androidx.preference.PreferenceGroup.a (androidx.preference.PreferenceGroup$a)
.class public Landroidx/preference/PreferenceGroup$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/PreferenceGroup;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroidx/preference/PreferenceGroup;


# direct methods
.method public constructor <init>(Landroidx/preference/PreferenceGroup;)V
    .registers 2

    .line 1
    iput-object p1, p0, Landroidx/preference/PreferenceGroup$a;->d:Landroidx/preference/PreferenceGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_1
    iget-object v0, p0, Landroidx/preference/PreferenceGroup$a;->d:Landroidx/preference/PreferenceGroup;

    iget-object v0, v0, Landroidx/preference/PreferenceGroup;->R:Lo/h;

    invoke-virtual {v0}, Lo/h;->clear()V

    .line 3
    monitor-exit p0

    return-void

    :catchall_a
    move-exception v0

    monitor-exit p0
    :try_end_c
    .catchall {:try_start_1 .. :try_end_c} :catchall_a

    throw v0
.end method

###### Class androidx.preference.PreferenceGroup.b (androidx.preference.PreferenceGroup$b)
.class public Landroidx/preference/PreferenceGroup$b;
.super Landroidx/preference/Preference$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/PreferenceGroup;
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
            "Landroidx/preference/PreferenceGroup$b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public d:I


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Landroidx/preference/PreferenceGroup$b$a;

    invoke-direct {v0}, Landroidx/preference/PreferenceGroup$b$a;-><init>()V

    sput-object v0, Landroidx/preference/PreferenceGroup$b;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .registers 2

    .line 1
    invoke-direct {p0, p1}, Landroidx/preference/Preference$b;-><init>(Landroid/os/Parcel;)V

    .line 2
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    iput p1, p0, Landroidx/preference/PreferenceGroup$b;->d:I

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcelable;I)V
    .registers 3

    .line 3
    invoke-direct {p0, p1}, Landroidx/preference/Preference$b;-><init>(Landroid/os/Parcelable;)V

    .line 4
    iput p2, p0, Landroidx/preference/PreferenceGroup$b;->d:I

    return-void
.end method


# virtual methods
.method public writeToParcel(Landroid/os/Parcel;I)V
    .registers 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/AbsSavedState;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    iget p2, p0, Landroidx/preference/PreferenceGroup$b;->d:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void
.end method

###### Class androidx.preference.PreferenceGroup.b.a (androidx.preference.PreferenceGroup$b$a)
.class public final Landroidx/preference/PreferenceGroup$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/preference/PreferenceGroup$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Landroidx/preference/PreferenceGroup$b;",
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
    new-instance v0, Landroidx/preference/PreferenceGroup$b;

    invoke-direct {v0, p1}, Landroidx/preference/PreferenceGroup$b;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public newArray(I)[Ljava/lang/Object;
    .registers 2

    .line 1
    new-array p1, p1, [Landroidx/preference/PreferenceGroup$b;

    return-object p1
.end method
